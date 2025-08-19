package com.ss.android.ugc.aweme.account.business.integration.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.business.integration.bean.ShareInfo;
import com.ss.android.ugc.aweme.account.shared.writer.PhoneInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ShareInfo implements Parcelable {
    public static final Parcelable.Creator<ShareInfo> CREATOR = new Parcelable.Creator<ShareInfo>() { // from class: X.0VEA
        @Override // android.os.Parcelable.Creator
        public final ShareInfo[] newArray(int i) {
            return new ShareInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ShareInfo createFromParcel(Parcel parcel) {
            PhoneInfo phoneInfoCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            if (parcel.readInt() == 0) {
                phoneInfoCreateFromParcel = null;
            } else {
                phoneInfoCreateFromParcel = PhoneInfo.CREATOR.createFromParcel(parcel);
            }
            return new ShareInfo(i, i2, string, string2, string3, string4, string5, phoneInfoCreateFromParcel);
        }
    };
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final PhoneInfo h;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareInfo)) {
            return false;
        }
        ShareInfo shareInfo = (ShareInfo) obj;
        return this.a == shareInfo.a && this.b == shareInfo.b && Intrinsics.areEqual(this.c, shareInfo.c) && Intrinsics.areEqual(this.d, shareInfo.d) && Intrinsics.areEqual(this.e, shareInfo.e) && Intrinsics.areEqual(this.f, shareInfo.f) && Intrinsics.areEqual(this.g, shareInfo.g) && Intrinsics.areEqual(this.h, shareInfo.h);
    }

    public final int hashCode() {
        int i = ((this.a * 31) + this.b) * 31;
        String str = this.c;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.g;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        PhoneInfo phoneInfo = this.h;
        return iHashCode5 + (phoneInfo != null ? phoneInfo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareInfo(accountType=");
        sb.append(this.a);
        sb.append(", isLogin=");
        sb.append(this.b);
        sb.append(", customErrorMessage=");
        sb.append(this.c);
        sb.append(", userSession=");
        sb.append(this.d);
        sb.append(", fromInstallId=");
        sb.append(this.e);
        sb.append(", errMsg=");
        sb.append(this.f);
        sb.append(", accountExtra=");
        sb.append(this.g);
        sb.append(", phoneInfo=");
        sb.append(this.h);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a);
        dest.writeInt(this.b);
        dest.writeString(this.c);
        dest.writeString(this.d);
        dest.writeString(this.e);
        dest.writeString(this.f);
        dest.writeString(this.g);
        PhoneInfo phoneInfo = this.h;
        if (phoneInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            phoneInfo.writeToParcel(dest, i);
        }
    }

    public ShareInfo() {
        this(0, 0, null, null, null, null, null, null);
    }

    public ShareInfo(int i, int i2, String str, String str2, String str3, String str4, String str5, PhoneInfo phoneInfo) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = phoneInfo;
    }
}
