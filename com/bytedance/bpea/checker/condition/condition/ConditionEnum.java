package com.bytedance.bpea.checker.condition.condition;

/* loaded from: classes21.dex */
public enum ConditionEnum {
    CONFIG("config"),
    PLACEHOLDER("placeholder"),
    INVALID("invalid"),
    ENTRY_VERIFY("entryVerify");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    ConditionEnum(String str) {
        this.value = str;
    }
}
