package com.huawei.hms.hatool;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes3.dex */
public class m0 implements n0 {
    public CallbackRunnable _d_p;
    public String a;
    public String b;

    public m0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        r0.a(this.a, this.b);
    }
}
