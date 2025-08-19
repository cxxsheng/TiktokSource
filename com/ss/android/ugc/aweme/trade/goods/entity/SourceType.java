package com.ss.android.ugc.aweme.trade.goods.entity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SourceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SourceType[] $VALUES;
    public static final SourceType LIVE_ANCHOR;
    public static final SourceType LIVE_ROOM;
    public final int type;

    public static EnumEntries<SourceType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static SourceType[] values() {
        return (SourceType[]) $VALUES.clone();
    }

    static {
        SourceType sourceType = new SourceType("LIVE_ROOM", 0, 1);
        LIVE_ROOM = sourceType;
        SourceType sourceType2 = new SourceType("LIVE_ANCHOR", 1, 2);
        LIVE_ANCHOR = sourceType2;
        SourceType[] sourceTypeArr = {sourceType, sourceType2};
        $VALUES = sourceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sourceTypeArr);
    }

    public static SourceType valueOf(String str) {
        return (SourceType) Enum.valueOf(SourceType.class, str);
    }

    public SourceType(String str, int i, int i2) {
        this.type = i2;
    }
}
