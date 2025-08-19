package com.ss.android.ugc.aweme.comment.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes18.dex */
public final class CommentImageLiveVideoStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<CommentImageLiveVideoStruct> CREATOR = new C445510HSg(CommentImageLiveVideoStruct.class);

    @SerializedName("duration")
    public String duration;

    @SerializedName("size")
    public String size;

    @SerializedName("url_list")
    public List<String> urlList;

    @SerializedName("vid")
    public String vid;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.vid);
        parcel.writeStringList(this.urlList);
        parcel.writeString(this.duration);
        parcel.writeString(this.size);
    }

    public CommentImageLiveVideoStruct() {
    }

    public final String getDuration() {
        return this.duration;
    }

    public final String getSize() {
        return this.size;
    }

    public final List<String> getUrlList() {
        return this.urlList;
    }

    public final String getVid() {
        return this.vid;
    }

    public final void setDuration(String str) {
        this.duration = str;
    }

    public final void setSize(String str) {
        this.size = str;
    }

    public final void setUrlList(List<String> list) {
        this.urlList = list;
    }

    public final void setVid(String str) {
        this.vid = str;
    }

    public CommentImageLiveVideoStruct(Parcel parcel) {
        this.vid = parcel.readString();
        this.urlList = parcel.createStringArrayList();
        this.duration = parcel.readString();
        this.size = parcel.readString();
    }
}
