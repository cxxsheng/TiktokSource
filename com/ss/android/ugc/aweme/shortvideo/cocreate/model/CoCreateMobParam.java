package com.ss.android.ugc.aweme.shortvideo.cocreate.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoCreateMobParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CoCreateMobParam implements Parcelable {
    public static final Parcelable.Creator<CoCreateMobParam> CREATOR = new Parcelable.Creator<CoCreateMobParam>() { // from class: X.0GnR
        @Override // android.os.Parcelable.Creator
        public final CoCreateMobParam[] newArray(int i) {
            return new CoCreateMobParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CoCreateMobParam createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new CoCreateMobParam(string, string2, string3, string4, numValueOf);
        }
    };
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Integer e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoCreateMobParam)) {
            return false;
        }
        CoCreateMobParam coCreateMobParam = (CoCreateMobParam) obj;
        return Intrinsics.areEqual(this.a, coCreateMobParam.a) && Intrinsics.areEqual(this.b, coCreateMobParam.b) && Intrinsics.areEqual(this.c, coCreateMobParam.c) && Intrinsics.areEqual(this.d, coCreateMobParam.d) && Intrinsics.areEqual(this.e, coCreateMobParam.e);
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
        Integer num = this.e;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoCreateMobParam(enterFrom=");
        sb.append(this.a);
        sb.append(", shootWay=");
        sb.append(this.b);
        sb.append(", creationId=");
        sb.append(this.c);
        sb.append(", contentType=");
        sb.append(this.d);
        sb.append(", awemeType=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeString(this.c);
        dest.writeString(this.d);
        Integer num = this.e;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
    }

    public /* synthetic */ CoCreateMobParam(String str, String str2, String str3) {
        this("video_post_page", str, str2, str3, -1);
    }

    public CoCreateMobParam(String str, String str2, String str3, String str4, Integer num) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = num;
    }
}
