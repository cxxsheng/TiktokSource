package com.ss.android.ugc.aweme.o.oplayer.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class RenderType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RenderType[] $VALUES;
    public static final RenderType FIT_CROP;
    public static final RenderType FIT_INSIDE;
    public static final RenderType FIT_XY;

    public static EnumEntries<RenderType> getEntries() {
        return $ENTRIES;
    }

    public static RenderType[] values() {
        return (RenderType[]) $VALUES.clone();
    }

    static {
        RenderType renderType = new RenderType("FIT_INSIDE", 0);
        FIT_INSIDE = renderType;
        RenderType renderType2 = new RenderType("FIT_CROP", 1);
        FIT_CROP = renderType2;
        RenderType renderType3 = new RenderType("FIT_XY", 2);
        FIT_XY = renderType3;
        RenderType[] renderTypeArr = {renderType, renderType2, renderType3};
        $VALUES = renderTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(renderTypeArr);
    }

    public static RenderType valueOf(String str) {
        return (RenderType) Enum.valueOf(RenderType.class, str);
    }

    public RenderType(String str, int i) {
    }
}
