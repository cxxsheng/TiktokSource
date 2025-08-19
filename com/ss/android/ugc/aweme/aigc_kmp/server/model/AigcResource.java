package com.ss.android.ugc.aweme.aigc_kmp.server.model;

import X.C416970GGm;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcResource implements Parcelable, Serializable {
    public static final Parcelable.Creator<AigcResource> CREATOR = new Parcelable.Creator<AigcResource>() { // from class: X.0GFV
        @Override // android.os.Parcelable.Creator
        public final AigcResource[] newArray(int i) {
            return new AigcResource[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcResource createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Integer numValueOf2 = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            return new AigcResource(numValueOf, numValueOf2, parcel.readString(), (UrlStruct) parcel.readSerializable(), (UrlStruct) parcel.readSerializable(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("binary_data")
    public final String binaryData;

    @SerializedName("cover")
    public final UrlStruct cover;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String extra;

    @SerializedName("material_type")
    public final Integer materialType;

    @SerializedName("media_type")
    public final Integer mediaType;

    @SerializedName("text")
    public final String text;

    @SerializedName("uri")
    public final String uri;

    @SerializedName("url")
    public final UrlStruct url;

    public final AigcResource copy(Integer num, Integer num2, String str, UrlStruct urlStruct, UrlStruct urlStruct2, String str2, String str3, String str4) {
        return new AigcResource(num, num2, str, urlStruct, urlStruct2, str2, str3, str4);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AigcResource)) {
            return false;
        }
        AigcResource aigcResource = (AigcResource) obj;
        return Intrinsics.areEqual(this.mediaType, aigcResource.mediaType) && Intrinsics.areEqual(this.materialType, aigcResource.materialType) && Intrinsics.areEqual(this.uri, aigcResource.uri) && Intrinsics.areEqual(this.url, aigcResource.url) && Intrinsics.areEqual(this.cover, aigcResource.cover) && Intrinsics.areEqual(this.binaryData, aigcResource.binaryData) && Intrinsics.areEqual(this.extra, aigcResource.extra) && Intrinsics.areEqual(this.text, aigcResource.text);
    }

    public int hashCode() {
        Integer num = this.mediaType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.materialType;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.uri;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        UrlStruct urlStruct = this.url;
        int iHashCode4 = (iHashCode3 + (urlStruct == null ? 0 : urlStruct.hashCode())) * 31;
        UrlStruct urlStruct2 = this.cover;
        int iHashCode5 = (iHashCode4 + (urlStruct2 == null ? 0 : urlStruct2.hashCode())) * 31;
        String str2 = this.binaryData;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.extra;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.text;
        return iHashCode7 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcResource(mediaType=");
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
        sb.append(", text=");
        sb.append(this.text);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Integer num = this.mediaType;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.materialType;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeString(this.uri);
        dest.writeSerializable(this.url);
        dest.writeSerializable(this.cover);
        dest.writeString(this.binaryData);
        dest.writeString(this.extra);
        dest.writeString(this.text);
    }

    public final String getBinaryData() {
        return this.binaryData;
    }

    public final String getBinaryDataImpl() {
        return this.binaryData;
    }

    public final UrlStruct getCoverImpl() {
        return this.cover;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final String getExtraImpl() {
        return this.extra;
    }

    public final Integer getMaterialType() {
        return this.materialType;
    }

    public final Integer getMaterialTypeImpl() {
        return this.materialType;
    }

    public final Integer getMediaType() {
        return this.mediaType;
    }

    public final Integer getMediaTypeImpl() {
        return this.mediaType;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextImpl() {
        return this.text;
    }

    public final String getUri() {
        return this.uri;
    }

    public final String getUriImpl() {
        return this.uri;
    }

    public final UrlStruct getUrlImpl() {
        return this.url;
    }

    public AigcResource() {
        this((Integer) null, (Integer) null, (String) null, (UrlStruct) null, (UrlStruct) null, (String) null, (String) null, (String) null);
    }

    public final UrlModel getCover() {
        UrlStruct urlStruct = this.cover;
        if (urlStruct != null) {
            return C416970GGm.LIZ(urlStruct);
        }
        return null;
    }

    public final UrlModel getUrl() {
        UrlStruct urlStruct = this.url;
        if (urlStruct != null) {
            return C416970GGm.LIZ(urlStruct);
        }
        return null;
    }

    public AigcResource(Integer num, Integer num2, String str, UrlStruct urlStruct, UrlStruct urlStruct2, String str2, String str3, String str4) {
        this.mediaType = num;
        this.materialType = num2;
        this.uri = str;
        this.url = urlStruct;
        this.cover = urlStruct2;
        this.binaryData = str2;
        this.extra = str3;
        this.text = str4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AigcResource(Integer num, Integer num2, String str, UrlModel urlModel, String str2, String str3, UrlModel urlModel2, String str4) {
        int iIntValue;
        UrlStruct urlStructLIZJ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        Integer numValueOf = Integer.valueOf(iIntValue);
        Integer numValueOf2 = Integer.valueOf(num2 != null ? num2.intValue() : 0);
        if (urlModel != null) {
            urlStructLIZJ = C416970GGm.LIZJ(urlModel);
        } else {
            urlStructLIZJ = null;
        }
        this(numValueOf, numValueOf2, str, urlStructLIZJ, urlModel2 != null ? C416970GGm.LIZJ(urlModel2) : null, str2, str3, str4);
    }
}
