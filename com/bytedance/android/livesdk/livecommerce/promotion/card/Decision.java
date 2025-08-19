package com.bytedance.android.livesdk.livecommerce.promotion.card;

import kotlin.Deprecated;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class Decision {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Decision[] $VALUES;
    public static final Decision ADJUST_INSTANT_FUSION;
    public static final Decision DEGRADE_HOT_ATMOSPHERE;
    public static final Decision DEGRADE_SALE_POINT_LOOP;
    public static final Decision DISPLAY_TWO_LINE_TITLE;
    public static final Decision HIDE_EXPLAINING_ANIM;

    @Deprecated(message = "暂时兼容")
    public static final Decision PROMOTION_CARD_CLOSE_STYLE;
    public static final Decision SHORTEN_BTN_INSTANT_FUSION;

    public static EnumEntries<Decision> getEntries() {
        return $ENTRIES;
    }

    public static Decision[] values() {
        return (Decision[]) $VALUES.clone();
    }

    static {
        Decision decision = new Decision("DEGRADE_HOT_ATMOSPHERE", 0);
        DEGRADE_HOT_ATMOSPHERE = decision;
        Decision decision2 = new Decision("HIDE_EXPLAINING_ANIM", 1);
        HIDE_EXPLAINING_ANIM = decision2;
        Decision decision3 = new Decision("DEGRADE_SALE_POINT_LOOP", 2);
        DEGRADE_SALE_POINT_LOOP = decision3;
        Decision decision4 = new Decision("PROMOTION_CARD_CLOSE_STYLE", 3);
        PROMOTION_CARD_CLOSE_STYLE = decision4;
        Decision decision5 = new Decision("DISPLAY_TWO_LINE_TITLE", 4);
        DISPLAY_TWO_LINE_TITLE = decision5;
        Decision decision6 = new Decision("ADJUST_INSTANT_FUSION", 5);
        ADJUST_INSTANT_FUSION = decision6;
        Decision decision7 = new Decision("SHORTEN_BTN_INSTANT_FUSION", 6);
        SHORTEN_BTN_INSTANT_FUSION = decision7;
        Decision[] decisionArr = {decision, decision2, decision3, decision4, decision5, decision6, decision7};
        $VALUES = decisionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(decisionArr);
    }

    public static Decision valueOf(String str) {
        return (Decision) Enum.valueOf(Decision.class, str);
    }

    public Decision(String str, int i) {
    }
}
