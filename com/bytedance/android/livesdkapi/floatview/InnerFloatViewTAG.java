package com.bytedance.android.livesdkapi.floatview;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class InnerFloatViewTAG {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InnerFloatViewTAG[] $VALUES;
    public static final InnerFloatViewTAG TAG_LINKMIC_APPLY_FLOAT;
    public static final InnerFloatViewTAG TAG_LINKMIC_ONLINE_FLOAT;
    public static final InnerFloatViewTAG TAG_LOTTERY_PREVIEW;
    public static final InnerFloatViewTAG TAG_VIDEO_PREVIEW;
    public final String tag;

    public static EnumEntries<InnerFloatViewTAG> getEntries() {
        return $ENTRIES;
    }

    public final String getTag() {
        return this.tag;
    }

    public static InnerFloatViewTAG[] values() {
        return (InnerFloatViewTAG[]) $VALUES.clone();
    }

    static {
        InnerFloatViewTAG innerFloatViewTAG = new InnerFloatViewTAG("TAG_VIDEO_PREVIEW", 0, "video_preview_style");
        TAG_VIDEO_PREVIEW = innerFloatViewTAG;
        InnerFloatViewTAG innerFloatViewTAG2 = new InnerFloatViewTAG("TAG_LINKMIC_APPLY_FLOAT", 1, "linkmic_apply_float");
        TAG_LINKMIC_APPLY_FLOAT = innerFloatViewTAG2;
        InnerFloatViewTAG innerFloatViewTAG3 = new InnerFloatViewTAG("TAG_LOTTERY_PREVIEW", 2, "lottery_preview_style");
        TAG_LOTTERY_PREVIEW = innerFloatViewTAG3;
        InnerFloatViewTAG innerFloatViewTAG4 = new InnerFloatViewTAG("TAG_LINKMIC_ONLINE_FLOAT", 3, "linkmic_online_float");
        TAG_LINKMIC_ONLINE_FLOAT = innerFloatViewTAG4;
        InnerFloatViewTAG[] innerFloatViewTAGArr = {innerFloatViewTAG, innerFloatViewTAG2, innerFloatViewTAG3, innerFloatViewTAG4};
        $VALUES = innerFloatViewTAGArr;
        $ENTRIES = EnumEntriesKt.enumEntries(innerFloatViewTAGArr);
    }

    public static InnerFloatViewTAG valueOf(String str) {
        return (InnerFloatViewTAG) Enum.valueOf(InnerFloatViewTAG.class, str);
    }

    public InnerFloatViewTAG(String str, int i, String str2) {
        this.tag = str2;
    }
}
