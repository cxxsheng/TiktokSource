package com.ss.android.ugc.tools.clientai;

import O.O;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.tools.clientai.ClientAiPredictResult;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ClientAiPredictResult implements Parcelable {
    public static final Parcelable.Creator<ClientAiPredictResult> CREATOR = new Parcelable.Creator<ClientAiPredictResult>() { // from class: X.0TIY
        @Override // android.os.Parcelable.Creator
        public final ClientAiPredictResult[] newArray(int i) {
            return new ClientAiPredictResult[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ClientAiPredictResult createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            boolean z2 = true;
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() == 0) {
                z2 = false;
            }
            return new ClientAiPredictResult(string, z, z2, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };
    public final String a;
    public final boolean b;
    public boolean c;
    public final String d;
    public final String e;
    public final String f;
    public final int g;
    public final long h;
    public final String i;
    public final String j;
    public final String k;
    public String l;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClientAiPredictResult)) {
            return false;
        }
        ClientAiPredictResult clientAiPredictResult = (ClientAiPredictResult) obj;
        return Intrinsics.areEqual(this.a, clientAiPredictResult.a) && this.b == clientAiPredictResult.b && this.c == clientAiPredictResult.c && Intrinsics.areEqual(this.d, clientAiPredictResult.d) && Intrinsics.areEqual(this.e, clientAiPredictResult.e) && Intrinsics.areEqual(this.f, clientAiPredictResult.f) && this.g == clientAiPredictResult.g && this.h == clientAiPredictResult.h && Intrinsics.areEqual(this.i, clientAiPredictResult.i) && Intrinsics.areEqual(this.j, clientAiPredictResult.j) && Intrinsics.areEqual(this.k, clientAiPredictResult.k) && Intrinsics.areEqual(this.l, clientAiPredictResult.l);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.a.hashCode() * 31) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237)) * 31) + this.d.hashCode()) * 31;
        String str = this.e;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.g) * 31;
        long j = this.h;
        int i = (iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31;
        String str3 = this.i;
        int iHashCode4 = (i + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.j;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.k;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.l;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        return O.C("ClientAiPredictResult(modelName=", this.a, ", predictBehavior=", Boolean.valueOf(this.b), ", realBehavior=", Boolean.valueOf(this.c), ", modelVersion=", this.d, ", modelInput=", this.e, ", modelOutput=", this.f, ", errorCode=", Integer.valueOf(this.g), ", duration=", Long.valueOf(this.h), ", creationId=", this.i, ", enterFrom=", this.j, ", shootWay=", this.k, ", shootEnterFrom=", this.l, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeInt(this.b ? 1 : 0);
        dest.writeInt(this.c ? 1 : 0);
        dest.writeString(this.d);
        dest.writeString(this.e);
        dest.writeString(this.f);
        dest.writeInt(this.g);
        dest.writeLong(this.h);
        dest.writeString(this.i);
        dest.writeString(this.j);
        dest.writeString(this.k);
        dest.writeString(this.l);
    }

    public /* synthetic */ ClientAiPredictResult(boolean z, String str, String str2, String str3, int i, long j, String str4, String str5, String str6) {
        this("tools_music_predict", z, false, str, str2, str3, i, j, str4, str5, str6, null);
    }

    public ClientAiPredictResult(String modelName, boolean z, boolean z2, String modelVersion, String str, String str2, int i, long j, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(modelVersion, "modelVersion");
        this.a = modelName;
        this.b = z;
        this.c = z2;
        this.d = modelVersion;
        this.e = str;
        this.f = str2;
        this.g = i;
        this.h = j;
        this.i = str3;
        this.j = str4;
        this.k = str5;
        this.l = str6;
    }
}
