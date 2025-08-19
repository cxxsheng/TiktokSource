package com.bytedance.ies.argus.bean;

import X.InterfaceC1524270pew;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes26.dex */
public final class ArgusMotionVerifyReason implements InterfaceC1524270pew {
    public static final /* synthetic */ ArgusMotionVerifyReason[] $VALUES;
    public static final ArgusMotionVerifyReason MATCH_SCENE;
    public final int code = 1;
    public final String strValue = "match scene";

    public static ArgusMotionVerifyReason valueOf(String str) {
        return (ArgusMotionVerifyReason) Enum.valueOf(ArgusMotionVerifyReason.class, str);
    }

    public static ArgusMotionVerifyReason[] values() {
        return (ArgusMotionVerifyReason[]) $VALUES.clone();
    }

    @Override // X.InterfaceC1524270pew
    public int getCode() {
        return this.code;
    }

    @Override // X.InterfaceC1524270pew
    public String getStrValue() {
        return this.strValue;
    }

    static {
        ArgusMotionVerifyReason argusMotionVerifyReason = new ArgusMotionVerifyReason();
        MATCH_SCENE = argusMotionVerifyReason;
        $VALUES = new ArgusMotionVerifyReason[]{argusMotionVerifyReason};
    }
}
