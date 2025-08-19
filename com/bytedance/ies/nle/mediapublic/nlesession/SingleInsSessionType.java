package com.bytedance.ies.nle.mediapublic.nlesession;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class SingleInsSessionType {
    public static final /* synthetic */ SingleInsSessionType[] $VALUES;
    public static final SingleInsSessionType FUNC_SESSION;
    public final int pos = -1;

    public static SingleInsSessionType valueOf(String str) {
        return (SingleInsSessionType) Enum.valueOf(SingleInsSessionType.class, str);
    }

    public static SingleInsSessionType[] values() {
        return (SingleInsSessionType[]) $VALUES.clone();
    }

    public final int getPos() {
        return this.pos;
    }

    static {
        SingleInsSessionType singleInsSessionType = new SingleInsSessionType();
        FUNC_SESSION = singleInsSessionType;
        $VALUES = new SingleInsSessionType[]{singleInsSessionType};
    }
}
