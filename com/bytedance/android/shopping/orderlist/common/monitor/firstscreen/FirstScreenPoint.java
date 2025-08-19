package com.bytedance.android.shopping.orderlist.common.monitor.firstscreen;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class FirstScreenPoint {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FirstScreenPoint[] $VALUES;
    public static final FirstScreenPoint CONTAINER_INIT_END;
    public static final FirstScreenPoint CONTAINER_INIT_START;
    public static final FirstScreenPoint C_PAGE_INIT;
    public static final FirstScreenPoint END;
    public static final FirstScreenPoint FETCH_END;
    public static final FirstScreenPoint FETCH_START;
    public static final FirstScreenPoint INITIAL;
    public static final FirstScreenPoint INTERACTIVE;
    public static final FirstScreenPoint PAGE_INIT_END;
    public static final FirstScreenPoint PAGE_INIT_START;
    public static final FirstScreenPoint PARSE_RESPONSE_END;
    public static final FirstScreenPoint PARSE_RESPONSE_START;
    public static final FirstScreenPoint PARSE_SCHEMA_END;
    public static final FirstScreenPoint PARSE_SCHEMA_START;
    public static final FirstScreenPoint PRELOAD_TEMPLATE_END;
    public static final FirstScreenPoint PRELOAD_TEMPLATE_START;
    public static final FirstScreenPoint QUERY_NET_END;
    public static final FirstScreenPoint QUERY_NET_START;
    public static final FirstScreenPoint RENDER_END;
    public static final FirstScreenPoint RENDER_START;
    public static final FirstScreenPoint REQUEST_END;
    public static final FirstScreenPoint REQUEST_START;
    public static final FirstScreenPoint T_CONTAINER_INIT;
    public static final FirstScreenPoint YATA_INIT_END;
    public static final FirstScreenPoint YATA_INIT_START;
    public static final FirstScreenPoint YATA_RENDER_END;
    public static final FirstScreenPoint YATA_RENDER_START;
    public final String value;

    public static EnumEntries<FirstScreenPoint> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static FirstScreenPoint[] values() {
        return (FirstScreenPoint[]) $VALUES.clone();
    }

    static {
        FirstScreenPoint firstScreenPoint = new FirstScreenPoint("INITIAL", 0, "initial");
        INITIAL = firstScreenPoint;
        FirstScreenPoint firstScreenPoint2 = new FirstScreenPoint("PRELOAD_TEMPLATE_START", 1, "preload_template_start");
        PRELOAD_TEMPLATE_START = firstScreenPoint2;
        FirstScreenPoint firstScreenPoint3 = new FirstScreenPoint("PRELOAD_TEMPLATE_END", 2, "preload_template_end");
        PRELOAD_TEMPLATE_END = firstScreenPoint3;
        FirstScreenPoint firstScreenPoint4 = new FirstScreenPoint("PARSE_SCHEMA_START", 3, "parse_schema_start");
        PARSE_SCHEMA_START = firstScreenPoint4;
        FirstScreenPoint firstScreenPoint5 = new FirstScreenPoint("PARSE_SCHEMA_END", 4, "parse_schema_end");
        PARSE_SCHEMA_END = firstScreenPoint5;
        FirstScreenPoint firstScreenPoint6 = new FirstScreenPoint("REQUEST_START", 5, "request_start");
        REQUEST_START = firstScreenPoint6;
        FirstScreenPoint firstScreenPoint7 = new FirstScreenPoint("REQUEST_END", 6, "request_end");
        REQUEST_END = firstScreenPoint7;
        FirstScreenPoint firstScreenPoint8 = new FirstScreenPoint("QUERY_NET_START", 7, "query_net_start");
        QUERY_NET_START = firstScreenPoint8;
        FirstScreenPoint firstScreenPoint9 = new FirstScreenPoint("QUERY_NET_END", 8, "query_net_end");
        QUERY_NET_END = firstScreenPoint9;
        FirstScreenPoint firstScreenPoint10 = new FirstScreenPoint("PARSE_RESPONSE_START", 9, "parse_response_start");
        PARSE_RESPONSE_START = firstScreenPoint10;
        FirstScreenPoint firstScreenPoint11 = new FirstScreenPoint("PARSE_RESPONSE_END", 10, "parse_response_end");
        PARSE_RESPONSE_END = firstScreenPoint11;
        FirstScreenPoint firstScreenPoint12 = new FirstScreenPoint("CONTAINER_INIT_START", 11, "container_init_start");
        CONTAINER_INIT_START = firstScreenPoint12;
        FirstScreenPoint firstScreenPoint13 = new FirstScreenPoint("CONTAINER_INIT_END", 12, "container_init_end");
        CONTAINER_INIT_END = firstScreenPoint13;
        FirstScreenPoint firstScreenPoint14 = new FirstScreenPoint("PAGE_INIT_START", 13, "page_init_start");
        PAGE_INIT_START = firstScreenPoint14;
        FirstScreenPoint firstScreenPoint15 = new FirstScreenPoint("PAGE_INIT_END", 14, "page_init_end");
        PAGE_INIT_END = firstScreenPoint15;
        FirstScreenPoint firstScreenPoint16 = new FirstScreenPoint("YATA_INIT_START", 15, "yata_init_start");
        YATA_INIT_START = firstScreenPoint16;
        FirstScreenPoint firstScreenPoint17 = new FirstScreenPoint("YATA_INIT_END", 16, "yata_init_end");
        YATA_INIT_END = firstScreenPoint17;
        FirstScreenPoint firstScreenPoint18 = new FirstScreenPoint("YATA_RENDER_START", 17, "yata_render_start");
        YATA_RENDER_START = firstScreenPoint18;
        FirstScreenPoint firstScreenPoint19 = new FirstScreenPoint("YATA_RENDER_END", 18, "yata_render_end");
        YATA_RENDER_END = firstScreenPoint19;
        FirstScreenPoint firstScreenPoint20 = new FirstScreenPoint("RENDER_START", 19, "render_start");
        RENDER_START = firstScreenPoint20;
        FirstScreenPoint firstScreenPoint21 = new FirstScreenPoint("RENDER_END", 20, "render_end");
        RENDER_END = firstScreenPoint21;
        FirstScreenPoint firstScreenPoint22 = new FirstScreenPoint("C_PAGE_INIT", 21, "C_PAGE_INIT");
        C_PAGE_INIT = firstScreenPoint22;
        FirstScreenPoint firstScreenPoint23 = new FirstScreenPoint("T_CONTAINER_INIT", 22, "T_CONTAINER_INIT");
        T_CONTAINER_INIT = firstScreenPoint23;
        FirstScreenPoint firstScreenPoint24 = new FirstScreenPoint("FETCH_START", 23, "T_MAIN_FETCH_START");
        FETCH_START = firstScreenPoint24;
        FirstScreenPoint firstScreenPoint25 = new FirstScreenPoint("FETCH_END", 24, "T_MAIN_FETCH_END");
        FETCH_END = firstScreenPoint25;
        FirstScreenPoint firstScreenPoint26 = new FirstScreenPoint("INTERACTIVE", 25, "T_INTERACTIVE");
        INTERACTIVE = firstScreenPoint26;
        FirstScreenPoint firstScreenPoint27 = new FirstScreenPoint("END", 26, "end");
        END = firstScreenPoint27;
        FirstScreenPoint[] firstScreenPointArr = {firstScreenPoint, firstScreenPoint2, firstScreenPoint3, firstScreenPoint4, firstScreenPoint5, firstScreenPoint6, firstScreenPoint7, firstScreenPoint8, firstScreenPoint9, firstScreenPoint10, firstScreenPoint11, firstScreenPoint12, firstScreenPoint13, firstScreenPoint14, firstScreenPoint15, firstScreenPoint16, firstScreenPoint17, firstScreenPoint18, firstScreenPoint19, firstScreenPoint20, firstScreenPoint21, firstScreenPoint22, firstScreenPoint23, firstScreenPoint24, firstScreenPoint25, firstScreenPoint26, firstScreenPoint27};
        $VALUES = firstScreenPointArr;
        $ENTRIES = EnumEntriesKt.enumEntries(firstScreenPointArr);
    }

    public static FirstScreenPoint valueOf(String str) {
        return (FirstScreenPoint) Enum.valueOf(FirstScreenPoint.class, str);
    }

    public FirstScreenPoint(String str, int i, String str2) {
        this.value = str2;
    }
}
