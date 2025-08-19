package com.bytedance.sdk.xbridge.cn.runtime.model;

import X.C02Y3;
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

    public static final C02Y3 Companion = new C02Y3();
    public final String type;

    @JvmStatic
    public static final SettingValueType getValueByType(String str) {
        Companion.getClass();
        return C02Y3.LIZ(str);
    }

    public final String getType() {
        return this.type;
    }

    SettingValueType(String str) {
        this.type = str;
    }
}
