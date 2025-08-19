package com.ss.android.ugc.aweme.xray.feature;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ExtractFeatureEventType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ExtractFeatureEventType[] $VALUES;
    public static final ExtractFeatureEventType CANCEL;
    public static final ExtractFeatureEventType FAILED;
    public static final ExtractFeatureEventType START;
    public static final ExtractFeatureEventType SUCCESS;
    public final String value;

    public static EnumEntries<ExtractFeatureEventType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ExtractFeatureEventType[] values() {
        return (ExtractFeatureEventType[]) $VALUES.clone();
    }

    static {
        ExtractFeatureEventType extractFeatureEventType = new ExtractFeatureEventType("START", 0, "start");
        START = extractFeatureEventType;
        ExtractFeatureEventType extractFeatureEventType2 = new ExtractFeatureEventType("SUCCESS", 1, "success");
        SUCCESS = extractFeatureEventType2;
        ExtractFeatureEventType extractFeatureEventType3 = new ExtractFeatureEventType("FAILED", 2, "failed");
        FAILED = extractFeatureEventType3;
        ExtractFeatureEventType extractFeatureEventType4 = new ExtractFeatureEventType("CANCEL", 3, "cancel");
        CANCEL = extractFeatureEventType4;
        ExtractFeatureEventType[] extractFeatureEventTypeArr = {extractFeatureEventType, extractFeatureEventType2, extractFeatureEventType3, extractFeatureEventType4};
        $VALUES = extractFeatureEventTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(extractFeatureEventTypeArr);
    }

    public static ExtractFeatureEventType valueOf(String str) {
        return (ExtractFeatureEventType) Enum.valueOf(ExtractFeatureEventType.class, str);
    }

    public ExtractFeatureEventType(String str, int i, String str2) {
        this.value = str2;
    }
}
