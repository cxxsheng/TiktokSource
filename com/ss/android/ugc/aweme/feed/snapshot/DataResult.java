package com.ss.android.ugc.aweme.feed.snapshot;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes21.dex */
public final class DataResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DataResult[] $VALUES;
    public static final DataResult ABNORMAL_VIDEO;
    public static final DataResult EMPTY_FEED_DATA;
    public static final DataResult NORMAL_VIDEO;
    public static final DataResult SERIES_MIX_VIDEO;
    public static final DataResult STORY_VIDEO;
    public final String detail;
    public final boolean success;

    public static EnumEntries<DataResult> getEntries() {
        return $ENTRIES;
    }

    public final String getDetail() {
        return this.detail;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public static DataResult[] values() {
        return (DataResult[]) $VALUES.clone();
    }

    static {
        DataResult dataResult = new DataResult("EMPTY_FEED_DATA", 0, false, "无Feed数据");
        EMPTY_FEED_DATA = dataResult;
        DataResult dataResult2 = new DataResult("STORY_VIDEO", 1, false, "聚合xx视频");
        STORY_VIDEO = dataResult2;
        DataResult dataResult3 = new DataResult("SERIES_MIX_VIDEO", 2, false, "短剧、合集");
        SERIES_MIX_VIDEO = dataResult3;
        DataResult dataResult4 = new DataResult("ABNORMAL_VIDEO", 3, false, "非普通视频");
        ABNORMAL_VIDEO = dataResult4;
        DataResult dataResult5 = new DataResult("NORMAL_VIDEO", 4, true, "普通视频");
        NORMAL_VIDEO = dataResult5;
        DataResult[] dataResultArr = {dataResult, dataResult2, dataResult3, dataResult4, dataResult5};
        $VALUES = dataResultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dataResultArr);
    }

    public static DataResult valueOf(String str) {
        return (DataResult) Enum.valueOf(DataResult.class, str);
    }

    public DataResult(String str, int i, boolean z, String str2) {
        this.success = z;
        this.detail = str2;
    }
}
