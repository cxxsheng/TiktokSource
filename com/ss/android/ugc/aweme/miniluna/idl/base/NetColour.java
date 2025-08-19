package com.ss.android.ugc.aweme.miniluna.idl.base;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.base.NetColour;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class NetColour implements Parcelable, Serializable {
    public static final Parcelable.Creator<NetColour> CREATOR = new Parcelable.Creator<NetColour>() { // from class: X.1AiO
        @Override // android.os.Parcelable.Creator
        public final NetColour[] newArray(int i) {
            return new NetColour[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NetColour createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new NetColour(parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("alpha")
    public final String alpha;

    @SerializedName("rgb")
    public final String rgb;

    public final NetColour copy(String str, String str2) {
        return new NetColour(str, str2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NetColour)) {
            return false;
        }
        NetColour netColour = (NetColour) obj;
        return Intrinsics.areEqual(this.rgb, netColour.rgb) && Intrinsics.areEqual(this.alpha, netColour.alpha);
    }

    public int hashCode() {
        String str = this.rgb;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.alpha;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NetColour(rgb=");
        sb.append(this.rgb);
        sb.append(", alpha=");
        sb.append(this.alpha);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.rgb);
        dest.writeString(this.alpha);
    }

    public final String getAlpha() {
        return this.alpha;
    }

    public final String getRgb() {
        return this.rgb;
    }

    public NetColour() {
        this(null, null);
    }

    public final String getColorHexString() {
        if (this.rgb == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('#');
        String str = this.alpha;
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append(this.rgb);
        return StringBuilderCache.release(sb);
    }

    public final String getColorHexStringWithAlpha(String str) {
        if (this.rgb == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('#');
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append(this.rgb);
        return StringBuilderCache.release(sb);
    }

    public NetColour(String str, String str2) {
        this.rgb = str;
        this.alpha = str2;
    }
}
