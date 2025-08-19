package com.ss.android.ugc.aweme.playlet.performance;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RouterPreloadType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RouterPreloadType[] $VALUES;
    public static final RouterPreloadType REQUEST_DONE_WHEN_OPERATE;
    public static final RouterPreloadType REQUEST_WAITING_WHEN_OPERATE;
    public final int value;

    public static EnumEntries<RouterPreloadType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static RouterPreloadType[] values() {
        return (RouterPreloadType[]) $VALUES.clone();
    }

    static {
        RouterPreloadType routerPreloadType = new RouterPreloadType("REQUEST_WAITING_WHEN_OPERATE", 0, 0);
        REQUEST_WAITING_WHEN_OPERATE = routerPreloadType;
        RouterPreloadType routerPreloadType2 = new RouterPreloadType("REQUEST_DONE_WHEN_OPERATE", 1, 1);
        REQUEST_DONE_WHEN_OPERATE = routerPreloadType2;
        RouterPreloadType[] routerPreloadTypeArr = {routerPreloadType, routerPreloadType2};
        $VALUES = routerPreloadTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(routerPreloadTypeArr);
    }

    public static RouterPreloadType valueOf(String str) {
        return (RouterPreloadType) Enum.valueOf(RouterPreloadType.class, str);
    }

    public RouterPreloadType(String str, int i, int i2) {
        this.value = i2;
    }
}
