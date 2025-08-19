package com.ss.android.ugc.aweme.search.dynamic.core.render.loader;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class HydrateType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HydrateType[] $VALUES;
    public static final HydrateType AfterBind;
    public static final HydrateType AfterFirstScreen;
    public final int value;

    public static EnumEntries<HydrateType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static HydrateType[] values() {
        return (HydrateType[]) $VALUES.clone();
    }

    static {
        HydrateType hydrateType = new HydrateType("AfterBind", 0, 1);
        AfterBind = hydrateType;
        HydrateType hydrateType2 = new HydrateType("AfterFirstScreen", 1, 2);
        AfterFirstScreen = hydrateType2;
        HydrateType[] hydrateTypeArr = {hydrateType, hydrateType2};
        $VALUES = hydrateTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(hydrateTypeArr);
    }

    public static HydrateType valueOf(String str) {
        return (HydrateType) Enum.valueOf(HydrateType.class, str);
    }

    public HydrateType(String str, int i, int i2) {
        this.value = i2;
    }
}
