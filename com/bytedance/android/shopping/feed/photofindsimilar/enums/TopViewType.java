package com.bytedance.android.shopping.feed.photofindsimilar.enums;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class TopViewType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TopViewType[] $VALUES;
    public static final TopViewType BIG_CARD;
    public static final TopViewType SMALL_CARD;
    public final int type;

    public static EnumEntries<TopViewType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static TopViewType[] values() {
        return (TopViewType[]) $VALUES.clone();
    }

    static {
        TopViewType topViewType = new TopViewType("SMALL_CARD", 0, 1);
        SMALL_CARD = topViewType;
        TopViewType topViewType2 = new TopViewType("BIG_CARD", 1, 2);
        BIG_CARD = topViewType2;
        TopViewType[] topViewTypeArr = {topViewType, topViewType2};
        $VALUES = topViewTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(topViewTypeArr);
    }

    public static TopViewType valueOf(String str) {
        return (TopViewType) Enum.valueOf(TopViewType.class, str);
    }

    public TopViewType(String str, int i, int i2) {
        this.type = i2;
    }
}
