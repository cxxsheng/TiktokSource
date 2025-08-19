package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.AwemeTextLabelModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes15.dex */
public final class AdSearchOutflowStyleInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<AdSearchOutflowStyleInfo> CREATOR = new C445510HSg(AdSearchOutflowStyleInfo.class);

    @SerializedName("ad_label")
    public final AwemeTextLabelModel adLabel;

    @SerializedName("button_icon")
    public UrlModel buttonIcon;

    @SerializedName("button_text")
    public String buttonText;

    @SerializedName("clicked_button_text")
    public String clickedButtonText;

    @SerializedName("desc")
    public String desc;

    @SerializedName("live_product_card")
    public LiveProductCard liveProductCard;

    @SerializedName("live_product_cards")
    public List<LiveProductCard> liveProductCards;

    @SerializedName("product_infos")
    public List<AdSearchProductInfo> productInfos;

    @SerializedName("source")
    public String source;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("video_cut_type")
    public Integer videoCutType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.buttonIcon, i);
        parcel.writeString(this.title);
        parcel.writeString(this.source);
        parcel.writeString(this.desc);
        parcel.writeString(this.buttonText);
        parcel.writeString(this.clickedButtonText);
        parcel.writeTypedList(this.productInfos);
        if (this.videoCutType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.videoCutType.intValue());
        }
        parcel.writeParcelable(this.liveProductCard, i);
        parcel.writeParcelable(this.adLabel, i);
        parcel.writeTypedList(this.liveProductCards);
    }

    public final AwemeTextLabelModel getAdLabel() {
        return this.adLabel;
    }

    public final UrlModel getButtonIcon() {
        return this.buttonIcon;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getClickedButtonText() {
        return this.clickedButtonText;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final LiveProductCard getLiveProductCard() {
        return this.liveProductCard;
    }

    public final List<LiveProductCard> getLiveProductCards() {
        return this.liveProductCards;
    }

    public final List<AdSearchProductInfo> getProductInfos() {
        return this.productInfos;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getVideoCutType() {
        return this.videoCutType;
    }

    public AdSearchOutflowStyleInfo() {
        this.videoCutType = 0;
    }

    public final void setButtonIcon(UrlModel urlModel) {
        this.buttonIcon = urlModel;
    }

    public final void setButtonText(String str) {
        this.buttonText = str;
    }

    public final void setClickedButtonText(String str) {
        this.clickedButtonText = str;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setLiveProductCard(LiveProductCard liveProductCard) {
        this.liveProductCard = liveProductCard;
    }

    public final void setLiveProductCards(List<LiveProductCard> list) {
        this.liveProductCards = list;
    }

    public final void setProductInfos(List<AdSearchProductInfo> list) {
        this.productInfos = list;
    }

    public final void setSource(String str) {
        this.source = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setVideoCutType(Integer num) {
        this.videoCutType = num;
    }

    public AdSearchOutflowStyleInfo(Parcel parcel) {
        Integer numValueOf;
        this.videoCutType = 0;
        this.buttonIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.title = parcel.readString();
        this.source = parcel.readString();
        this.desc = parcel.readString();
        this.buttonText = parcel.readString();
        this.clickedButtonText = parcel.readString();
        this.productInfos = parcel.createTypedArrayList(AdSearchProductInfo.CREATOR);
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.videoCutType = numValueOf;
        this.liveProductCard = (LiveProductCard) parcel.readParcelable(LiveProductCard.class.getClassLoader());
        this.adLabel = (AwemeTextLabelModel) parcel.readParcelable(AwemeTextLabelModel.class.getClassLoader());
        this.liveProductCards = parcel.createTypedArrayList(LiveProductCard.CREATOR);
    }
}
