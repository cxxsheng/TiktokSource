package com.ss.android.ugc.gamora.editor.v2.sticker.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class StickerContainerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StickerContainerType[] $VALUES;
    public static final StickerContainerType PACK;
    public static final StickerContainerType PROJECT;

    public static EnumEntries<StickerContainerType> getEntries() {
        return $ENTRIES;
    }

    public static StickerContainerType[] values() {
        return (StickerContainerType[]) $VALUES.clone();
    }

    static {
        StickerContainerType stickerContainerType = new StickerContainerType("PROJECT", 0);
        PROJECT = stickerContainerType;
        StickerContainerType stickerContainerType2 = new StickerContainerType("PACK", 1);
        PACK = stickerContainerType2;
        StickerContainerType[] stickerContainerTypeArr = {stickerContainerType, stickerContainerType2};
        $VALUES = stickerContainerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stickerContainerTypeArr);
    }

    public static StickerContainerType valueOf(String str) {
        return (StickerContainerType) Enum.valueOf(StickerContainerType.class, str);
    }

    public StickerContainerType(String str, int i) {
    }
}
