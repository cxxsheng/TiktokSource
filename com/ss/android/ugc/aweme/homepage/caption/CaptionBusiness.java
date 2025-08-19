package com.ss.android.ugc.aweme.homepage.caption;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CaptionBusiness {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CaptionBusiness[] $VALUES;
    public static final CaptionBusiness SEARCH_ENTRANCE_CAPTION;
    public static final CaptionBusiness SIDE_BAR_ENTRANCE_CAPTION;
    public final String id;

    public static EnumEntries<CaptionBusiness> getEntries() {
        return $ENTRIES;
    }

    public final String getId() {
        return this.id;
    }

    public static CaptionBusiness[] values() {
        return (CaptionBusiness[]) $VALUES.clone();
    }

    static {
        CaptionBusiness captionBusiness = new CaptionBusiness("SIDE_BAR_ENTRANCE_CAPTION", 0, "side_bar_entrance_caption");
        SIDE_BAR_ENTRANCE_CAPTION = captionBusiness;
        CaptionBusiness captionBusiness2 = new CaptionBusiness("SEARCH_ENTRANCE_CAPTION", 1, "search_entrance_caption");
        SEARCH_ENTRANCE_CAPTION = captionBusiness2;
        CaptionBusiness[] captionBusinessArr = {captionBusiness, captionBusiness2};
        $VALUES = captionBusinessArr;
        $ENTRIES = EnumEntriesKt.enumEntries(captionBusinessArr);
    }

    public static CaptionBusiness valueOf(String str) {
        return (CaptionBusiness) Enum.valueOf(CaptionBusiness.class, str);
    }

    public CaptionBusiness(String str, int i, String str2) {
        this.id = str2;
    }
}
