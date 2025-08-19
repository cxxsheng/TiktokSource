package com.ss.android.ugc.aweme.aigc;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc.LocalAigcResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcMediaEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcMediaMaterialEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class LocalAigcResource implements Parcelable, Serializable {
    public static final Parcelable.Creator<LocalAigcResource> CREATOR = new Parcelable.Creator<LocalAigcResource>() { // from class: X.0GFU
        @Override // android.os.Parcelable.Creator
        public final LocalAigcResource[] newArray(int i) {
            return new LocalAigcResource[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LocalAigcResource createFromParcel(Parcel parcel) {
            AigcMediaEnum aigcMediaEnumValueOf;
            AigcMediaMaterialEnum aigcMediaMaterialEnumValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Integer numValueOf = null;
            if (parcel.readInt() == 0) {
                aigcMediaEnumValueOf = null;
            } else {
                aigcMediaEnumValueOf = AigcMediaEnum.valueOf(parcel.readString());
            }
            if (parcel.readInt() == 0) {
                aigcMediaMaterialEnumValueOf = null;
            } else {
                aigcMediaMaterialEnumValueOf = AigcMediaMaterialEnum.valueOf(parcel.readString());
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            AigcResource aigcResource = (AigcResource) parcel.readParcelable(LocalAigcResource.class.getClassLoader());
            if (parcel.readInt() != 0) {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new LocalAigcResource(aigcMediaEnumValueOf, aigcMediaMaterialEnumValueOf, string, string2, string3, string4, aigcResource, numValueOf);
        }
    };

    @SerializedName("cover")
    public final String coverPath;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String extra;

    @SerializedName("index")
    public final Integer index;

    @SerializedName("material_type")
    public final AigcMediaMaterialEnum materialType;

    @SerializedName("media_type")
    public final AigcMediaEnum mediaType;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final String path;

    @SerializedName("text")
    public final String text;

    @SerializedName("uploaded_resource")
    public AigcResource uploadedResource;

    public final LocalAigcResource copy(AigcMediaEnum aigcMediaEnum, AigcMediaMaterialEnum aigcMediaMaterialEnum, String str, String str2, String str3, String str4, AigcResource aigcResource, Integer num) {
        return new LocalAigcResource(aigcMediaEnum, aigcMediaMaterialEnum, str, str2, str3, str4, aigcResource, num);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalAigcResource)) {
            return false;
        }
        LocalAigcResource localAigcResource = (LocalAigcResource) obj;
        return this.mediaType == localAigcResource.mediaType && this.materialType == localAigcResource.materialType && Intrinsics.areEqual(this.path, localAigcResource.path) && Intrinsics.areEqual(this.coverPath, localAigcResource.coverPath) && Intrinsics.areEqual(this.extra, localAigcResource.extra) && Intrinsics.areEqual(this.text, localAigcResource.text) && Intrinsics.areEqual(this.uploadedResource, localAigcResource.uploadedResource) && Intrinsics.areEqual(this.index, localAigcResource.index);
    }

    public int hashCode() {
        AigcMediaEnum aigcMediaEnum = this.mediaType;
        int iHashCode = (aigcMediaEnum == null ? 0 : aigcMediaEnum.hashCode()) * 31;
        AigcMediaMaterialEnum aigcMediaMaterialEnum = this.materialType;
        int iHashCode2 = (iHashCode + (aigcMediaMaterialEnum == null ? 0 : aigcMediaMaterialEnum.hashCode())) * 31;
        String str = this.path;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.coverPath;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.extra;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.text;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        AigcResource aigcResource = this.uploadedResource;
        int iHashCode7 = (iHashCode6 + (aigcResource == null ? 0 : aigcResource.hashCode())) * 31;
        Integer num = this.index;
        return iHashCode7 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalAigcResource(mediaType=");
        sb.append(this.mediaType);
        sb.append(", materialType=");
        sb.append(this.materialType);
        sb.append(", path=");
        sb.append(this.path);
        sb.append(", coverPath=");
        sb.append(this.coverPath);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", uploadedResource=");
        sb.append(this.uploadedResource);
        sb.append(", index=");
        sb.append(this.index);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        AigcMediaEnum aigcMediaEnum = this.mediaType;
        if (aigcMediaEnum == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(aigcMediaEnum.name());
        }
        AigcMediaMaterialEnum aigcMediaMaterialEnum = this.materialType;
        if (aigcMediaMaterialEnum == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(aigcMediaMaterialEnum.name());
        }
        dest.writeString(this.path);
        dest.writeString(this.coverPath);
        dest.writeString(this.extra);
        dest.writeString(this.text);
        dest.writeParcelable(this.uploadedResource, i);
        Integer num = this.index;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
    }

    public final String getCoverPath() {
        return this.coverPath;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final Integer getIndex() {
        return this.index;
    }

    public final AigcMediaMaterialEnum getMaterialType() {
        return this.materialType;
    }

    public final AigcMediaEnum getMediaType() {
        return this.mediaType;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getText() {
        return this.text;
    }

    public final AigcResource getUploadedResource() {
        return this.uploadedResource;
    }

    public LocalAigcResource() {
        this(null, null, null, null, null, null, null, 0);
    }

    public final void setUploadedResource(AigcResource aigcResource) {
        this.uploadedResource = aigcResource;
    }

    public LocalAigcResource(AigcMediaEnum aigcMediaEnum, AigcMediaMaterialEnum aigcMediaMaterialEnum, String str, String str2, String str3, String str4, AigcResource aigcResource, Integer num) {
        this.mediaType = aigcMediaEnum;
        this.materialType = aigcMediaMaterialEnum;
        this.path = str;
        this.coverPath = str2;
        this.extra = str3;
        this.text = str4;
        this.uploadedResource = aigcResource;
        this.index = num;
    }
}
