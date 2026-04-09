//// 반복문
//fun main(){
//    val array = arrayOf(1,3,5,7,9)
//    for(i in array){println(i)}
//    for(i in array.indices){println(array[i])}
//    for((index,value) in array.withIndex()){
//        print("$value: $value ")
//    }
//    for (i in 5 .. 8) {println(i)}
//}
//
//val number = try { readln().toInt() } catch (e: Exception) { 0 }
//fun getIndices(count: Int): List<Int> {
//    require(count >= 0) { "Count must be non-negative. You set count to $count." }
//    return List(count) { it + 1 }
//}
//fun getValue(someState:String): String {
//    val state = checkNotNull(someState) { "State must be set beforehand!" }
//    check(state.isNotEmpty()) { "State must be non-empty!" }
//    return state
//}
//
//fun main2 (){
//   val value = getValue("hello")
//    println(value)
//}
//
////한파일에 두 개 이상의 클래스를 생성할 수 있음
//class Test
//class Empty
//
//fun main () {
//    val test = Test()
//    val empty = Empty()
//}
//
//class Point constructor(xValue:Int, yValue:Int) {
//    var x = 0
//    var y = 0
//    init{
//        println("Hello")
//    }
//}
//fun main () {
//    val p = Point (1, yValue = 1)
//}
//
////클래스 포인트를 헤더부분에서 축약이 가능함 (자바의 getter,setter 축약)
//class Point1 (val x:Int , val y:Int )
//fun main () {
//    val p = Point(3,5)
//
//    println(p.x)
//    println(p.y)
//}
//
//class Point2  (var x:Int , var y:Int) {
//    constructor(value:Int):this(x=value, y=value){
//        println("Secondary constructor with param1")
//    }
//    constructor():this(value=0){
//        println("Secondary constructor")
//    }
//    init{
//        println("primary constructor")
//    }
//}
//fun main(){
//    val p = Point(0,0)
//    val p2 = Point2(value=2)
//    val p3 = Point2()
//}
//
open class Point (var x:Int, var y:Int) {
    constructor(value:Int):this(value,value)
    constructor():this(value=0)
}
//3차원 좌표를 저장할 수 있는 TPoint 클래스 정의 , point를 상속받아 z 좌표 추가
class TPoint(var z:Int, x:Int, y:Int) :     Point(x,y)
fun main(){
    val p = Point(10,20)
    val tp = TPoint(1,2,3)
}