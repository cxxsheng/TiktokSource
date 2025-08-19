package com.ss.android.ugc.aweme.services.composer.feature.album;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AlbumItemIconMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AlbumItemIconMode[] $VALUES;
    public final int value;
    public static final AlbumItemIconMode MODE_ICON_TICK = new AlbumItemIconMode("MODE_ICON_TICK", 0, 0);
    public static final AlbumItemIconMode MODE_ICON_NUMBER = new AlbumItemIconMode("MODE_ICON_NUMBER", 1, 1);
    public static final AlbumItemIconMode MODE_ICON_REPEAT = new AlbumItemIconMode("MODE_ICON_REPEAT", 2, 2);

    public static final /* synthetic */ AlbumItemIconMode[] $values() {
        return new AlbumItemIconMode[]{MODE_ICON_TICK, MODE_ICON_NUMBER, MODE_ICON_REPEAT};
    }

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
        AlbumItemIconMode[] albumItemIconModeArr$values = $values();
        $VALUES = albumItemIconModeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(albumItemIconModeArr$values);
    }

    public static AlbumItemIconMode valueOf(String str) {
        return (AlbumItemIconMode) Enum.valueOf(AlbumItemIconMode.class, str);
    }

    public AlbumItemIconMode(String str, int i, int i2) {
        this.value = i2;
    }
}
