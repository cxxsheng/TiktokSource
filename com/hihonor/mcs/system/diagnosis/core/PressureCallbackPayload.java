package com.hihonor.mcs.system.diagnosis.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.hihonor.mcs.system.diagnosis.core.pressure.PressurePayload;

/* loaded from: classes36.dex */
public class PressureCallbackPayload implements Parcelable {
    public static final Parcelable.Creator<PressureCallbackPayload> CREATOR = new Parcelable.Creator<PressureCallbackPayload>() { // from class: com.hihonor.mcs.system.diagnosis.core.PressureCallbackPayload.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PressureCallbackPayload createFromParcel(Parcel parcel) {
            return new PressureCallbackPayload(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PressureCallbackPayload[] newArray(int i) {
            return new PressureCallbackPayload[i];
        }
    };
    public PressurePayload pressurePayload;

    public PressureCallbackPayload() {
    }

    public PressureCallbackPayload(Parcel parcel) {
        this.pressurePayload = (PressurePayload) parcel.readParcelable(PressurePayload.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PressurePayload getPressurePayload() {
        return this.pressurePayload;
    }

    public void readFromParcel(Parcel parcel) {
        this.pressurePayload = (PressurePayload) parcel.readParcelable(PressurePayload.class.getClassLoader());
    }

    public void setPressurePayload(PressurePayload pressurePayload) {
        this.pressurePayload = pressurePayload;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.pressurePayload, i);
    }
}
