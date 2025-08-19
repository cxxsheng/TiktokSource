package com.bytedance.android.shopping.collect.container;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class CollectYataSkeletonLoadingStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CollectYataSkeletonLoadingStatus[] $VALUES;
    public static final CollectYataSkeletonLoadingStatus ERROR;
    public static final CollectYataSkeletonLoadingStatus LOADING;
    public static final CollectYataSkeletonLoadingStatus SUCCESS;

    public static EnumEntries<CollectYataSkeletonLoadingStatus> getEntries() {
        return $ENTRIES;
    }

    public static CollectYataSkeletonLoadingStatus[] values() {
        return (CollectYataSkeletonLoadingStatus[]) $VALUES.clone();
    }

    static {
        CollectYataSkeletonLoadingStatus collectYataSkeletonLoadingStatus = new CollectYataSkeletonLoadingStatus("SUCCESS", 0);
        SUCCESS = collectYataSkeletonLoadingStatus;
        CollectYataSkeletonLoadingStatus collectYataSkeletonLoadingStatus2 = new CollectYataSkeletonLoadingStatus("ERROR", 1);
        ERROR = collectYataSkeletonLoadingStatus2;
        CollectYataSkeletonLoadingStatus collectYataSkeletonLoadingStatus3 = new CollectYataSkeletonLoadingStatus("LOADING", 2);
        LOADING = collectYataSkeletonLoadingStatus3;
        CollectYataSkeletonLoadingStatus[] collectYataSkeletonLoadingStatusArr = {collectYataSkeletonLoadingStatus, collectYataSkeletonLoadingStatus2, collectYataSkeletonLoadingStatus3};
        $VALUES = collectYataSkeletonLoadingStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(collectYataSkeletonLoadingStatusArr);
    }

    public static CollectYataSkeletonLoadingStatus valueOf(String str) {
        return (CollectYataSkeletonLoadingStatus) Enum.valueOf(CollectYataSkeletonLoadingStatus.class, str);
    }

    public CollectYataSkeletonLoadingStatus(String str, int i) {
    }
}
