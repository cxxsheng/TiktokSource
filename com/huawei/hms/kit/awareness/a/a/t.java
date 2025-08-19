package com.huawei.hms.kit.awareness.a.a;

import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.kit.awareness.status.WifiStatus;

/* loaded from: classes46.dex */
public class t extends f {
    public final com.huawei.hms.kit.awareness.b.p b;
    public static final com.huawei.hms.kit.awareness.b.p a = new com.huawei.hms.kit.awareness.b.p();
    public static final Parcelable.Creator<t> CREATOR = new Parcelable.Creator<t>() { // from class: com.huawei.hms.kit.awareness.a.a.t.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public t createFromParcel(Parcel parcel) {
            return new t(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public t[] newArray(int i) {
            return new t[i];
        }
    };

    public t(Parcel parcel) {
        super(parcel);
        com.huawei.hms.kit.awareness.b.p pVar = (com.huawei.hms.kit.awareness.b.p) parcel.readParcelable(com.huawei.hms.kit.awareness.b.p.class.getClassLoader());
        this.b = pVar == null ? a : pVar;
        a(parcel.readInt());
    }

    public t(com.huawei.hms.kit.awareness.b.p pVar) {
        this.b = pVar;
    }

    public WifiStatus a() {
        return this.b;
    }

    @Override // com.huawei.hms.kit.awareness.a.a.f, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.huawei.hms.kit.awareness.a.a.f, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.b, i);
        parcel.writeInt(c());
    }
}
