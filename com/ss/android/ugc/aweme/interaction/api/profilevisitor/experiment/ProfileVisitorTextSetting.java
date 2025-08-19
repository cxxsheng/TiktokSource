package com.ss.android.ugc.aweme.interaction.api.profilevisitor.experiment;

import O.O;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("aweme_familiar_profile_visitor_text_setting")
/* loaded from: classes23.dex */
public final class ProfileVisitorTextSetting {
    public static final ProfileVisitorTextSetting LIZ = new ProfileVisitorTextSetting();

    @Group(isDefault = true, value = "默认文案")
    public static final FamiliarProfileVisitorTextConfig LIZIZ = new FamiliarProfileVisitorTextConfig("主页访客", "下次有新访客时将通知你", "部分访客因暂未授权开启而未展示；当同样已授权开启访客的人查看你的主页后，会留下访客记录；当有新访客后，你将很快收到通知。", "主页访客", "关闭后，你查看他人主页时不会留下记录；同时，你也无法查看谁访问了你的主页。", "展示主页访客", "暂无新访客", "开启后，可以知道谁看过你的主页。同时，对方也会知道你看过他的主页。可以随时在访客设置中关闭。", "开启访客功能", "个新访客", "开启后，可以知道谁看过你的主页。同时，对方也会知道你看过他的主页。可以随时在访客设置中关闭。", "开启并查看新访客", "访客设置", "暂无更多", "内测功能已暂停，敬请期待后续优化版本", "查看访客需要你的授权", "开启后，你访问他人主页也将留下记录", "访客记录中仅展示同样已授权的用户", "可随时在访客设置中关闭授权", "保持关闭", "开启访客", "你将不会再收到相关通知");

    /* loaded from: classes44.dex */
    public static final class FamiliarProfileVisitorTextConfig {

        @SerializedName("bottom_empty_hint")
        public final String bottomEmptyHint;

        @SerializedName("profile_visitor_experiment_close_toast")
        public final String experimentCloseToast;

        @SerializedName("no_visitor_hint_content")
        public final String noVisitorHintContent;

        @SerializedName("no_visitor_hint_title")
        public final String noVisitorHintTitle;

        @SerializedName("new_off_action_close_text")
        public final String offActionClose;

        @SerializedName("new_off_action_close_toast_text")
        public final String offActionCloseToast;

        @SerializedName("new_off_action_open_text")
        public final String offActionOpen;

        @SerializedName("off_has_visitor_hint_action")
        public final String offHasVisitorHintAction;

        @SerializedName("off_has_visitor_hint_content")
        public final String offHasVisitorHintContent;

        @SerializedName("off_has_visitor_hint_title")
        public final String offHasVisitorHintTitle;

        @SerializedName("new_off_hint_content_one")
        public final String offHintContentOne;

        @SerializedName("new_off_hint_content_three")
        public final String offHintContentThree;

        @SerializedName("new_off_hint_content_two")
        public final String offHintContentTwo;

        @SerializedName("new_off_hint_title")
        public final String offHintTitle;

        @SerializedName("off_no_visitor_hint_action")
        public final String offNoVisitorHintAction;

        @SerializedName("off_no_visitor_hint_content")
        public final String offNoVisitorHintContent;

        @SerializedName("off_no_visitor_hint_title")
        public final String offNoVisitorHintTitle;

        @SerializedName("profile_visitor_page_title")
        public final String pageTitle;

        @SerializedName("profile_visitor_dialog_hint_content")
        public final String profileVisitorDialogHintContent;

        @SerializedName("profile_visitor_dialog_hint_switch")
        public final String profileVisitorDialogHintSwitch;

        @SerializedName("profile_visitor_dialog_hint_title")
        public final String profileVisitorDialogHintTitle;

        @SerializedName("right_title_text")
        public final String rightTitleText;

        public final FamiliarProfileVisitorTextConfig copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22) {
            return new FamiliarProfileVisitorTextConfig(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, str19, str20, str21, str22);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FamiliarProfileVisitorTextConfig)) {
                return false;
            }
            FamiliarProfileVisitorTextConfig familiarProfileVisitorTextConfig = (FamiliarProfileVisitorTextConfig) obj;
            return Intrinsics.areEqual(this.pageTitle, familiarProfileVisitorTextConfig.pageTitle) && Intrinsics.areEqual(this.noVisitorHintTitle, familiarProfileVisitorTextConfig.noVisitorHintTitle) && Intrinsics.areEqual(this.noVisitorHintContent, familiarProfileVisitorTextConfig.noVisitorHintContent) && Intrinsics.areEqual(this.profileVisitorDialogHintTitle, familiarProfileVisitorTextConfig.profileVisitorDialogHintTitle) && Intrinsics.areEqual(this.profileVisitorDialogHintContent, familiarProfileVisitorTextConfig.profileVisitorDialogHintContent) && Intrinsics.areEqual(this.profileVisitorDialogHintSwitch, familiarProfileVisitorTextConfig.profileVisitorDialogHintSwitch) && Intrinsics.areEqual(this.offNoVisitorHintTitle, familiarProfileVisitorTextConfig.offNoVisitorHintTitle) && Intrinsics.areEqual(this.offNoVisitorHintContent, familiarProfileVisitorTextConfig.offNoVisitorHintContent) && Intrinsics.areEqual(this.offNoVisitorHintAction, familiarProfileVisitorTextConfig.offNoVisitorHintAction) && Intrinsics.areEqual(this.offHasVisitorHintTitle, familiarProfileVisitorTextConfig.offHasVisitorHintTitle) && Intrinsics.areEqual(this.offHasVisitorHintContent, familiarProfileVisitorTextConfig.offHasVisitorHintContent) && Intrinsics.areEqual(this.offHasVisitorHintAction, familiarProfileVisitorTextConfig.offHasVisitorHintAction) && Intrinsics.areEqual(this.rightTitleText, familiarProfileVisitorTextConfig.rightTitleText) && Intrinsics.areEqual(this.bottomEmptyHint, familiarProfileVisitorTextConfig.bottomEmptyHint) && Intrinsics.areEqual(this.experimentCloseToast, familiarProfileVisitorTextConfig.experimentCloseToast) && Intrinsics.areEqual(this.offHintTitle, familiarProfileVisitorTextConfig.offHintTitle) && Intrinsics.areEqual(this.offHintContentOne, familiarProfileVisitorTextConfig.offHintContentOne) && Intrinsics.areEqual(this.offHintContentTwo, familiarProfileVisitorTextConfig.offHintContentTwo) && Intrinsics.areEqual(this.offHintContentThree, familiarProfileVisitorTextConfig.offHintContentThree) && Intrinsics.areEqual(this.offActionClose, familiarProfileVisitorTextConfig.offActionClose) && Intrinsics.areEqual(this.offActionOpen, familiarProfileVisitorTextConfig.offActionOpen) && Intrinsics.areEqual(this.offActionCloseToast, familiarProfileVisitorTextConfig.offActionCloseToast);
        }

        public int hashCode() {
            String str = this.pageTitle;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.noVisitorHintTitle;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.noVisitorHintContent;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.profileVisitorDialogHintTitle;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.profileVisitorDialogHintContent;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.profileVisitorDialogHintSwitch;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.offNoVisitorHintTitle;
            int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.offNoVisitorHintContent;
            int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.offNoVisitorHintAction;
            int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
            String str10 = this.offHasVisitorHintTitle;
            int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
            String str11 = this.offHasVisitorHintContent;
            int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
            String str12 = this.offHasVisitorHintAction;
            int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
            String str13 = this.rightTitleText;
            int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
            String str14 = this.bottomEmptyHint;
            int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
            String str15 = this.experimentCloseToast;
            int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
            String str16 = this.offHintTitle;
            int iHashCode16 = (iHashCode15 + (str16 == null ? 0 : str16.hashCode())) * 31;
            String str17 = this.offHintContentOne;
            int iHashCode17 = (iHashCode16 + (str17 == null ? 0 : str17.hashCode())) * 31;
            String str18 = this.offHintContentTwo;
            int iHashCode18 = (iHashCode17 + (str18 == null ? 0 : str18.hashCode())) * 31;
            String str19 = this.offHintContentThree;
            int iHashCode19 = (iHashCode18 + (str19 == null ? 0 : str19.hashCode())) * 31;
            String str20 = this.offActionClose;
            int iHashCode20 = (iHashCode19 + (str20 == null ? 0 : str20.hashCode())) * 31;
            String str21 = this.offActionOpen;
            int iHashCode21 = (iHashCode20 + (str21 == null ? 0 : str21.hashCode())) * 31;
            String str22 = this.offActionCloseToast;
            return iHashCode21 + (str22 != null ? str22.hashCode() : 0);
        }

        public String toString() {
            return O.C("FamiliarProfileVisitorTextConfig(pageTitle=", this.pageTitle, ", noVisitorHintTitle=", this.noVisitorHintTitle, ", noVisitorHintContent=", this.noVisitorHintContent, ", profileVisitorDialogHintTitle=", this.profileVisitorDialogHintTitle, ", profileVisitorDialogHintContent=", this.profileVisitorDialogHintContent, ", profileVisitorDialogHintSwitch=", this.profileVisitorDialogHintSwitch, ", offNoVisitorHintTitle=", this.offNoVisitorHintTitle, ", offNoVisitorHintContent=", this.offNoVisitorHintContent, ", offNoVisitorHintAction=", this.offNoVisitorHintAction, ", offHasVisitorHintTitle=", this.offHasVisitorHintTitle, ", offHasVisitorHintContent=", this.offHasVisitorHintContent, ", offHasVisitorHintAction=", this.offHasVisitorHintAction, ", rightTitleText=", this.rightTitleText, ", bottomEmptyHint=", this.bottomEmptyHint, ", experimentCloseToast=", this.experimentCloseToast, ", offHintTitle=", this.offHintTitle, ", offHintContentOne=", this.offHintContentOne, ", offHintContentTwo=", this.offHintContentTwo, ", offHintContentThree=", this.offHintContentThree, ", offActionClose=", this.offActionClose, ", offActionOpen=", this.offActionOpen, ", offActionCloseToast=", this.offActionCloseToast, ')');
        }

        public final String getBottomEmptyHint() {
            return this.bottomEmptyHint;
        }

        public final String getExperimentCloseToast() {
            return this.experimentCloseToast;
        }

        public final String getNoVisitorHintContent() {
            return this.noVisitorHintContent;
        }

        public final String getNoVisitorHintTitle() {
            return this.noVisitorHintTitle;
        }

        public final String getOffActionClose() {
            return this.offActionClose;
        }

        public final String getOffActionCloseToast() {
            return this.offActionCloseToast;
        }

        public final String getOffActionOpen() {
            return this.offActionOpen;
        }

        public final String getOffHasVisitorHintAction() {
            return this.offHasVisitorHintAction;
        }

        public final String getOffHasVisitorHintContent() {
            return this.offHasVisitorHintContent;
        }

        public final String getOffHasVisitorHintTitle() {
            return this.offHasVisitorHintTitle;
        }

        public final String getOffHintContentOne() {
            return this.offHintContentOne;
        }

        public final String getOffHintContentThree() {
            return this.offHintContentThree;
        }

        public final String getOffHintContentTwo() {
            return this.offHintContentTwo;
        }

        public final String getOffHintTitle() {
            return this.offHintTitle;
        }

        public final String getOffNoVisitorHintAction() {
            return this.offNoVisitorHintAction;
        }

        public final String getOffNoVisitorHintContent() {
            return this.offNoVisitorHintContent;
        }

        public final String getOffNoVisitorHintTitle() {
            return this.offNoVisitorHintTitle;
        }

        public final String getPageTitle() {
            return this.pageTitle;
        }

        public final String getProfileVisitorDialogHintContent() {
            return this.profileVisitorDialogHintContent;
        }

        public final String getProfileVisitorDialogHintSwitch() {
            return this.profileVisitorDialogHintSwitch;
        }

        public final String getProfileVisitorDialogHintTitle() {
            return this.profileVisitorDialogHintTitle;
        }

        public final String getRightTitleText() {
            return this.rightTitleText;
        }

        public FamiliarProfileVisitorTextConfig() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        }

        public FamiliarProfileVisitorTextConfig(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22) {
            this.pageTitle = str;
            this.noVisitorHintTitle = str2;
            this.noVisitorHintContent = str3;
            this.profileVisitorDialogHintTitle = str4;
            this.profileVisitorDialogHintContent = str5;
            this.profileVisitorDialogHintSwitch = str6;
            this.offNoVisitorHintTitle = str7;
            this.offNoVisitorHintContent = str8;
            this.offNoVisitorHintAction = str9;
            this.offHasVisitorHintTitle = str10;
            this.offHasVisitorHintContent = str11;
            this.offHasVisitorHintAction = str12;
            this.rightTitleText = str13;
            this.bottomEmptyHint = str14;
            this.experimentCloseToast = str15;
            this.offHintTitle = str16;
            this.offHintContentOne = str17;
            this.offHintContentTwo = str18;
            this.offHintContentThree = str19;
            this.offActionClose = str20;
            this.offActionOpen = str21;
            this.offActionCloseToast = str22;
        }
    }

    @JvmStatic
    public static final FamiliarProfileVisitorTextConfig LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        FamiliarProfileVisitorTextConfig familiarProfileVisitorTextConfig = LIZIZ;
        FamiliarProfileVisitorTextConfig familiarProfileVisitorTextConfig2 = (FamiliarProfileVisitorTextConfig) settingsManager.getValueSafely("aweme_familiar_profile_visitor_text_setting", FamiliarProfileVisitorTextConfig.class, familiarProfileVisitorTextConfig);
        if (familiarProfileVisitorTextConfig2 != null) {
            return familiarProfileVisitorTextConfig2;
        }
        return familiarProfileVisitorTextConfig;
    }
}
