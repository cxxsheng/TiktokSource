package com.ss.android.ugc.aweme.base.model;

import X.C0E83;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.ugc.aweme.CompressedUrlList;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.Serializable;

@Serializable(with = C0E83.class)
/* loaded from: classes36.dex */
public class UrlModel implements java.io.Serializable, Parcelable {

    @SerializedName("player_access_key")
    public String aK;

    @SerializedName("bgimg_url")
    public String bgimgUrl;

    @SerializedName("compressed_url_list")
    public CompressedUrlList compressedUrlList;

    @SerializedName("download_url_list")
    public List<String> downUrlList;

    @SerializedName("file_cs")
    public String fileCheckSum;

    @SerializedName("file_hash")
    public String fileHash;

    @SerializedName("height")
    public Integer height;

    @SerializedName("data_size")
    public long size;

    @SerializedName("uri")
    public String uri;

    @SerializedName("url_key")
    public String urlKey;

    @SerializedName("url_list")
    public List<String> urlList;

    @SerializedName("width")
    public Integer width;
    public static final Parcelable.Creator<UrlModel> CREATOR = new C445510HSg(UrlModel.class);
    public static final ProtoAdapter<UrlModel> ADAPTER = new ProtobufUrlStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCoverType() {
        return null;
    }

    public String getDarkCoverColor() {
        return null;
    }

    public Long getDataSize() {
        return null;
    }

    public Map<String, Object> getExtra() {
        return null;
    }

    public String getFileCs() {
        return null;
    }

    public Boolean getInvalid() {
        return null;
    }

    public String getLightCoverColor() {
        return null;
    }

    public String getPlayerAccessKey() {
        return null;
    }

    public String getTmplCode() {
        return null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.uri);
        parcel.writeStringList(this.urlList);
        if (this.width == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.width.intValue());
        }
        if (this.height == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.height.intValue());
        }
        parcel.writeString(this.urlKey);
        parcel.writeLong(this.size);
        parcel.writeString(this.fileHash);
        parcel.writeString(this.aK);
        parcel.writeString(this.fileCheckSum);
        parcel.writeStringList(this.downUrlList);
        parcel.writeString(this.bgimgUrl);
        parcel.writeParcelable(this.compressedUrlList, i);
    }

    public String getBgimgUrl() {
        return this.bgimgUrl;
    }

    public CompressedUrlList getCompressedUrlList() {
        return this.compressedUrlList;
    }

    public List<String> getDownUrlList() {
        return this.downUrlList;
    }

    public String getFileCheckSum() {
        return this.fileCheckSum;
    }

    public String getFileHash() {
        return this.fileHash;
    }

    public Integer getHeight() {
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

    public Integer getWidth() {
        return this.width;
    }

    public String getaK() {
        return this.aK;
    }

    public UrlModel() {
        this.width = 0;
        this.height = 0;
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

    public String toString() {
        int size;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{urlKey='");
        sb.append(this.urlKey);
        sb.append('\'');
        sb.append(", urlList.size =");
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

    public void setFileCheckSum(String str) {
        this.fileCheckSum = str;
    }

    public void setFileHash(String str) {
        this.fileHash = str;
    }

    public void setHeight(Integer num) {
        this.height = num;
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

    public void setWidth(Integer num) {
        this.width = num;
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

    public UrlModel(Parcel parcel) {
        this.width = 0;
        this.height = 0;
        this.uri = parcel.readString();
        this.urlList = parcel.createStringArrayList();
        if (parcel.readByte() == 0) {
            this.width = null;
        } else {
            this.width = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.height = null;
        } else {
            this.height = Integer.valueOf(parcel.readInt());
        }
        this.urlKey = parcel.readString();
        this.size = parcel.readLong();
        this.fileHash = parcel.readString();
        this.aK = parcel.readString();
        this.fileCheckSum = parcel.readString();
        this.downUrlList = parcel.createStringArrayList();
        this.bgimgUrl = parcel.readString();
        this.compressedUrlList = (CompressedUrlList) parcel.readParcelable(CompressedUrlList.class.getClassLoader());
    }
}
