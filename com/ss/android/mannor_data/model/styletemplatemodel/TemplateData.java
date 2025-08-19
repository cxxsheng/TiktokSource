package com.ss.android.mannor_data.model.styletemplatemodel;

import X.InterfaceC891803Tt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.mannor_data.utils.JsonToStringAdapter;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class TemplateData implements Serializable, InterfaceC891803Tt {

    @SerializedName("ad_tag_position")
    public int adTagPosition;

    @SerializedName("ad_title")
    public String adTitle;

    @SerializedName("advanced_card_url")
    public final String advancedCardUrl;

    @SerializedName("advanced_creative_id")
    public String advancedCreativeId;

    @SerializedName("agreement_url")
    public String agreementUrl;

    @SerializedName("anchor_id")
    public long anchorId;

    @SerializedName("animation_type")
    public int animationType;

    @SerializedName("app_data")
    public Object appData;

    @SerializedName("app_icon_url")
    public String appIconUrl;

    @SerializedName("app_name")
    public String appName;

    @SerializedName("appointment_status")
    public boolean appointmentStatus;

    @SerializedName("avatar_icon")
    @JsonAdapter(JsonToStringAdapter.class)
    public String avatarIcon;

    @SerializedName("color")
    public String bgColor;

    @SerializedName("block_native_learn_more_button")
    public boolean blockNativeLearnMoreButton;

    @SerializedName("button_background_color")
    public String buttonBackgroundColor;

    @SerializedName("button_color")
    public String buttonColor;

    @SerializedName("button_list")
    public Object buttonList;

    @SerializedName("button_replay_highlight")
    public final boolean buttonReplayHighlight;

    @SerializedName("button_style")
    public long buttonStyle;

    @SerializedName("button_text")
    public String buttonText;

    @SerializedName("button_tips")
    public final String buttonTips;

    @SerializedName("calc_color")
    public final String calcColor;

    @SerializedName("card_style")
    public int cardStyle;

    @SerializedName("card_type")
    public int cardType;

    @SerializedName("card_url")
    public String cardUrl;

    @SerializedName("click_track_url_list")
    @JsonAdapter(JsonToStringAdapter.class)
    public String clickTrackUrlList;

    @SerializedName("cloud_game_direction")
    public int cloudGameDirection;

    @SerializedName("color_icon")
    public final String colorIcon;

    @SerializedName("color_text")
    public String colorText;

    @SerializedName("comment_area_switch")
    public boolean commentAreaSwitch;

    @SerializedName("comment_area_type")
    public int commentAreaType;

    @SerializedName("comment_info")
    public String commentInfo;

    @SerializedName("comment_nickname")
    public String commentNickName;

    @SerializedName("comment_time")
    public long commentTime;

    @SerializedName("compliance_data")
    public final String complianceData;

    @SerializedName("live_card_component_type")
    public int componentType;

    @SerializedName("consult_url")
    public String consultUrl;

    @SerializedName("creative_component")
    public CreativeComponent creativeComponent;

    @SerializedName("creative_component_type")
    public int creativeComponentType;

    @SerializedName("customer_name")
    public String customerName;

    @SerializedName("disable_reveal_button")
    public Boolean disableRevealButton = Boolean.FALSE;

    @SerializedName("disable_show_ad_link")
    public boolean disableShowAdLink;

    @SerializedName("disclaimer")
    public String disclaimer;

    @SerializedName("dynamic_type")
    public int dynamicType;

    @SerializedName("enable_title_click")
    public int enableDescClick;

    @SerializedName("enter_from_merge")
    public final String enterFromMerge;

    @SerializedName("extra_config")
    @JsonAdapter(JsonToStringAdapter.class)
    public String extraConfig;

    @SerializedName("featured_label")
    @JsonAdapter(JsonToStringAdapter.class)
    public String featuredLabel;

    @SerializedName("font_scale_type")
    public int fontScaleType;

    @SerializedName("generic_benefits")
    @JsonAdapter(JsonToStringAdapter.class)
    public String genericBenefits;

    @SerializedName("icon_url")
    public String iconUrl;

    @SerializedName("image_url")
    public String imageUrl;

    @SerializedName("image_url_v2")
    public Object imageUrlV2;

    @SerializedName("incentive_interactive_material")
    @JsonAdapter(JsonToStringAdapter.class)
    public String incentiveInteractiveMaterial;

    @SerializedName("instance_phone_id")
    public long instancePhoneId;

    @SerializedName("interactive_material")
    public Object interactiveMaterial;

    @SerializedName("interactive_material_source")
    public String interactiveMaterialSource;

    @SerializedName("kv_abstract")
    public List<KVModel> kvAbstractList;

    @SerializedName("label")
    public Object label;

    @SerializedName("text")
    public String labelName;

    @SerializedName("label_type")
    public int labelType;

    @SerializedName("learn_more_bg_color")
    public String learnMoreBgColor;

    @SerializedName("live_ad_type")
    public int liveAdType;

    @SerializedName("lynx_raw_data")
    @JsonAdapter(JsonToStringAdapter.class)
    public String lynxRawData;

    @SerializedName("lynx_type")
    public int lynxType;

    @SerializedName("lynx_url")
    public final String lynxUrl;

    @SerializedName("mask_type")
    public int maskType;

    @SerializedName("migrate_native")
    public boolean migrateNative;

    @SerializedName("mixed_area_info")
    @JsonAdapter(JsonToStringAdapter.class)
    public String mixedAreaInfo;

    @SerializedName("mp_url")
    public String mpUrl;

    @SerializedName("native_card_type")
    public int nativeCardType;

    @SerializedName("open_url")
    public String openUrl;

    @SerializedName("outflow_button_style")
    public int outFlowButtonStyle;

    @SerializedName("phone_key")
    public String phoneKey;

    @SerializedName("phone_number")
    public String phoneNumber;

    @SerializedName("position")
    public int position;

    @SerializedName("preload_before_show")
    public int preloadBeforeShow;

    @SerializedName("pricing")
    public final Object pricing;

    @SerializedName("product_name")
    public String productName;

    @SerializedName("product_slogan")
    public String productSlogan;

    @SerializedName("prompt_text")
    public String promptText;

    @SerializedName("protocol")
    public String protocol;

    @SerializedName("qcpx_info")
    @JsonAdapter(JsonToStringAdapter.class)
    public String qcpxInfo;

    @SerializedName("room_id")
    public String roomId;

    @SerializedName("show_button_color_seconds")
    public int showButtonColorSeconds;

    @SerializedName("show_button_number")
    public int showButtonNumber;

    @SerializedName("show_button_seconds")
    public int showButtonSeconds;

    @SerializedName("show_duration")
    public int showDuration;

    @SerializedName("show_label_rows")
    public final int showLabelRows;

    @SerializedName("show_label_seconds")
    public final int showLabelSeconds;

    @SerializedName("show_mask_times")
    public final int showMaskTimes;

    @SerializedName("show_outflow_mask_times")
    public int showOutflowMaskTimes;

    @SerializedName("show_seconds")
    public int showSeconds;

    @SerializedName("source")
    public String source;

    @SerializedName("style_type")
    public int styleType;

    @SerializedName("switch_style_seconds")
    public int switchStyleSeconds;

    @SerializedName("tag")
    public final List<String> tag;

    @SerializedName("tag_text")
    public String tagText;

    @SerializedName("template_type")
    public int templateType;

    @SerializedName("template_url")
    public String templateUrl;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("track_url_list")
    @JsonAdapter(JsonToStringAdapter.class)
    public String trackUrlList;

    @SerializedName("type")
    public String type;

    @SerializedName("ugen_template_url")
    public String ugenTemplateUrl;

    @SerializedName("use_native_icon")
    public int useNativeIcon;

    @SerializedName("version")
    public String version;

    @SerializedName("web_title")
    public String webTitle;

    @SerializedName("web_url")
    public String webUrl;

    @SerializedName("white_color")
    public String whiteBgColor;

    @SerializedName("white_color_text")
    public String whiteTextColor;

    @SerializedName("word_image_url")
    public String wordImageUrl;

    public final int getAdTagPosition() {
        return this.adTagPosition;
    }

    public final String getAdTitle() {
        return this.adTitle;
    }

    public final String getAdvancedCardUrl() {
        return this.advancedCardUrl;
    }

    public final String getAdvancedCreativeId() {
        return this.advancedCreativeId;
    }

    public final String getAgreementUrl() {
        return this.agreementUrl;
    }

    public final long getAnchorId() {
        return this.anchorId;
    }

    public final int getAnimationType() {
        return this.animationType;
    }

    public final Object getAppData() {
        return this.appData;
    }

    public final String getAppIconUrl() {
        return this.appIconUrl;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final boolean getAppointmentStatus() {
        return this.appointmentStatus;
    }

    public final String getAvatarIcon() {
        return this.avatarIcon;
    }

    public final String getBgColor() {
        return this.bgColor;
    }

    public final boolean getBlockNativeLearnMoreButton() {
        return this.blockNativeLearnMoreButton;
    }

    public final String getButtonBackgroundColor() {
        return this.buttonBackgroundColor;
    }

    public final String getButtonColor() {
        return this.buttonColor;
    }

    public final Object getButtonList() {
        return this.buttonList;
    }

    public final boolean getButtonReplayHighlight() {
        return this.buttonReplayHighlight;
    }

    public final long getButtonStyle() {
        return this.buttonStyle;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getButtonTips() {
        return this.buttonTips;
    }

    public final String getCalcColor() {
        return this.calcColor;
    }

    public final int getCardStyle() {
        return this.cardStyle;
    }

    public final int getCardType() {
        return this.cardType;
    }

    public final String getCardUrl() {
        return this.cardUrl;
    }

    public final String getClickTrackUrlList() {
        return this.clickTrackUrlList;
    }

    public final int getCloudGameDirection() {
        return this.cloudGameDirection;
    }

    public final String getColorIcon() {
        return this.colorIcon;
    }

    public final String getColorText() {
        return this.colorText;
    }

    public final boolean getCommentAreaSwitch() {
        return this.commentAreaSwitch;
    }

    public final int getCommentAreaType() {
        return this.commentAreaType;
    }

    public final String getCommentInfo() {
        return this.commentInfo;
    }

    public final String getCommentNickName() {
        return this.commentNickName;
    }

    public final long getCommentTime() {
        return this.commentTime;
    }

    public final String getComplianceData() {
        return this.complianceData;
    }

    public final int getComponentType() {
        return this.componentType;
    }

    public final String getConsultUrl() {
        return this.consultUrl;
    }

    public final CreativeComponent getCreativeComponent() {
        return this.creativeComponent;
    }

    public final int getCreativeComponentType() {
        return this.creativeComponentType;
    }

    public final String getCustomerName() {
        return this.customerName;
    }

    public final Boolean getDisableRevealButton() {
        return this.disableRevealButton;
    }

    public final boolean getDisableShowAdLink() {
        return this.disableShowAdLink;
    }

    public final String getDisclaimer() {
        return this.disclaimer;
    }

    public final int getDynamicType() {
        return this.dynamicType;
    }

    public final int getEnableDescClick() {
        return this.enableDescClick;
    }

    public final String getEnterFromMerge() {
        return this.enterFromMerge;
    }

    public final String getExtraConfig() {
        return this.extraConfig;
    }

    public final String getFeaturedLabel() {
        return this.featuredLabel;
    }

    public final int getFontScaleType() {
        return this.fontScaleType;
    }

    public final String getGenericBenefits() {
        return this.genericBenefits;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final Object getImageUrlV2() {
        return this.imageUrlV2;
    }

    public final String getIncentiveInteractiveMaterial() {
        return this.incentiveInteractiveMaterial;
    }

    public final long getInstancePhoneId() {
        return this.instancePhoneId;
    }

    public final Object getInteractiveMaterial() {
        return this.interactiveMaterial;
    }

    public final String getInteractiveMaterialSource() {
        return this.interactiveMaterialSource;
    }

    public final List<KVModel> getKvAbstractList() {
        return this.kvAbstractList;
    }

    public final Object getLabel() {
        return this.label;
    }

    public final String getLabelName() {
        return this.labelName;
    }

    public final int getLabelType() {
        return this.labelType;
    }

    public final String getLearnMoreBgColor() {
        return this.learnMoreBgColor;
    }

    public final int getLiveAdType() {
        return this.liveAdType;
    }

    public final String getLynxRawData() {
        return this.lynxRawData;
    }

    public final int getLynxType() {
        return this.lynxType;
    }

    public final String getLynxUrl() {
        return this.lynxUrl;
    }

    public final int getMaskType() {
        return this.maskType;
    }

    public final boolean getMigrateNative() {
        return this.migrateNative;
    }

    public final String getMixedAreaInfo() {
        return this.mixedAreaInfo;
    }

    public final String getMpUrl() {
        return this.mpUrl;
    }

    public final int getNativeCardType() {
        return this.nativeCardType;
    }

    public final String getOpenUrl() {
        return this.openUrl;
    }

    public final int getOutFlowButtonStyle() {
        return this.outFlowButtonStyle;
    }

    public final String getPhoneKey() {
        return this.phoneKey;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final int getPosition() {
        return this.position;
    }

    public final int getPreloadBeforeShow() {
        return this.preloadBeforeShow;
    }

    public final Object getPricing() {
        return this.pricing;
    }

    public final String getProductName() {
        return this.productName;
    }

    public final String getProductSlogan() {
        return this.productSlogan;
    }

    public final String getPromptText() {
        return this.promptText;
    }

    public final String getProtocol() {
        return this.protocol;
    }

    public final String getQcpxInfo() {
        return this.qcpxInfo;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final int getShowButtonColorSeconds() {
        return this.showButtonColorSeconds;
    }

    public final int getShowButtonNumber() {
        return this.showButtonNumber;
    }

    public final int getShowButtonSeconds() {
        return this.showButtonSeconds;
    }

    public final int getShowDuration() {
        return this.showDuration;
    }

    public final int getShowLabelRows() {
        return this.showLabelRows;
    }

    public final int getShowLabelSeconds() {
        return this.showLabelSeconds;
    }

    public final int getShowMaskTimes() {
        return this.showMaskTimes;
    }

    public final int getShowOutflowMaskTimes() {
        return this.showOutflowMaskTimes;
    }

    public final int getShowSeconds() {
        return this.showSeconds;
    }

    public final String getSource() {
        return this.source;
    }

    public final int getStyleType() {
        return this.styleType;
    }

    public final int getSwitchStyleSeconds() {
        return this.switchStyleSeconds;
    }

    public final List<String> getTag() {
        return this.tag;
    }

    public final String getTagText() {
        return this.tagText;
    }

    public final int getTemplateType() {
        return this.templateType;
    }

    public final String getTemplateUrl() {
        return this.templateUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTrackUrlList() {
        return this.trackUrlList;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUgenTemplateUrl() {
        return this.ugenTemplateUrl;
    }

    public final int getUseNativeIcon() {
        return this.useNativeIcon;
    }

    public final String getVersion() {
        return this.version;
    }

    public final String getWebTitle() {
        return this.webTitle;
    }

    public final String getWebUrl() {
        return this.webUrl;
    }

    public final String getWhiteBgColor() {
        return this.whiteBgColor;
    }

    public final String getWhiteTextColor() {
        return this.whiteTextColor;
    }

    public final String getWordImageUrl() {
        return this.wordImageUrl;
    }

    public final JSONObject clickTrackUrlListToJson() {
        Object objCreateFailure;
        try {
            objCreateFailure = new JSONObject(getClickTrackUrlList());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.mannor_data.mo.styletemplatemodel.TemplateData", "clickTrackUrlListToJson", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (JSONObject) objCreateFailure;
    }

    public final JSONObject lynxRawDataToJson() {
        Object objCreateFailure;
        try {
            objCreateFailure = new JSONObject(getLynxRawData());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.mannor_data.mo.styletemplatemodel.TemplateData", "lynxRawDataToJson", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (JSONObject) objCreateFailure;
    }

    public final void setAdTagPosition(int i) {
        this.adTagPosition = i;
    }

    public final void setAdTitle(String str) {
        this.adTitle = str;
    }

    public final void setAdvancedCreativeId(String str) {
        this.advancedCreativeId = str;
    }

    public final void setAgreementUrl(String str) {
        this.agreementUrl = str;
    }

    public final void setAnchorId(long j) {
        this.anchorId = j;
    }

    public final void setAnimationType(int i) {
        this.animationType = i;
    }

    public final void setAppData(Object obj) {
        this.appData = obj;
    }

    public final void setAppIconUrl(String str) {
        this.appIconUrl = str;
    }

    public final void setAppName(String str) {
        this.appName = str;
    }

    public final void setAppointmentStatus(boolean z) {
        this.appointmentStatus = z;
    }

    public final void setAvatarIcon(String str) {
        this.avatarIcon = str;
    }

    public final void setBgColor(String str) {
        this.bgColor = str;
    }

    public final void setBlockNativeLearnMoreButton(boolean z) {
        this.blockNativeLearnMoreButton = z;
    }

    public final void setButtonBackgroundColor(String str) {
        this.buttonBackgroundColor = str;
    }

    public final void setButtonColor(String str) {
        this.buttonColor = str;
    }

    public final void setButtonList(Object obj) {
        this.buttonList = obj;
    }

    public final void setButtonStyle(long j) {
        this.buttonStyle = j;
    }

    public final void setButtonText(String str) {
        this.buttonText = str;
    }

    public final void setCardStyle(int i) {
        this.cardStyle = i;
    }

    public final void setCardType(int i) {
        this.cardType = i;
    }

    public final void setCardUrl(String str) {
        this.cardUrl = str;
    }

    public final void setClickTrackUrlList(String str) {
        this.clickTrackUrlList = str;
    }

    public final void setCloudGameDirection(int i) {
        this.cloudGameDirection = i;
    }

    public final void setColorText(String str) {
        this.colorText = str;
    }

    public final void setCommentAreaSwitch(boolean z) {
        this.commentAreaSwitch = z;
    }

    public final void setCommentAreaType(int i) {
        this.commentAreaType = i;
    }

    public final void setCommentInfo(String str) {
        this.commentInfo = str;
    }

    public final void setCommentNickName(String str) {
        this.commentNickName = str;
    }

    public final void setCommentTime(long j) {
        this.commentTime = j;
    }

    public final void setComponentType(int i) {
        this.componentType = i;
    }

    public final void setConsultUrl(String str) {
        this.consultUrl = str;
    }

    public final void setCreativeComponent(CreativeComponent creativeComponent) {
        this.creativeComponent = creativeComponent;
    }

    public final void setCreativeComponentType(int i) {
        this.creativeComponentType = i;
    }

    public final void setCustomerName(String str) {
        this.customerName = str;
    }

    public final void setDisableRevealButton(Boolean bool) {
        this.disableRevealButton = bool;
    }

    public final void setDisableShowAdLink(boolean z) {
        this.disableShowAdLink = z;
    }

    public final void setDisclaimer(String str) {
        this.disclaimer = str;
    }

    public final void setDynamicType(int i) {
        this.dynamicType = i;
    }

    public final void setEnableDescClick(int i) {
        this.enableDescClick = i;
    }

    public final void setExtraConfig(String str) {
        this.extraConfig = str;
    }

    public final void setFeaturedLabel(String str) {
        this.featuredLabel = str;
    }

    public final void setFontScaleType(int i) {
        this.fontScaleType = i;
    }

    public final void setGenericBenefits(String str) {
        this.genericBenefits = str;
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public final void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public final void setImageUrlV2(Object obj) {
        this.imageUrlV2 = obj;
    }

    public final void setIncentiveInteractiveMaterial(String str) {
        this.incentiveInteractiveMaterial = str;
    }

    public final void setInstancePhoneId(long j) {
        this.instancePhoneId = j;
    }

    public final void setInteractiveMaterial(Object obj) {
        this.interactiveMaterial = obj;
    }

    public final void setInteractiveMaterialSource(String str) {
        this.interactiveMaterialSource = str;
    }

    public final void setKvAbstractList(List<KVModel> list) {
        this.kvAbstractList = list;
    }

    public final void setLabel(Object obj) {
        this.label = obj;
    }

    public final void setLabelName(String str) {
        this.labelName = str;
    }

    public final void setLabelType(int i) {
        this.labelType = i;
    }

    public final void setLearnMoreBgColor(String str) {
        this.learnMoreBgColor = str;
    }

    public final void setLiveAdType(int i) {
        this.liveAdType = i;
    }

    public final void setLynxRawData(String str) {
        this.lynxRawData = str;
    }

    public final void setLynxType(int i) {
        this.lynxType = i;
    }

    public final void setMaskType(int i) {
        this.maskType = i;
    }

    public final void setMigrateNative(boolean z) {
        this.migrateNative = z;
    }

    public final void setMixedAreaInfo(String str) {
        this.mixedAreaInfo = str;
    }

    public final void setMpUrl(String str) {
        this.mpUrl = str;
    }

    public final void setNativeCardType(int i) {
        this.nativeCardType = i;
    }

    public final void setOpenUrl(String str) {
        this.openUrl = str;
    }

    public final void setOutFlowButtonStyle(int i) {
        this.outFlowButtonStyle = i;
    }

    public final void setPhoneKey(String str) {
        this.phoneKey = str;
    }

    public final void setPhoneNumber(String str) {
        this.phoneNumber = str;
    }

    public final void setPosition(int i) {
        this.position = i;
    }

    public final void setPreloadBeforeShow(int i) {
        this.preloadBeforeShow = i;
    }

    public final void setProductName(String str) {
        this.productName = str;
    }

    public final void setProductSlogan(String str) {
        this.productSlogan = str;
    }

    public final void setPromptText(String str) {
        this.promptText = str;
    }

    public final void setProtocol(String str) {
        this.protocol = str;
    }

    public final void setQcpxInfo(String str) {
        this.qcpxInfo = str;
    }

    public final void setRoomId(String str) {
        this.roomId = str;
    }

    public final void setShowButtonColorSeconds(int i) {
        this.showButtonColorSeconds = i;
    }

    public final void setShowButtonNumber(int i) {
        this.showButtonNumber = i;
    }

    public final void setShowButtonSeconds(int i) {
        this.showButtonSeconds = i;
    }

    public final void setShowDuration(int i) {
        this.showDuration = i;
    }

    public final void setShowOutflowMaskTimes(int i) {
        this.showOutflowMaskTimes = i;
    }

    public final void setShowSeconds(int i) {
        this.showSeconds = i;
    }

    public final void setSource(String str) {
        this.source = str;
    }

    public final void setStyleType(int i) {
        this.styleType = i;
    }

    public final void setSwitchStyleSeconds(int i) {
        this.switchStyleSeconds = i;
    }

    public final void setTagText(String str) {
        this.tagText = str;
    }

    public final void setTemplateType(int i) {
        this.templateType = i;
    }

    public final void setTemplateUrl(String str) {
        this.templateUrl = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTrackUrlList(String str) {
        this.trackUrlList = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final void setUgenTemplateUrl(String str) {
        this.ugenTemplateUrl = str;
    }

    public final void setUseNativeIcon(int i) {
        this.useNativeIcon = i;
    }

    public final void setVersion(String str) {
        this.version = str;
    }

    public final void setWebTitle(String str) {
        this.webTitle = str;
    }

    public final void setWebUrl(String str) {
        this.webUrl = str;
    }

    public final void setWhiteBgColor(String str) {
        this.whiteBgColor = str;
    }

    public final void setWhiteTextColor(String str) {
        this.whiteTextColor = str;
    }

    public final void setWordImageUrl(String str) {
        this.wordImageUrl = str;
    }
}
