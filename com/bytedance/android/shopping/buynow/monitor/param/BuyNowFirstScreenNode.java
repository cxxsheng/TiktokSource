package com.bytedance.android.shopping.buynow.monitor.param;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class BuyNowFirstScreenNode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BuyNowFirstScreenNode[] $VALUES;
    public static final BuyNowFirstScreenNode CACHE_RENDER_END;
    public static final BuyNowFirstScreenNode CACHE_RENDER_START;
    public static final BuyNowFirstScreenNode CONTAINER_INIT_START;
    public static final BuyNowFirstScreenNode END;
    public static final BuyNowFirstScreenNode FETCH_END;
    public static final BuyNowFirstScreenNode FETCH_START;
    public static final BuyNowFirstScreenNode INITIAL;
    public static final BuyNowFirstScreenNode INTERACTIVE;
    public static final BuyNowFirstScreenNode NATIVE_NET_END;
    public static final BuyNowFirstScreenNode NATIVE_NET_START;
    public static final BuyNowFirstScreenNode PAGE_INIT_END;
    public static final BuyNowFirstScreenNode PAGE_START;
    public static final BuyNowFirstScreenNode PARSE_RESPONSE_END;
    public static final BuyNowFirstScreenNode PARSE_RESPONSE_START;
    public static final BuyNowFirstScreenNode PARSE_SCHEMA_END;
    public static final BuyNowFirstScreenNode PARSE_SCHEMA_START;
    public static final BuyNowFirstScreenNode PRELOAD_TEMPLATE_END;
    public static final BuyNowFirstScreenNode PRELOAD_TEMPLATE_START;
    public static final BuyNowFirstScreenNode QUERY_PARAM_END;
    public static final BuyNowFirstScreenNode QUERY_PARAM_START;
    public static final BuyNowFirstScreenNode RENDER_END;
    public static final BuyNowFirstScreenNode RENDER_START;
    public static final BuyNowFirstScreenNode REQUEST_END;
    public static final BuyNowFirstScreenNode REQUEST_START;
    public static final BuyNowFirstScreenNode STANDARD_RENDER_END;
    public static final BuyNowFirstScreenNode STANDARD_RENDER_START;
    public static final BuyNowFirstScreenNode T_REAL_SERVER_END;
    public static final BuyNowFirstScreenNode T_REAL_SERVER_START;
    public static final BuyNowFirstScreenNode YATA_INIT_END;
    public static final BuyNowFirstScreenNode YATA_INIT_START;
    public static final BuyNowFirstScreenNode YATA_RENDER_END;
    public static final BuyNowFirstScreenNode YATA_RENDER_START;
    public final String value;

    public static EnumEntries<BuyNowFirstScreenNode> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static BuyNowFirstScreenNode[] values() {
        return (BuyNowFirstScreenNode[]) $VALUES.clone();
    }

    static {
        BuyNowFirstScreenNode buyNowFirstScreenNode = new BuyNowFirstScreenNode("PRELOAD_TEMPLATE_START", 0, "preload_template_start");
        PRELOAD_TEMPLATE_START = buyNowFirstScreenNode;
        BuyNowFirstScreenNode buyNowFirstScreenNode2 = new BuyNowFirstScreenNode("PRELOAD_TEMPLATE_END", 1, "preload_template_end");
        PRELOAD_TEMPLATE_END = buyNowFirstScreenNode2;
        BuyNowFirstScreenNode buyNowFirstScreenNode3 = new BuyNowFirstScreenNode("PARSE_SCHEMA_START", 2, "C_PARSE_SCHEMA_START");
        PARSE_SCHEMA_START = buyNowFirstScreenNode3;
        BuyNowFirstScreenNode buyNowFirstScreenNode4 = new BuyNowFirstScreenNode("PARSE_SCHEMA_END", 3, "C_PARSE_SCHEMA_END");
        PARSE_SCHEMA_END = buyNowFirstScreenNode4;
        BuyNowFirstScreenNode buyNowFirstScreenNode5 = new BuyNowFirstScreenNode("QUERY_PARAM_START", 4, "C_QUERY_PARAM_START");
        QUERY_PARAM_START = buyNowFirstScreenNode5;
        BuyNowFirstScreenNode buyNowFirstScreenNode6 = new BuyNowFirstScreenNode("QUERY_PARAM_END", 5, "C_QUERY_PARAM_END");
        QUERY_PARAM_END = buyNowFirstScreenNode6;
        BuyNowFirstScreenNode buyNowFirstScreenNode7 = new BuyNowFirstScreenNode("NATIVE_NET_START", 6, "C_native_net_start_time");
        NATIVE_NET_START = buyNowFirstScreenNode7;
        BuyNowFirstScreenNode buyNowFirstScreenNode8 = new BuyNowFirstScreenNode("NATIVE_NET_END", 7, "C_native_net_end_time");
        NATIVE_NET_END = buyNowFirstScreenNode8;
        BuyNowFirstScreenNode buyNowFirstScreenNode9 = new BuyNowFirstScreenNode("FETCH_START", 8, "T_MAIN_FETCH_START");
        FETCH_START = buyNowFirstScreenNode9;
        BuyNowFirstScreenNode buyNowFirstScreenNode10 = new BuyNowFirstScreenNode("FETCH_END", 9, "T_MAIN_FETCH_END");
        FETCH_END = buyNowFirstScreenNode10;
        BuyNowFirstScreenNode buyNowFirstScreenNode11 = new BuyNowFirstScreenNode("PARSE_RESPONSE_START", 10, "C_PARSE_RESPONSE_START");
        PARSE_RESPONSE_START = buyNowFirstScreenNode11;
        BuyNowFirstScreenNode buyNowFirstScreenNode12 = new BuyNowFirstScreenNode("PARSE_RESPONSE_END", 11, "C_PARSE_RESPONSE_END");
        PARSE_RESPONSE_END = buyNowFirstScreenNode12;
        BuyNowFirstScreenNode buyNowFirstScreenNode13 = new BuyNowFirstScreenNode("T_REAL_SERVER_START", 12, "T_REAL_SERVER_START");
        T_REAL_SERVER_START = buyNowFirstScreenNode13;
        BuyNowFirstScreenNode buyNowFirstScreenNode14 = new BuyNowFirstScreenNode("T_REAL_SERVER_END", 13, "T_REAL_SERVER_END");
        T_REAL_SERVER_END = buyNowFirstScreenNode14;
        BuyNowFirstScreenNode buyNowFirstScreenNode15 = new BuyNowFirstScreenNode("CONTAINER_INIT_START", 14, "T_CONTAINER_INIT");
        CONTAINER_INIT_START = buyNowFirstScreenNode15;
        BuyNowFirstScreenNode buyNowFirstScreenNode16 = new BuyNowFirstScreenNode("PAGE_START", 15, "T_PAGE_START");
        PAGE_START = buyNowFirstScreenNode16;
        BuyNowFirstScreenNode buyNowFirstScreenNode17 = new BuyNowFirstScreenNode("PAGE_INIT_END", 16, "C_PAGE_INIT_END");
        PAGE_INIT_END = buyNowFirstScreenNode17;
        BuyNowFirstScreenNode buyNowFirstScreenNode18 = new BuyNowFirstScreenNode("YATA_INIT_START", 17, "C_INIT_YATA_START");
        YATA_INIT_START = buyNowFirstScreenNode18;
        BuyNowFirstScreenNode buyNowFirstScreenNode19 = new BuyNowFirstScreenNode("YATA_INIT_END", 18, "C_INIT_YATA_END");
        YATA_INIT_END = buyNowFirstScreenNode19;
        BuyNowFirstScreenNode buyNowFirstScreenNode20 = new BuyNowFirstScreenNode("YATA_RENDER_START", 19, "C_YATA_RENDER_START");
        YATA_RENDER_START = buyNowFirstScreenNode20;
        BuyNowFirstScreenNode buyNowFirstScreenNode21 = new BuyNowFirstScreenNode("YATA_RENDER_END", 20, "C_YATA_RENDER_END");
        YATA_RENDER_END = buyNowFirstScreenNode21;
        BuyNowFirstScreenNode buyNowFirstScreenNode22 = new BuyNowFirstScreenNode("CACHE_RENDER_START", 21, "C_CACHE_RENDER_START");
        CACHE_RENDER_START = buyNowFirstScreenNode22;
        BuyNowFirstScreenNode buyNowFirstScreenNode23 = new BuyNowFirstScreenNode("CACHE_RENDER_END", 22, "C_CACHE_RENDER_END");
        CACHE_RENDER_END = buyNowFirstScreenNode23;
        BuyNowFirstScreenNode buyNowFirstScreenNode24 = new BuyNowFirstScreenNode("RENDER_START", 23, "T_RENDER_START");
        RENDER_START = buyNowFirstScreenNode24;
        BuyNowFirstScreenNode buyNowFirstScreenNode25 = new BuyNowFirstScreenNode("RENDER_END", 24, "T_RENDER_END");
        RENDER_END = buyNowFirstScreenNode25;
        BuyNowFirstScreenNode buyNowFirstScreenNode26 = new BuyNowFirstScreenNode("INTERACTIVE", 25, "T_INTERACTIVE");
        INTERACTIVE = buyNowFirstScreenNode26;
        BuyNowFirstScreenNode buyNowFirstScreenNode27 = new BuyNowFirstScreenNode("INITIAL", 26, "initial");
        INITIAL = buyNowFirstScreenNode27;
        BuyNowFirstScreenNode buyNowFirstScreenNode28 = new BuyNowFirstScreenNode("REQUEST_START", 27, "request_start");
        REQUEST_START = buyNowFirstScreenNode28;
        BuyNowFirstScreenNode buyNowFirstScreenNode29 = new BuyNowFirstScreenNode("REQUEST_END", 28, "request_end");
        REQUEST_END = buyNowFirstScreenNode29;
        BuyNowFirstScreenNode buyNowFirstScreenNode30 = new BuyNowFirstScreenNode("STANDARD_RENDER_START", 29, "render_start");
        STANDARD_RENDER_START = buyNowFirstScreenNode30;
        BuyNowFirstScreenNode buyNowFirstScreenNode31 = new BuyNowFirstScreenNode("STANDARD_RENDER_END", 30, "render_end");
        STANDARD_RENDER_END = buyNowFirstScreenNode31;
        BuyNowFirstScreenNode buyNowFirstScreenNode32 = new BuyNowFirstScreenNode("END", 31, "end");
        END = buyNowFirstScreenNode32;
        BuyNowFirstScreenNode[] buyNowFirstScreenNodeArr = {buyNowFirstScreenNode, buyNowFirstScreenNode2, buyNowFirstScreenNode3, buyNowFirstScreenNode4, buyNowFirstScreenNode5, buyNowFirstScreenNode6, buyNowFirstScreenNode7, buyNowFirstScreenNode8, buyNowFirstScreenNode9, buyNowFirstScreenNode10, buyNowFirstScreenNode11, buyNowFirstScreenNode12, buyNowFirstScreenNode13, buyNowFirstScreenNode14, buyNowFirstScreenNode15, buyNowFirstScreenNode16, buyNowFirstScreenNode17, buyNowFirstScreenNode18, buyNowFirstScreenNode19, buyNowFirstScreenNode20, buyNowFirstScreenNode21, buyNowFirstScreenNode22, buyNowFirstScreenNode23, buyNowFirstScreenNode24, buyNowFirstScreenNode25, buyNowFirstScreenNode26, buyNowFirstScreenNode27, buyNowFirstScreenNode28, buyNowFirstScreenNode29, buyNowFirstScreenNode30, buyNowFirstScreenNode31, buyNowFirstScreenNode32};
        $VALUES = buyNowFirstScreenNodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(buyNowFirstScreenNodeArr);
    }

    public static BuyNowFirstScreenNode valueOf(String str) {
        return (BuyNowFirstScreenNode) Enum.valueOf(BuyNowFirstScreenNode.class, str);
    }

    public BuyNowFirstScreenNode(String str, int i, String str2) {
        this.value = str2;
    }
}
