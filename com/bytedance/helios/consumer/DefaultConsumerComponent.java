package com.bytedance.helios.consumer;

import X.C1237500iCP;
import X.C1246400iQl;
import X.C1247580iSf;
import X.C1247700iSr;
import X.C1247710iSs;
import X.C1247770iSy;
import X.C1248410iU0;
import X.HandlerThreadC435700Gw1;
import X.InterfaceC1237510iCQ;
import X.InterfaceC1246620iR7;
import X.InterfaceC1247830iT4;
import X.InterfaceC1248080iTT;
import X.InterfaceC1248130iTY;
import X.InterfaceC1248140iTZ;
import X.InterfaceC1248590iUI;
import android.app.Application;
import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class DefaultConsumerComponent implements InterfaceC1247830iT4 {
    public InterfaceC1248080iTT exceptionMonitor;
    public InterfaceC1237510iCQ logger;
    public InterfaceC1246620iR7 ruleEngineImpl;
    public final C1246400iQl npthConsumer = new C1246400iQl();
    public final C1247700iSr exceptionConsumer = new C1247700iSr();
    public final C1247710iSs apmConsumer = new C1247710iSs();

    @Override // X.InterfaceC1247830iT4
    public /* bridge */ /* synthetic */ void setAppLog(InterfaceC1248590iUI interfaceC1248590iUI) {
    }

    @Override // X.InterfaceC1247830iT4
    public void setRuleEngine(InterfaceC1246620iR7 interfaceC1246620iR7) {
    }

    @Override // X.InterfaceC1247830iT4
    public void setStore(InterfaceC1248140iTZ interfaceC1248140iTZ) {
    }

    public final void enableDebugForOffline() {
        HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
        if (heliosEnvImpl.LJI()) {
            InterfaceC1237510iCQ interfaceC1237510iCQ = this.logger;
            if (interfaceC1237510iCQ != null) {
                interfaceC1237510iCQ.LIZ();
            }
            InterfaceC1248080iTT interfaceC1248080iTT = this.exceptionMonitor;
            if (interfaceC1248080iTT != null) {
                interfaceC1248080iTT.LIZ();
            }
        }
    }

    @Override // X.InterfaceC1248070iTS
    public void onNewSettings(C1248410iU0 c1248410iU0) {
        LogUploader.LJFF.onNewSettings(c1248410iU0);
    }

    @Override // X.InterfaceC1247830iT4
    public void setEventMonitor(InterfaceC1248130iTY interfaceC1248130iTY) {
        this.apmConsumer.LIZ = interfaceC1248130iTY;
    }

    @Override // X.InterfaceC1247830iT4
    public void setLogger(InterfaceC1237510iCQ interfaceC1237510iCQ) {
        this.logger = interfaceC1237510iCQ;
        C1237500iCP.LIZJ = interfaceC1237510iCQ;
    }

    @Override // X.InterfaceC1247830iT4
    public void setExceptionMonitor(InterfaceC1248080iTT interfaceC1248080iTT) {
        this.exceptionMonitor = interfaceC1248080iTT;
        this.npthConsumer.LIZ = interfaceC1248080iTT;
        this.exceptionConsumer.LIZ = interfaceC1248080iTT;
    }

    @Override // X.InterfaceC1247830iT4
    public void init(Application application, Map<String, Object> map) {
        C1247770iSy.LJ("HeliosService", "consumer component init");
        C1247580iSf c1247580iSf = C1247580iSf.LJ;
        c1247580iSf.LIZ(this.npthConsumer);
        c1247580iSf.LIZ(this.exceptionConsumer);
        c1247580iSf.LIZ(this.apmConsumer);
        Object obj = map.get("settings");
        if (obj != null) {
            C1248410iU0 c1248410iU0 = (C1248410iU0) obj;
            C1237500iCP c1237500iCP = C1237500iCP.LIZLLL;
            int iLIZLLL = c1248410iU0.LIZLLL();
            C1247770iSy.LIZ = c1237500iCP;
            C1247770iSy.LIZIZ = iLIZLLL;
            LogUploader.LJFF.onNewSettings(c1248410iU0);
            enableDebugForOffline();
            HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
            Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
            if (heliosEnvImpl.LJI()) {
                HandlerThreadC435700Gw1.LJ().postDelayed(new Runnable() { // from class: X.0iTO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.enableDebugForOffline();
                    }
                }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                return;
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.config.SettingsModel");
    }
}
