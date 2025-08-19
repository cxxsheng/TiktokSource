package com.ss.android.ugc.tools.infosticker.view.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class StickerViewPageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StickerViewPageType[] $VALUES;
    public static final StickerViewPageType EMOJI;
    public static final StickerViewPageType MAIN;
    public static final StickerViewPageType PROVIDER;
    public static final StickerViewPageType SEARCH;

    public static EnumEntries<StickerViewPageType> getEntries() {
        return $ENTRIES;
    }

    public static StickerViewPageType[] values() {
        return (StickerViewPageType[]) $VALUES.clone();
    }

    static {
        StickerViewPageType stickerViewPageType = new StickerViewPageType("MAIN", 0);
        MAIN = stickerViewPageType;
        StickerViewPageType stickerViewPageType2 = new StickerViewPageType("EMOJI", 1);
        EMOJI = stickerViewPageType2;
        StickerViewPageType stickerViewPageType3 = new StickerViewPageType("PROVIDER", 2);
        PROVIDER = stickerViewPageType3;
        StickerViewPageType stickerViewPageType4 = new StickerViewPageType("SEARCH", 3);
        SEARCH = stickerViewPageType4;
        StickerViewPageType[] stickerViewPageTypeArr = {stickerViewPageType, stickerViewPageType2, stickerViewPageType3, stickerViewPageType4};
        $VALUES = stickerViewPageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stickerViewPageTypeArr);
    }

    public static StickerViewPageType valueOf(String str) {
        return (StickerViewPageType) Enum.valueOf(StickerViewPageType.class, str);
    }

    public StickerViewPageType(String str, int i) {
    }
}
