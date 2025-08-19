package com.bytedance.user.engagement.hw.search.donate.model;

import X.C463620Hzx;

/* loaded from: classes3.dex */
public enum ServerCommandType {
    Unknown(0),
    RequestServer(1),
    DeleteItem(2),
    DeleteAll(3);

    public static final C463620Hzx Companion = new Object() { // from class: X.0Hzx
    };
    public final int value;

    public final int getValue() {
        return this.value;
    }

    ServerCommandType(int i) {
        this.value = i;
    }
}
