package com.ss.android.ugc.aweme.album.als;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class AlbumState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AlbumState[] $VALUES;
    public static final AlbumState CLOSE;
    public static final AlbumState OPEN;

    public static EnumEntries<AlbumState> getEntries() {
        return $ENTRIES;
    }

    public static AlbumState[] values() {
        return (AlbumState[]) $VALUES.clone();
    }

    static {
        AlbumState albumState = new AlbumState("OPEN", 0);
        OPEN = albumState;
        AlbumState albumState2 = new AlbumState("CLOSE", 1);
        CLOSE = albumState2;
        AlbumState[] albumStateArr = {albumState, albumState2};
        $VALUES = albumStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(albumStateArr);
    }

    public static AlbumState valueOf(String str) {
        return (AlbumState) Enum.valueOf(AlbumState.class, str);
    }

    public AlbumState(String str, int i) {
    }
}
