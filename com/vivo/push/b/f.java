package com.vivo.push.b;

/* loaded from: classes43.dex */
public final class f extends com.vivo.push.v {
    public int a;

    @Override // com.vivo.push.v
    public final String toString() {
        return "DefaultCommand";
    }

    public f() {
        super(0);
    }

    public final void d() {
        this.a = 15;
    }

    @Override // com.vivo.push.v
    public final void c(com.vivo.push.d dVar) {
        if (dVar != null) {
            dVar.a("APP_CLIENT_SWITCH_FLAG", this.a);
        }
    }

    @Override // com.vivo.push.v
    public final void d(com.vivo.push.d dVar) {
        if (dVar != null) {
            this.a = dVar.b("APP_CLIENT_SWITCH_FLAG", 0);
        }
    }
}
