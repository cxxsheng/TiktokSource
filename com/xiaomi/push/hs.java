package com.xiaomi.push;

import com.xiaomi.push.hv;

/* loaded from: classes3.dex */
public class hs {
    public final hz a;

    /* renamed from: a, reason: collision with other field name */
    public final ii f921a;

    public hs() {
        this(new hv.a());
    }

    public hs(ib ibVar) {
        ii iiVar = new ii();
        this.f921a = iiVar;
        this.a = ibVar.a(iiVar);
    }

    public void a(hp hpVar, byte[] bArr) {
        try {
            this.f921a.a(bArr);
            hpVar.a(this.a);
        } finally {
            this.a.k();
        }
    }
}
