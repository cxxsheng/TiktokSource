package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes15.dex */
public final class PoiInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiInfo> CREATOR = new C445510HSg(PoiInfo.class);

    @SerializedName("cover")
    public UrlModel cover;

    @SerializedName("icon_list")
    public List<? extends UrlModel> images;

    @SerializedName("icon_list_light")
    public List<? extends UrlModel> imagesLight;

    @SerializedName("icon_list_list")
    public List<? extends UrlModel> lightImages;

    @SerializedName("poi_description")
    public String poiDesc;

    @SerializedName("poi_name")
    public String poiName;

    @SerializedName("schema")
    public String url;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.poiName);
        parcel.writeString(this.poiDesc);
        parcel.writeString(this.url);
        parcel.writeTypedList(this.images);
        parcel.writeTypedList(this.imagesLight);
        parcel.writeTypedList(this.lightImages);
        parcel.writeParcelable(this.cover, i);
    }

    public PoiInfo() {
    }

    public final UrlModel getCover() {
        return this.cover;
    }

    public final List<UrlModel> getImages() {
        return this.images;
    }

    public final List<UrlModel> getImagesLight() {
        return this.imagesLight;
    }

    public final List<UrlModel> getLightImages() {
        return this.lightImages;
    }

    public final String getPoiDesc() {
        return this.poiDesc;
    }

    public final String getPoiName() {
        return this.poiName;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setCover(UrlModel urlModel) {
        this.cover = urlModel;
    }

    public final void setImages(List<? extends UrlModel> list) {
        this.images = list;
    }

    public final void setImagesLight(List<? extends UrlModel> list) {
        this.imagesLight = list;
    }

    public final void setLightImages(List<? extends UrlModel> list) {
        this.lightImages = list;
    }

    public final void setPoiDesc(String str) {
        this.poiDesc = str;
    }

    public final void setPoiName(String str) {
        this.poiName = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public PoiInfo(Parcel parcel) {
        this.poiName = parcel.readString();
        this.poiDesc = parcel.readString();
        this.url = parcel.readString();
        Parcelable.Creator<UrlModel> creator = UrlModel.CREATOR;
        this.images = parcel.createTypedArrayList(creator);
        this.imagesLight = parcel.createTypedArrayList(creator);
        this.lightImages = parcel.createTypedArrayList(creator);
        this.cover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }
}
