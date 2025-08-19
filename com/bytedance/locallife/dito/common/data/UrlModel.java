package com.bytedance.locallife.dito.common.data;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes17.dex */
public class UrlModel implements Serializable {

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

    public List<String> getDownUrlList() {
        return this.downUrlList;
    }

    public String getFileCheckSum() {
        return this.fileCheckSum;
    }

    public String getFileHash() {
        return this.fileHash;
    }

    public int getHeight() {
        return this.height;
    }

    public long getSize() {
        return this.size;
    }

    public String getUri() {
        return this.uri;
    }

    public String getUrlKey() {
        return this.urlKey;
    }

    public List<String> getUrlList() {
        return this.urlList;
    }

    public int getWidth() {
        return this.width;
    }

    public String getaK() {
        return this.aK;
    }

    public UrlModel copy() {
        UrlModel urlModel = new UrlModel();
        urlModel.uri = this.uri;
        urlModel.width = this.width;
        urlModel.height = this.height;
        urlModel.urlKey = this.urlKey;
        urlModel.size = this.size;
        urlModel.fileHash = this.fileHash;
        urlModel.aK = this.aK;
        urlModel.fileCheckSum = this.fileCheckSum;
        if (this.urlList != null) {
            urlModel.urlList = new ArrayList(this.urlList);
        }
        if (this.downUrlList != null) {
            urlModel.downUrlList = new ArrayList(this.downUrlList);
        }
        return urlModel;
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

    public void setFileCheckSum(String str) {
        this.fileCheckSum = str;
    }

    public void setFileHash(String str) {
        this.fileHash = str;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setSize(long j) {
        this.size = j;
    }

    public void setUri(String str) {
        this.uri = str;
    }

    public void setUrlKey(String str) {
        this.urlKey = str;
    }

    public void setUrlList(List<String> list) {
        this.urlList = list;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public void setaK(String str) {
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
            if (!str.equals(urlModel.uri)) {
                return false;
            }
        } else if (urlModel.uri != null) {
            return false;
        }
        String str2 = this.urlKey;
        if (str2 != null) {
            if (!str2.equals(urlModel.urlKey)) {
                return false;
            }
        } else if (urlModel.urlKey != null) {
            return false;
        }
        List<String> list = this.urlList;
        List<String> list2 = urlModel.urlList;
        if (list != null) {
            return list.equals(list2);
        }
        if (list2 == null) {
            return true;
        }
        return false;
    }
}
