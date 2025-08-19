package com.ss.android.vesdk;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.vesdk.ROTATE_DEGREE;

/* loaded from: classes10.dex */
public enum ROTATE_DEGREE implements Parcelable {
    ROTATE_NONE,
    ROTATE_90,
    ROTATE_180,
    ROTATE_270;

    public static final Parcelable.Creator<ROTATE_DEGREE> CREATOR = new Parcelable.Creator<ROTATE_DEGREE>() { // from class: X.0Rxx
        @Override // android.os.Parcelable.Creator
        public final ROTATE_DEGREE[] newArray(int i) {
            return new ROTATE_DEGREE[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ROTATE_DEGREE createFromParcel(Parcel parcel) {
            return ROTATE_DEGREE.values()[parcel.readInt()];
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static int[] toIntArray(ROTATE_DEGREE[] rotate_degreeArr) {
        if (rotate_degreeArr == null) {
            return null;
        }
        int length = rotate_degreeArr.length;
        int[] iArr = new int[rotate_degreeArr.length];
        for (int i = 0; i < length; i++) {
            ROTATE_DEGREE rotate_degree = rotate_degreeArr[i];
            if (rotate_degree == null) {
                iArr[i] = 0;
            } else {
                iArr[i] = rotate_degree.ordinal();
            }
        }
        return iArr;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(ordinal());
    }
}
