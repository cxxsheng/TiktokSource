package com.bytedance.helios.sdk;

import X.C1246540iQz;
import X.C1248410iU0;
import X.InterfaceC1237510iCQ;
import X.InterfaceC1246620iR7;
import X.InterfaceC1248080iTT;
import X.InterfaceC1248130iTY;
import X.InterfaceC1248140iTZ;
import X.InterfaceC1248590iUI;
import android.app.Application;
import com.bytedance.helios.api.HeliosService;
import java.util.Map;

/* loaded from: classes21.dex */
public class ApiMonitorService implements HeliosService {
    public final C1246540iQz mDetectionManager = C1246540iQz.LIZIZ;

    @Override // X.InterfaceC1247830iT4
    public void init(Application application, Map<String, Object> map) {
    }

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
        this.mDetectionManager.getClass();
    }
}
