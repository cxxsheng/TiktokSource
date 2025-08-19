package com.bytedance.locallife.groupon.struct;

/* loaded from: classes17.dex */
public enum NearbyGeneralBubbleAction {
    ACTION_UNKNOWN(0),
    ACTION_SHOW_BUBBLE(1),
    ACTION_HIDE_BUBBLE(2),
    ACTION_SHOW_DOT(3),
    ACTION_UPDATE_DOT(4);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    NearbyGeneralBubbleAction(int i) {
        this.value = i;
    }
}
