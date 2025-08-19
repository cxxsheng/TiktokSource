package com.ss.android.ugc.aweme.sticker.dispatcher.request;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class EffectPosition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EffectPosition[] $VALUES;
    public final int value;
    public static final EffectPosition CancelEffect = new EffectPosition("CancelEffect", 0, -100);
    public static final EffectPosition UnusableEffect = new EffectPosition("UnusableEffect", 1, -200);
    public static final EffectPosition CrossIcon = new EffectPosition("CrossIcon", 2, -1);

    public static final /* synthetic */ EffectPosition[] $values() {
        return new EffectPosition[]{CancelEffect, UnusableEffect, CrossIcon};
    }

    public static EnumEntries<EffectPosition> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static EffectPosition[] values() {
        return (EffectPosition[]) $VALUES.clone();
    }

    static {
        EffectPosition[] effectPositionArr$values = $values();
        $VALUES = effectPositionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(effectPositionArr$values);
    }

    public static EffectPosition valueOf(String str) {
        return (EffectPosition) Enum.valueOf(EffectPosition.class, str);
    }

    public EffectPosition(String str, int i, int i2) {
        this.value = i2;
    }
}
