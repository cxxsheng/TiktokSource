package com.ss.android.ugc.tools.infosticker.view.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class StickerViewEventType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StickerViewEventType[] $VALUES;
    public static final StickerViewEventType BIND_DATA;
    public static final StickerViewEventType CATEGORY_CLICK;
    public static final StickerViewEventType DATA_VISIBLE;
    public static final StickerViewEventType STICKER_CLICK;
    public static final StickerViewEventType STICKER_LOAD;

    public static EnumEntries<StickerViewEventType> getEntries() {
        return $ENTRIES;
    }

    public static StickerViewEventType[] values() {
        return (StickerViewEventType[]) $VALUES.clone();
    }

    static {
        StickerViewEventType stickerViewEventType = new StickerViewEventType("DATA_VISIBLE", 0);
        DATA_VISIBLE = stickerViewEventType;
        StickerViewEventType stickerViewEventType2 = new StickerViewEventType("CATEGORY_CLICK", 1);
        CATEGORY_CLICK = stickerViewEventType2;
        StickerViewEventType stickerViewEventType3 = new StickerViewEventType("STICKER_CLICK", 2);
        STICKER_CLICK = stickerViewEventType3;
        StickerViewEventType stickerViewEventType4 = new StickerViewEventType("BIND_DATA", 3);
        BIND_DATA = stickerViewEventType4;
        StickerViewEventType stickerViewEventType5 = new StickerViewEventType("STICKER_LOAD", 4);
        STICKER_LOAD = stickerViewEventType5;
        StickerViewEventType[] stickerViewEventTypeArr = {stickerViewEventType, stickerViewEventType2, stickerViewEventType3, stickerViewEventType4, stickerViewEventType5};
        $VALUES = stickerViewEventTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stickerViewEventTypeArr);
    }

    public static StickerViewEventType valueOf(String str) {
        return (StickerViewEventType) Enum.valueOf(StickerViewEventType.class, str);
    }

    public StickerViewEventType(String str, int i) {
    }
}
