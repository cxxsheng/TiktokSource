package com.ss.android.ugc.aweme.aicreation.lora;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AigcRecordStatusEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AigcRecordStatusEnum[] $VALUES;
    public static final AigcRecordStatusEnum AigcRecordStatusCancelled;
    public static final AigcRecordStatusEnum AigcRecordStatusDeleted;
    public static final AigcRecordStatusEnum AigcRecordStatusNormal;
    public final int value;

    public static EnumEntries<AigcRecordStatusEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AigcRecordStatusEnum[] values() {
        return (AigcRecordStatusEnum[]) $VALUES.clone();
    }

    static {
        AigcRecordStatusEnum aigcRecordStatusEnum = new AigcRecordStatusEnum("AigcRecordStatusNormal", 0, 0);
        AigcRecordStatusNormal = aigcRecordStatusEnum;
        AigcRecordStatusEnum aigcRecordStatusEnum2 = new AigcRecordStatusEnum("AigcRecordStatusDeleted", 1, 1);
        AigcRecordStatusDeleted = aigcRecordStatusEnum2;
        AigcRecordStatusEnum aigcRecordStatusEnum3 = new AigcRecordStatusEnum("AigcRecordStatusCancelled", 2, 2);
        AigcRecordStatusCancelled = aigcRecordStatusEnum3;
        AigcRecordStatusEnum[] aigcRecordStatusEnumArr = {aigcRecordStatusEnum, aigcRecordStatusEnum2, aigcRecordStatusEnum3};
        $VALUES = aigcRecordStatusEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aigcRecordStatusEnumArr);
    }

    public static AigcRecordStatusEnum valueOf(String str) {
        return (AigcRecordStatusEnum) Enum.valueOf(AigcRecordStatusEnum.class, str);
    }

    public AigcRecordStatusEnum(String str, int i, int i2) {
        this.value = i2;
    }
}
