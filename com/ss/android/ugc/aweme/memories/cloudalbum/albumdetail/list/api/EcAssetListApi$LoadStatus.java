package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class EcAssetListApi$LoadStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EcAssetListApi$LoadStatus[] $VALUES;
    public static final EcAssetListApi$LoadStatus EMPTY;
    public static final EcAssetListApi$LoadStatus FAILED;
    public static final EcAssetListApi$LoadStatus LOADING;
    public static final EcAssetListApi$LoadStatus LOADING_MORE;
    public static final EcAssetListApi$LoadStatus LOADING_MORE_EMPTY;
    public static final EcAssetListApi$LoadStatus LOADING_MORE_FAILED;
    public static final EcAssetListApi$LoadStatus LOADING_MORE_SUCCESS;
    public static final EcAssetListApi$LoadStatus SUCCESS;
    public final int status;

    public static EnumEntries<EcAssetListApi$LoadStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static EcAssetListApi$LoadStatus[] values() {
        return (EcAssetListApi$LoadStatus[]) $VALUES.clone();
    }

    static {
        EcAssetListApi$LoadStatus ecAssetListApi$LoadStatus = new EcAssetListApi$LoadStatus("LOADING", 0, 0);
        LOADING = ecAssetListApi$LoadStatus;
        EcAssetListApi$LoadStatus ecAssetListApi$LoadStatus2 = new EcAssetListApi$LoadStatus("EMPTY", 1, 1);
        EMPTY = ecAssetListApi$LoadStatus2;
        EcAssetListApi$LoadStatus ecAssetListApi$LoadStatus3 = new EcAssetListApi$LoadStatus("FAILED", 2, 2);
        FAILED = ecAssetListApi$LoadStatus3;
        EcAssetListApi$LoadStatus ecAssetListApi$LoadStatus4 = new EcAssetListApi$LoadStatus("SUCCESS", 3, 3);
        SUCCESS = ecAssetListApi$LoadStatus4;
        EcAssetListApi$LoadStatus ecAssetListApi$LoadStatus5 = new EcAssetListApi$LoadStatus("LOADING_MORE", 4, 4);
        LOADING_MORE = ecAssetListApi$LoadStatus5;
        EcAssetListApi$LoadStatus ecAssetListApi$LoadStatus6 = new EcAssetListApi$LoadStatus("LOADING_MORE_EMPTY", 5, 5);
        LOADING_MORE_EMPTY = ecAssetListApi$LoadStatus6;
        EcAssetListApi$LoadStatus ecAssetListApi$LoadStatus7 = new EcAssetListApi$LoadStatus("LOADING_MORE_FAILED", 6, 6);
        LOADING_MORE_FAILED = ecAssetListApi$LoadStatus7;
        EcAssetListApi$LoadStatus ecAssetListApi$LoadStatus8 = new EcAssetListApi$LoadStatus("LOADING_MORE_SUCCESS", 7, 7);
        LOADING_MORE_SUCCESS = ecAssetListApi$LoadStatus8;
        EcAssetListApi$LoadStatus[] ecAssetListApi$LoadStatusArr = {ecAssetListApi$LoadStatus, ecAssetListApi$LoadStatus2, ecAssetListApi$LoadStatus3, ecAssetListApi$LoadStatus4, ecAssetListApi$LoadStatus5, ecAssetListApi$LoadStatus6, ecAssetListApi$LoadStatus7, ecAssetListApi$LoadStatus8};
        $VALUES = ecAssetListApi$LoadStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ecAssetListApi$LoadStatusArr);
    }

    public static EcAssetListApi$LoadStatus valueOf(String str) {
        return (EcAssetListApi$LoadStatus) Enum.valueOf(EcAssetListApi$LoadStatus.class, str);
    }

    public EcAssetListApi$LoadStatus(String str, int i, int i2) {
        this.status = i2;
    }
}
