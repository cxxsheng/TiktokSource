package com.ss.android.ugc.aweme.account.business.trusted;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod;
import com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvFragmentConfig;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class TrustedEnvFragmentConfig implements Parcelable {
    public static final Parcelable.Creator<TrustedEnvFragmentConfig> CREATOR = new Parcelable.Creator<TrustedEnvFragmentConfig>() { // from class: X.0VDU
        @Override // android.os.Parcelable.Creator
        public final TrustedEnvFragmentConfig[] newArray(int i) {
            return new TrustedEnvFragmentConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TrustedEnvFragmentConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TrustedEnvFragmentConfig(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), (BaseLoginMethod) parcel.readParcelable(TrustedEnvFragmentConfig.class.getClassLoader()));
        }
    };
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final BaseLoginMethod e;
    public boolean f;

    public final Object[] LIZ() {
        return new Object[]{this.a, this.b, this.c, this.d, this.e};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TrustedEnvFragmentConfig) {
            return CheckNpe.checkEqual(((TrustedEnvFragmentConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TrustedEnvFragmentConfig:%s,%s,%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeString(this.c);
        dest.writeString(this.d);
        dest.writeParcelable(this.e, i);
    }

    public TrustedEnvFragmentConfig(String secUid, String username, String avatarUrl, String dTicket, BaseLoginMethod lastLoginMethod) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
        Intrinsics.checkNotNullParameter(dTicket, "dTicket");
        Intrinsics.checkNotNullParameter(lastLoginMethod, "lastLoginMethod");
        this.a = secUid;
        this.b = username;
        this.c = avatarUrl;
        this.d = dTicket;
        this.e = lastLoginMethod;
    }
}
