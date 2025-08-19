package com.vivo.push.restructure.a.a;

import android.os.SystemClock;

/* loaded from: classes43.dex */
public final class g extends a<com.vivo.push.restructure.a.a> {
    public long b;

    @Override // com.vivo.push.restructure.a.a.a
    public final /* bridge */ /* synthetic */ int a(com.vivo.push.restructure.a.a aVar) {
        return 0;
    }

    @Override // com.vivo.push.restructure.a.a.a
    public final synchronized String b() {
        a(this.b);
        return super.b();
    }

    public g(com.vivo.push.restructure.a.a aVar, i iVar) {
        super("IPCNode", aVar, iVar);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jD = aVar.d();
        if (jD > 0 && jElapsedRealtime > jD) {
            this.b = jElapsedRealtime - jD;
        }
    }
}
