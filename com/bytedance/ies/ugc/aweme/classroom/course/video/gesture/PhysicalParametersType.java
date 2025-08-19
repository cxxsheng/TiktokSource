package com.bytedance.ies.ugc.aweme.classroom.course.video.gesture;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class PhysicalParametersType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PhysicalParametersType[] $VALUES;
    public static final PhysicalParametersType BRIGHTNESS;
    public static final PhysicalParametersType VOLUME_BY_KEY_EVENT;
    public static final PhysicalParametersType VOLUME_BY_TOUCH;

    public static EnumEntries<PhysicalParametersType> getEntries() {
        return $ENTRIES;
    }

    public static PhysicalParametersType[] values() {
        return (PhysicalParametersType[]) $VALUES.clone();
    }

    static {
        PhysicalParametersType physicalParametersType = new PhysicalParametersType("VOLUME_BY_TOUCH", 0);
        VOLUME_BY_TOUCH = physicalParametersType;
        PhysicalParametersType physicalParametersType2 = new PhysicalParametersType("VOLUME_BY_KEY_EVENT", 1);
        VOLUME_BY_KEY_EVENT = physicalParametersType2;
        PhysicalParametersType physicalParametersType3 = new PhysicalParametersType("BRIGHTNESS", 2);
        BRIGHTNESS = physicalParametersType3;
        PhysicalParametersType[] physicalParametersTypeArr = {physicalParametersType, physicalParametersType2, physicalParametersType3};
        $VALUES = physicalParametersTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(physicalParametersTypeArr);
    }

    public static PhysicalParametersType valueOf(String str) {
        return (PhysicalParametersType) Enum.valueOf(PhysicalParametersType.class, str);
    }

    public PhysicalParametersType(String str, int i) {
    }
}
