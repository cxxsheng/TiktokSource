package com.bytedance.pia.core.worker.binding;

import X.C1GBV;
import android.content.Context;
import com.bytedance.vmsdk.jsbridge.JSMethod;
import com.bytedance.vmsdk.jsbridge.JSModule;

/* loaded from: classes47.dex */
public class WarmupModule extends JSModule {
    public final C1GBV worker;

    @JSMethod
    public void finishWarmup() {
        C1GBV c1gbv = this.worker;
        synchronized (c1gbv) {
            c1gbv.LJII = System.currentTimeMillis();
            c1gbv.LIZLLL = true;
            if (c1gbv.LJ != null) {
                c1gbv.LJ.run();
            }
        }
    }

    public WarmupModule(Context context, Object obj) {
        super(context, obj);
        this.worker = (C1GBV) obj;
    }
}
