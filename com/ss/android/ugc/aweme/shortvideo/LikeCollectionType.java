package com.ss.android.ugc.aweme.shortvideo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class LikeCollectionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LikeCollectionType[] $VALUES;
    public static final LikeCollectionType COLLECTION_FLASH_MOB;
    public static final LikeCollectionType COLLECTION_MUSIC;
    public static final LikeCollectionType COLLECTION_MV;
    public static final LikeCollectionType COLLECTION_PROP;
    public static final LikeCollectionType COLLECTION_VIDEO;
    public static final LikeCollectionType DEFAULT_TYPE;
    public static final LikeCollectionType LIKE_VIDEO;
    public final String previousTabDesc;
    public final int type;

    public static EnumEntries<LikeCollectionType> getEntries() {
        return $ENTRIES;
    }

    public final String getPreviousTabDesc() {
        return this.previousTabDesc;
    }

    public final int getType() {
        return this.type;
    }

    public static LikeCollectionType[] values() {
        return (LikeCollectionType[]) $VALUES.clone();
    }

    static {
        LikeCollectionType likeCollectionType = new LikeCollectionType("DEFAULT_TYPE", 0, -1, "");
        DEFAULT_TYPE = likeCollectionType;
        LikeCollectionType likeCollectionType2 = new LikeCollectionType("LIKE_VIDEO", 1, 0, "");
        LIKE_VIDEO = likeCollectionType2;
        LikeCollectionType likeCollectionType3 = new LikeCollectionType("COLLECTION_VIDEO", 2, 1, "");
        COLLECTION_VIDEO = likeCollectionType3;
        LikeCollectionType likeCollectionType4 = new LikeCollectionType("COLLECTION_MUSIC", 3, 2, "collection_music");
        COLLECTION_MUSIC = likeCollectionType4;
        LikeCollectionType likeCollectionType5 = new LikeCollectionType("COLLECTION_PROP", 4, 3, "collection_prop");
        COLLECTION_PROP = likeCollectionType5;
        LikeCollectionType likeCollectionType6 = new LikeCollectionType("COLLECTION_FLASH_MOB", 5, 4, "collection_flash_mob");
        COLLECTION_FLASH_MOB = likeCollectionType6;
        LikeCollectionType likeCollectionType7 = new LikeCollectionType("COLLECTION_MV", 6, 5, "collection_mv");
        COLLECTION_MV = likeCollectionType7;
        LikeCollectionType[] likeCollectionTypeArr = {likeCollectionType, likeCollectionType2, likeCollectionType3, likeCollectionType4, likeCollectionType5, likeCollectionType6, likeCollectionType7};
        $VALUES = likeCollectionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(likeCollectionTypeArr);
    }

    public static LikeCollectionType valueOf(String str) {
        return (LikeCollectionType) Enum.valueOf(LikeCollectionType.class, str);
    }

    public LikeCollectionType(String str, int i, int i2, String str2) {
        this.type = i2;
        this.previousTabDesc = str2;
    }
}
