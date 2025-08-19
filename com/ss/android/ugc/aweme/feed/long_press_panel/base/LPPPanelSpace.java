package com.ss.android.ugc.aweme.feed.long_press_panel.base;

import X.InterfaceC841560Wt5;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class LPPPanelSpace implements InterfaceC841560Wt5 {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LPPPanelSpace[] $VALUES;
    public static final LPPPanelSpace PRIORITY_CONFIGURATION;
    public static final LPPPanelSpace PRIORITY_DPP_FC;
    public static final LPPPanelSpace PRIORITY_FEEDBACK_CONTROL;
    public static final LPPPanelSpace PRIORITY_FINAL;
    public static final LPPPanelSpace PRIORITY_HARD_AD_ACTION;
    public static final LPPPanelSpace PRIORITY_HARD_AD_FEEDBACK;
    public static final LPPPanelSpace PRIORITY_HEADER_TIPS;
    public static final LPPPanelSpace PRIORITY_HSR_FC;
    public static final LPPPanelSpace PRIORITY_INTERACTIVE;
    public static final LPPPanelSpace PRIORITY_LIFEFOLLOWSPUCARD;
    public static final LPPPanelSpace PRIORITY_LIVE_1TH;
    public static final LPPPanelSpace PRIORITY_LIVE_2TH;
    public static final LPPPanelSpace PRIORITY_MSG_FAKE_FC;
    public static final LPPPanelSpace PRIORITY_NEW_FOLLOW;
    public static final LPPPanelSpace PRIORITY_PLAYABLE_AD;
    public static final LPPPanelSpace PRIORITY_PROFILE_PUBLIC_TAB_CONFIG;
    public static final LPPPanelSpace PRIORITY_PROFILE_PUBLIC_TAB_FC;
    public static final LPPPanelSpace PRIORITY_SHARE;
    public static final LPPPanelSpace PRIORITY_STRANGER_STORY;
    public static final LPPPanelSpace PRIORITY_TEMPLATE_EFFECT_FC;
    public static final LPPPanelSpace PRIORITY_TEMP_2_STORY;
    public static final LPPPanelSpace PRIORITY_XIGUA_FC;
    public int priority;
    public final String token;

    public static EnumEntries<LPPPanelSpace> getEntries() {
        return $ENTRIES;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final String getToken() {
        return this.token;
    }

    public static LPPPanelSpace[] values() {
        return (LPPPanelSpace[]) $VALUES.clone();
    }

    static {
        LPPPanelSpace lPPPanelSpace = new LPPPanelSpace("PRIORITY_LIVE_2TH", 0, 10, "live2th");
        PRIORITY_LIVE_2TH = lPPPanelSpace;
        LPPPanelSpace lPPPanelSpace2 = new LPPPanelSpace("PRIORITY_LIVE_1TH", 1, 20, "live1th");
        PRIORITY_LIVE_1TH = lPPPanelSpace2;
        LPPPanelSpace lPPPanelSpace3 = new LPPPanelSpace("PRIORITY_LIFEFOLLOWSPUCARD", 2, 50, "lifefollowspucard");
        PRIORITY_LIFEFOLLOWSPUCARD = lPPPanelSpace3;
        LPPPanelSpace lPPPanelSpace4 = new LPPPanelSpace("PRIORITY_INTERACTIVE", 3, 40, "interactive");
        PRIORITY_INTERACTIVE = lPPPanelSpace4;
        LPPPanelSpace lPPPanelSpace5 = new LPPPanelSpace("PRIORITY_HEADER_TIPS", 4, 39, "header_tips");
        PRIORITY_HEADER_TIPS = lPPPanelSpace5;
        LPPPanelSpace lPPPanelSpace6 = new LPPPanelSpace("PRIORITY_HARD_AD_FEEDBACK", 5, 38, "ads_feedback");
        PRIORITY_HARD_AD_FEEDBACK = lPPPanelSpace6;
        LPPPanelSpace lPPPanelSpace7 = new LPPPanelSpace("PRIORITY_HARD_AD_ACTION", 6, 37, "ads_action");
        PRIORITY_HARD_AD_ACTION = lPPPanelSpace7;
        LPPPanelSpace lPPPanelSpace8 = new LPPPanelSpace("PRIORITY_SHARE", 7, 30, "share");
        PRIORITY_SHARE = lPPPanelSpace8;
        LPPPanelSpace lPPPanelSpace9 = new LPPPanelSpace("PRIORITY_NEW_FOLLOW", 8, 25, "follow_feed_new");
        PRIORITY_NEW_FOLLOW = lPPPanelSpace9;
        LPPPanelSpace lPPPanelSpace10 = new LPPPanelSpace("PRIORITY_FEEDBACK_CONTROL", 9, 20, "feedback_control");
        PRIORITY_FEEDBACK_CONTROL = lPPPanelSpace10;
        LPPPanelSpace lPPPanelSpace11 = new LPPPanelSpace("PRIORITY_TEMP_2_STORY", 10, 19, "temp_2_story");
        PRIORITY_TEMP_2_STORY = lPPPanelSpace11;
        LPPPanelSpace lPPPanelSpace12 = new LPPPanelSpace("PRIORITY_CONFIGURATION", 11, 10, "config");
        PRIORITY_CONFIGURATION = lPPPanelSpace12;
        LPPPanelSpace lPPPanelSpace13 = new LPPPanelSpace("PRIORITY_PLAYABLE_AD", 12, 5, "playable_ad");
        PRIORITY_PLAYABLE_AD = lPPPanelSpace13;
        LPPPanelSpace lPPPanelSpace14 = new LPPPanelSpace("PRIORITY_DPP_FC", 13, 4, "dpp_feedback_control");
        PRIORITY_DPP_FC = lPPPanelSpace14;
        LPPPanelSpace lPPPanelSpace15 = new LPPPanelSpace("PRIORITY_STRANGER_STORY", 14, 1, "stranger_story");
        PRIORITY_STRANGER_STORY = lPPPanelSpace15;
        LPPPanelSpace lPPPanelSpace16 = new LPPPanelSpace("PRIORITY_HSR_FC", 15, 1, "hot_spot_rank_fc");
        PRIORITY_HSR_FC = lPPPanelSpace16;
        LPPPanelSpace lPPPanelSpace17 = new LPPPanelSpace("PRIORITY_XIGUA_FC", 16, 1, "xigua_fc");
        PRIORITY_XIGUA_FC = lPPPanelSpace17;
        LPPPanelSpace lPPPanelSpace18 = new LPPPanelSpace("PRIORITY_MSG_FAKE_FC", 17, 1, "msg_fake_fc");
        PRIORITY_MSG_FAKE_FC = lPPPanelSpace18;
        LPPPanelSpace lPPPanelSpace19 = new LPPPanelSpace("PRIORITY_TEMPLATE_EFFECT_FC", 18, 1, "template_effect_fc");
        PRIORITY_TEMPLATE_EFFECT_FC = lPPPanelSpace19;
        LPPPanelSpace lPPPanelSpace20 = new LPPPanelSpace("PRIORITY_PROFILE_PUBLIC_TAB_FC", 19, 1, "profile_public_tab_fc");
        PRIORITY_PROFILE_PUBLIC_TAB_FC = lPPPanelSpace20;
        LPPPanelSpace lPPPanelSpace21 = new LPPPanelSpace("PRIORITY_PROFILE_PUBLIC_TAB_CONFIG", 20, 1, "profile_public_tab_config");
        PRIORITY_PROFILE_PUBLIC_TAB_CONFIG = lPPPanelSpace21;
        LPPPanelSpace lPPPanelSpace22 = new LPPPanelSpace("PRIORITY_FINAL", 21, 0, "final");
        PRIORITY_FINAL = lPPPanelSpace22;
        LPPPanelSpace[] lPPPanelSpaceArr = {lPPPanelSpace, lPPPanelSpace2, lPPPanelSpace3, lPPPanelSpace4, lPPPanelSpace5, lPPPanelSpace6, lPPPanelSpace7, lPPPanelSpace8, lPPPanelSpace9, lPPPanelSpace10, lPPPanelSpace11, lPPPanelSpace12, lPPPanelSpace13, lPPPanelSpace14, lPPPanelSpace15, lPPPanelSpace16, lPPPanelSpace17, lPPPanelSpace18, lPPPanelSpace19, lPPPanelSpace20, lPPPanelSpace21, lPPPanelSpace22};
        $VALUES = lPPPanelSpaceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lPPPanelSpaceArr);
    }

    public final void setPriority(int i) {
        this.priority = i;
    }

    public static LPPPanelSpace valueOf(String str) {
        return (LPPPanelSpace) Enum.valueOf(LPPPanelSpace.class, str);
    }

    public LPPPanelSpace(String str, int i, int i2, String str2) {
        this.priority = i2;
        this.token = str2;
    }
}
