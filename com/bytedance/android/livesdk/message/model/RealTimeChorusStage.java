package com.bytedance.android.livesdk.message.model;

/* loaded from: classes51.dex */
public enum RealTimeChorusStage {
    RealTimeChorusStage_Normal(0),
    RealTimeChorusStage_Carnival(1),
    RealTimeChorusStage_Peak(2);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    RealTimeChorusStage(int i) {
        this.value = i;
    }
}
