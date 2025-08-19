package com.ss.android.ugc.aweme.external;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.external.PlayerParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PlayerParam implements Parcelable {
    public static final Parcelable.Creator<PlayerParam> CREATOR = new Parcelable.Creator<PlayerParam>() { // from class: X.0zxw
        @Override // android.os.Parcelable.Creator
        public final PlayerParam[] newArray(int i) {
            return new PlayerParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PlayerParam createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PlayerParam(parcel.readString(), parcel.readString());
        }
    };
    public final String mainPlayerProxyNamespace;
    public final String subPlayerProxyNamespace;

    public final PlayerParam copy(String str, String str2) {
        return new PlayerParam(str, str2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlayerParam)) {
            return false;
        }
        PlayerParam playerParam = (PlayerParam) obj;
        return Intrinsics.areEqual(this.mainPlayerProxyNamespace, playerParam.mainPlayerProxyNamespace) && Intrinsics.areEqual(this.subPlayerProxyNamespace, playerParam.subPlayerProxyNamespace);
    }

    public int hashCode() {
        String str = this.mainPlayerProxyNamespace;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subPlayerProxyNamespace;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerParam(mainPlayerProxyNamespace=");
        sb.append(this.mainPlayerProxyNamespace);
        sb.append(", subPlayerProxyNamespace=");
        sb.append(this.subPlayerProxyNamespace);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.mainPlayerProxyNamespace);
        dest.writeString(this.subPlayerProxyNamespace);
    }

    public final String getMainPlayerProxyNamespace() {
        return this.mainPlayerProxyNamespace;
    }

    public final String getSubPlayerProxyNamespace() {
        return this.subPlayerProxyNamespace;
    }

    public PlayerParam() {
        this(null, null);
    }

    public PlayerParam(String str, String str2) {
        this.mainPlayerProxyNamespace = str;
        this.subPlayerProxyNamespace = str2;
    }
}
