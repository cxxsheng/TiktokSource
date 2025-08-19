package com.bytedance.android.livesdkapi.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class TabName {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TabName[] $VALUES;
    public static final TabName AUDIENCE_SING;
    public static final TabName EFFECT_MUSIC;
    public static final TabName MY_SONG;
    public static final TabName ORDERED_SONG;
    public static final TabName ORDER_SONG;
    public static final TabName UNKNOWN;
    public static final TabName WANT_LISTEN;
    public final String value;

    public static EnumEntries<TabName> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static TabName[] values() {
        return (TabName[]) $VALUES.clone();
    }

    static {
        TabName tabName = new TabName("ORDERED_SONG", 0, "ordered_song");
        ORDERED_SONG = tabName;
        TabName tabName2 = new TabName("ORDER_SONG", 1, "order_song");
        ORDER_SONG = tabName2;
        TabName tabName3 = new TabName("MY_SONG", 2, "my_song");
        MY_SONG = tabName3;
        TabName tabName4 = new TabName("WANT_LISTEN", 3, "want_listen");
        WANT_LISTEN = tabName4;
        TabName tabName5 = new TabName("AUDIENCE_SING", 4, "audience_sing");
        AUDIENCE_SING = tabName5;
        TabName tabName6 = new TabName("EFFECT_MUSIC", 5, "effect_music");
        EFFECT_MUSIC = tabName6;
        TabName tabName7 = new TabName("UNKNOWN", 6, "");
        UNKNOWN = tabName7;
        TabName[] tabNameArr = {tabName, tabName2, tabName3, tabName4, tabName5, tabName6, tabName7};
        $VALUES = tabNameArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tabNameArr);
    }

    public static TabName valueOf(String str) {
        return (TabName) Enum.valueOf(TabName.class, str);
    }

    public TabName(String str, int i, String str2) {
        this.value = str2;
    }
}
