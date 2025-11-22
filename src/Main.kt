//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    fun main() {
        val config = """
        userId: user-123; role: admin;
        authToken: token-xyz-789 ;
        environment : production; expiry: 1672531199
    """

        println(extractValue(config, "role"))
        println(extractValue(config, "authToken"))
        println(extractValue(config, "hostname"))
    }

}
fun extractValue(input: String, key: String): String? {

    val lines = input.lines()

    for (line in lines) {

        val cleanLine = line.trim()

        if (cleanLine.lowercase().startsWith(key.lowercase())) {

            val parts = cleanLine.split(":")

            if (parts.size >= 2) {

                val value = parts[1]
                    .replace(";", "")
                    .trim()

                return value
            }
        }
    }

    return null
}