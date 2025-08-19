package com.ss.android.vesdk.settings;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.vesdk.settings.VEVideoEncodePreset;

/* loaded from: classes49.dex */
public enum VEVideoEncodePreset implements Parcelable {
    ENCODE_LEVEL_ULTRAFAST,
    ENCODE_LEVEL_SUPERFAST,
    ENCODE_LEVEL_VERYFAST,
    ENCODE_LEVEL_FASTER,
    ENCODE_LEVEL_FAST,
    ENCODE_LEVEL_MEDIUM,
    ENCODE_LEVEL_SLOW,
    ENCODE_LEVEL_SLOWER,
    ENCODE_LEVEL_VERYSLOW,
    ENCODE_LEVEL_PLACEBO;

    public static final Parcelable.Creator<VEVideoEncodePreset> CREATOR = new Parcelable.Creator<VEVideoEncodePreset>() { // from class: X.1IAg
        @Override // android.os.Parcelable.Creator
        public final VEVideoEncodePreset[] newArray(int i) {
            return new VEVideoEncodePreset[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEVideoEncodePreset createFromParcel(Parcel parcel) {
            return VEVideoEncodePreset.values()[parcel.readInt()];
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(ordinal());
    }
}
