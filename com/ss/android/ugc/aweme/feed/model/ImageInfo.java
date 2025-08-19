package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class ImageInfo implements Serializable, Parcelable {

    @SerializedName("height")
    public int height;

    @SerializedName("label_large")
    public UrlModel labelLarge;

    @SerializedName("label_thumb")
    public UrlModel labelThumb;

    @SerializedName("width")
    public int width;
    public static final Parcelable.Creator<ImageInfo> CREATOR = new C445510HSg(ImageInfo.class);
    public static final ProtoAdapter<ImageInfo> ADAPTER = new ProtobufImageInfoStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.height);
        parcel.writeInt(this.width);
        parcel.writeParcelable(this.labelLarge, i);
        parcel.writeParcelable(this.labelThumb, i);
    }

    public ImageInfo() {
    }

    public int getHeight() {
        return this.height;
    }

    public UrlModel getLabelLarge() {
        return this.labelLarge;
    }

    public UrlModel getLabelThumb() {
        return this.labelThumb;
    }

    public int getWidth() {
        return this.width;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setLabelLarge(UrlModel urlModel) {
        this.labelLarge = urlModel;
    }

    public void setLabelThumb(UrlModel urlModel) {
        this.labelThumb = urlModel;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public ImageInfo(Parcel parcel) {
        this.height = parcel.readInt();
        this.width = parcel.readInt();
        this.labelLarge = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.labelThumb = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }
}
