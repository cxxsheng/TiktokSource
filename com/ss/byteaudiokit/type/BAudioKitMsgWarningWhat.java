package com.ss.byteaudiokit.type;

/* loaded from: classes42.dex */
public enum BAudioKitMsgWarningWhat {
    NONE(0),
    ADM_BASE(15000),
    ASM_BASE(16000),
    AUX_BASE(17000),
    PROCESSOR_BASE(18000),
    MISC_BASE(19000),
    UNKNOWN(19999);

    public final int value;

    public int value() {
        return this.value;
    }

    BAudioKitMsgWarningWhat(int i) {
        this.value = i;
    }
}
