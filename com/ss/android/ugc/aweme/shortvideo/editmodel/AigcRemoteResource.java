package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcRemoteResource;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcRemoteResource implements Parcelable, Serializable {
    public static final Parcelable.Creator<AigcRemoteResource> CREATOR = new Parcelable.Creator<AigcRemoteResource>() { // from class: X.0GHR
        @Override // android.os.Parcelable.Creator
        public final AigcRemoteResource[] newArray(int i) {
            return new AigcRemoteResource[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcRemoteResource createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AigcRemoteResource(parcel.readInt(), parcel.readInt(), parcel.readString(), (UrlStruct) parcel.readSerializable(), (UrlStruct) parcel.readSerializable(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("binary_data")
    public final String binaryData;

    @SerializedName("cover")
    public final UrlStruct cover;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String extra;

    @SerializedName("material_type")
    public final int materialType;

    @SerializedName("media_type")
    public final int mediaType;

    @SerializedName("uri")
    public final String uri;

    @SerializedName("url")
    public final UrlStruct url;

    public final AigcRemoteResource copy(int i, int i2, String str, UrlStruct urlStruct, UrlStruct urlStruct2, String str2, String str3) {
        return new AigcRemoteResource(i, i2, str, urlStruct, urlStruct2, str2, str3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AigcRemoteResource)) {
            return false;
        }
        AigcRemoteResource aigcRemoteResource = (AigcRemoteResource) obj;
        return this.mediaType == aigcRemoteResource.mediaType && this.materialType == aigcRemoteResource.materialType && Intrinsics.areEqual(this.uri, aigcRemoteResource.uri) && Intrinsics.areEqual(this.url, aigcRemoteResource.url) && Intrinsics.areEqual(this.cover, aigcRemoteResource.cover) && Intrinsics.areEqual(this.binaryData, aigcRemoteResource.binaryData) && Intrinsics.areEqual(this.extra, aigcRemoteResource.extra);
    }

    public int hashCode() {
        int i = ((this.mediaType * 31) + this.materialType) * 31;
        String str = this.uri;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        UrlStruct urlStruct = this.url;
        int iHashCode2 = (iHashCode + (urlStruct == null ? 0 : urlStruct.hashCode())) * 31;
        UrlStruct urlStruct2 = this.cover;
        int iHashCode3 = (iHashCode2 + (urlStruct2 == null ? 0 : urlStruct2.hashCode())) * 31;
        String str2 = this.binaryData;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.extra;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcRemoteResource(mediaType=");
        sb.append(this.mediaType);
        sb.append(", materialType=");
        sb.append(this.materialType);
        sb.append(", uri=");
        sb.append(this.uri);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(", cover=");
        sb.append(this.cover);
        sb.append(", binaryData=");
        sb.append(this.binaryData);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.mediaType);
        dest.writeInt(this.materialType);
        dest.writeString(this.uri);
        dest.writeSerializable(this.url);
        dest.writeSerializable(this.cover);
        dest.writeString(this.binaryData);
        dest.writeString(this.extra);
    }

    public final String getBinaryData() {
        return this.binaryData;
    }

    public final UrlStruct getCover() {
        return this.cover;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final int getMaterialType() {
        return this.materialType;
    }

    public final int getMediaType() {
        return this.mediaType;
    }

    public final String getUri() {
        return this.uri;
    }

    public final UrlStruct getUrl() {
        return this.url;
    }

    public AigcRemoteResource(int i, int i2, String str, UrlStruct urlStruct, UrlStruct urlStruct2, String str2, String str3) {
        this.mediaType = i;
        this.materialType = i2;
        this.uri = str;
        this.url = urlStruct;
        this.cover = urlStruct2;
        this.binaryData = str2;
        this.extra = str3;
    }
}
