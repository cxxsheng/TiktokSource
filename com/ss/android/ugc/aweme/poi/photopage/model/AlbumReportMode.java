package com.ss.android.ugc.aweme.poi.photopage.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AlbumReportMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AlbumReportMode[] $VALUES;
    public static final AlbumReportMode CLOSE;
    public static final AlbumReportMode OPEN;
    public final int value;

    public static EnumEntries<AlbumReportMode> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AlbumReportMode[] values() {
        return (AlbumReportMode[]) $VALUES.clone();
    }

    static {
        AlbumReportMode albumReportMode = new AlbumReportMode("OPEN", 0, 1);
        OPEN = albumReportMode;
        AlbumReportMode albumReportMode2 = new AlbumReportMode("CLOSE", 1, 2);
        CLOSE = albumReportMode2;
        AlbumReportMode[] albumReportModeArr = {albumReportMode, albumReportMode2};
        $VALUES = albumReportModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(albumReportModeArr);
    }

    public static AlbumReportMode valueOf(String str) {
        return (AlbumReportMode) Enum.valueOf(AlbumReportMode.class, str);
    }

    public AlbumReportMode(String str, int i, int i2) {
        this.value = i2;
    }
}
