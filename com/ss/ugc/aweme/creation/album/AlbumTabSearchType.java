package com.ss.ugc.aweme.creation.album;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AlbumTabSearchType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AlbumTabSearchType[] $VALUES;

    @SerializedName("3")
    public static final AlbumTabSearchType FACE_SEARCH;

    @SerializedName("2")
    public static final AlbumTabSearchType KEY_WORDS_SEARCH;

    @SerializedName(ProfileManager.VERSION)
    public static final AlbumTabSearchType TEXT_SEARCH;
    public final int value;

    public static EnumEntries<AlbumTabSearchType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AlbumTabSearchType[] values() {
        return (AlbumTabSearchType[]) $VALUES.clone();
    }

    static {
        AlbumTabSearchType albumTabSearchType = new AlbumTabSearchType("TEXT_SEARCH", 0, 1);
        TEXT_SEARCH = albumTabSearchType;
        AlbumTabSearchType albumTabSearchType2 = new AlbumTabSearchType("KEY_WORDS_SEARCH", 1, 2);
        KEY_WORDS_SEARCH = albumTabSearchType2;
        AlbumTabSearchType albumTabSearchType3 = new AlbumTabSearchType("FACE_SEARCH", 2, 3);
        FACE_SEARCH = albumTabSearchType3;
        AlbumTabSearchType[] albumTabSearchTypeArr = {albumTabSearchType, albumTabSearchType2, albumTabSearchType3};
        $VALUES = albumTabSearchTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(albumTabSearchTypeArr);
    }

    public static AlbumTabSearchType valueOf(String str) {
        return (AlbumTabSearchType) Enum.valueOf(AlbumTabSearchType.class, str);
    }

    public AlbumTabSearchType(String str, int i, int i2) {
        this.value = i2;
    }
}
