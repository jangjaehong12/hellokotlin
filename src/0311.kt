//class Rectangle {
//    var width: Int = 0
//        set(value){ if(value >= 0) field=value}
////        set(value:Int){ if (value >= 0) field = value }
//    var height: Int = 0
//        set(value){ if(value >= 0) field=value}
//    val area: Int get() = width * height
//}
//
//fun main() {
//    val rect = Rectangle()
//    rect.width = 50  //rect.setWidth(10)
//    rect.height = 50 //rect.setHeight(10)
//    println("${rect.width} x ${rect.height} = ${rect.area}")
//    rect.width = -1 //음수가 들어올 경우 무시함 (ignore)
//    println("${rect.width} x ${rect.height} = ${rect.area}")
//}

// --------------------------------------------------------------
//class Position(var x: Int, var y: Int)
//class Rectangle {
//    lateinit var position: Position //나중에 초기화 할 변수
//    fun draw() {
//        if(::position.isInitialized){
//            println("Drawing $position")
//        } //isInitialized이 없으면 런타임 에러 발생
//    }
//}
//
//fun main() {
//    val rectangle = Rectangle()
//    rectangle.position = Position(1,1)  //초기화 안 할 시 아무 출력 없음 (에러 발생X)
//    rectangle.draw()
//}

//------------------------------------------------------------------
//interface MyInterface {
//    fun bar()
//    fun foo() {
//    }
//}
//class MyClass : MyInterface {
//    override fun bar() {}
//}
//fun main() {}

//------------------------------------------------------------------
// 이제 정수 타입은 abs(절대값) 라는 함수를
// 멤버 함수처럼 불러쓸 수 있게 된다.
//fun Int.abs() = if (this < 0) -this else this
//fun main() {
//    var result = 3.abs()
//    println(result)
//    result = (-1).abs()
//    println(result)
//}

//----------------------------------------------------------------
// 이제 정수 타입은 name 이라는 속성을 가진다.
//val Int.name get() = "정수:$this"
//fun main() {
//    println(2.name)
//    println((-1).name)
//}

//-----------------------------------------------------------------
//문자열 반복 생성
fun String.times(count:Int): String {
    val str = StringBuilder()
    for (i in 1 .. count)
        str.append(this)
    return str.toString()
}
fun main() {
    val msg = "Hello"
    println(msg.times(2))
}