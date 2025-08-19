package com.ss.android.ugc.aweme.album;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AlbumItemIconMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AlbumItemIconMode[] $VALUES;
    public static final AlbumItemIconMode MODE_ICON_NUMBER;
    public static final AlbumItemIconMode MODE_ICON_REPEAT;
    public static final AlbumItemIconMode MODE_ICON_TICK;
    public final int value;

    public static EnumEntries<AlbumItemIconMode> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AlbumItemIconMode[] values() {
        return (AlbumItemIconMode[]) $VALUES.clone();
    }

    static {
        AlbumItemIconMode albumItemIconMode = new AlbumItemIconMode("MODE_ICON_TICK", 0, 0);
        MODE_ICON_TICK = albumItemIconMode;
        AlbumItemIconMode albumItemIconMode2 = new AlbumItemIconMode("MODE_ICON_NUMBER", 1, 1);
        MODE_ICON_NUMBER = albumItemIconMode2;
        AlbumItemIconMode albumItemIconMode3 = new AlbumItemIconMode("MODE_ICON_REPEAT", 2, 2);
        MODE_ICON_REPEAT = albumItemIconMode3;
        AlbumItemIconMode[] albumItemIconModeArr = {albumItemIconMode, albumItemIconMode2, albumItemIconMode3};
        $VALUES = albumItemIconModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(albumItemIconModeArr);
    }

    public static AlbumItemIconMode valueOf(String str) {
        return (AlbumItemIconMode) Enum.valueOf(AlbumItemIconMode.class, str);
    }

    public AlbumItemIconMode(String str, int i, int i2) {
        this.value = i2;
    }
}
