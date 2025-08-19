package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import java.io.Serializable;

/* loaded from: classes22.dex */
public final class Commerce3DVideo implements Serializable, Parcelable {
    public static final Parcelable.Creator<Commerce3DVideo> CREATOR = new C445510HSg(Commerce3DVideo.class);

    @SerializedName("background_video")
    public final VideoUrlModel backgroundVideo;
    public String cid;

    @SerializedName("compliance_data")
    public final String complianceData;

    @SerializedName("cover_img")
    public final UrlModel coverImg;

    @SerializedName("foreground_anim")
    public final UrlModel foregroundAnim;

    @SerializedName("gesture_type")
    public final int gestureType;

    @SerializedName("open_url")
    public final String openUrl;

    @SerializedName("web_url")
    public final String webUrl;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.cid);
        parcel.writeParcelable(this.backgroundVideo, i);
        parcel.writeParcelable(this.foregroundAnim, i);
        parcel.writeInt(this.gestureType);
        parcel.writeString(this.webUrl);
        parcel.writeString(this.openUrl);
        parcel.writeParcelable(this.coverImg, i);
        parcel.writeString(this.complianceData);
    }

    public final VideoUrlModel getBackgroundVideo() {
        return this.backgroundVideo;
    }

    public final String getCid() {
        return this.cid;
    }

    public final String getComplianceData() {
        return this.complianceData;
    }

    public final UrlModel getCoverImg() {
        return this.coverImg;
    }

    public final UrlModel getForegroundAnim() {
        return this.foregroundAnim;
    }

    public final int getGestureType() {
        return this.gestureType;
    }

    public final String getOpenUrl() {
        return this.openUrl;
    }

    public final String getWebUrl() {
        return this.webUrl;
    }

    public Commerce3DVideo() {
        this(null, null, null, 1, null, null, null, null);
    }

    public final boolean valid() {
        if (this.backgroundVideo != null && this.foregroundAnim != null) {
            return true;
        }
        return false;
    }

    public final void setCid(String str) {
        this.cid = str;
    }

    public Commerce3DVideo(Parcel parcel) {
        this(null, null, null, 1, null, null, null, null);
        this.cid = parcel.readString();
        this.backgroundVideo = (VideoUrlModel) parcel.readParcelable(VideoUrlModel.class.getClassLoader());
        this.foregroundAnim = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.gestureType = parcel.readInt();
        this.webUrl = parcel.readString();
        this.openUrl = parcel.readString();
        this.coverImg = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.complianceData = parcel.readString();
    }

    public Commerce3DVideo(String str, VideoUrlModel videoUrlModel, UrlModel urlModel, int i, String str2, String str3, UrlModel urlModel2, String str4) {
        this.cid = str;
        this.backgroundVideo = videoUrlModel;
        this.foregroundAnim = urlModel;
        this.gestureType = i;
        this.webUrl = str2;
        this.openUrl = str3;
        this.coverImg = urlModel2;
        this.complianceData = str4;
    }
}
