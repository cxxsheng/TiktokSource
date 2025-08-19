package com.ss.android.ugc.aweme.user.trusted;

import X.C0VEI;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.user.trusted.TrustUserResponseModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class TrustUserResponseModel implements Parcelable {
    public static final Parcelable.Creator<TrustUserResponseModel> CREATOR = new Parcelable.Creator<TrustUserResponseModel>() { // from class: X.0VE5
        @Override // android.os.Parcelable.Creator
        public final TrustUserResponseModel[] newArray(int i) {
            return new TrustUserResponseModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TrustUserResponseModel createFromParcel(Parcel parcel) {
            Long lValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            return new TrustUserResponseModel(string, lValueOf, parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("sec_user_id")
    public final String a;

    @SerializedName("last_login_time")
    public Long b;

    @SerializedName("screen_name")
    public final String c;

    @SerializedName("avatar_url")
    public final String d;

    @SerializedName("cached_at")
    public long e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrustUserResponseModel)) {
            return false;
        }
        TrustUserResponseModel trustUserResponseModel = (TrustUserResponseModel) obj;
        return Intrinsics.areEqual(this.a, trustUserResponseModel.a) && Intrinsics.areEqual(this.b, trustUserResponseModel.b) && Intrinsics.areEqual(this.c, trustUserResponseModel.c) && Intrinsics.areEqual(this.d, trustUserResponseModel.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TrustUserResponseModel(secUid=");
        sb.append(this.a);
        sb.append(", lastLoginTimeInSeconds=");
        sb.append(this.b);
        sb.append(", username=");
        sb.append(this.c);
        sb.append(", avatarUrl=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        Long l = this.b;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        dest.writeString(this.c);
        dest.writeString(this.d);
    }

    public final String LIZIZ() {
        return this.d;
    }

    public final Long LIZJ() {
        return this.b;
    }

    public final String LIZLLL() {
        return this.a;
    }

    public final String LJ() {
        return this.c;
    }

    public TrustUserResponseModel() {
        this(null, null, null, null);
    }

    public final boolean LIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.e;
        if (j != 0 && jCurrentTimeMillis <= j + C0VEI.LIZ) {
            return false;
        }
        return true;
    }

    public final boolean LJII() {
        String str;
        String str2;
        String str3;
        Long l = this.b;
        if (l == null || l.longValue() == 0 || (str = this.a) == null || str.length() <= 0 || (str2 = this.d) == null || str2.length() <= 0 || (str3 = this.c) == null || str3.length() <= 0) {
            return false;
        }
        return true;
    }

    public final void LJFF(long j) {
        this.e = j;
    }

    public final void LJI(Long l) {
        this.b = l;
    }

    public TrustUserResponseModel(String str, Long l, String str2, String str3) {
        this.a = str;
        this.b = l;
        this.c = str2;
        this.d = str3;
    }
}
