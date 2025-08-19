package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.setting;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class BatchOperationType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BatchOperationType[] $VALUES;
    public static final BatchOperationType Announcement;
    public static final BatchOperationType GroupDesc;
    public final int value;

    public static EnumEntries<BatchOperationType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static BatchOperationType[] values() {
        return (BatchOperationType[]) $VALUES.clone();
    }

    static {
        BatchOperationType batchOperationType = new BatchOperationType("Announcement", 0, 1);
        Announcement = batchOperationType;
        BatchOperationType batchOperationType2 = new BatchOperationType("GroupDesc", 1, 3);
        GroupDesc = batchOperationType2;
        BatchOperationType[] batchOperationTypeArr = {batchOperationType, batchOperationType2};
        $VALUES = batchOperationTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(batchOperationTypeArr);
    }

    public static BatchOperationType valueOf(String str) {
        return (BatchOperationType) Enum.valueOf(BatchOperationType.class, str);
    }

    public BatchOperationType(String str, int i, int i2) {
        this.value = i2;
    }
}
