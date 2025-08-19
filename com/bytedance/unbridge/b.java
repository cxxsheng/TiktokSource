package com.bytedance.unbridge;

import com.bytedance.unbridge.model.MethodInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes35.dex */
public class b implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ MethodInfo a;
    public final /* synthetic */ UNBridgeContext b;
    public final /* synthetic */ a c;

    @Override // java.lang.Runnable
    public void run() {
        c.a(this.a.getMethod(), this.a.getObj(), this.c.a(this.b, this.a));
    }

    public b(a aVar, MethodInfo methodInfo, UNBridgeContext uNBridgeContext) {
        this.c = aVar;
        this.a = methodInfo;
        this.b = uNBridgeContext;
    }
}
