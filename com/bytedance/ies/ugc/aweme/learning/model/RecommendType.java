package com.bytedance.ies.ugc.aweme.learning.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class RecommendType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RecommendType[] $VALUES;
    public static final RecommendType HIGHLIGHT;
    public static final RecommendType NORMAL;
    public final int type;

    public static EnumEntries<RecommendType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static RecommendType[] values() {
        return (RecommendType[]) $VALUES.clone();
    }

    static {
        RecommendType recommendType = new RecommendType("NORMAL", 0, 1);
        NORMAL = recommendType;
        RecommendType recommendType2 = new RecommendType("HIGHLIGHT", 1, 2);
        HIGHLIGHT = recommendType2;
        RecommendType[] recommendTypeArr = {recommendType, recommendType2};
        $VALUES = recommendTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(recommendTypeArr);
    }

    public static RecommendType valueOf(String str) {
        return (RecommendType) Enum.valueOf(RecommendType.class, str);
    }

    public RecommendType(String str, int i, int i2) {
        this.type = i2;
    }
}
