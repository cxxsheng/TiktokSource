package com.bytedance.android.livesdk.message.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class GiftLiteDisplayEffect {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GiftLiteDisplayEffect[] $VALUES;
    public static final GiftLiteDisplayEffect LiteEffect;
    public static final GiftLiteDisplayEffect LiteTray;
    public static final GiftLiteDisplayEffect LiteUnused;
    public final long value;

    public static EnumEntries<GiftLiteDisplayEffect> getEntries() {
        return $ENTRIES;
    }

    public final long getValue() {
        return this.value;
    }

    public static GiftLiteDisplayEffect[] values() {
        return (GiftLiteDisplayEffect[]) $VALUES.clone();
    }

    static {
        GiftLiteDisplayEffect giftLiteDisplayEffect = new GiftLiteDisplayEffect("LiteUnused", 0, 0L);
        LiteUnused = giftLiteDisplayEffect;
        GiftLiteDisplayEffect giftLiteDisplayEffect2 = new GiftLiteDisplayEffect("LiteTray", 1, 1L);
        LiteTray = giftLiteDisplayEffect2;
        GiftLiteDisplayEffect giftLiteDisplayEffect3 = new GiftLiteDisplayEffect("LiteEffect", 2, 2L);
        LiteEffect = giftLiteDisplayEffect3;
        GiftLiteDisplayEffect[] giftLiteDisplayEffectArr = {giftLiteDisplayEffect, giftLiteDisplayEffect2, giftLiteDisplayEffect3};
        $VALUES = giftLiteDisplayEffectArr;
        $ENTRIES = EnumEntriesKt.enumEntries(giftLiteDisplayEffectArr);
    }

    public static GiftLiteDisplayEffect valueOf(String str) {
        return (GiftLiteDisplayEffect) Enum.valueOf(GiftLiteDisplayEffect.class, str);
    }

    public GiftLiteDisplayEffect(String str, int i, long j) {
        this.value = j;
    }
}
