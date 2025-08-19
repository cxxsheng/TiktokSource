package com.bytedance.ies.xbridge.base.runtime.model;

import X.C648202Yb;
import kotlin.jvm.JvmStatic;

/* loaded from: classes.dex */
public enum SettingValueType {
    STRING("string"),
    BOOL("bool"),
    NUMBER("number"),
    OBJECT("object"),
    ARRAY("array"),
    INT32("int32"),
    LONG("long"),
    FLOAT("float"),
    DOUBLE("double"),
    UNSUPPORTED(null);

    public static final C648202Yb Companion = new C648202Yb();
    public final String type;

    @JvmStatic
    public static final SettingValueType getValueByType(String str) {
        Companion.getClass();
        return C648202Yb.LIZ(str);
    }

    public final String getType() {
        return this.type;
    }

    SettingValueType(String str) {
        this.type = str;
    }
}
