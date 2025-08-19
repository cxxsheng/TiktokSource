package com.ss.android.ugc.aweme.shortvideo.aigc.model.task;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class AigcTaskMaterialType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AigcTaskMaterialType[] $VALUES;
    public static final AigcTaskMaterialType TYPE_IMAGE;
    public static final AigcTaskMaterialType TYPE_VIDEO;

    public static EnumEntries<AigcTaskMaterialType> getEntries() {
        return $ENTRIES;
    }

    public static AigcTaskMaterialType[] values() {
        return (AigcTaskMaterialType[]) $VALUES.clone();
    }

    static {
        AigcTaskMaterialType aigcTaskMaterialType = new AigcTaskMaterialType("TYPE_IMAGE", 0);
        TYPE_IMAGE = aigcTaskMaterialType;
        AigcTaskMaterialType aigcTaskMaterialType2 = new AigcTaskMaterialType("TYPE_VIDEO", 1);
        TYPE_VIDEO = aigcTaskMaterialType2;
        AigcTaskMaterialType[] aigcTaskMaterialTypeArr = {aigcTaskMaterialType, aigcTaskMaterialType2};
        $VALUES = aigcTaskMaterialTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aigcTaskMaterialTypeArr);
    }

    public static AigcTaskMaterialType valueOf(String str) {
        return (AigcTaskMaterialType) Enum.valueOf(AigcTaskMaterialType.class, str);
    }

    public AigcTaskMaterialType(String str, int i) {
    }
}
