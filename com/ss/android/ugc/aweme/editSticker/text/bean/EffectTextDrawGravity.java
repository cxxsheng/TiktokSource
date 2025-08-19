package com.ss.android.ugc.aweme.editSticker.text.bean;

import X.C1761030voo;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class EffectTextDrawGravity {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EffectTextDrawGravity[] $VALUES;
    public static final EffectTextDrawGravity BOTTOM;
    public static final C1761030voo Companion;
    public static final EffectTextDrawGravity LEFT;
    public static final EffectTextDrawGravity RIGHT;
    public static final EffectTextDrawGravity TOP;
    public final int gravity;

    public static EnumEntries<EffectTextDrawGravity> getEntries() {
        return $ENTRIES;
    }

    public final int getGravity() {
        return this.gravity;
    }

    public static EffectTextDrawGravity[] values() {
        return (EffectTextDrawGravity[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0voo] */
    static {
        EffectTextDrawGravity effectTextDrawGravity = new EffectTextDrawGravity("LEFT", 0, 1);
        LEFT = effectTextDrawGravity;
        EffectTextDrawGravity effectTextDrawGravity2 = new EffectTextDrawGravity("TOP", 1, 2);
        TOP = effectTextDrawGravity2;
        EffectTextDrawGravity effectTextDrawGravity3 = new EffectTextDrawGravity("RIGHT", 2, 4);
        RIGHT = effectTextDrawGravity3;
        EffectTextDrawGravity effectTextDrawGravity4 = new EffectTextDrawGravity("BOTTOM", 3, 8);
        BOTTOM = effectTextDrawGravity4;
        EffectTextDrawGravity[] effectTextDrawGravityArr = {effectTextDrawGravity, effectTextDrawGravity2, effectTextDrawGravity3, effectTextDrawGravity4};
        $VALUES = effectTextDrawGravityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(effectTextDrawGravityArr);
        Companion = new Object() { // from class: X.0voo
        };
    }

    public static EffectTextDrawGravity valueOf(String str) {
        return (EffectTextDrawGravity) Enum.valueOf(EffectTextDrawGravity.class, str);
    }

    public EffectTextDrawGravity(String str, int i, int i2) {
        this.gravity = i2;
    }
}
