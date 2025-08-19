package com.huawei.hms.kit.awareness.barrier.internal.b;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes30.dex */
public class j extends f {
    public final List<com.huawei.hms.kit.awareness.barrier.internal.a.c> c;

    public j(List<com.huawei.hms.kit.awareness.barrier.internal.a.c> list) {
        this.c = list;
    }

    public List<com.huawei.hms.kit.awareness.barrier.internal.a.c> a() {
        return com.huawei.hms.kit.awareness.barrier.internal.f.c.a((Collection) this.c) ? new ArrayList() : this.c;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.b.f
    public boolean c() {
        return true;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.b.f
    public com.huawei.hms.kit.awareness.barrier.internal.type.f d() {
        return com.huawei.hms.kit.awareness.barrier.internal.type.f.ALARM;
    }
}
