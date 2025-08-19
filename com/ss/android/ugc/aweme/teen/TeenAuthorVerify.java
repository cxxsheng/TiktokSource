package com.ss.android.ugc.aweme.teen;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class TeenAuthorVerify implements Serializable, Parcelable {
    public static final Parcelable.Creator<TeenAuthorVerify> CREATOR = new C445510HSg(TeenAuthorVerify.class);

    @SerializedName("verify_name")
    public final String verifyName;

    @SerializedName("verify_type")
    public final Integer verifyType;

    public final TeenAuthorVerify copy(Integer num, String str) {
        return new TeenAuthorVerify(num, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TeenAuthorVerify)) {
            return false;
        }
        TeenAuthorVerify teenAuthorVerify = (TeenAuthorVerify) obj;
        return Intrinsics.areEqual(this.verifyType, teenAuthorVerify.verifyType) && Intrinsics.areEqual(this.verifyName, teenAuthorVerify.verifyName);
    }

    public int hashCode() {
        Integer num = this.verifyType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.verifyName;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenAuthorVerify(verifyType=");
        sb.append(this.verifyType);
        sb.append(", verifyName=");
        sb.append(this.verifyName);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.verifyType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.verifyType.intValue());
        }
        parcel.writeString(this.verifyName);
    }

    public final String getVerifyName() {
        return this.verifyName;
    }

    public final Integer getVerifyType() {
        return this.verifyType;
    }

    public TeenAuthorVerify() {
        this(0, "");
    }

    public TeenAuthorVerify(Parcel parcel) {
        this(0, "");
        if (parcel.readByte() == 0) {
            this.verifyType = null;
        } else {
            this.verifyType = Integer.valueOf(parcel.readInt());
        }
        this.verifyName = parcel.readString();
    }

    public TeenAuthorVerify(Integer num, String str) {
        this.verifyType = num;
        this.verifyName = str;
    }
}
