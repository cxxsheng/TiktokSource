package com.ss.android.ugc.aweme.activity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LiveStatusType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveStatusType[] $VALUES;
    public static final LiveStatusType ECOMCART;
    public static final LiveStatusType FINISH;
    public static final LiveStatusType INVISIBLE;
    public static final LiveStatusType START;
    public static final LiveStatusType VISIBLE;
    public final long value;

    public static EnumEntries<LiveStatusType> getEntries() {
        return $ENTRIES;
    }

    public final long getValue() {
        return this.value;
    }

    public static LiveStatusType[] values() {
        return (LiveStatusType[]) $VALUES.clone();
    }

    static {
        LiveStatusType liveStatusType = new LiveStatusType("START", 0, 2L);
        START = liveStatusType;
        LiveStatusType liveStatusType2 = new LiveStatusType("FINISH", 1, 5L);
        FINISH = liveStatusType2;
        LiveStatusType liveStatusType3 = new LiveStatusType("INVISIBLE", 2, 1001L);
        INVISIBLE = liveStatusType3;
        LiveStatusType liveStatusType4 = new LiveStatusType("VISIBLE", 3, 1002L);
        VISIBLE = liveStatusType4;
        LiveStatusType liveStatusType5 = new LiveStatusType("ECOMCART", 4, 1003L);
        ECOMCART = liveStatusType5;
        LiveStatusType[] liveStatusTypeArr = {liveStatusType, liveStatusType2, liveStatusType3, liveStatusType4, liveStatusType5};
        $VALUES = liveStatusTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveStatusTypeArr);
    }

    public static LiveStatusType valueOf(String str) {
        return (LiveStatusType) Enum.valueOf(LiveStatusType.class, str);
    }

    public LiveStatusType(String str, int i, long j) {
        this.value = j;
    }
}
