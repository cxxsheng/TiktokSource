package com.vivo.push.g;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;

/* loaded from: classes43.dex */
public final class ad implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ int a;
    public final /* synthetic */ List b;
    public final /* synthetic */ List c;
    public final /* synthetic */ String d;
    public final /* synthetic */ ab e;

    @Override // java.lang.Runnable
    public final void run() {
        ab abVar = this.e;
        ((aa) abVar).b.onSetAlias(abVar.a, this.a, this.b, this.c, this.d);
    }

    public ad(ab abVar, int i, List list, List list2, String str) {
        this.e = abVar;
        this.a = i;
        this.b = list;
        this.c = list2;
        this.d = str;
    }
}
