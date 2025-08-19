package com.bytedance.android.shopping.sku.common.monitor.duration;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class SkuYataFirstScreenPoint {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SkuYataFirstScreenPoint[] $VALUES;
    public static final SkuYataFirstScreenPoint END;
    public static final SkuYataFirstScreenPoint PARSE_RESPONSE_END;
    public static final SkuYataFirstScreenPoint PARSE_RESPONSE_START;
    public static final SkuYataFirstScreenPoint QUERY_NET_END;
    public static final SkuYataFirstScreenPoint QUERY_NET_START;
    public static final SkuYataFirstScreenPoint RENDER_END;
    public static final SkuYataFirstScreenPoint RENDER_START;
    public static final SkuYataFirstScreenPoint REQUEST_END;
    public static final SkuYataFirstScreenPoint REQUEST_START;
    public static final SkuYataFirstScreenPoint START;
    public final String value;

    public static EnumEntries<SkuYataFirstScreenPoint> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static SkuYataFirstScreenPoint[] values() {
        return (SkuYataFirstScreenPoint[]) $VALUES.clone();
    }

    static {
        SkuYataFirstScreenPoint skuYataFirstScreenPoint = new SkuYataFirstScreenPoint("START", 0, "initial");
        START = skuYataFirstScreenPoint;
        SkuYataFirstScreenPoint skuYataFirstScreenPoint2 = new SkuYataFirstScreenPoint("REQUEST_START", 1, "request_start");
        REQUEST_START = skuYataFirstScreenPoint2;
        SkuYataFirstScreenPoint skuYataFirstScreenPoint3 = new SkuYataFirstScreenPoint("QUERY_NET_START", 2, "query_net_start");
        QUERY_NET_START = skuYataFirstScreenPoint3;
        SkuYataFirstScreenPoint skuYataFirstScreenPoint4 = new SkuYataFirstScreenPoint("QUERY_NET_END", 3, "query_net_end");
        QUERY_NET_END = skuYataFirstScreenPoint4;
        SkuYataFirstScreenPoint skuYataFirstScreenPoint5 = new SkuYataFirstScreenPoint("PARSE_RESPONSE_START", 4, "parse_response_start");
        PARSE_RESPONSE_START = skuYataFirstScreenPoint5;
        SkuYataFirstScreenPoint skuYataFirstScreenPoint6 = new SkuYataFirstScreenPoint("PARSE_RESPONSE_END", 5, "parse_response_end");
        PARSE_RESPONSE_END = skuYataFirstScreenPoint6;
        SkuYataFirstScreenPoint skuYataFirstScreenPoint7 = new SkuYataFirstScreenPoint("REQUEST_END", 6, "request_end");
        REQUEST_END = skuYataFirstScreenPoint7;
        SkuYataFirstScreenPoint skuYataFirstScreenPoint8 = new SkuYataFirstScreenPoint("RENDER_START", 7, "render_start");
        RENDER_START = skuYataFirstScreenPoint8;
        SkuYataFirstScreenPoint skuYataFirstScreenPoint9 = new SkuYataFirstScreenPoint("RENDER_END", 8, "render_end");
        RENDER_END = skuYataFirstScreenPoint9;
        SkuYataFirstScreenPoint skuYataFirstScreenPoint10 = new SkuYataFirstScreenPoint("END", 9, "end");
        END = skuYataFirstScreenPoint10;
        SkuYataFirstScreenPoint[] skuYataFirstScreenPointArr = {skuYataFirstScreenPoint, skuYataFirstScreenPoint2, skuYataFirstScreenPoint3, skuYataFirstScreenPoint4, skuYataFirstScreenPoint5, skuYataFirstScreenPoint6, skuYataFirstScreenPoint7, skuYataFirstScreenPoint8, skuYataFirstScreenPoint9, skuYataFirstScreenPoint10};
        $VALUES = skuYataFirstScreenPointArr;
        $ENTRIES = EnumEntriesKt.enumEntries(skuYataFirstScreenPointArr);
    }

    public static SkuYataFirstScreenPoint valueOf(String str) {
        return (SkuYataFirstScreenPoint) Enum.valueOf(SkuYataFirstScreenPoint.class, str);
    }

    public SkuYataFirstScreenPoint(String str, int i, String str2) {
        this.value = str2;
    }
}
