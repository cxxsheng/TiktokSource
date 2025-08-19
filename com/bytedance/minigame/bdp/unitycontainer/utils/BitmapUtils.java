package com.bytedance.minigame.bdp.unitycontainer.utils;

import X.C473820IbJ;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.util.BlankScreenUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS80S0200100_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BitmapUtils {
    public static final BitmapUtils INSTANCE = new BitmapUtils();

    public interface BitmapListener {
        void callback(Bitmap bitmap);
    }

    public static void com_bytedance_minigame_bdp_unitycontainer_utils_BitmapUtils_1679864209_android_view_PixelCopy_request(Surface surface, Bitmap bitmap, PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener, Handler handler) {
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
            PixelCopy.request(surface, bitmap, onPixelCopyFinishedListener, handler);
            return;
        }
        Object[] objArr = {surface, bitmap, onPixelCopyFinishedListener, handler};
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
            PixelCopy.request(surface, bitmap, onPixelCopyFinishedListener, handler);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/Surface;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
        extraInfo.setHashTokenValue(1679864209);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        PixelCopy.request(surface, bitmap, onPixelCopyFinishedListener, handler);
    }

    public final void getSnapshotBySurfaceView(SurfaceView surfaceView, final BitmapListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (surfaceView != null && surfaceView.getWidth() != 0 && surfaceView.getHeight() != 0) {
            if (Build.VERSION.SDK_INT >= 24) {
                final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(surfaceView.getWidth(), surfaceView.getHeight(), Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(surfaceView… Bitmap.Config.ARGB_8888)");
                try {
                    Surface surface = surfaceView.getHolder().getSurface();
                    PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener = new PixelCopy.OnPixelCopyFinishedListener() { // from class: com.bytedance.minigame.bdp.unitycontainer.utils.BitmapUtils.getSnapshotBySurfaceView.1
                        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                        public final void onPixelCopyFinished(int i) {
                            if (i == 0) {
                                listener.callback(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                            } else {
                                listener.callback(null);
                            }
                        }
                    };
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "BitmapUtils_getSnapshotBySurfaceView");
                    com_bytedance_minigame_bdp_unitycontainer_utils_BitmapUtils_1679864209_android_view_PixelCopy_request(surface, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, onPixelCopyFinishedListener, transmitHandler);
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.bd.uni8.ut.bit5", "getSnapshotBySurfaceView", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getSnapshotBySurfaceView error-->");
                    sb.append(e);
                    BdpLogger.e(StringBuilderCache.release(sb), new Object[0]);
                    return;
                }
            }
            listener.callback(null);
            return;
        }
        listener.callback(null);
    }

    @JvmStatic
    public static final void detectBlank(final BdpAppContext appContext, final Bitmap bitmap, final long j) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (!BlankScreenUtil.LIZLLL()) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis() - j;
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.bytedance.minigame.bdp.unitycontainer.utils.BitmapUtils.detectBlank.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (bitmap == null) {
                    return;
                }
                C473820IbJ c473820IbJ = new C473820IbJ(0);
                c473820IbJ.LJIIIIZZ = jCurrentTimeMillis;
                BlankScreenUtil.LIZIZ(appContext, bitmap, jElapsedRealtime, c473820IbJ).certain(new ALambdaS80S0200100_11(appContext, c473820IbJ, j, 1)).start();
            }
        });
    }
}
