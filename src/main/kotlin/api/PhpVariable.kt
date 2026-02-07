package api

class PhpVariable(private val name: String, private val docBlock: PhpDocBlock?) {
    fun getName(): String {
        return name
    }

    fun getDocBlock(): PhpDocBlock? {
        return docBlock
    }
}