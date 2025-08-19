package com.huawei.hms.kit.awareness.barrier.internal.b;

/* loaded from: classes43.dex */
public class n extends f {
    public final int b;

    public n(int i) {
        this.b = i;
    }

    public int a() {
        return this.b;
    }

    public boolean b() {
        return this.b == 1;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.b.f
    public boolean c() {
        return true;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.b.f
    public com.huawei.hms.kit.awareness.barrier.internal.type.f d() {
        return com.huawei.hms.kit.awareness.barrier.internal.type.f.SCREEN;
    }

    public boolean e() {
        return this.b == 2;
    }

    public boolean f() {
        return this.b == 0;
    }
}
