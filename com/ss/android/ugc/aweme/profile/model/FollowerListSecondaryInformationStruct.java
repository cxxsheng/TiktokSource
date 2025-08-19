package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class FollowerListSecondaryInformationStruct implements Parcelable {
    public static final Parcelable.Creator<FollowerListSecondaryInformationStruct> CREATOR = new C445510HSg(FollowerListSecondaryInformationStruct.class);

    @SerializedName("secondary_information_enum")
    public final Integer informationEnum;

    @SerializedName("secondary_information_text")
    public final String informationText;

    @SerializedName("secondary_information_tracking")
    public final String informationTracking;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FollowerListSecondaryInformationStruct)) {
            return false;
        }
        FollowerListSecondaryInformationStruct followerListSecondaryInformationStruct = (FollowerListSecondaryInformationStruct) obj;
        return Intrinsics.areEqual(this.informationEnum, followerListSecondaryInformationStruct.informationEnum) && Intrinsics.areEqual(this.informationText, followerListSecondaryInformationStruct.informationText) && Intrinsics.areEqual(this.informationTracking, followerListSecondaryInformationStruct.informationTracking);
    }

    public final int hashCode() {
        Integer num = this.informationEnum;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.informationText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.informationTracking;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowerListSecondaryInformationStruct(informationEnum=");
        sb.append(this.informationEnum);
        sb.append(", informationText=");
        sb.append(this.informationText);
        sb.append(", informationTracking=");
        sb.append(this.informationTracking);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        if (this.informationEnum == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.informationEnum.intValue());
        }
        parcel.writeString(this.informationText);
        parcel.writeString(this.informationTracking);
    }

    public final Integer LIZ() {
        return this.informationEnum;
    }

    public final String LIZIZ() {
        return this.informationText;
    }

    public FollowerListSecondaryInformationStruct() {
        this(null, null, null);
    }

    public FollowerListSecondaryInformationStruct(Parcel parcel) {
        Integer numValueOf;
        this(null, null, null);
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.informationEnum = numValueOf;
        this.informationText = parcel.readString();
        this.informationTracking = parcel.readString();
    }

    public FollowerListSecondaryInformationStruct(Integer num, String str, String str2) {
        this.informationEnum = num;
        this.informationText = str;
        this.informationTracking = str2;
    }
}
