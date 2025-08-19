package com.ss.android.ugc.aweme.music.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class MusicDecorateTagStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<MusicDecorateTagStruct> CREATOR = new C445510HSg(MusicDecorateTagStruct.class);

    @SerializedName("clip_tag_type")
    public int clipTagType;

    @SerializedName("dark_mode_tag_image_url")
    public UrlModel darkModeTagImageUrl;

    @SerializedName("tag_image_url")
    public UrlModel tagImageUrl;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.clipTagType);
        parcel.writeParcelable(this.tagImageUrl, i);
        parcel.writeParcelable(this.darkModeTagImageUrl, i);
    }

    public MusicDecorateTagStruct() {
    }

    public final int getClipTagType() {
        return this.clipTagType;
    }

    public final UrlModel getDarkModeTagImageUrl() {
        return this.darkModeTagImageUrl;
    }

    public final UrlModel getTagImageUrl() {
        return this.tagImageUrl;
    }

    public final void setClipTagType(int i) {
        this.clipTagType = i;
    }

    public final void setDarkModeTagImageUrl(UrlModel urlModel) {
        this.darkModeTagImageUrl = urlModel;
    }

    public final void setTagImageUrl(UrlModel urlModel) {
        this.tagImageUrl = urlModel;
    }

    public MusicDecorateTagStruct(Parcel parcel) {
        this.clipTagType = parcel.readInt();
        this.tagImageUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.darkModeTagImageUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }
}
