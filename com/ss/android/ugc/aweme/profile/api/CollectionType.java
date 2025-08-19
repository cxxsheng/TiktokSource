package com.ss.android.ugc.aweme.profile.api;

import X.C19269910Kg;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class CollectionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CollectionType[] $VALUES;
    public static final CollectionType AnchorMediumCollectionType;
    public static final CollectionType AwemeCollectionType;
    public static final CollectionType BookCollectionType;
    public static final CollectionType ChallengeCollectionType;
    public static final CollectionType CloudGameCollectionType;
    public static final CollectionType ComicCollectionType;
    public static final C19269910Kg Companion;
    public static final CollectionType EffectTemplateCollectionType;
    public static final CollectionType FavoriteCollectionType;
    public static final CollectionType FavoriteFollowedCollectionType;
    public static final CollectionType FlashMobCollectionType;
    public static final CollectionType GoodsCollectionType;
    public static final CollectionType GrouponCollectionType;
    public static final CollectionType MicroAppCollectionType;
    public static final CollectionType MixCollectionType;
    public static final CollectionType MusicCollectionType;
    public static final CollectionType PoiCollectionType;
    public static final CollectionType SeriesCollectionType;
    public static final CollectionType SicilyShootPositionCollectionType;
    public static final CollectionType StickerCollectionType;
    public static final CollectionType TemplateCollectionType;
    public static final CollectionType UnSupport;
    public static final Map<Integer, CollectionType> clientTypeMap;
    public static final Map<Integer, CollectionType> serverTypeMap;
    public final int clientType;
    public final int serverType;
    public final String tabKeyWord;

    public static EnumEntries<CollectionType> getEntries() {
        return $ENTRIES;
    }

    public final int getClientType() {
        return this.clientType;
    }

    public final int getServerType() {
        return this.serverType;
    }

    public final String getTabKeyWord() {
        return this.tabKeyWord;
    }

    public static CollectionType[] values() {
        return (CollectionType[]) $VALUES.clone();
    }

    static {
        CollectionType collectionType = new CollectionType("UnSupport", 0, -1, -1, "un_support");
        UnSupport = collectionType;
        CollectionType collectionType2 = new CollectionType("MusicCollectionType", 1, 1, 5, "music");
        MusicCollectionType = collectionType2;
        CollectionType collectionType3 = new CollectionType("AwemeCollectionType", 2, 2, 0, "aweme");
        AwemeCollectionType = collectionType3;
        CollectionType collectionType4 = new CollectionType("ChallengeCollectionType", 3, 3, 4, "challenge");
        ChallengeCollectionType = collectionType4;
        CollectionType collectionType5 = new CollectionType("PoiCollectionType", 4, 4, 2, "poi");
        PoiCollectionType = collectionType5;
        CollectionType collectionType6 = new CollectionType("StickerCollectionType", 5, 5, 6, "sticker");
        StickerCollectionType = collectionType6;
        CollectionType collectionType7 = new CollectionType("GoodsCollectionType", 6, 6, 3, "shop");
        GoodsCollectionType = collectionType7;
        CollectionType collectionType8 = new CollectionType("MixCollectionType", 7, 7, 1, "mix");
        MixCollectionType = collectionType8;
        CollectionType collectionType9 = new CollectionType("MicroAppCollectionType", 8, 8, 8, "micro");
        MicroAppCollectionType = collectionType9;
        CollectionType collectionType10 = new CollectionType("AnchorMediumCollectionType", 9, 9, 7, UGCMonitor.TYPE_VIDEO);
        AnchorMediumCollectionType = collectionType10;
        CollectionType collectionType11 = new CollectionType("SeriesCollectionType", 10, 10, 9, "playlet");
        SeriesCollectionType = collectionType11;
        CollectionType collectionType12 = new CollectionType("CloudGameCollectionType", 11, 11, 10, "cloud_game");
        CloudGameCollectionType = collectionType12;
        CollectionType collectionType13 = new CollectionType("BookCollectionType", 12, 12, 11, "novel");
        BookCollectionType = collectionType13;
        CollectionType collectionType14 = new CollectionType("FavoriteCollectionType", 13, 14, 13, "mine");
        FavoriteCollectionType = collectionType14;
        CollectionType collectionType15 = new CollectionType("TemplateCollectionType", 14, 15, 15, "template");
        TemplateCollectionType = collectionType15;
        CollectionType collectionType16 = new CollectionType("FavoriteFollowedCollectionType", 15, 16, 16, "follow");
        FavoriteFollowedCollectionType = collectionType16;
        CollectionType collectionType17 = new CollectionType("ComicCollectionType", 16, 17, 17, "comic");
        ComicCollectionType = collectionType17;
        CollectionType collectionType18 = new CollectionType("GrouponCollectionType", 17, 18, 18, "groupon");
        GrouponCollectionType = collectionType18;
        CollectionType collectionType19 = new CollectionType("FlashMobCollectionType", 18, 21, 21, "flash_mob");
        FlashMobCollectionType = collectionType19;
        CollectionType collectionType20 = new CollectionType("SicilyShootPositionCollectionType", 19, 23, 23, "shoot_position");
        SicilyShootPositionCollectionType = collectionType20;
        CollectionType collectionType21 = new CollectionType("EffectTemplateCollectionType", 20, 22, 22, "sticker_and_mv");
        EffectTemplateCollectionType = collectionType21;
        CollectionType[] collectionTypeArr = {collectionType, collectionType2, collectionType3, collectionType4, collectionType5, collectionType6, collectionType7, collectionType8, collectionType9, collectionType10, collectionType11, collectionType12, collectionType13, collectionType14, collectionType15, collectionType16, collectionType17, collectionType18, collectionType19, collectionType20, collectionType21};
        $VALUES = collectionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(collectionTypeArr);
        Companion = new C19269910Kg();
        CollectionType[] collectionTypeArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(collectionTypeArrValues.length), 16));
        for (CollectionType collectionType22 : collectionTypeArrValues) {
            linkedHashMap.put(Integer.valueOf(collectionType22.serverType), collectionType22);
        }
        serverTypeMap = linkedHashMap;
        CollectionType[] collectionTypeArrValues2 = values();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(collectionTypeArrValues2.length), 16));
        for (CollectionType collectionType23 : collectionTypeArrValues2) {
            linkedHashMap2.put(Integer.valueOf(collectionType23.clientType), collectionType23);
        }
        clientTypeMap = linkedHashMap2;
    }

    public static CollectionType valueOf(String str) {
        return (CollectionType) Enum.valueOf(CollectionType.class, str);
    }

    public CollectionType(String str, int i, int i2, int i3, String str2) {
        this.serverType = i2;
        this.clientType = i3;
        this.tabKeyWord = str2;
    }
}
