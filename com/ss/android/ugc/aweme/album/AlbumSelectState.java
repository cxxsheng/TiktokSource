package com.ss.android.ugc.aweme.album;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AlbumSelectState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AlbumSelectState[] $VALUES;
    public static final AlbumSelectState DEFAULT;
    public static final AlbumSelectState ONLY_MULTI_PHOTO;
    public static final AlbumSelectState ONLY_MULTI_VIDEO;
    public static final AlbumSelectState ONLY_SINGLE_PHOTO;
    public static final AlbumSelectState ONLY_SINGLE_VIDEO;
    public static final AlbumSelectState SINGLE_PHOTO_AND_VIDEO;
    public static final AlbumSelectState VIDEO_OR_PHOTOS_MUTEX;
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
        AlbumSelectState albumSelectState = new AlbumSelectState("DEFAULT", 0, 10);
        DEFAULT = albumSelectState;
        AlbumSelectState albumSelectState2 = new AlbumSelectState("ONLY_MULTI_PHOTO", 1, 2);
        ONLY_MULTI_PHOTO = albumSelectState2;
        AlbumSelectState albumSelectState3 = new AlbumSelectState("ONLY_SINGLE_PHOTO", 2, 1);
        ONLY_SINGLE_PHOTO = albumSelectState3;
        AlbumSelectState albumSelectState4 = new AlbumSelectState("ONLY_MULTI_VIDEO", 3, 8);
        ONLY_MULTI_VIDEO = albumSelectState4;
        AlbumSelectState albumSelectState5 = new AlbumSelectState("ONLY_SINGLE_VIDEO", 4, 4);
        ONLY_SINGLE_VIDEO = albumSelectState5;
        AlbumSelectState albumSelectState6 = new AlbumSelectState("SINGLE_PHOTO_AND_VIDEO", 5, 5);
        SINGLE_PHOTO_AND_VIDEO = albumSelectState6;
        AlbumSelectState albumSelectState7 = new AlbumSelectState("VIDEO_OR_PHOTOS_MUTEX", 6, 26);
        VIDEO_OR_PHOTOS_MUTEX = albumSelectState7;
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
