package com.ss.android.ugc.aweme.album.als.search.repository.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes32.dex */
public final class TagTypeSearchInfo {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TagTypeSearchInfo[] $VALUES;
    public static final TagTypeSearchInfo ALL;
    public static final TagTypeSearchInfo C1;
    public static final TagTypeSearchInfo C3;
    public static final TagTypeSearchInfo C300;
    public static final TagTypeSearchInfo RELATION;
    public static final TagTypeSearchInfo VIDEO_CLS;

    public static EnumEntries<TagTypeSearchInfo> getEntries() {
        return $ENTRIES;
    }

    public static TagTypeSearchInfo[] values() {
        return (TagTypeSearchInfo[]) $VALUES.clone();
    }

    static {
        TagTypeSearchInfo tagTypeSearchInfo = new TagTypeSearchInfo("ALL", 0);
        ALL = tagTypeSearchInfo;
        TagTypeSearchInfo tagTypeSearchInfo2 = new TagTypeSearchInfo("C1", 1);
        C1 = tagTypeSearchInfo2;
        TagTypeSearchInfo tagTypeSearchInfo3 = new TagTypeSearchInfo("RELATION", 2);
        RELATION = tagTypeSearchInfo3;
        TagTypeSearchInfo tagTypeSearchInfo4 = new TagTypeSearchInfo("C300", 3);
        C300 = tagTypeSearchInfo4;
        TagTypeSearchInfo tagTypeSearchInfo5 = new TagTypeSearchInfo("C3", 4);
        C3 = tagTypeSearchInfo5;
        TagTypeSearchInfo tagTypeSearchInfo6 = new TagTypeSearchInfo("VIDEO_CLS", 5);
        VIDEO_CLS = tagTypeSearchInfo6;
        TagTypeSearchInfo[] tagTypeSearchInfoArr = {tagTypeSearchInfo, tagTypeSearchInfo2, tagTypeSearchInfo3, tagTypeSearchInfo4, tagTypeSearchInfo5, tagTypeSearchInfo6};
        $VALUES = tagTypeSearchInfoArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tagTypeSearchInfoArr);
    }

    public static TagTypeSearchInfo valueOf(String str) {
        return (TagTypeSearchInfo) Enum.valueOf(TagTypeSearchInfo.class, str);
    }

    public TagTypeSearchInfo(String str, int i) {
    }
}
