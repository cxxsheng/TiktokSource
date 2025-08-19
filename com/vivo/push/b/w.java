package com.vivo.push.b;

/* loaded from: classes43.dex */
public final class w extends com.vivo.push.v {
    public int a;

    @Override // com.vivo.push.v
    public final boolean c() {
        return true;
    }

    @Override // com.vivo.push.v
    public final String toString() {
        return "PushModeCommand";
    }

    public final int d() {
        return this.a;
    }

    public w() {
        super(2011);
    }

    @Override // com.vivo.push.v
    public final void c(com.vivo.push.d dVar) {
        dVar.a("com.bbk.push.ikey.MODE_TYPE", this.a);
    }

    @Override // com.vivo.push.v
    public final void d(com.vivo.push.d dVar) {
        this.a = dVar.b("com.bbk.push.ikey.MODE_TYPE", 0);
    }
}
