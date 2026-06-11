import java.security.SecureRandom

object PasswordGenerator {
    private const val CHARS_LOWER = "abcdefghijklmnopqrstuvwxyz"
    private const val CHARS_UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
    private const val CHARS_DIGITS = "0123456789"
    private const val CHARS_SPECIAL = "!@#$%^&*"

    fun generatePasswords(
        length: Int,
        count: Int,
        useLower: Boolean,
        useUpper: Boolean,
        useDigits: Boolean,
        useSpecial: Boolean
    ): Result<List<String>> {
        if (!useLower && !useUpper && !useDigits && !useSpecial) {
            return Result.failure(IllegalArgumentException("Выберите хотя бы один тип символов"))
        }

        val charPool = buildString {
            if (useLower) append(CHARS_LOWER)
            if (useUpper) append(CHARS_UPPER)
            if (useDigits) append(CHARS_DIGITS)
            if (useSpecial) append(CHARS_SPECIAL)
        }

        val random = SecureRandom()
        val passwords = List(count) {
            (1..length).map { charPool[random.nextInt(charPool.length)] }.joinToString("")
        }

        return Result.success(passwords)
    }
}