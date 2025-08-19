package com.ss.android.ugc.aweme.socialnotice.view.transmit.general;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public final class RouteType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RouteType[] $VALUES;
    public static final RouteType BUTTON;
    public static final RouteType CELL;
    public static final RouteType COVER;
    public static final RouteType HEAD;
    public static final RouteType SUB_CONTENT;

    public static EnumEntries<RouteType> getEntries() {
        return $ENTRIES;
    }

    public static RouteType[] values() {
        return (RouteType[]) $VALUES.clone();
    }

    static {
        RouteType routeType = new RouteType("CELL", 0);
        CELL = routeType;
        RouteType routeType2 = new RouteType("COVER", 1);
        COVER = routeType2;
        RouteType routeType3 = new RouteType("BUTTON", 2);
        BUTTON = routeType3;
        RouteType routeType4 = new RouteType("HEAD", 3);
        HEAD = routeType4;
        RouteType routeType5 = new RouteType("SUB_CONTENT", 4);
        SUB_CONTENT = routeType5;
        RouteType[] routeTypeArr = {routeType, routeType2, routeType3, routeType4, routeType5};
        $VALUES = routeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(routeTypeArr);
    }

    public static RouteType valueOf(String str) {
        return (RouteType) Enum.valueOf(RouteType.class, str);
    }

    public RouteType(String str, int i) {
    }
}
