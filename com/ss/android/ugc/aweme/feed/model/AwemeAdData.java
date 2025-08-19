package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.mannor_data.model.AdData;
import com.ss.android.ugc.aweme.commercialize.model.RawAdDataAdInfo;
import com.ss.android.ugc.aweme.feed.model.comment.AdConvertCommentModel;
import com.ss.android.ugc.aweme.feed.model.coupon.QCPXApplyData;
import com.ss.android.ugc.aweme.feed.model.feedback.DoubleColumnFeedbackPanelModel;
import com.ss.android.ugc.parcel.runtime.AutoParcelManager;
import java.util.List;

/* loaded from: classes40.dex */
public final class AwemeAdData extends AdData {
    public static final Parcelable.Creator<AwemeAdData> CREATOR = new C445510HSg(AwemeAdData.class);

    @SerializedName("ab_params")
    public Object abParams;

    @SerializedName("show_special_avatar_style")
    public final int adAvatarLinkTagStyle;

    @SerializedName("ad_block_time")
    public Integer adBlockTime;

    @SerializedName("ad_convert_comment_data")
    public final AdConvertCommentModel adConvertCommentModel;

    @SerializedName("ad_label_show_type")
    public Integer adLabelShowType;

    @SerializedName("agg_open_url")
    public Object aggOpenUrl;

    @SerializedName("aggregate_ab_params")
    public Object aggregateAbParams;

    @SerializedName("allow_title_click")
    public int allowTitleClick;

    @SerializedName("background_board_info")
    public BackgroundBoardInfo backgroundBoardInfo;

    @SerializedName("broadcast_control_clean_mode")
    public Integer broadcastControlCleanMode;

    @SerializedName("broadcast_control_speed_up")
    public Integer broadcastControlSpeedUp;

    @SerializedName("button_text_app_name")
    public String buttonTextAppName;

    @SerializedName("close_traffic_click_event")
    public final boolean closeTrafficClickEvent;

    @SerializedName("convert_sku_schema")
    public String convertSkuSchema;

    @SerializedName("disable_seek_bar_long_click")
    public boolean disableSeekBarLongClick;

    @SerializedName("disable_speed_up_left")
    public boolean disableSpeedUpLeft;

    @SerializedName("double_column_feedback_panel")
    public final DoubleColumnFeedbackPanelModel doubleColumnFeedbackPanelModel;

    @SerializedName("ecom_sku_schema")
    public final String ecomSkuSchema;

    @SerializedName("enable_clue_303_auto_open")
    public Boolean enableClue303AutoOpen;

    @SerializedName("enable_303_clue_extra_url")
    public int enableClueExtraUrl;

    @SerializedName("enable_clue_msg_transfer")
    public Boolean enableClueMsgTransfer;

    @SerializedName("enable_component_show_advance")
    public Boolean enableComponentShowAdvance;

    @SerializedName("enterprise_extra")
    public String enterpriseExtra;

    @SerializedName("feedback_url")
    public String feedbackUrl;

    @SerializedName("filter_words_repeat_details")
    public List<? extends AdFeedbackTag> filterWordsRepeatDetails;

    @SerializedName("filter_words_type")
    public Integer filterWordsType;

    @SerializedName("im_open_url")
    public String imOpenUrl;

    @SerializedName("is_half_screen_lp")
    public final boolean isHalfScreenLp;

    @SerializedName("is_real_author")
    public boolean isRealAuthor;

    @SerializedName("live_room_info")
    public Object liveRoomInfo;

    @SerializedName("product_detail_url")
    public final String productDetailUrl;

    @SerializedName("product_infos")
    public Object productInfos;

    @SerializedName("qcpx_apply_params")
    public QCPXApplyData qcpxApplyData;

    @SerializedName("qpon_infos")
    public Object qponInfos;

    @SerializedName("ad_info")
    public RawAdDataAdInfo rawAdInfo;

    @SerializedName("shop_info")
    public Object shopInfo;

    @SerializedName("show_ad_label")
    public Boolean showAdLabel;

    @SerializedName("show_guarantee_label")
    public Boolean showGuaranteeLabel;

    @SerializedName("soft_ad_add_click_event")
    public final boolean softAdAddClickEvent;

    @SerializedName("soft_ad_avatar_schema")
    public String softAdAvatarSchema;

    @SerializedName("soft_ad_ecom_live_params")
    public String softAdEcomAvatarSchema;

    @SerializedName("soft_ad_add_click_track")
    public Boolean softAdReportClickTrack;

    @SerializedName("tetris_third_site_autofill")
    public int tetrisThirdSiteAutofill;

    @SerializedName("video_info")
    public Object videoInfo;

    @Override // com.ss.android.mannor_data.model.AdData, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.mannor_data.model.AdData, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.allowTitleClick);
        parcel.writeParcelable(this.doubleColumnFeedbackPanelModel, i);
        parcel.writeParcelable(this.adConvertCommentModel, i);
        parcel.writeByte(this.softAdAddClickEvent ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.adAvatarLinkTagStyle);
        parcel.writeByte(this.isHalfScreenLp ? (byte) 1 : (byte) 0);
        parcel.writeString(this.ecomSkuSchema);
        parcel.writeString(this.productDetailUrl);
        AutoParcelManager autoParcelManager = AutoParcelManager.getInstance();
        Object obj = this.qponInfos;
        autoParcelManager.getClass();
        AutoParcelManager.LIZJ(obj, i, parcel);
        AutoParcelManager autoParcelManager2 = AutoParcelManager.getInstance();
        Object obj2 = this.productInfos;
        autoParcelManager2.getClass();
        AutoParcelManager.LIZJ(obj2, i, parcel);
        AutoParcelManager autoParcelManager3 = AutoParcelManager.getInstance();
        Object obj3 = this.videoInfo;
        autoParcelManager3.getClass();
        AutoParcelManager.LIZJ(obj3, i, parcel);
        AutoParcelManager autoParcelManager4 = AutoParcelManager.getInstance();
        Object obj4 = this.liveRoomInfo;
        autoParcelManager4.getClass();
        AutoParcelManager.LIZJ(obj4, i, parcel);
        AutoParcelManager autoParcelManager5 = AutoParcelManager.getInstance();
        Object obj5 = this.shopInfo;
        autoParcelManager5.getClass();
        AutoParcelManager.LIZJ(obj5, i, parcel);
        AutoParcelManager autoParcelManager6 = AutoParcelManager.getInstance();
        Object obj6 = this.aggOpenUrl;
        autoParcelManager6.getClass();
        AutoParcelManager.LIZJ(obj6, i, parcel);
        AutoParcelManager autoParcelManager7 = AutoParcelManager.getInstance();
        Object obj7 = this.aggregateAbParams;
        autoParcelManager7.getClass();
        AutoParcelManager.LIZJ(obj7, i, parcel);
        parcel.writeString(this.imOpenUrl);
        parcel.writeInt(this.enableClueExtraUrl);
        parcel.writeByte(this.isRealAuthor ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.closeTrafficClickEvent ? (byte) 1 : (byte) 0);
        if (this.showGuaranteeLabel == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.showGuaranteeLabel.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeInt(this.tetrisThirdSiteAutofill);
        parcel.writeString(this.feedbackUrl);
        parcel.writeByte(this.disableSeekBarLongClick ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.disableSpeedUpLeft ? (byte) 1 : (byte) 0);
        parcel.writeString(this.enterpriseExtra);
        if (this.showAdLabel == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.showAdLabel.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.broadcastControlCleanMode == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.broadcastControlCleanMode.intValue());
        }
        if (this.broadcastControlSpeedUp == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.broadcastControlSpeedUp.intValue());
        }
        if (this.enableComponentShowAdvance == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.enableComponentShowAdvance.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.adLabelShowType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.adLabelShowType.intValue());
        }
        parcel.writeString(this.buttonTextAppName);
        parcel.writeString(this.softAdAvatarSchema);
        if (this.softAdReportClickTrack == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.softAdReportClickTrack.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeString(this.softAdEcomAvatarSchema);
        parcel.writeTypedList(this.filterWordsRepeatDetails);
        if (this.filterWordsType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.filterWordsType.intValue());
        }
        if (this.adBlockTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.adBlockTime.intValue());
        }
        parcel.writeParcelable(this.backgroundBoardInfo, i);
        AutoParcelManager autoParcelManager8 = AutoParcelManager.getInstance();
        Object obj8 = this.abParams;
        autoParcelManager8.getClass();
        AutoParcelManager.LIZJ(obj8, i, parcel);
        parcel.writeString(this.convertSkuSchema);
        if (this.enableClueMsgTransfer == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.enableClueMsgTransfer.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.enableClue303AutoOpen == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.enableClue303AutoOpen.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeParcelable(this.rawAdInfo, i);
        parcel.writeParcelable(this.qcpxApplyData, i);
    }

    public final Object getAbParams() {
        return this.abParams;
    }

    public final int getAdAvatarLinkTagStyle() {
        return this.adAvatarLinkTagStyle;
    }

    public final Integer getAdBlockTime() {
        return this.adBlockTime;
    }

    public final AdConvertCommentModel getAdConvertCommentModel() {
        return this.adConvertCommentModel;
    }

    public final Integer getAdLabelShowType() {
        return this.adLabelShowType;
    }

    public final Object getAggOpenUrl() {
        return this.aggOpenUrl;
    }

    public final Object getAggregateAbParams() {
        return this.aggregateAbParams;
    }

    public final int getAllowTitleClick() {
        return this.allowTitleClick;
    }

    public final BackgroundBoardInfo getBackgroundBoardInfo() {
        return this.backgroundBoardInfo;
    }

    public final Integer getBroadcastControlCleanMode() {
        return this.broadcastControlCleanMode;
    }

    public final Integer getBroadcastControlSpeedUp() {
        return this.broadcastControlSpeedUp;
    }

    public final String getButtonTextAppName() {
        return this.buttonTextAppName;
    }

    public final boolean getCloseTrafficClickEvent() {
        return this.closeTrafficClickEvent;
    }

    public final String getConvertSkuSchema() {
        return this.convertSkuSchema;
    }

    public final boolean getDisableSeekBarLongClick() {
        return this.disableSeekBarLongClick;
    }

    public final boolean getDisableSpeedUpLeft() {
        return this.disableSpeedUpLeft;
    }

    public final DoubleColumnFeedbackPanelModel getDoubleColumnFeedbackPanelModel() {
        return this.doubleColumnFeedbackPanelModel;
    }

    public final String getEcomSkuSchema() {
        return this.ecomSkuSchema;
    }

    public final Boolean getEnableClue303AutoOpen() {
        return this.enableClue303AutoOpen;
    }

    public final int getEnableClueExtraUrl() {
        return this.enableClueExtraUrl;
    }

    public final Boolean getEnableClueMsgTransfer() {
        return this.enableClueMsgTransfer;
    }

    public final Boolean getEnableComponentShowAdvance() {
        return this.enableComponentShowAdvance;
    }

    public final String getEnterpriseExtra() {
        return this.enterpriseExtra;
    }

    public final String getFeedbackUrl() {
        return this.feedbackUrl;
    }

    public final List<AdFeedbackTag> getFilterWordsRepeatDetails() {
        return this.filterWordsRepeatDetails;
    }

    public final Integer getFilterWordsType() {
        return this.filterWordsType;
    }

    public final String getImOpenUrl() {
        return this.imOpenUrl;
    }

    public final Object getLiveRoomInfo() {
        return this.liveRoomInfo;
    }

    public final String getProductDetailUrl() {
        return this.productDetailUrl;
    }

    public final Object getProductInfos() {
        return this.productInfos;
    }

    public final QCPXApplyData getQcpxApplyData() {
        return this.qcpxApplyData;
    }

    public final Object getQponInfos() {
        return this.qponInfos;
    }

    public final RawAdDataAdInfo getRawAdInfo() {
        return this.rawAdInfo;
    }

    public final Object getShopInfo() {
        return this.shopInfo;
    }

    public final Boolean getShowAdLabel() {
        return this.showAdLabel;
    }

    public final Boolean getShowGuaranteeLabel() {
        return this.showGuaranteeLabel;
    }

    public final boolean getSoftAdAddClickEvent() {
        return this.softAdAddClickEvent;
    }

    public final String getSoftAdAvatarSchema() {
        return this.softAdAvatarSchema;
    }

    public final String getSoftAdEcomAvatarSchema() {
        return this.softAdEcomAvatarSchema;
    }

    public final Boolean getSoftAdReportClickTrack() {
        return this.softAdReportClickTrack;
    }

    public final int getTetrisThirdSiteAutofill() {
        return this.tetrisThirdSiteAutofill;
    }

    public final Object getVideoInfo() {
        return this.videoInfo;
    }

    public final boolean isHalfScreenLp() {
        return this.isHalfScreenLp;
    }

    public final boolean isRealAuthor() {
        return this.isRealAuthor;
    }

    public AwemeAdData() {
        Boolean bool = Boolean.FALSE;
        this.softAdReportClickTrack = bool;
        this.enableClueMsgTransfer = bool;
        this.enableClue303AutoOpen = bool;
    }

    public final void setAbParams(Object obj) {
        this.abParams = obj;
    }

    public final void setAdBlockTime(Integer num) {
        this.adBlockTime = num;
    }

    public final void setAdLabelShowType(Integer num) {
        this.adLabelShowType = num;
    }

    public final void setAggOpenUrl(Object obj) {
        this.aggOpenUrl = obj;
    }

    public final void setAggregateAbParams(Object obj) {
        this.aggregateAbParams = obj;
    }

    public final void setAllowTitleClick(int i) {
        this.allowTitleClick = i;
    }

    public final void setBackgroundBoardInfo(BackgroundBoardInfo backgroundBoardInfo) {
        this.backgroundBoardInfo = backgroundBoardInfo;
    }

    public final void setBroadcastControlCleanMode(Integer num) {
        this.broadcastControlCleanMode = num;
    }

    public final void setBroadcastControlSpeedUp(Integer num) {
        this.broadcastControlSpeedUp = num;
    }

    public final void setButtonTextAppName(String str) {
        this.buttonTextAppName = str;
    }

    public final void setConvertSkuSchema(String str) {
        this.convertSkuSchema = str;
    }

    public final void setDisableSeekBarLongClick(boolean z) {
        this.disableSeekBarLongClick = z;
    }

    public final void setDisableSpeedUpLeft(boolean z) {
        this.disableSpeedUpLeft = z;
    }

    public final void setEnableClue303AutoOpen(Boolean bool) {
        this.enableClue303AutoOpen = bool;
    }

    public final void setEnableClueExtraUrl(int i) {
        this.enableClueExtraUrl = i;
    }

    public final void setEnableClueMsgTransfer(Boolean bool) {
        this.enableClueMsgTransfer = bool;
    }

    public final void setEnableComponentShowAdvance(Boolean bool) {
        this.enableComponentShowAdvance = bool;
    }

    public final void setEnterpriseExtra(String str) {
        this.enterpriseExtra = str;
    }

    public final void setFeedbackUrl(String str) {
        this.feedbackUrl = str;
    }

    public final void setFilterWordsRepeatDetails(List<? extends AdFeedbackTag> list) {
        this.filterWordsRepeatDetails = list;
    }

    public final void setFilterWordsType(Integer num) {
        this.filterWordsType = num;
    }

    public final void setImOpenUrl(String str) {
        this.imOpenUrl = str;
    }

    public final void setLiveRoomInfo(Object obj) {
        this.liveRoomInfo = obj;
    }

    public final void setProductInfos(Object obj) {
        this.productInfos = obj;
    }

    public final void setQcpxApplyData(QCPXApplyData qCPXApplyData) {
        this.qcpxApplyData = qCPXApplyData;
    }

    public final void setQponInfos(Object obj) {
        this.qponInfos = obj;
    }

    public final void setRawAdInfo(RawAdDataAdInfo rawAdDataAdInfo) {
        this.rawAdInfo = rawAdDataAdInfo;
    }

    public final void setRealAuthor(boolean z) {
        this.isRealAuthor = z;
    }

    public final void setShopInfo(Object obj) {
        this.shopInfo = obj;
    }

    public final void setShowAdLabel(Boolean bool) {
        this.showAdLabel = bool;
    }

    public final void setShowGuaranteeLabel(Boolean bool) {
        this.showGuaranteeLabel = bool;
    }

    public final void setSoftAdAvatarSchema(String str) {
        this.softAdAvatarSchema = str;
    }

    public final void setSoftAdEcomAvatarSchema(String str) {
        this.softAdEcomAvatarSchema = str;
    }

    public final void setSoftAdReportClickTrack(Boolean bool) {
        this.softAdReportClickTrack = bool;
    }

    public final void setTetrisThirdSiteAutofill(int i) {
        this.tetrisThirdSiteAutofill = i;
    }

    public final void setVideoInfo(Object obj) {
        this.videoInfo = obj;
    }

    public AwemeAdData(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        super(parcel);
        Boolean bool = Boolean.FALSE;
        this.softAdReportClickTrack = bool;
        this.enableClueMsgTransfer = bool;
        this.enableClue303AutoOpen = bool;
        this.allowTitleClick = parcel.readInt();
        this.doubleColumnFeedbackPanelModel = (DoubleColumnFeedbackPanelModel) parcel.readParcelable(DoubleColumnFeedbackPanelModel.class.getClassLoader());
        this.adConvertCommentModel = (AdConvertCommentModel) parcel.readParcelable(AdConvertCommentModel.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.softAdAddClickEvent = z;
        this.adAvatarLinkTagStyle = parcel.readInt();
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.isHalfScreenLp = z2;
        this.ecomSkuSchema = parcel.readString();
        this.productDetailUrl = parcel.readString();
        this.qponInfos = AutoParcelManager.getInstance().LIZIZ(parcel);
        this.productInfos = AutoParcelManager.getInstance().LIZIZ(parcel);
        this.videoInfo = AutoParcelManager.getInstance().LIZIZ(parcel);
        this.liveRoomInfo = AutoParcelManager.getInstance().LIZIZ(parcel);
        this.shopInfo = AutoParcelManager.getInstance().LIZIZ(parcel);
        this.aggOpenUrl = AutoParcelManager.getInstance().LIZIZ(parcel);
        this.aggregateAbParams = AutoParcelManager.getInstance().LIZIZ(parcel);
        this.imOpenUrl = parcel.readString();
        this.enableClueExtraUrl = parcel.readInt();
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.isRealAuthor = z3;
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.closeTrafficClickEvent = z4;
        if (parcel.readByte() == 0) {
            this.showGuaranteeLabel = null;
        } else {
            if (parcel.readByte() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.showGuaranteeLabel = Boolean.valueOf(z5);
        }
        this.tetrisThirdSiteAutofill = parcel.readInt();
        this.feedbackUrl = parcel.readString();
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.disableSeekBarLongClick = z6;
        if (parcel.readByte() != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.disableSpeedUpLeft = z7;
        this.enterpriseExtra = parcel.readString();
        if (parcel.readByte() == 0) {
            this.showAdLabel = null;
        } else {
            if (parcel.readByte() != 0) {
                z8 = true;
            } else {
                z8 = false;
            }
            this.showAdLabel = Boolean.valueOf(z8);
        }
        if (parcel.readByte() == 0) {
            this.broadcastControlCleanMode = null;
        } else {
            this.broadcastControlCleanMode = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.broadcastControlSpeedUp = null;
        } else {
            this.broadcastControlSpeedUp = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.enableComponentShowAdvance = null;
        } else {
            if (parcel.readByte() != 0) {
                z9 = true;
            } else {
                z9 = false;
            }
            this.enableComponentShowAdvance = Boolean.valueOf(z9);
        }
        if (parcel.readByte() == 0) {
            this.adLabelShowType = null;
        } else {
            this.adLabelShowType = Integer.valueOf(parcel.readInt());
        }
        this.buttonTextAppName = parcel.readString();
        this.softAdAvatarSchema = parcel.readString();
        if (parcel.readByte() == 0) {
            this.softAdReportClickTrack = null;
        } else {
            if (parcel.readByte() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.softAdReportClickTrack = Boolean.valueOf(z10);
        }
        this.softAdEcomAvatarSchema = parcel.readString();
        this.filterWordsRepeatDetails = parcel.createTypedArrayList(AdFeedbackTag.CREATOR);
        if (parcel.readByte() == 0) {
            this.filterWordsType = null;
        } else {
            this.filterWordsType = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.adBlockTime = null;
        } else {
            this.adBlockTime = Integer.valueOf(parcel.readInt());
        }
        this.backgroundBoardInfo = (BackgroundBoardInfo) parcel.readParcelable(BackgroundBoardInfo.class.getClassLoader());
        this.abParams = AutoParcelManager.getInstance().LIZIZ(parcel);
        this.convertSkuSchema = parcel.readString();
        if (parcel.readByte() == 0) {
            this.enableClueMsgTransfer = null;
        } else {
            if (parcel.readByte() != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            this.enableClueMsgTransfer = Boolean.valueOf(z11);
        }
        if (parcel.readByte() == 0) {
            this.enableClue303AutoOpen = null;
        } else {
            this.enableClue303AutoOpen = Boolean.valueOf(parcel.readByte() != 0);
        }
        this.rawAdInfo = (RawAdDataAdInfo) parcel.readParcelable(RawAdDataAdInfo.class.getClassLoader());
        this.qcpxApplyData = (QCPXApplyData) parcel.readParcelable(QCPXApplyData.class.getClassLoader());
    }
}
