package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcRemoteResource;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcMedia implements Parcelable, Serializable {
    public static final Parcelable.Creator<AigcMedia> CREATOR = new Parcelable.Creator<AigcMedia>() { // from class: X.0GHS
        @Override // android.os.Parcelable.Creator
        public final AigcMedia[] newArray(int i) {
            return new AigcMedia[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcMedia createFromParcel(Parcel parcel) {
            AigcRemoteResource aigcRemoteResourceCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            if (parcel.readInt() == 0) {
                aigcRemoteResourceCreateFromParcel = null;
            } else {
                aigcRemoteResourceCreateFromParcel = AigcRemoteResource.CREATOR.createFromParcel(parcel);
            }
            return new AigcMedia(string, string2, string3, string4, string5, string6, aigcRemoteResourceCreateFromParcel);
        }
    };

    @SerializedName("cover_path")
    public String coverPath;

    @SerializedName("data")
    public String data;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("cache_path")
    public String path;

    @SerializedName("type")
    public String type;

    @SerializedName("remote_resource")
    public final AigcRemoteResource uploadedMedia;

    @SerializedName("usage")
    public String usage;

    public final AigcMedia copy(String type, String path, String str, String str2, String str3, String str4, AigcRemoteResource aigcRemoteResource) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(path, "path");
        return new AigcMedia(type, path, str, str2, str3, str4, aigcRemoteResource);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AigcMedia)) {
            return false;
        }
        AigcMedia aigcMedia = (AigcMedia) obj;
        return Intrinsics.areEqual(this.type, aigcMedia.type) && Intrinsics.areEqual(this.path, aigcMedia.path) && Intrinsics.areEqual(this.coverPath, aigcMedia.coverPath) && Intrinsics.areEqual(this.usage, aigcMedia.usage) && Intrinsics.areEqual(this.extra, aigcMedia.extra) && Intrinsics.areEqual(this.data, aigcMedia.data) && Intrinsics.areEqual(this.uploadedMedia, aigcMedia.uploadedMedia);
    }

    public int hashCode() {
        int iHashCode = ((this.type.hashCode() * 31) + this.path.hashCode()) * 31;
        String str = this.coverPath;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.usage;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.extra;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.data;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        AigcRemoteResource aigcRemoteResource = this.uploadedMedia;
        return iHashCode5 + (aigcRemoteResource != null ? aigcRemoteResource.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcMedia(type=");
        sb.append(this.type);
        sb.append(", path=");
        sb.append(this.path);
        sb.append(", coverPath=");
        sb.append(this.coverPath);
        sb.append(", usage=");
        sb.append(this.usage);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(", uploadedMedia=");
        sb.append(this.uploadedMedia);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.type);
        dest.writeString(this.path);
        dest.writeString(this.coverPath);
        dest.writeString(this.usage);
        dest.writeString(this.extra);
        dest.writeString(this.data);
        AigcRemoteResource aigcRemoteResource = this.uploadedMedia;
        if (aigcRemoteResource == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aigcRemoteResource.writeToParcel(dest, i);
        }
    }

    public final String getCoverPath() {
        return this.coverPath;
    }

    public final String getData() {
        return this.data;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getType() {
        return this.type;
    }

    public final AigcRemoteResource getUploadedMedia() {
        return this.uploadedMedia;
    }

    public final String getUsage() {
        return this.usage;
    }

    public final void setCoverPath(String str) {
        this.coverPath = str;
    }

    public final void setData(String str) {
        this.data = str;
    }

    public final void setExtra(String str) {
        this.extra = str;
    }

    public final void setUsage(String str) {
        this.usage = str;
    }

    public final void setPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.path = str;
    }

    public final void setType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }

    public AigcMedia(String type, String path, String str, String str2, String str3, String str4, AigcRemoteResource aigcRemoteResource) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(path, "path");
        this.type = type;
        this.path = path;
        this.coverPath = str;
        this.usage = str2;
        this.extra = str3;
        this.data = str4;
        this.uploadedMedia = aigcRemoteResource;
    }
}
