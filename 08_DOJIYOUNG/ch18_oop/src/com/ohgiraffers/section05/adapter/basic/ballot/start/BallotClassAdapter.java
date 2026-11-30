package com.ohgiraffers.section05.adapter.basic.ballot.start;

// TODO 단계 5: 이 파일을 지운다
/* 클래스 어댑터: 투표함 라이브러리를 물려받아 VoteResult 모양으로 맞춘다. */
public class BallotClassAdapter extends BallotBoxLib implements VoteResult {

    @Override
    public String summary() {
        return "투표 수 " + getCount() + "표";
    }
}