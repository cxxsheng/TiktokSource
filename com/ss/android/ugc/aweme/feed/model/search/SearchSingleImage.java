package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes2.dex */
public final class SearchSingleImage implements Serializable, Parcelable {
    public static final Parcelable.Creator<SearchSingleImage> CREATOR = new C445510HSg(SearchSingleImage.class);

    @SerializedName("extra_info")
    public final Map<String, Object> extraInfo;

    @SerializedName("height")
    public final Integer height;

    @SerializedName("id")
    public final String id;

    @SerializedName("image_detail_params")
    public final Map<String, Object> imageDetailParams;

    @SerializedName("image_url")
    public final String imageUrl;

    @SerializedName("source")
    public final String source;

    @SerializedName("source_schema")
    public final String sourceSchema;

    @SerializedName("source_url")
    public final String sourceUrl;

    @SerializedName("thumb_url")
    public final String thumbUrl;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("width")
    public final Integer width;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.imageUrl);
        parcel.writeString(this.thumbUrl);
        parcel.writeString(this.title);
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
        parcel.writeString(this.source);
        parcel.writeString(this.sourceUrl);
        parcel.writeString(this.sourceSchema);
        parcel.writeMap(this.extraInfo);
        parcel.writeMap(this.imageDetailParams);
    }

    public SearchSingleImage() {
    }

    public final Map<String, Object> getExtraInfo() {
        return this.extraInfo;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final String getId() {
        return this.id;
    }

    public final Map<String, Object> getImageDetailParams() {
        return this.imageDetailParams;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getSourceSchema() {
        return this.sourceSchema;
    }

    public final String getSourceUrl() {
        return this.sourceUrl;
    }

    public final String getThumbUrl() {
        return this.thumbUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public SearchSingleImage(Parcel parcel) {
        this.id = parcel.readString();
        this.imageUrl = parcel.readString();
        this.thumbUrl = parcel.readString();
        this.title = parcel.readString();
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
        this.source = parcel.readString();
        this.sourceUrl = parcel.readString();
        this.sourceSchema = parcel.readString();
        this.extraInfo = parcel.readHashMap(SearchSingleImage.class.getClassLoader());
        this.imageDetailParams = parcel.readHashMap(SearchSingleImage.class.getClassLoader());
    }
}
