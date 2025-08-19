package com.ss.android.ugc.aweme.detect;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class DetectType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DetectType[] $VALUES;
    public static final DetectType CUSTOM_DETECT;
    public static final DetectType STANDARD_DETECT;
    public final String value;

    public static EnumEntries<DetectType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static DetectType[] values() {
        return (DetectType[]) $VALUES.clone();
    }

    static {
        DetectType detectType = new DetectType("STANDARD_DETECT", 0, "standard_detect");
        STANDARD_DETECT = detectType;
        DetectType detectType2 = new DetectType("CUSTOM_DETECT", 1, "custom_detect");
        CUSTOM_DETECT = detectType2;
        DetectType[] detectTypeArr = {detectType, detectType2};
        $VALUES = detectTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(detectTypeArr);
    }

    public static DetectType valueOf(String str) {
        return (DetectType) Enum.valueOf(DetectType.class, str);
    }

    public DetectType(String str, int i, String str2) {
        this.value = str2;
    }
}
