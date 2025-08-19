package com.ss.bytertc.engine.type;

/* loaded from: classes.dex */
public enum EffectErrorType {
    OK(0),
    EFFECT_ERROR_VIRTUAL_BACKFROUND_FAILURE(1),
    EFFECT_ERROR_CHILD_PROC_TERMINATE(2);

    public int value;

    public int value() {
        return this.value;
    }

    public static EffectErrorType fromId(int i) {
        for (EffectErrorType effectErrorType : values()) {
            if (effectErrorType.value() == i) {
                return effectErrorType;
            }
        }
        return null;
    }

    EffectErrorType(int i) {
        this.value = i;
    }
}
