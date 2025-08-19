package com.bytedance.android.livesdk.message.model;

/* loaded from: classes52.dex */
public enum LinkmicOrderSingMessageType {
    TPYE_MESSAGE_UNKNOWN(0),
    TYPE_MESSAGE_CREATE(1),
    TYPE_MESSAGE_FINISH(2),
    TYPE_MESSAGE_SING_ACTION_TOAST(3),
    TYPE_MESSAGE_SING_ACTION(4),
    TYPE_MESSAGE_MV_ACTION_CONTENT(5),
    TYPE_MESSAGE_AI_LYRICS(6);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    LinkmicOrderSingMessageType(int i) {
        this.value = i;
    }
}
