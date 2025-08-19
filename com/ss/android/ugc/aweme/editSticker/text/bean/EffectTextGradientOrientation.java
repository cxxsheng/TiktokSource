package com.ss.android.ugc.aweme.editSticker.text.bean;

import X.C1760870voY;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class EffectTextGradientOrientation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EffectTextGradientOrientation[] $VALUES;
    public static final C1760870voY Companion;
    public static final EffectTextGradientOrientation HORIZONTAL;
    public static final EffectTextGradientOrientation VERTICAL;
    public final int orientation;

    public static EnumEntries<EffectTextGradientOrientation> getEntries() {
        return $ENTRIES;
    }

    public final int getOrientation() {
        return this.orientation;
    }

    public static EffectTextGradientOrientation[] values() {
        return (EffectTextGradientOrientation[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0voY] */
    static {
        EffectTextGradientOrientation effectTextGradientOrientation = new EffectTextGradientOrientation("VERTICAL", 0, 0);
        VERTICAL = effectTextGradientOrientation;
        EffectTextGradientOrientation effectTextGradientOrientation2 = new EffectTextGradientOrientation("HORIZONTAL", 1, 1);
        HORIZONTAL = effectTextGradientOrientation2;
        EffectTextGradientOrientation[] effectTextGradientOrientationArr = {effectTextGradientOrientation, effectTextGradientOrientation2};
        $VALUES = effectTextGradientOrientationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(effectTextGradientOrientationArr);
        Companion = new Object() { // from class: X.0voY
        };
    }

    public static EffectTextGradientOrientation valueOf(String str) {
        return (EffectTextGradientOrientation) Enum.valueOf(EffectTextGradientOrientation.class, str);
    }

    public EffectTextGradientOrientation(String str, int i, int i2) {
        this.orientation = i2;
    }
}
