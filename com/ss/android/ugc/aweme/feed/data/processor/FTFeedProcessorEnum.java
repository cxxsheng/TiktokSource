package com.ss.android.ugc.aweme.feed.data.processor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class FTFeedProcessorEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FTFeedProcessorEnum[] $VALUES;
    public static final FTFeedProcessorEnum FT_FEED_ALIEN_CARD_PROCESSOR;
    public static final FTFeedProcessorEnum FT_FEED_AWEME_REPETITION_PROCESSOR;
    public static final FTFeedProcessorEnum FT_FEED_CACHE_PROCESSOR;
    public static final FTFeedProcessorEnum FT_FEED_CLOSE_FRIENDS_PROCESSOR;
    public static final FTFeedProcessorEnum FT_FEED_COMMON_REQUEST_PARAM_PROCESSOR;
    public static final FTFeedProcessorEnum FT_FEED_LEGOU_PROCESSOR;
    public static final FTFeedProcessorEnum FT_FEED_PERSONAL_PROCESSOR;
    public static final FTFeedProcessorEnum FT_FEED_PRIVACY_PROCESSOR;
    public static final FTFeedProcessorEnum FT_FEED_RECOMMEND_BIG_CARD_PROCESSOR;
    public static final FTFeedProcessorEnum FT_FEED_REDUCE_RECOMMEND_PROCESSOR;
    public final String id;

    public static EnumEntries<FTFeedProcessorEnum> getEntries() {
        return $ENTRIES;
    }

    public final String getId() {
        return this.id;
    }

    public static FTFeedProcessorEnum[] values() {
        return (FTFeedProcessorEnum[]) $VALUES.clone();
    }

    static {
        FTFeedProcessorEnum fTFeedProcessorEnum = new FTFeedProcessorEnum("FT_FEED_ALIEN_CARD_PROCESSOR", 0, "FTFeedAlienCardProcessor");
        FT_FEED_ALIEN_CARD_PROCESSOR = fTFeedProcessorEnum;
        FTFeedProcessorEnum fTFeedProcessorEnum2 = new FTFeedProcessorEnum("FT_FEED_AWEME_REPETITION_PROCESSOR", 1, "FTFeedAwemeRepetitionProcessor");
        FT_FEED_AWEME_REPETITION_PROCESSOR = fTFeedProcessorEnum2;
        FTFeedProcessorEnum fTFeedProcessorEnum3 = new FTFeedProcessorEnum("FT_FEED_CACHE_PROCESSOR", 2, "FTFeedCacheProcessor");
        FT_FEED_CACHE_PROCESSOR = fTFeedProcessorEnum3;
        FTFeedProcessorEnum fTFeedProcessorEnum4 = new FTFeedProcessorEnum("FT_FEED_CLOSE_FRIENDS_PROCESSOR", 3, "FTFeedCloseFriendsProcessor");
        FT_FEED_CLOSE_FRIENDS_PROCESSOR = fTFeedProcessorEnum4;
        FTFeedProcessorEnum fTFeedProcessorEnum5 = new FTFeedProcessorEnum("FT_FEED_COMMON_REQUEST_PARAM_PROCESSOR", 4, "FTFeedCommonRequestParamProcessor");
        FT_FEED_COMMON_REQUEST_PARAM_PROCESSOR = fTFeedProcessorEnum5;
        FTFeedProcessorEnum fTFeedProcessorEnum6 = new FTFeedProcessorEnum("FT_FEED_LEGOU_PROCESSOR", 5, "FTFeedLegouProcessor");
        FT_FEED_LEGOU_PROCESSOR = fTFeedProcessorEnum6;
        FTFeedProcessorEnum fTFeedProcessorEnum7 = new FTFeedProcessorEnum("FT_FEED_PERSONAL_PROCESSOR", 6, "FTFeedPersonalProcessor");
        FT_FEED_PERSONAL_PROCESSOR = fTFeedProcessorEnum7;
        FTFeedProcessorEnum fTFeedProcessorEnum8 = new FTFeedProcessorEnum("FT_FEED_PRIVACY_PROCESSOR", 7, "FTFeedPrivacyProcessor");
        FT_FEED_PRIVACY_PROCESSOR = fTFeedProcessorEnum8;
        FTFeedProcessorEnum fTFeedProcessorEnum9 = new FTFeedProcessorEnum("FT_FEED_RECOMMEND_BIG_CARD_PROCESSOR", 8, "FTFeedRecommendBigCardProcessor");
        FT_FEED_RECOMMEND_BIG_CARD_PROCESSOR = fTFeedProcessorEnum9;
        FTFeedProcessorEnum fTFeedProcessorEnum10 = new FTFeedProcessorEnum("FT_FEED_REDUCE_RECOMMEND_PROCESSOR", 9, "FTFeedReduceRecommendProcessor");
        FT_FEED_REDUCE_RECOMMEND_PROCESSOR = fTFeedProcessorEnum10;
        FTFeedProcessorEnum[] fTFeedProcessorEnumArr = {fTFeedProcessorEnum, fTFeedProcessorEnum2, fTFeedProcessorEnum3, fTFeedProcessorEnum4, fTFeedProcessorEnum5, fTFeedProcessorEnum6, fTFeedProcessorEnum7, fTFeedProcessorEnum8, fTFeedProcessorEnum9, fTFeedProcessorEnum10};
        $VALUES = fTFeedProcessorEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fTFeedProcessorEnumArr);
    }

    public static FTFeedProcessorEnum valueOf(String str) {
        return (FTFeedProcessorEnum) Enum.valueOf(FTFeedProcessorEnum.class, str);
    }

    public FTFeedProcessorEnum(String str, int i, String str2) {
        this.id = str2;
    }
}
