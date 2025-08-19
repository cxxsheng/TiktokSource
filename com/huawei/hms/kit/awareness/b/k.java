package com.huawei.hms.kit.awareness.b;

import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.kit.awareness.status.CapabilityStatus;
import java.util.Arrays;

/* loaded from: classes46.dex */
public class k implements Parcelable, CapabilityStatus {
    public static final Parcelable.Creator<k> CREATOR = new Parcelable.Creator<k>() { // from class: com.huawei.hms.kit.awareness.b.k.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public k createFromParcel(Parcel parcel) {
            return new k(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public k[] newArray(int i) {
            return new k[i];
        }
    };
    public final int[] a;

    public k() {
        this.a = new int[0];
    }

    public k(Parcel parcel) {
        int i = parcel.readInt();
        if (i <= 0 || i > 100) {
            this.a = new int[0];
            return;
        }
        int[] iArr = new int[i];
        this.a = iArr;
        parcel.readIntArray(iArr);
    }

    public k(int[] iArr) {
        this.a = Arrays.copyOf(iArr, iArr.length);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.huawei.hms.kit.awareness.status.CapabilityStatus
    public int[] getCapabilities() {
        int[] iArr = this.a;
        return Arrays.copyOf(iArr, iArr.length);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.length);
        parcel.writeIntArray(this.a);
    }
}
