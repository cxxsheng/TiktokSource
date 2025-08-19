package com.bytedance.android.livesdk.message.model;

/* loaded from: classes8.dex */
public enum RTChorusOperateType {
    ORDER_SONG(1),
    JOIN_CHORUS(2);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    RTChorusOperateType(int i) {
        this.value = i;
    }
}
