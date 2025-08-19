package com.ss.android.ugc.aweme.ad.base.adviewcontroller;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class MusicClickArea {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MusicClickArea[] $VALUES;
    public static final MusicClickArea ICON;
    public static final MusicClickArea TITLE;
    public final String AREA;

    public static EnumEntries<MusicClickArea> getEntries() {
        return $ENTRIES;
    }

    public final String getAREA() {
        return this.AREA;
    }

    public static MusicClickArea[] values() {
        return (MusicClickArea[]) $VALUES.clone();
    }

    static {
        MusicClickArea musicClickArea = new MusicClickArea("TITLE", 0, "music_title");
        TITLE = musicClickArea;
        MusicClickArea musicClickArea2 = new MusicClickArea("ICON", 1, "music_icon");
        ICON = musicClickArea2;
        MusicClickArea[] musicClickAreaArr = {musicClickArea, musicClickArea2};
        $VALUES = musicClickAreaArr;
        $ENTRIES = EnumEntriesKt.enumEntries(musicClickAreaArr);
    }

    public static MusicClickArea valueOf(String str) {
        return (MusicClickArea) Enum.valueOf(MusicClickArea.class, str);
    }

    public MusicClickArea(String str, int i, String str2) {
        this.AREA = str2;
    }
}
