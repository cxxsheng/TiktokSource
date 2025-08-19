package com.ss.android.ugc.pendant.feed_vv_style;

import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class FeedVVType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedVVType[] $VALUES;
    public static final FeedVVType AD;
    public static final FeedVVType LIFE;
    public static final FeedVVType NONE;
    public static final FeedVVType NORMAL;
    public static final FeedVVType PLAYLET;
    public final String type;

    public static EnumEntries<FeedVVType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static FeedVVType[] values() {
        return (FeedVVType[]) $VALUES.clone();
    }

    static {
        FeedVVType feedVVType = new FeedVVType("NONE", 0, "none");
        NONE = feedVVType;
        FeedVVType feedVVType2 = new FeedVVType("NORMAL", 1, LiveAudienceAvatarConfig.DEFAULT);
        NORMAL = feedVVType2;
        FeedVVType feedVVType3 = new FeedVVType("AD", 2, "ad");
        AD = feedVVType3;
        FeedVVType feedVVType4 = new FeedVVType("PLAYLET", 3, "playlet");
        PLAYLET = feedVVType4;
        FeedVVType feedVVType5 = new FeedVVType("LIFE", 4, "life");
        LIFE = feedVVType5;
        FeedVVType[] feedVVTypeArr = {feedVVType, feedVVType2, feedVVType3, feedVVType4, feedVVType5};
        $VALUES = feedVVTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedVVTypeArr);
    }

    public static FeedVVType valueOf(String str) {
        return (FeedVVType) Enum.valueOf(FeedVVType.class, str);
    }

    public FeedVVType(String str, int i, String str2) {
        this.type = str2;
    }
}
