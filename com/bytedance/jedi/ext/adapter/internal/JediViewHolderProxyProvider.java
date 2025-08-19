package com.bytedance.jedi.ext.adapter.internal;

import X.C0DWB;
import X.C0DWC;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class JediViewHolderProxyProvider {
    public final JediViewHolderProxyManager LIZ;
    public final JediViewHolderProxyProvider$proxyFactory$1 LIZIZ;
    public final C0DWC LIZJ;
    public final C0DWB LIZLLL;

    public JediViewHolderProxyProvider(JediViewHolderProxyManager proxyManager) {
        Intrinsics.checkNotNullParameter(proxyManager, "proxyManager");
        this.LIZ = proxyManager;
        this.LIZIZ = new JediViewHolderProxyProvider$proxyFactory$1();
        C0DWC c0dwc = new C0DWC();
        proxyManager.LIZIZ = c0dwc;
        this.LIZJ = c0dwc;
        C0DWB c0dwb = new C0DWB(proxyManager);
        proxyManager.LIZJ = c0dwb;
        this.LIZLLL = c0dwb;
    }
}
