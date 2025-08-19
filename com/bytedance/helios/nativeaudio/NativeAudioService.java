package com.bytedance.helios.nativeaudio;

import X.C1247320iSF;
import X.C1247330iSG;
import X.C1247690iSq;
import X.C1248410iU0;
import X.C713302jg;
import X.HandlerThreadC1247410iSO;
import X.InterfaceC1237510iCQ;
import X.InterfaceC1246620iR7;
import X.InterfaceC1248080iTT;
import X.InterfaceC1248130iTY;
import X.InterfaceC1248140iTZ;
import X.InterfaceC1248590iUI;
import Y.ARunnableS363S0100000_27;
import android.app.Application;
import com.bytedance.helios.api.HeliosService;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes21.dex */
public class NativeAudioService implements HeliosService {
    public Application mContext;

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
        C1247320iSF c1247320iSF = (C1247320iSF) ((LinkedHashMap) C1247690iSq.LIZJ).get("nar");
        if (c1247320iSF == null) {
            C1247330iSG c1247330iSG = C1247690iSq.LIZIZ;
            if (c1247330iSG != null) {
                c1247320iSF = c1247330iSG.LJI;
            } else {
                return;
            }
        }
        if (c1247320iSF != null) {
            if ((c1247320iSF.LIZ || c1247320iSF.LIZIZ) && C713302jg.LIZ(this.mContext)) {
                HandlerThreadC1247410iSO.LJ().postDelayed(new ARunnableS363S0100000_27(new AudioMonitorImpl(), 1), 5000L);
            }
        }
    }

    @Override // X.InterfaceC1247830iT4
    public void init(Application application, Map<String, Object> map) {
        this.mContext = application;
    }
}
