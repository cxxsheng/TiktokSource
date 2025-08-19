package com.ss.android.ugc.aweme.following.fans;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class FansToolsNoticeEntry {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FansToolsNoticeEntry[] $VALUES;
    public static final FansToolsNoticeEntry IM_FOLLOWER_MESSAGE;
    public static final FansToolsNoticeEntry RELATION_FOLLOW_LIST;
    public final String kevaKey;

    public static EnumEntries<FansToolsNoticeEntry> getEntries() {
        return $ENTRIES;
    }

    public final String getKevaKey() {
        return this.kevaKey;
    }

    public static FansToolsNoticeEntry[] values() {
        return (FansToolsNoticeEntry[]) $VALUES.clone();
    }

    static {
        FansToolsNoticeEntry fansToolsNoticeEntry = new FansToolsNoticeEntry("RELATION_FOLLOW_LIST", 0, "fans_list");
        RELATION_FOLLOW_LIST = fansToolsNoticeEntry;
        FansToolsNoticeEntry fansToolsNoticeEntry2 = new FansToolsNoticeEntry("IM_FOLLOWER_MESSAGE", 1, "im_fans");
        IM_FOLLOWER_MESSAGE = fansToolsNoticeEntry2;
        FansToolsNoticeEntry[] fansToolsNoticeEntryArr = {fansToolsNoticeEntry, fansToolsNoticeEntry2};
        $VALUES = fansToolsNoticeEntryArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fansToolsNoticeEntryArr);
    }

    public static FansToolsNoticeEntry valueOf(String str) {
        return (FansToolsNoticeEntry) Enum.valueOf(FansToolsNoticeEntry.class, str);
    }

    public FansToolsNoticeEntry(String str, int i, String str2) {
        this.kevaKey = str2;
    }
}
