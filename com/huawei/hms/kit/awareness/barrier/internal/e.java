package com.huawei.hms.kit.awareness.barrier.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.ArrayMap;
import com.huawei.hms.kit.awareness.barrier.BarrierStatus;
import com.huawei.hms.kit.awareness.barrier.BarrierStatusMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes43.dex */
public class e implements Parcelable, BarrierStatusMap {
    public static final Parcelable.Creator<e> CREATOR = new Parcelable.Creator<e>() { // from class: com.huawei.hms.kit.awareness.barrier.internal.e.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e createFromParcel(Parcel parcel) {
            return new e(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e[] newArray(int i) {
            return new e[i];
        }
    };
    public final Map<String, d> a;

    public e() {
        this.a = new ArrayMap();
    }

    public e(Parcel parcel) {
        ArrayMap arrayMap = new ArrayMap();
        this.a = arrayMap;
        parcel.readMap(arrayMap, d.class.getClassLoader());
    }

    public static e a() {
        return new e();
    }

    public void a(String str, d dVar) {
        this.a.put(str, dVar);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.BarrierStatusMap
    public Set<String> getBarrierLabels() {
        return this.a.keySet();
    }

    @Override // com.huawei.hms.kit.awareness.barrier.BarrierStatusMap
    public BarrierStatus getBarrierStatus(String str) {
        return this.a.get(str);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeMap(this.a);
    }
}
