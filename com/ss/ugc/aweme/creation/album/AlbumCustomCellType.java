package com.ss.ugc.aweme.creation.album;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class AlbumCustomCellType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AlbumCustomCellType[] $VALUES;

    @SerializedName(ProfileManager.VERSION)
    public static final AlbumCustomCellType RECORD_ENTRANCE;
    public final int value;

    public static EnumEntries<AlbumCustomCellType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AlbumCustomCellType[] values() {
        return (AlbumCustomCellType[]) $VALUES.clone();
    }

    static {
        AlbumCustomCellType albumCustomCellType = new AlbumCustomCellType("RECORD_ENTRANCE", 0, 1);
        RECORD_ENTRANCE = albumCustomCellType;
        AlbumCustomCellType[] albumCustomCellTypeArr = {albumCustomCellType};
        $VALUES = albumCustomCellTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(albumCustomCellTypeArr);
    }

    public static AlbumCustomCellType valueOf(String str) {
        return (AlbumCustomCellType) Enum.valueOf(AlbumCustomCellType.class, str);
    }

    public AlbumCustomCellType(String str, int i, int i2) {
        this.value = i2;
    }
}
