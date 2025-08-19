package com.bytedance.helios.statichook.window;

import X.InterfaceC1247540iSb;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.sdk.anchor.FloatingViewMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes21.dex */
public class WindowViewHook {
    public static final List<InterfaceC1247540iSb> invokers = new ArrayList();

    public static void initInvokers() {
        invokers.add(new InterfaceC1247540iSb() { // from class: X.0iSa
            @Override // X.InterfaceC1247540iSb
            public final void LIZ(Object[] objArr) {
                FloatingViewMonitor.onWindowViewAdded(objArr);
            }

            @Override // X.InterfaceC1247540iSb
            public final void LIZIZ(Object[] objArr) {
                FloatingViewMonitor.onWindowViewRemoved(objArr);
            }
        });
    }

    static {
        initInvokers();
    }

    public static void onWindowViewAdded(Object[] objArr) {
        Iterator<InterfaceC1247540iSb> it = invokers.iterator();
        while (it.hasNext()) {
            try {
                it.next().LIZ(objArr);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.hel2.statichook.wi.WindowViewHook", "onWindowViewAdded", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static void onWindowViewRemoved(Object[] objArr) {
        Iterator<InterfaceC1247540iSb> it = invokers.iterator();
        while (it.hasNext()) {
            try {
                it.next().LIZIZ(objArr);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.hel2.statichook.wi.WindowViewHook", "onWindowViewRemoved", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
