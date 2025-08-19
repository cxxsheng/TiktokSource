package com.ss.android.ugc.aweme.tools.infini.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniALsBridgeParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class InfiniALsBridgeParams implements Parcelable {
    public static final Parcelable.Creator<InfiniALsBridgeParams> CREATOR = new Parcelable.Creator<InfiniALsBridgeParams>() { // from class: X.0RzS
        @Override // android.os.Parcelable.Creator
        public final InfiniALsBridgeParams[] newArray(int i) {
            return new InfiniALsBridgeParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniALsBridgeParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InfiniALsBridgeParams((CreationData) parcel.readParcelable(InfiniALsBridgeParams.class.getClassLoader()));
        }
    };
    public CreationData a;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.a, i);
    }

    public CreationData LIZ() {
        return this.a;
    }

    public void LIZIZ(CreationData creationData) {
        this.a = creationData;
    }

    public InfiniALsBridgeParams(CreationData creationData) {
        this.a = creationData;
    }
}
