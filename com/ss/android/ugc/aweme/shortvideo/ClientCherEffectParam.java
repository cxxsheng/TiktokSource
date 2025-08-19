package com.ss.android.ugc.aweme.shortvideo;

import X.C714410RtU;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.ClientCherEffectParam;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ClientCherEffectParam implements Serializable, Parcelable {
    public static final C714410RtU CREATOR = new Parcelable.Creator<ClientCherEffectParam>() { // from class: X.0RtU
        @Override // android.os.Parcelable.Creator
        public final ClientCherEffectParam[] newArray(int i) {
            return new ClientCherEffectParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ClientCherEffectParam createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ClientCherEffectParam(parcel);
        }
    };

    @SerializedName("duration")
    public double[] duration;

    @SerializedName("matrix")
    public String[] matrix;

    @SerializedName("segUseCher")
    public boolean[] segUseCher;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final double[] getDuration() {
        return this.duration;
    }

    public final String[] getMatrix() {
        return this.matrix;
    }

    public final boolean[] getSegUseCher() {
        return this.segUseCher;
    }

    public ClientCherEffectParam() {
        this(null, null, null);
    }

    public final void setDuration(double[] dArr) {
        this.duration = dArr;
    }

    public final void setMatrix(String[] strArr) {
        this.matrix = strArr;
    }

    public final void setSegUseCher(boolean[] zArr) {
        this.segUseCher = zArr;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ClientCherEffectParam(Parcel parcel) {
        this(parcel.createStringArray(), parcel.createDoubleArray(), parcel.createBooleanArray());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeStringArray(this.matrix);
        parcel.writeDoubleArray(this.duration);
        parcel.writeBooleanArray(this.segUseCher);
    }

    public ClientCherEffectParam(String[] strArr, double[] dArr, boolean[] zArr) {
        this.matrix = strArr;
        this.duration = dArr;
        this.segUseCher = zArr;
    }
}
