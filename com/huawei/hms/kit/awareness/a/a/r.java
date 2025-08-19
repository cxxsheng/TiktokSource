package com.huawei.hms.kit.awareness.a.a;

import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.kit.awareness.status.DarkModeStatus;

/* loaded from: classes46.dex */
public class r extends f {
    public static final Parcelable.Creator<r> CREATOR = new Parcelable.Creator<r>() { // from class: com.huawei.hms.kit.awareness.a.a.r.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public r createFromParcel(Parcel parcel) {
            return new r(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public r[] newArray(int i) {
            return new r[i];
        }
    };
    public final com.huawei.hms.kit.awareness.b.n a;

    public r(int i) {
        this.a = new com.huawei.hms.kit.awareness.b.n(i);
    }

    public r(Parcel parcel) {
        super(parcel);
        this.a = (com.huawei.hms.kit.awareness.b.n) parcel.readParcelable(com.huawei.hms.kit.awareness.b.n.class.getClassLoader());
        a(parcel.readInt());
    }

    public DarkModeStatus a() {
        return this.a;
    }

    @Override // com.huawei.hms.kit.awareness.a.a.f, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.a, i);
        parcel.writeInt(c());
    }
}
