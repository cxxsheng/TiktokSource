package com.ss.android.ugc.aweme.innerpush.api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class InnerPushDimensionEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InnerPushDimensionEnum[] $VALUES;
    public static final InnerPushDimensionEnum TEMPLATE_TAG = new InnerPushDimensionEnum("TEMPLATE_TAG", 0);
    public static final InnerPushDimensionEnum GROUP = new InnerPushDimensionEnum("GROUP", 1);
    public static final InnerPushDimensionEnum TYPE = new InnerPushDimensionEnum("TYPE", 2);
    public static final InnerPushDimensionEnum TEMPLATE_ID = new InnerPushDimensionEnum("TEMPLATE_ID", 3);

    public static final /* synthetic */ InnerPushDimensionEnum[] $values() {
        return new InnerPushDimensionEnum[]{TEMPLATE_TAG, GROUP, TYPE, TEMPLATE_ID};
    }

    public static EnumEntries<InnerPushDimensionEnum> getEntries() {
        return $ENTRIES;
    }

    public static InnerPushDimensionEnum[] values() {
        return (InnerPushDimensionEnum[]) $VALUES.clone();
    }

    static {
        InnerPushDimensionEnum[] innerPushDimensionEnumArr$values = $values();
        $VALUES = innerPushDimensionEnumArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(innerPushDimensionEnumArr$values);
    }

    public static InnerPushDimensionEnum valueOf(String str) {
        return (InnerPushDimensionEnum) Enum.valueOf(InnerPushDimensionEnum.class, str);
    }

    public InnerPushDimensionEnum(String str, int i) {
    }
}
