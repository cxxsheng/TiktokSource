package com.bytedance.locallife.host.model;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class UrlModel implements Serializable {

    @SerializedName("player_access_key")
    public String aK;

    @SerializedName("bgimg_url")
    public String bgimgUrl;

    @SerializedName("download_url_list")
    public List<String> downUrlList;

    @SerializedName("file_cs")
    public String fileCheckSum;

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
    public List<String> urlList;

    @SerializedName("width")
    public int width;

    public final String getAK() {
        return this.aK;
    }

    public final String getBgimgUrl() {
        return this.bgimgUrl;
    }

    public final List<String> getDownUrlList() {
        return this.downUrlList;
    }

    public final String getFileCheckSum() {
        return this.fileCheckSum;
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

    public final List<String> getUrlList() {
        return this.urlList;
    }

    public final int getWidth() {
        return this.width;
    }

    public final String getaK() {
        return this.aK;
    }

    public int hashCode() {
        String str;
        int iHashCode;
        if (TextUtils.isEmpty(this.urlKey)) {
            str = this.uri;
        } else {
            str = this.urlKey;
        }
        int iHashCode2 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        List<String> list = this.urlList;
        if (list != null) {
            iHashCode2 = list.hashCode();
        }
        return i + iHashCode2;
    }

    public final void setAK(String str) {
        this.aK = str;
    }

    public final void setBgimgUrl(String str) {
        this.bgimgUrl = str;
    }

    public final void setDownUrlList(List<String> list) {
        this.downUrlList = list;
    }

    public final void setFileCheckSum(String str) {
        this.fileCheckSum = str;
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

    public final void setUrlList(List<String> list) {
        this.urlList = list;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public final void setaK(String str) {
        this.aK = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UrlModel)) {
            return false;
        }
        UrlModel urlModel = (UrlModel) obj;
        String str = this.uri;
        if (str != null) {
            if (!Intrinsics.areEqual(str, urlModel.uri)) {
                return false;
            }
        } else if (urlModel.uri != null) {
            return false;
        }
        String str2 = this.urlKey;
        if (str2 != null) {
            if (!Intrinsics.areEqual(str2, urlModel.urlKey)) {
                return false;
            }
        } else if (urlModel.urlKey != null) {
            return false;
        }
        List<String> list = this.urlList;
        List<String> list2 = urlModel.urlList;
        if (list != null) {
            return Intrinsics.areEqual(list, list2);
        }
        if (list2 == null) {
            return true;
        }
        return false;
    }
}
