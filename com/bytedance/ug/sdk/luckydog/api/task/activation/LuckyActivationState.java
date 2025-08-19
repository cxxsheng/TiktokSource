package com.bytedance.ug.sdk.luckydog.api.task.activation;

/* loaded from: classes35.dex */
public enum LuckyActivationState {
    NOT_BEGIN(1),
    BEGIN(2),
    DOWNLOADING(3),
    DOWNLOAD_FINISH(4),
    TASK_FINISH(5),
    REWARD_FINISH(6);

    public final int state;

    public final int getState() {
        return this.state;
    }

    LuckyActivationState(int i) {
        this.state = i;
    }
}
