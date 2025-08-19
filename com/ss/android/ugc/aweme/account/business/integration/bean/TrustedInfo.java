package com.ss.android.ugc.aweme.account.business.integration.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod;
import com.ss.android.ugc.aweme.account.business.integration.bean.TrustedInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class TrustedInfo implements Parcelable {
    public static final Parcelable.Creator<TrustedInfo> CREATOR = new Parcelable.Creator<TrustedInfo>() { // from class: X.0VDT
        @Override // android.os.Parcelable.Creator
        public final TrustedInfo[] newArray(int i) {
            return new TrustedInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TrustedInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TrustedInfo(parcel.readString(), (BaseLoginMethod) parcel.readParcelable(TrustedInfo.class.getClassLoader()));
        }
    };
    public final String a;
    public final BaseLoginMethod b;

    public final Object[] LIZ() {
        return new Object[]{this.a, this.b};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TrustedInfo) {
            return CheckNpe.checkEqual(((TrustedInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TrustedInfo:%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeParcelable(this.b, i);
    }

    public TrustedInfo(String trustDTicket, BaseLoginMethod lastLoginMethod) {
        Intrinsics.checkNotNullParameter(trustDTicket, "trustDTicket");
        Intrinsics.checkNotNullParameter(lastLoginMethod, "lastLoginMethod");
        this.a = trustDTicket;
        this.b = lastLoginMethod;
    }
}
