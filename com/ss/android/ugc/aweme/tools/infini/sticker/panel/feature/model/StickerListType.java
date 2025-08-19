package com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class StickerListType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StickerListType[] $VALUES;
    public static final StickerListType IM_STICKER;
    public static final StickerListType INFO_STICKER;
    public static final StickerListType MY_STICKER;

    public static EnumEntries<StickerListType> getEntries() {
        return $ENTRIES;
    }

    public static StickerListType[] values() {
        return (StickerListType[]) $VALUES.clone();
    }

    static {
        StickerListType stickerListType = new StickerListType("MY_STICKER", 0);
        MY_STICKER = stickerListType;
        StickerListType stickerListType2 = new StickerListType("IM_STICKER", 1);
        IM_STICKER = stickerListType2;
        StickerListType stickerListType3 = new StickerListType("INFO_STICKER", 2);
        INFO_STICKER = stickerListType3;
        StickerListType[] stickerListTypeArr = {stickerListType, stickerListType2, stickerListType3};
        $VALUES = stickerListTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stickerListTypeArr);
    }

    public static StickerListType valueOf(String str) {
        return (StickerListType) Enum.valueOf(StickerListType.class, str);
    }

    public StickerListType(String str, int i) {
    }
}
