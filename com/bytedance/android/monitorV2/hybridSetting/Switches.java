package com.bytedance.android.monitorV2.hybridSetting;

import X.C437101gE;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes48.dex */
public enum Switches {
    monitor(true, 0),
    webMonitor(true, 1),
    webBlank(true, 2),
    webFetch(true, 3),
    webJSB(true, 4),
    webInject(true, 5),
    lynxMonitor(true, 6),
    lynxPerf(true, 7),
    lynxBlank(true, 8),
    lynxFetch(true, 9),
    lynxJsb(true, 10),
    webAutoReport(true, 11),
    webUpdatePageData(true, 12),
    webTTWebDelegate(true, 24),
    teaReport(true, 25),
    webResourceLoader(true, 26),
    lynxResourceLoader(true, 27),
    checkSelf(true, 28),
    eventStream(true, 29),
    blankBitmap(true, 30),
    webDomainWhiteList(false, 31),
    logType(false, 32),
    appSettings(false, 35);

    public boolean enabled;
    public final int index;
    public ManualState manualSwitchState = ManualState.DEFAULT;

    /* loaded from: classes13.dex */
    public enum ManualState {
        DEFAULT,
        ON,
        OFF
    }

    public boolean not() {
        return !isEnabled();
    }

    public boolean isEnabled() {
        boolean z = this.enabled;
        ManualState manualState = this.manualSwitchState;
        if (manualState != ManualState.DEFAULT) {
            if (manualState == ManualState.ON) {
                return true;
            }
            return false;
        }
        return z;
    }

    public void setEnableManually(ManualState manualState) {
        this.manualSwitchState = manualState;
    }

    public static void resetAll(long j) {
        for (int i = 0; i <= C437101gE.LIZIZ; i++) {
            try {
                boolean z = true;
                if (i != 0) {
                    j >>= 1;
                }
                Switches switches = (Switches) ((ConcurrentHashMap) C437101gE.LIZ).get(Integer.valueOf(i));
                if (switches != null) {
                    if (j % 2 == 0) {
                        z = false;
                    }
                    switches.enabled = z;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.mon1.hyb1.swi9", "res6al", "java/lang/Throwable", ProfileManager.VERSION);
                ExceptionUtil.handleException("startup_handle", th);
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Switches: ");
        sb.append(C437101gE.LIZ());
        MonitorLog.i("Switches", StringBuilderCache.release(sb));
    }

    Switches(boolean z, int i) {
        this.enabled = z;
        this.index = i;
        ((ConcurrentHashMap) C437101gE.LIZ).put(Integer.valueOf(i), this);
        if (i > C437101gE.LIZIZ) {
            C437101gE.LIZIZ = i;
        }
    }
}
