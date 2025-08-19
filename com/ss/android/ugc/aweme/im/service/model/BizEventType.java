package com.ss.android.ugc.aweme.im.service.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class BizEventType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BizEventType[] $VALUES;
    public static final BizEventType Default;
    public static final BizEventType VideoShareRecommendGroupShow;
    public final int type;

    public static EnumEntries<BizEventType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static BizEventType[] values() {
        return (BizEventType[]) $VALUES.clone();
    }

    static {
        BizEventType bizEventType = new BizEventType("Default", 0, 0);
        Default = bizEventType;
        BizEventType bizEventType2 = new BizEventType("VideoShareRecommendGroupShow", 1, 1);
        VideoShareRecommendGroupShow = bizEventType2;
        BizEventType[] bizEventTypeArr = {bizEventType, bizEventType2};
        $VALUES = bizEventTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bizEventTypeArr);
    }

    public static BizEventType valueOf(String str) {
        return (BizEventType) Enum.valueOf(BizEventType.class, str);
    }

    public BizEventType(String str, int i, int i2) {
        this.type = i2;
    }
}
