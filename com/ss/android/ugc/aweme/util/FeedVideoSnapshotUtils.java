package com.ss.android.ugc.aweme.util;

import X.C1685830trW;
import X.C1685840trX;
import X.C1690690tzM;
import X.C20059413Tx;
import X.C215500la;
import X.InterfaceC1685930trg;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.experiment.SnapshotBitmapMemoryExp;
import com.ss.android.ugc.aweme.util.FeedVideoSnapshotUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.exp.model.StringList;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedVideoSnapshotUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(int i, Integer num, String str, String str2) {
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("type", String.valueOf(i)), TuplesKt.to("enter_from", str), TuplesKt.to("enter_method", str2));
        if (num != null) {
            mapMutableMapOf.put("error_code", num.toString());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("visual_pause_entrance_error_monitor", (Map<String, String>) mapMutableMapOf, "com.ss.android.ugc.aweme.util.FeedVideoSnapshotUtils", "com.ss.android.ugc.aweme.util.FeedVideoSnapshotUtils", "reportErrorMonitor", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "0");
    }

    /* JADX WARN: Not initialized variable reg: 10, insn: 0x012f: INVOKE (r0v2 ?? I:int), (r3v0 ?? I:java.lang.Integer), (r10 I:java.lang.String), (r11 I:java.lang.String) STATIC call: com.ss.android.ugc.aweme.util.FeedVideoSnapshotUtils.LIZJ(int, java.lang.Integer, java.lang.String, java.lang.String):void A[MD:(int, java.lang.Integer, java.lang.String, java.lang.String):void (m)] (LINE:117899567), block:B:77:0x0122 */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x012f: INVOKE (r0v2 ?? I:int), (r3v0 ?? I:java.lang.Integer), (r10v0 ?? I:java.lang.String), (r11 I:java.lang.String) STATIC call: com.ss.android.ugc.aweme.util.FeedVideoSnapshotUtils.LIZJ(int, java.lang.Integer, java.lang.String, java.lang.String):void A[MD:(int, java.lang.Integer, java.lang.String, java.lang.String):void (m)] (LINE:117899567), block:B:77:0x0122 */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.024J] */
    public static void LIZ(final View view, final String str, final String str2, final boolean z, Integer num, Integer num2, final Function2 callback) {
        String strLIZJ;
        String strLIZJ2;
        final SurfaceView surfaceView;
        Bitmap.Config config;
        SurfaceHolder holder;
        Surface surface;
        TextureView textureView;
        int width;
        int height;
        Bitmap bitmap;
        DisplayMetrics displayMetrics;
        Bitmap.Config config2;
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            int i = 1;
            if (view instanceof KeepSurfaceTextureView) {
                if ((view instanceof KeepSurfaceTextureView) && (textureView = (TextureView) view) != null) {
                    if (num != null) {
                        width = num.intValue();
                    } else {
                        width = textureView.getWidth();
                    }
                    if (num2 == null) {
                        height = textureView.getHeight();
                    } else {
                        height = num2.intValue();
                    }
                    if (textureView.isAvailable() && width > 0 && height > 0) {
                        Resources resources = textureView.getResources();
                        if (resources != null) {
                            displayMetrics = resources.getDisplayMetrics();
                        } else {
                            displayMetrics = null;
                        }
                        if (((Boolean) SnapshotBitmapMemoryExp.LIZ.getValue()).booleanValue()) {
                            config2 = Bitmap.Config.RGB_565;
                        } else {
                            config2 = Bitmap.Config.ARGB_8888;
                        }
                        bitmap = textureView.getBitmap(Bitmap.createBitmap(displayMetrics, width, height, config2));
                        if (bitmap != null) {
                            callback.invoke(bitmap, 0);
                            return;
                        }
                    } else {
                        bitmap = null;
                    }
                    if (!z) {
                        callback.invoke(bitmap, 2);
                        i = 2;
                    } else {
                        C20059413Tx.LJ.postDelayed(new Runnable() { // from class: X.023h
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                FeedVideoSnapshotUtils.LIZ(view, str, str2, false, null, null, callback);
                            }
                        }, C215500la.LIZ);
                    }
                    LIZJ(i, null, str, str2);
                    return;
                }
                return;
            }
            if (view instanceof SurfaceView) {
                if ((view instanceof SurfaceView) && (surfaceView = (SurfaceView) view) != null) {
                    int i2 = Build.VERSION.SDK_INT;
                    if (i2 == 28) {
                        config = Bitmap.Config.ARGB_8888;
                    } else {
                        config = Bitmap.Config.RGB_565;
                    }
                    int width2 = view.getWidth();
                    int height2 = view.getHeight();
                    if (width2 > 0 && height2 > 0) {
                        final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width2, height2, config);
                        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                        if (i2 >= 24 && (holder = surfaceView.getHolder()) != null && (surface = holder.getSurface()) != null && surface.isValid()) {
                            final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.util.FeedVideoSnapshotUtils$getVideoSnapshot$2$originalPixelCopyFuncCall$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(0);
                                }

                                /* JADX WARN: Removed duplicated region for block: B:10:0x006b  */
                                @Override // kotlin.jvm.functions.Function0
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                                    /*
                                        r19 = this;
                                        r0 = r19
                                        android.view.SurfaceView r1 = r2
                                        android.graphics.Bitmap r14 = r3
                                        X.024I r12 = new X.024I
                                        kotlin.jvm.functions.Function2<android.graphics.Bitmap, java.lang.Integer, kotlin.Unit> r13 = r4
                                        boolean r15 = r5
                                        java.lang.String r3 = r6
                                        java.lang.String r2 = r7
                                        android.view.View r0 = r8
                                        r16 = r3
                                        r17 = r2
                                        r18 = r0
                                        r12.<init>()
                                        X.0252 r2 = X.C20059413Tx.LJ
                                        java.lang.Class<android.view.PixelCopy> r0 = android.view.PixelCopy.class
                                        r4 = 102104(0x18ed8, float:1.43078E-40)
                                        boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r0)
                                        if (r0 != 0) goto L6b
                                        r0 = 4
                                        java.lang.Object[] r9 = new java.lang.Object[r0]
                                        r3 = 0
                                        r9[r3] = r1
                                        r0 = 1
                                        r9[r0] = r14
                                        r0 = 2
                                        r9[r0] = r12
                                        r0 = 3
                                        r9[r0] = r2
                                        java.lang.Class<android.view.PixelCopy> r0 = android.view.PixelCopy.class
                                        boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r0, r9)
                                        if (r0 != 0) goto L6b
                                        com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
                                        r4.<init>()
                                        com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
                                        java.lang.String r0 = "(Landroid/view/SurfaceView;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V"
                                        r11.<init>(r3, r0)
                                        r0 = 232397511(0xdda1ac7, float:1.3441734E-30)
                                        r11.setHashTokenValue(r0)
                                        r11.psm = r3
                                        r5 = 102104(0x18ed8, float:1.43078E-40)
                                        java.lang.String r6 = "android/view/PixelCopy"
                                        java.lang.String r7 = "request"
                                        java.lang.Class<android.view.PixelCopy> r8 = android.view.PixelCopy.class
                                        java.lang.String r10 = "void"
                                        com.bytedance.helios.statichook.api.Result r0 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
                                        boolean r0 = r0.isIntercept()
                                        if (r0 == 0) goto L6b
                                    L68:
                                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                        return r0
                                    L6b:
                                        android.view.PixelCopy.request(r1, r14, r12, r2)
                                        goto L68
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.util.FeedVideoSnapshotUtils$getVideoSnapshot$2$originalPixelCopyFuncCall$1.invoke():java.lang.Object");
                                }
                            };
                            StringList surfaceControlSnapshotSupportScenes = PlayerSettingCenter.getSurfaceControlSnapshotSupportScenes();
                            if (surfaceControlSnapshotSupportScenes != null && !surfaceControlSnapshotSupportScenes.isEmpty()) {
                                ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).execCommand(new C1685840trX(new C1685830trW(new InterfaceC1685930trg() { // from class: X.024J
                                    @Override // X.InterfaceC1685930trg
                                    public final void LIZ(final Bitmap bitmap2) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("onSnapshotFinished, bitmap = ");
                                        sb.append(bitmap2);
                                        ALog.d("FeedVideoSnapshotUtils", StringBuilderCache.release(sb));
                                        if (bitmap2 != null) {
                                            AnonymousClass0252 anonymousClass0252 = C20059413Tx.LJ;
                                            final Function2<Bitmap, Integer, Unit> function2 = callback;
                                            anonymousClass0252.post(new Runnable() { // from class: X.023j
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    function2.invoke(bitmap2, 0);
                                                }
                                            });
                                            return;
                                        }
                                        function0.invoke();
                                    }
                                })));
                                return;
                            } else {
                                function0.invoke();
                                return;
                            }
                        }
                        callback.invoke(null, 6);
                        LIZJ(6, null, str, str2);
                        return;
                    }
                    callback.invoke(null, 7);
                    LIZJ(7, null, str, str2);
                    return;
                }
                return;
            }
            callback.invoke(null, 5);
            LIZJ(5, null, str, str2);
        } catch (OutOfMemoryError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.uti.fee340", "gvisn", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            LIZJ(8, null, strLIZJ, strLIZJ2);
            callback.invoke(null, 8);
        }
    }
}
