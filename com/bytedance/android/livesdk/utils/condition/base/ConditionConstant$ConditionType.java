package com.bytedance.android.livesdk.utils.condition.base;

/* loaded from: classes34.dex */
public enum ConditionConstant$ConditionType {
    CLAER_GUIDE_TRIGGER_2(1001),
    SHOW_COMMENT(0),
    SHOW_GIFT_EFFECT(1),
    SHOW_CARD(2),
    SHOW_SALE(3),
    SHOW_BUBBLE(5),
    SHOW_PIN_COMMENT(6),
    SHOW_LOW_BATTERY(7),
    SHOW_UI_STALL(8);

    public int id;

    ConditionConstant$ConditionType(int i) {
        this.id = i;
    }
}
