package com.bytedance.mt.protector;

/* loaded from: classes21.dex */
public enum ProtectorType {
    PATTERN("PATTERN_PROTECT_THROWABLE"),
    JSON("JSON_PROTECT_THROWABLE"),
    CAST_NUMBER("CAST_NUMBER_PROTECT_THROWABLE"),
    CAST_COLOR("CAST_COLOR_PROTECT_THROWABLE"),
    EQUALS("EQUALS_PROTECT_THROWABLE");

    public String name;

    public String getName() {
        return this.name;
    }

    ProtectorType(String str) {
        this.name = str;
    }
}
