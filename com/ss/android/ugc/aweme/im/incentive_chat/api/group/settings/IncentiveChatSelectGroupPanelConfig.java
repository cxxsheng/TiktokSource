package com.ss.android.ugc.aweme.im.incentive_chat.api.group.settings;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class IncentiveChatSelectGroupPanelConfig {

    @SerializedName("alpha_video_path")
    public final String alphaVideoPath;

    @SerializedName("default_image_url")
    public final String defaultImageUrl;

    @SerializedName("empty_panel_sub_title_text")
    public final String emptyPanelSubTitleText;

    @SerializedName("empty_panel_text")
    public final String emptyPanelText;

    @SerializedName("enable_f2f_create_group")
    public final boolean enableF2FCreateGroup;

    @SerializedName("enable_filter_duplicate_group")
    public final boolean enableFilterDuplicateGroup;

    @SerializedName("enable_has_no_quota_toast")
    public final boolean enableHasNoQuotaToast;

    @SerializedName("panel_tips_enable")
    public final boolean enablePanelTips;

    @SerializedName("f2f_cell_sub_title_text")
    public final String f2fCellSubTitleText;

    @SerializedName("f2f_cell_title_text")
    public final String f2fCellTitleText;

    @SerializedName("has_no_quota_toast_str")
    public final String hasNoQuotaToastStr;

    @SerializedName("input_sdk_max_count")
    public final int inputSdkMaxCount;

    @SerializedName("invite_btn_text")
    public final String inviteBtnText;

    @SerializedName("inviting_btn_text")
    public final String invitingBtnText;

    @SerializedName("item_name_color")
    public final String itemNameColor;

    @SerializedName("joined_btn_text")
    public final String joinedBtnText;

    @SerializedName("max_show_count")
    public final int maxShowCount;

    @SerializedName("panel_bg_color")
    public final String panelBgColor;

    @SerializedName("panel_tips_dialog_content")
    public final List<String> panelTipsDialogContent;

    @SerializedName("panel_tips_dialog_title")
    public final String panelTipsDialogTitle;

    @SerializedName("panel_title_image_height_dp")
    public final int panelTitleImageHeightDp;

    @SerializedName("panel_title_image_url")
    public final String panelTitleImageUrl;

    @SerializedName("sub_title_text")
    public final String subTitleText;

    @SerializedName("sub_title_tint_color")
    public final String subTitleTintColor;

    @SerializedName("title_view_height")
    public final int titleViewHeight;

    @SerializedName("title_view_offset")
    public final float titleViewOffset;

    @SerializedName("title_view_url")
    public final String titleViewUrl;

    @SerializedName("title_view_width")
    public final int titleViewWidth;

    public final IncentiveChatSelectGroupPanelConfig copy(String str, int i, int i2, float f, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i3, String str12, String str13, int i4, int i5, boolean z, boolean z2, String str14, List<String> list, boolean z3, boolean z4, String str15, String str16, String str17) {
        return new IncentiveChatSelectGroupPanelConfig(str, i, i2, f, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, i3, str12, str13, i4, i5, z, z2, str14, list, z3, z4, str15, str16, str17);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IncentiveChatSelectGroupPanelConfig)) {
            return false;
        }
        IncentiveChatSelectGroupPanelConfig incentiveChatSelectGroupPanelConfig = (IncentiveChatSelectGroupPanelConfig) obj;
        return Intrinsics.areEqual(this.titleViewUrl, incentiveChatSelectGroupPanelConfig.titleViewUrl) && this.titleViewWidth == incentiveChatSelectGroupPanelConfig.titleViewWidth && this.titleViewHeight == incentiveChatSelectGroupPanelConfig.titleViewHeight && Float.compare(this.titleViewOffset, incentiveChatSelectGroupPanelConfig.titleViewOffset) == 0 && Intrinsics.areEqual(this.subTitleText, incentiveChatSelectGroupPanelConfig.subTitleText) && Intrinsics.areEqual(this.subTitleTintColor, incentiveChatSelectGroupPanelConfig.subTitleTintColor) && Intrinsics.areEqual(this.itemNameColor, incentiveChatSelectGroupPanelConfig.itemNameColor) && Intrinsics.areEqual(this.inviteBtnText, incentiveChatSelectGroupPanelConfig.inviteBtnText) && Intrinsics.areEqual(this.invitingBtnText, incentiveChatSelectGroupPanelConfig.invitingBtnText) && Intrinsics.areEqual(this.joinedBtnText, incentiveChatSelectGroupPanelConfig.joinedBtnText) && Intrinsics.areEqual(this.alphaVideoPath, incentiveChatSelectGroupPanelConfig.alphaVideoPath) && Intrinsics.areEqual(this.defaultImageUrl, incentiveChatSelectGroupPanelConfig.defaultImageUrl) && Intrinsics.areEqual(this.panelTitleImageUrl, incentiveChatSelectGroupPanelConfig.panelTitleImageUrl) && Intrinsics.areEqual(this.panelBgColor, incentiveChatSelectGroupPanelConfig.panelBgColor) && this.panelTitleImageHeightDp == incentiveChatSelectGroupPanelConfig.panelTitleImageHeightDp && Intrinsics.areEqual(this.emptyPanelText, incentiveChatSelectGroupPanelConfig.emptyPanelText) && Intrinsics.areEqual(this.emptyPanelSubTitleText, incentiveChatSelectGroupPanelConfig.emptyPanelSubTitleText) && this.maxShowCount == incentiveChatSelectGroupPanelConfig.maxShowCount && this.inputSdkMaxCount == incentiveChatSelectGroupPanelConfig.inputSdkMaxCount && this.enableFilterDuplicateGroup == incentiveChatSelectGroupPanelConfig.enableFilterDuplicateGroup && this.enablePanelTips == incentiveChatSelectGroupPanelConfig.enablePanelTips && Intrinsics.areEqual(this.panelTipsDialogTitle, incentiveChatSelectGroupPanelConfig.panelTipsDialogTitle) && Intrinsics.areEqual(this.panelTipsDialogContent, incentiveChatSelectGroupPanelConfig.panelTipsDialogContent) && this.enableF2FCreateGroup == incentiveChatSelectGroupPanelConfig.enableF2FCreateGroup && this.enableHasNoQuotaToast == incentiveChatSelectGroupPanelConfig.enableHasNoQuotaToast && Intrinsics.areEqual(this.hasNoQuotaToastStr, incentiveChatSelectGroupPanelConfig.hasNoQuotaToastStr) && Intrinsics.areEqual(this.f2fCellTitleText, incentiveChatSelectGroupPanelConfig.f2fCellTitleText) && Intrinsics.areEqual(this.f2fCellSubTitleText, incentiveChatSelectGroupPanelConfig.f2fCellSubTitleText);
    }

    public int hashCode() {
        String str = this.titleViewUrl;
        int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + this.titleViewWidth) * 31) + this.titleViewHeight) * 31) + Float.floatToIntBits(this.titleViewOffset)) * 31;
        String str2 = this.subTitleText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subTitleTintColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.itemNameColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.inviteBtnText;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.invitingBtnText;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.joinedBtnText;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.alphaVideoPath;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.defaultImageUrl;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.panelTitleImageUrl;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.panelBgColor;
        int iHashCode11 = (((iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31) + this.panelTitleImageHeightDp) * 31;
        String str12 = this.emptyPanelText;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.emptyPanelSubTitleText;
        int iHashCode13 = (((((((((iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31) + this.maxShowCount) * 31) + this.inputSdkMaxCount) * 31) + (this.enableFilterDuplicateGroup ? 1231 : 1237)) * 31) + (this.enablePanelTips ? 1231 : 1237)) * 31;
        String str14 = this.panelTipsDialogTitle;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        List<String> list = this.panelTipsDialogContent;
        int iHashCode15 = (((((iHashCode14 + (list == null ? 0 : list.hashCode())) * 31) + (this.enableF2FCreateGroup ? 1231 : 1237)) * 31) + (this.enableHasNoQuotaToast ? 1231 : 1237)) * 31;
        String str15 = this.hasNoQuotaToastStr;
        int iHashCode16 = (iHashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.f2fCellTitleText;
        int iHashCode17 = (iHashCode16 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.f2fCellSubTitleText;
        return iHashCode17 + (str17 != null ? str17.hashCode() : 0);
    }

    public String toString() {
        return "IncentiveChatSelectGroupPanelConfig(titleViewUrl=" + this.titleViewUrl + ", titleViewWidth=" + this.titleViewWidth + ", titleViewHeight=" + this.titleViewHeight + ", titleViewOffset=" + this.titleViewOffset + ", subTitleText=" + this.subTitleText + ", subTitleTintColor=" + this.subTitleTintColor + ", itemNameColor=" + this.itemNameColor + ", inviteBtnText=" + this.inviteBtnText + ", invitingBtnText=" + this.invitingBtnText + ", joinedBtnText=" + this.joinedBtnText + ", alphaVideoPath=" + this.alphaVideoPath + ", defaultImageUrl=" + this.defaultImageUrl + ", panelTitleImageUrl=" + this.panelTitleImageUrl + ", panelBgColor=" + this.panelBgColor + ", panelTitleImageHeightDp=" + this.panelTitleImageHeightDp + ", emptyPanelText=" + this.emptyPanelText + ", emptyPanelSubTitleText=" + this.emptyPanelSubTitleText + ", maxShowCount=" + this.maxShowCount + ", inputSdkMaxCount=" + this.inputSdkMaxCount + ", enableFilterDuplicateGroup=" + this.enableFilterDuplicateGroup + ", enablePanelTips=" + this.enablePanelTips + ", panelTipsDialogTitle=" + this.panelTipsDialogTitle + ", panelTipsDialogContent=" + this.panelTipsDialogContent + ", enableF2FCreateGroup=" + this.enableF2FCreateGroup + ", enableHasNoQuotaToast=" + this.enableHasNoQuotaToast + ", hasNoQuotaToastStr=" + this.hasNoQuotaToastStr + ", f2fCellTitleText=" + this.f2fCellTitleText + ", f2fCellSubTitleText=" + this.f2fCellSubTitleText + ')';
    }

    public final String getAlphaVideoPath() {
        return this.alphaVideoPath;
    }

    public final String getDefaultImageUrl() {
        return this.defaultImageUrl;
    }

    public final String getEmptyPanelSubTitleText() {
        return this.emptyPanelSubTitleText;
    }

    public final String getEmptyPanelText() {
        return this.emptyPanelText;
    }

    public final boolean getEnableF2FCreateGroup() {
        return this.enableF2FCreateGroup;
    }

    public final boolean getEnableFilterDuplicateGroup() {
        return this.enableFilterDuplicateGroup;
    }

    public final boolean getEnableHasNoQuotaToast() {
        return this.enableHasNoQuotaToast;
    }

    public final boolean getEnablePanelTips() {
        return this.enablePanelTips;
    }

    public final String getF2fCellSubTitleText() {
        return this.f2fCellSubTitleText;
    }

    public final String getF2fCellTitleText() {
        return this.f2fCellTitleText;
    }

    public final String getHasNoQuotaToastStr() {
        return this.hasNoQuotaToastStr;
    }

    public final int getInputSdkMaxCount() {
        return this.inputSdkMaxCount;
    }

    public final String getInviteBtnText() {
        return this.inviteBtnText;
    }

    public final String getInvitingBtnText() {
        return this.invitingBtnText;
    }

    public final String getItemNameColor() {
        return this.itemNameColor;
    }

    public final String getJoinedBtnText() {
        return this.joinedBtnText;
    }

    public final int getMaxShowCount() {
        return this.maxShowCount;
    }

    public final String getPanelBgColor() {
        return this.panelBgColor;
    }

    public final List<String> getPanelTipsDialogContent() {
        return this.panelTipsDialogContent;
    }

    public final String getPanelTipsDialogTitle() {
        return this.panelTipsDialogTitle;
    }

    public final int getPanelTitleImageHeightDp() {
        return this.panelTitleImageHeightDp;
    }

    public final String getPanelTitleImageUrl() {
        return this.panelTitleImageUrl;
    }

    public final String getSubTitleText() {
        return this.subTitleText;
    }

    public final String getSubTitleTintColor() {
        return this.subTitleTintColor;
    }

    public final int getTitleViewHeight() {
        return this.titleViewHeight;
    }

    public final float getTitleViewOffset() {
        return this.titleViewOffset;
    }

    public final String getTitleViewUrl() {
        return this.titleViewUrl;
    }

    public final int getTitleViewWidth() {
        return this.titleViewWidth;
    }

    public IncentiveChatSelectGroupPanelConfig() {
        this("https://p3-aweme-im-img.byteimg.com/tos-cn-i-7lppr0tkux/da970ba19ac5c4c69ec8bca57b157986.png~tplv-7lppr0tkux-image.image", 237, 48, 0.0f, "以下群聊可参与本次活动", "#99161823", "#161823", "选择群聊", "已选择", "去聊天", "common", "https://p3-aweme-im-img.byteimg.com/tos-cn-i-7lppr0tkux/7b0b7bbaa12eccfbbd680958151077df.png~tplv-7lppr0tkux-image.image", "https://p3-aweme-im-img.byteimg.com/tos-cn-i-7lppr0tkux/13cd44c20a60e67f409b1639a34e782a.png~tplv-7lppr0tkux-image.image", "#F5F7F9", 140, "暂无符合条件的朋友群", "可通过面对面创建新群参与", 20, 100, false, true, "参与规则", CollectionsKt__CollectionsJVMKt.listOf("本活动为随机福利活动，仅限部分创建7天以上，3-10人的群聊参与活动"), false, false, "暂不可发起「聊天开宝箱」活动 ，已达发起上限", "面对面建群", "");
    }

    public IncentiveChatSelectGroupPanelConfig(String str, int i, int i2, float f, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i3, String str12, String str13, int i4, int i5, boolean z, boolean z2, String str14, List<String> list, boolean z3, boolean z4, String str15, String str16, String str17) {
        this.titleViewUrl = str;
        this.titleViewWidth = i;
        this.titleViewHeight = i2;
        this.titleViewOffset = f;
        this.subTitleText = str2;
        this.subTitleTintColor = str3;
        this.itemNameColor = str4;
        this.inviteBtnText = str5;
        this.invitingBtnText = str6;
        this.joinedBtnText = str7;
        this.alphaVideoPath = str8;
        this.defaultImageUrl = str9;
        this.panelTitleImageUrl = str10;
        this.panelBgColor = str11;
        this.panelTitleImageHeightDp = i3;
        this.emptyPanelText = str12;
        this.emptyPanelSubTitleText = str13;
        this.maxShowCount = i4;
        this.inputSdkMaxCount = i5;
        this.enableFilterDuplicateGroup = z;
        this.enablePanelTips = z2;
        this.panelTipsDialogTitle = str14;
        this.panelTipsDialogContent = list;
        this.enableF2FCreateGroup = z3;
        this.enableHasNoQuotaToast = z4;
        this.hasNoQuotaToastStr = str15;
        this.f2fCellTitleText = str16;
        this.f2fCellSubTitleText = str17;
    }
}
