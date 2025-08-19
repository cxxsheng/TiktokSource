package com.ss.android.ugc.aweme.search.monitor.card;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes15.dex */
public final class RenderType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RenderType[] $VALUES;
    public static final RenderType LYNX;
    public static final RenderType NATIVE;
    public static final RenderType UNKNOWN;
    public final int value;

    public static EnumEntries<RenderType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static RenderType[] values() {
        return (RenderType[]) $VALUES.clone();
    }

    static {
        RenderType renderType = new RenderType("NATIVE", 0, 0);
        NATIVE = renderType;
        RenderType renderType2 = new RenderType("LYNX", 1, 1);
        LYNX = renderType2;
        RenderType renderType3 = new RenderType("UNKNOWN", 2, -1);
        UNKNOWN = renderType3;
        RenderType[] renderTypeArr = {renderType, renderType2, renderType3};
        $VALUES = renderTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(renderTypeArr);
    }

    public static RenderType valueOf(String str) {
        return (RenderType) Enum.valueOf(RenderType.class, str);
    }

    public RenderType(String str, int i, int i2) {
        this.value = i2;
    }
}
