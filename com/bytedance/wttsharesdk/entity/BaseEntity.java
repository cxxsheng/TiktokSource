package com.bytedance.wttsharesdk.entity;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes38.dex */
public abstract class BaseEntity implements Parcelable {
    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
    }

    public BaseEntity() {
    }

    public BaseEntity(Parcel parcel) {
    }
}
