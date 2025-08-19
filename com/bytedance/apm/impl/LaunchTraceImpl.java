package com.bytedance.apm.impl;

import X.C1284600jQN;
import X.C1285200jRL;
import X.C1286050jSi;
import com.bytedance.services.apm.api.ILaunchTrace;

/* loaded from: classes21.dex */
public class LaunchTraceImpl implements ILaunchTrace {
    @Override // com.bytedance.services.apm.api.ILaunchTrace
    public void startTrace() {
        C1284600jQN.LIZIZ();
    }

    @Override // com.bytedance.services.apm.api.ILaunchTrace
    public void cancelTrace() {
        if (C1284600jQN.LIZIZ) {
            C1285200jRL.LIZIZ();
        }
        C1286050jSi c1286050jSi = C1284600jQN.LIZ;
        if (c1286050jSi != null) {
            c1286050jSi.LIZJ.clear();
            C1284600jQN.LIZ = null;
        }
    }

    @Override // com.bytedance.services.apm.api.ILaunchTrace
    public void endSpan(String str, String str2) {
        C1286050jSi c1286050jSi = C1284600jQN.LIZ;
        if (c1286050jSi != null) {
            c1286050jSi.LIZ(str, str2);
        }
    }

    @Override // com.bytedance.services.apm.api.ILaunchTrace
    public void startSpan(String str, String str2) {
        C1286050jSi c1286050jSi = C1284600jQN.LIZ;
        if (c1286050jSi != null) {
            c1286050jSi.LIZLLL(str, str2);
        }
    }

    @Override // com.bytedance.services.apm.api.ILaunchTrace
    public void endTrace(int i, String str, long j) {
        if (C1284600jQN.LIZIZ) {
            C1285200jRL.LIZIZ();
        }
        C1286050jSi c1286050jSi = C1284600jQN.LIZ;
        if (c1286050jSi != null) {
            c1286050jSi.LIZIZ(i, j, str);
        }
    }
}
