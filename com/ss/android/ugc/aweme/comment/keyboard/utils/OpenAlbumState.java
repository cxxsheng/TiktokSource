package com.ss.android.ugc.aweme.comment.keyboard.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class OpenAlbumState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OpenAlbumState[] $VALUES;
    public static final OpenAlbumState Close;
    public static final OpenAlbumState Start;

    public static EnumEntries<OpenAlbumState> getEntries() {
        return $ENTRIES;
    }

    public static OpenAlbumState[] values() {
        return (OpenAlbumState[]) $VALUES.clone();
    }

    static {
        OpenAlbumState openAlbumState = new OpenAlbumState("Start", 0);
        Start = openAlbumState;
        OpenAlbumState openAlbumState2 = new OpenAlbumState("Close", 1);
        Close = openAlbumState2;
        OpenAlbumState[] openAlbumStateArr = {openAlbumState, openAlbumState2};
        $VALUES = openAlbumStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(openAlbumStateArr);
    }

    public static OpenAlbumState valueOf(String str) {
        return (OpenAlbumState) Enum.valueOf(OpenAlbumState.class, str);
    }

    public OpenAlbumState(String str, int i) {
    }
}
