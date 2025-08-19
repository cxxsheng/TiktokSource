package com.tt.miniapp.base.path;

/* loaded from: classes4.dex */
public enum DirType {
    DIR_TEMP("dirTemp"),
    DIR_USER("dirUser"),
    DIR_CODE_ROOT("dirCodeRoot"),
    DIR_SDCARD_ROOT("dirSdCardRoot");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    DirType(String str) {
        this.value = str;
    }
}
