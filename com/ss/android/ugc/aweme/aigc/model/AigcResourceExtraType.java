package com.ss.android.ugc.aweme.aigc.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AigcResourceExtraType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AigcResourceExtraType[] $VALUES;
    public static final AigcResourceExtraType OriginalImage;
    public static final AigcResourceExtraType ReferenceImage;
    public final String value;

    public static EnumEntries<AigcResourceExtraType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static AigcResourceExtraType[] values() {
        return (AigcResourceExtraType[]) $VALUES.clone();
    }

    static {
        AigcResourceExtraType aigcResourceExtraType = new AigcResourceExtraType("OriginalImage", 0, "OriginalImage");
        OriginalImage = aigcResourceExtraType;
        AigcResourceExtraType aigcResourceExtraType2 = new AigcResourceExtraType("ReferenceImage", 1, "ReferenceImage");
        ReferenceImage = aigcResourceExtraType2;
        AigcResourceExtraType[] aigcResourceExtraTypeArr = {aigcResourceExtraType, aigcResourceExtraType2};
        $VALUES = aigcResourceExtraTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aigcResourceExtraTypeArr);
    }

    public static AigcResourceExtraType valueOf(String str) {
        return (AigcResourceExtraType) Enum.valueOf(AigcResourceExtraType.class, str);
    }

    public AigcResourceExtraType(String str, int i, String str2) {
        this.value = str2;
    }
}
