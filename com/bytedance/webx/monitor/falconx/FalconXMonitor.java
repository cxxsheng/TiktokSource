package com.bytedance.webx.monitor.falconx;

import X.C1554890qSK;
import X.InterfaceC1554920qSN;

/* loaded from: classes26.dex */
public class FalconXMonitor {
    public static volatile FalconXMonitor instance;
    public boolean hasSetMonitor;

    public void beginMonitor() {
        if (!this.hasSetMonitor) {
            this.hasSetMonitor = true;
            C1554890qSK.LIZ = new InterfaceC1554920qSN() { // from class: X.0qSO
            };
        }
    }

    public static FalconXMonitor getInstance() {
        if (instance == null) {
            synchronized (FalconXMonitor.class) {
                if (instance == null) {
                    instance = new FalconXMonitor();
                }
            }
        }
        return instance;
    }
}
