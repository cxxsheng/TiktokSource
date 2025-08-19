package com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class IndexType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IndexType[] $VALUES;
    public static final IndexType CHECKED_INDEX;
    public static final IndexType COMBINE_INDEX;
    public static final IndexType CONTINUOUS_INDEX;
    public static final IndexType DANMU_CHECKED_INDEX;
    public static final IndexType SUC_INDEX;
    public static final IndexType TICKLE_INDEX;

    public static EnumEntries<IndexType> getEntries() {
        return $ENTRIES;
    }

    public static IndexType[] values() {
        return (IndexType[]) $VALUES.clone();
    }

    static {
        IndexType indexType = new IndexType("CHECKED_INDEX", 0);
        CHECKED_INDEX = indexType;
        IndexType indexType2 = new IndexType("DANMU_CHECKED_INDEX", 1);
        DANMU_CHECKED_INDEX = indexType2;
        IndexType indexType3 = new IndexType("SUC_INDEX", 2);
        SUC_INDEX = indexType3;
        IndexType indexType4 = new IndexType("CONTINUOUS_INDEX", 3);
        CONTINUOUS_INDEX = indexType4;
        IndexType indexType5 = new IndexType("COMBINE_INDEX", 4);
        COMBINE_INDEX = indexType5;
        IndexType indexType6 = new IndexType("TICKLE_INDEX", 5);
        TICKLE_INDEX = indexType6;
        IndexType[] indexTypeArr = {indexType, indexType2, indexType3, indexType4, indexType5, indexType6};
        $VALUES = indexTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(indexTypeArr);
    }

    public static IndexType valueOf(String str) {
        return (IndexType) Enum.valueOf(IndexType.class, str);
    }

    public IndexType(String str, int i) {
    }
}
