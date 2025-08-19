package com.vivo.push;

import com.vivo.push.m;

/* loaded from: classes43.dex */
public final class n implements IPushActionListener {
    public final /* synthetic */ m.a a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ m d;

    @Override // com.vivo.push.IPushActionListener
    public final void onStateChanged(int i) {
        if (i == 0) {
            Object[] objArrB = this.a.b();
            if (objArrB != null && objArrB.length != 0) {
                com.vivo.push.restructure.a.a().h().a((String) this.a.b()[0], this.b, this.c);
                return;
            } else {
                com.vivo.push.util.t.a("PushClientManager", "bind app result is null");
                return;
            }
        }
        com.vivo.push.restructure.a.a().h().a("");
    }

    public n(m mVar, m.a aVar, String str, String str2) {
        this.d = mVar;
        this.a = aVar;
        this.b = str;
        this.c = str2;
    }
}
