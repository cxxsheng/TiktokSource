package com.bytedance.lynx.webview.adblock;

import X.C21732619uj;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.adblock.TTWebViewAdblockWrapper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes41.dex */
public class TTWebViewAdblockWrapper {
    public long LIZ;
    public C21732619uj LIZIZ;

    public static final native boolean nativeDeserialize(long j);

    public static final native void nativeDestroy(long j);

    public static final native void nativeEnableLog(long j, boolean z);

    public static final native int nativeGetEngineVersion();

    public static final native long nativeInit(String str);

    public static final native long nativeInitV2(String str, String str2);

    public static final native boolean nativeParseRulesFiles(long j, String str, String str2);

    public static final native boolean nativeParseRulesString(long j, String str);

    public static final native boolean nativeSerialize(long j);

    public static final native boolean nativeShouldBlockUrlRequest(long j, String str, String str2, int i, boolean z);

    public static final native String nativeShouldHidingElement(long j, String str);

    public static void LIZ(long j) {
        try {
            nativeDestroy(j);
        } catch (UnsatisfiedLinkError e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.adblock.TTWebViewAdblockWrapper", "des", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
        }
    }

    public final boolean LIZJ(String str) {
        try {
            return nativeParseRulesString(this.LIZ, str);
        } catch (UnsatisfiedLinkError e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.adblock.TTWebViewAdblockWrapper", "parseRulesString", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            return false;
        }
    }

    public final String LJ(String str) {
        try {
            return nativeShouldHidingElement(this.LIZ, str);
        } catch (UnsatisfiedLinkError e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.adblock.TTWebViewAdblockWrapper", "shouldHidingElement", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            return "";
        }
    }

    public final boolean LIZIZ(String str, String str2) {
        try {
            return nativeParseRulesFiles(this.LIZ, str, str2);
        } catch (UnsatisfiedLinkError e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.adblock.TTWebViewAdblockWrapper", "parseRulesFiles", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            return false;
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.19pC] */
    public TTWebViewAdblockWrapper(String str, String str2) {
        try {
            try {
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.adblock.TTWebViewAdblockWrapper", "getEngineVersion", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            }
            if (nativeGetEngineVersion() < 4) {
                this.LIZ = nativeInit(str);
            } else {
                this.LIZ = nativeInitV2(str, str2);
            }
            this.LIZIZ = new C21732619uj(this, new Runnable(this.LIZ) { // from class: X.19pC
                public CallbackRunnable _d_p;
                public final long a;

                @Override // java.lang.Runnable
                public final void run() {
                    TTWebViewAdblockWrapper.LIZ(this.a);
                }

                {
                    this.a = j;
                }
            });
        } catch (UnsatisfiedLinkError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ly.we.adblock.TTWebViewAdblockWrapper", "<i", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
        }
    }

    public final boolean LIZLLL(int i, String str, String str2) {
        try {
            return nativeShouldBlockUrlRequest(this.LIZ, str, str2, i, false);
        } catch (UnsatisfiedLinkError e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.adblock.TTWebViewAdblockWrapper", "shouldBlockUrlRequest", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            return false;
        }
    }
}
