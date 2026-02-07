package api

class SimpleType(val name: String) : PhpType {
    override fun toString(): String {
        return name
    }
}