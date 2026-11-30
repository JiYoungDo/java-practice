package com.ohgiraffers.section05.adapter.basic.battery.start;

// TODO 단계 3: 이 파일을 지운다
/* 객체 어댑터: 옛 판 배터리 라이브러리를 Battery 모양으로 맞춘다. */
public class LevelBatteryAdapter implements Battery {

    private OldBatteryApi api;

    public LevelBatteryAdapter(OldBatteryApi api) {
        this.api = api;
    }

    @Override
    public int percent() {
        return api.level();
    }
}