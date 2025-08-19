package com.ss.android.ugc.aweme.privacy.experminent;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("afd_privacy_decoupled_from_visibility_text")
/* loaded from: classes11.dex */
public final class PrivacyDecoupleGuideTextSetting {

    @Group(isDefault = true, value = "默认文案")
    public static final PrivacyDecoupleGuideConfig LIZ;

    public static final class PrivacyDecoupleGuideConfig {

        @SerializedName("advance_settings_tips_for_privacy_decoupling")
        public final String advanceSettingsTipsForPrivacyDecoupling;

        @SerializedName("download_decoupling_popup_content")
        public final String downloadDecouplingPopupContent;

        @SerializedName("download_decoupling_popup_title")
        public final String downloadDecouplingPopupTitle;

        @SerializedName("duet_decoupling_popup_content")
        public final String duetDecouplingPopupContent;

        @SerializedName("duet_decoupling_popup_title")
        public final String duetDecouplingPopupTitle;

        @SerializedName("privacy_decoupling_for_private_account_popup_content")
        public final String privacyDecouplingForPrivateAccountPopupContent;

        @SerializedName("privacy_decoupling_for_private_account_popup_title")
        public final String privacyDecouplingForPrivateAccountPopupTitle;

        @SerializedName("story_share_decoupling_popup_content")
        public final String storyShareDecouplingPopupContent;

        @SerializedName("story_share_decoupling_popup_title")
        public final String storyShareDecouplingPopupTitle;

        public final PrivacyDecoupleGuideConfig copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
            return new PrivacyDecoupleGuideConfig(str, str2, str3, str4, str5, str6, str7, str8, str9);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PrivacyDecoupleGuideConfig)) {
                return false;
            }
            PrivacyDecoupleGuideConfig privacyDecoupleGuideConfig = (PrivacyDecoupleGuideConfig) obj;
            return Intrinsics.areEqual(this.privacyDecouplingForPrivateAccountPopupTitle, privacyDecoupleGuideConfig.privacyDecouplingForPrivateAccountPopupTitle) && Intrinsics.areEqual(this.privacyDecouplingForPrivateAccountPopupContent, privacyDecoupleGuideConfig.privacyDecouplingForPrivateAccountPopupContent) && Intrinsics.areEqual(this.duetDecouplingPopupTitle, privacyDecoupleGuideConfig.duetDecouplingPopupTitle) && Intrinsics.areEqual(this.duetDecouplingPopupContent, privacyDecoupleGuideConfig.duetDecouplingPopupContent) && Intrinsics.areEqual(this.downloadDecouplingPopupTitle, privacyDecoupleGuideConfig.downloadDecouplingPopupTitle) && Intrinsics.areEqual(this.downloadDecouplingPopupContent, privacyDecoupleGuideConfig.downloadDecouplingPopupContent) && Intrinsics.areEqual(this.storyShareDecouplingPopupTitle, privacyDecoupleGuideConfig.storyShareDecouplingPopupTitle) && Intrinsics.areEqual(this.storyShareDecouplingPopupContent, privacyDecoupleGuideConfig.storyShareDecouplingPopupContent) && Intrinsics.areEqual(this.advanceSettingsTipsForPrivacyDecoupling, privacyDecoupleGuideConfig.advanceSettingsTipsForPrivacyDecoupling);
        }

        public int hashCode() {
            String str = this.privacyDecouplingForPrivateAccountPopupTitle;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.privacyDecouplingForPrivateAccountPopupContent;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.duetDecouplingPopupTitle;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.duetDecouplingPopupContent;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.downloadDecouplingPopupTitle;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.downloadDecouplingPopupContent;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.storyShareDecouplingPopupTitle;
            int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.storyShareDecouplingPopupContent;
            int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.advanceSettingsTipsForPrivacyDecoupling;
            return iHashCode8 + (str9 != null ? str9.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PrivacyDecoupleGuideConfig(privacyDecouplingForPrivateAccountPopupTitle=");
            sb.append(this.privacyDecouplingForPrivateAccountPopupTitle);
            sb.append(", privacyDecouplingForPrivateAccountPopupContent=");
            sb.append(this.privacyDecouplingForPrivateAccountPopupContent);
            sb.append(", duetDecouplingPopupTitle=");
            sb.append(this.duetDecouplingPopupTitle);
            sb.append(", duetDecouplingPopupContent=");
            sb.append(this.duetDecouplingPopupContent);
            sb.append(", downloadDecouplingPopupTitle=");
            sb.append(this.downloadDecouplingPopupTitle);
            sb.append(", downloadDecouplingPopupContent=");
            sb.append(this.downloadDecouplingPopupContent);
            sb.append(", storyShareDecouplingPopupTitle=");
            sb.append(this.storyShareDecouplingPopupTitle);
            sb.append(", storyShareDecouplingPopupContent=");
            sb.append(this.storyShareDecouplingPopupContent);
            sb.append(", advanceSettingsTipsForPrivacyDecoupling=");
            sb.append(this.advanceSettingsTipsForPrivacyDecoupling);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getAdvanceSettingsTipsForPrivacyDecoupling() {
            return this.advanceSettingsTipsForPrivacyDecoupling;
        }

        public final String getDownloadDecouplingPopupContent() {
            return this.downloadDecouplingPopupContent;
        }

        public final String getDownloadDecouplingPopupTitle() {
            return this.downloadDecouplingPopupTitle;
        }

        public final String getDuetDecouplingPopupContent() {
            return this.duetDecouplingPopupContent;
        }

        public final String getDuetDecouplingPopupTitle() {
            return this.duetDecouplingPopupTitle;
        }

        public final String getPrivacyDecouplingForPrivateAccountPopupContent() {
            return this.privacyDecouplingForPrivateAccountPopupContent;
        }

        public final String getPrivacyDecouplingForPrivateAccountPopupTitle() {
            return this.privacyDecouplingForPrivateAccountPopupTitle;
        }

        public final String getStoryShareDecouplingPopupContent() {
            return this.storyShareDecouplingPopupContent;
        }

        public final String getStoryShareDecouplingPopupTitle() {
            return this.storyShareDecouplingPopupTitle;
        }

        public PrivacyDecoupleGuideConfig() {
            this(null, null, null, null, null, null, null, null, null);
        }

        public PrivacyDecoupleGuideConfig(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
            this.privacyDecouplingForPrivateAccountPopupTitle = str;
            this.privacyDecouplingForPrivateAccountPopupContent = str2;
            this.duetDecouplingPopupTitle = str3;
            this.duetDecouplingPopupContent = str4;
            this.downloadDecouplingPopupTitle = str5;
            this.downloadDecouplingPopupContent = str6;
            this.storyShareDecouplingPopupTitle = str7;
            this.storyShareDecouplingPopupContent = str8;
            this.advanceSettingsTipsForPrivacyDecoupling = str9;
        }
    }

    @JvmStatic
    public static final PrivacyDecoupleGuideConfig LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        PrivacyDecoupleGuideConfig privacyDecoupleGuideConfig = LIZ;
        PrivacyDecoupleGuideConfig privacyDecoupleGuideConfig2 = (PrivacyDecoupleGuideConfig) settingsManager.getValueSafely("afd_privacy_decoupled_from_visibility_text", PrivacyDecoupleGuideConfig.class, privacyDecoupleGuideConfig);
        if (privacyDecoupleGuideConfig2 != null) {
            return privacyDecoupleGuideConfig2;
        }
        return privacyDecoupleGuideConfig;
    }

    static {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        String string = appContextManager.getApplicationContext().getString(R.string.__res_0x7f116c43);
        String string2 = appContextManager.getApplicationContext().getString(R.string.__res_0x7f116c3d);
        String string3 = appContextManager.getApplicationContext().getString(R.string.__res_0x7f116c41);
        String string4 = appContextManager.getApplicationContext().getString(R.string.__res_0x7f116c40);
        String string5 = appContextManager.getApplicationContext().getString(R.string.__res_0x7f116c3f);
        String string6 = appContextManager.getApplicationContext().getString(R.string.__res_0x7f116c3e);
        BrandService brandService = BrandService.INSTANCE;
        LIZ = new PrivacyDecoupleGuideConfig(string, string2, string3, string4, string5, string6, brandService.getString(R.string.__res_0x7f116c3c), brandService.getString(R.string.__res_0x7f116c3b), appContextManager.getApplicationContext().getString(R.string.__res_0x7f116c36));
    }
}
