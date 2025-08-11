package com

//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
fun main() {
    println("== 명언 앱 ==")

    var lastId = 0

    while (true) {
        print("명령) ")

        val input = readlnOrNull()!!.trim()

        if (input == "종료")

            break

        else if (input == "등록") {

            print("명언 : ")
            val content = readlnOrNull()!!.trim()

            print("작가 : ")
            val authon = readlnOrNull()!!.trim()

            val id = ++lastId

            println("${id}번 명언이 등록되었습니다.")

        }
    }
}

