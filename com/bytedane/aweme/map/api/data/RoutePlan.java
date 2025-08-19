package com.bytedane.aweme.map.api.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class RoutePlan {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RoutePlan[] $VALUES;
    public final String value;
    public static final RoutePlan RouteWalk = new RoutePlan("RouteWalk", 0, "walk");
    public static final RoutePlan RouteDrive = new RoutePlan("RouteDrive", 1, "drive");
    public static final RoutePlan RouteBus = new RoutePlan("RouteBus", 2, "bus");
    public static final RoutePlan RouteRide = new RoutePlan("RouteRide", 3, "cycle");
    public static final RoutePlan NULL = new RoutePlan("NULL", 4, "null");

    public static final /* synthetic */ RoutePlan[] $values() {
        return new RoutePlan[]{RouteWalk, RouteDrive, RouteBus, RouteRide, NULL};
    }

    public static EnumEntries<RoutePlan> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static RoutePlan[] values() {
        return (RoutePlan[]) $VALUES.clone();
    }

    static {
        RoutePlan[] routePlanArr$values = $values();
        $VALUES = routePlanArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(routePlanArr$values);
    }

    public static RoutePlan valueOf(String str) {
        return (RoutePlan) Enum.valueOf(RoutePlan.class, str);
    }

    public RoutePlan(String str, int i, String str2) {
        this.value = str2;
    }
}
