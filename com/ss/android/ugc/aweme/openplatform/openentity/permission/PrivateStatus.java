package com.ss.android.ugc.aweme.openplatform.openentity.permission;

/* loaded from: classes5.dex */
public enum PrivateStatus {
    Public(0),
    Private(1),
    Friends(2);

    public final int type;

    public static PrivateStatus getPrivateStatus(int i) {
        for (PrivateStatus privateStatus : values()) {
            if (privateStatus.type == i) {
                return privateStatus;
            }
        }
        return null;
    }

    PrivateStatus(int i) {
        this.type = i;
    }
}
