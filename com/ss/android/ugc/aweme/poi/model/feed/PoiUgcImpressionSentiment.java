package com.ss.android.ugc.aweme.poi.model.feed;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class PoiUgcImpressionSentiment {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PoiUgcImpressionSentiment[] $VALUES;
    public static final PoiUgcImpressionSentiment POI_UGC_IMPRESSION_SENTIMENT_NEG;
    public static final PoiUgcImpressionSentiment POI_UGC_IMPRESSION_SENTIMENT_NEU;
    public static final PoiUgcImpressionSentiment POI_UGC_IMPRESSION_SENTIMENT_POS;
    public static final PoiUgcImpressionSentiment POI_UGC_IMPRESSION_SENTIMENT_UNKNOWN;
    public final int value;

    public static EnumEntries<PoiUgcImpressionSentiment> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PoiUgcImpressionSentiment[] values() {
        return (PoiUgcImpressionSentiment[]) $VALUES.clone();
    }

    static {
        PoiUgcImpressionSentiment poiUgcImpressionSentiment = new PoiUgcImpressionSentiment("POI_UGC_IMPRESSION_SENTIMENT_UNKNOWN", 0, 0);
        POI_UGC_IMPRESSION_SENTIMENT_UNKNOWN = poiUgcImpressionSentiment;
        PoiUgcImpressionSentiment poiUgcImpressionSentiment2 = new PoiUgcImpressionSentiment("POI_UGC_IMPRESSION_SENTIMENT_POS", 1, 1);
        POI_UGC_IMPRESSION_SENTIMENT_POS = poiUgcImpressionSentiment2;
        PoiUgcImpressionSentiment poiUgcImpressionSentiment3 = new PoiUgcImpressionSentiment("POI_UGC_IMPRESSION_SENTIMENT_NEG", 2, 2);
        POI_UGC_IMPRESSION_SENTIMENT_NEG = poiUgcImpressionSentiment3;
        PoiUgcImpressionSentiment poiUgcImpressionSentiment4 = new PoiUgcImpressionSentiment("POI_UGC_IMPRESSION_SENTIMENT_NEU", 3, 3);
        POI_UGC_IMPRESSION_SENTIMENT_NEU = poiUgcImpressionSentiment4;
        PoiUgcImpressionSentiment[] poiUgcImpressionSentimentArr = {poiUgcImpressionSentiment, poiUgcImpressionSentiment2, poiUgcImpressionSentiment3, poiUgcImpressionSentiment4};
        $VALUES = poiUgcImpressionSentimentArr;
        $ENTRIES = EnumEntriesKt.enumEntries(poiUgcImpressionSentimentArr);
    }

    public static PoiUgcImpressionSentiment valueOf(String str) {
        return (PoiUgcImpressionSentiment) Enum.valueOf(PoiUgcImpressionSentiment.class, str);
    }

    public PoiUgcImpressionSentiment(String str, int i, int i2) {
        this.value = i2;
    }
}
