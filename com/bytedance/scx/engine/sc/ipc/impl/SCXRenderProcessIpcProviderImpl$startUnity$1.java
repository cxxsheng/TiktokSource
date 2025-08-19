package com.bytedance.scx.engine.sc.ipc.impl;

import X.C19802412Tb;
import X.C405550FoU;
import android.content.Context;
import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scx.engine.sc.unity.UnityNativeEngine;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS63S0210000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class SCXRenderProcessIpcProviderImpl$startUnity$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ SCXRenderProcessIpcProviderImpl a;
    public final /* synthetic */ Function1<Boolean, Unit> b;
    public final /* synthetic */ Surface c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Context e;

    /* JADX WARN: Multi-variable type inference failed */
    public SCXRenderProcessIpcProviderImpl$startUnity$1(SCXRenderProcessIpcProviderImpl sCXRenderProcessIpcProviderImpl, Function1<? super Boolean, Unit> function1, Surface surface, boolean z, Context context) {
        this.a = sCXRenderProcessIpcProviderImpl;
        this.b = function1;
        this.c = surface;
        this.d = z;
        this.e = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SCXRenderProcessIpcProviderImpl sCXRenderProcessIpcProviderImpl = this.a;
        if (sCXRenderProcessIpcProviderImpl.LJIIIZ) {
            C19802412Tb.LIZ(sCXRenderProcessIpcProviderImpl.LIZJ, "startUnity, already started");
            this.b.invoke(Boolean.TRUE);
            return;
        }
        String str = sCXRenderProcessIpcProviderImpl.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startUnity, surface:");
        sb.append(this.c);
        sb.append(", preload:");
        sb.append(this.d);
        sb.append(", Thread-->");
        sb.append(ThreadMethodProxy.currentThread());
        C19802412Tb.LIZ(str, StringBuilderCache.release(sb));
        this.a.setUnitySoftCallback();
        C405550FoU.LJ("init_unity", null);
        UnityNativeEngine unityNativeEngine = this.a.LJ;
        Intrinsics.checkNotNull(unityNativeEngine);
        unityNativeEngine.LJIILJJIL(this.e, this.c, new ALambdaS63S0210000_39(this.a, (SCXRenderProcessIpcProviderImpl) this.d, (boolean) this.b, (Function1<? super Boolean, Unit>) 1));
    }
}
