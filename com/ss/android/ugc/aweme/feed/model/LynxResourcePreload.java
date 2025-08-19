package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public final class LynxResourcePreload implements Serializable, Parcelable {
    public static final Parcelable.Creator<LynxResourcePreload> CREATOR = new C445510HSg(LynxResourcePreload.class);

    @SerializedName("alpha_video_url")
    public final UrlModel alphaVideoUrl;

    @SerializedName("alpha_video_urls")
    public final List<UrlModel> alphaVideoUrls;

    @SerializedName("preload_resource")
    public final List<UrlModel> resourceUrls;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.alphaVideoUrl, i);
        parcel.writeTypedList(this.alphaVideoUrls);
        parcel.writeTypedList(this.resourceUrls);
    }

    public final UrlModel getAlphaVideoUrl() {
        return this.alphaVideoUrl;
    }

    public final List<UrlModel> getAlphaVideoUrls() {
        return this.alphaVideoUrls;
    }

    public final List<UrlModel> getResourceUrls() {
        return this.resourceUrls;
    }

    public LynxResourcePreload() {
        this(null, null, null);
    }

    public LynxResourcePreload(Parcel parcel) {
        this(null, null, null);
        this.alphaVideoUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        Parcelable.Creator<UrlModel> creator = UrlModel.CREATOR;
        this.alphaVideoUrls = parcel.createTypedArrayList(creator);
        this.resourceUrls = parcel.createTypedArrayList(creator);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LynxResourcePreload(UrlModel urlModel, List<? extends UrlModel> list, List<? extends UrlModel> list2) {
        this.alphaVideoUrl = urlModel;
        this.alphaVideoUrls = list;
        this.resourceUrls = list2;
    }
}
