package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes33.dex */
public class CategoryCoverStruct implements Serializable, Parcelable {
    public static final long serialVersionUID = 1;

    @SerializedName("aweme_id")
    public String awemeId;

    @SerializedName("cover")
    public UrlModel cover;

    @SerializedName("dynamic_cover")
    public UrlModel dynamicCover;
    public static final Parcelable.Creator<CategoryCoverStruct> CREATOR = new C445510HSg(CategoryCoverStruct.class);
    public static final ProtoAdapter<CategoryCoverStruct> ADAPTER = new ProtobufCategoryCoverStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.awemeId);
        parcel.writeParcelable(this.cover, i);
        parcel.writeParcelable(this.dynamicCover, i);
    }

    public CategoryCoverStruct() {
    }

    public String getAwemeId() {
        return this.awemeId;
    }

    public UrlModel getCover() {
        return this.cover;
    }

    public UrlModel getDynamicCover() {
        return this.dynamicCover;
    }

    public void setAwemeId(String str) {
        this.awemeId = str;
    }

    public void setCover(UrlModel urlModel) {
        this.cover = urlModel;
    }

    public void setDynamicCover(UrlModel urlModel) {
        this.dynamicCover = urlModel;
    }

    public CategoryCoverStruct(Parcel parcel) {
        this.awemeId = parcel.readString();
        this.cover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.dynamicCover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }
}
