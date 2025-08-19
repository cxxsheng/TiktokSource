package com.bytedance.live.photoviewer.photoviewer;

import X.C834290WhM;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.live.photoviewer.photoviewer.PVMediaModel;

/* loaded from: classes14.dex */
public final class PVMediaModel implements Parcelable {
    public static final C834290WhM CREATOR = new Parcelable.Creator<PVMediaModel>() { // from class: X.0WhM
        @Override // android.os.Parcelable.Creator
        public final PVMediaModel[] newArray(int i) {
            return new PVMediaModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PVMediaModel createFromParcel(Parcel parcel) {
            return new PVMediaModel(parcel.readString(), parcel.readInt(), parcel.readLong());
        }
    };
    public final String a;
    public final int b;
    public final long c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public /* synthetic */ PVMediaModel(String str, int i) {
        this(str, i, 0L);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeInt(this.b);
        parcel.writeLong(this.c);
    }

    public PVMediaModel(String str, int i, long j) {
        this.a = str;
        this.b = i;
        this.c = j;
    }
}
