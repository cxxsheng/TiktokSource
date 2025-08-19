package com.ss.android.ugc.aweme.poi.virgo.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes48.dex */
public final class Scheduled {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Scheduled[] $VALUES;
    public static final Scheduled ASYNC_CHILD;
    public static final Scheduled ASYNC_MAIN;
    public static final Scheduled IDLE;
    public static final Scheduled SYNC_MAIN;

    public static EnumEntries<Scheduled> getEntries() {
        return $ENTRIES;
    }

    public static Scheduled[] values() {
        return (Scheduled[]) $VALUES.clone();
    }

    static {
        Scheduled scheduled = new Scheduled("ASYNC_CHILD", 0);
        ASYNC_CHILD = scheduled;
        Scheduled scheduled2 = new Scheduled("IDLE", 1);
        IDLE = scheduled2;
        Scheduled scheduled3 = new Scheduled("ASYNC_MAIN", 2);
        ASYNC_MAIN = scheduled3;
        Scheduled scheduled4 = new Scheduled("SYNC_MAIN", 3);
        SYNC_MAIN = scheduled4;
        Scheduled[] scheduledArr = {scheduled, scheduled2, scheduled3, scheduled4};
        $VALUES = scheduledArr;
        $ENTRIES = EnumEntriesKt.enumEntries(scheduledArr);
    }

    public static Scheduled valueOf(String str) {
        return (Scheduled) Enum.valueOf(Scheduled.class, str);
    }

    public Scheduled(String str, int i) {
    }
}
