package com.domain.wiseSaying.controller

import com.Rq
import com.domain.wiseSaying.entity.WiseSaying

class WiseSayingController {


    var lastId = 0
    val wiseSayings = mutableListOf<WiseSaying>()

    fun actionWrite(rq: Rq) {
        print("명언 : ")
        val content = readlnOrNull()!!.trim()
        print("작가 : ")
        val author = readlnOrNull()!!.trim()

        val id = ++lastId

        wiseSayings.add(WiseSaying(id, content, author))

        println("${id}번 명언이 등록되었습니다.")
    }

    fun actionList(rq: Rq) {
        if ( wiseSayings.isEmpty() ) {
            println("등록된 명언이 없습니다.")
            return
        }

        println("번호 / 명언 / 작가")
        println("----------------------")

        wiseSayings.forEach {
            println("${it.id} / ${it.content} / ${it.author}")
        }
    }

    fun actionDelete(rq: Rq) {
        val id = rq.getParamValueAsInt("id", 0)

        if (id == 0) {
            println("id를 정확히 입력해주세요.")
            return
        }

        val wiseSaying = wiseSayings.firstOrNull { it.id == id }

        if (wiseSaying == null) {
            println("${id}번 명언은 존재하지 않습니다.")
            return
        }

        wiseSayings.remove(wiseSaying)

        println("${id}번 명언이 삭제되었습니다.")
    }

    fun actionModify(rq: Rq) {
        val id = rq.getParamValueAsInt("id", 0)

        if (id == 0) {
            println("id를 정확히 입력해주세요.")
            return
        }

        val wiseSaying = wiseSayings.firstOrNull { it.id == id }

        if (wiseSaying == null) {
            println("${id}번 명언은 존재하지 않습니다.")
            return
        }

        println("명언(기존) : ${wiseSaying.content}")
        print("명언 : ")
        val content = readlnOrNull()!!.trim()

        println("작가(기존) : ${wiseSaying.author}")
        print("작가 : ")
        val author = readlnOrNull()!!.trim()

        wiseSaying.update(content, author)

        println("${id}번 명언이 수정되었습니다.")
    }
}