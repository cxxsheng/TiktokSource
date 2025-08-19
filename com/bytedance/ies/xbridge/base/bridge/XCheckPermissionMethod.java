package com.bytedance.ies.xbridge.base.bridge;

import X.AbstractC1518240pVD;
import X.C1518280pVH;

/* loaded from: classes26.dex */
public final class XCheckPermissionMethod extends AbstractC1518240pVD {

    public enum Permission {
        CAMERA("android.permission.CAMERA"),
        MICROPHONE("android.permission.RECORD_AUDIO"),
        PHOTOALBUM(null),
        VIBRATE("android.permission.VIBRATE"),
        READ_CALENDAR("android.permission.READ_CALENDAR"),
        WRITE_CALENDAR("android.permission.WRITE_CALENDAR"),
        UNKNOWN(null);

        public static final C1518280pVH Companion = new Object() { // from class: X.0pVH
        };
        public final String permission;

        public final String getPermission() {
            return this.permission;
        }

        Permission(String str) {
            this.permission = str;
        }
    }
}
