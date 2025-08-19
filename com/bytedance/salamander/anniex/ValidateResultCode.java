package com.bytedance.salamander.anniex;

/* loaded from: classes49.dex */
public enum ValidateResultCode {
    Success(1),
    Fail(-1),
    Invalid_input(-3);

    public final long value;

    public final long getValue() {
        return this.value;
    }

    ValidateResultCode(long j) {
        this.value = j;
    }
}
