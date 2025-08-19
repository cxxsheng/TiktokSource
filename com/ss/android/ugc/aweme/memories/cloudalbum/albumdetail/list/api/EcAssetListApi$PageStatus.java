package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class EcAssetListApi$PageStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EcAssetListApi$PageStatus[] $VALUES;
    public static final EcAssetListApi$PageStatus ENTER_MANAGE_STATUS;
    public static final EcAssetListApi$PageStatus ENTER_UPLOAD_STATUS;
    public static final EcAssetListApi$PageStatus EXIT_ALL;
    public final int status;

    public static EnumEntries<EcAssetListApi$PageStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static EcAssetListApi$PageStatus[] values() {
        return (EcAssetListApi$PageStatus[]) $VALUES.clone();
    }

    static {
        EcAssetListApi$PageStatus ecAssetListApi$PageStatus = new EcAssetListApi$PageStatus("EXIT_ALL", 0, 0);
        EXIT_ALL = ecAssetListApi$PageStatus;
        EcAssetListApi$PageStatus ecAssetListApi$PageStatus2 = new EcAssetListApi$PageStatus("ENTER_MANAGE_STATUS", 1, 1);
        ENTER_MANAGE_STATUS = ecAssetListApi$PageStatus2;
        EcAssetListApi$PageStatus ecAssetListApi$PageStatus3 = new EcAssetListApi$PageStatus("ENTER_UPLOAD_STATUS", 2, 2);
        ENTER_UPLOAD_STATUS = ecAssetListApi$PageStatus3;
        EcAssetListApi$PageStatus[] ecAssetListApi$PageStatusArr = {ecAssetListApi$PageStatus, ecAssetListApi$PageStatus2, ecAssetListApi$PageStatus3};
        $VALUES = ecAssetListApi$PageStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ecAssetListApi$PageStatusArr);
    }

    public static EcAssetListApi$PageStatus valueOf(String str) {
        return (EcAssetListApi$PageStatus) Enum.valueOf(EcAssetListApi$PageStatus.class, str);
    }

    public EcAssetListApi$PageStatus(String str, int i, int i2) {
        this.status = i2;
    }
}
