package com.bytedance.android.shopping.collect.monitor.duration;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class CollectYataFirstScreenPoint {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CollectYataFirstScreenPoint[] $VALUES;
    public static final CollectYataFirstScreenPoint END;
    public static final CollectYataFirstScreenPoint PARSE_RESPONSE_END;
    public static final CollectYataFirstScreenPoint PARSE_RESPONSE_START;
    public static final CollectYataFirstScreenPoint QUERY_NET_END;
    public static final CollectYataFirstScreenPoint QUERY_NET_START;
    public static final CollectYataFirstScreenPoint RENDER_END;
    public static final CollectYataFirstScreenPoint RENDER_START;
    public static final CollectYataFirstScreenPoint REQUEST_END;
    public static final CollectYataFirstScreenPoint REQUEST_START;
    public static final CollectYataFirstScreenPoint START;
    public final String value;

    public static EnumEntries<CollectYataFirstScreenPoint> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static CollectYataFirstScreenPoint[] values() {
        return (CollectYataFirstScreenPoint[]) $VALUES.clone();
    }

    static {
        CollectYataFirstScreenPoint collectYataFirstScreenPoint = new CollectYataFirstScreenPoint("START", 0, "initial");
        START = collectYataFirstScreenPoint;
        CollectYataFirstScreenPoint collectYataFirstScreenPoint2 = new CollectYataFirstScreenPoint("REQUEST_START", 1, "request_start");
        REQUEST_START = collectYataFirstScreenPoint2;
        CollectYataFirstScreenPoint collectYataFirstScreenPoint3 = new CollectYataFirstScreenPoint("QUERY_NET_START", 2, "query_net_start");
        QUERY_NET_START = collectYataFirstScreenPoint3;
        CollectYataFirstScreenPoint collectYataFirstScreenPoint4 = new CollectYataFirstScreenPoint("QUERY_NET_END", 3, "query_net_end");
        QUERY_NET_END = collectYataFirstScreenPoint4;
        CollectYataFirstScreenPoint collectYataFirstScreenPoint5 = new CollectYataFirstScreenPoint("PARSE_RESPONSE_START", 4, "parse_response_start");
        PARSE_RESPONSE_START = collectYataFirstScreenPoint5;
        CollectYataFirstScreenPoint collectYataFirstScreenPoint6 = new CollectYataFirstScreenPoint("PARSE_RESPONSE_END", 5, "parse_response_end");
        PARSE_RESPONSE_END = collectYataFirstScreenPoint6;
        CollectYataFirstScreenPoint collectYataFirstScreenPoint7 = new CollectYataFirstScreenPoint("REQUEST_END", 6, "request_end");
        REQUEST_END = collectYataFirstScreenPoint7;
        CollectYataFirstScreenPoint collectYataFirstScreenPoint8 = new CollectYataFirstScreenPoint("RENDER_START", 7, "render_start");
        RENDER_START = collectYataFirstScreenPoint8;
        CollectYataFirstScreenPoint collectYataFirstScreenPoint9 = new CollectYataFirstScreenPoint("RENDER_END", 8, "render_end");
        RENDER_END = collectYataFirstScreenPoint9;
        CollectYataFirstScreenPoint collectYataFirstScreenPoint10 = new CollectYataFirstScreenPoint("END", 9, "end");
        END = collectYataFirstScreenPoint10;
        CollectYataFirstScreenPoint[] collectYataFirstScreenPointArr = {collectYataFirstScreenPoint, collectYataFirstScreenPoint2, collectYataFirstScreenPoint3, collectYataFirstScreenPoint4, collectYataFirstScreenPoint5, collectYataFirstScreenPoint6, collectYataFirstScreenPoint7, collectYataFirstScreenPoint8, collectYataFirstScreenPoint9, collectYataFirstScreenPoint10};
        $VALUES = collectYataFirstScreenPointArr;
        $ENTRIES = EnumEntriesKt.enumEntries(collectYataFirstScreenPointArr);
    }

    public static CollectYataFirstScreenPoint valueOf(String str) {
        return (CollectYataFirstScreenPoint) Enum.valueOf(CollectYataFirstScreenPoint.class, str);
    }

    public CollectYataFirstScreenPoint(String str, int i, String str2) {
        this.value = str2;
    }
}
