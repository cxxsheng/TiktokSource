package com.ss.android.ugc.aweme.shortvideo.payment;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.payment.NLEPreviewData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class NLEPreviewData implements Parcelable {
    public static final Parcelable.Creator<NLEPreviewData> CREATOR = new Parcelable.Creator<NLEPreviewData>() { // from class: X.0TxM
        @Override // android.os.Parcelable.Creator
        public final NLEPreviewData[] newArray(int i) {
            return new NLEPreviewData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NLEPreviewData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new NLEPreviewData(parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt());
        }
    };
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public NLEPreviewData() {
        this(null, 15);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NLEPreviewData)) {
            return false;
        }
        NLEPreviewData nLEPreviewData = (NLEPreviewData) obj;
        return Intrinsics.areEqual(this.a, nLEPreviewData.a) && Intrinsics.areEqual(this.b, nLEPreviewData.b) && this.c == nLEPreviewData.c && this.d == nLEPreviewData.d;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NLEPreviewData(creationId=");
        sb.append(this.a);
        sb.append(", nleData=");
        sb.append(this.b);
        sb.append(", videoWidth=");
        sb.append(this.c);
        sb.append(", videoHeight=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeInt(this.c);
        dest.writeInt(this.d);
    }

    public /* synthetic */ NLEPreviewData(String str, int i) {
        this(null, (i & 2) != 0 ? null : str, 0, 0);
    }

    public NLEPreviewData(String str, String str2, int i, int i2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }
}
