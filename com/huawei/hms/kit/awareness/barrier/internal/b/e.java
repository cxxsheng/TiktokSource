package com.huawei.hms.kit.awareness.barrier.internal.b;

/* loaded from: classes43.dex */
public class e extends f {
    public final int c;

    public e(int i) {
        this.c = i;
    }

    public int a() {
        return this.c;
    }

    public boolean b() {
        return this.c == 1;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.b.f
    public boolean c() {
        return true;
    }

    @Override // com.huawei.hms.kit.awareness.barrier.internal.b.f
    public com.huawei.hms.kit.awareness.barrier.internal.type.f d() {
        return com.huawei.hms.kit.awareness.barrier.internal.type.f.HEADPHONE;
    }

    public boolean e() {
        return this.c == 0;
    }
}
