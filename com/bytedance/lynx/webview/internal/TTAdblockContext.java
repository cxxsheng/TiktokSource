package com.bytedance.lynx.webview.internal;

import X.C21697819p7;
import X.C21701719pk;
import X.C21703519q2;
import X.C21704819qF;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.adblock.TTAdblockClient;
import com.bytedance.lynx.webview.glue.ISdkToGlue;
import com.bytedance.lynx.webview.glue.TTWebProviderWrapper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes41.dex */
public final class TTAdblockContext {
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public final AtomicBoolean LIZ = new AtomicBoolean(false);

    public enum AdblockMode {
        SMART_MODE(0),
        SDK_ADBLOCK_MODE(1),
        TTWEBVIEW_ADBLOCK_MODE(2);

        public final int code;

        public int getCode() {
            return this.code;
        }

        public static AdblockMode getModeFromInt(int i) {
            AdblockMode adblockMode = SMART_MODE;
            if (i == adblockMode.code) {
                return adblockMode;
            }
            AdblockMode adblockMode2 = SDK_ADBLOCK_MODE;
            if (i == adblockMode2.code) {
                return adblockMode2;
            }
            AdblockMode adblockMode3 = TTWEBVIEW_ADBLOCK_MODE;
            if (i == adblockMode3.code) {
                return adblockMode3;
            }
            return adblockMode;
        }

        AdblockMode(int i) {
            this.code = i;
        }
    }

    public static void LIZIZ() {
        TTWebProviderWrapper tTWebProviderWrapperLJIIIZ = TTWebContext.getInstance().LIZIZ.LJIIIZ();
        if (tTWebProviderWrapperLJIIIZ != null) {
            tTWebProviderWrapperLJIIIZ.ensureFactoryProviderCreated(false);
        }
    }

    public static boolean LIZLLL() {
        boolean z;
        AtomicBoolean atomicBoolean = LIZIZ;
        synchronized (atomicBoolean) {
            if (atomicBoolean.compareAndSet(false, true)) {
                LIZJ.set(LIZ());
            }
            z = LIZJ.get();
        }
        return z;
    }

    public static boolean LIZJ() {
        if (LIZLLL()) {
            ISdkToGlue iSdkToGlueLIZ = C21704819qF.LIZ();
            if (iSdkToGlueLIZ == null) {
                return false;
            }
            return ((C21701719pk) iSdkToGlueLIZ).isAdblockEffective();
        }
        TTAdblockClient tTAdblockClient = C21697819p7.LIZ;
        if (!tTAdblockClient.LIZLLL() || tTAdblockClient.LJ.LIZ == null) {
            return false;
        }
        return true;
    }

    public static boolean LIZ() {
        ISdkToGlue iSdkToGlueLIZ;
        LIZIZ();
        int i = C21703519q2.LIZ[AdblockMode.getModeFromInt(Setting.LIZLLL().LJ(AdblockMode.SMART_MODE.getCode(), "sdk_adblock_mode")).ordinal()];
        if (i != 1) {
            if (i != 2) {
                return true;
            }
            return false;
        }
        TTWebContext.getInstance().getClass();
        try {
            if (TTWebContext.LJIIJJI(false).matches(Setting.LIZLLL().LJII("sdk_adblock_whitelist"))) {
                return false;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.in.TTAdblockContext", "canUseTTwebviewAdblock", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (TTWebContext.LJIILL() && (iSdkToGlueLIZ = C21704819qF.LIZ()) != null && ((C21701719pk) iSdkToGlueLIZ).isTTwebviewAdblockAvailable()) {
            return true;
        }
        return false;
    }

    public void onAdblockEvent(final String str) {
        TTWebContext.LJJIFFI(new Runnable(str) { // from class: X.19qb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getClass();
            }
        });
    }
}
