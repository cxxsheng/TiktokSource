package com.ss.android.ugc.aweme.search.dynamic.core.render;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes15.dex */
public final class RenderType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RenderType[] $VALUES;
    public static final RenderType CONTEXT_FREE;
    public static final RenderType NORMAL;
    public static final RenderType REUSE;
    public static final RenderType SSR;

    public static EnumEntries<RenderType> getEntries() {
        return $ENTRIES;
    }

    public static RenderType[] values() {
        return (RenderType[]) $VALUES.clone();
    }

    static {
        RenderType renderType = new RenderType("NORMAL", 0);
        NORMAL = renderType;
        RenderType renderType2 = new RenderType("SSR", 1);
        SSR = renderType2;
        RenderType renderType3 = new RenderType("REUSE", 2);
        REUSE = renderType3;
        RenderType renderType4 = new RenderType("CONTEXT_FREE", 3);
        CONTEXT_FREE = renderType4;
        RenderType[] renderTypeArr = {renderType, renderType2, renderType3, renderType4};
        $VALUES = renderTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(renderTypeArr);
    }

    public static RenderType valueOf(String str) {
        return (RenderType) Enum.valueOf(RenderType.class, str);
    }

    public RenderType(String str, int i) {
    }
}
