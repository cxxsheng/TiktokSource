package com.bytedance.novel.open_novel_impl.feed.xtab.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes43.dex */
public final class TabID {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TabID[] $VALUES;
    public static final TabID AUDIO;
    public static final TabID COMIC;
    public static final TabID NONE;
    public static final TabID NOVEL;
    public final String value;

    public static EnumEntries<TabID> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static TabID[] values() {
        return (TabID[]) $VALUES.clone();
    }

    static {
        TabID tabID = new TabID("AUDIO", 0, "audio");
        AUDIO = tabID;
        TabID tabID2 = new TabID("NOVEL", 1, "novel");
        NOVEL = tabID2;
        TabID tabID3 = new TabID("COMIC", 2, "comic");
        COMIC = tabID3;
        TabID tabID4 = new TabID("NONE", 3, "none");
        NONE = tabID4;
        TabID[] tabIDArr = {tabID, tabID2, tabID3, tabID4};
        $VALUES = tabIDArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tabIDArr);
    }

    public static TabID valueOf(String str) {
        return (TabID) Enum.valueOf(TabID.class, str);
    }

    public TabID(String str, int i, String str2) {
        this.value = str2;
    }
}
