package com.bytedance.android.push.permission.boot.model;

import X.C451170Hfs;

/* loaded from: classes3.dex */
public enum DialogType {
    UNKNOWN("unknown", 0),
    DEFAULT("default", 1),
    POP_UP("pop_up", 2),
    SYSTEM_PUSH_DIALOG("system_push_dialog", 3);

    public static final C451170Hfs Companion = new Object() { // from class: X.0Hfs
    };
    public final int typeIndex;
    public final String typeName;

    public final int getTypeIndex() {
        return this.typeIndex;
    }

    public final String getTypeName() {
        return this.typeName;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.typeName;
    }

    DialogType(String str, int i) {
        this.typeName = str;
        this.typeIndex = i;
    }
}
