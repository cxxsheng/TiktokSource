package com.bytedance.android.shopping.api.mall;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class MallLoadMoreStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MallLoadMoreStatus[] $VALUES;
    public static final MallLoadMoreStatus FINISH_LOAD_MORE;
    public static final MallLoadMoreStatus NO_MORE;
    public static final MallLoadMoreStatus START_LOAD_MORE;
    public final String status;

    public static EnumEntries<MallLoadMoreStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getStatus() {
        return this.status;
    }

    public static MallLoadMoreStatus[] values() {
        return (MallLoadMoreStatus[]) $VALUES.clone();
    }

    static {
        MallLoadMoreStatus mallLoadMoreStatus = new MallLoadMoreStatus("START_LOAD_MORE", 0, "start_load_more");
        START_LOAD_MORE = mallLoadMoreStatus;
        MallLoadMoreStatus mallLoadMoreStatus2 = new MallLoadMoreStatus("FINISH_LOAD_MORE", 1, "finish_load_more");
        FINISH_LOAD_MORE = mallLoadMoreStatus2;
        MallLoadMoreStatus mallLoadMoreStatus3 = new MallLoadMoreStatus("NO_MORE", 2, "no_more");
        NO_MORE = mallLoadMoreStatus3;
        MallLoadMoreStatus[] mallLoadMoreStatusArr = {mallLoadMoreStatus, mallLoadMoreStatus2, mallLoadMoreStatus3};
        $VALUES = mallLoadMoreStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mallLoadMoreStatusArr);
    }

    public static MallLoadMoreStatus valueOf(String str) {
        return (MallLoadMoreStatus) Enum.valueOf(MallLoadMoreStatus.class, str);
    }

    public MallLoadMoreStatus(String str, int i, String str2) {
        this.status = str2;
    }
}
