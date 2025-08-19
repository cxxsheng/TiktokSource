package com.bytedance.helios.sdk.appops;

import X.C1247580iSf;
import X.C1247690iSq;
import X.C1247740iSv;
import X.C1248410iU0;
import X.C713302jg;
import X.HandlerThreadC1247410iSO;
import X.InterfaceC1237510iCQ;
import X.InterfaceC1246620iR7;
import X.InterfaceC1248080iTT;
import X.InterfaceC1248130iTY;
import X.InterfaceC1248140iTZ;
import X.InterfaceC1248590iUI;
import android.app.AppOpsManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.api.HeliosService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public class AppOpsService implements HeliosService {
    public Context mContext;
    public boolean mEnabled;

    @Override // X.InterfaceC1248070iTS
    public void onNewSettings(C1248410iU0 c1248410iU0) {
    }

    @Override // X.InterfaceC1247830iT4
    public /* bridge */ /* synthetic */ void setAppLog(InterfaceC1248590iUI interfaceC1248590iUI) {
    }

    @Override // X.InterfaceC1247830iT4
    public /* bridge */ /* synthetic */ void setEventMonitor(InterfaceC1248130iTY interfaceC1248130iTY) {
    }

    @Override // X.InterfaceC1247830iT4
    public /* bridge */ /* synthetic */ void setExceptionMonitor(InterfaceC1248080iTT interfaceC1248080iTT) {
    }

    @Override // X.InterfaceC1247830iT4
    public /* bridge */ /* synthetic */ void setLogger(InterfaceC1237510iCQ interfaceC1237510iCQ) {
    }

    @Override // X.InterfaceC1247830iT4
    public /* bridge */ /* synthetic */ void setRuleEngine(InterfaceC1246620iR7 interfaceC1246620iR7) {
    }

    @Override // X.InterfaceC1247830iT4
    public /* bridge */ /* synthetic */ void setStore(InterfaceC1248140iTZ interfaceC1248140iTZ) {
    }

    public void stop() {
    }

    @Override // com.bytedance.helios.api.HeliosService
    public void start() {
        if (this.mEnabled && C713302jg.LIZ(this.mContext)) {
            Context context = this.mContext;
            if (AppOpsMonitor.LJFF == null) {
                synchronized (AppOpsMonitor.class) {
                    if (AppOpsMonitor.LJFF == null) {
                        AppOpsMonitor.LJFF = new AppOpsMonitor(context);
                    }
                }
            }
            AppOpsMonitor appOpsMonitor = AppOpsMonitor.LJFF;
            if (appOpsMonitor != null) {
                try {
                    AppOpsManager appOpsManager = appOpsMonitor.LIZ;
                    if (appOpsManager != null) {
                        appOpsManager.setOnOpNotedCallback(HandlerThreadC1247410iSO.LIZLLL(), appOpsMonitor.LIZLLL);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.hel2.sd.appops.AppOpsMonitor", "listenOp", "java/lang/Exception", ProfileManager.VERSION);
                    C1247580iSf.LIZIZ(new C1247740iSv((Thread) null, e, "label_app_ops_listen", (Map) null, 25));
                }
                Context context2 = appOpsMonitor.LIZIZ;
                if (context2 != null && C713302jg.LIZ(context2)) {
                    AppOpsManager appOpsManager2 = appOpsMonitor.LIZ;
                    if (appOpsManager2 == null) {
                        Intrinsics.throwNpe();
                    }
                    appOpsManager2.startWatchingActive(AppOpsMonitor.LJ, HandlerThreadC1247410iSO.LIZLLL(), appOpsMonitor.LIZJ);
                }
            }
        }
    }

    @Override // X.InterfaceC1247830iT4
    public void init(Application application, Map<String, Object> map) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.mContext = application;
            C1248410iU0 c1248410iU0 = (C1248410iU0) map.get("settings");
            if (c1248410iU0 != null) {
                this.mEnabled = C1247690iSq.LJ.LIZLLL(c1248410iU0.LJJIFFI().LIZJ());
            }
        }
    }
}
