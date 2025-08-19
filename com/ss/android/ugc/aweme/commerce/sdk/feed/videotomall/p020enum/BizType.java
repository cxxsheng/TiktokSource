package com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class BizType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BizType[] $VALUES;
    public static final BizType BUBBLE_INFO;
    public final int type = 1;

    public static EnumEntries<BizType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static BizType[] values() {
        return (BizType[]) $VALUES.clone();
    }

    static {
        BizType bizType = new BizType();
        BUBBLE_INFO = bizType;
        BizType[] bizTypeArr = {bizType};
        $VALUES = bizTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bizTypeArr);
    }

    public static BizType valueOf(String str) {
        return (BizType) Enum.valueOf(BizType.class, str);
    }
}
