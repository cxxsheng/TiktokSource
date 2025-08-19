package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class Brand3dModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<Brand3dModel> CREATOR = new C445510HSg(Brand3dModel.class);

    @SerializedName("alphavideo")
    public UrlModel alphavideo;

    @SerializedName("preload_time")
    public long preloadTime;

    @SerializedName("show_baseline")
    public int showBaseline;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.showBaseline);
        parcel.writeLong(this.preloadTime);
        parcel.writeParcelable(this.alphavideo, i);
    }

    public Brand3dModel() {
    }

    public final UrlModel getAlphavideo() {
        return this.alphavideo;
    }

    public final long getPreloadTime() {
        return this.preloadTime;
    }

    public final int getShowBaseline() {
        return this.showBaseline;
    }

    public final void setAlphavideo(UrlModel urlModel) {
        this.alphavideo = urlModel;
    }

    public final void setPreloadTime(long j) {
        this.preloadTime = j;
    }

    public final void setShowBaseline(int i) {
        this.showBaseline = i;
    }

    public Brand3dModel(Parcel parcel) {
        this.showBaseline = parcel.readInt();
        this.preloadTime = parcel.readLong();
        this.alphavideo = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }
}
