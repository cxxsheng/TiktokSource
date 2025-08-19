package com.bytedance.user.engagement.hw.search.donate.model;

import X.C463610Hzw;

/* loaded from: classes3.dex */
public enum DonationType {
    Insert(0),
    Update(1),
    Delete(2),
    DeleteAll(3),
    Unknown(4);

    public static final C463610Hzw Companion = new Object() { // from class: X.0Hzw
    };
    public final int value;

    public final int getValue() {
        return this.value;
    }

    DonationType(int i) {
        this.value = i;
    }
}
