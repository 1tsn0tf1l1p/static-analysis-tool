package api

class DocTag(private val content: String) {
    fun getValue(): String {
        return content
    }
}