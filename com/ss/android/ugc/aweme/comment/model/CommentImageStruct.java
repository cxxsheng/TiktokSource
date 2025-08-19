package com.ss.android.ugc.aweme.comment.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class CommentImageStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<CommentImageStruct> CREATOR = new C445510HSg(CommentImageStruct.class);
    public transient int a = 100;
    public transient boolean b;

    @SerializedName("crop_url")
    public UrlModel cropUrl;

    @SerializedName("download_url")
    public UrlModel downloadUrl;

    @SerializedName("live_video")
    public CommentImageLiveVideoStruct liveVideo;

    @SerializedName("medium_url")
    public UrlModel mediumUrl;

    @SerializedName("origin_url")
    public UrlModel originUrl;

    @SerializedName("thumb_url")
    public UrlModel thumbUrl;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.originUrl, i);
        parcel.writeParcelable(this.cropUrl, i);
        parcel.writeParcelable(this.mediumUrl, i);
        parcel.writeParcelable(this.thumbUrl, i);
        parcel.writeParcelable(this.downloadUrl, i);
        parcel.writeParcelable(this.liveVideo, i);
    }

    public final UrlModel getCropUrl() {
        return this.cropUrl;
    }

    public final UrlModel getDownloadUrl() {
        return this.downloadUrl;
    }

    public final CommentImageLiveVideoStruct getLiveVideo() {
        return this.liveVideo;
    }

    public final UrlModel getMediumUrl() {
        return this.mediumUrl;
    }

    public final UrlModel getOriginUrl() {
        return this.originUrl;
    }

    public final UrlModel getThumbUrl() {
        return this.thumbUrl;
    }

    public final int getUploadProgress() {
        return this.a;
    }

    public final boolean isStatic() {
        return this.b;
    }

    public CommentImageStruct() {
    }

    public final void setCropUrl(UrlModel urlModel) {
        this.cropUrl = urlModel;
    }

    public final void setDownloadUrl(UrlModel urlModel) {
        this.downloadUrl = urlModel;
    }

    public final void setLiveVideo(CommentImageLiveVideoStruct commentImageLiveVideoStruct) {
        this.liveVideo = commentImageLiveVideoStruct;
    }

    public final void setMediumUrl(UrlModel urlModel) {
        this.mediumUrl = urlModel;
    }

    public final void setOriginUrl(UrlModel urlModel) {
        this.originUrl = urlModel;
    }

    public final void setStatic(boolean z) {
        this.b = z;
    }

    public final void setThumbUrl(UrlModel urlModel) {
        this.thumbUrl = urlModel;
    }

    public final void setUploadProgress(int i) {
        this.a = i;
    }

    public CommentImageStruct(Parcel parcel) {
        this.originUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.cropUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.mediumUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.thumbUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.downloadUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.liveVideo = (CommentImageLiveVideoStruct) parcel.readParcelable(CommentImageLiveVideoStruct.class.getClassLoader());
    }
}
