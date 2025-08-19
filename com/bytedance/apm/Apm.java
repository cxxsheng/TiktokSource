package com.bytedance.apm;

import X.C1285010jR2;
import X.C1286170jSu;
import android.content.Context;
import com.bytedance.apm.ApmAgent;
import com.bytedance.apm.config.ApmInitConfig;
import com.bytedance.apm.config.ApmStartConfig;
import com.bytedance.apm.internal.ApmDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes21.dex */
public class Apm {
    public static Apm getInstance() {
        return C1286170jSu.LIZ;
    }

    public void start(ApmStartConfig apmStartConfig) {
        ApmDelegate.getInstance().start(apmStartConfig);
        if (ApmContext.isInternalTest()) {
            C1285010jR2.LIZ().LIZIZ(new Runnable() { // from class: X.0jS5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ApmAgent.storeLogBypass("Apm#start", "Apm start");
                }
            });
        }
    }

    public void init(Context context, ApmInitConfig apmInitConfig) {
        ApmDelegate.getInstance().init(context, apmInitConfig);
        if (ApmContext.isInternalTest()) {
            C1285010jR2.LIZ().LIZIZ(new Runnable() { // from class: X.0jS3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ApmAgent.storeLogBypass("Apm#init", "Apm init");
                }
            });
        }
    }
}
