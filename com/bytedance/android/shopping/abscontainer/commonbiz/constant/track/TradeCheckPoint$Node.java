package com.bytedance.android.shopping.abscontainer.commonbiz.constant.track;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class TradeCheckPoint$Node {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TradeCheckPoint$Node[] $VALUES;
    public static final TradeCheckPoint$Node CHECK_ORDER_START;
    public static final TradeCheckPoint$Node EDIT_REQUEST_FAILED;
    public static final TradeCheckPoint$Node EDIT_REQUEST_START;
    public static final TradeCheckPoint$Node EDIT_REQUEST_SUCCESS;
    public static final TradeCheckPoint$Node ENTER_PAGE;
    public static final TradeCheckPoint$Node ERROR_PAGE_SHOW;
    public static final TradeCheckPoint$Node GOTO_PAGE;
    public static final TradeCheckPoint$Node ORDER_REQUEST_FAILED;
    public static final TradeCheckPoint$Node ORDER_REQUEST_START;
    public static final TradeCheckPoint$Node ORDER_REQUEST_SUCCESS;
    public static final TradeCheckPoint$Node PAY_START;
    public static final TradeCheckPoint$Node RENDER_REQUEST_FAILED;
    public static final TradeCheckPoint$Node RENDER_REQUEST_START;
    public static final TradeCheckPoint$Node RENDER_REQUEST_SUCCESS;
    public final String rawValue;

    public static EnumEntries<TradeCheckPoint$Node> getEntries() {
        return $ENTRIES;
    }

    public final String getRawValue() {
        return this.rawValue;
    }

    public static TradeCheckPoint$Node[] values() {
        return (TradeCheckPoint$Node[]) $VALUES.clone();
    }

    static {
        TradeCheckPoint$Node tradeCheckPoint$Node = new TradeCheckPoint$Node("ENTER_PAGE", 0, "enter_page");
        ENTER_PAGE = tradeCheckPoint$Node;
        TradeCheckPoint$Node tradeCheckPoint$Node2 = new TradeCheckPoint$Node("RENDER_REQUEST_START", 1, "render_request_start");
        RENDER_REQUEST_START = tradeCheckPoint$Node2;
        TradeCheckPoint$Node tradeCheckPoint$Node3 = new TradeCheckPoint$Node("RENDER_REQUEST_SUCCESS", 2, "render_request_success");
        RENDER_REQUEST_SUCCESS = tradeCheckPoint$Node3;
        TradeCheckPoint$Node tradeCheckPoint$Node4 = new TradeCheckPoint$Node("RENDER_REQUEST_FAILED", 3, "render_request_failed");
        RENDER_REQUEST_FAILED = tradeCheckPoint$Node4;
        TradeCheckPoint$Node tradeCheckPoint$Node5 = new TradeCheckPoint$Node("ERROR_PAGE_SHOW", 4, "error_page_show");
        ERROR_PAGE_SHOW = tradeCheckPoint$Node5;
        TradeCheckPoint$Node tradeCheckPoint$Node6 = new TradeCheckPoint$Node("EDIT_REQUEST_START", 5, "edit_request_start");
        EDIT_REQUEST_START = tradeCheckPoint$Node6;
        TradeCheckPoint$Node tradeCheckPoint$Node7 = new TradeCheckPoint$Node("EDIT_REQUEST_SUCCESS", 6, "edit_request_success");
        EDIT_REQUEST_SUCCESS = tradeCheckPoint$Node7;
        TradeCheckPoint$Node tradeCheckPoint$Node8 = new TradeCheckPoint$Node("EDIT_REQUEST_FAILED", 7, "edit_request_failed");
        EDIT_REQUEST_FAILED = tradeCheckPoint$Node8;
        TradeCheckPoint$Node tradeCheckPoint$Node9 = new TradeCheckPoint$Node("ORDER_REQUEST_START", 8, "order_request_start");
        ORDER_REQUEST_START = tradeCheckPoint$Node9;
        TradeCheckPoint$Node tradeCheckPoint$Node10 = new TradeCheckPoint$Node("ORDER_REQUEST_SUCCESS", 9, "order_request_success");
        ORDER_REQUEST_SUCCESS = tradeCheckPoint$Node10;
        TradeCheckPoint$Node tradeCheckPoint$Node11 = new TradeCheckPoint$Node("ORDER_REQUEST_FAILED", 10, "order_request_failed");
        ORDER_REQUEST_FAILED = tradeCheckPoint$Node11;
        TradeCheckPoint$Node tradeCheckPoint$Node12 = new TradeCheckPoint$Node("PAY_START", 11, "pay_start");
        PAY_START = tradeCheckPoint$Node12;
        TradeCheckPoint$Node tradeCheckPoint$Node13 = new TradeCheckPoint$Node("CHECK_ORDER_START", 12, "check_order_start");
        CHECK_ORDER_START = tradeCheckPoint$Node13;
        TradeCheckPoint$Node tradeCheckPoint$Node14 = new TradeCheckPoint$Node("GOTO_PAGE", 13, "goto_page");
        GOTO_PAGE = tradeCheckPoint$Node14;
        TradeCheckPoint$Node[] tradeCheckPoint$NodeArr = {tradeCheckPoint$Node, tradeCheckPoint$Node2, tradeCheckPoint$Node3, tradeCheckPoint$Node4, tradeCheckPoint$Node5, tradeCheckPoint$Node6, tradeCheckPoint$Node7, tradeCheckPoint$Node8, tradeCheckPoint$Node9, tradeCheckPoint$Node10, tradeCheckPoint$Node11, tradeCheckPoint$Node12, tradeCheckPoint$Node13, tradeCheckPoint$Node14};
        $VALUES = tradeCheckPoint$NodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tradeCheckPoint$NodeArr);
    }

    public static TradeCheckPoint$Node valueOf(String str) {
        return (TradeCheckPoint$Node) Enum.valueOf(TradeCheckPoint$Node.class, str);
    }

    public TradeCheckPoint$Node(String str, int i, String str2) {
        this.rawValue = str2;
    }
}
