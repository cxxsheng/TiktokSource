package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class FeatureWedgeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeatureWedgeType[] $VALUES;
    public static final FeatureWedgeType POST;
    public static final FeatureWedgeType QUERY;

    public static EnumEntries<FeatureWedgeType> getEntries() {
        return $ENTRIES;
    }

    public static FeatureWedgeType[] values() {
        return (FeatureWedgeType[]) $VALUES.clone();
    }

    static {
        FeatureWedgeType featureWedgeType = new FeatureWedgeType("QUERY", 0);
        QUERY = featureWedgeType;
        FeatureWedgeType featureWedgeType2 = new FeatureWedgeType("POST", 1);
        POST = featureWedgeType2;
        FeatureWedgeType[] featureWedgeTypeArr = {featureWedgeType, featureWedgeType2};
        $VALUES = featureWedgeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(featureWedgeTypeArr);
    }

    public static FeatureWedgeType valueOf(String str) {
        return (FeatureWedgeType) Enum.valueOf(FeatureWedgeType.class, str);
    }

    public FeatureWedgeType(String str, int i) {
    }
}
