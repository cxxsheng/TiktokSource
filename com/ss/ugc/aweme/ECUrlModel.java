package com.ss.ugc.aweme;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.ECUrlModel;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public class ECUrlModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<ECUrlModel> CREATOR = new Parcelable.Creator<ECUrlModel>() { // from class: X.0AXh
        @Override // android.os.Parcelable.Creator
        public final ECUrlModel[] newArray(int i) {
            return new ECUrlModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ECUrlModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new ECUrlModel();
        }
    };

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

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public ECUrlModel() {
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

    public final String getFirstUrl() {
        List<String> list = this.urlList;
        if (list != null) {
            return (String) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        }
        return null;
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

    public ECUrlModel(Parcel parcel) {
        this.uri = parcel.readString();
        this.urlList = parcel.createStringArrayList();
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.urlKey = parcel.readString();
        this.size = parcel.readLong();
        this.fileHash = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECUrlModel)) {
            return false;
        }
        String str = this.uri;
        if (str != null) {
            if (!Intrinsics.areEqual(str, ((ECUrlModel) obj).uri)) {
                return false;
            }
        } else if (((ECUrlModel) obj).uri != null) {
            return false;
        }
        String str2 = this.urlKey;
        if (str2 != null) {
            if (!Intrinsics.areEqual(str2, ((ECUrlModel) obj).urlKey)) {
                return false;
            }
        } else if (((ECUrlModel) obj).urlKey != null) {
            return false;
        }
        List<String> list = this.urlList;
        List<String> list2 = ((ECUrlModel) obj).urlList;
        if (list != null) {
            return Intrinsics.areEqual(list, list2);
        }
        if (list2 == null) {
            return true;
        }
        return false;
    }
}
