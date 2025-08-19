package com.vivo.push.restructure.request;

import com.vivo.push.restructure.request.a.a.b;
import com.vivo.push.util.t;

/* loaded from: classes43.dex */
public final class b<I extends com.vivo.push.restructure.request.a.a.b, O extends com.vivo.push.restructure.request.a.a.b> {
    public a<I, O> a;
    public c<O> b;
    public long c;

    public final a a() {
        return this.a;
    }

    public final c b() {
        return this.b;
    }

    public final long c() {
        return this.c;
    }

    public b(a<I, O> aVar) {
        this.c = 5000L;
        this.a = aVar;
        if (aVar == null) {
            t.a(8100, "Command object is null, please construct command first");
        }
    }

    public b(a<I, O> aVar, c<O> cVar) {
        this(aVar);
        this.b = cVar;
    }

    public b(a<I, O> aVar, c<O> cVar, byte b) {
        this(aVar, cVar);
        this.c = 20000L;
    }
}
