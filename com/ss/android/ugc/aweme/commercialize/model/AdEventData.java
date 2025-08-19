package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class AdEventData implements Serializable, Parcelable {
    public static final Parcelable.Creator<AdEventData> CREATOR = new C445510HSg(AdEventData.class);

    @SerializedName("ad_id")
    public long adId;

    @SerializedName("anchor_id")
    public String anchorId;

    @SerializedName("blind_ad")
    public int blindAd;
    public String carrierSource;

    @SerializedName("cid")
    public String cid;

    @SerializedName("create_channel")
    public int createChannel;

    @SerializedName("creative_id")
    public long creativeId;

    @SerializedName("doc_id")
    public long docId;

    @SerializedName("double_column_button_refer")
    public String doubleColumnButtonRefer;

    @SerializedName("enable_card_strong_style")
    public int enableCardStrongStyle;

    @SerializedName("enter_from")
    public String enterFrom;

    @SerializedName("group_id")
    public String groupId;

    @SerializedName("group_type")
    public int groupType;

    @SerializedName("hardtosoft")
    public String hardtosoft;

    @SerializedName("image_mode")
    public int imageMode;

    @SerializedName("is_aladdin")
    public int isAladdin;

    @SerializedName("list_item_id_backup")
    public String listItemBackup;

    @SerializedName("list_item_id")
    public String listItemId;

    @SerializedName("list_item_id_key")
    public String listItemKey;

    @SerializedName("list_result_type")
    public String listResultType;

    @SerializedName("log_extra")
    public String logExtra;

    @SerializedName("mp_extra")
    public ADEventMPExtra mpExtra;

    @SerializedName("open_schema")
    public String openSchema;
    public String previousPage;

    @SerializedName("product_id")
    public String productId;

    @SerializedName("qpon_info")
    public QponInfo qponInfo;

    @SerializedName("req_id")
    public String reqId;

    @SerializedName("result_source")
    public String resultSource;

    @SerializedName("room_id")
    public String roomId;

    @SerializedName("search_result_id")
    public String searchResultId;
    public String sourceMethod;

    @SerializedName("token_type")
    public String tokenType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.creativeId);
        parcel.writeInt(this.groupType);
        parcel.writeString(this.listResultType);
        parcel.writeString(this.openSchema);
        parcel.writeString(this.enterFrom);
        parcel.writeString(this.logExtra);
        parcel.writeString(this.resultSource);
        parcel.writeString(this.roomId);
        parcel.writeString(this.listItemId);
        parcel.writeString(this.anchorId);
        parcel.writeString(this.groupId);
        parcel.writeLong(this.docId);
        parcel.writeLong(this.adId);
        parcel.writeInt(this.isAladdin);
        parcel.writeString(this.listItemKey);
        parcel.writeString(this.listItemBackup);
        parcel.writeString(this.tokenType);
        parcel.writeString(this.hardtosoft);
        parcel.writeString(this.searchResultId);
        parcel.writeString(this.doubleColumnButtonRefer);
        parcel.writeInt(this.createChannel);
        parcel.writeString(this.sourceMethod);
        parcel.writeString(this.carrierSource);
        parcel.writeString(this.previousPage);
        parcel.writeInt(this.enableCardStrongStyle);
        parcel.writeInt(this.imageMode);
        parcel.writeParcelable(this.mpExtra, i);
        parcel.writeInt(this.blindAd);
        parcel.writeParcelable(this.qponInfo, i);
        parcel.writeString(this.reqId);
        parcel.writeString(this.productId);
        parcel.writeString(this.cid);
    }

    public final long getAdId() {
        return this.adId;
    }

    public final String getAnchorId() {
        return this.anchorId;
    }

    public final int getBlindAd() {
        return this.blindAd;
    }

    public final String getCarrierSource() {
        return this.carrierSource;
    }

    public final String getCid() {
        return this.cid;
    }

    public final int getCreateChannel() {
        return this.createChannel;
    }

    public final long getCreativeId() {
        return this.creativeId;
    }

    public final long getDocId() {
        return this.docId;
    }

    public final String getDoubleColumnButtonRefer() {
        return this.doubleColumnButtonRefer;
    }

    public final int getEnableCardStrongStyle() {
        return this.enableCardStrongStyle;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final int getGroupType() {
        return this.groupType;
    }

    public final String getHardtosoft() {
        return this.hardtosoft;
    }

    public final int getImageMode() {
        return this.imageMode;
    }

    public final String getListItemBackup() {
        return this.listItemBackup;
    }

    public final String getListItemId() {
        return this.listItemId;
    }

    public final String getListItemKey() {
        return this.listItemKey;
    }

    public final String getListResultType() {
        return this.listResultType;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public final ADEventMPExtra getMpExtra() {
        return this.mpExtra;
    }

    public final String getOpenSchema() {
        return this.openSchema;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final QponInfo getQponInfo() {
        return this.qponInfo;
    }

    public final String getReqId() {
        return this.reqId;
    }

    public final String getResultSource() {
        return this.resultSource;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final String getSearchResultId() {
        return this.searchResultId;
    }

    public final String getSourceMethod() {
        return this.sourceMethod;
    }

    public final String getTokenType() {
        return this.tokenType;
    }

    public final int isAladdin() {
        return this.isAladdin;
    }

    public AdEventData() {
        this.listResultType = "";
        this.openSchema = "";
        this.enterFrom = "";
        this.logExtra = "";
        this.resultSource = "";
        this.roomId = "";
        this.listItemId = "";
        this.anchorId = "";
        this.groupId = "";
        this.listItemKey = "";
        this.listItemBackup = "";
        this.tokenType = "";
        this.hardtosoft = "";
        this.searchResultId = "";
        this.reqId = "";
        this.productId = "";
        this.cid = "";
    }

    public final void setAdId(long j) {
        this.adId = j;
    }

    public final void setAladdin(int i) {
        this.isAladdin = i;
    }

    public final void setAnchorId(String str) {
        this.anchorId = str;
    }

    public final void setBlindAd(int i) {
        this.blindAd = i;
    }

    public final void setCarrierSource(String str) {
        this.carrierSource = str;
    }

    public final void setCid(String str) {
        this.cid = str;
    }

    public final void setCreateChannel(int i) {
        this.createChannel = i;
    }

    public final void setCreativeId(long j) {
        this.creativeId = j;
    }

    public final void setDocId(long j) {
        this.docId = j;
    }

    public final void setDoubleColumnButtonRefer(String str) {
        this.doubleColumnButtonRefer = str;
    }

    public final void setEnableCardStrongStyle(int i) {
        this.enableCardStrongStyle = i;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setGroupId(String str) {
        this.groupId = str;
    }

    public final void setGroupType(int i) {
        this.groupType = i;
    }

    public final void setHardtosoft(String str) {
        this.hardtosoft = str;
    }

    public final void setImageMode(int i) {
        this.imageMode = i;
    }

    public final void setListItemBackup(String str) {
        this.listItemBackup = str;
    }

    public final void setListItemId(String str) {
        this.listItemId = str;
    }

    public final void setListItemKey(String str) {
        this.listItemKey = str;
    }

    public final void setListResultType(String str) {
        this.listResultType = str;
    }

    public final void setLogExtra(String str) {
        this.logExtra = str;
    }

    public final void setMpExtra(ADEventMPExtra aDEventMPExtra) {
        this.mpExtra = aDEventMPExtra;
    }

    public final void setOpenSchema(String str) {
        this.openSchema = str;
    }

    public final void setPreviousPage(String str) {
        this.previousPage = str;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }

    public final void setQponInfo(QponInfo qponInfo) {
        this.qponInfo = qponInfo;
    }

    public final void setReqId(String str) {
        this.reqId = str;
    }

    public final void setResultSource(String str) {
        this.resultSource = str;
    }

    public final void setRoomId(String str) {
        this.roomId = str;
    }

    public final void setSearchResultId(String str) {
        this.searchResultId = str;
    }

    public final void setSourceMethod(String str) {
        this.sourceMethod = str;
    }

    public final void setTokenType(String str) {
        this.tokenType = str;
    }

    public AdEventData(Parcel parcel) {
        this.listResultType = "";
        this.openSchema = "";
        this.enterFrom = "";
        this.logExtra = "";
        this.resultSource = "";
        this.roomId = "";
        this.listItemId = "";
        this.anchorId = "";
        this.groupId = "";
        this.listItemKey = "";
        this.listItemBackup = "";
        this.tokenType = "";
        this.hardtosoft = "";
        this.searchResultId = "";
        this.reqId = "";
        this.productId = "";
        this.cid = "";
        this.creativeId = parcel.readLong();
        this.groupType = parcel.readInt();
        this.listResultType = parcel.readString();
        this.openSchema = parcel.readString();
        this.enterFrom = parcel.readString();
        this.logExtra = parcel.readString();
        this.resultSource = parcel.readString();
        this.roomId = parcel.readString();
        this.listItemId = parcel.readString();
        this.anchorId = parcel.readString();
        this.groupId = parcel.readString();
        this.docId = parcel.readLong();
        this.adId = parcel.readLong();
        this.isAladdin = parcel.readInt();
        this.listItemKey = parcel.readString();
        this.listItemBackup = parcel.readString();
        this.tokenType = parcel.readString();
        this.hardtosoft = parcel.readString();
        this.searchResultId = parcel.readString();
        this.doubleColumnButtonRefer = parcel.readString();
        this.createChannel = parcel.readInt();
        this.sourceMethod = parcel.readString();
        this.carrierSource = parcel.readString();
        this.previousPage = parcel.readString();
        this.enableCardStrongStyle = parcel.readInt();
        this.imageMode = parcel.readInt();
        this.mpExtra = (ADEventMPExtra) parcel.readParcelable(ADEventMPExtra.class.getClassLoader());
        this.blindAd = parcel.readInt();
        this.qponInfo = (QponInfo) parcel.readParcelable(QponInfo.class.getClassLoader());
        this.reqId = parcel.readString();
        this.productId = parcel.readString();
        this.cid = parcel.readString();
    }
}
