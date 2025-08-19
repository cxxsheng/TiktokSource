package com.ss.android.ugc.tools.infosticker.view.internal;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class IInfoStickerRequestEventViewModel$InfoStickerRequestEventType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IInfoStickerRequestEventViewModel$InfoStickerRequestEventType[] $VALUES;
    public static final IInfoStickerRequestEventViewModel$InfoStickerRequestEventType PANEL_END_REQUEST;
    public static final IInfoStickerRequestEventViewModel$InfoStickerRequestEventType PANEL_REQUEST_FAILED;
    public static final IInfoStickerRequestEventViewModel$InfoStickerRequestEventType SINGLE_CATEGORY_END_REQUEST;
    public static final IInfoStickerRequestEventViewModel$InfoStickerRequestEventType START_REQUEST;
    public static final IInfoStickerRequestEventViewModel$InfoStickerRequestEventType TOTAL_CATEGORY_END_REQUEST;

    public static EnumEntries<IInfoStickerRequestEventViewModel$InfoStickerRequestEventType> getEntries() {
        return $ENTRIES;
    }

    public static IInfoStickerRequestEventViewModel$InfoStickerRequestEventType[] values() {
        return (IInfoStickerRequestEventViewModel$InfoStickerRequestEventType[]) $VALUES.clone();
    }

    static {
        IInfoStickerRequestEventViewModel$InfoStickerRequestEventType iInfoStickerRequestEventViewModel$InfoStickerRequestEventType = new IInfoStickerRequestEventViewModel$InfoStickerRequestEventType("START_REQUEST", 0);
        START_REQUEST = iInfoStickerRequestEventViewModel$InfoStickerRequestEventType;
        IInfoStickerRequestEventViewModel$InfoStickerRequestEventType iInfoStickerRequestEventViewModel$InfoStickerRequestEventType2 = new IInfoStickerRequestEventViewModel$InfoStickerRequestEventType("TOTAL_CATEGORY_END_REQUEST", 1);
        TOTAL_CATEGORY_END_REQUEST = iInfoStickerRequestEventViewModel$InfoStickerRequestEventType2;
        IInfoStickerRequestEventViewModel$InfoStickerRequestEventType iInfoStickerRequestEventViewModel$InfoStickerRequestEventType3 = new IInfoStickerRequestEventViewModel$InfoStickerRequestEventType("PANEL_END_REQUEST", 2);
        PANEL_END_REQUEST = iInfoStickerRequestEventViewModel$InfoStickerRequestEventType3;
        IInfoStickerRequestEventViewModel$InfoStickerRequestEventType iInfoStickerRequestEventViewModel$InfoStickerRequestEventType4 = new IInfoStickerRequestEventViewModel$InfoStickerRequestEventType("SINGLE_CATEGORY_END_REQUEST", 3);
        SINGLE_CATEGORY_END_REQUEST = iInfoStickerRequestEventViewModel$InfoStickerRequestEventType4;
        IInfoStickerRequestEventViewModel$InfoStickerRequestEventType iInfoStickerRequestEventViewModel$InfoStickerRequestEventType5 = new IInfoStickerRequestEventViewModel$InfoStickerRequestEventType("PANEL_REQUEST_FAILED", 4);
        PANEL_REQUEST_FAILED = iInfoStickerRequestEventViewModel$InfoStickerRequestEventType5;
        IInfoStickerRequestEventViewModel$InfoStickerRequestEventType[] iInfoStickerRequestEventViewModel$InfoStickerRequestEventTypeArr = {iInfoStickerRequestEventViewModel$InfoStickerRequestEventType, iInfoStickerRequestEventViewModel$InfoStickerRequestEventType2, iInfoStickerRequestEventViewModel$InfoStickerRequestEventType3, iInfoStickerRequestEventViewModel$InfoStickerRequestEventType4, iInfoStickerRequestEventViewModel$InfoStickerRequestEventType5};
        $VALUES = iInfoStickerRequestEventViewModel$InfoStickerRequestEventTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iInfoStickerRequestEventViewModel$InfoStickerRequestEventTypeArr);
    }

    public static IInfoStickerRequestEventViewModel$InfoStickerRequestEventType valueOf(String str) {
        return (IInfoStickerRequestEventViewModel$InfoStickerRequestEventType) Enum.valueOf(IInfoStickerRequestEventViewModel$InfoStickerRequestEventType.class, str);
    }

    public IInfoStickerRequestEventViewModel$InfoStickerRequestEventType(String str, int i) {
    }
}
