package com.vivo.push.b;

/* loaded from: classes43.dex */
public final class l extends s {
    public int a;
    public int b;

    public final int d() {
        return this.a;
    }

    public final int e() {
        return this.b;
    }

    public l() {
        super(2016);
        this.a = -1;
        this.b = -1;
    }

    @Override // com.vivo.push.b.s, com.vivo.push.v
    public final void c(com.vivo.push.d dVar) {
        super.c(dVar);
        dVar.a("key_dispatch_environment", this.a);
        dVar.a("key_dispatch_area", this.b);
    }

    @Override // com.vivo.push.b.s, com.vivo.push.v
    public final void d(com.vivo.push.d dVar) {
        super.d(dVar);
        this.a = dVar.b("key_dispatch_environment", 1);
        this.b = dVar.b("key_dispatch_area", 1);
    }
}
