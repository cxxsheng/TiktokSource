package com.ss.android.ugc.aweme.profile.util;

import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.profile.experiment.ProfileDynamicTextConfigSettings;
import kotlin.Lazy;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ProfileDynamicTextHelper {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes23.dex */
    public static final class ProfileDynamicText {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ProfileDynamicText[] $VALUES;
        public static final ProfileDynamicText COLLECT_BATCH_MANAGE_PC_GUIDE;
        public static final ProfileDynamicText CREATE_FAVORITES_PUBLIC;
        public static final ProfileDynamicText DEFAULT_NICKNAME;
        public static final ProfileDynamicText EDIT_BIRTHDAY;
        public static final ProfileDynamicText EDIT_GENDER;
        public static final ProfileDynamicText EDIT_LOCATION;
        public static final ProfileDynamicText EDIT_NICKNAME;
        public static final ProfileDynamicText EDIT_SCHOOL;
        public static final ProfileDynamicText EDIT_SIGNATURE;
        public static final ProfileDynamicText FAVORITES_DETAIL_MAKE_PRIVATE;
        public static final ProfileDynamicText FAVORITES_DETAIL_MAKE_PUBLIC;
        public static final ProfileDynamicText FAVORITES_DETAIL_SHARE_PUBLIC;
        public static final ProfileDynamicText LIKE_BATCH_MANAGE_PC_GUIDE;
        public static final ProfileDynamicText NICKNAME_EDIT_HINT;
        public static final ProfileDynamicText OTHER_FOLLOW_DEFAULT_SIGNATURE;
        public static final ProfileDynamicText OTHER_RIP_DEFAULT_SIGNATURE;
        public static final ProfileDynamicText PRIVACY_COLLECT_TIP;
        public static final ProfileDynamicText PRIVACY_FAVORITES_PUBLIC;
        public static final ProfileDynamicText PRIVACY_MENTION_PRIVATE;
        public static final ProfileDynamicText PRIVACY_MENTION_PUBLIC;
        public static final ProfileDynamicText SELF_DEFAULT_SIGNATURE;
        public static final ProfileDynamicText SETTING_GRID_GUIDE;
        public static final ProfileDynamicText SETTING_HISTORY_LIVE_WATCH;
        public static final ProfileDynamicText SETTING_HISTORY_USER_WATCH;
        public static final ProfileDynamicText SETTING_HISTORY_VIDEO_WATCH;
        public static final ProfileDynamicText SETTING_SERIAL_TIP;
        public static final ProfileDynamicText SETTING_STAGGER_GUIDE;
        public static final ProfileDynamicText SIGNATURE_EDIT_GUIDE;
        public static final ProfileDynamicText SIGNATURE_MENTION_GUIDE;
        public static final ProfileDynamicText VIDEO_COVER_TIP;
        public static final ProfileDynamicText VIDEO_COVER_VISIBILITY_RANGE;
        public final String defaultText;
        public final String key;

        public static EnumEntries<ProfileDynamicText> getEntries() {
            return $ENTRIES;
        }

        public final String getDefaultText() {
            return this.defaultText;
        }

        public final String getKey() {
            return this.key;
        }

        public static ProfileDynamicText[] values() {
            return (ProfileDynamicText[]) $VALUES.clone();
        }

        static {
            ProfileDynamicText profileDynamicText = new ProfileDynamicText("DEFAULT_NICKNAME", 0, "personal_home_page_nickname_function_empty_tip", "点击填写名字");
            DEFAULT_NICKNAME = profileDynamicText;
            ProfileDynamicText profileDynamicText2 = new ProfileDynamicText("SELF_DEFAULT_SIGNATURE", 1, "personal_home_page_signature_function_empty_tip", "点击添加介绍，让大家认识你...");
            SELF_DEFAULT_SIGNATURE = profileDynamicText2;
            ProfileDynamicText profileDynamicText3 = new ProfileDynamicText("OTHER_FOLLOW_DEFAULT_SIGNATURE", 2, "other_home_page_signature_function_follow_tip", "谢谢你的关注");
            OTHER_FOLLOW_DEFAULT_SIGNATURE = profileDynamicText3;
            ProfileDynamicText profileDynamicText4 = new ProfileDynamicText("OTHER_RIP_DEFAULT_SIGNATURE", 3, "other_home_page_signature_function_rip_empty_tip", "用户没有填写个人简介");
            OTHER_RIP_DEFAULT_SIGNATURE = profileDynamicText4;
            ProfileDynamicText profileDynamicText5 = new ProfileDynamicText("PRIVACY_MENTION_PUBLIC", 4, "privacy_setting_page_mention_function_public_tip", "如作品设置了可见范围，范围外用户不会看到作品");
            PRIVACY_MENTION_PUBLIC = profileDynamicText5;
            ProfileDynamicText profileDynamicText6 = new ProfileDynamicText("PRIVACY_MENTION_PRIVATE", 5, "privacy_setting_page_mention_function_private_tip", "关闭后，他人将无法查看他人@你的内容");
            PRIVACY_MENTION_PRIVATE = profileDynamicText6;
            ProfileDynamicText profileDynamicText7 = new ProfileDynamicText("PRIVACY_FAVORITES_PUBLIC", 6, "privacy_setting_page_favorites_function_public_tip", "公开后，他人可以在你的主页查看你公开的收藏夹；将他人作品添加至你的公开收藏夹，作品原作者会收到包含你公开收藏夹名称的消息通知");
            PRIVACY_FAVORITES_PUBLIC = profileDynamicText7;
            ProfileDynamicText profileDynamicText8 = new ProfileDynamicText("PRIVACY_COLLECT_TIP", 7, "privacy_setting_page_collect_function_private_tip", "关闭后，该收藏列表会设为私密");
            PRIVACY_COLLECT_TIP = profileDynamicText8;
            ProfileDynamicText profileDynamicText9 = new ProfileDynamicText("SETTING_GRID_GUIDE", 8, "common_setting_page_serial_style_function_grid_tip", "三列仅展示出封面信息，利于快速查看");
            SETTING_GRID_GUIDE = profileDynamicText9;
            ProfileDynamicText profileDynamicText10 = new ProfileDynamicText("SETTING_STAGGER_GUIDE", 9, "common_setting_page_serial_style_function_stagger_tip", "双列展示出标题和封面，利于他人筛选");
            SETTING_STAGGER_GUIDE = profileDynamicText10;
            ProfileDynamicText profileDynamicText11 = new ProfileDynamicText("SETTING_SERIAL_TIP", 10, "common_setting_page_serial_style_function_detail_tip", "你的个人主页作品将会按设置调整展示方式");
            SETTING_SERIAL_TIP = profileDynamicText11;
            ProfileDynamicText profileDynamicText12 = new ProfileDynamicText("SETTING_HISTORY_USER_WATCH", 11, "common_setting_page_watch_history_function_user_tip", "开启后，你可以看到30天内自己曾经访问过的人以及经常访问的人。");
            SETTING_HISTORY_USER_WATCH = profileDynamicText12;
            ProfileDynamicText profileDynamicText13 = new ProfileDynamicText("SETTING_HISTORY_VIDEO_WATCH", 12, "common_setting_page_watch_history_function_video_tip", "开启后，你可以查看自己浏览过的视频、电影、电视剧、综艺节目。");
            SETTING_HISTORY_VIDEO_WATCH = profileDynamicText13;
            ProfileDynamicText profileDynamicText14 = new ProfileDynamicText("SETTING_HISTORY_LIVE_WATCH", 13, "common_setting_page_watch_history_function_live_tip", "开启后，你可以查看自己看过的直播。");
            SETTING_HISTORY_LIVE_WATCH = profileDynamicText14;
            ProfileDynamicText profileDynamicText15 = new ProfileDynamicText("CREATE_FAVORITES_PUBLIC", 14, "create_favorites_page_make_public_function_tip", "公开后将展示在主页，有机会被推荐给其他人");
            CREATE_FAVORITES_PUBLIC = profileDynamicText15;
            ProfileDynamicText profileDynamicText16 = new ProfileDynamicText("FAVORITES_DETAIL_SHARE_PUBLIC", 15, "favorites_detail_page_share_function_public_tip", "私密收藏夹无法分享，是否要公开？");
            FAVORITES_DETAIL_SHARE_PUBLIC = profileDynamicText16;
            ProfileDynamicText profileDynamicText17 = new ProfileDynamicText("FAVORITES_DETAIL_MAKE_PUBLIC", 16, "favorites_detail_page_make_public_function_tip", "设置为公开后，收藏夹可以分享");
            FAVORITES_DETAIL_MAKE_PUBLIC = profileDynamicText17;
            ProfileDynamicText profileDynamicText18 = new ProfileDynamicText("FAVORITES_DETAIL_MAKE_PRIVATE", 17, "favorites_detail_page_make_private_function_tip", "设置为私密后，收藏夹无法分享");
            FAVORITES_DETAIL_MAKE_PRIVATE = profileDynamicText18;
            ProfileDynamicText profileDynamicText19 = new ProfileDynamicText("LIKE_BATCH_MANAGE_PC_GUIDE", 18, "like_batch_manage_page_pc_guide_function_tip", "抖音电脑端「我的-喜欢」也支持批量管理了");
            LIKE_BATCH_MANAGE_PC_GUIDE = profileDynamicText19;
            ProfileDynamicText profileDynamicText20 = new ProfileDynamicText("COLLECT_BATCH_MANAGE_PC_GUIDE", 19, "collect_batch_manage_page_pc_guide_function_tip", "抖音电脑端「我的-收藏」也支持批量管理了");
            COLLECT_BATCH_MANAGE_PC_GUIDE = profileDynamicText20;
            ProfileDynamicText profileDynamicText21 = new ProfileDynamicText("VIDEO_COVER_VISIBILITY_RANGE", 20, "video_cover_selection_page_selection_function_visibility_range_tip", "私密账号视频仅粉丝可见");
            VIDEO_COVER_VISIBILITY_RANGE = profileDynamicText21;
            ProfileDynamicText profileDynamicText22 = new ProfileDynamicText("VIDEO_COVER_TIP", 21, "video_cover_selection_page_selection_function_tip", "作品设为私密或删除，背景图将自动失效");
            VIDEO_COVER_TIP = profileDynamicText22;
            ProfileDynamicText profileDynamicText23 = new ProfileDynamicText("EDIT_NICKNAME", 22, "profile_edit_page_nickname_function_tip", "填写名字");
            EDIT_NICKNAME = profileDynamicText23;
            ProfileDynamicText profileDynamicText24 = new ProfileDynamicText("EDIT_SIGNATURE", 23, "profile_edit_page_signature_function_tip", "介绍喜好、个性或@你的亲友");
            EDIT_SIGNATURE = profileDynamicText24;
            ProfileDynamicText profileDynamicText25 = new ProfileDynamicText("EDIT_GENDER", 24, "profile_edit_page_gender_function_tip", "选择性别，表达自我");
            EDIT_GENDER = profileDynamicText25;
            ProfileDynamicText profileDynamicText26 = new ProfileDynamicText("EDIT_BIRTHDAY", 25, "profile_edit_page_birthday_function_tip", "生日当天会收到抖音的祝福");
            EDIT_BIRTHDAY = profileDynamicText26;
            ProfileDynamicText profileDynamicText27 = new ProfileDynamicText("EDIT_LOCATION", 26, "profile_edit_page_location_function_tip", "填写地区，发现同乡");
            EDIT_LOCATION = profileDynamicText27;
            ProfileDynamicText profileDynamicText28 = new ProfileDynamicText("EDIT_SCHOOL", 27, "profile_edit_page_school_function_tip", "填写学校，发现校友");
            EDIT_SCHOOL = profileDynamicText28;
            ProfileDynamicText profileDynamicText29 = new ProfileDynamicText("SIGNATURE_EDIT_GUIDE", 28, "signature_edit_page_edit_guide_function_tip", "介绍喜好、个性或@你的亲友");
            SIGNATURE_EDIT_GUIDE = profileDynamicText29;
            ProfileDynamicText profileDynamicText30 = new ProfileDynamicText("SIGNATURE_MENTION_GUIDE", 29, "signature_edit_page_mention_guide_function_tip", "点击标签可@你关心的人，并将TA展示到主页");
            SIGNATURE_MENTION_GUIDE = profileDynamicText30;
            ProfileDynamicText profileDynamicText31 = new ProfileDynamicText("NICKNAME_EDIT_HINT", 30, "nickname_edit_page_edit_guide_function_tip", "填写名字");
            NICKNAME_EDIT_HINT = profileDynamicText31;
            ProfileDynamicText[] profileDynamicTextArr = {profileDynamicText, profileDynamicText2, profileDynamicText3, profileDynamicText4, profileDynamicText5, profileDynamicText6, profileDynamicText7, profileDynamicText8, profileDynamicText9, profileDynamicText10, profileDynamicText11, profileDynamicText12, profileDynamicText13, profileDynamicText14, profileDynamicText15, profileDynamicText16, profileDynamicText17, profileDynamicText18, profileDynamicText19, profileDynamicText20, profileDynamicText21, profileDynamicText22, profileDynamicText23, profileDynamicText24, profileDynamicText25, profileDynamicText26, profileDynamicText27, profileDynamicText28, profileDynamicText29, profileDynamicText30, profileDynamicText31};
            $VALUES = profileDynamicTextArr;
            $ENTRIES = EnumEntriesKt.enumEntries(profileDynamicTextArr);
        }

        public static ProfileDynamicText valueOf(String str) {
            return (ProfileDynamicText) Enum.valueOf(ProfileDynamicText.class, str);
        }

        public ProfileDynamicText(String str, int i, String str2, String str3) {
            this.key = str2;
            this.defaultText = str3;
        }
    }

    public static String LIZ(ProfileDynamicText text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Lazy lazy = ProfileDynamicTextConfigSettings.LIZIZ;
        if (((JsonObject) lazy.getValue()).has(text.getKey())) {
            String asString = ((JsonObject) lazy.getValue()).get(text.getKey()).getAsString();
            Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
            return asString;
        }
        return text.getDefaultText();
    }
}
