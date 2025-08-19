package com.vivo.push.b;

import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes43.dex */
public final class n extends s {
    public String a;
    public int b;
    public boolean c;

    public final void g() {
        this.c = false;
    }

    @Override // com.vivo.push.b.s, com.vivo.push.v
    public final String toString() {
        return "OnLogCommand";
    }

    public final String d() {
        return this.a;
    }

    public final int e() {
        return this.b;
    }

    public final boolean f() {
        return this.c;
    }

    public n() {
        super(7);
    }

    public final void a(int i) {
        this.b = i;
    }

    public final void b(String str) {
        this.a = str;
    }

    @Override // com.vivo.push.b.s, com.vivo.push.v
    public final void c(com.vivo.push.d dVar) {
        super.c(dVar);
        dVar.a(MiPushMessage.KEY_CONTENT, this.a);
        dVar.a("log_level", this.b);
        dVar.a("is_server_log", this.c);
    }

    @Override // com.vivo.push.b.s, com.vivo.push.v
    public final void d(com.vivo.push.d dVar) {
        super.d(dVar);
        this.a = dVar.a(MiPushMessage.KEY_CONTENT);
        this.b = dVar.b("log_level", 0);
        this.c = dVar.e("is_server_log");
    }
}
