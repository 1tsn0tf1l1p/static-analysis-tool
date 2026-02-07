package api

object TypeFactory {
    fun createType(typeName: String): PhpType {
        return SimpleType(typeName)
    }

    fun createUnionType(types: List<PhpType>): PhpType {
        return UnionType(types)
    }
}