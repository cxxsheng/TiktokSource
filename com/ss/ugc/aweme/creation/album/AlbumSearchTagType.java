package com.ss.ugc.aweme.creation.album;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AlbumSearchTagType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AlbumSearchTagType[] $VALUES;

    @SerializedName("3")
    public static final AlbumSearchTagType JSON;

    @SerializedName("2")
    public static final AlbumSearchTagType KEY_WORDS;

    @SerializedName(ProfileManager.VERSION)
    public static final AlbumSearchTagType TEXT;
    public final int value;

    public static EnumEntries<AlbumSearchTagType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AlbumSearchTagType[] values() {
        return (AlbumSearchTagType[]) $VALUES.clone();
    }

    static {
        AlbumSearchTagType albumSearchTagType = new AlbumSearchTagType("TEXT", 0, 1);
        TEXT = albumSearchTagType;
        AlbumSearchTagType albumSearchTagType2 = new AlbumSearchTagType("KEY_WORDS", 1, 2);
        KEY_WORDS = albumSearchTagType2;
        AlbumSearchTagType albumSearchTagType3 = new AlbumSearchTagType("JSON", 2, 3);
        JSON = albumSearchTagType3;
        AlbumSearchTagType[] albumSearchTagTypeArr = {albumSearchTagType, albumSearchTagType2, albumSearchTagType3};
        $VALUES = albumSearchTagTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(albumSearchTagTypeArr);
    }

    public static AlbumSearchTagType valueOf(String str) {
        return (AlbumSearchTagType) Enum.valueOf(AlbumSearchTagType.class, str);
    }

    public AlbumSearchTagType(String str, int i, int i2) {
        this.value = i2;
    }
}
