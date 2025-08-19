package com.bytedance.android.shopping.buynow.monitor.param;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class BuyNowOrderNode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BuyNowOrderNode[] $VALUES;
    public static final BuyNowOrderNode END;
    public static final BuyNowOrderNode INITIAL;
    public static final BuyNowOrderNode ORDER_CHECK_END;
    public static final BuyNowOrderNode ORDER_CHECK_START;
    public static final BuyNowOrderNode ORDER_CREATE_END;
    public static final BuyNowOrderNode ORDER_CREATE_NET_END;
    public static final BuyNowOrderNode ORDER_CREATE_NET_START;
    public static final BuyNowOrderNode ORDER_CREATE_START;
    public static final BuyNowOrderNode ORDER_SUBMIT;
    public static final BuyNowOrderNode ORDER_TTPAY_CALL_END;
    public static final BuyNowOrderNode ORDER_TTPAY_CALL_START;
    public static final BuyNowOrderNode ORDER_TTPAY_CHECK_PAY_START;
    public static final BuyNowOrderNode ORDER_TTPAY_CONFIRM_PAY_START;
    public static final BuyNowOrderNode ORDER_TTPAY_END;
    public static final BuyNowOrderNode ORDER_TTPAY_START;
    public static final BuyNowOrderNode REQUEST_END;
    public static final BuyNowOrderNode REQUEST_START;
    public static final BuyNowOrderNode STANDARD_RENDER_END;
    public static final BuyNowOrderNode STANDARD_RENDER_START;
    public final String value;

    public static EnumEntries<BuyNowOrderNode> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static BuyNowOrderNode[] values() {
        return (BuyNowOrderNode[]) $VALUES.clone();
    }

    static {
        BuyNowOrderNode buyNowOrderNode = new BuyNowOrderNode("ORDER_SUBMIT", 0, "C_ORDER_SUBMIT");
        ORDER_SUBMIT = buyNowOrderNode;
        BuyNowOrderNode buyNowOrderNode2 = new BuyNowOrderNode("ORDER_CREATE_START", 1, "C_ORDER_CREATE_START");
        ORDER_CREATE_START = buyNowOrderNode2;
        BuyNowOrderNode buyNowOrderNode3 = new BuyNowOrderNode("ORDER_CREATE_NET_START", 2, "C_ORDER_CREATE_NET_START");
        ORDER_CREATE_NET_START = buyNowOrderNode3;
        BuyNowOrderNode buyNowOrderNode4 = new BuyNowOrderNode("ORDER_CREATE_NET_END", 3, "C_ORDER_CREATE_NET_END");
        ORDER_CREATE_NET_END = buyNowOrderNode4;
        BuyNowOrderNode buyNowOrderNode5 = new BuyNowOrderNode("ORDER_CREATE_END", 4, "C_ORDER_CREATE_END");
        ORDER_CREATE_END = buyNowOrderNode5;
        BuyNowOrderNode buyNowOrderNode6 = new BuyNowOrderNode("ORDER_TTPAY_CALL_START", 5, "C_ORDER_TTPAY_CALL_START");
        ORDER_TTPAY_CALL_START = buyNowOrderNode6;
        BuyNowOrderNode buyNowOrderNode7 = new BuyNowOrderNode("ORDER_TTPAY_START", 6, "C_ORDER_TTPAY_START");
        ORDER_TTPAY_START = buyNowOrderNode7;
        BuyNowOrderNode buyNowOrderNode8 = new BuyNowOrderNode("ORDER_TTPAY_CONFIRM_PAY_START", 7, "C_ORDER_TTPAY_CONFIRM_PAY_START");
        ORDER_TTPAY_CONFIRM_PAY_START = buyNowOrderNode8;
        BuyNowOrderNode buyNowOrderNode9 = new BuyNowOrderNode("ORDER_TTPAY_CHECK_PAY_START", 8, "C_ORDER_TTPAY_CHECK_PAY_START");
        ORDER_TTPAY_CHECK_PAY_START = buyNowOrderNode9;
        BuyNowOrderNode buyNowOrderNode10 = new BuyNowOrderNode("ORDER_TTPAY_END", 9, "C_ORDER_TTPAY_END");
        ORDER_TTPAY_END = buyNowOrderNode10;
        BuyNowOrderNode buyNowOrderNode11 = new BuyNowOrderNode("ORDER_TTPAY_CALL_END", 10, "C_ORDER_TTPAY_CALL_END");
        ORDER_TTPAY_CALL_END = buyNowOrderNode11;
        BuyNowOrderNode buyNowOrderNode12 = new BuyNowOrderNode("ORDER_CHECK_START", 11, "C_ORDER_CHECK_START");
        ORDER_CHECK_START = buyNowOrderNode12;
        BuyNowOrderNode buyNowOrderNode13 = new BuyNowOrderNode("ORDER_CHECK_END", 12, "C_ORDER_CHECK_END");
        ORDER_CHECK_END = buyNowOrderNode13;
        BuyNowOrderNode buyNowOrderNode14 = new BuyNowOrderNode("END", 13, "C_END");
        END = buyNowOrderNode14;
        BuyNowOrderNode buyNowOrderNode15 = new BuyNowOrderNode("INITIAL", 14, "initial");
        INITIAL = buyNowOrderNode15;
        BuyNowOrderNode buyNowOrderNode16 = new BuyNowOrderNode("REQUEST_START", 15, "request_start");
        REQUEST_START = buyNowOrderNode16;
        BuyNowOrderNode buyNowOrderNode17 = new BuyNowOrderNode("REQUEST_END", 16, "request_end");
        REQUEST_END = buyNowOrderNode17;
        BuyNowOrderNode buyNowOrderNode18 = new BuyNowOrderNode("STANDARD_RENDER_START", 17, "render_start");
        STANDARD_RENDER_START = buyNowOrderNode18;
        BuyNowOrderNode buyNowOrderNode19 = new BuyNowOrderNode("STANDARD_RENDER_END", 18, "render_end");
        STANDARD_RENDER_END = buyNowOrderNode19;
        BuyNowOrderNode[] buyNowOrderNodeArr = {buyNowOrderNode, buyNowOrderNode2, buyNowOrderNode3, buyNowOrderNode4, buyNowOrderNode5, buyNowOrderNode6, buyNowOrderNode7, buyNowOrderNode8, buyNowOrderNode9, buyNowOrderNode10, buyNowOrderNode11, buyNowOrderNode12, buyNowOrderNode13, buyNowOrderNode14, buyNowOrderNode15, buyNowOrderNode16, buyNowOrderNode17, buyNowOrderNode18, buyNowOrderNode19};
        $VALUES = buyNowOrderNodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(buyNowOrderNodeArr);
    }

    public static BuyNowOrderNode valueOf(String str) {
        return (BuyNowOrderNode) Enum.valueOf(BuyNowOrderNode.class, str);
    }

    public BuyNowOrderNode(String str, int i, String str2) {
        this.value = str2;
    }
}
