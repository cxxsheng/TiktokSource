package com.bytedance.ies.argus.bean;

import X.C0UV3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class TASMVerifyType {
    public static final /* synthetic */ TASMVerifyType[] $VALUES;
    public static final C0UV3 Companion;
    public static final TASMVerifyType SIGN;
    public final int type = 978000000;

    public static TASMVerifyType valueOf(String str) {
        return (TASMVerifyType) Enum.valueOf(TASMVerifyType.class, str);
    }

    public static TASMVerifyType[] values() {
        return (TASMVerifyType[]) $VALUES.clone();
    }

    public final int getType() {
        return this.type;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0UV3] */
    static {
        TASMVerifyType tASMVerifyType = new TASMVerifyType();
        SIGN = tASMVerifyType;
        $VALUES = new TASMVerifyType[]{tASMVerifyType};
        Companion = new Object() { // from class: X.0UV3
        };
    }
}
