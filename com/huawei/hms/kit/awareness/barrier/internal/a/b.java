package com.huawei.hms.kit.awareness.barrier.internal.a;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.kit.awareness.barrier.AwarenessBarrier;
import com.huawei.hms.kit.awareness.barrier.internal.b.f;
import com.huawei.hms.kit.awareness.barrier.internal.type.State;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes43.dex */
public class b extends c {
    public static final Parcelable.Creator<b> CREATOR = new Parcelable.Creator<b>() { // from class: com.huawei.hms.kit.awareness.barrier.internal.a.b.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public b[] newArray(int i) {
            return new b[i];
        }
    };
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final List<c> f8188m;
    public int n;
    public int o;

    public b(int i, Collection<AwarenessBarrier> collection) {
        this.n = 1;
        this.l = i;
        this.f8188m = new ArrayList();
        for (AwarenessBarrier awarenessBarrier : collection) {
            if (awarenessBarrier instanceof c) {
                c cVar = (c) awarenessBarrier;
                this.f8188m.add(cVar);
                this.n += cVar.p();
            }
        }
    }

    public b(int i, AwarenessBarrier... awarenessBarrierArr) {
        this.n = 1;
        this.l = i;
        this.f8188m = new ArrayList();
        for (AwarenessBarrier awarenessBarrier : awarenessBarrierArr) {
            if (awarenessBarrier instanceof c) {
                c cVar = (c) awarenessBarrier;
                this.f8188m.add(cVar);
                this.n += cVar.p();
                this.o += cVar.e();
            }
        }
    }

    public b(Parcel parcel) {
        super(parcel);
        this.n = 1;
        this.f8188m = new ArrayList();
        int i = parcel.readInt();
        if (i >= 200) {
            this.l = -1;
            return;
        }
        while (true) {
            i--;
            if (i < 0) {
                this.l = parcel.readInt();
                return;
            }
            c cVarCreateFromParcel = c.CREATOR.createFromParcel(parcel);
            if (cVarCreateFromParcel != null) {
                this.f8188m.add(cVarCreateFromParcel);
                this.n += cVarCreateFromParcel.p();
                this.o += cVarCreateFromParcel.e();
            }
        }
    }

    public static AwarenessBarrier a(int i, Collection<AwarenessBarrier> collection) {
        b bVar = new b(i, collection);
        if (bVar.j()) {
            return bVar;
        }
        throw new IllegalArgumentException("Circular reference in complex condition");
    }

    public static AwarenessBarrier a(int i, AwarenessBarrier... awarenessBarrierArr) {
        b bVar = new b(i, awarenessBarrierArr);
        if (bVar.j()) {
            return bVar;
        }
        throw new IllegalArgumentException("Circular reference in complex condition");
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public int a() {
        if (com.huawei.hms.kit.awareness.barrier.internal.f.c.a((Collection) this.f8188m)) {
            com.huawei.hms.kit.awareness.b.a.c.d("ComplexCondition", "Invalid barrier", new Object[0]);
            return 2;
        }
        int iA = d.a(this.f8188m.get(0));
        int i = this.l;
        int i2 = 1;
        if (i == 1) {
            while (iA != 2 && i2 < this.f8188m.size()) {
                iA = State.CC.and(iA, d.a(this.f8188m.get(i2)));
                i2++;
            }
            return iA;
        }
        if (i != 2) {
            if (i != 3) {
                return 2;
            }
            return State.CC.not(iA);
        }
        while (iA != 2 && i2 < this.f8188m.size()) {
            iA = State.CC.or(iA, d.a(this.f8188m.get(i2)));
            i2++;
        }
        return iA;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public int a(Context context) {
        if (com.huawei.hms.kit.awareness.barrier.internal.f.c.a((Collection) this.f8188m)) {
            com.huawei.hms.kit.awareness.b.a.c.c("ComplexCondition", "checkPermission()->list is empty, AWARENESS_REQUEST_ERROR", new Object[0]);
            return 10007;
        }
        Iterator<c> it = this.f8188m.iterator();
        while (it.hasNext()) {
            int iA = it.next().a(context);
            if (iA != 0) {
                return iA;
            }
        }
        return 0;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.e.b
    public void a(f fVar) {
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public int b(Context context) {
        if (com.huawei.hms.kit.awareness.barrier.internal.f.c.a((Collection) this.f8188m)) {
            com.huawei.hms.kit.awareness.b.a.c.c("ComplexCondition", "checkPermissionByContext()->list is empty, AWARENESS_REQUEST_ERROR", new Object[0]);
            return 10007;
        }
        Iterator<c> it = this.f8188m.iterator();
        while (it.hasNext()) {
            int iB = it.next().b(context);
            if (iB != 0) {
                return iB;
            }
        }
        return 0;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.e.b
    public void b() {
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public boolean c() {
        if (f()) {
            return false;
        }
        Iterator<c> it = this.f8188m.iterator();
        while (it.hasNext()) {
            if (!it.next().c()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public int d() {
        return 50;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c, com.huawei.hms.kit.awareness.barrier.AwarenessBarrier, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public final int e() {
        return this.o;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public final boolean f() {
        return false;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public final List<c> g() {
        return this.f8188m;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public final int h() {
        return this.l;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.e.b
    public final com.huawei.hms.kit.awareness.barrier.internal.d.f i() {
        return null;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public boolean j() {
        return d.b(this);
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public int o() {
        Iterator<c> it = this.f8188m.iterator();
        int i = 0;
        while (it.hasNext()) {
            int iO = it.next().o();
            if (i < iO) {
                i = iO;
            }
        }
        return i;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c
    public int p() {
        return this.n;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.a.c, com.huawei.hms.kit.awareness.barrier.AwarenessBarrier, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f8188m.size());
        Iterator<c> it = this.f8188m.iterator();
        while (it.hasNext()) {
            parcel.writeParcelable(it.next(), i);
        }
        parcel.writeInt(this.l);
    }
}
