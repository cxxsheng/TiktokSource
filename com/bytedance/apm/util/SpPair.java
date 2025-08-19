package com.bytedance.apm.util;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.apm.util.SpPair;

/* loaded from: classes3.dex */
public class SpPair implements Parcelable {
    public static final Parcelable.Creator<SpPair> CREATOR = new Parcelable.Creator<SpPair>() { // from class: X.0HBN
        @Override // android.os.Parcelable.Creator
        public final SpPair[] newArray(int i) {
            return new SpPair[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SpPair createFromParcel(Parcel parcel) {
            return new SpPair(parcel);
        }
    };
    public final String a;
    public final Object b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public SpPair(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readValue(getClass().getClassLoader());
    }

    public SpPair(String str, Object obj) {
        this.a = str;
        this.b = obj;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeValue(this.b);
    }
}
