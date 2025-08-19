package com.relax.relaxframework;

/* loaded from: classes16.dex */
public enum ModifierValuePattern {
    EMPTY(0),
    STRING(1),
    NUMBER(2),
    BOOLEAN(3),
    ENUM(4),
    PX(5),
    RPX(6),
    EM(7),
    REM(8),
    VH(9),
    VW(10),
    PERCENT(11),
    CALC(12),
    ENV(13),
    ARRAY(14),
    MAP(15),
    PPX(16),
    INTRINSIC(17),
    SP(18),
    FR(19),
    COUNT(20);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    ModifierValuePattern(int i) {
        this.value = i;
    }
}
