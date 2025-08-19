package com.ss.android.ugc.aweme.shortvideo;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.ExtraSession;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ExtraSession implements Parcelable {
    public static final Parcelable.Creator<ExtraSession> CREATOR = new Parcelable.Creator<ExtraSession>() { // from class: X.0RaE
        @Override // android.os.Parcelable.Creator
        public final ExtraSession[] newArray(int i) {
            return new ExtraSession[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ExtraSession createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ExtraSession(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };
    public String a;
    public final String b;
    public String c;
    public final String d;
    public String e;
    public String f;
    public String g;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExtraSession)) {
            return false;
        }
        ExtraSession extraSession = (ExtraSession) obj;
        return Intrinsics.areEqual(this.a, extraSession.a) && Intrinsics.areEqual(this.b, extraSession.b) && Intrinsics.areEqual(this.c, extraSession.c) && Intrinsics.areEqual(this.d, extraSession.d) && Intrinsics.areEqual(this.e, extraSession.e) && Intrinsics.areEqual(this.f, extraSession.f) && Intrinsics.areEqual(this.g, extraSession.g);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.g;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtraSession(mainBusinessData=");
        sb.append(this.a);
        sb.append(", socialData=");
        sb.append(this.b);
        sb.append(", poiData=");
        sb.append(this.c);
        sb.append(", commerceData=");
        sb.append(this.d);
        sb.append(", ugData=");
        sb.append(this.e);
        sb.append(", techData=");
        sb.append(this.f);
        sb.append(", globalData=");
        sb.append(this.g);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeString(this.c);
        dest.writeString(this.d);
        dest.writeString(this.e);
        dest.writeString(this.f);
        dest.writeString(this.g);
    }

    public ExtraSession() {
        this(null, null, null, null, null, null, null);
    }

    public ExtraSession(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
    }
}
