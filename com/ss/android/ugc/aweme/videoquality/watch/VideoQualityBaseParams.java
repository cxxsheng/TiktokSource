package com.ss.android.ugc.aweme.videoquality.watch;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityBaseParams;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class VideoQualityBaseParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<VideoQualityBaseParams> CREATOR = new Parcelable.Creator<VideoQualityBaseParams>() { // from class: X.0zxz
        @Override // android.os.Parcelable.Creator
        public final VideoQualityBaseParams[] newArray(int i) {
            return new VideoQualityBaseParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VideoQualityBaseParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new VideoQualityBaseParams(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt());
        }
    };

    @SerializedName("aweme_type")
    public int awemeType;

    @SerializedName("content_source")
    public String contentSource;

    @SerializedName("content_type")
    public String contentType;

    @SerializedName("creation_id")
    public String creationId;

    @SerializedName("shoot_way")
    public String shootWay;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.creationId);
        dest.writeString(this.shootWay);
        dest.writeString(this.contentSource);
        dest.writeString(this.contentType);
        dest.writeInt(this.awemeType);
    }

    public final int getAwemeType() {
        return this.awemeType;
    }

    public final String getContentSource() {
        return this.contentSource;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final String getCreationId() {
        return this.creationId;
    }

    public final String getShootWay() {
        return this.shootWay;
    }

    public VideoQualityBaseParams() {
        this(null, null, null, null, -1);
    }

    public final void setAwemeType(int i) {
        this.awemeType = i;
    }

    public final void setContentSource(String str) {
        this.contentSource = str;
    }

    public final void setContentType(String str) {
        this.contentType = str;
    }

    public final void setCreationId(String str) {
        this.creationId = str;
    }

    public final void setShootWay(String str) {
        this.shootWay = str;
    }

    public VideoQualityBaseParams(String str, String str2, String str3, String str4, int i) {
        this.creationId = str;
        this.shootWay = str2;
        this.contentSource = str3;
        this.contentType = str4;
        this.awemeType = i;
    }
}
