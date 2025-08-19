package com.ss.android.ugc.aweme.longvideoplus.ad.common;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AdHintType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AdHintType[] $VALUES;
    public static final AdHintType ENTER_MID_ADS_HINT;
    public static final AdHintType MAIN_CONTENT_PLAYING;
    public static final AdHintType MID_ADS_PLAYING;

    public static EnumEntries<AdHintType> getEntries() {
        return $ENTRIES;
    }

    public static AdHintType[] values() {
        return (AdHintType[]) $VALUES.clone();
    }

    static {
        AdHintType adHintType = new AdHintType("ENTER_MID_ADS_HINT", 0);
        ENTER_MID_ADS_HINT = adHintType;
        AdHintType adHintType2 = new AdHintType("MID_ADS_PLAYING", 1);
        MID_ADS_PLAYING = adHintType2;
        AdHintType adHintType3 = new AdHintType("MAIN_CONTENT_PLAYING", 2);
        MAIN_CONTENT_PLAYING = adHintType3;
        AdHintType[] adHintTypeArr = {adHintType, adHintType2, adHintType3};
        $VALUES = adHintTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(adHintTypeArr);
    }

    public static AdHintType valueOf(String str) {
        return (AdHintType) Enum.valueOf(AdHintType.class, str);
    }

    public AdHintType(String str, int i) {
    }
}
