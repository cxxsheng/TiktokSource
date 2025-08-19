package com.ss.android.ugc.aweme.aigc_kmp.server.model;

import X.C416910GGg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcTaskCodeInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcTaskCodeInfo implements Parcelable, Serializable {

    @SerializedName("aigc_server_code")
    public final String serverCode;
    public static final C416910GGg Companion = new Object() { // from class: X.0GGg
    };
    public static final Parcelable.Creator<AigcTaskCodeInfo> CREATOR = new Parcelable.Creator<AigcTaskCodeInfo>() { // from class: X.0GGf
        @Override // android.os.Parcelable.Creator
        public final AigcTaskCodeInfo[] newArray(int i) {
            return new AigcTaskCodeInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcTaskCodeInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AigcTaskCodeInfo(parcel.readString());
        }
    };

    public final AigcTaskCodeInfo copy(String str) {
        return new AigcTaskCodeInfo(str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AigcTaskCodeInfo) && Intrinsics.areEqual(this.serverCode, ((AigcTaskCodeInfo) obj).serverCode);
    }

    public int hashCode() {
        String str = this.serverCode;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcTaskCodeInfo(serverCode=");
        sb.append(this.serverCode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.serverCode);
    }

    public final String getAigcServerCode() {
        return this.serverCode;
    }

    public final String getAigcServerCodeImpl() {
        return this.serverCode;
    }

    public AigcTaskCodeInfo(String str) {
        this.serverCode = str;
    }
}
