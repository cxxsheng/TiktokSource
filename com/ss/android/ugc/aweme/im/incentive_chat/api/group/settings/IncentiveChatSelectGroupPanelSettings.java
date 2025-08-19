package com.ss.android.ugc.aweme.im.incentive_chat.api.group.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

@SettingsKey("incentive_chat_select_group_panel_settings")
/* loaded from: classes31.dex */
public final class IncentiveChatSelectGroupPanelSettings {

    @Group(isDefault = true)
    public static final IncentiveChatSelectGroupPanelConfig DEFAULT;
    public static final IncentiveChatSelectGroupPanelSettings INSTANCE = new IncentiveChatSelectGroupPanelSettings();
    public static final String alphaVideoPath;
    public static final String defaultImageUrl;
    public static final String emptyPanelSubTitleText;
    public static final String emptyPanelText;
    public static final boolean enableF2FCreateGroup;
    public static final boolean enableFilterDuplicateGroup;
    public static final boolean enableHasNoQuotaToast;
    public static final boolean enablePanelTips;
    public static final String f2fCellSubTitleText;
    public static final String f2fCellTitleText;
    public static final String hasNoQuotaToastStr;
    public static final int inputSdkMaxCount;
    public static final String inviteBtnText;
    public static final String invitingBtnText;
    public static final String itemNameColor;
    public static final String joinedBtnText;
    public static final int maxShowCount;
    public static final String panelBgColor;
    public static final List<String> panelTipsDialogContent;
    public static final String panelTipsDialogTitle;
    public static final int panelTitleImageHeightDp;
    public static final String panelTitleImageUrl;
    public static final String subTitleText;
    public static final String subTitleTintColor;
    public static final int titleViewHeight;
    public static final float titleViewOffset;
    public static final String titleViewUrl;
    public static final int titleViewWidth;
    public static final IncentiveChatSelectGroupPanelConfig value;

    public final String getAlphaVideoPath() {
        return alphaVideoPath;
    }

    public final IncentiveChatSelectGroupPanelConfig getDEFAULT() {
        return DEFAULT;
    }

    public final String getDefaultImageUrl() {
        return defaultImageUrl;
    }

    public final String getEmptyPanelSubTitleText() {
        return emptyPanelSubTitleText;
    }

    public final String getEmptyPanelText() {
        return emptyPanelText;
    }

    public final boolean getEnableF2FCreateGroup() {
        return enableF2FCreateGroup;
    }

    public final boolean getEnableFilterDuplicateGroup() {
        return enableFilterDuplicateGroup;
    }

    public final boolean getEnableHasNoQuotaToast() {
        return enableHasNoQuotaToast;
    }

    public final boolean getEnablePanelTips() {
        return enablePanelTips;
    }

    public final String getF2fCellSubTitleText() {
        return f2fCellSubTitleText;
    }

    public final String getF2fCellTitleText() {
        return f2fCellTitleText;
    }

    public final String getHasNoQuotaToastStr() {
        return hasNoQuotaToastStr;
    }

    public final int getInputSdkMaxCount() {
        return inputSdkMaxCount;
    }

    public final String getInviteBtnText() {
        return inviteBtnText;
    }

    public final String getInvitingBtnText() {
        return invitingBtnText;
    }

    public final String getItemNameColor() {
        return itemNameColor;
    }

    public final String getJoinedBtnText() {
        return joinedBtnText;
    }

    public final int getMaxShowCount() {
        return maxShowCount;
    }

    public final String getPanelBgColor() {
        return panelBgColor;
    }

    public final List<String> getPanelTipsDialogContent() {
        return panelTipsDialogContent;
    }

    public final String getPanelTipsDialogTitle() {
        return panelTipsDialogTitle;
    }

    public final int getPanelTitleImageHeightDp() {
        return panelTitleImageHeightDp;
    }

    public final String getPanelTitleImageUrl() {
        return panelTitleImageUrl;
    }

    public final String getSubTitleText() {
        return subTitleText;
    }

    public final String getSubTitleTintColor() {
        return subTitleTintColor;
    }

    public final int getTitleViewHeight() {
        return titleViewHeight;
    }

    public final float getTitleViewOffset() {
        return titleViewOffset;
    }

    public final String getTitleViewUrl() {
        return titleViewUrl;
    }

    public final int getTitleViewWidth() {
        return titleViewWidth;
    }

    public final IncentiveChatSelectGroupPanelConfig getValue() {
        return value;
    }

    static {
        IncentiveChatSelectGroupPanelConfig incentiveChatSelectGroupPanelConfig = new IncentiveChatSelectGroupPanelConfig("https://p3-aweme-im-img.byteimg.com/tos-cn-i-7lppr0tkux/da970ba19ac5c4c69ec8bca57b157986.png~tplv-7lppr0tkux-image.image", 237, 48, 0.0f, "以下群聊可参与本次活动", "#99161823", "#161823", "选择群聊", "已选择", "去聊天", "common", "https://p3-aweme-im-img.byteimg.com/tos-cn-i-7lppr0tkux/7b0b7bbaa12eccfbbd680958151077df.png~tplv-7lppr0tkux-image.image", "https://p3-aweme-im-img.byteimg.com/tos-cn-i-7lppr0tkux/13cd44c20a60e67f409b1639a34e782a.png~tplv-7lppr0tkux-image.image", "#F5F7F9", 140, "暂无符合条件的朋友群", "可通过面对面创建新群参与", 20, 100, false, true, "参与规则", CollectionsKt__CollectionsJVMKt.listOf("本活动为随机福利活动，仅限部分创建7天以上，3-10人的群聊参与活动"), false, false, "暂不可发起「聊天开宝箱」活动 ，已达发起上限", "面对面建群", "");
        DEFAULT = incentiveChatSelectGroupPanelConfig;
        try {
            IncentiveChatSelectGroupPanelConfig incentiveChatSelectGroupPanelConfig2 = (IncentiveChatSelectGroupPanelConfig) SettingsManager.getInstance().getValueSafely("incentive_chat_select_group_panel_settings", IncentiveChatSelectGroupPanelConfig.class, incentiveChatSelectGroupPanelConfig);
            if (incentiveChatSelectGroupPanelConfig2 != null) {
                incentiveChatSelectGroupPanelConfig = incentiveChatSelectGroupPanelConfig2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.incentive_chat.api.gr.set1.IncentiveChatSelectGroupPanelSettings", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            incentiveChatSelectGroupPanelConfig = DEFAULT;
        }
        value = incentiveChatSelectGroupPanelConfig;
        titleViewUrl = incentiveChatSelectGroupPanelConfig.getTitleViewUrl();
        titleViewWidth = incentiveChatSelectGroupPanelConfig.getTitleViewWidth();
        titleViewHeight = incentiveChatSelectGroupPanelConfig.getTitleViewHeight();
        titleViewOffset = incentiveChatSelectGroupPanelConfig.getTitleViewOffset();
        subTitleText = incentiveChatSelectGroupPanelConfig.getSubTitleText();
        subTitleTintColor = incentiveChatSelectGroupPanelConfig.getSubTitleTintColor();
        itemNameColor = incentiveChatSelectGroupPanelConfig.getItemNameColor();
        inviteBtnText = incentiveChatSelectGroupPanelConfig.getInviteBtnText();
        invitingBtnText = incentiveChatSelectGroupPanelConfig.getInvitingBtnText();
        joinedBtnText = incentiveChatSelectGroupPanelConfig.getJoinedBtnText();
        panelTitleImageUrl = incentiveChatSelectGroupPanelConfig.getPanelTitleImageUrl();
        panelTitleImageHeightDp = incentiveChatSelectGroupPanelConfig.getPanelTitleImageHeightDp();
        panelBgColor = incentiveChatSelectGroupPanelConfig.getPanelBgColor();
        alphaVideoPath = incentiveChatSelectGroupPanelConfig.getAlphaVideoPath();
        defaultImageUrl = incentiveChatSelectGroupPanelConfig.getDefaultImageUrl();
        emptyPanelText = incentiveChatSelectGroupPanelConfig.getEmptyPanelText();
        emptyPanelSubTitleText = incentiveChatSelectGroupPanelConfig.getEmptyPanelSubTitleText();
        maxShowCount = incentiveChatSelectGroupPanelConfig.getMaxShowCount();
        inputSdkMaxCount = incentiveChatSelectGroupPanelConfig.getInputSdkMaxCount();
        enableFilterDuplicateGroup = incentiveChatSelectGroupPanelConfig.getEnableFilterDuplicateGroup();
        enablePanelTips = incentiveChatSelectGroupPanelConfig.getEnablePanelTips();
        panelTipsDialogTitle = incentiveChatSelectGroupPanelConfig.getPanelTipsDialogTitle();
        panelTipsDialogContent = incentiveChatSelectGroupPanelConfig.getPanelTipsDialogContent();
        enableF2FCreateGroup = incentiveChatSelectGroupPanelConfig.getEnableF2FCreateGroup();
        enableHasNoQuotaToast = incentiveChatSelectGroupPanelConfig.getEnableHasNoQuotaToast();
        hasNoQuotaToastStr = incentiveChatSelectGroupPanelConfig.getHasNoQuotaToastStr();
        f2fCellTitleText = incentiveChatSelectGroupPanelConfig.getF2fCellTitleText();
        f2fCellSubTitleText = incentiveChatSelectGroupPanelConfig.getF2fCellSubTitleText();
    }
}
