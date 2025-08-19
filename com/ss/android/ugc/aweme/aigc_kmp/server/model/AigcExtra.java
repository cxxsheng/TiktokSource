package com.ss.android.ugc.aweme.aigc_kmp.server.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcExtra;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcExtra implements Parcelable, Serializable {
    public static final Parcelable.Creator<AigcExtra> CREATOR = new Parcelable.Creator<AigcExtra>() { // from class: X.0Flw
        @Override // android.os.Parcelable.Creator
        public final AigcExtra[] newArray(int i) {
            return new AigcExtra[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcExtra createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AigcExtra(parcel.readString());
        }
    };

    @SerializedName("logid")
    public final String logid;

    public final AigcExtra copy(String str) {
        return new AigcExtra(str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AigcExtra) && Intrinsics.areEqual(this.logid, ((AigcExtra) obj).logid);
    }

    public int hashCode() {
        String str = this.logid;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcExtra(logid=");
        sb.append(this.logid);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.logid);
    }

    public final String getLogid() {
        return this.logid;
    }

    public AigcExtra() {
        this(null);
    }

    public AigcExtra(String str) {
        this.logid = str;
    }
}
