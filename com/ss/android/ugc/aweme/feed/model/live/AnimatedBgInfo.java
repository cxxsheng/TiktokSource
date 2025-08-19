package com.ss.android.ugc.aweme.feed.model.live;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class AnimatedBgInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<AnimatedBgInfo> CREATOR = new C445510HSg(AnimatedBgInfo.class);

    @SerializedName("animatedBg")
    public LiveImageModel animatedBg;

    @SerializedName("fileFormat")
    public String fileFormat;

    @SerializedName("showArea")
    public ThemeShowArea themeShowArea;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.themeShowArea, i);
        parcel.writeParcelable(this.animatedBg, i);
        parcel.writeString(this.fileFormat);
    }

    public AnimatedBgInfo() {
    }

    public final LiveImageModel getAnimatedBg() {
        return this.animatedBg;
    }

    public final String getFileFormat() {
        return this.fileFormat;
    }

    public final ThemeShowArea getThemeShowArea() {
        return this.themeShowArea;
    }

    public final void setAnimatedBg(LiveImageModel liveImageModel) {
        this.animatedBg = liveImageModel;
    }

    public final void setFileFormat(String str) {
        this.fileFormat = str;
    }

    public final void setThemeShowArea(ThemeShowArea themeShowArea) {
        this.themeShowArea = themeShowArea;
    }

    public AnimatedBgInfo(Parcel parcel) {
        this.themeShowArea = (ThemeShowArea) parcel.readParcelable(ThemeShowArea.class.getClassLoader());
        this.animatedBg = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.fileFormat = parcel.readString();
    }
}
