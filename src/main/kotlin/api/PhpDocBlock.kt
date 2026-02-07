package api

class PhpDocBlock(private val tags: Map<String, List<DocTag>>) {
    fun getTagsByName(tagName: String): List<DocTag> {
        return tags[tagName] ?: emptyList()
    }
}