package com.ss.android.ugc.aweme.account.business.integration.bean;

import X.C0VDV;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.business.integration.bean.IntegratedUser;
import com.ss.android.ugc.aweme.account.business.integration.bean.ShareInfo;
import com.ss.android.ugc.aweme.account.business.integration.bean.TrustedInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class IntegratedUser implements Parcelable {
    public final String a;
    public final String b;
    public final String c;
    public final TrustedInfo d;
    public ShareInfo e;
    public boolean f;
    public static final C0VDV g = new Object() { // from class: X.0VDV
    };
    public static final Parcelable.Creator<IntegratedUser> CREATOR = new Parcelable.Creator<IntegratedUser>() { // from class: X.0VDS
        @Override // android.os.Parcelable.Creator
        public final IntegratedUser[] newArray(int i) {
            return new IntegratedUser[i];
        }

        @Override // android.os.Parcelable.Creator
        public final IntegratedUser createFromParcel(Parcel parcel) {
            TrustedInfo trustedInfoCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            ShareInfo shareInfoCreateFromParcel = null;
            if (parcel.readInt() == 0) {
                trustedInfoCreateFromParcel = null;
            } else {
                trustedInfoCreateFromParcel = TrustedInfo.CREATOR.createFromParcel(parcel);
            }
            TrustedInfo trustedInfo = trustedInfoCreateFromParcel;
            if (parcel.readInt() != 0) {
                shareInfoCreateFromParcel = ShareInfo.CREATOR.createFromParcel(parcel);
            }
            return new IntegratedUser(string, string2, string3, trustedInfo, shareInfoCreateFromParcel);
        }
    };

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IntegratedUser)) {
            return false;
        }
        IntegratedUser integratedUser = (IntegratedUser) obj;
        return Intrinsics.areEqual(this.a, integratedUser.a) && Intrinsics.areEqual(this.b, integratedUser.b) && Intrinsics.areEqual(this.c, integratedUser.c) && Intrinsics.areEqual(this.d, integratedUser.d) && Intrinsics.areEqual(this.e, integratedUser.e);
    }

    public final int hashCode() {
        int iHashCode = ((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31;
        TrustedInfo trustedInfo = this.d;
        int iHashCode2 = (iHashCode + (trustedInfo == null ? 0 : trustedInfo.hashCode())) * 31;
        ShareInfo shareInfo = this.e;
        return iHashCode2 + (shareInfo != null ? shareInfo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IntegratedUser(secUid=");
        sb.append(this.a);
        sb.append(", userName=");
        sb.append(this.b);
        sb.append(", avatarUrl=");
        sb.append(this.c);
        sb.append(", trustedInfo=");
        sb.append(this.d);
        sb.append(", shareInfo=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeString(this.c);
        TrustedInfo trustedInfo = this.d;
        if (trustedInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            trustedInfo.writeToParcel(dest, i);
        }
        ShareInfo shareInfo = this.e;
        if (shareInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            shareInfo.writeToParcel(dest, i);
        }
    }

    public final boolean LIZ() {
        if (this.e != null) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ() {
        if (this.d != null) {
            return true;
        }
        return false;
    }

    public IntegratedUser(String secUid, String userName, String avatarUrl, TrustedInfo trustedInfo, ShareInfo shareInfo) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(userName, "userName");
        Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
        this.a = secUid;
        this.b = userName;
        this.c = avatarUrl;
        this.d = trustedInfo;
        this.e = shareInfo;
    }

    public /* synthetic */ IntegratedUser(String str, String str2, String str3, TrustedInfo trustedInfo, ShareInfo shareInfo, int i) {
        this(str, str2, str3, (i & 8) != 0 ? null : trustedInfo, (i & 16) == 0 ? shareInfo : null);
    }
}
