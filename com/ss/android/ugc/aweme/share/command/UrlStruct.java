package com.ss.android.ugc.aweme.share.command;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.CompressedUrlList;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class UrlStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<UrlStruct> CREATOR = new C445510HSg(UrlStruct.class);

    @SerializedName("uri")
    public final String uri;

    @SerializedName("url_list")
    public final List<String> urlList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getBgimgUrl() {
        return null;
    }

    public final CompressedUrlList getCompressedUrlList() {
        return null;
    }

    public final String getCoverType() {
        return null;
    }

    public final String getDarkCoverColor() {
        return null;
    }

    public final Long getDataSize() {
        return null;
    }

    public final String getFileCs() {
        return null;
    }

    public final String getFileHash() {
        return null;
    }

    public final Integer getHeight() {
        return null;
    }

    public final Boolean getInvalid() {
        return null;
    }

    public final String getLightCoverColor() {
        return null;
    }

    public final String getPlayerAccessKey() {
        return null;
    }

    public final String getTmplCode() {
        return null;
    }

    public final String getUrlKey() {
        return null;
    }

    public final Integer getWidth() {
        return null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.uri);
        parcel.writeStringList(this.urlList);
    }

    public final String getUri() {
        return this.uri;
    }

    public final String getUriImpl() {
        return this.uri;
    }

    public final List<String> getUrlList() {
        return this.urlList;
    }

    public final List<String> getUrlListImpl() {
        return this.urlList;
    }

    public UrlStruct() {
        this("", new ArrayList());
    }

    public UrlStruct(Parcel parcel) {
        this("", new ArrayList());
        this.uri = parcel.readString();
        this.urlList = parcel.createStringArrayList();
    }

    public UrlStruct(String str, List<String> list) {
        this.uri = str;
        this.urlList = list;
    }
}
