package api

class UnionType(val types: List<PhpType>) : PhpType {
    override fun toString(): String {
        return types.joinToString("|")
    }
}