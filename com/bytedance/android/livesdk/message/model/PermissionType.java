package com.bytedance.android.livesdk.message.model;

/* loaded from: classes51.dex */
public enum PermissionType {
    All(0),
    Fans(1),
    FansClub(2),
    Subscribe(3),
    Friend(4),
    Assign(5),
    SendAssignGift(6);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    PermissionType(int i) {
        this.value = i;
    }
}
