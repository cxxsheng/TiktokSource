package com.bytedance.user.engagement.common.settings.widget;

import X.C462910Hyo;

/* loaded from: classes3.dex */
public enum WidgetAddAbilityType {
    UNKNOWN(-1),
    NOT_SUPPORT(0),
    SYS_DIALOG(1),
    APP_DIALOG(2),
    WITHOUT_USER_AGREE(3);

    public static final C462910Hyo Companion = new C462910Hyo();
    public final int value;

    public final int getValue() {
        return this.value;
    }

    WidgetAddAbilityType(int i) {
        this.value = i;
    }
}
