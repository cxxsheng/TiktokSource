package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysJvmKt;

/* loaded from: classes29.dex */
public final class UrlModelConfig implements Serializable, Parcelable {
    public static final Parcelable.Creator<UrlModelConfig> CREATOR = new C445510HSg(UrlModelConfig.class);

    @SerializedName("file_hash")
    public String fileHash;

    @SerializedName("height")
    public int height;

    @SerializedName("data_size")
    public long size;

    @SerializedName("uri")
    public String uri;

    @SerializedName("url_key")
    public String urlKey;

    @SerializedName("url_list")
    public String[] urlList;

    @SerializedName("width")
    public int width;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.uri);
        parcel.writeStringArray(this.urlList);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeString(this.urlKey);
        parcel.writeLong(this.size);
        parcel.writeString(this.fileHash);
    }

    public UrlModelConfig() {
    }

    public final String getFileHash() {
        return this.fileHash;
    }

    public final int getHeight() {
        return this.height;
    }

    public final long getSize() {
        return this.size;
    }

    public final String getUri() {
        return this.uri;
    }

    public final String getUrlKey() {
        return this.urlKey;
    }

    public final String[] getUrlList() {
        return this.urlList;
    }

    public final int getWidth() {
        return this.width;
    }

    public final UrlModel toUrlModel() {
        List<String> listAsList;
        UrlModel urlModel = new UrlModel();
        urlModel.setUri(this.uri);
        String[] strArr = this.urlList;
        if (strArr != null) {
            listAsList = ArraysKt___ArraysJvmKt.asList(strArr);
        } else {
            listAsList = null;
        }
        urlModel.setUrlList(listAsList);
        urlModel.setWidth(Integer.valueOf(this.width));
        urlModel.setHeight(Integer.valueOf(this.height));
        urlModel.setUrlKey(this.urlKey);
        urlModel.setSize(this.size);
        urlModel.setFileHash(this.fileHash);
        return urlModel;
    }

    public final void setFileHash(String str) {
        this.fileHash = str;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setSize(long j) {
        this.size = j;
    }

    public final void setUri(String str) {
        this.uri = str;
    }

    public final void setUrlKey(String str) {
        this.urlKey = str;
    }

    public final void setUrlList(String[] strArr) {
        this.urlList = strArr;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public UrlModelConfig(Parcel parcel) {
        this.uri = parcel.readString();
        this.urlList = parcel.createStringArray();
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.urlKey = parcel.readString();
        this.size = parcel.readLong();
        this.fileHash = parcel.readString();
    }
}
