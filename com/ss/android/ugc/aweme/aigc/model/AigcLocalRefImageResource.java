package com.ss.android.ugc.aweme.aigc.model;

import X.C0GIH;
import X.C0GII;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc.model.AigcLocalRefImageResource;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcLocalRefImageResource implements C0GII, Serializable, Parcelable {
    public static final Parcelable.Creator<AigcLocalRefImageResource> CREATOR = new Parcelable.Creator<AigcLocalRefImageResource>() { // from class: X.0GIG
        @Override // android.os.Parcelable.Creator
        public final AigcLocalRefImageResource[] newArray(int i) {
            return new AigcLocalRefImageResource[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcLocalRefImageResource createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Integer numValueOf2;
            Integer numValueOf3;
            Integer numValueOf4;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            Long lValueOf = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf3 = null;
            } else {
                numValueOf3 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf4 = null;
            } else {
                numValueOf4 = Integer.valueOf(parcel.readInt());
            }
            String string3 = parcel.readString();
            if (parcel.readInt() != 0) {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            return new AigcLocalRefImageResource(string, string2, numValueOf, numValueOf2, numValueOf3, numValueOf4, string3, lValueOf);
        }
    };

    @SerializedName("age")
    public final Integer age;

    @SerializedName("id")
    public final Long contentId;

    @SerializedName("uri")
    public final String contentUri;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String extra;

    @SerializedName("face_count")
    public final Integer faceCount;

    @SerializedName("gender")
    public final Integer gender;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final String path;

    @SerializedName("pet_count")
    public final Integer petCount;

    public final AigcLocalRefImageResource copy(String path, String str, Integer num, Integer num2, Integer num3, Integer num4, String str2, Long l) {
        Intrinsics.checkNotNullParameter(path, "path");
        return new AigcLocalRefImageResource(path, str, num, num2, num3, num4, str2, l);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AigcLocalRefImageResource)) {
            return false;
        }
        AigcLocalRefImageResource aigcLocalRefImageResource = (AigcLocalRefImageResource) obj;
        return Intrinsics.areEqual(this.path, aigcLocalRefImageResource.path) && Intrinsics.areEqual(this.extra, aigcLocalRefImageResource.extra) && Intrinsics.areEqual(this.petCount, aigcLocalRefImageResource.petCount) && Intrinsics.areEqual(this.faceCount, aigcLocalRefImageResource.faceCount) && Intrinsics.areEqual(this.age, aigcLocalRefImageResource.age) && Intrinsics.areEqual(this.gender, aigcLocalRefImageResource.gender) && Intrinsics.areEqual(this.contentUri, aigcLocalRefImageResource.contentUri) && Intrinsics.areEqual(this.contentId, aigcLocalRefImageResource.contentId);
    }

    public int hashCode() {
        int iHashCode = this.path.hashCode() * 31;
        String str = this.extra;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.petCount;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.faceCount;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.age;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.gender;
        int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str2 = this.contentUri;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.contentId;
        return iHashCode7 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcLocalRefImageResource(path=");
        sb.append(this.path);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(", petCount=");
        sb.append(this.petCount);
        sb.append(", faceCount=");
        sb.append(this.faceCount);
        sb.append(", age=");
        sb.append(this.age);
        sb.append(", gender=");
        sb.append(this.gender);
        sb.append(", contentUri=");
        sb.append(this.contentUri);
        sb.append(", contentId=");
        sb.append(this.contentId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.path);
        dest.writeString(this.extra);
        Integer num = this.petCount;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.faceCount;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Integer num3 = this.age;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        Integer num4 = this.gender;
        if (num4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num4.intValue());
        }
        dest.writeString(this.contentUri);
        Long l = this.contentId;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
    }

    @Override // X.C0GII
    public Integer getAge() {
        return this.age;
    }

    public final Long getContentId() {
        return this.contentId;
    }

    public final String getContentUri() {
        return this.contentUri;
    }

    public final String getExtra() {
        return this.extra;
    }

    @Override // X.C0GII
    public Integer getFaceCount() {
        return this.faceCount;
    }

    @Override // X.C0GII
    public Integer getGender() {
        return this.gender;
    }

    @Override // X.C0GII
    public String getPath() {
        return this.path;
    }

    @Override // X.C0GII
    public Integer getPetCount() {
        return this.petCount;
    }

    @Override // X.C0GII
    public String generateResourceExtra(AigcResourceExtraType aigcResourceExtraType, String str, String str2, int[] iArr) {
        return C0GIH.LIZ(this, aigcResourceExtraType, str, str2, iArr);
    }

    public AigcLocalRefImageResource(String path, String str, Integer num, Integer num2, Integer num3, Integer num4, String str2, Long l) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.path = path;
        this.extra = str;
        this.petCount = num;
        this.faceCount = num2;
        this.age = num3;
        this.gender = num4;
        this.contentUri = str2;
        this.contentId = l;
    }
}
