package com.vivo.push.b;

import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes43.dex */
public final class i extends s {
    public String a;
    public String b;
    public String c;
    public String d;

    @Override // com.vivo.push.b.s, com.vivo.push.v
    public final String toString() {
        return "OnBindCommand";
    }

    public final String d() {
        return this.a;
    }

    public final String e() {
        return this.c;
    }

    public i(int i) {
        super(i);
    }

    @Override // com.vivo.push.b.s, com.vivo.push.v
    public final void c(com.vivo.push.d dVar) {
        super.c(dVar);
        dVar.a(Constants.APP_ID, this.a);
        dVar.a("client_id", this.b);
        dVar.a("client_token", this.c);
        dVar.a("client_token_validity_period", this.d);
    }

    @Override // com.vivo.push.b.s, com.vivo.push.v
    public final void d(com.vivo.push.d dVar) {
        super.d(dVar);
        this.a = dVar.a(Constants.APP_ID);
        this.b = dVar.a("client_id");
        this.c = dVar.a("client_token");
        this.d = dVar.a("client_token_validity_period");
    }
}
