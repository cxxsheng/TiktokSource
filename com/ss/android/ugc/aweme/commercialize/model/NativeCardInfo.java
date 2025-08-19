package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes51.dex */
public class NativeCardInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<NativeCardInfo> CREATOR = new C445510HSg(NativeCardInfo.class);

    @SerializedName("feature_lable")
    public String featureLabel;

    @SerializedName("feedback_rate")
    public int feedbackRate;

    @SerializedName("image")
    public UrlModel image;

    @SerializedName("image_url")
    public String imageUrl;

    @SerializedName("origin_price")
    public String originPrice;

    @SerializedName("prompt_text")
    public String service;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
        parcel.writeString(this.imageUrl);
        parcel.writeParcelable(this.image, i);
        parcel.writeString(this.service);
        parcel.writeString(this.featureLabel);
        parcel.writeInt(this.feedbackRate);
        parcel.writeString(this.originPrice);
    }

    public NativeCardInfo() {
        this.feedbackRate = -1;
    }

    public NativeCardInfo(Parcel parcel) {
        this.feedbackRate = -1;
        this.title = parcel.readString();
        this.imageUrl = parcel.readString();
        this.image = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.service = parcel.readString();
        this.featureLabel = parcel.readString();
        this.feedbackRate = parcel.readInt();
        this.originPrice = parcel.readString();
    }
}
