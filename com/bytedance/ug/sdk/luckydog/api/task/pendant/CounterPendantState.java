package com.bytedance.ug.sdk.luckydog.api.task.pendant;

/* loaded from: classes37.dex */
public enum CounterPendantState {
    PENDANT_STATE_GUIDE(0, "GUIDE"),
    PENDANT_STATE_TIMING_UNFOLD(1, "TIMING_UNFOLD"),
    PENDANT_STATE_TIMING_FOLD(2, "TIMING_FOLD"),
    PENDANT_STATE_COUNTING_UNFOLD(3, "COUNTING_UNFOLD"),
    PENDANT_STATE_COUNTING_FOLD(4, "COUNTING_FOLD"),
    PENDANT_STATE_FINISH_UNFOLD(5, "FINISH_UNFOLD"),
    PENDANT_STATE_FINISH_FOLD(6, "FINISH_FOLD"),
    PENDANT_STATE_NEED_LOGIN(7, "NEED_LOGIN"),
    PENDANT_STATE_DESTROYED(8, "DESTROYED"),
    UNKNOW(-1, "UNKNOW");

    public final int state;
    public final String str;

    public final int getState() {
        return this.state;
    }

    public final String getStr() {
        return this.str;
    }

    CounterPendantState(int i, String str) {
        this.state = i;
        this.str = str;
    }
}
