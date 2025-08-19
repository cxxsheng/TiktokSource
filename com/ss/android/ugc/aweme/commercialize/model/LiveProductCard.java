package com.ss.android.ugc.aweme.commercialize.model;

import X.C0YNZ;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.AwemeTextLabelModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class LiveProductCard implements Serializable, Parcelable {
    public static final Parcelable.Creator<LiveProductCard> CREATOR = new C445510HSg(LiveProductCard.class);
    public static final C0YNZ Companion = new Object() { // from class: X.0YNZ
    };

    @SerializedName("ad_label")
    public final AwemeTextLabelModel adLabel;

    @SerializedName("anchor_id")
    public final String anchorId;

    @SerializedName("button_background_color")
    public final String buttonBackgroundColor;

    @SerializedName("button_text")
    public final String buttonText;

    @SerializedName("color_text")
    public final String colorText;

    @SerializedName("image_desc")
    public final String imageDesc;

    @SerializedName("image_url_list")
    public final UrlModel imageUrlList;

    @SerializedName("jump_type")
    public final Integer jumpType;

    @SerializedName("light_button_background_color")
    public final String lightButtonBackgroundColor;

    @SerializedName("price_desc")
    public final String priceDesc;

    @SerializedName("product_id")
    public final String productId;

    @SerializedName("room_id")
    public final String roomId;

    @SerializedName("sell_num_desc")
    public final String sellNumDesc;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("white_color_text")
    public final String whiteColorText;

    public final LiveProductCard copy(String str, String str2, String str3, String str4, String str5, String str6, UrlModel urlModel, String str7, String str8, AwemeTextLabelModel awemeTextLabelModel, String str9, String str10, String str11, Integer num, String str12) {
        return new LiveProductCard(str, str2, str3, str4, str5, str6, urlModel, str7, str8, awemeTextLabelModel, str9, str10, str11, num, str12);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveProductCard)) {
            return false;
        }
        LiveProductCard liveProductCard = (LiveProductCard) obj;
        return Intrinsics.areEqual(this.buttonText, liveProductCard.buttonText) && Intrinsics.areEqual(this.buttonBackgroundColor, liveProductCard.buttonBackgroundColor) && Intrinsics.areEqual(this.lightButtonBackgroundColor, liveProductCard.lightButtonBackgroundColor) && Intrinsics.areEqual(this.whiteColorText, liveProductCard.whiteColorText) && Intrinsics.areEqual(this.colorText, liveProductCard.colorText) && Intrinsics.areEqual(this.title, liveProductCard.title) && Intrinsics.areEqual(this.imageUrlList, liveProductCard.imageUrlList) && Intrinsics.areEqual(this.priceDesc, liveProductCard.priceDesc) && Intrinsics.areEqual(this.sellNumDesc, liveProductCard.sellNumDesc) && Intrinsics.areEqual(this.adLabel, liveProductCard.adLabel) && Intrinsics.areEqual(this.roomId, liveProductCard.roomId) && Intrinsics.areEqual(this.anchorId, liveProductCard.anchorId) && Intrinsics.areEqual(this.productId, liveProductCard.productId) && Intrinsics.areEqual(this.jumpType, liveProductCard.jumpType) && Intrinsics.areEqual(this.imageDesc, liveProductCard.imageDesc);
    }

    public int hashCode() {
        String str = this.buttonText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.buttonBackgroundColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lightButtonBackgroundColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.whiteColorText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.colorText;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.title;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        UrlModel urlModel = this.imageUrlList;
        int iHashCode7 = (iHashCode6 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str7 = this.priceDesc;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.sellNumDesc;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        AwemeTextLabelModel awemeTextLabelModel = this.adLabel;
        int iHashCode10 = (iHashCode9 + (awemeTextLabelModel == null ? 0 : awemeTextLabelModel.hashCode())) * 31;
        String str9 = this.roomId;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.anchorId;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.productId;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Integer num = this.jumpType;
        int iHashCode14 = (iHashCode13 + (num == null ? 0 : num.hashCode())) * 31;
        String str12 = this.imageDesc;
        return iHashCode14 + (str12 != null ? str12.hashCode() : 0);
    }

    public String toString() {
        return "LiveProductCard(buttonText=" + this.buttonText + ", buttonBackgroundColor=" + this.buttonBackgroundColor + ", lightButtonBackgroundColor=" + this.lightButtonBackgroundColor + ", whiteColorText=" + this.whiteColorText + ", colorText=" + this.colorText + ", title=" + this.title + ", imageUrlList=" + this.imageUrlList + ", priceDesc=" + this.priceDesc + ", sellNumDesc=" + this.sellNumDesc + ", adLabel=" + this.adLabel + ", roomId=" + this.roomId + ", anchorId=" + this.anchorId + ", productId=" + this.productId + ", jumpType=" + this.jumpType + ", imageDesc=" + this.imageDesc + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.buttonText);
        parcel.writeString(this.buttonBackgroundColor);
        parcel.writeString(this.lightButtonBackgroundColor);
        parcel.writeString(this.whiteColorText);
        parcel.writeString(this.colorText);
        parcel.writeString(this.title);
        parcel.writeParcelable(this.imageUrlList, i);
        parcel.writeString(this.priceDesc);
        parcel.writeString(this.sellNumDesc);
        parcel.writeParcelable(this.adLabel, i);
        parcel.writeString(this.roomId);
        parcel.writeString(this.anchorId);
        parcel.writeString(this.productId);
        if (this.jumpType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.jumpType.intValue());
        }
        parcel.writeString(this.imageDesc);
    }

    public final AwemeTextLabelModel getAdLabel() {
        return this.adLabel;
    }

    public final String getAnchorId() {
        return this.anchorId;
    }

    public final String getButtonBackgroundColor() {
        return this.buttonBackgroundColor;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getColorText() {
        return this.colorText;
    }

    public final String getImageDesc() {
        return this.imageDesc;
    }

    public final UrlModel getImageUrlList() {
        return this.imageUrlList;
    }

    public final Integer getJumpType() {
        return this.jumpType;
    }

    public final String getLightButtonBackgroundColor() {
        return this.lightButtonBackgroundColor;
    }

    public final String getPriceDesc() {
        return this.priceDesc;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final String getSellNumDesc() {
        return this.sellNumDesc;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getWhiteColorText() {
        return this.whiteColorText;
    }

    public LiveProductCard() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public LiveProductCard(Parcel parcel) {
        Integer numValueOf;
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        this.buttonText = parcel.readString();
        this.buttonBackgroundColor = parcel.readString();
        this.lightButtonBackgroundColor = parcel.readString();
        this.whiteColorText = parcel.readString();
        this.colorText = parcel.readString();
        this.title = parcel.readString();
        this.imageUrlList = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.priceDesc = parcel.readString();
        this.sellNumDesc = parcel.readString();
        this.adLabel = (AwemeTextLabelModel) parcel.readParcelable(AwemeTextLabelModel.class.getClassLoader());
        this.roomId = parcel.readString();
        this.anchorId = parcel.readString();
        this.productId = parcel.readString();
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.jumpType = numValueOf;
        this.imageDesc = parcel.readString();
    }

    public LiveProductCard(String str, String str2, String str3, String str4, String str5, String str6, UrlModel urlModel, String str7, String str8, AwemeTextLabelModel awemeTextLabelModel, String str9, String str10, String str11, Integer num, String str12) {
        this.buttonText = str;
        this.buttonBackgroundColor = str2;
        this.lightButtonBackgroundColor = str3;
        this.whiteColorText = str4;
        this.colorText = str5;
        this.title = str6;
        this.imageUrlList = urlModel;
        this.priceDesc = str7;
        this.sellNumDesc = str8;
        this.adLabel = awemeTextLabelModel;
        this.roomId = str9;
        this.anchorId = str10;
        this.productId = str11;
        this.jumpType = num;
        this.imageDesc = str12;
    }
}
