package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class CoverLabelModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<CoverLabelModel> CREATOR = new C445510HSg(CoverLabelModel.class);

    @SerializedName("label_type")
    public int labelType;

    @SerializedName("text")
    public String text;

    @SerializedName("url")
    public UrlModel urlModels;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.labelType);
        parcel.writeParcelable(this.urlModels, i);
        parcel.writeString(this.text);
    }

    public CoverLabelModel() {
    }

    public String getLabelText() {
        return this.text;
    }

    public int getLabelType() {
        return this.labelType;
    }

    public UrlModel getUrlModels() {
        return this.urlModels;
    }

    public void setLabelText(String str) {
        this.text = str;
    }

    public void setLabelType(int i) {
        this.labelType = i;
    }

    public void setUrlModels(UrlModel urlModel) {
        this.urlModels = urlModel;
    }

    public CoverLabelModel(Parcel parcel) {
        this.labelType = parcel.readInt();
        this.urlModels = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.text = parcel.readString();
    }

    public CoverLabelModel(UrlModel urlModel, int i, String str) {
        this.urlModels = urlModel;
        this.labelType = i;
        this.text = str;
    }
}
