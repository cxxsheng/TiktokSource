package com.ss.ugc.android.editor.components.base.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class AlbumPickType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AlbumPickType[] $VALUES;
    public static final AlbumPickType ADD;
    public static final AlbumPickType REPLACE;
    public static final AlbumPickType SELECT;

    public static EnumEntries<AlbumPickType> getEntries() {
        return $ENTRIES;
    }

    public static AlbumPickType[] values() {
        return (AlbumPickType[]) $VALUES.clone();
    }

    static {
        AlbumPickType albumPickType = new AlbumPickType("SELECT", 0);
        SELECT = albumPickType;
        AlbumPickType albumPickType2 = new AlbumPickType("ADD", 1);
        ADD = albumPickType2;
        AlbumPickType albumPickType3 = new AlbumPickType("REPLACE", 2);
        REPLACE = albumPickType3;
        AlbumPickType[] albumPickTypeArr = {albumPickType, albumPickType2, albumPickType3};
        $VALUES = albumPickTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(albumPickTypeArr);
    }

    public static AlbumPickType valueOf(String str) {
        return (AlbumPickType) Enum.valueOf(AlbumPickType.class, str);
    }

    public AlbumPickType(String str, int i) {
    }
}
