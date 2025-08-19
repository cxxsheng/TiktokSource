package com.huawei.hms.kit.awareness.a.a;

import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.kit.awareness.status.BluetoothStatus;

/* loaded from: classes46.dex */
public class l extends f {
    public static final Parcelable.Creator<l> CREATOR = new Parcelable.Creator<l>() { // from class: com.huawei.hms.kit.awareness.a.a.l.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public l createFromParcel(Parcel parcel) {
            return new l(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public l[] newArray(int i) {
            return new l[i];
        }
    };
    public final com.huawei.hms.kit.awareness.b.j a;

    public l(int i) {
        this.a = new com.huawei.hms.kit.awareness.b.j(i);
    }

    public l(Parcel parcel) {
        super(parcel);
        this.a = (com.huawei.hms.kit.awareness.b.j) parcel.readParcelable(com.huawei.hms.kit.awareness.b.j.class.getClassLoader());
        a(parcel.readInt());
    }

    public BluetoothStatus a() {
        return this.a;
    }

    @Override // com.huawei.hms.kit.awareness.a.a.f, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.huawei.hms.kit.awareness.a.a.f, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.a, i);
        parcel.writeInt(c());
    }
}
