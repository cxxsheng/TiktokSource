package com.bytedance.frameworks.baselib.network.http.cronet;

import X.C1A5E;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.frameworks.baselib.network.TTDelayStateManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes32.dex */
public final class TTAppStateManager {
    public static volatile AppStartState LIZ = AppStartState.NormalStart;

    /* loaded from: classes.dex */
    public enum AppStartState {
        NormalStart(-1),
        ColdStart(0),
        HotStart(1),
        WarmStart(2),
        WeakNet(3),
        Default(4);

        public final int state;

        public int getValue() {
            return this.state;
        }

        AppStartState(int i) {
            this.state = i;
        }
    }

    public static int LIZ() {
        return LIZ.state;
    }

    public static void LIZIZ(AppStartState appStartState) {
        try {
            LIZ = appStartState;
            int value = appStartState.getValue();
            TTDelayStateManager.LIZJ.set(System.currentTimeMillis() / 1000);
            if (value != 0) {
                if (value != 1) {
                    if (value == 2) {
                        TTDelayStateManager.LIZ = TTDelayStateManager.AppStartState.WarmStart;
                    } else {
                        TTDelayStateManager.LIZ = TTDelayStateManager.AppStartState.NormalStart;
                    }
                } else {
                    TTDelayStateManager.LIZ = TTDelayStateManager.AppStartState.HotStart;
                }
            } else {
                TTDelayStateManager.LIZ = TTDelayStateManager.AppStartState.ColdStart;
            }
            ICronetClient iCronetClient = C1A5E.LIZJ;
            if (iCronetClient != null) {
                int i = appStartState.state;
                Logger.debug();
                if (i >= 0 && i <= 2) {
                    Reflect.on(iCronetClient).call("setAppStartUpState", new Class[]{Integer.TYPE}, Integer.valueOf(i)).get();
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.cro.TTAppStateManager", "setAppStartUpState", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
