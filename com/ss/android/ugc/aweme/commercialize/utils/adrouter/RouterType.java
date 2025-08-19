package com.ss.android.ugc.aweme.commercialize.utils.adrouter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class RouterType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RouterType[] $VALUES;
    public static final RouterType IM;
    public static final RouterType LAND_PAGE;
    public static final RouterType LIVE;
    public static final RouterType MINIAPP;
    public static final RouterType OUTSIDE;
    public static final RouterType POI;
    public static final RouterType PRODUCT_DETAIL;
    public static final RouterType PRODUCT_SKU;
    public final String type;

    public static EnumEntries<RouterType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static RouterType[] values() {
        return (RouterType[]) $VALUES.clone();
    }

    static {
        RouterType routerType = new RouterType("POI", 0, "poi");
        POI = routerType;
        RouterType routerType2 = new RouterType("IM", 1, "im");
        IM = routerType2;
        RouterType routerType3 = new RouterType("LIVE", 2, "live");
        LIVE = routerType3;
        RouterType routerType4 = new RouterType("PRODUCT_DETAIL", 3, "product_detail");
        PRODUCT_DETAIL = routerType4;
        RouterType routerType5 = new RouterType("PRODUCT_SKU", 4, "product_sku");
        PRODUCT_SKU = routerType5;
        RouterType routerType6 = new RouterType("OUTSIDE", 5, "outside");
        OUTSIDE = routerType6;
        RouterType routerType7 = new RouterType("LAND_PAGE", 6, "landpage");
        LAND_PAGE = routerType7;
        RouterType routerType8 = new RouterType("MINIAPP", 7, "miniapp");
        MINIAPP = routerType8;
        RouterType[] routerTypeArr = {routerType, routerType2, routerType3, routerType4, routerType5, routerType6, routerType7, routerType8};
        $VALUES = routerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(routerTypeArr);
    }

    public static RouterType valueOf(String str) {
        return (RouterType) Enum.valueOf(RouterType.class, str);
    }

    public RouterType(String str, int i, String str2) {
        this.type = str2;
    }
}
