package com.ss.android.ugc.aweme.pizza;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class TriggerIdentifyValue {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TriggerIdentifyValue[] $VALUES;
    public static final TriggerIdentifyValue AFTER_COMMENT_FOR_PUSH;
    public static final TriggerIdentifyValue AFTER_SHARE_IM;
    public static final TriggerIdentifyValue ANTI_ADDICTION_TIME_MANAGER;
    public static final TriggerIdentifyValue BACK_TO_HOMEPAGE;
    public static final TriggerIdentifyValue COLD_BOOT;
    public static final TriggerIdentifyValue DETAIL_FEED;
    public static final TriggerIdentifyValue DIALOG_TEST;
    public static final TriggerIdentifyValue ENTER_FAMILIAR_SELECTED;
    public static final TriggerIdentifyValue ENTER_NOTIFICATION;
    public static final TriggerIdentifyValue ENTER_OTHER_HOMEPAGE;
    public static final TriggerIdentifyValue ENTER_PROFILE;
    public static final TriggerIdentifyValue FEED_CHANGED;
    public static final TriggerIdentifyValue HOMEPAGE_MALL_DIALOG_SHOW;
    public static final TriggerIdentifyValue HOOT_BOOT;
    public static final TriggerIdentifyValue INNER_PUSH;
    public static final TriggerIdentifyValue LEGOU_REACH_DIALOG_SHOW;
    public static final TriggerIdentifyValue NET_CHANGED;
    public static final TriggerIdentifyValue PROFILE_CLICK_FOLLOW;
    public static final TriggerIdentifyValue PUBLISH_SUCCESS;
    public static final TriggerIdentifyValue SLIDE_TO_PROFILE_GUIDE;
    public static final TriggerIdentifyValue TRY_EXIT_APP;
    public final String value;

    public static EnumEntries<TriggerIdentifyValue> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static TriggerIdentifyValue[] values() {
        return (TriggerIdentifyValue[]) $VALUES.clone();
    }

    static {
        TriggerIdentifyValue triggerIdentifyValue = new TriggerIdentifyValue("DIALOG_TEST", 0, "trigger_message_reach_debug");
        DIALOG_TEST = triggerIdentifyValue;
        TriggerIdentifyValue triggerIdentifyValue2 = new TriggerIdentifyValue("COLD_BOOT", 1, "trigger_cold_boot");
        COLD_BOOT = triggerIdentifyValue2;
        TriggerIdentifyValue triggerIdentifyValue3 = new TriggerIdentifyValue("HOOT_BOOT", 2, "trigger_hot_boot");
        HOOT_BOOT = triggerIdentifyValue3;
        TriggerIdentifyValue triggerIdentifyValue4 = new TriggerIdentifyValue("FEED_CHANGED", 3, "trigger_feed_changed");
        FEED_CHANGED = triggerIdentifyValue4;
        TriggerIdentifyValue triggerIdentifyValue5 = new TriggerIdentifyValue("ENTER_NOTIFICATION", 4, "trigger_enter_notification");
        ENTER_NOTIFICATION = triggerIdentifyValue5;
        TriggerIdentifyValue triggerIdentifyValue6 = new TriggerIdentifyValue("ENTER_PROFILE", 5, "trigger_enter_profile");
        ENTER_PROFILE = triggerIdentifyValue6;
        TriggerIdentifyValue triggerIdentifyValue7 = new TriggerIdentifyValue("PROFILE_CLICK_FOLLOW", 6, "trigger_profile_click_follow");
        PROFILE_CLICK_FOLLOW = triggerIdentifyValue7;
        TriggerIdentifyValue triggerIdentifyValue8 = new TriggerIdentifyValue("PUBLISH_SUCCESS", 7, "trigger_publish_success");
        PUBLISH_SUCCESS = triggerIdentifyValue8;
        TriggerIdentifyValue triggerIdentifyValue9 = new TriggerIdentifyValue("ANTI_ADDICTION_TIME_MANAGER", 8, "trigger_anti_addiction_time_manager");
        ANTI_ADDICTION_TIME_MANAGER = triggerIdentifyValue9;
        TriggerIdentifyValue triggerIdentifyValue10 = new TriggerIdentifyValue("INNER_PUSH", 9, "inner_push_show");
        INNER_PUSH = triggerIdentifyValue10;
        TriggerIdentifyValue triggerIdentifyValue11 = new TriggerIdentifyValue("BACK_TO_HOMEPAGE", 10, "trigger_back_to_homepage");
        BACK_TO_HOMEPAGE = triggerIdentifyValue11;
        TriggerIdentifyValue triggerIdentifyValue12 = new TriggerIdentifyValue("NET_CHANGED", 11, "trigger_net_changed");
        NET_CHANGED = triggerIdentifyValue12;
        TriggerIdentifyValue triggerIdentifyValue13 = new TriggerIdentifyValue("ENTER_OTHER_HOMEPAGE", 12, "trigger_enter_other_homepage");
        ENTER_OTHER_HOMEPAGE = triggerIdentifyValue13;
        TriggerIdentifyValue triggerIdentifyValue14 = new TriggerIdentifyValue("SLIDE_TO_PROFILE_GUIDE", 13, "trigger_slide_to_profile_guide");
        SLIDE_TO_PROFILE_GUIDE = triggerIdentifyValue14;
        TriggerIdentifyValue triggerIdentifyValue15 = new TriggerIdentifyValue("TRY_EXIT_APP", 14, "trigger_try_exit_app");
        TRY_EXIT_APP = triggerIdentifyValue15;
        TriggerIdentifyValue triggerIdentifyValue16 = new TriggerIdentifyValue("HOMEPAGE_MALL_DIALOG_SHOW", 15, "trigger_homepage_mall_dialog_show");
        HOMEPAGE_MALL_DIALOG_SHOW = triggerIdentifyValue16;
        TriggerIdentifyValue triggerIdentifyValue17 = new TriggerIdentifyValue("LEGOU_REACH_DIALOG_SHOW", 16, "trigger_legou_reach_dialog_show");
        LEGOU_REACH_DIALOG_SHOW = triggerIdentifyValue17;
        TriggerIdentifyValue triggerIdentifyValue18 = new TriggerIdentifyValue("ENTER_FAMILIAR_SELECTED", 17, "trigger_enter_familiar");
        ENTER_FAMILIAR_SELECTED = triggerIdentifyValue18;
        TriggerIdentifyValue triggerIdentifyValue19 = new TriggerIdentifyValue("AFTER_COMMENT_FOR_PUSH", 18, "trigger_after_comment");
        AFTER_COMMENT_FOR_PUSH = triggerIdentifyValue19;
        TriggerIdentifyValue triggerIdentifyValue20 = new TriggerIdentifyValue("AFTER_SHARE_IM", 19, "trigger_after_share_im");
        AFTER_SHARE_IM = triggerIdentifyValue20;
        TriggerIdentifyValue triggerIdentifyValue21 = new TriggerIdentifyValue("DETAIL_FEED", 20, "trigger_enter_detail_feed");
        DETAIL_FEED = triggerIdentifyValue21;
        TriggerIdentifyValue[] triggerIdentifyValueArr = {triggerIdentifyValue, triggerIdentifyValue2, triggerIdentifyValue3, triggerIdentifyValue4, triggerIdentifyValue5, triggerIdentifyValue6, triggerIdentifyValue7, triggerIdentifyValue8, triggerIdentifyValue9, triggerIdentifyValue10, triggerIdentifyValue11, triggerIdentifyValue12, triggerIdentifyValue13, triggerIdentifyValue14, triggerIdentifyValue15, triggerIdentifyValue16, triggerIdentifyValue17, triggerIdentifyValue18, triggerIdentifyValue19, triggerIdentifyValue20, triggerIdentifyValue21};
        $VALUES = triggerIdentifyValueArr;
        $ENTRIES = EnumEntriesKt.enumEntries(triggerIdentifyValueArr);
    }

    public static TriggerIdentifyValue valueOf(String str) {
        return (TriggerIdentifyValue) Enum.valueOf(TriggerIdentifyValue.class, str);
    }

    public TriggerIdentifyValue(String str, int i, String str2) {
        this.value = str2;
    }
}
