package com.ss.android.ugc.aweme.services.composer.feature.edit.features;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class StickerComponentInitAttachTiming {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StickerComponentInitAttachTiming[] $VALUES;
    public static final StickerComponentInitAttachTiming IMMEDIATE = new StickerComponentInitAttachTiming("IMMEDIATE", 0, 1);
    public final int value;

    public static final /* synthetic */ StickerComponentInitAttachTiming[] $values() {
        return new StickerComponentInitAttachTiming[]{IMMEDIATE};
    }

    public static EnumEntries<StickerComponentInitAttachTiming> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static StickerComponentInitAttachTiming[] values() {
        return (StickerComponentInitAttachTiming[]) $VALUES.clone();
    }

    static {
        StickerComponentInitAttachTiming[] stickerComponentInitAttachTimingArr$values = $values();
        $VALUES = stickerComponentInitAttachTimingArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(stickerComponentInitAttachTimingArr$values);
    }

    public static StickerComponentInitAttachTiming valueOf(String str) {
        return (StickerComponentInitAttachTiming) Enum.valueOf(StickerComponentInitAttachTiming.class, str);
    }

    public StickerComponentInitAttachTiming(String str, int i, int i2) {
        this.value = i2;
    }
}
