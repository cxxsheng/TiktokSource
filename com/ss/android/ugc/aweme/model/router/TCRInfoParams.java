package com.ss.android.ugc.aweme.model.router;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.model.router.TCRInfoParams;
import com.ss.android.ugc.aweme.model.router.TCRMatchInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class TCRInfoParams implements Parcelable {
    public static final Parcelable.Creator<TCRInfoParams> CREATOR = new Parcelable.Creator<TCRInfoParams>() { // from class: X.0vng
        @Override // android.os.Parcelable.Creator
        public final TCRInfoParams[] newArray(int i) {
            return new TCRInfoParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TCRInfoParams createFromParcel(Parcel parcel) {
            TCRMatchInfo tCRMatchInfoCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            long j = parcel.readLong();
            if (parcel.readInt() == 0) {
                tCRMatchInfoCreateFromParcel = null;
            } else {
                tCRMatchInfoCreateFromParcel = TCRMatchInfo.CREATOR.createFromParcel(parcel);
            }
            return new TCRInfoParams(j, tCRMatchInfoCreateFromParcel);
        }
    };

    @SerializedName("current")
    public long a;

    @SerializedName("tcr_match_info")
    public final TCRMatchInfo b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TCRInfoParams)) {
            return false;
        }
        TCRInfoParams tCRInfoParams = (TCRInfoParams) obj;
        return this.a == tCRInfoParams.a && Intrinsics.areEqual(this.b, tCRInfoParams.b);
    }

    public final int hashCode() {
        long j = this.a;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        TCRMatchInfo tCRMatchInfo = this.b;
        return i + (tCRMatchInfo == null ? 0 : tCRMatchInfo.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TCRInfoParams(currentTime=");
        sb.append(this.a);
        sb.append(", tcrMatchInfo=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.a);
        TCRMatchInfo tCRMatchInfo = this.b;
        if (tCRMatchInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            tCRMatchInfo.writeToParcel(dest, i);
        }
    }

    public TCRInfoParams() {
        this(0L, null);
    }

    public final void LIZ(long j) {
        this.a = j;
    }

    public TCRInfoParams(long j, TCRMatchInfo tCRMatchInfo) {
        this.a = j;
        this.b = tCRMatchInfo;
    }
}
