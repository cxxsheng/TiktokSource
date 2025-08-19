package com.bytedance.ug.sdk.luckydog.task.tasktimer.view;

/* loaded from: classes37.dex */
public enum TimerTaskPendantState {
    NOT_START("未开始"),
    COUNT_DOWN("计时中"),
    PAUSE("暂停"),
    FINISHED("结束");

    public String tipsContext;

    public final String getTipsContext() {
        return this.tipsContext;
    }

    public final void setTipsContext(String str) {
        this.tipsContext = str;
    }

    TimerTaskPendantState(String str) {
        this.tipsContext = str;
    }
}
