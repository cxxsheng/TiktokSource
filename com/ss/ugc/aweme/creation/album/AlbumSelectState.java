package com.ss.ugc.aweme.creation.album;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AlbumSelectState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AlbumSelectState[] $VALUES;
    public static final AlbumSelectState ALBUM_SELECT_STATE_DEFAULT;
    public static final AlbumSelectState ALBUM_SELECT_STATE_MULTI_PHOTO_AND_VIDEO;
    public static final AlbumSelectState ALBUM_SELECT_STATE_ONLY_MULTI_PHOTO;
    public static final AlbumSelectState ALBUM_SELECT_STATE_ONLY_MULTI_VIDEO;
    public static final AlbumSelectState ALBUM_SELECT_STATE_ONLY_SINGLE_PHOTO;
    public static final AlbumSelectState ALBUM_SELECT_STATE_ONLY_SINGLE_VIDEO;
    public static final AlbumSelectState ALBUM_SELECT_STATE_SINGLE_PHOTO_AND_VIDEO;
    public final int value;

    public static EnumEntries<AlbumSelectState> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AlbumSelectState[] values() {
        return (AlbumSelectState[]) $VALUES.clone();
    }

    static {
        AlbumSelectState albumSelectState = new AlbumSelectState("ALBUM_SELECT_STATE_DEFAULT", 0, 1);
        ALBUM_SELECT_STATE_DEFAULT = albumSelectState;
        AlbumSelectState albumSelectState2 = new AlbumSelectState("ALBUM_SELECT_STATE_ONLY_MULTI_PHOTO", 1, 2);
        ALBUM_SELECT_STATE_ONLY_MULTI_PHOTO = albumSelectState2;
        AlbumSelectState albumSelectState3 = new AlbumSelectState("ALBUM_SELECT_STATE_ONLY_MULTI_VIDEO", 2, 3);
        ALBUM_SELECT_STATE_ONLY_MULTI_VIDEO = albumSelectState3;
        AlbumSelectState albumSelectState4 = new AlbumSelectState("ALBUM_SELECT_STATE_ONLY_SINGLE_PHOTO", 3, 4);
        ALBUM_SELECT_STATE_ONLY_SINGLE_PHOTO = albumSelectState4;
        AlbumSelectState albumSelectState5 = new AlbumSelectState("ALBUM_SELECT_STATE_ONLY_SINGLE_VIDEO", 4, 5);
        ALBUM_SELECT_STATE_ONLY_SINGLE_VIDEO = albumSelectState5;
        AlbumSelectState albumSelectState6 = new AlbumSelectState("ALBUM_SELECT_STATE_SINGLE_PHOTO_AND_VIDEO", 5, 6);
        ALBUM_SELECT_STATE_SINGLE_PHOTO_AND_VIDEO = albumSelectState6;
        AlbumSelectState albumSelectState7 = new AlbumSelectState("ALBUM_SELECT_STATE_MULTI_PHOTO_AND_VIDEO", 6, 7);
        ALBUM_SELECT_STATE_MULTI_PHOTO_AND_VIDEO = albumSelectState7;
        AlbumSelectState[] albumSelectStateArr = {albumSelectState, albumSelectState2, albumSelectState3, albumSelectState4, albumSelectState5, albumSelectState6, albumSelectState7};
        $VALUES = albumSelectStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(albumSelectStateArr);
    }

    public static AlbumSelectState valueOf(String str) {
        return (AlbumSelectState) Enum.valueOf(AlbumSelectState.class, str);
    }

    public AlbumSelectState(String str, int i, int i2) {
        this.value = i2;
    }
}
