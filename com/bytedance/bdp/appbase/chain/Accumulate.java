package com.bytedance.bdp.appbase.chain;

/* loaded from: classes4.dex */
public final class Accumulate<C> {
    public boolean LIZ;
    public C acc;

    public final void fold() {
        this.LIZ = true;
    }

    public Accumulate(C c) {
        this.acc = c;
    }
}
