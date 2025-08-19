package com.lynx.canvas;

import X.C1804620wx7;
import android.os.Looper;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.behavior.ui.krypton.LynxKryptonHelper;

/* loaded from: classes26.dex */
public class LynxCanvasDownStreamManager {
    public static native long nativeAddSurface(long j, String str, Surface surface, int i, int i2, int i3);

    public static native void nativeRemoveSurface(long j, String str, long j2);

    public LynxCanvasDownStreamManager() {
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
        } else {
            throw new IllegalStateException("CanvasDownStreamSurfaceManager should be used on main thread only.");
        }
    }

    public static void LIZIZ(String str, long j, LynxView lynxView) {
        LynxKryptonHelper lynxKryptonHelperLIZ = C1804620wx7.LIZ(lynxView);
        if (lynxKryptonHelperLIZ == null) {
            KryptonLLog.e("KryptonDownStreamMgr", "LynxView may be not inited / destroyed or current card do not enable canvas.");
        } else {
            long jNewNativeCanvasAppWeakPtr = lynxKryptonHelperLIZ.getCanvasManager().newNativeCanvasAppWeakPtr();
            if (jNewNativeCanvasAppWeakPtr != 0) {
                nativeRemoveSurface(jNewNativeCanvasAppWeakPtr, str, j);
                return;
            }
        }
        KryptonLLog.e("KryptonDownStreamMgr", "canvas app weak ptr is nullptr.");
    }

    public static long LIZ(LynxView lynxView, String str, Surface surface, int i, int i2) {
        LynxKryptonHelper lynxKryptonHelperLIZ = C1804620wx7.LIZ(lynxView);
        if (lynxKryptonHelperLIZ == null) {
            KryptonLLog.e("KryptonDownStreamMgr", "LynxView may be not inited / destroyed or current card do not enable canvas.");
        } else {
            long jNewNativeCanvasAppWeakPtr = lynxKryptonHelperLIZ.getCanvasManager().newNativeCanvasAppWeakPtr();
            if (jNewNativeCanvasAppWeakPtr != 0) {
                return nativeAddSurface(jNewNativeCanvasAppWeakPtr, str, surface, i, i2, 0);
            }
        }
        KryptonLLog.e("KryptonDownStreamMgr", "canvas app weak ptr is nullptr.");
        return 0L;
    }
}
