package com.ss.android.ugc.playerkit.simapicommon.model;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes36.dex */
public class SimUrlModel implements Serializable {

    @SerializedName("player_access_key")
    public String aK;
    public String decryptionKey;

    @SerializedName("file_cs")
    public String fileCheckSum;

    @SerializedName("file_hash")
    public String fileHash;

    @SerializedName("height")
    public int height;
    public String logLabel;
    public Object origin;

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

    public String getDecryptionKey() {
        return this.decryptionKey;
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

    public String getLogLabel() {
        return this.logLabel;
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

    public String toString() {
        int size;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{urlKey='");
        sb.append(this.urlKey);
        sb.append('\'');
        sb.append(", urlList.size=");
        List<String> list = this.urlList;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        sb.append(size);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setDecryptionKey(String str) {
        this.decryptionKey = str;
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

    public void setLogLabel(String str) {
        this.logLabel = str;
    }

    public void setSize(long j) {
        this.size = j;
    }

    public void setUri(String str) {
        this.uri = str;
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
        if (!(obj instanceof SimUrlModel)) {
            return false;
        }
        SimUrlModel simUrlModel = (SimUrlModel) obj;
        String str = this.uri;
        if (str != null) {
            if (!str.equals(simUrlModel.uri)) {
                return false;
            }
        } else if (simUrlModel.uri != null) {
            return false;
        }
        String str2 = this.urlKey;
        if (str2 != null) {
            if (!str2.equals(simUrlModel.urlKey)) {
                return false;
            }
        } else if (simUrlModel.urlKey != null) {
            return false;
        }
        List<String> list = this.urlList;
        List<String> list2 = simUrlModel.urlList;
        if (list != null) {
            return list.equals(list2);
        }
        if (list2 == null) {
            return true;
        }
        return false;
    }

    public void setUrlKey(String str) {
        if (PlayerSettingCenter.getFxiIllegalUrlKeyEnable() && str != null && str.contains("/")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str.hashCode());
            sb.append("");
            this.urlKey = StringBuilderCache.release(sb);
            return;
        }
        this.urlKey = str;
    }
}
