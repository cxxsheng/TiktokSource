package com.ss.android.ugc.aweme.commerce.mall.homepage.bubble;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class MallTabBubbleCID {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MallTabBubbleCID[] $VALUES;
    public static final MallTabBubbleCID MALL_MOVE_GUIDE_BUBBLE;
    public static final MallTabBubbleCID MALL_VOUCHER_BUBBLE;
    public final String cid;

    public static EnumEntries<MallTabBubbleCID> getEntries() {
        return $ENTRIES;
    }

    public final String getCid() {
        return this.cid;
    }

    public static MallTabBubbleCID[] values() {
        return (MallTabBubbleCID[]) $VALUES.clone();
    }

    static {
        MallTabBubbleCID mallTabBubbleCID = new MallTabBubbleCID("MALL_MOVE_GUIDE_BUBBLE", 0, "mall_move_guide_bubble");
        MALL_MOVE_GUIDE_BUBBLE = mallTabBubbleCID;
        MallTabBubbleCID mallTabBubbleCID2 = new MallTabBubbleCID("MALL_VOUCHER_BUBBLE", 1, "mall_voucher_bubble");
        MALL_VOUCHER_BUBBLE = mallTabBubbleCID2;
        MallTabBubbleCID[] mallTabBubbleCIDArr = {mallTabBubbleCID, mallTabBubbleCID2};
        $VALUES = mallTabBubbleCIDArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mallTabBubbleCIDArr);
    }

    public static MallTabBubbleCID valueOf(String str) {
        return (MallTabBubbleCID) Enum.valueOf(MallTabBubbleCID.class, str);
    }

    public MallTabBubbleCID(String str, int i, String str2) {
        this.cid = str2;
    }
}
