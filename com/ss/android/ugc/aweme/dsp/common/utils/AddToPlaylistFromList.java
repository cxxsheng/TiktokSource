package com.ss.android.ugc.aweme.dsp.common.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class AddToPlaylistFromList {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AddToPlaylistFromList[] $VALUES;
    public static final AddToPlaylistFromList DSP_RECOMMEND;
    public static final AddToPlaylistFromList MY_FAVORITE;
    public static final AddToPlaylistFromList SEARCH_RESULT;
    public final String from;

    public static EnumEntries<AddToPlaylistFromList> getEntries() {
        return $ENTRIES;
    }

    public final String getFrom() {
        return this.from;
    }

    public static AddToPlaylistFromList[] values() {
        return (AddToPlaylistFromList[]) $VALUES.clone();
    }

    static {
        AddToPlaylistFromList addToPlaylistFromList = new AddToPlaylistFromList("MY_FAVORITE", 0, "my_fav");
        MY_FAVORITE = addToPlaylistFromList;
        AddToPlaylistFromList addToPlaylistFromList2 = new AddToPlaylistFromList("DSP_RECOMMEND", 1, "dsp_recommend");
        DSP_RECOMMEND = addToPlaylistFromList2;
        AddToPlaylistFromList addToPlaylistFromList3 = new AddToPlaylistFromList("SEARCH_RESULT", 2, "search_result");
        SEARCH_RESULT = addToPlaylistFromList3;
        AddToPlaylistFromList[] addToPlaylistFromListArr = {addToPlaylistFromList, addToPlaylistFromList2, addToPlaylistFromList3};
        $VALUES = addToPlaylistFromListArr;
        $ENTRIES = EnumEntriesKt.enumEntries(addToPlaylistFromListArr);
    }

    public static AddToPlaylistFromList valueOf(String str) {
        return (AddToPlaylistFromList) Enum.valueOf(AddToPlaylistFromList.class, str);
    }

    public AddToPlaylistFromList(String str, int i, String str2) {
        this.from = str2;
    }
}
