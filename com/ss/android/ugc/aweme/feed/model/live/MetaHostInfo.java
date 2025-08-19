package com.ss.android.ugc.aweme.feed.model.live;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class MetaHostInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<MetaHostInfo> CREATOR = new C445510HSg(MetaHostInfo.class);

    @SerializedName("color")
    public String color;

    @SerializedName("icon")
    public LiveImageModel icon;

    @SerializedName("tip")
    public String tip;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.icon, i);
        parcel.writeString(this.tip);
        parcel.writeString(this.color);
    }

    public MetaHostInfo() {
    }

    public final String getColor() {
        return this.color;
    }

    public final LiveImageModel getIcon() {
        return this.icon;
    }

    public final String getTip() {
        return this.tip;
    }

    public final void setColor(String str) {
        this.color = str;
    }

    public final void setIcon(LiveImageModel liveImageModel) {
        this.icon = liveImageModel;
    }

    public final void setTip(String str) {
        this.tip = str;
    }

    public MetaHostInfo(Parcel parcel) {
        this.icon = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.tip = parcel.readString();
        this.color = parcel.readString();
    }
}
