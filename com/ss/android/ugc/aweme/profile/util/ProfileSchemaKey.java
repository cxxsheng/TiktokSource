package com.ss.android.ugc.aweme.profile.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class ProfileSchemaKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ProfileSchemaKey[] $VALUES;
    public static final ProfileSchemaKey BDP_COMMON_PARAM;
    public static final ProfileSchemaKey CONVERSATION_ID;
    public static final ProfileSchemaKey ENTER_AWEME_ID;
    public static final ProfileSchemaKey ENTER_FROM;
    public static final ProfileSchemaKey ENTER_METHOD;
    public static final ProfileSchemaKey ENTER_METHOD_SECOND_CLASS;
    public static final ProfileSchemaKey FOLLOW_POST;
    public static final ProfileSchemaKey FROM_SOCIAL_SCENE;
    public static final ProfileSchemaKey KEY_THANKS_DIGG_DIALOG;
    public static final ProfileSchemaKey LIFE_PARAMS;
    public static final ProfileSchemaKey LIFE_SHARE_PARAMS;
    public static final ProfileSchemaKey LIVE_IM_LOG_PRAMS;
    public static final ProfileSchemaKey MATERIAL_ID;
    public static final ProfileSchemaKey META_PARAMS;
    public static final ProfileSchemaKey OFFLINE_EXTRA_PARAMS;
    public static final ProfileSchemaKey PREVIOUS_PAGE;
    public static final ProfileSchemaKey RAW_AD_DATA;
    public static final ProfileSchemaKey RECOMMEND_USER_TO_PROFILE_JSON;
    public static final ProfileSchemaKey TAB_NAME;
    public static final ProfileSchemaKey TARGET_LANDING_FAVORITE_SUB_TAB;
    public static final ProfileSchemaKey TARGET_LANDING_SCHEMA;
    public static final ProfileSchemaKey TARGET_LANDING_TAB;
    public static final ProfileSchemaKey TARGET_TAB;
    public final String keyStr;

    public static EnumEntries<ProfileSchemaKey> getEntries() {
        return $ENTRIES;
    }

    public final String getKeyStr() {
        return this.keyStr;
    }

    public static ProfileSchemaKey[] values() {
        return (ProfileSchemaKey[]) $VALUES.clone();
    }

    static {
        ProfileSchemaKey profileSchemaKey = new ProfileSchemaKey("TARGET_LANDING_SCHEMA", 0, "landing_schema");
        TARGET_LANDING_SCHEMA = profileSchemaKey;
        ProfileSchemaKey profileSchemaKey2 = new ProfileSchemaKey("TARGET_LANDING_TAB", 1, "landing_tab");
        TARGET_LANDING_TAB = profileSchemaKey2;
        ProfileSchemaKey profileSchemaKey3 = new ProfileSchemaKey("TARGET_TAB", 2, "target_tab");
        TARGET_TAB = profileSchemaKey3;
        ProfileSchemaKey profileSchemaKey4 = new ProfileSchemaKey("TARGET_LANDING_FAVORITE_SUB_TAB", 3, "favorite_landing_tab");
        TARGET_LANDING_FAVORITE_SUB_TAB = profileSchemaKey4;
        ProfileSchemaKey profileSchemaKey5 = new ProfileSchemaKey("ENTER_FROM", 4, "enter_from");
        ENTER_FROM = profileSchemaKey5;
        ProfileSchemaKey profileSchemaKey6 = new ProfileSchemaKey("ENTER_AWEME_ID", 5, "enter_aweme_id");
        ENTER_AWEME_ID = profileSchemaKey6;
        ProfileSchemaKey profileSchemaKey7 = new ProfileSchemaKey("PREVIOUS_PAGE", 6, "previous_page");
        PREVIOUS_PAGE = profileSchemaKey7;
        ProfileSchemaKey profileSchemaKey8 = new ProfileSchemaKey("ENTER_METHOD", 7, "enter_method");
        ENTER_METHOD = profileSchemaKey8;
        ProfileSchemaKey profileSchemaKey9 = new ProfileSchemaKey("ENTER_METHOD_SECOND_CLASS", 8, "enter_method_second_class");
        ENTER_METHOD_SECOND_CLASS = profileSchemaKey9;
        ProfileSchemaKey profileSchemaKey10 = new ProfileSchemaKey("KEY_THANKS_DIGG_DIALOG", 9, "key_thanks_digg_dialog");
        KEY_THANKS_DIGG_DIALOG = profileSchemaKey10;
        ProfileSchemaKey profileSchemaKey11 = new ProfileSchemaKey("FOLLOW_POST", 10, "follow_post");
        FOLLOW_POST = profileSchemaKey11;
        ProfileSchemaKey profileSchemaKey12 = new ProfileSchemaKey("TAB_NAME", 11, "tab_name");
        TAB_NAME = profileSchemaKey12;
        ProfileSchemaKey profileSchemaKey13 = new ProfileSchemaKey("RAW_AD_DATA", 12, "raw_ad_data");
        RAW_AD_DATA = profileSchemaKey13;
        ProfileSchemaKey profileSchemaKey14 = new ProfileSchemaKey("BDP_COMMON_PARAM", 13, "common_param_for_microapp");
        BDP_COMMON_PARAM = profileSchemaKey14;
        ProfileSchemaKey profileSchemaKey15 = new ProfileSchemaKey("MATERIAL_ID", 14, "material_id");
        MATERIAL_ID = profileSchemaKey15;
        ProfileSchemaKey profileSchemaKey16 = new ProfileSchemaKey("LIFE_PARAMS", 15, "life_params");
        LIFE_PARAMS = profileSchemaKey16;
        ProfileSchemaKey profileSchemaKey17 = new ProfileSchemaKey("META_PARAMS", 16, "meta_params");
        META_PARAMS = profileSchemaKey17;
        ProfileSchemaKey profileSchemaKey18 = new ProfileSchemaKey("RECOMMEND_USER_TO_PROFILE_JSON", 17, "recommend_user_to_profile_json");
        RECOMMEND_USER_TO_PROFILE_JSON = profileSchemaKey18;
        ProfileSchemaKey profileSchemaKey19 = new ProfileSchemaKey("LIFE_SHARE_PARAMS", 18, "life_share_ext");
        LIFE_SHARE_PARAMS = profileSchemaKey19;
        ProfileSchemaKey profileSchemaKey20 = new ProfileSchemaKey("LIVE_IM_LOG_PRAMS", 19, "live_im_log_params");
        LIVE_IM_LOG_PRAMS = profileSchemaKey20;
        ProfileSchemaKey profileSchemaKey21 = new ProfileSchemaKey("OFFLINE_EXTRA_PARAMS", 20, "offline_extra_params");
        OFFLINE_EXTRA_PARAMS = profileSchemaKey21;
        ProfileSchemaKey profileSchemaKey22 = new ProfileSchemaKey("FROM_SOCIAL_SCENE", 21, "from_social_scene");
        FROM_SOCIAL_SCENE = profileSchemaKey22;
        ProfileSchemaKey profileSchemaKey23 = new ProfileSchemaKey("CONVERSATION_ID", 22, "conversation_id");
        CONVERSATION_ID = profileSchemaKey23;
        ProfileSchemaKey[] profileSchemaKeyArr = {profileSchemaKey, profileSchemaKey2, profileSchemaKey3, profileSchemaKey4, profileSchemaKey5, profileSchemaKey6, profileSchemaKey7, profileSchemaKey8, profileSchemaKey9, profileSchemaKey10, profileSchemaKey11, profileSchemaKey12, profileSchemaKey13, profileSchemaKey14, profileSchemaKey15, profileSchemaKey16, profileSchemaKey17, profileSchemaKey18, profileSchemaKey19, profileSchemaKey20, profileSchemaKey21, profileSchemaKey22, profileSchemaKey23};
        $VALUES = profileSchemaKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(profileSchemaKeyArr);
    }

    public static ProfileSchemaKey valueOf(String str) {
        return (ProfileSchemaKey) Enum.valueOf(ProfileSchemaKey.class, str);
    }

    public ProfileSchemaKey(String str, int i, String str2) {
        this.keyStr = str2;
    }
}
