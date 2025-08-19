package com.ss.android.ugc.aweme.feed.model.live;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes51.dex */
public class LiveImageModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<LiveImageModel> CREATOR = new C445510HSg(LiveImageModel.class);

    @SerializedName("avg_color")
    public String avgColor;

    @SerializedName("height")
    public int height;

    @SerializedName("image_type")
    public int imageType;

    @SerializedName("open_web_url")
    public String schema;

    @SerializedName("uri")
    public String uri;

    @SerializedName("url_list")
    public List<String> urlList;

    @SerializedName("width")
    public int width;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.avgColor);
        parcel.writeString(this.uri);
        parcel.writeStringList(this.urlList);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeInt(this.imageType);
        parcel.writeString(this.schema);
    }

    public LiveImageModel() {
    }

    public String getAvgColor() {
        return this.avgColor;
    }

    public int getHeight() {
        return this.height;
    }

    public int getImageType() {
        return this.imageType;
    }

    public String getSchema() {
        return this.schema;
    }

    public String getUri() {
        return this.uri;
    }

    public List<String> getUrlList() {
        return this.urlList;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isValid() {
        if (TextUtils.isEmpty(this.uri)) {
            List<String> list = this.urlList;
            if (list == null || list.isEmpty()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public int hashCode() {
        int iHashCode;
        int i = 1;
        Object[] objArr = {this.avgColor, this.uri, this.urlList, Integer.valueOf(this.width), Integer.valueOf(this.height)};
        int i2 = 0;
        do {
            Object obj = objArr[i2];
            int i3 = i * 31;
            if (obj == null) {
                iHashCode = 0;
            } else {
                iHashCode = obj.hashCode();
            }
            i = i3 + iHashCode;
            i2++;
        } while (i2 < 5);
        return i;
    }

    public void setAvgColor(String str) {
        this.avgColor = str;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setImageType(int i) {
        this.imageType = i;
    }

    public void setSchema(String str) {
        this.schema = str;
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

    public LiveImageModel(Parcel parcel) {
        this.avgColor = parcel.readString();
        this.uri = parcel.readString();
        this.urlList = parcel.createStringArrayList();
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.imageType = parcel.readInt();
        this.schema = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        LiveImageModel liveImageModel = (LiveImageModel) obj;
        if (this.width == liveImageModel.width && this.height == liveImageModel.height) {
            String str = this.avgColor;
            String str2 = liveImageModel.avgColor;
            if (str == str2 || (str != null && str.equals(str2))) {
                String str3 = this.uri;
                String str4 = liveImageModel.uri;
                if (str3 == str4 || (str3 != null && str3.equals(str4))) {
                    List<String> list = this.urlList;
                    List<String> list2 = liveImageModel.urlList;
                    if (list == list2 || (list != null && list.equals(list2))) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
