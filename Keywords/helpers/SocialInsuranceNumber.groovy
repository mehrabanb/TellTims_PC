package helpers

import java.util.concurrent.ThreadLocalRandom

public class SocialInsuranceNumber {
	/* Canadian SIN generator using Luhn algorithm
	 * Usage:
	 * import package: import helpers.SocialInsuranceNumber
	 * SocialInsuranceNumber.generate([startsWith: "8"])
	 * SocialInsuranceNumber.generate([province: "ON"])
	 * SocialInsuranceNumber.generate([doesNotStartWith: ["0", "8"]])
	 */
	private static final int SIN_LENGTH = 9
	private static final int TEMPORARY_RESIDENT_FIRST_DIGIT = 9
	private static final int BUSINESS_NUMBER_FIRST_DIGIT = 8

	// Map Canadian provinces to associated first SIN digits
	private static final Map<String, List<Integer>> PROVINCES = new HashMap<>()
	static {
		PROVINCES.put("AB", Arrays.asList(6))
		PROVINCES.put("BC", Arrays.asList(7))
		PROVINCES.put("MB", Arrays.asList(6))
		PROVINCES.put("NB", Arrays.asList(1))
		PROVINCES.put("NF", Arrays.asList(1))
		PROVINCES.put("NS", Arrays.asList(1))
		PROVINCES.put("NT", Arrays.asList(6))
		PROVINCES.put("NU", Arrays.asList(6))
		PROVINCES.put("ON", Arrays.asList(4, 5))
		PROVINCES.put("PE", Arrays.asList(1))
		PROVINCES.put("QC", Arrays.asList(2, 3))
		PROVINCES.put("SK", Arrays.asList(6))
		PROVINCES.put("YT", Arrays.asList(7))
	}

	private String sin

	private SocialInsuranceNumber(String sin) {
		this.sin = sin
	}

	public static String generate(Map<String, Object> options) {
		String startsWith = generateStartsWith(
				(String) options.get("startsWith"),
				(List<Integer>) options.get("doesNotStartWith"),
				(String) options.get("province")
				)

		if (startsWith == null) {
			// If startsWith is not specified, generate a random province
			startsWith = generateStartsWith(null, null, null)
		}

		StringBuilder sinBuilder = new StringBuilder(startsWith)

		// Generate the remaining digits randomly
		while (sinBuilder.length() < SIN_LENGTH - 1) {
			sinBuilder.append(randomIntBetween(0, 9))
		}

		sinBuilder.append(checkDigit(sinBuilder.toString()))
		return sinBuilder.toString()
	}


	public String normalizedValue() {
		return this.sin.replaceAll("[^\\d]", "")
	}

	public boolean isValid() {
		String normalizedValue = normalizedValue()
		if (normalizedValue.length() > SIN_LENGTH) {
			return false
		}

		return luhnChecksum(normalizedValue) % 10 == 0
	}

	public boolean isTemporary() {
		return firstDigit() == TEMPORARY_RESIDENT_FIRST_DIGIT
	}

	public boolean isBusinessNumber() {
		return firstDigit() == BUSINESS_NUMBER_FIRST_DIGIT
	}

	public List<String> provinces() {
		List<String> provinces = new ArrayList<>()
		for (Map.Entry<String, List<Integer>> entry : PROVINCES.entrySet()) {
			if (entry.getValue().contains(firstDigit())) {
				provinces.add(entry.getKey())
			}
		}
		return provinces
	}

	public int firstDigit() {
		return Integer.parseInt(normalizedValue().substring(0, 1))
	}

	private static int luhnChecksum(String sin) {
		int len = SIN_LENGTH
		int mul = 0
		int[][] luhnArr = [[0, 1, 2, 3, 4, 5, 6, 7, 8, 9] as int[], [0, 2, 4, 6, 8, 1, 3, 5, 7, 9] as int[]]
		int sum = 0
		while (len-- > 0) {
			sum += luhnArr[mul][Integer.parseInt(sin.charAt(len).toString())] // Convert character to string
			mul = mul ^ 1
		}
		return sum % 10
	}


	private static String generateStartsWith(String startsWith, List<Integer> doesNotStartWith, String province) {
		if (startsWith != null) return startsWith

		List<Integer> possibleSinPrefixes

		if (province != null) {
			possibleSinPrefixes = PROVINCES.get(province)
		} else {
			// If province is not specified, select a random province
			String randomProvince = getRandomProvince()
			possibleSinPrefixes = PROVINCES.get(randomProvince)
		}

		List<Integer> validStartsWithChoices = new ArrayList<>()
		for (int prefix : possibleSinPrefixes) {
			if (doesNotStartWith == null || !doesNotStartWith.contains(prefix)) {
				validStartsWithChoices.add(prefix)
			}
		}

		if (validStartsWithChoices.isEmpty()) {
			throw new IllegalArgumentException("Cannot find a valid number to start with.")
		}

		return String.valueOf(randomChoice(validStartsWithChoices))
	}

	private static String getRandomProvince() {
		List<String> provinces = new ArrayList<>(PROVINCES.keySet())
		Random random = new Random()
		int randomIndex = random.nextInt(provinces.size())
		return provinces.get(randomIndex)
	}


	private static int checkDigit(String partialSin) {
		int checksum = luhnChecksum(partialSin + "0")
		return checksum % 10 == 0 ? 0 : 10 - checksum
	}

	private static int randomChoice(List<Integer> arr) {
		return arr.get(ThreadLocalRandom.current().nextInt(arr.size()))
	}

	private static int randomIntBetween(int min, int max) {
		return ThreadLocalRandom.current().nextInt(min, max + 1)
	}
}
