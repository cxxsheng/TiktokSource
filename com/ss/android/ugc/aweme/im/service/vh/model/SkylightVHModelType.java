package com.ss.android.ugc.aweme.im.service.vh.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SkylightVHModelType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SkylightVHModelType[] $VALUES;
    public static final SkylightVHModelType TYPE_BUSINESS;
    public static final SkylightVHModelType TYPE_FUNCTION;
    public static final SkylightVHModelType TYPE_RECOMMEND;
    public final int value;

    public static EnumEntries<SkylightVHModelType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static SkylightVHModelType[] values() {
        return (SkylightVHModelType[]) $VALUES.clone();
    }

    static {
        SkylightVHModelType skylightVHModelType = new SkylightVHModelType("TYPE_BUSINESS", 0, 1);
        TYPE_BUSINESS = skylightVHModelType;
        SkylightVHModelType skylightVHModelType2 = new SkylightVHModelType("TYPE_RECOMMEND", 1, 2);
        TYPE_RECOMMEND = skylightVHModelType2;
        SkylightVHModelType skylightVHModelType3 = new SkylightVHModelType("TYPE_FUNCTION", 2, 3);
        TYPE_FUNCTION = skylightVHModelType3;
        SkylightVHModelType[] skylightVHModelTypeArr = {skylightVHModelType, skylightVHModelType2, skylightVHModelType3};
        $VALUES = skylightVHModelTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(skylightVHModelTypeArr);
    }

    public static SkylightVHModelType valueOf(String str) {
        return (SkylightVHModelType) Enum.valueOf(SkylightVHModelType.class, str);
    }

    public SkylightVHModelType(String str, int i, int i2) {
        this.value = i2;
    }
}
