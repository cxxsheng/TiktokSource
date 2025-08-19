package com.relax.relaxframework;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class ModifierValue_AnimationIterationCount {
    public static final /* synthetic */ ModifierValue_AnimationIterationCount[] $VALUES;
    public static final ModifierValue_AnimationIterationCount Infinite;
    public final int value = 0;

    public static ModifierValue_AnimationIterationCount valueOf(String str) {
        return (ModifierValue_AnimationIterationCount) Enum.valueOf(ModifierValue_AnimationIterationCount.class, str);
    }

    public static ModifierValue_AnimationIterationCount[] values() {
        return (ModifierValue_AnimationIterationCount[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }

    static {
        ModifierValue_AnimationIterationCount modifierValue_AnimationIterationCount = new ModifierValue_AnimationIterationCount();
        Infinite = modifierValue_AnimationIterationCount;
        $VALUES = new ModifierValue_AnimationIterationCount[]{modifierValue_AnimationIterationCount};
    }
}
