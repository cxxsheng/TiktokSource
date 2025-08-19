package com.bytedance.ug.sdk.luckydog.task.tasktimer.view;

/* loaded from: classes13.dex */
public enum TimerTaskRepeatPendantState {
    NOT_START("初始状态"),
    COUNT_DOWN("计时状态"),
    REWARD("发奖状态"),
    FINISHED("完成状态");

    public String tipsContext;

    public final String getTipsContext() {
        return this.tipsContext;
    }

    public final void setTipsContext(String str) {
        this.tipsContext = str;
    }

    TimerTaskRepeatPendantState(String str) {
        this.tipsContext = str;
    }
}
