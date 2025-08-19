package com.ss.android.ugc.aweme.memories.cloudalbum.foundation;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class AlbumType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AlbumType[] $VALUES;
    public static final AlbumType CHOSEN_ALBUM;
    public static final AlbumType NEW_CREATED_ALBUM;
    public static final AlbumType ORIGINAL_ALBUM;

    public static EnumEntries<AlbumType> getEntries() {
        return $ENTRIES;
    }

    public static AlbumType[] values() {
        return (AlbumType[]) $VALUES.clone();
    }

    static {
        AlbumType albumType = new AlbumType("CHOSEN_ALBUM", 0);
        CHOSEN_ALBUM = albumType;
        AlbumType albumType2 = new AlbumType("ORIGINAL_ALBUM", 1);
        ORIGINAL_ALBUM = albumType2;
        AlbumType albumType3 = new AlbumType("NEW_CREATED_ALBUM", 2);
        NEW_CREATED_ALBUM = albumType3;
        AlbumType[] albumTypeArr = {albumType, albumType2, albumType3};
        $VALUES = albumTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(albumTypeArr);
    }

    public static AlbumType valueOf(String str) {
        return (AlbumType) Enum.valueOf(AlbumType.class, str);
    }

    public AlbumType(String str, int i) {
    }
}
