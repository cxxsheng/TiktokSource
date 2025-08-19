package com.ss.android.ugc.aweme.feed.monitor;

import X.PixelCopyOnPixelCopyFinishedListenerC828020WTl;
import X.RunnableC828010WTk;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.view.PixelCopy;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class BlackScreenDetector {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(367));
    public static final RunnableC828010WTk LIZIZ = RunnableC828010WTk.a;

    public static void LIZ(Window window, Rect rect, Bitmap bitmap, PixelCopyOnPixelCopyFinishedListenerC828020WTl pixelCopyOnPixelCopyFinishedListenerC828020WTl, Handler handler) {
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
            PixelCopy.request(window, rect, bitmap, pixelCopyOnPixelCopyFinishedListenerC828020WTl, handler);
            return;
        }
        Object[] objArr = {window, rect, bitmap, pixelCopyOnPixelCopyFinishedListenerC828020WTl, handler};
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
            PixelCopy.request(window, rect, bitmap, pixelCopyOnPixelCopyFinishedListenerC828020WTl, handler);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/Window;Landroid/graphics/Rect;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
        extraInfo.setHashTokenValue(137856577);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        PixelCopy.request(window, rect, bitmap, pixelCopyOnPixelCopyFinishedListenerC828020WTl, handler);
    }

    public static void LIZIZ(int i, long j, boolean z) {
        String str;
        try {
            JSONObject jSONObject = new JSONObject();
            if (z) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            jSONObject.put("is_black", str);
            jSONObject.put("net_connected", ProfileManager.VERSION);
            jSONObject.put("detect_cost", j);
            jSONObject.put("error_code", i);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_dark_screen_monitor", jSONObject, "com.ss.android.ugc.aweme.feed.monitor.BlackScreenDetector", "com.ss.android.ugc.aweme.feed.monitor.BlackScreenDetector", "monitor", "(ZZJI)V", "0");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mon.bla2", "mo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
