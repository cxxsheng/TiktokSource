package com.ss.android.ugc.aweme.editSticker.text.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class EffectTextGravity {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EffectTextGravity[] $VALUES;
    public static final EffectTextGravity CENTER;
    public static final EffectTextGravity END;
    public static final EffectTextGravity START;
    public final int gravity;

    public static EnumEntries<EffectTextGravity> getEntries() {
        return $ENTRIES;
    }

    public final int getGravity() {
        return this.gravity;
    }

    public static EffectTextGravity[] values() {
        return (EffectTextGravity[]) $VALUES.clone();
    }

    static {
        EffectTextGravity effectTextGravity = new EffectTextGravity("CENTER", 0, 0);
        CENTER = effectTextGravity;
        EffectTextGravity effectTextGravity2 = new EffectTextGravity("START", 1, 1);
        START = effectTextGravity2;
        EffectTextGravity effectTextGravity3 = new EffectTextGravity("END", 2, 2);
        END = effectTextGravity3;
        EffectTextGravity[] effectTextGravityArr = {effectTextGravity, effectTextGravity2, effectTextGravity3};
        $VALUES = effectTextGravityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(effectTextGravityArr);
    }

    public static EffectTextGravity valueOf(String str) {
        return (EffectTextGravity) Enum.valueOf(EffectTextGravity.class, str);
    }

    public EffectTextGravity(String str, int i, int i2) {
        this.gravity = i2;
    }
}
