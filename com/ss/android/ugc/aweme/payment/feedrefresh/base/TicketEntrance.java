package com.ss.android.ugc.aweme.payment.feedrefresh.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class TicketEntrance {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TicketEntrance[] $VALUES;
    public static final TicketEntrance AUTO_OPEN_ORDER_PAGE;
    public static final TicketEntrance AUTO_SHOW;
    public static final TicketEntrance BLOCK_ORDER_PAGE_MORESKU;
    public static final TicketEntrance BUY_COMPLETE_CONTENT_SHOW_BUTTON;
    public static final TicketEntrance COLLECTION_DETAILS_PAGE;
    public static final TicketEntrance LONG_VIDEO_PLAYBACK_DETAILS_PAGE;
    public static final TicketEntrance NOTRAIL_CARD;
    public static final TicketEntrance NOTRAIL_LABEL;
    public static final TicketEntrance PAIDIAA_CONTENT_IAPBUTTON_CLICK;
    public static final TicketEntrance PAIDIAA_CONTENT_IAPCARD_CLICK;
    public static final TicketEntrance PAID_LOGO_SHOW_BUTTON;
    public static final TicketEntrance PLAYLET_COMPONENT_COUPON_CLICK;
    public static final TicketEntrance PLAYLET_COUPON_CLICK;
    public static final TicketEntrance SELECTION_PANEL;
    public static final TicketEntrance TRYEND_BLOCK;
    public static final TicketEntrance TRYEND_CHOOSEBLOCK;
    public static final TicketEntrance TRY_BUTTON;
    public final String type;

    public static EnumEntries<TicketEntrance> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static TicketEntrance[] values() {
        return (TicketEntrance[]) $VALUES.clone();
    }

    static {
        TicketEntrance ticketEntrance = new TicketEntrance("COLLECTION_DETAILS_PAGE", 0, "collection_details_page");
        COLLECTION_DETAILS_PAGE = ticketEntrance;
        TicketEntrance ticketEntrance2 = new TicketEntrance("SELECTION_PANEL", 1, "selection_panel");
        SELECTION_PANEL = ticketEntrance2;
        TicketEntrance ticketEntrance3 = new TicketEntrance("BUY_COMPLETE_CONTENT_SHOW_BUTTON", 2, "buy_complete_content_show_button");
        BUY_COMPLETE_CONTENT_SHOW_BUTTON = ticketEntrance3;
        TicketEntrance ticketEntrance4 = new TicketEntrance("AUTO_SHOW", 3, "auto_show");
        AUTO_SHOW = ticketEntrance4;
        TicketEntrance ticketEntrance5 = new TicketEntrance("BLOCK_ORDER_PAGE_MORESKU", 4, "block_order_page_moresku");
        BLOCK_ORDER_PAGE_MORESKU = ticketEntrance5;
        TicketEntrance ticketEntrance6 = new TicketEntrance("NOTRAIL_CARD", 5, "notrail_card");
        NOTRAIL_CARD = ticketEntrance6;
        TicketEntrance ticketEntrance7 = new TicketEntrance("PAID_LOGO_SHOW_BUTTON", 6, "paid_logo_show_button");
        PAID_LOGO_SHOW_BUTTON = ticketEntrance7;
        TicketEntrance ticketEntrance8 = new TicketEntrance("NOTRAIL_LABEL", 7, "notrail_label");
        NOTRAIL_LABEL = ticketEntrance8;
        TicketEntrance ticketEntrance9 = new TicketEntrance("LONG_VIDEO_PLAYBACK_DETAILS_PAGE", 8, "long_video_playback_details_page");
        LONG_VIDEO_PLAYBACK_DETAILS_PAGE = ticketEntrance9;
        TicketEntrance ticketEntrance10 = new TicketEntrance("TRYEND_CHOOSEBLOCK", 9, "tryend_chooseblock");
        TRYEND_CHOOSEBLOCK = ticketEntrance10;
        TicketEntrance ticketEntrance11 = new TicketEntrance("TRY_BUTTON", 10, "try_button");
        TRY_BUTTON = ticketEntrance11;
        TicketEntrance ticketEntrance12 = new TicketEntrance("TRYEND_BLOCK", 11, "tryend_block");
        TRYEND_BLOCK = ticketEntrance12;
        TicketEntrance ticketEntrance13 = new TicketEntrance("AUTO_OPEN_ORDER_PAGE", 12, "auto_open_order_page");
        AUTO_OPEN_ORDER_PAGE = ticketEntrance13;
        TicketEntrance ticketEntrance14 = new TicketEntrance("PLAYLET_COUPON_CLICK", 13, "playlet_coupon_click");
        PLAYLET_COUPON_CLICK = ticketEntrance14;
        TicketEntrance ticketEntrance15 = new TicketEntrance("PLAYLET_COMPONENT_COUPON_CLICK", 14, "playlet_component_coupon_click");
        PLAYLET_COMPONENT_COUPON_CLICK = ticketEntrance15;
        TicketEntrance ticketEntrance16 = new TicketEntrance("PAIDIAA_CONTENT_IAPBUTTON_CLICK", 15, "paidiaa_content_iapbutton_click");
        PAIDIAA_CONTENT_IAPBUTTON_CLICK = ticketEntrance16;
        TicketEntrance ticketEntrance17 = new TicketEntrance("PAIDIAA_CONTENT_IAPCARD_CLICK", 16, "paidiaa_content_iapcard_click");
        PAIDIAA_CONTENT_IAPCARD_CLICK = ticketEntrance17;
        TicketEntrance[] ticketEntranceArr = {ticketEntrance, ticketEntrance2, ticketEntrance3, ticketEntrance4, ticketEntrance5, ticketEntrance6, ticketEntrance7, ticketEntrance8, ticketEntrance9, ticketEntrance10, ticketEntrance11, ticketEntrance12, ticketEntrance13, ticketEntrance14, ticketEntrance15, ticketEntrance16, ticketEntrance17};
        $VALUES = ticketEntranceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ticketEntranceArr);
    }

    public static TicketEntrance valueOf(String str) {
        return (TicketEntrance) Enum.valueOf(TicketEntrance.class, str);
    }

    public TicketEntrance(String str, int i, String str2) {
        this.type = str2;
    }
}
