package com.vivo.push.b;

/* loaded from: classes43.dex */
public class s extends com.vivo.push.v {
    public String a;
    public int b;

    @Override // com.vivo.push.v
    public String toString() {
        return "OnReceiveCommand";
    }

    public final String h() {
        return this.a;
    }

    public final int i() {
        return this.b;
    }

    public s(int i) {
        super(i);
    }

    @Override // com.vivo.push.v
    public void c(com.vivo.push.d dVar) {
        dVar.a("req_id", this.a);
        dVar.a("status_msg_code", this.b);
    }

    @Override // com.vivo.push.v
    public void d(com.vivo.push.d dVar) {
        this.a = dVar.a("req_id");
        this.b = dVar.b("status_msg_code", this.b);
    }
}
