package com.xiaomi.push;

import android.content.Context;

/* loaded from: classes3.dex */
public class ck implements fe, fj {
    public Context a;

    @Override // com.xiaomi.push.fj
    /* renamed from: a, reason: collision with other method in class */
    public boolean mo1314a(fn fnVar) {
        return true;
    }

    public ck(Context context) {
        this.a = context;
    }

    @Override // com.xiaomi.push.fe
    public void a(fn fnVar) {
        cs.b(this.a);
    }

    @Override // com.xiaomi.push.fe
    public void a(eq eqVar) {
        if (eqVar != null && eqVar.a() == 0 && "PING".equals(eqVar.m1464a())) {
            cs.d(this.a);
        } else {
            cs.b(this.a);
        }
    }
}
