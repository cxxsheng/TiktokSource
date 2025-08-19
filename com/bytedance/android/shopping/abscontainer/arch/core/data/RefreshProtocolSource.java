package com.bytedance.android.shopping.abscontainer.arch.core.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class RefreshProtocolSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RefreshProtocolSource[] $VALUES;
    public static final RefreshProtocolSource ADJUST;
    public static final RefreshProtocolSource PATCH;
    public static final RefreshProtocolSource QUERY;
    public static final RefreshProtocolSource UPDATE;

    public static EnumEntries<RefreshProtocolSource> getEntries() {
        return $ENTRIES;
    }

    public static RefreshProtocolSource[] values() {
        return (RefreshProtocolSource[]) $VALUES.clone();
    }

    static {
        RefreshProtocolSource refreshProtocolSource = new RefreshProtocolSource("ADJUST", 0);
        ADJUST = refreshProtocolSource;
        RefreshProtocolSource refreshProtocolSource2 = new RefreshProtocolSource("PATCH", 1);
        PATCH = refreshProtocolSource2;
        RefreshProtocolSource refreshProtocolSource3 = new RefreshProtocolSource("QUERY", 2);
        QUERY = refreshProtocolSource3;
        RefreshProtocolSource refreshProtocolSource4 = new RefreshProtocolSource("UPDATE", 3);
        UPDATE = refreshProtocolSource4;
        RefreshProtocolSource[] refreshProtocolSourceArr = {refreshProtocolSource, refreshProtocolSource2, refreshProtocolSource3, refreshProtocolSource4};
        $VALUES = refreshProtocolSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(refreshProtocolSourceArr);
    }

    public static RefreshProtocolSource valueOf(String str) {
        return (RefreshProtocolSource) Enum.valueOf(RefreshProtocolSource.class, str);
    }

    public RefreshProtocolSource(String str, int i) {
    }
}
