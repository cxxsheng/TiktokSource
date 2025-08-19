package com.ss.android.ugc.aweme.ml.video.channel.newarch.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class RouteType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RouteType[] $VALUES;
    public static final RouteType immersion;
    public static final RouteType landscape;
    public static final RouteType related;

    public static EnumEntries<RouteType> getEntries() {
        return $ENTRIES;
    }

    public static RouteType[] values() {
        return (RouteType[]) $VALUES.clone();
    }

    static {
        RouteType routeType = new RouteType("landscape", 0);
        landscape = routeType;
        RouteType routeType2 = new RouteType("immersion", 1);
        immersion = routeType2;
        RouteType routeType3 = new RouteType("related", 2);
        related = routeType3;
        RouteType[] routeTypeArr = {routeType, routeType2, routeType3};
        $VALUES = routeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(routeTypeArr);
    }

    public static RouteType valueOf(String str) {
        return (RouteType) Enum.valueOf(RouteType.class, str);
    }

    public RouteType(String str, int i) {
    }
}
