package ms.bd.c;

import com.bytedance.frameworks.baselib.network.http.NetworkParams;

/* loaded from: classes3.dex */
public final class b2 extends t0 {
    public long c;

    public final void finalize() throws Throwable {
        com.bytedance.mobsec.matrix.a.a(50331650, 0, this.c, null, null);
        com.bytedance.mobsec.matrix.a.a(100663298, 0, this.c, null, null);
        this.c = -1L;
        super.finalize();
    }

    @Override // ms.bd.c.t0
    public final Boolean b(long j) {
        this.c = j;
        a2 a2Var = new a2(this);
        synchronized (this) {
            NetworkParams.setAddSecurityFactorProcessCallback(a2Var);
        }
        return Boolean.TRUE;
    }
}
