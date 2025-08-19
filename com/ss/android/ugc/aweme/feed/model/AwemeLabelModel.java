package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class AwemeLabelModel implements Serializable, Parcelable {

    @SerializedName("label_type")
    public int labelType;

    @SerializedName("label_url")
    public UrlModel urlModels;
    public static final Parcelable.Creator<AwemeLabelModel> CREATOR = new C445510HSg(AwemeLabelModel.class);
    public static final ProtoAdapter<AwemeLabelModel> ADAPTER = new ProtobufAwemeLabelStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.urlModels, i);
        parcel.writeInt(this.labelType);
    }

    public AwemeLabelModel() {
    }

    public int getLabelType() {
        return this.labelType;
    }

    public UrlModel getUrlModels() {
        return this.urlModels;
    }

    public void setLabelType(int i) {
        this.labelType = i;
    }

    public void setUrlModels(UrlModel urlModel) {
        this.urlModels = urlModel;
    }

    public AwemeLabelModel(Parcel parcel) {
        this.urlModels = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.labelType = parcel.readInt();
    }

    public AwemeLabelModel(UrlModel urlModel, int i) {
        this.urlModels = urlModel;
        this.labelType = i;
    }
}
