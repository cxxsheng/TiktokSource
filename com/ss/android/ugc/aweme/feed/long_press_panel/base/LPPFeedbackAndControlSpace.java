package com.ss.android.ugc.aweme.feed.long_press_panel.base;

import X.InterfaceC841560Wt5;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes18.dex */
public final class LPPFeedbackAndControlSpace implements InterfaceC841560Wt5 {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LPPFeedbackAndControlSpace[] $VALUES;
    public static final LPPFeedbackAndControlSpace PRIORITY_ADD_CACHE_VIDEO;
    public static final LPPFeedbackAndControlSpace PRIORITY_ADD_WATCH_LATER;
    public static final LPPFeedbackAndControlSpace PRIORITY_AUTO_PLAY_PAD;
    public static final LPPFeedbackAndControlSpace PRIORITY_AUTO_PLAY_PHONE;
    public static final LPPFeedbackAndControlSpace PRIORITY_BATCH_DOWNLOAD;
    public static final LPPFeedbackAndControlSpace PRIORITY_BATCH_MANAGE;
    public static final LPPFeedbackAndControlSpace PRIORITY_BG_PLAY_AUDIO;
    public static final LPPFeedbackAndControlSpace PRIORITY_BG_PLAY_SETTINGS;
    public static final LPPFeedbackAndControlSpace PRIORITY_CAST;
    public static final LPPFeedbackAndControlSpace PRIORITY_CLEAN_MODE;
    public static final LPPFeedbackAndControlSpace PRIORITY_COLLECT_TO_EMOJI;
    public static final LPPFeedbackAndControlSpace PRIORITY_COLLECT_VIDEO;
    public static final LPPFeedbackAndControlSpace PRIORITY_CONTROL_SPEED;
    public static final LPPFeedbackAndControlSpace PRIORITY_CONTROL_SPEED_HIGH;
    public static final LPPFeedbackAndControlSpace PRIORITY_CREATE_GROUP_SHARE;
    public static final LPPFeedbackAndControlSpace PRIORITY_CREATE_MIX_OLD;
    public static final LPPFeedbackAndControlSpace PRIORITY_CREATOR_COURSE_FEEDBACK;
    public static final LPPFeedbackAndControlSpace PRIORITY_DAN_MAKU_SETTING;
    public static final LPPFeedbackAndControlSpace PRIORITY_DAN_MAKU_SWITCH;
    public static final LPPFeedbackAndControlSpace PRIORITY_DELETE_VIDEO;
    public static final LPPFeedbackAndControlSpace PRIORITY_DIGG_VIDEO;
    public static final LPPFeedbackAndControlSpace PRIORITY_DISLIKE_VIDEO;
    public static final LPPFeedbackAndControlSpace PRIORITY_DOU_PLUS;
    public static final LPPFeedbackAndControlSpace PRIORITY_DOU_SHOP;
    public static final LPPFeedbackAndControlSpace PRIORITY_DOWNLOAD;
    public static final LPPFeedbackAndControlSpace PRIORITY_DUET_VIDEO;
    public static final LPPFeedbackAndControlSpace PRIORITY_EFFECT_COVER;
    public static final LPPFeedbackAndControlSpace PRIORITY_EFFECT_HIDE;
    public static final LPPFeedbackAndControlSpace PRIORITY_EFFECT_PIN;
    public static final LPPFeedbackAndControlSpace PRIORITY_FAMILIAR_RECOMMEND;
    public static final LPPFeedbackAndControlSpace PRIORITY_FEED_SHARE;
    public static final LPPFeedbackAndControlSpace PRIORITY_FORWARD_2_STORY;
    public static final LPPFeedbackAndControlSpace PRIORITY_GOLD_LIKE;
    public static final LPPFeedbackAndControlSpace PRIORITY_GROUP_COLLECT;
    public static final LPPFeedbackAndControlSpace PRIORITY_HARD_AD_REPLY_MSG;
    public static final LPPFeedbackAndControlSpace PRIORITY_HOMEPAGE_HOT_SHORT_CUT;
    public static final LPPFeedbackAndControlSpace PRIORITY_IM_MEDIA_MESSAGE_EDIT;
    public static final LPPFeedbackAndControlSpace PRIORITY_IM_MEDIA_MESSAGE_INDEX_TO_POSITION;
    public static final LPPFeedbackAndControlSpace PRIORITY_LISTEN_AWEME;
    public static final LPPFeedbackAndControlSpace PRIORITY_LISTEN_LATER;
    public static final LPPFeedbackAndControlSpace PRIORITY_LLM_RECOMMEND_DEFAULT;
    public static final LPPFeedbackAndControlSpace PRIORITY_LLM_RECOMMEND_HIGH;
    public static final LPPFeedbackAndControlSpace PRIORITY_LLM_RECOMMEND_LOW;
    public static final LPPFeedbackAndControlSpace PRIORITY_LOCAL_PROMOTION;
    public static final LPPFeedbackAndControlSpace PRIORITY_LVIDEO_RESOLUTION_CHANGE;
    public static final LPPFeedbackAndControlSpace PRIORITY_MULTI_DEVICE_RESUME;
    public static final LPPFeedbackAndControlSpace PRIORITY_MULTI_DEVICE_RESUME_PAD;
    public static final LPPFeedbackAndControlSpace PRIORITY_NOT_RELATIVE;
    public static final LPPFeedbackAndControlSpace PRIORITY_ORDER_FEEDBACK;
    public static final LPPFeedbackAndControlSpace PRIORITY_PC_RESUME;
    public static final LPPFeedbackAndControlSpace PRIORITY_PIP;
    public static final LPPFeedbackAndControlSpace PRIORITY_PLAYER_CTRL;
    public static final LPPFeedbackAndControlSpace PRIORITY_RELATED;
    public static final LPPFeedbackAndControlSpace PRIORITY_REPORT;
    public static final LPPFeedbackAndControlSpace PRIORITY_RESOLUTION_CHANGE;
    public static final LPPFeedbackAndControlSpace PRIORITY_REWARD;
    public static final LPPFeedbackAndControlSpace PRIORITY_SAVE_VIDEO;
    public static final LPPFeedbackAndControlSpace PRIORITY_SCAN_QR_CODE;
    public static final LPPFeedbackAndControlSpace PRIORITY_SEARCH_PICTURE;
    public static final LPPFeedbackAndControlSpace PRIORITY_SEARCH_VIDEO;
    public static final LPPFeedbackAndControlSpace PRIORITY_SEARCH_VIDEO_SNAPSHOT;
    public static final LPPFeedbackAndControlSpace PRIORITY_SHARED_ALBUM;
    public static final LPPFeedbackAndControlSpace PRIORITY_SPEED_SWITCH;
    public static final LPPFeedbackAndControlSpace PRIORITY_SUBTITLE_AND_TRANS;
    public static final LPPFeedbackAndControlSpace PRIORITY_TEEN_RECOMMEND;
    public static final LPPFeedbackAndControlSpace PRIORITY_TEMPLATE_HIDE;
    public static final LPPFeedbackAndControlSpace PRIORITY_TEMPLATE_PIN;
    public static final LPPFeedbackAndControlSpace PRIORITY_TIMING_CLOSE;
    public static final LPPFeedbackAndControlSpace PRIORITY_UPDATE_REMINDER;
    public static final LPPFeedbackAndControlSpace PRIORITY_VIDEO_QUALITY_LOW_LATER;
    public static final LPPFeedbackAndControlSpace PRIORITY_VISUAL_SPEECH;
    public int priority;
    public final String token;

    public static EnumEntries<LPPFeedbackAndControlSpace> getEntries() {
        return $ENTRIES;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final String getToken() {
        return this.token;
    }

    public static LPPFeedbackAndControlSpace[] values() {
        return (LPPFeedbackAndControlSpace[]) $VALUES.clone();
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x064f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x065f  */
    static {
        /*
            Method dump skipped, instructions count: 1635
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace.<clinit>():void");
    }

    public final void setPriority(int i) {
        this.priority = i;
    }

    public static LPPFeedbackAndControlSpace valueOf(String str) {
        return (LPPFeedbackAndControlSpace) Enum.valueOf(LPPFeedbackAndControlSpace.class, str);
    }

    public LPPFeedbackAndControlSpace(String str, int i, int i2, String str2) {
        this.priority = i2;
        this.token = str2;
    }
}
