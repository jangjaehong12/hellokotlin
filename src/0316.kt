////data 클래스

//data class Student(var id: Int, var name: String) {
//    var age: Int = 0
//}
//
//fun main(){
// val s1 = Student(1, "John")
// val s2 = Student(1, "John")
// val (id,name) = s1 //destructuring
//
//    println(s1 === s2) //참조 주소 비교
//    println(s1 == s2) // s1.equals(s2)
//    println(s1.toString())
//}

//-----------------------------------------------------------------
////Enum class

//enum class Direction {
//    NORTH, SOUTH, EAST, WEST
//}
//enum class Color(val rgb: Int) {
//    RED(0xFF0000),
//    GREEN(0x00FF00),
//    BLUE(0x0000FF)
//}
//enum class ProtocolState {
//    WAITING {
//        override fun signal() = TALKING
//    },
//    TALKING {
//        override fun signal() = WAITING
//    };
//    abstract fun signal(): ProtocolState
//}
//enum class RGB {RED, GREEN, BLUE}
//fun main() {
//    for( color in RGB.entries){println(color)}
//    println(RGB.RED.name)
//    println(RGB.GREEN.ordinal)
//}

//-----------------------------------------------------------------
////Object class

//class Test{
//object test{
//    var id = 0
//    fun test(){println("Hello")}
//}
//val value = test
//}
//
//fun main() {
//    val t = Test()
//    t.value.test()
//    t.value.id = 100
//}

//-----------------------------------------------------------------
////Companion Object

//class LoginResult(val result: Int, val message: String) {
//    companion object {
//        const val RESULT_OK = 1
//        const val RESULT_FAIL = 2
//    }
//}
//fun main() {
//    val result = LoginResult(LoginResult.RESULT_OK, "Hello")
//}

//-----------------------------------------------------------------

//class User(val name: String) {
//    companion object Factory {
//        fun create(name: String): User = User(name)
//    }
//}
//fun main() {
//    val userInstance = User.create("John")
//    println(userInstance.name)
//}

//-----------------------------------------------------------------
////Delegation

//interface Base {
//    fun print()
//    fun printDetail()
//}
//class BaseImpl(val x: Int) : Base {
//    override fun print() { print(x) }
//    override fun printDetail() { print(x) }
//}
//class Derived(b: Base) : Base{
//    val base = b
//    override fun print() { base.print() }
//    override fun printDetail() { print("my implementation") }
//}
//fun main() {
//    val base = BaseImpl(10)
//    Derived(base).print()
//}

//-----------------------------------------------------------
//fun foo(name:String, ex:()-> Unit) {
//    println(name)
//    ex()
//}
//fun bar(param:Int=1, ex:()->Unit) {
//    println(param)
//    ex()
//}
//fun main() {
//    foo("abc"){println("Hello")}
//    bar(1) {println("World")}
//    bar{println("Kotlin")}
//}
//--------------------------------------------------------------
//fun outer(value: Int){
//    //local function
//    fun local():Int{
//        return value*10
//    }
//    println(local())
//}
//
//fun main() {
//    outer(1)
//}

//-------------------------------------------------------------
//fun outer(value:Int):()->String {
//    fun even():String{return "even"}
//    fun odd():String{return "odd"}
//
//    if(value % 2 == 0) return ::even
//    return ::odd
//}
//fun outer2(value:Int):()->String {
//    val even:()->String = {"even"}
//    val odd:()->String = {"odd"}
//    return if (value % 2 == 0) even else odd
//}
//
//fun main() {
//    val func = outer(value = 5)
//            println(func())
//}

//------------------------------------------------------------
//fun printAll(vararg strings:String){
//    for(string in strings){
//        println(string)
//    }
//}
//fun main() {
//    printAll()
//    printAll( "Hello")
//    printAll("Hello","World")
//    printAll("1","2","3","4")
//}

//--------------------------------------------------------------
//infix fun Int.diff(other: Int): Int {
//    return if(this > other) this - other else  other - this
//}
//
//fun main() {
//    val r1 = 1 diff 2
//    val r2 = 3 diff 3
//    val r3 = -1 diff 10
//
//    println(r1)
//    println(r2)
//    println(r3)
//}

//--------------------------------------------------------------
//fun foo(i:Int, ex:(Int)->Int):Int{
//    return ex(i)
//}
//fun bar(i:Int) = -i
//
//fun main() {
//    val f1 = ::bar
//    var f2:(Int)->Int = ::bar
//    var f3:(Int)->Int = {it + 10}
//
//    println(foo(1,fun(i:Int):Int{return i-1}))
//    println(foo(1) { it + 10})
//    println(foo(1, ::bar))
//    println(f1(5))
//    println(f2(5))
//    println(f3(5))
//}

//--------------------------------------------------------------
