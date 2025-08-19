package com.ss.android.ugc.aweme.aigc.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc.model.AigcRemoteRefImageResource;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcRemoteRefImageResource implements Serializable, Parcelable {
    public static final Parcelable.Creator<AigcRemoteRefImageResource> CREATOR = new Parcelable.Creator<AigcRemoteRefImageResource>() { // from class: X.0FtY
        @Override // android.os.Parcelable.Creator
        public final AigcRemoteRefImageResource[] newArray(int i) {
            return new AigcRemoteRefImageResource[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcRemoteRefImageResource createFromParcel(Parcel parcel) {
            boolean z;
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Integer numValueOf2 = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            return new AigcRemoteRefImageResource(z, numValueOf, numValueOf2, parcel.readString(), (UrlStruct) parcel.readSerializable(), parcel.readString(), parcel.readString(), parcel.createStringArrayList());
        }
    };

    @SerializedName("binary_data")
    public final String binaryData;

    @SerializedName("effect_cover_url_list")
    public final List<String> effectCoverUrlList;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String extra;

    @SerializedName("force_use_url")
    public boolean forceUseUrl;

    @SerializedName("material_type")
    public final Integer materialType;

    @SerializedName("media_type")
    public final Integer mediaType;

    @SerializedName("uri")
    public final String uri;

    @SerializedName("url")
    public final UrlStruct url;

    public final AigcRemoteRefImageResource copy(boolean z, Integer num, Integer num2, String str, UrlStruct urlStruct, String str2, String str3, List<String> list) {
        return new AigcRemoteRefImageResource(z, num, num2, str, urlStruct, str2, str3, list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AigcRemoteRefImageResource)) {
            return false;
        }
        AigcRemoteRefImageResource aigcRemoteRefImageResource = (AigcRemoteRefImageResource) obj;
        return this.forceUseUrl == aigcRemoteRefImageResource.forceUseUrl && Intrinsics.areEqual(this.mediaType, aigcRemoteRefImageResource.mediaType) && Intrinsics.areEqual(this.materialType, aigcRemoteRefImageResource.materialType) && Intrinsics.areEqual(this.uri, aigcRemoteRefImageResource.uri) && Intrinsics.areEqual(this.url, aigcRemoteRefImageResource.url) && Intrinsics.areEqual(this.binaryData, aigcRemoteRefImageResource.binaryData) && Intrinsics.areEqual(this.extra, aigcRemoteRefImageResource.extra) && Intrinsics.areEqual(this.effectCoverUrlList, aigcRemoteRefImageResource.effectCoverUrlList);
    }

    public int hashCode() {
        int i = (this.forceUseUrl ? 1231 : 1237) * 31;
        Integer num = this.mediaType;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.materialType;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.uri;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        UrlStruct urlStruct = this.url;
        int iHashCode4 = (iHashCode3 + (urlStruct == null ? 0 : urlStruct.hashCode())) * 31;
        String str2 = this.binaryData;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.extra;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.effectCoverUrlList;
        return iHashCode6 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcRemoteRefImageResource(forceUseUrl=");
        sb.append(this.forceUseUrl);
        sb.append(", mediaType=");
        sb.append(this.mediaType);
        sb.append(", materialType=");
        sb.append(this.materialType);
        sb.append(", uri=");
        sb.append(this.uri);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(", binaryData=");
        sb.append(this.binaryData);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(", effectCoverUrlList=");
        sb.append(this.effectCoverUrlList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.forceUseUrl ? 1 : 0);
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
        dest.writeString(this.binaryData);
        dest.writeString(this.extra);
        dest.writeStringList(this.effectCoverUrlList);
    }

    public final String getBinaryData() {
        return this.binaryData;
    }

    public final List<String> getEffectCoverUrlList() {
        return this.effectCoverUrlList;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final boolean getForceUseUrl() {
        return this.forceUseUrl;
    }

    public final Integer getMaterialType() {
        return this.materialType;
    }

    public final Integer getMediaType() {
        return this.mediaType;
    }

    public final String getUri() {
        return this.uri;
    }

    public final UrlStruct getUrl() {
        return this.url;
    }

    public final void setForceUseUrl(boolean z) {
        this.forceUseUrl = z;
    }

    public AigcRemoteRefImageResource(boolean z, Integer num, Integer num2, String str, UrlStruct urlStruct, String str2, String str3, List<String> list) {
        this.forceUseUrl = z;
        this.mediaType = num;
        this.materialType = num2;
        this.uri = str;
        this.url = urlStruct;
        this.binaryData = str2;
        this.extra = str3;
        this.effectCoverUrlList = list;
    }
}
