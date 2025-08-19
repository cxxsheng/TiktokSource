package com.unicom.online.account.kernel;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes41.dex */
public final class o extends Exception {
    public final int a;
    public final String b;

    public o(j jVar) {
        super(jVar.A);
        this.a = Integer.parseInt(jVar.z);
        this.b = jVar.A;
    }

    public o(j jVar, Exception exc) {
        super(jVar.A);
        this.a = Integer.parseInt(jVar.z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(jVar.A);
        sb.append(" case by : ");
        sb.append(exc.getMessage());
        this.b = StringBuilderCache.release(sb);
    }
}
