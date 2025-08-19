package com.bytedance.bdp.app.miniapp.se.mount;

import X.C1807130x1A;

/* loaded from: classes30.dex */
public enum UnmountType {
    NOT_WHITE("not_white"),
    BLACK("black"),
    NOT_MOUNT_SELF("not_mount_self"),
    USER_NO_PERMISSION("user_no_permission");

    public static final C1807130x1A Companion = new Object() { // from class: X.0x1A
    };
    public final String type;

    public final String getType() {
        return this.type;
    }

    UnmountType(String str) {
        this.type = str;
    }
}
