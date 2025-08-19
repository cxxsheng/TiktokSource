package com.ss.android.ugc.aweme.live_ad.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class BizTag {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BizTag[] $VALUES;
    public final String stringValue;
    public static final BizTag Webcast = new BizTag("Webcast", 0, "102");
    public static final BizTag AdUnion = new BizTag("AdUnion", 1, "103");
    public static final BizTag Search = new BizTag("Search", 2, "104");
    public static final BizTag Reward = new BizTag("Reward", 3, "105");
    public static final BizTag GoldTask = new BizTag("GoldTask", 4, "106");
    public static final BizTag ByteUnion = new BizTag("ByteUnion", 5, "203");

    public static final /* synthetic */ BizTag[] $values() {
        return new BizTag[]{Webcast, AdUnion, Search, Reward, GoldTask, ByteUnion};
    }

    public static EnumEntries<BizTag> getEntries() {
        return $ENTRIES;
    }

    public final String getStringValue() {
        return this.stringValue;
    }

    public static BizTag[] values() {
        return (BizTag[]) $VALUES.clone();
    }

    static {
        BizTag[] bizTagArr$values = $values();
        $VALUES = bizTagArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(bizTagArr$values);
    }

    public static BizTag valueOf(String str) {
        return (BizTag) Enum.valueOf(BizTag.class, str);
    }

    public BizTag(String str, int i, String str2) {
        this.stringValue = str2;
    }
}
