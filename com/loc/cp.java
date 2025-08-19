package com.loc;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: classes41.dex */
public final class cp extends cq {
    public int a;
    public long b;
    public String d;
    public Context e;

    public cp(Context context, int i, String str, cq cqVar) {
        super(cqVar);
        this.a = i;
        this.d = str;
        this.e = context;
    }

    @Override // com.loc.cq
    public final void a(boolean z) {
        super.a(z);
        if (z) {
            String str = this.d;
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.b = jCurrentTimeMillis;
            au.a(this.e, str, String.valueOf(jCurrentTimeMillis));
        }
    }

    @Override // com.loc.cq
    public final boolean a() {
        if (this.b == 0) {
            String strA = au.a(this.e, this.d);
            this.b = TextUtils.isEmpty(strA) ? 0L : Long.parseLong(strA);
        }
        return System.currentTimeMillis() - this.b >= ((long) this.a);
    }
}
