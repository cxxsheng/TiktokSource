package com.huawei.hms.kit.awareness.barrier.internal.b;

import android.util.ArraySet;
import java.util.Set;

/* loaded from: classes43.dex */
public class k extends f {
    public final Set<g> c = new ArraySet();
    public final Set<g> d = new ArraySet();

    public Set<g> a() {
        return this.c;
    }

    public void a(g gVar) {
        this.c.add(gVar);
    }

    public Set<g> b() {
        return this.d;
    }

    public void b(g gVar) {
        this.d.add(gVar);
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.b.f
    public boolean c() {
        return true;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.b.f
    public com.huawei.hms.kit.awareness.barrier.internal.type.f d() {
        return com.huawei.hms.kit.awareness.barrier.internal.type.f.LOCATION;
    }
}
