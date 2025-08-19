package com.ss.android.ugc.aweme.fund.redpacket.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class RedPacketEnterMethod {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RedPacketEnterMethod[] $VALUES;
    public static final RedPacketEnterMethod CLICK_ACTION_BAR;
    public static final RedPacketEnterMethod CLICK_CHAT_PANEL;
    public static final RedPacketEnterMethod CLICK_DEDUCTION_NOTICE;
    public static final RedPacketEnterMethod CLICK_LUCKY_KING_GUIDE;
    public static final RedPacketEnterMethod CLICK_LUCKY_KING_NOTICE;
    public static final RedPacketEnterMethod CLICK_NOTICE;
    public static final RedPacketEnterMethod CLICK_PITAYA24_TASK;
    public static final RedPacketEnterMethod CLICK_SEND_POPUP;
    public final String value;

    public static EnumEntries<RedPacketEnterMethod> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static RedPacketEnterMethod[] values() {
        return (RedPacketEnterMethod[]) $VALUES.clone();
    }

    static {
        RedPacketEnterMethod redPacketEnterMethod = new RedPacketEnterMethod("CLICK_CHAT_PANEL", 0, "click_chat_panel");
        CLICK_CHAT_PANEL = redPacketEnterMethod;
        RedPacketEnterMethod redPacketEnterMethod2 = new RedPacketEnterMethod("CLICK_ACTION_BAR", 1, "click_action_bar");
        CLICK_ACTION_BAR = redPacketEnterMethod2;
        RedPacketEnterMethod redPacketEnterMethod3 = new RedPacketEnterMethod("CLICK_PITAYA24_TASK", 2, "click_pitaya24_task");
        CLICK_PITAYA24_TASK = redPacketEnterMethod3;
        RedPacketEnterMethod redPacketEnterMethod4 = new RedPacketEnterMethod("CLICK_SEND_POPUP", 3, "click_send_popup");
        CLICK_SEND_POPUP = redPacketEnterMethod4;
        RedPacketEnterMethod redPacketEnterMethod5 = new RedPacketEnterMethod("CLICK_DEDUCTION_NOTICE", 4, "click_deduction_notice");
        CLICK_DEDUCTION_NOTICE = redPacketEnterMethod5;
        RedPacketEnterMethod redPacketEnterMethod6 = new RedPacketEnterMethod("CLICK_NOTICE", 5, "click_notice");
        CLICK_NOTICE = redPacketEnterMethod6;
        RedPacketEnterMethod redPacketEnterMethod7 = new RedPacketEnterMethod("CLICK_LUCKY_KING_NOTICE", 6, "click_lucky_king_notice");
        CLICK_LUCKY_KING_NOTICE = redPacketEnterMethod7;
        RedPacketEnterMethod redPacketEnterMethod8 = new RedPacketEnterMethod("CLICK_LUCKY_KING_GUIDE", 7, "click_lucky_king_guide");
        CLICK_LUCKY_KING_GUIDE = redPacketEnterMethod8;
        RedPacketEnterMethod[] redPacketEnterMethodArr = {redPacketEnterMethod, redPacketEnterMethod2, redPacketEnterMethod3, redPacketEnterMethod4, redPacketEnterMethod5, redPacketEnterMethod6, redPacketEnterMethod7, redPacketEnterMethod8};
        $VALUES = redPacketEnterMethodArr;
        $ENTRIES = EnumEntriesKt.enumEntries(redPacketEnterMethodArr);
    }

    public static RedPacketEnterMethod valueOf(String str) {
        return (RedPacketEnterMethod) Enum.valueOf(RedPacketEnterMethod.class, str);
    }

    public RedPacketEnterMethod(String str, int i, String str2) {
        this.value = str2;
    }
}
