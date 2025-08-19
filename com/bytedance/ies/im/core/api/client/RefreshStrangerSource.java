package com.bytedance.ies.im.core.api.client;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class RefreshStrangerSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RefreshStrangerSource[] $VALUES;
    public static final RefreshStrangerSource COLD_UP;
    public static final RefreshStrangerSource FAKE_DELETE;
    public static final RefreshStrangerSource FOLLOW_FORCE;
    public static final RefreshStrangerSource MESSAGE_TAB;
    public static final RefreshStrangerSource MOVE_OUT_CONV;
    public static final RefreshStrangerSource NET;
    public static final RefreshStrangerSource NOTICE_ARRIVE;
    public static final RefreshStrangerSource PRIVATE_SESSION_MANAGER;

    public static EnumEntries<RefreshStrangerSource> getEntries() {
        return $ENTRIES;
    }

    public static RefreshStrangerSource[] values() {
        return (RefreshStrangerSource[]) $VALUES.clone();
    }

    static {
        RefreshStrangerSource refreshStrangerSource = new RefreshStrangerSource("COLD_UP", 0);
        COLD_UP = refreshStrangerSource;
        RefreshStrangerSource refreshStrangerSource2 = new RefreshStrangerSource("MESSAGE_TAB", 1);
        MESSAGE_TAB = refreshStrangerSource2;
        RefreshStrangerSource refreshStrangerSource3 = new RefreshStrangerSource("NOTICE_ARRIVE", 2);
        NOTICE_ARRIVE = refreshStrangerSource3;
        RefreshStrangerSource refreshStrangerSource4 = new RefreshStrangerSource("NET", 3);
        NET = refreshStrangerSource4;
        RefreshStrangerSource refreshStrangerSource5 = new RefreshStrangerSource("FOLLOW_FORCE", 4);
        FOLLOW_FORCE = refreshStrangerSource5;
        RefreshStrangerSource refreshStrangerSource6 = new RefreshStrangerSource("MOVE_OUT_CONV", 5);
        MOVE_OUT_CONV = refreshStrangerSource6;
        RefreshStrangerSource refreshStrangerSource7 = new RefreshStrangerSource("FAKE_DELETE", 6);
        FAKE_DELETE = refreshStrangerSource7;
        RefreshStrangerSource refreshStrangerSource8 = new RefreshStrangerSource("PRIVATE_SESSION_MANAGER", 7);
        PRIVATE_SESSION_MANAGER = refreshStrangerSource8;
        RefreshStrangerSource[] refreshStrangerSourceArr = {refreshStrangerSource, refreshStrangerSource2, refreshStrangerSource3, refreshStrangerSource4, refreshStrangerSource5, refreshStrangerSource6, refreshStrangerSource7, refreshStrangerSource8};
        $VALUES = refreshStrangerSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(refreshStrangerSourceArr);
    }

    public static RefreshStrangerSource valueOf(String str) {
        return (RefreshStrangerSource) Enum.valueOf(RefreshStrangerSource.class, str);
    }

    public RefreshStrangerSource(String str, int i) {
    }
}
