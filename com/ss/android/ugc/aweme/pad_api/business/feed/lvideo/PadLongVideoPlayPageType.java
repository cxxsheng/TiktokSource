package com.ss.android.ugc.aweme.pad_api.business.feed.lvideo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class PadLongVideoPlayPageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PadLongVideoPlayPageType[] $VALUES;
    public static final PadLongVideoPlayPageType PAD_LONG_VIDEO_META_COMMENT_RIGHT;
    public static final PadLongVideoPlayPageType PAD_LONG_VIDEO_NO_ADAPT;
    public static final PadLongVideoPlayPageType PAD_LONG_VIDEO_RELATED_RIGHT;

    public static EnumEntries<PadLongVideoPlayPageType> getEntries() {
        return $ENTRIES;
    }

    public static PadLongVideoPlayPageType[] values() {
        return (PadLongVideoPlayPageType[]) $VALUES.clone();
    }

    static {
        PadLongVideoPlayPageType padLongVideoPlayPageType = new PadLongVideoPlayPageType("PAD_LONG_VIDEO_NO_ADAPT", 0);
        PAD_LONG_VIDEO_NO_ADAPT = padLongVideoPlayPageType;
        PadLongVideoPlayPageType padLongVideoPlayPageType2 = new PadLongVideoPlayPageType("PAD_LONG_VIDEO_RELATED_RIGHT", 1);
        PAD_LONG_VIDEO_RELATED_RIGHT = padLongVideoPlayPageType2;
        PadLongVideoPlayPageType padLongVideoPlayPageType3 = new PadLongVideoPlayPageType("PAD_LONG_VIDEO_META_COMMENT_RIGHT", 2);
        PAD_LONG_VIDEO_META_COMMENT_RIGHT = padLongVideoPlayPageType3;
        PadLongVideoPlayPageType[] padLongVideoPlayPageTypeArr = {padLongVideoPlayPageType, padLongVideoPlayPageType2, padLongVideoPlayPageType3};
        $VALUES = padLongVideoPlayPageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(padLongVideoPlayPageTypeArr);
    }

    public static PadLongVideoPlayPageType valueOf(String str) {
        return (PadLongVideoPlayPageType) Enum.valueOf(PadLongVideoPlayPageType.class, str);
    }

    public PadLongVideoPlayPageType(String str, int i) {
    }
}
