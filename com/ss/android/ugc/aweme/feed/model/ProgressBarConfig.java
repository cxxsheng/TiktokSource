package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ProgressBarConfig implements Parcelable {
    public static final Parcelable.Creator<ProgressBarConfig> CREATOR = new C445510HSg(ProgressBarConfig.class);

    @SerializedName("bg_color")
    public String bgColor;

    @SerializedName("color")
    public String color;

    @SerializedName("tail_image")
    public UrlModel tailImage;

    @SerializedName("thumb_image")
    public UrlModel thumbImage;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProgressBarConfig)) {
            return false;
        }
        ProgressBarConfig progressBarConfig = (ProgressBarConfig) obj;
        return Intrinsics.areEqual(this.color, progressBarConfig.color) && Intrinsics.areEqual(this.bgColor, progressBarConfig.bgColor) && Intrinsics.areEqual(this.thumbImage, progressBarConfig.thumbImage) && Intrinsics.areEqual(this.tailImage, progressBarConfig.tailImage);
    }

    public final int hashCode() {
        String str = this.color;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bgColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlModel urlModel = this.thumbImage;
        int iHashCode3 = (iHashCode2 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        UrlModel urlModel2 = this.tailImage;
        return iHashCode3 + (urlModel2 != null ? urlModel2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProgressBarConfig(color=");
        sb.append(this.color);
        sb.append(", bgColor=");
        sb.append(this.bgColor);
        sb.append(", thumbImage=");
        sb.append(this.thumbImage);
        sb.append(", tailImage=");
        sb.append(this.tailImage);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.color);
        parcel.writeString(this.bgColor);
        parcel.writeParcelable(this.thumbImage, i);
        parcel.writeParcelable(this.tailImage, i);
    }

    public final String LIZ() {
        return this.bgColor;
    }

    public final String LIZIZ() {
        return this.color;
    }

    public final UrlModel LIZJ() {
        return this.tailImage;
    }

    public final UrlModel LIZLLL() {
        return this.thumbImage;
    }

    public ProgressBarConfig() {
        this(null, null, null, null);
    }

    public ProgressBarConfig(Parcel parcel) {
        this(null, null, null, null);
        this.color = parcel.readString();
        this.bgColor = parcel.readString();
        this.thumbImage = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.tailImage = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }

    public ProgressBarConfig(String str, String str2, UrlModel urlModel, UrlModel urlModel2) {
        this.color = str;
        this.bgColor = str2;
        this.thumbImage = urlModel;
        this.tailImage = urlModel2;
    }
}
