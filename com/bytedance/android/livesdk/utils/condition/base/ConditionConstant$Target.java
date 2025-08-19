package com.bytedance.android.livesdk.utils.condition.base;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class ConditionConstant$Target {
    public static final /* synthetic */ ConditionConstant$Target[] $VALUES;
    public static final ConditionConstant$Target SHOW_CLEAR_GUIDE;
    public int id = 0;

    static {
        ConditionConstant$Target conditionConstant$Target = new ConditionConstant$Target();
        SHOW_CLEAR_GUIDE = conditionConstant$Target;
        $VALUES = new ConditionConstant$Target[]{conditionConstant$Target};
    }

    public static ConditionConstant$Target[] values() {
        return (ConditionConstant$Target[]) $VALUES.clone();
    }

    public static ConditionConstant$Target valueOf(String str) {
        return (ConditionConstant$Target) Enum.valueOf(ConditionConstant$Target.class, str);
    }
}
