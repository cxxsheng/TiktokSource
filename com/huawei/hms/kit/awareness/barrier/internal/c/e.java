package com.huawei.hms.kit.awareness.barrier.internal.c;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes43.dex */
public final class e extends com.huawei.hms.kit.awareness.barrier.internal.d.f {
    public static final Parcelable.Creator<e> CREATOR = new Parcelable.Creator<e>() { // from class: com.huawei.hms.kit.awareness.barrier.internal.c.e.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e createFromParcel(Parcel parcel) {
            return new e();
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e[] newArray(int i) {
            return new e[i];
        }
    };

    public static final class a {
        public static final e a = new e();
    }

    public e() {
    }

    public static com.huawei.hms.kit.awareness.barrier.internal.d.f a() {
        return a.a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.d.f
    public boolean g() {
        return false;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
    }
}
