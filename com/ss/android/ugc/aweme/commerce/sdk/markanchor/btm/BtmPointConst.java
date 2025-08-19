package com.ss.android.ugc.aweme.commerce.sdk.markanchor.btm;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class BtmPointConst {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BtmPointConst[] $VALUES;
    public static final BtmPointConst CMT_AGGREGATED_TERM;
    public static final BtmPointConst CMT_AGGREGATED_TERM_AREA;
    public static final BtmPointConst CMT_CLOSE;
    public static final BtmPointConst CMT_PAGE;
    public static final BtmPointConst CMT_TOP_TAB;
    public static final BtmPointConst CMT_TO_OTHER_PAGE;
    public static final BtmPointConst COMMENT_MARK_ANCHOR;
    public static final BtmPointConst FEED_MARK_ANCHOR;
    public static final BtmPointConst MARK_PAGE;
    public static final BtmPointConst TUWEN_DETAIL_MARK_ANCHOR;
    public final String btm;

    public static EnumEntries<BtmPointConst> getEntries() {
        return $ENTRIES;
    }

    public final String getBtm() {
        return this.btm;
    }

    public static BtmPointConst[] values() {
        return (BtmPointConst[]) $VALUES.clone();
    }

    static {
        BtmPointConst btmPointConst = new BtmPointConst("FEED_MARK_ANCHOR", 0, "c70244.d18844");
        FEED_MARK_ANCHOR = btmPointConst;
        BtmPointConst btmPointConst2 = new BtmPointConst("COMMENT_MARK_ANCHOR", 1, "c03161.d15753");
        COMMENT_MARK_ANCHOR = btmPointConst2;
        BtmPointConst btmPointConst3 = new BtmPointConst("TUWEN_DETAIL_MARK_ANCHOR", 2, "c104550.d11733");
        TUWEN_DETAIL_MARK_ANCHOR = btmPointConst3;
        BtmPointConst btmPointConst4 = new BtmPointConst("MARK_PAGE", 3, "a1.b94584.c0.d0");
        MARK_PAGE = btmPointConst4;
        BtmPointConst btmPointConst5 = new BtmPointConst("CMT_PAGE", 4, "a1.b11423.c0.d0");
        CMT_PAGE = btmPointConst5;
        BtmPointConst btmPointConst6 = new BtmPointConst("CMT_AGGREGATED_TERM_AREA", 5, "a1.b11423.c13672");
        CMT_AGGREGATED_TERM_AREA = btmPointConst6;
        BtmPointConst btmPointConst7 = new BtmPointConst("CMT_CLOSE", 6, "c81622.d54965");
        CMT_CLOSE = btmPointConst7;
        BtmPointConst btmPointConst8 = new BtmPointConst("CMT_TOP_TAB", 7, "c35880.d11755");
        CMT_TOP_TAB = btmPointConst8;
        BtmPointConst btmPointConst9 = new BtmPointConst("CMT_AGGREGATED_TERM", 8, "c13672.d26509");
        CMT_AGGREGATED_TERM = btmPointConst9;
        BtmPointConst btmPointConst10 = new BtmPointConst("CMT_TO_OTHER_PAGE", 9, "c64433.d34629");
        CMT_TO_OTHER_PAGE = btmPointConst10;
        BtmPointConst[] btmPointConstArr = {btmPointConst, btmPointConst2, btmPointConst3, btmPointConst4, btmPointConst5, btmPointConst6, btmPointConst7, btmPointConst8, btmPointConst9, btmPointConst10};
        $VALUES = btmPointConstArr;
        $ENTRIES = EnumEntriesKt.enumEntries(btmPointConstArr);
    }

    public static BtmPointConst valueOf(String str) {
        return (BtmPointConst) Enum.valueOf(BtmPointConst.class, str);
    }

    public BtmPointConst(String str, int i, String str2) {
        this.btm = str2;
    }
}
