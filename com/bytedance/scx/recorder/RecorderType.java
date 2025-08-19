package com.bytedance.scx.recorder;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RecorderType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RecorderType[] $VALUES;
    public final String value;
    public static final RecorderType V1 = new RecorderType("V1", 0, "Unity_V1");
    public static final RecorderType V2 = new RecorderType("V2", 1, "Unity_V2");
    public static final RecorderType System = new RecorderType("System", 2, "System");

    public static final /* synthetic */ RecorderType[] $values() {
        return new RecorderType[]{V1, V2, System};
    }

    public static EnumEntries<RecorderType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static RecorderType[] values() {
        return (RecorderType[]) $VALUES.clone();
    }

    static {
        RecorderType[] recorderTypeArr$values = $values();
        $VALUES = recorderTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(recorderTypeArr$values);
    }

    public static RecorderType valueOf(String str) {
        return (RecorderType) Enum.valueOf(RecorderType.class, str);
    }

    public RecorderType(String str, int i, String str2) {
        this.value = str2;
    }
}
