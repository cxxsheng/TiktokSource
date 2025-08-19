package com.ss.android.ugc.aweme.setting.serverpush.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.serverpush.model.SmartBlockType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class SmartBlockType implements Parcelable {
    public static final Parcelable.Creator<SmartBlockType> CREATOR = new Parcelable.Creator<SmartBlockType>() { // from class: X.0Fth
        @Override // android.os.Parcelable.Creator
        public final SmartBlockType[] newArray(int i) {
            return new SmartBlockType[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SmartBlockType createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SmartBlockType(parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("type")
    public final String a;

    @SerializedName("label")
    public final String b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SmartBlockType)) {
            return false;
        }
        SmartBlockType smartBlockType = (SmartBlockType) obj;
        return Intrinsics.areEqual(this.a, smartBlockType.a) && Intrinsics.areEqual(this.b, smartBlockType.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SmartBlockType(type=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
    }

    public SmartBlockType() {
        this(null, null);
    }

    public SmartBlockType(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
