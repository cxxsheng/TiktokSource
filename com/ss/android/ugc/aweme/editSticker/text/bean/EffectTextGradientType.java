package com.ss.android.ugc.aweme.editSticker.text.bean;

import X.C1760880voZ;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class EffectTextGradientType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EffectTextGradientType[] $VALUES;
    public static final C1760880voZ Companion;
    public static final EffectTextGradientType LINEAR;
    public static final EffectTextGradientType NONE;
    public final int type;

    public static EnumEntries<EffectTextGradientType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static EffectTextGradientType[] values() {
        return (EffectTextGradientType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0voZ] */
    static {
        EffectTextGradientType effectTextGradientType = new EffectTextGradientType("NONE", 0, 0);
        NONE = effectTextGradientType;
        EffectTextGradientType effectTextGradientType2 = new EffectTextGradientType("LINEAR", 1, 1);
        LINEAR = effectTextGradientType2;
        EffectTextGradientType[] effectTextGradientTypeArr = {effectTextGradientType, effectTextGradientType2};
        $VALUES = effectTextGradientTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(effectTextGradientTypeArr);
        Companion = new Object() { // from class: X.0voZ
        };
    }

    public static EffectTextGradientType valueOf(String str) {
        return (EffectTextGradientType) Enum.valueOf(EffectTextGradientType.class, str);
    }

    public EffectTextGradientType(String str, int i, int i2) {
        this.type = i2;
    }
}
