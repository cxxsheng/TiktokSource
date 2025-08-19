package com.bytedance.android.monitorV2.lynx_helper;

import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.lynx.LynxViewMonitor;
import com.bytedance.android.monitorV2.lynx.config.LynxViewMonitorConfig;
import com.bytedance.android.monitorV2.lynx.impl.LynxViewDataManager;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewClient;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.WeakHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class LynxViewMonitorHelper {
    static {
        new LynxViewMonitorHelper();
    }

    @JvmStatic
    public static final void unregisterLynxMonitor(LynxView lynxView) {
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        LynxViewMonitor.Companion.getINSTANCE().getClass();
        MonitorLog.i("LynxViewMonitor", "unregisterLynxViewMonitor");
        String str = null;
        LynxViewDataManager lynxViewDataManagerLIZ = LynxViewDataManager.j.LIZ(lynxView, null);
        WeakReference<LynxViewClient> weakReference = lynxViewDataManagerLIZ.c;
        if (weakReference != null) {
            lynxView.removeLynxViewClient(weakReference.get());
            lynxViewDataManagerLIZ.c = null;
        }
        LynxViewDataManager lynxViewDataManagerRemove = LynxViewDataManager.f6993m.remove(lynxView);
        WeakHashMap<String, LynxViewDataManager> weakHashMap = LynxViewDataManager.n;
        if (lynxViewDataManagerRemove != null) {
            str = lynxViewDataManagerRemove.h;
        }
        weakHashMap.remove(str);
    }

    @JvmStatic
    public static final void registerLynxMonitor(LynxView lynxView, LynxViewMonitorConfig lynxMonitorConfig) {
        LynxViewClient monitorLynxViewClient;
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        Intrinsics.checkNotNullParameter(lynxMonitorConfig, "lynxMonitorConfig");
        if (lynxMonitorConfig.LIZJ()) {
            LynxViewMonitor.Companion.getINSTANCE().getClass();
            MonitorLog.i("LynxViewMonitor", "registerLynxViewMonitor");
            LynxViewDataManager lynxViewDataManagerLIZ = LynxViewDataManager.j.LIZ(lynxView, lynxMonitorConfig.LJI);
            lynxViewDataManagerLIZ.getClass();
            lynxViewDataManagerLIZ.b = lynxMonitorConfig;
            if (lynxMonitorConfig.LJFF) {
                final WeakReference weakReference = new WeakReference(lynxView);
                monitorLynxViewClient = new LynxViewClient(weakReference) { // from class: X.1GW2
                    public final LynxViewDataManager a;

                    @Override // com.lynx.tasm.LynxViewClient
                    public final void onDestroy() {
                        this.a.onDestroy();
                    }

                    {
                        Intrinsics.checkNotNullParameter(weakReference, "lynxViewRef");
                        this.a = LynxViewDataManager.j.LIZ(weakReference.get(), null);
                    }

                    @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.LynxBackgroundRuntimeClient
                    public final void onReceivedError(LynxError lynxError) {
                        if (lynxError != null) {
                            LynxViewDataManager lynxViewDataManager = this.a;
                            C2337721GVz c2337721GVz = new C2337721GVz();
                            c2337721GVz.LIZ = "lynx_error";
                            c2337721GVz.LIZIZ = lynxError.getErrorCode();
                            c2337721GVz.LIZJ = lynxError.getMsg();
                            lynxViewDataManager.LJ(c2337721GVz);
                        }
                    }
                };
            } else {
                monitorLynxViewClient = new MonitorLynxViewClient(new WeakReference(lynxView));
            }
            lynxView.addLynxViewClient(monitorLynxViewClient);
            String str = lynxMonitorConfig.LJI;
            if (str != null) {
                HashMap map = new HashMap();
                map.put("bdx_monitor_session_id", str);
                lynxView.putParamsForReportingEvents(map);
            }
            lynxViewDataManagerLIZ.c = new WeakReference<>(monitorLynxViewClient);
        }
    }
}
