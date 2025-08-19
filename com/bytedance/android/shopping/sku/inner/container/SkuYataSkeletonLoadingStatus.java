package com.bytedance.android.shopping.sku.inner.container;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class SkuYataSkeletonLoadingStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SkuYataSkeletonLoadingStatus[] $VALUES;
    public static final SkuYataSkeletonLoadingStatus ERROR;
    public static final SkuYataSkeletonLoadingStatus LOADING;
    public static final SkuYataSkeletonLoadingStatus SUCCESS;

    public static EnumEntries<SkuYataSkeletonLoadingStatus> getEntries() {
        return $ENTRIES;
    }

    public static SkuYataSkeletonLoadingStatus[] values() {
        return (SkuYataSkeletonLoadingStatus[]) $VALUES.clone();
    }

    static {
        SkuYataSkeletonLoadingStatus skuYataSkeletonLoadingStatus = new SkuYataSkeletonLoadingStatus("SUCCESS", 0);
        SUCCESS = skuYataSkeletonLoadingStatus;
        SkuYataSkeletonLoadingStatus skuYataSkeletonLoadingStatus2 = new SkuYataSkeletonLoadingStatus("ERROR", 1);
        ERROR = skuYataSkeletonLoadingStatus2;
        SkuYataSkeletonLoadingStatus skuYataSkeletonLoadingStatus3 = new SkuYataSkeletonLoadingStatus("LOADING", 2);
        LOADING = skuYataSkeletonLoadingStatus3;
        SkuYataSkeletonLoadingStatus[] skuYataSkeletonLoadingStatusArr = {skuYataSkeletonLoadingStatus, skuYataSkeletonLoadingStatus2, skuYataSkeletonLoadingStatus3};
        $VALUES = skuYataSkeletonLoadingStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(skuYataSkeletonLoadingStatusArr);
    }

    public static SkuYataSkeletonLoadingStatus valueOf(String str) {
        return (SkuYataSkeletonLoadingStatus) Enum.valueOf(SkuYataSkeletonLoadingStatus.class, str);
    }

    public SkuYataSkeletonLoadingStatus(String str, int i) {
    }
}
