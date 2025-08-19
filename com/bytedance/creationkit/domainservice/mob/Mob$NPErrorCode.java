package com.bytedance.creationkit.domainservice.mob;

/* loaded from: classes13.dex */
public enum Mob$NPErrorCode {
    InvalidMaterial(-1),
    InvalidPresetTarget(-99),
    ApplyPresetFail(-100);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    Mob$NPErrorCode(int i) {
        this.value = i;
    }
}
