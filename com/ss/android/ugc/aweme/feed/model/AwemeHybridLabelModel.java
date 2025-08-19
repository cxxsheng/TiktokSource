package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class AwemeHybridLabelModel implements Serializable, Parcelable {

    @SerializedName("background_color")
    public String backgroundColor;

    @SerializedName("image")
    public UrlModel imageUrl;

    @SerializedName("ref_url")
    public String refUrl;

    @SerializedName("text")
    public String text;

    @SerializedName("text_color")
    public String textColor;
    public static final Parcelable.Creator<AwemeHybridLabelModel> CREATOR = new C445510HSg(AwemeHybridLabelModel.class);
    public static final ProtoAdapter<AwemeHybridLabelModel> ADAPTER = new ProtobufHybridLabelStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.backgroundColor);
        parcel.writeString(this.text);
        parcel.writeString(this.textColor);
        parcel.writeParcelable(this.imageUrl, i);
        parcel.writeString(this.refUrl);
    }

    public AwemeHybridLabelModel() {
    }

    public String getBackgroundColor() {
        return this.backgroundColor;
    }

    public UrlModel getImageUrl() {
        return this.imageUrl;
    }

    public String getRefUrl() {
        return this.refUrl;
    }

    public String getText() {
        return this.text;
    }

    public String getTextColor() {
        return this.textColor;
    }

    public void setBackgroundColor(String str) {
        this.backgroundColor = str;
    }

    public void setImageUrl(UrlModel urlModel) {
        this.imageUrl = urlModel;
    }

    public void setRefUrl(String str) {
        this.refUrl = str;
    }

    public void setText(String str) {
        this.text = str;
    }

    public void setTextColor(String str) {
        this.textColor = str;
    }

    public AwemeHybridLabelModel(Parcel parcel) {
        this.backgroundColor = parcel.readString();
        this.text = parcel.readString();
        this.textColor = parcel.readString();
        this.imageUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.refUrl = parcel.readString();
    }
}
