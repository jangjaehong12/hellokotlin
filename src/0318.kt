//val message:String = "Hello World"
//val len = with(message){
//    length
//}
val message:String? = "Hello World"
val len = message?.run{
    println(this)
    length // this.length
}
fun main() {
    println(len)
}