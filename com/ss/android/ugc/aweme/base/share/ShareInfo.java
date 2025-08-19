package com.ss.android.ugc.aweme.base.share;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.utils.JsonToStringAdapter;
import java.io.Serializable;

/* loaded from: classes38.dex */
public class ShareInfo implements Serializable, Parcelable {

    @SerializedName("bool_persist")
    public int boolPersist;

    @SerializedName("enable_qr_code_share_lynx")
    public boolean enableQRCodeShareLynx;

    @SerializedName("manage_goods_url")
    public String goodsManagerUrl;

    @SerializedName("goods_rec_url")
    public String goodsRecUrl;

    @SerializedName("share_image_url")
    public UrlModel imageUrls;

    @SerializedName("life_share_ext")
    public String lifeShareExt;

    @SerializedName("qr_code_share_info")
    @JsonAdapter(JsonToStringAdapter.class)
    public String qrCodeShareInfo;

    @SerializedName("share_qrcode_url")
    public UrlModel qrCodeUrls;

    @SerializedName("share_business_ext")
    @JsonAdapter(JsonToStringAdapter.class)
    public String shareBusinessExt;

    @SerializedName("share_channel_config")
    public String shareChannelConfig;

    @SerializedName("share_desc")
    public String shareDesc;

    @SerializedName("share_desc_info")
    public String shareDescInfo;

    @SerializedName("share_link_desc")
    public String shareLinkDesc;

    @SerializedName("share_quote")
    public String shareQuote;

    @SerializedName("share_shorten_belong")
    public String shareShortenBelong;

    @SerializedName("share_signature_desc")
    public String shareSignatureDesc;

    @SerializedName("share_signature_url")
    public String shareSignatureUrl;

    @SerializedName("share_title")
    public String shareTitle;

    @SerializedName("share_title_myself")
    public String shareTitleMyself;

    @SerializedName("share_title_other")
    public String shareTitleOther;

    @SerializedName("share_toutiao_desc")
    public String shareToutiaoDesc;

    @SerializedName("share_url")
    public String shareUrl;

    @SerializedName("share_weibo_desc")
    public String shareWeiboDesc;

    @SerializedName("whatsapp_desc")
    public String whatsappShareDesc;
    public static final Parcelable.Creator<ShareInfo> CREATOR = new C445510HSg(ShareInfo.class);
    public static final ProtoAdapter<ShareInfo> ADAPTER = new ProtobufShareStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.shareUrl);
        parcel.writeString(this.shareWeiboDesc);
        parcel.writeString(this.shareTitle);
        parcel.writeString(this.shareDesc);
        parcel.writeString(this.shareLinkDesc);
        parcel.writeParcelable(this.imageUrls, i);
        parcel.writeParcelable(this.qrCodeUrls, i);
        parcel.writeString(this.shareSignatureDesc);
        parcel.writeString(this.shareSignatureUrl);
        parcel.writeString(this.shareQuote);
        parcel.writeString(this.goodsRecUrl);
        parcel.writeString(this.goodsManagerUrl);
        parcel.writeInt(this.boolPersist);
        parcel.writeString(this.shareTitleMyself);
        parcel.writeString(this.shareTitleOther);
        parcel.writeString(this.shareToutiaoDesc);
        parcel.writeString(this.whatsappShareDesc);
        parcel.writeString(this.lifeShareExt);
        parcel.writeByte(this.enableQRCodeShareLynx ? (byte) 1 : (byte) 0);
        parcel.writeString(this.qrCodeShareInfo);
        parcel.writeString(this.shareBusinessExt);
        parcel.writeString(this.shareDescInfo);
        parcel.writeString(this.shareShortenBelong);
        parcel.writeString(this.shareChannelConfig);
    }

    public ShareInfo() {
    }

    public int getBoolPersist() {
        return this.boolPersist;
    }

    public String getGoodsManagerUrl() {
        return this.goodsManagerUrl;
    }

    public String getGoodsRecUrl() {
        return this.goodsRecUrl;
    }

    public UrlModel getImageUrls() {
        return this.imageUrls;
    }

    public String getLifeShareExt() {
        return this.lifeShareExt;
    }

    public String getQrCodeShareInfo() {
        return this.qrCodeShareInfo;
    }

    public UrlModel getQrCodeUrls() {
        return this.qrCodeUrls;
    }

    public String getShareBusinessExt() {
        return this.shareBusinessExt;
    }

    public String getShareChannelConfig() {
        return this.shareChannelConfig;
    }

    public String getShareDesc() {
        return this.shareDesc;
    }

    public String getShareLinkDesc() {
        return this.shareLinkDesc;
    }

    public String getShareQuote() {
        return this.shareQuote;
    }

    public String getShareSignatureDesc() {
        return this.shareSignatureDesc;
    }

    public String getShareSignatureUrl() {
        return this.shareSignatureUrl;
    }

    public String getShareTitle() {
        return this.shareTitle;
    }

    public String getShareTitleMyself() {
        return this.shareTitleMyself;
    }

    public String getShareTitleOther() {
        return this.shareTitleOther;
    }

    public String getShareToutiaoDesc() {
        return this.shareToutiaoDesc;
    }

    public String getShareUrl() {
        return this.shareUrl;
    }

    public String getShareWeiboDesc() {
        return this.shareWeiboDesc;
    }

    public String getWhatsappShareDesc() {
        return this.whatsappShareDesc;
    }

    public String getbelong() {
        return this.shareShortenBelong;
    }

    public boolean isEnableQRCodeShareLynx() {
        return this.enableQRCodeShareLynx;
    }

    public void setBoolPersist(int i) {
        this.boolPersist = i;
    }

    public void setEnableQRCodeShareLynx(boolean z) {
        this.enableQRCodeShareLynx = z;
    }

    public void setGoodsManagerUrl(String str) {
        this.goodsManagerUrl = str;
    }

    public void setGoodsRecUrl(String str) {
        this.goodsRecUrl = str;
    }

    public void setImageUrls(UrlModel urlModel) {
        this.imageUrls = urlModel;
    }

    public void setLifeShareExt(String str) {
        this.lifeShareExt = str;
    }

    public void setQrCodeShareInfo(String str) {
        this.qrCodeShareInfo = str;
    }

    public void setQrCodeUrls(UrlModel urlModel) {
        this.qrCodeUrls = urlModel;
    }

    public void setShareBusinessExt(String str) {
        this.shareBusinessExt = str;
    }

    public void setShareDesc(String str) {
        this.shareDesc = str;
    }

    public void setShareLinkDesc(String str) {
        this.shareLinkDesc = str;
    }

    public void setShareQuote(String str) {
        this.shareQuote = str;
    }

    public void setShareSignatureDesc(String str) {
        this.shareSignatureDesc = str;
    }

    public void setShareSignatureUrl(String str) {
        this.shareSignatureUrl = str;
    }

    public void setShareTitle(String str) {
        this.shareTitle = str;
    }

    public void setShareTitleOther(String str) {
        this.shareTitleOther = str;
    }

    public void setShareToutiaoDesc(String str) {
        this.shareToutiaoDesc = str;
    }

    public void setShareUrl(String str) {
        this.shareUrl = str;
    }

    public void setShareWeiboDesc(String str) {
        this.shareWeiboDesc = str;
    }

    public void setWhatsappShareDesc(String str) {
        this.whatsappShareDesc = str;
    }

    public void setShareTitleMyself(String str) {
        this.shareTitleMyself = this.shareTitleMyself;
    }

    public ShareInfo(Parcel parcel) {
        boolean z;
        this.shareUrl = parcel.readString();
        this.shareWeiboDesc = parcel.readString();
        this.shareTitle = parcel.readString();
        this.shareDesc = parcel.readString();
        this.shareLinkDesc = parcel.readString();
        this.imageUrls = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.qrCodeUrls = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.shareSignatureDesc = parcel.readString();
        this.shareSignatureUrl = parcel.readString();
        this.shareQuote = parcel.readString();
        this.goodsRecUrl = parcel.readString();
        this.goodsManagerUrl = parcel.readString();
        this.boolPersist = parcel.readInt();
        this.shareTitleMyself = parcel.readString();
        this.shareTitleOther = parcel.readString();
        this.shareToutiaoDesc = parcel.readString();
        this.whatsappShareDesc = parcel.readString();
        this.lifeShareExt = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.enableQRCodeShareLynx = z;
        this.qrCodeShareInfo = parcel.readString();
        this.shareBusinessExt = parcel.readString();
        this.shareDescInfo = parcel.readString();
        this.shareShortenBelong = parcel.readString();
        this.shareChannelConfig = parcel.readString();
    }
}
