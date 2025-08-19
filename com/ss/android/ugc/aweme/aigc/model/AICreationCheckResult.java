package com.ss.android.ugc.aweme.aigc.model;

import X.C0GIH;
import X.C0GII;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc.model.AICreationCheckResult;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationCheckResult implements C0GII, Parcelable, Serializable {
    public static final Parcelable.Creator<AICreationCheckResult> CREATOR = new Parcelable.Creator<AICreationCheckResult>() { // from class: X.0GMV
        @Override // android.os.Parcelable.Creator
        public final AICreationCheckResult[] newArray(int i) {
            return new AICreationCheckResult[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AICreationCheckResult createFromParcel(Parcel parcel) {
            boolean z;
            Integer numValueOf;
            Integer numValueOf2;
            Integer numValueOf3;
            Long lValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            String string = parcel.readString();
            int i = parcel.readInt();
            String string2 = parcel.readString();
            Integer numValueOf4 = null;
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
            String string3 = parcel.readString();
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() != 0) {
                numValueOf4 = Integer.valueOf(parcel.readInt());
            }
            return new AICreationCheckResult(z, string, i, string2, numValueOf, numValueOf2, numValueOf3, string3, lValueOf, numValueOf4);
        }
    };

    @SerializedName("age")
    public final Integer age;

    @SerializedName("id")
    public final Long contentId;

    @SerializedName("uri")
    public final String contentUri;

    @SerializedName("face_count")
    public final int faceCount;

    @SerializedName("gender")
    public final Integer gender;

    @SerializedName("message")
    public final String message;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final String path;

    @SerializedName("pet_count")
    public final Integer petCount;

    @SerializedName("rotation")
    public final Integer rotation;

    @SerializedName("valid")
    public final boolean valid;

    public final int component3() {
        return this.faceCount;
    }

    public final AICreationCheckResult copy(boolean z, String str, int i, String path, Integer num, Integer num2, Integer num3, String str2, Long l, Integer num4) {
        Intrinsics.checkNotNullParameter(path, "path");
        return new AICreationCheckResult(z, str, i, path, num, num2, num3, str2, l, num4);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AICreationCheckResult)) {
            return false;
        }
        AICreationCheckResult aICreationCheckResult = (AICreationCheckResult) obj;
        return this.valid == aICreationCheckResult.valid && Intrinsics.areEqual(this.message, aICreationCheckResult.message) && this.faceCount == aICreationCheckResult.faceCount && Intrinsics.areEqual(this.path, aICreationCheckResult.path) && Intrinsics.areEqual(this.petCount, aICreationCheckResult.petCount) && Intrinsics.areEqual(this.age, aICreationCheckResult.age) && Intrinsics.areEqual(this.gender, aICreationCheckResult.gender) && Intrinsics.areEqual(this.contentUri, aICreationCheckResult.contentUri) && Intrinsics.areEqual(this.contentId, aICreationCheckResult.contentId) && Intrinsics.areEqual(this.rotation, aICreationCheckResult.rotation);
    }

    public int hashCode() {
        int i = (this.valid ? 1231 : 1237) * 31;
        String str = this.message;
        int iHashCode = (((((i + (str == null ? 0 : str.hashCode())) * 31) + this.faceCount) * 31) + this.path.hashCode()) * 31;
        Integer num = this.petCount;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.age;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.gender;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str2 = this.contentUri;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.contentId;
        int iHashCode6 = (iHashCode5 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num4 = this.rotation;
        return iHashCode6 + (num4 != null ? num4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AICreationCheckResult(valid=");
        sb.append(this.valid);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", faceCount=");
        sb.append(this.faceCount);
        sb.append(", path=");
        sb.append(this.path);
        sb.append(", petCount=");
        sb.append(this.petCount);
        sb.append(", age=");
        sb.append(this.age);
        sb.append(", gender=");
        sb.append(this.gender);
        sb.append(", contentUri=");
        sb.append(this.contentUri);
        sb.append(", contentId=");
        sb.append(this.contentId);
        sb.append(", rotation=");
        sb.append(this.rotation);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.valid ? 1 : 0);
        dest.writeString(this.message);
        dest.writeInt(this.faceCount);
        dest.writeString(this.path);
        Integer num = this.petCount;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.age;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Integer num3 = this.gender;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        dest.writeString(this.contentUri);
        Long l = this.contentId;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        Integer num4 = this.rotation;
        if (num4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num4.intValue());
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

    @Override // X.C0GII
    public Integer getGender() {
        return this.gender;
    }

    public final String getMessage() {
        return this.message;
    }

    @Override // X.C0GII
    public String getPath() {
        return this.path;
    }

    @Override // X.C0GII
    public Integer getPetCount() {
        return this.petCount;
    }

    public final Integer getRotation() {
        return this.rotation;
    }

    public final boolean getValid() {
        return this.valid;
    }

    @Override // X.C0GII
    public Integer getFaceCount() {
        return Integer.valueOf(this.faceCount);
    }

    @Override // X.C0GII
    public String generateResourceExtra(AigcResourceExtraType aigcResourceExtraType, String str, String str2, int[] iArr) {
        return C0GIH.LIZ(this, aigcResourceExtraType, str, str2, iArr);
    }

    public AICreationCheckResult(boolean z, String str, int i, String path, Integer num, Integer num2, Integer num3, String str2, Long l, Integer num4) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.valid = z;
        this.message = str;
        this.faceCount = i;
        this.path = path;
        this.petCount = num;
        this.age = num2;
        this.gender = num3;
        this.contentUri = str2;
        this.contentId = l;
        this.rotation = num4;
    }
}
