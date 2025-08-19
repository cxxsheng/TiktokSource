package com.bytedance.ies.web.jsbridge2;

import android.text.TextUtils;

/* loaded from: classes26.dex */
public enum PermissionGroup {
    PUBLIC,
    PROTECTED,
    PRIVATE,
    SECURE;

    @Override // java.lang.Enum
    public String toString() {
        if (this == PRIVATE) {
            return "private";
        }
        if (this == PROTECTED) {
            return "protected";
        }
        if (this == SECURE) {
            return "secure";
        }
        return "public";
    }

    public static PermissionGroup from(String str) {
        if (TextUtils.isEmpty(str)) {
            return PUBLIC;
        }
        String lowerCase = str.toLowerCase();
        if (TextUtils.equals("protected", lowerCase)) {
            return PROTECTED;
        }
        if (TextUtils.equals("private", lowerCase)) {
            return PRIVATE;
        }
        if (TextUtils.equals("secure", lowerCase)) {
            return SECURE;
        }
        return PUBLIC;
    }
}
