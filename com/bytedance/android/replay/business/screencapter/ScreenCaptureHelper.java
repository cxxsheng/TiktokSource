package com.bytedance.android.replay.business.screencapter;

import X.AbstractC468680IJj;
import X.C0IJY;
import X.C0XNV;
import X.C0XNY;
import X.C468670IJi;
import X.C468700IJl;
import X.C851880XNf;
import android.app.Application;
import android.content.ContentResolver;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.view.Display;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.replay.business.screencapter.ScreenCaptureHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class ScreenCaptureHelper {
    public static boolean LJ;
    public static final TransmitHandler LJI;
    public static Runnable LJII;
    public static final C468700IJl LJIIIIZZ;
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(23));
    public static int LIZLLL = -1;
    public static long LJFF = -1;

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0IJl] */
    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ScreenCaptureHelper_<clinit>_handler");
        LJI = transmitHandler;
        LJIIIIZZ = new DisplayManager.DisplayListener() { // from class: X.0IJl
            @Override // android.hardware.display.DisplayManager.DisplayListener
            public final void onDisplayChanged(int i) {
            }

            @Override // android.hardware.display.DisplayManager.DisplayListener
            public final void onDisplayRemoved(int i) {
                Display display;
                try {
                    DisplayManager displayManager = (DisplayManager) ScreenCaptureHelper.LIZJ.getValue();
                    if (displayManager != null) {
                        display = displayManager.getDisplay(i);
                    } else {
                        display = null;
                    }
                    Function3<? super Integer, ? super String, ? super String, Unit> function3 = ReplayContext.LIZLLL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onDisplayRemoved: displayId = ");
                    sb.append(i);
                    sb.append("; isRecording = ");
                    sb.append(ScreenCaptureHelper.LJ);
                    sb.append(" display = ");
                    sb.append(display);
                    sb.append(" addedDisplayId = ");
                    sb.append(ScreenCaptureHelper.LIZLLL);
                    function3.invoke(4, "ReplayAndroid", StringBuilderCache.release(sb));
                    Runnable runnable = ScreenCaptureHelper.LJII;
                    if (runnable != null) {
                        QmiHandler.removeCallbacks2(ScreenCaptureHelper.LJI, runnable);
                        ScreenCaptureHelper.LJII = null;
                    }
                    if (i == ScreenCaptureHelper.LIZLLL && display == null && ScreenCaptureHelper.LJ) {
                        ScreenCaptureHelper.LIZIZ(i);
                        return;
                    }
                    Function3<? super Integer, ? super String, ? super String, Unit> function32 = ReplayContext.LIZLLL;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onDisplayRemoved: ignore ");
                    sb2.append(i);
                    function32.invoke(4, "ReplayAndroid", StringBuilderCache.release(sb2));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.rep2.bu.screencapter.ScreenCaptureHelper$displayListener$1", "onDisplayRemoved", "java/lang/Exception", ProfileManager.VERSION);
                    ScreenCaptureHelper.LJ = false;
                    ScreenCaptureHelper.LJFF = System.currentTimeMillis();
                    ScreenCaptureHelper.LIZLLL = -1;
                    Function3<? super Integer, ? super String, ? super String, Unit> function33 = ReplayContext.LIZLLL;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onDisplayRemoved: ");
                    sb3.append(e);
                    function33.invoke(6, "ReplayAndroid", StringBuilderCache.release(sb3));
                    Function2<? super String, ? super Map<String, String>, Unit> function2 = ReplayContext.LIZJ;
                    if (function2 != null) {
                        function2.invoke("replay_screen_capture", MapsKt__MapsKt.mapOf(TuplesKt.to("trigger", "screen_record_end"), TuplesKt.to("result", "error_end_record")));
                    }
                }
            }

            @Override // android.hardware.display.DisplayManager.DisplayListener
            public final void onDisplayAdded(final int i) {
                Display display;
                try {
                    if (!ReplayContext.LJ.invoke().booleanValue()) {
                        Function3<? super Integer, ? super String, ? super String, Unit> function3 = ReplayContext.LIZLLL;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onDisplayAdded: ");
                        sb.append(i);
                        sb.append(' ');
                        sb.append(ScreenCaptureHelper.LJ);
                        sb.append(", ignore by enable function");
                        function3.invoke(4, "ReplayAndroid", StringBuilderCache.release(sb));
                        return;
                    }
                    if (ReplayContext.LIZIZ.invoke().booleanValue()) {
                        Function3<? super Integer, ? super String, ? super String, Unit> function32 = ReplayContext.LIZLLL;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onDisplayAdded: ");
                        sb2.append(i);
                        sb2.append(' ');
                        sb2.append(ScreenCaptureHelper.LJ);
                        sb2.append(", ignore by app is background");
                        function32.invoke(4, "ReplayAndroid", StringBuilderCache.release(sb2));
                        return;
                    }
                    boolean z = C851940XNl.LIZ;
                    if (C851940XNl.LIZ) {
                        ReplayContext.LIZLLL.invoke(4, "ReplayAndroid", "is in Oppo Feedback");
                        return;
                    }
                    DisplayManager displayManager = (DisplayManager) ScreenCaptureHelper.LIZJ.getValue();
                    if (displayManager != null) {
                        display = displayManager.getDisplay(i);
                    } else {
                        display = null;
                    }
                    Function3<? super Integer, ? super String, ? super String, Unit> function33 = ReplayContext.LIZLLL;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onDisplayAdded: ");
                    sb3.append(i);
                    sb3.append(' ');
                    sb3.append(ScreenCaptureHelper.LJ);
                    sb3.append(' ');
                    sb3.append(display);
                    function33.invoke(4, "ReplayAndroid", StringBuilderCache.release(sb3));
                    if (System.currentTimeMillis() - ScreenCaptureHelper.LJFF < 1000) {
                        Function3<? super Integer, ? super String, ? super String, Unit> function34 = ReplayContext.LIZLLL;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("onDisplayAdded: ");
                        sb4.append(i);
                        sb4.append(' ');
                        sb4.append(ScreenCaptureHelper.LJ);
                        sb4.append(", ignore");
                        function34.invoke(4, "ReplayAndroid", StringBuilderCache.release(sb4));
                        return;
                    }
                    if (display == null && !ScreenCaptureHelper.LJ) {
                        Function3<? super Integer, ? super String, ? super String, Unit> function35 = ReplayContext.LIZLLL;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("onDisplayAdded: ");
                        sb5.append(i);
                        sb5.append(" start record");
                        function35.invoke(4, "ReplayAndroid", StringBuilderCache.release(sb5));
                        Function2<? super String, ? super Map<String, String>, Unit> function2 = ReplayContext.LIZJ;
                        if (function2 != null) {
                            function2.invoke("replay_screen_capture", MapsKt__MapsKt.mapOf(TuplesKt.to("trigger", "screen_record_end"), TuplesKt.to("result", "success_start_record")));
                        }
                        ScreenCaptureHelper.LIZLLL = i;
                        ScreenCaptureHelper.LJ = true;
                        Runnable runnable = ScreenCaptureHelper.LJII;
                        if (runnable != null) {
                            QmiHandler.removeCallbacks2(ScreenCaptureHelper.LJI, runnable);
                        }
                        Runnable runnable2 = new Runnable() { // from class: X.0IJm
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (ScreenCaptureHelper.LJ) {
                                    Function3<? super Integer, ? super String, ? super String, Unit> function36 = ReplayContext.LIZLLL;
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append("Auto end recording by timeout (displayId=");
                                    sb6.append(i);
                                    sb6.append(')');
                                    function36.invoke(5, "ReplayAndroid", StringBuilderCache.release(sb6));
                                    ScreenCaptureHelper.LIZIZ(i);
                                }
                            }
                        };
                        ScreenCaptureHelper.LJI.postDelayed(runnable2, ReplayContext.LJI.LJ.LIZIZ);
                        ScreenCaptureHelper.LJII = runnable2;
                        C851880XNf.LIZJ(C851880XNf.LIZJ, new C0XNY(C468720IJn.LIZ, true, null, 0L, null, 28));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.rep2.bu.screencapter.ScreenCaptureHelper$displayListener$1", "onDisplayAdded", "java/lang/Exception", ProfileManager.VERSION);
                    ScreenCaptureHelper.LJ = false;
                    ScreenCaptureHelper.LJFF = System.currentTimeMillis();
                    ScreenCaptureHelper.LIZLLL = -1;
                    Function3<? super Integer, ? super String, ? super String, Unit> function36 = ReplayContext.LIZLLL;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("onDisplayAdded: ");
                    sb6.append(e);
                    function36.invoke(6, "ReplayAndroid", StringBuilderCache.release(sb6));
                    Function2<? super String, ? super Map<String, String>, Unit> function22 = ReplayContext.LIZJ;
                    if (function22 != null) {
                        function22.invoke("replay_screen_capture", MapsKt__MapsKt.mapOf(TuplesKt.to("trigger", "screen_record_end"), TuplesKt.to("result", "error_start_record")));
                    }
                }
            }
        };
    }

    public static void LIZJ(Application application) {
        boolean z;
        if (application != null) {
            if (Build.VERSION.SDK_INT > 28) {
                z = true;
            } else {
                z = false;
            }
            ContentResolver contentResolver = application.getContentResolver();
            Uri uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
            Uri uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
            Intrinsics.checkNotNullExpressionValue(uri2, "MediaStore.Video.Media.EXTERNAL_CONTENT_URI");
            LIZ(contentResolver, uri, z, new C0IJY(uri2));
            ContentResolver contentResolver2 = application.getContentResolver();
            Uri uri3 = MediaStore.Video.Media.INTERNAL_CONTENT_URI;
            Uri uri4 = MediaStore.Video.Media.INTERNAL_CONTENT_URI;
            Intrinsics.checkNotNullExpressionValue(uri4, "MediaStore.Video.Media.INTERNAL_CONTENT_URI");
            LIZ(contentResolver2, uri3, z, new C0IJY(uri4));
        }
    }

    public static void LIZIZ(int i) {
        String str;
        LJ = false;
        LJFF = System.currentTimeMillis();
        LIZLLL = -1;
        Function3<? super Integer, ? super String, ? super String, Unit> function3 = ReplayContext.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Manually end recording: ");
        sb.append(i);
        function3.invoke(4, "ReplayAndroid", StringBuilderCache.release(sb));
        Function2<? super String, ? super Map<String, String>, Unit> function2 = ReplayContext.LIZJ;
        if (function2 != null) {
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("trigger", "screen_record_end");
            if (LJII != null) {
                str = "timeout_end_record";
            } else {
                str = "success_end_record";
            }
            pairArr[1] = TuplesKt.to("result", str);
            function2.invoke("replay_screen_capture", MapsKt__MapsKt.mapOf(pairArr));
        }
        C851880XNf c851880XNf = C851880XNf.LIZJ;
        C468670IJi c468670IJi = C468670IJi.LIZ;
        C851880XNf.LIZJ(c851880XNf, new C0XNY(c468670IJi, false, null, 0L, null, 28));
        C851880XNf.LIZLLL(new C0XNV(c468670IJi, null, null, 0L, 14), null);
    }

    public static void LIZ(ContentResolver contentResolver, Uri uri, boolean z, AbstractC468680IJj abstractC468680IJj) {
        CallbackContextCarrier.captureAndSet(abstractC468680IJj);
        if (!HeliosOptimize.shouldSkip(100600, contentResolver)) {
            Object[] objArr = {uri, Boolean.valueOf(z), abstractC468680IJj};
            if (!HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(-1125900657);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.registerContentObserver(uri, z, abstractC468680IJj);
    }
}
