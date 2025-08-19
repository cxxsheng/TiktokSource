package com.bytedance.ttnet;

import X.C1A5E;
import X.InterfaceC2321461FnB;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTALog;
import com.ss.android.agilelogger.ALog;

/* loaded from: classes41.dex */
public class TTALog {
    public static volatile long sALogFuncAddr;

    public static long getALogFuncAddr() {
        return sALogFuncAddr;
    }

    public static void init() {
        ensureALogInitialized();
    }

    public static void ensureALogInitialized() {
        sALogFuncAddr = ALog.getALogWriteFuncAddr();
        if (sALogFuncAddr == 0) {
            ALog.addNativeFuncAddrCallback(new InterfaceC2321461FnB() { // from class: X.1A5c
                @Override // X.InterfaceC2321461FnB
                public final void LIZ(long j) {
                    TTALog.lambda$ensureALogInitialized$0(j);
                }
            });
        }
    }

    public static C1A5E getCronetHttpClient() {
        if (HttpClient.isCronetClientEnable()) {
            return C1A5E.LIZIZ(TTNetInit.getTTNetDepend().getContext());
        }
        return null;
    }

    public static void lambda$ensureALogInitialized$0(long j) {
        if (sALogFuncAddr != 0 || j == 0) {
            return;
        }
        sALogFuncAddr = j;
        try {
            if (getCronetHttpClient() != null) {
                long j2 = sALogFuncAddr;
                C1A5E.LIZ();
                C1A5E.LIZJ.setAlogFuncAddr(j2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ttn.tta3", "lam145alini12", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
