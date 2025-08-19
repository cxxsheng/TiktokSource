package com.ss.android.ugc.aweme.shortvideo.aigc.model.task;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class AigcTaskType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AigcTaskType[] $VALUES;
    public static final AigcTaskType ENHANCE_AIP;
    public static final AigcTaskType ENHANCE_ALGORITHM;
    public static final AigcTaskType ERASE_RESULT;
    public static final AigcTaskType ERASE_UPLOAD_MASK;
    public static final AigcTaskType ERASE_UPLOAD_SOURCE;
    public static final AigcTaskType SPLIT_RESULT;
    public final String uniqueName;

    public static EnumEntries<AigcTaskType> getEntries() {
        return $ENTRIES;
    }

    public final String getUniqueName() {
        return this.uniqueName;
    }

    public static AigcTaskType[] values() {
        return (AigcTaskType[]) $VALUES.clone();
    }

    static {
        AigcTaskType aigcTaskType = new AigcTaskType("SPLIT_RESULT", 0, "split_result");
        SPLIT_RESULT = aigcTaskType;
        AigcTaskType aigcTaskType2 = new AigcTaskType("ERASE_UPLOAD_MASK", 1, "erase_upload_mask");
        ERASE_UPLOAD_MASK = aigcTaskType2;
        AigcTaskType aigcTaskType3 = new AigcTaskType("ERASE_UPLOAD_SOURCE", 2, "erase_upload_source");
        ERASE_UPLOAD_SOURCE = aigcTaskType3;
        AigcTaskType aigcTaskType4 = new AigcTaskType("ERASE_RESULT", 3, "erase_result");
        ERASE_RESULT = aigcTaskType4;
        AigcTaskType aigcTaskType5 = new AigcTaskType("ENHANCE_ALGORITHM", 4, "enhance_algorithm");
        ENHANCE_ALGORITHM = aigcTaskType5;
        AigcTaskType aigcTaskType6 = new AigcTaskType("ENHANCE_AIP", 5, "enhance_aip");
        ENHANCE_AIP = aigcTaskType6;
        AigcTaskType[] aigcTaskTypeArr = {aigcTaskType, aigcTaskType2, aigcTaskType3, aigcTaskType4, aigcTaskType5, aigcTaskType6};
        $VALUES = aigcTaskTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aigcTaskTypeArr);
    }

    public static AigcTaskType valueOf(String str) {
        return (AigcTaskType) Enum.valueOf(AigcTaskType.class, str);
    }

    public AigcTaskType(String str, int i, String str2) {
        this.uniqueName = str2;
    }
}
