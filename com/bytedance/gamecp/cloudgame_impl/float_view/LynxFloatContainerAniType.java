package com.bytedance.gamecp.cloudgame_impl.float_view;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LynxFloatContainerAniType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LynxFloatContainerAniType[] $VALUES;
    public static final LynxFloatContainerAniType EXPAND;
    public static final LynxFloatContainerAniType HALF_COLLAPSE;

    public static EnumEntries<LynxFloatContainerAniType> getEntries() {
        return $ENTRIES;
    }

    public static LynxFloatContainerAniType[] values() {
        return (LynxFloatContainerAniType[]) $VALUES.clone();
    }

    static {
        LynxFloatContainerAniType lynxFloatContainerAniType = new LynxFloatContainerAniType("HALF_COLLAPSE", 0);
        HALF_COLLAPSE = lynxFloatContainerAniType;
        LynxFloatContainerAniType lynxFloatContainerAniType2 = new LynxFloatContainerAniType("EXPAND", 1);
        EXPAND = lynxFloatContainerAniType2;
        LynxFloatContainerAniType[] lynxFloatContainerAniTypeArr = {lynxFloatContainerAniType, lynxFloatContainerAniType2};
        $VALUES = lynxFloatContainerAniTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lynxFloatContainerAniTypeArr);
    }

    public static LynxFloatContainerAniType valueOf(String str) {
        return (LynxFloatContainerAniType) Enum.valueOf(LynxFloatContainerAniType.class, str);
    }

    public LynxFloatContainerAniType(String str, int i) {
    }
}
