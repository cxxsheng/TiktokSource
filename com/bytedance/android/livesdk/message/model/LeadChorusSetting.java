package com.bytedance.android.livesdk.message.model;

/* loaded from: classes51.dex */
public enum LeadChorusSetting {
    Close(0),
    OrderUser(1),
    AssignUser(2);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    LeadChorusSetting(int i) {
        this.value = i;
    }
}
