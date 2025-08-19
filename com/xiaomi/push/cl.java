package com.xiaomi.push;

import android.content.Context;

/* loaded from: classes3.dex */
public class cl implements fe, fj {
    public Context a;

    @Override // com.xiaomi.push.fj
    /* renamed from: a */
    public boolean mo1314a(fn fnVar) {
        return true;
    }

    public cl(Context context) {
        this.a = context;
    }

    @Override // com.xiaomi.push.fe
    public void a(fn fnVar) {
        cs.a(this.a);
    }

    @Override // com.xiaomi.push.fe
    public void a(eq eqVar) {
        if (eqVar != null && eqVar.a() == 0 && "PING".equals(eqVar.m1464a())) {
            cs.c(this.a);
        } else {
            cs.a(this.a);
        }
    }
}
