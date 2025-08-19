package com.ss.android.ugc.aweme.im.service.experiment;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("aweme_familiar_user_profile_card_btn_text_setting")
/* loaded from: classes44.dex */
public final class FamiliarUserProfileCardTextSetting {

    @Group(isDefault = true, value = "默认文案")
    public static final FamiliarUserProfileCardTextConfig LIZ = new FamiliarUserProfileCardTextConfig("近期没有发布新作品", "求更新", "当前在线", "连续聊天 %d 天", "近期访问过你的主页", "是你的朋友", "以后再说");

    public static final class FamiliarUserProfileCardTextConfig {

        @SerializedName("btn_request_update")
        public final String btnRequestUpdate;

        @SerializedName("chat_day")
        public final String chatDay;

        @SerializedName("default_text")
        public final String defaultText;

        @SerializedName("first_btn_text")
        public final String first_btn_text;

        @SerializedName("no_recent_post_request_update")
        public final String noRecentPostRequestUpdate;

        @SerializedName("on_line")
        public final String online;

        @SerializedName("recent_visited_profile")
        public final String recentVisitedProfile;

        public final FamiliarUserProfileCardTextConfig copy(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
            return new FamiliarUserProfileCardTextConfig(str, str2, str3, str4, str5, str6, str7);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FamiliarUserProfileCardTextConfig)) {
                return false;
            }
            FamiliarUserProfileCardTextConfig familiarUserProfileCardTextConfig = (FamiliarUserProfileCardTextConfig) obj;
            return Intrinsics.areEqual(this.noRecentPostRequestUpdate, familiarUserProfileCardTextConfig.noRecentPostRequestUpdate) && Intrinsics.areEqual(this.btnRequestUpdate, familiarUserProfileCardTextConfig.btnRequestUpdate) && Intrinsics.areEqual(this.online, familiarUserProfileCardTextConfig.online) && Intrinsics.areEqual(this.chatDay, familiarUserProfileCardTextConfig.chatDay) && Intrinsics.areEqual(this.recentVisitedProfile, familiarUserProfileCardTextConfig.recentVisitedProfile) && Intrinsics.areEqual(this.defaultText, familiarUserProfileCardTextConfig.defaultText) && Intrinsics.areEqual(this.first_btn_text, familiarUserProfileCardTextConfig.first_btn_text);
        }

        public int hashCode() {
            String str = this.noRecentPostRequestUpdate;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.btnRequestUpdate;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.online;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.chatDay;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.recentVisitedProfile;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.defaultText;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.first_btn_text;
            return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FamiliarUserProfileCardTextConfig(noRecentPostRequestUpdate=");
            sb.append(this.noRecentPostRequestUpdate);
            sb.append(", btnRequestUpdate=");
            sb.append(this.btnRequestUpdate);
            sb.append(", online=");
            sb.append(this.online);
            sb.append(", chatDay=");
            sb.append(this.chatDay);
            sb.append(", recentVisitedProfile=");
            sb.append(this.recentVisitedProfile);
            sb.append(", defaultText=");
            sb.append(this.defaultText);
            sb.append(", first_btn_text=");
            sb.append(this.first_btn_text);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getBtnRequestUpdate() {
            return this.btnRequestUpdate;
        }

        public final String getChatDay() {
            return this.chatDay;
        }

        public final String getDefaultText() {
            return this.defaultText;
        }

        public final String getFirst_btn_text() {
            return this.first_btn_text;
        }

        public final String getNoRecentPostRequestUpdate() {
            return this.noRecentPostRequestUpdate;
        }

        public final String getOnline() {
            return this.online;
        }

        public final String getRecentVisitedProfile() {
            return this.recentVisitedProfile;
        }

        public FamiliarUserProfileCardTextConfig() {
            this("近期没有发布新作品", "求更新", "当前在线", "连续聊天 %d 天", "近期访问过你的主页", "是你的朋友", "以后再说");
        }

        public FamiliarUserProfileCardTextConfig(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
            this.noRecentPostRequestUpdate = str;
            this.btnRequestUpdate = str2;
            this.online = str3;
            this.chatDay = str4;
            this.recentVisitedProfile = str5;
            this.defaultText = str6;
            this.first_btn_text = str7;
        }
    }

    @JvmStatic
    public static final FamiliarUserProfileCardTextConfig LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        FamiliarUserProfileCardTextConfig familiarUserProfileCardTextConfig = LIZ;
        FamiliarUserProfileCardTextConfig familiarUserProfileCardTextConfig2 = (FamiliarUserProfileCardTextConfig) settingsManager.getValueSafely("aweme_familiar_user_profile_card_btn_text_setting", FamiliarUserProfileCardTextConfig.class, familiarUserProfileCardTextConfig);
        if (familiarUserProfileCardTextConfig2 != null) {
            return familiarUserProfileCardTextConfig2;
        }
        return familiarUserProfileCardTextConfig;
    }

    public static String LIZIZ() {
        String first_btn_text = LIZ().getFirst_btn_text();
        if (first_btn_text == null) {
            String first_btn_text2 = LIZ.getFirst_btn_text();
            if (first_btn_text2 == null) {
                return "";
            }
            return first_btn_text2;
        }
        return first_btn_text;
    }
}
