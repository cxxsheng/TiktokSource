package com.ss.android.ugc.aweme.hamlet.impl.world;

import X.AbstractC19797012Qz;
import X.C0HEV;
import X.C0HU1;
import X.C0HU3;
import X.C1223300hpV;
import X.C12QL;
import X.C12QM;
import X.C12QU;
import X.C12R8;
import X.C12R9;
import X.C12RX;
import X.C12TL;
import X.C19795512Qk;
import X.C19796212Qr;
import X.C19797912Ri;
import X.C19800512Si;
import X.C19805412Uf;
import X.C437800GzP;
import X.C442220HFp;
import X.InterfaceC19796712Qw;
import X.InterfaceC19796912Qy;
import X.RunnableC19798112Rk;
import android.app.Application;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Npth;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.scx.constants.SCXError;
import com.bytedance.scx.core.ISCXGameProxy;
import com.bytedance.scx.core.SCXMgr;
import com.ss.android.ugc.aweme.hamlet.api.WorldEngineType;
import com.ss.android.ugc.aweme.hamlet.impl.model.NotificationInfo;
import com.ss.android.ugc.aweme.hamlet.impl.model.WorldMetaData;
import com.ss.android.ugc.aweme.hamlet.impl.model.WorldMetaResponse;
import com.ss.android.ugc.aweme.hamlet.impl.model.XplayExtraInfo;
import com.ss.android.ugc.aweme.hamlet.impl.net.HamletApi;
import com.ss.android.ugc.aweme.hamlet.impl.rtc.HamletWorldRtcMgr;
import com.ss.android.ugc.aweme.hamlet.impl.test.DebugHelper;
import com.ss.android.ugc.aweme.hamlet.impl.util.HamletPool;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivity;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivityManager;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor;
import com.ss.android.ugc.aweme.hamlet.impl.world.proxy.CloudWorldProxy;
import com.ss.android.ugc.aweme.hamlet.impl.world.proxy.NativeWorldProxy;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.disposables.Disposable;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.ALambdaS92S1200000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class WorldActivityManager implements C0HEV {
    public static String LIZIZ;
    public static C12QU LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static boolean LJFF;
    public static JSONObject LJI;
    public static boolean LJII;
    public static Disposable LJIIIIZZ;
    public static boolean LJIIIZ;
    public static boolean LJIIJ;
    public static WorldActivity LJIIJJI;
    public static boolean LJIIL;
    public static boolean LJIILIIL;
    public static final WorldActivityManager LIZ = new WorldActivityManager();
    public static final RunnableC19798112Rk LJIILJJIL = RunnableC19798112Rk.a;
    public static final C19795512Qk LJIILL = new InterfaceC19796712Qw() { // from class: X.12Qk
        @Override // X.InterfaceC19796712Qw, X.InterfaceC19795812Qn
        public void onEvent(C12QG event) {
            WorldActivity worldActivity;
            Intrinsics.checkNotNullParameter(event, "event");
            C19795612Ql.onEvent(this, event);
            C12QU c12qu = WorldActivityManager.LIZJ;
            if (c12qu != null) {
                c12qu.onEngineEvent(event);
            }
            if (C19761312Dg.LIZIZ[event.LIZ.ordinal()] == 1 && DebugHelper.LIZ() && DebugHelper.LJIILJJIL && (worldActivity = WorldActivityManager.LJIIJJI) != null) {
                worldActivity.X3();
            }
        }

        @Override // X.InterfaceC19795812Qn
        public final void LIZJ(ISCXGameProxy.State state) {
            WorldActivity worldActivity;
            Intrinsics.checkNotNullParameter(state, "state");
            C19795612Ql.LIZJ(state);
            C12QL.LIZ("engineStateChanged", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("state", state.name())), null);
            int i = C19761312Dg.LIZ[state.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if ((i == 3 || i == 4) && (worldActivity = WorldActivityManager.LJIIJJI) != null) {
                        worldActivity.a4();
                    }
                } else {
                    ISCXGameProxy iSCXGameProxyLIZIZ = WorldActivityManager.LIZIZ();
                    if (iSCXGameProxyLIZIZ != null) {
                        iSCXGameProxyLIZIZ.LJJI();
                    }
                    C12R8.LJIILIIL();
                }
            } else {
                ISCXGameProxy iSCXGameProxyLIZIZ2 = WorldActivityManager.LIZIZ();
                if (iSCXGameProxyLIZIZ2 != null) {
                    iSCXGameProxyLIZIZ2.LJJI();
                }
                C12R8.LJIILIIL();
            }
            C12QU c12qu = WorldActivityManager.LIZJ;
        }

        @Override // X.InterfaceC19795812Qn
        public final void LIZIZ(SCXError error) {
            Integer subErrCode;
            Integer subErrCode2;
            Intrinsics.checkNotNullParameter(error, "error");
            C19795612Ql.LIZ(error);
            if (error.getErrCode() == 2999 && (subErrCode2 = error.getSubErrCode()) != null && subErrCode2.intValue() == 40003) {
                WorldActivity worldActivity = C12R8.LIZJ;
                if (worldActivity != null) {
                    WorldActivity.n4(worldActivity, "Engine Error: Attempt to register dex file with multiple class loaders", true, null, 4);
                }
            } else if (error.getErrCode() == 2999 && (subErrCode = error.getSubErrCode()) != null && subErrCode.intValue() == 40004) {
                C12QW.LJ().storeBoolean("hardware_not_support_unity", true);
            } else {
                WorldActivity worldActivity2 = C12R8.LIZJ;
                if (worldActivity2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("errorCallback onError, errCode:");
                    sb.append(error.getErrCode());
                    sb.append(", errMsg:");
                    sb.append(error.getErrMsg());
                    sb.append(", extraData:");
                    sb.append(error.getExtraData());
                    sb.append(",subErrCode:");
                    sb.append(error.getSubErrCode());
                    WorldActivity.n4(worldActivity2, StringBuilderCache.release(sb), true, null, 4);
                }
            }
            C12QU c12qu = WorldActivityManager.LIZJ;
        }

        @Override // X.InterfaceC19795812Qn
        public final void LIZ(String str, SCXError sCXError, JSONObject jSONObject) {
            C19795612Ql.LIZIZ(str, jSONObject);
        }
    };

    public static ISCXGameProxy LIZIZ() {
        C12QU c12qu = LIZJ;
        if (c12qu != null) {
            return c12qu.LJ();
        }
        return null;
    }

    public static void LJFF() {
        C12QU c12qu = LIZJ;
        if (c12qu != null) {
            c12qu.LJIIIIZZ();
        }
        LIZJ = null;
        HamletWorldRtcMgr.LIZ.LIZLLL();
        C12RX.LIZ();
        Lazy lazy = HamletPool.LIZ;
        RunnableC19798112Rk runnable = LJIILJJIL;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        QmiHandler.removeCallbacks2((Handler) HamletPool.LIZJ.getValue(), runnable);
        C437800GzP c437800GzP = C437800GzP.LIZ;
        Application context = C1223300hpV.LIZ();
        c437800GzP.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context.getApplicationContext(), c437800GzP);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.uti.bat", "unRegisterBatteryReceiver", "java/lang/Exception", ProfileManager.VERSION);
        }
        LJIIL = true;
        LJI = null;
    }

    public static boolean LJIIIIZZ() {
        ISCXGameProxy.State state;
        ISCXGameProxy iSCXGameProxyLIZIZ = LIZIZ();
        if (iSCXGameProxyLIZIZ != null) {
            state = iSCXGameProxyLIZIZ.LIZ;
        } else {
            state = null;
        }
        boolean zLIZIZ = C12QM.LIZ().LIZIZ();
        if (C12TL.LIZJ()) {
            Lazy lazy = LogUtil.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("shouldRestoreActivity, isNeedRestoreActivity:");
            sb.append(LJII);
            sb.append(", getEngineProxy State:");
            sb.append(state);
            sb.append(",enableMenuRecover:");
            sb.append(zLIZIZ);
            sb.append(",RECOVERY_OPEN:true");
            LogUtil.LIZ("WorldActivity", StringBuilderCache.release(sb));
        }
        if (LJII) {
            if ((state == ISCXGameProxy.State.PLAYING || state == ISCXGameProxy.State.PAUSED) && zLIZIZ) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LJIIIZ() {
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryPauseEngine, unityInitEnd:");
        sb.append(C12R8.LIZLLL);
        sb.append(", addGameViewProtecting:");
        sb.append(LIZLLL);
        LogUtil.LIZ("WorldActivity", StringBuilderCache.release(sb));
        if (LIZLLL) {
            LogUtil.LJI("WorldActivity", "tryPauseEngine abort, addGameViewProtecting");
            return;
        }
        if (!C12R8.LIZLLL) {
            LogUtil.LJI("WorldActivity", "tryPauseEngine abort, unityInitEnd=false");
            return;
        }
        LogUtil.LIZ("WorldActivity", "tryPauseEngine, perform pause");
        ISCXGameProxy iSCXGameProxyLIZIZ = LIZIZ();
        if (iSCXGameProxyLIZIZ != null) {
            iSCXGameProxyLIZIZ.LJIILJJIL();
        }
    }

    @Override // X.C0HEV
    public final void LIZ(final String str) {
        TransmitHandler transmitHandler = C19805412Uf.LIZIZ;
        QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
        transmitHandler.postDelayed(new Runnable() { // from class: X.0HU6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Lazy lazy = HamletPool.LIZ;
                final String str2 = str;
                HamletPool.LIZ(new Runnable() { // from class: X.0HU4
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v20, types: [T, android.graphics.Bitmap] */
                    /* JADX WARN: Type inference failed for: r0v30, types: [T, java.io.File] */
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str3;
                        byte[] byteArray;
                        String absolutePath;
                        String str4 = C19805412Uf.LIZ;
                        final String str5 = str2;
                        Lazy lazy2 = LogUtil.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[@");
                        sb.append(ThreadMethodProxy.currentThread().getName());
                        sb.append("]onCaptureScreen filePath=");
                        sb.append(str5);
                        LogUtil.LIZLLL("ScreenshotShareHelper", StringBuilderCache.release(sb));
                        if (!C0HU1.LIZ().LIZIZ()) {
                            LogUtil.LIZ("ScreenshotShareHelper", "settings disable");
                            WorldTechMonitor.containerFlow(0L, "screenshot", "settings_disable", "");
                            return;
                        }
                        final WorldActivity worldActivity = C12R8.LIZJ;
                        if (worldActivity != null && !worldActivity.isFinishing()) {
                            if (!worldActivity.k) {
                                LogUtil.LIZIZ("ScreenshotShareHelper", "onCaptureScreen failed, activity is not visible");
                                WorldTechMonitor.containerFlow(0L, "screenshot", "activity_background", "");
                                return;
                            }
                            if (C442220HFp.LIZ()) {
                                return;
                            }
                            C12QO.LIZ("hamlet_world_screenshot_event", new JSONObject());
                            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                            if (str5 == null || str5.length() == 0) {
                                LogUtil.LIZIZ("ScreenshotShareHelper", "onCaptureScreen：data is null");
                                try {
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    objectRef.element = C12TA.LIZJ(worldActivity, Boolean.valueOf(C12R8.LJFF));
                                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("onCaptureScreen, generate snapshot cost=");
                                    sb2.append(jCurrentTimeMillis2);
                                    sb2.append("ms");
                                    LogUtil.LIZLLL("ScreenshotShareHelper", StringBuilderCache.release(sb2));
                                    if (objectRef.element != 0) {
                                        str3 = "success";
                                    } else {
                                        str3 = "failed";
                                    }
                                    WorldTechMonitor.containerFlow(jCurrentTimeMillis2, "screenshot", "create_snapshot", str3);
                                    T t2 = objectRef.element;
                                    if (t2 == 0) {
                                        LogUtil.LIZIZ("ScreenshotShareHelper", "onCaptureScreen failed, snapshot is null");
                                        return;
                                    }
                                    Bitmap bitmap = (Bitmap) t2;
                                    int i = 100;
                                    do {
                                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                        bitmap.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
                                        byteArray = byteArrayOutputStream.toByteArray();
                                        i -= 20;
                                        if (byteArray.length < 524288) {
                                            break;
                                        }
                                    } while (i > 60);
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("image_share_screenshot_");
                                    sb3.append(System.currentTimeMillis());
                                    sb3.append(".png");
                                    ?? LIZLLL2 = C12TA.LIZLLL(worldActivity, StringBuilderCache.release(sb3), byteArray);
                                    objectRef2.element = LIZLLL2;
                                    if (LIZLLL2 == 0) {
                                        absolutePath = null;
                                    } else {
                                        absolutePath = LIZLLL2.getAbsolutePath();
                                    }
                                    C19805412Uf.LIZ = absolutePath;
                                    Lazy lazy3 = LogUtil.LIZ;
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("onCaptureScreen, save snapshot file=");
                                    sb4.append(objectRef2.element);
                                    LogUtil.LIZLLL("ScreenshotShareHelper", StringBuilderCache.release(sb4));
                                    WorldTechMonitor.containerFlow(0L, "screenshot", "save_snapshot", C19805412Uf.LIZ);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.scr.ScreenshotShareHelper", "onCaptureScreenImpl", "java/lang/Throwable", ProfileManager.VERSION);
                                    LogUtil.LIZJ("ScreenshotShareHelper", "generateSnapshot failed", th);
                                    WorldTechMonitor.monitorException("screenshot", th);
                                }
                            }
                            HamletPool.LIZJ(new Runnable() { // from class: com.ss.android.ugc.aweme.hamlet.impl.screenshot.ScreenshotShareHelper$onCaptureScreenImpl$1
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    WorldActivity activity = worldActivity;
                                    final Bitmap bitmap2 = objectRef.element;
                                    String absolutePath2 = str5;
                                    if (absolutePath2 == null) {
                                        File file = objectRef2.element;
                                        if (file != null) {
                                            absolutePath2 = file.getAbsolutePath();
                                        } else {
                                            absolutePath2 = null;
                                        }
                                    }
                                    ALambdaS92S1200000_10 aLambdaS92S1200000_10 = new ALambdaS92S1200000_10(str5, (String) objectRef2, (Ref.ObjectRef<File>) worldActivity, (WorldActivity) 2);
                                    Intrinsics.checkNotNullParameter(activity, "activity");
                                    if (!C442220HFp.LIZ()) {
                                        ShareScreenshotDialog shareScreenshotDialog = new ShareScreenshotDialog(activity, absolutePath2, bitmap2, new ALambdaS888S0100000_4((Function1) aLambdaS92S1200000_10, 252));
                                        C442220HFp.LIZ = new WeakReference<>(shareScreenshotDialog);
                                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(shareScreenshotDialog, new DialogInterface.OnDismissListener() { // from class: X.0HEW
                                            @Override // android.content.DialogInterface.OnDismissListener
                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                C442220HFp.LIZ = null;
                                                try {
                                                    Bitmap bitmap3 = bitmap2;
                                                    if (bitmap3 != null && !bitmap3.isRecycled()) {
                                                        bitmap2.recycle();
                                                    }
                                                    C0HEP c0hep = C0HEU.LIZ.LIZ;
                                                    if (c0hep != null) {
                                                        C0HEO c0heo = c0hep.LIZIZ;
                                                        if (c0heo != null) {
                                                            c0heo.LIZLLL();
                                                        }
                                                        C0HEO c0heo2 = c0hep.LIZJ;
                                                        if (c0heo2 != null) {
                                                            c0heo2.LIZLLL();
                                                        }
                                                    }
                                                } catch (Exception e) {
                                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.scr.ShareScreenshotDialogHelper$showDialog$1", "odis", "java/lang/Exception", ProfileManager.VERSION);
                                                }
                                            }
                                        });
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(shareScreenshotDialog);
                                        Lazy lazy4 = HamletPool.LIZ;
                                        HamletPool.LIZIZ(C0HU1.LIZ().LIZJ(), new Runnable() { // from class: X.0HFq
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                Dialog dialog;
                                                if (C442220HFp.LIZ()) {
                                                    C0HU3.LIZ("close");
                                                }
                                                WeakReference<Dialog> weakReference = C442220HFp.LIZ;
                                                if (weakReference != null && (dialog = weakReference.get()) != null) {
                                                    dialog.dismiss();
                                                }
                                            }
                                        });
                                        C0HU3.LIZ("show");
                                    }
                                }
                            });
                            if (str5 == null || str5.length() == 0) {
                                return;
                            }
                            C12QL.LIZ("getImageShareAnchorInfo", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("anchor_scene_name", "system_screenshot")), new VBridgeCallback() { // from class: X.0HU5
                                @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback
                                public final void onTimeout() {
                                    LogUtil.LIZ("ScreenshotShareHelper", "[cache]getImageShareAnchorInfo onTimeout");
                                    WorldTechMonitor.monitorException("screenshot", "[cache]getImageShareAnchorInfo onTimeout");
                                }

                                @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback
                                public final void onSuccess(JSONObject jSONObject) throws IOException {
                                    Lazy lazy4 = LogUtil.LIZ;
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("[cache]getImageShareAnchorInfo onSuccess data=");
                                    sb5.append(jSONObject);
                                    LogUtil.LIZ("ScreenshotShareHelper", StringBuilderCache.release(sb5));
                                    if (jSONObject != null) {
                                        String str6 = C19805412Uf.LIZ;
                                        String str7 = str5;
                                        Bundle bundleLJFF = C19800512Si.LJFF(jSONObject);
                                        try {
                                            if (!C0HU1.LIZ().LIZ()) {
                                                LogUtil.LIZ("ScreenshotShareHelper", "settings cacheFileInfo disable.");
                                                WorldTechMonitor.containerFlow(0L, "screenshot", "settings_cache_disable", "");
                                                return;
                                            }
                                            if (str7 == null) {
                                                LogUtil.LIZIZ("ScreenshotShareHelper", "data null,ignore cacheShareScreenshotContent");
                                                return;
                                            }
                                            bundleLJFF.putString("anchor_scene_name", "system_screenshot");
                                            bundleLJFF.putString("mp_share_image_path", str7);
                                            try {
                                                File canonicalFile = new File(str7).getCanonicalFile().getCanonicalFile();
                                                if (canonicalFile != null) {
                                                    String strLIZ = C0HG0.LIZ(canonicalFile);
                                                    Lazy lazy5 = LogUtil.LIZ;
                                                    StringBuilder sb6 = StringBuilderCache.get();
                                                    sb6.append("onCaptureScreen uri=");
                                                    sb6.append(str7);
                                                    sb6.append(", md5=");
                                                    sb6.append(strLIZ);
                                                    LogUtil.LIZLLL("ScreenshotShareHelper", StringBuilderCache.release(sb6));
                                                    C19805412Uf.LIZ(bundleLJFF, str7, strLIZ);
                                                    LogUtil.LIZLLL("ScreenshotShareHelper", "cacheShareScreenshotContent success");
                                                    return;
                                                }
                                                return;
                                            } catch (IOException e) {
                                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.uti.FileUtil", "getFinalCanonicalFile", "java/io/IOException", ProfileManager.VERSION);
                                                return;
                                            }
                                        } catch (Exception e2) {
                                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ham.im.scr.ScreenshotShareHelper", "cacheShareScreenshotContent", "java/lang/Exception", ProfileManager.VERSION);
                                            Lazy lazy6 = LogUtil.LIZ;
                                            StringBuilder sb7 = StringBuilderCache.get();
                                            sb7.append("get screenshot md5 filed, e=");
                                            sb7.append(e2);
                                            LogUtil.LIZIZ("ScreenshotShareHelper", StringBuilderCache.release(sb7));
                                            WorldTechMonitor.monitorException("screenshot", e2);
                                            return;
                                        }
                                    }
                                    WorldTechMonitor.monitorException("screenshot", "[cache]getImageShareAnchorInfo data is null");
                                }

                                @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback
                                public final void onFailed(int i2, String str6) {
                                    Lazy lazy4 = LogUtil.LIZ;
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("[cache]getImageShareAnchorInfo onFailed code=");
                                    sb5.append(i2);
                                    sb5.append(", failMsg=");
                                    sb5.append(str6);
                                    LogUtil.LIZ("ScreenshotShareHelper", StringBuilderCache.release(sb5));
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append("[cache]getImageShareAnchorInfo onFailed code=");
                                    sb6.append(i2);
                                    sb6.append(", failMsg=");
                                    sb6.append(str6);
                                    WorldTechMonitor.monitorException("screenshot", StringBuilderCache.release(sb6));
                                }
                            });
                            return;
                        }
                        LogUtil.LIZIZ("ScreenshotShareHelper", "onCaptureScreen failed, activity is null");
                        WorldTechMonitor.containerFlow(0L, "screenshot", "activity_finish", "");
                    }
                });
            }
        }, 300L);
    }

    public static void LIZJ(String gameUrl, String str) {
        Intrinsics.checkNotNullParameter(gameUrl, "gameUrl");
        WorldActivity worldActivity = LJIIJJI;
        if (worldActivity != null && !worldActivity.isFinishing()) {
            C12QU c12qu = LIZJ;
            if (c12qu == null) {
                LogUtil.LIZIZ("WorldActivity", "initEngine, worldProxy null");
                return;
            }
            Intrinsics.checkNotNull(c12qu);
            WorldTechMonitor.updateEngineType(c12qu.LJFF());
            WorldTechMonitor.containerFlow(0L, "CreateEngine", null, null);
            C12QU c12qu2 = LIZJ;
            Intrinsics.checkNotNull(c12qu2);
            AbstractC19797012Qz abstractC19797012QzLIZLLL = c12qu2.LIZLLL(gameUrl, str);
            if (C12TL.LIZJ()) {
                Lazy lazy = LogUtil.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initEngine, engineData:");
                sb.append(C19800512Si.LIZLLL(abstractC19797012QzLIZLLL));
                LogUtil.LIZ("WorldActivity", StringBuilderCache.release(sb));
            }
            SCXMgr.LIZ.LIZ(LJIIJJI, abstractC19797012QzLIZLLL, new InterfaceC19796912Qy() { // from class: X.12Qj
                @Override // X.InterfaceC19796912Qy
                public final void LIZ(ISCXGameProxy gameEngineProxy) {
                    Intrinsics.checkNotNullParameter(gameEngineProxy, "gameEngineProxy");
                    Lazy lazy2 = LogUtil.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("initEngine createGameEngine success, gameEngineProxy:");
                    sb2.append(gameEngineProxy);
                    LogUtil.LIZ("WorldActivity", StringBuilderCache.release(sb2));
                    C19795512Qk callback = WorldActivityManager.LJIILL;
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    gameEngineProxy.LIZJ = callback;
                    if (gameEngineProxy.LJIILLIIL()) {
                        ISCXGameProxy iSCXGameProxyLIZIZ = WorldActivityManager.LIZIZ();
                        if (iSCXGameProxyLIZIZ != null) {
                            iSCXGameProxyLIZIZ.LJJI();
                        }
                        C12R8.LJIILIIL();
                    }
                }

                @Override // X.InterfaceC19796912Qy
                public final void LIZIZ(SCXError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    String strLIZLLL = C19800512Si.LIZLLL(error);
                    Lazy lazy2 = LogUtil.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("initEngine createGameEngine failed, error:");
                    sb2.append(strLIZLLL);
                    LogUtil.LIZIZ("WorldActivity", StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Create game engine failed, error:");
                    sb3.append(strLIZLLL);
                    C12QO.LIZIZ(null, StringBuilderCache.release(sb3));
                }
            });
            return;
        }
        LogUtil.LIZIZ("WorldActivity", "initEngine, activity is null or finishing");
    }

    public static void LJI(final String str, final WorldMetaData worldMetaData, final NotificationInfo notificationInfo, final Boolean bool, final XplayExtraInfo xplayExtraInfo) {
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("restartGame, engineType:");
        sb.append(str);
        sb.append(", metadata:");
        sb.append(worldMetaData);
        LogUtil.LIZ("WorldActivity", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("releaseWorld, reason:");
        sb2.append("restartGame");
        LogUtil.LIZ("WorldActivity", StringBuilderCache.release(sb2));
        C12QL.LIZ.LIZIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("showLoadingProgress", Boolean.TRUE)));
        WorldActivity worldActivity = LJIIJJI;
        if (worldActivity != null) {
            worldActivity.a4();
        }
        C12R8.LIZ(false, "restartGame");
        C12QU c12qu = LIZJ;
        if (c12qu != null) {
            c12qu.LJIIIIZZ();
        }
        HamletPool.LIZIZ(500L, new Runnable() { // from class: X.12Rj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                WorldTechMonitor.restartEngine();
                WorldActivityManager.LIZLLL(str, worldMetaData, notificationInfo, bool, xplayExtraInfo);
            }
        });
    }

    public static void LJ(boolean z, final WorldMetaData meta, NotificationInfo notificationInfo, Boolean bool, XplayExtraInfo xplayExtraInfo) {
        WorldActivity worldActivity = LJIIJJI;
        if (worldActivity != null && !worldActivity.isFinishing()) {
            if (z) {
                WorldActivity worldActivity2 = LJIIJJI;
                Intrinsics.checkNotNull(worldActivity2);
                CloudWorldProxy cloudWorldProxy = new CloudWorldProxy(worldActivity2, meta);
                cloudWorldProxy.LJIIIZ = xplayExtraInfo;
                LIZJ = cloudWorldProxy;
                Intrinsics.checkNotNull(cloudWorldProxy);
                WorldTechMonitor.updateEngineType("Xplay");
                WorldEngineType worldEngineType = WorldEngineType.CLOUD_GAME;
                final String value = worldEngineType.getValue();
                Intrinsics.checkNotNullParameter(meta, "meta");
                Npth.addAttachUserData(new AttachUserData() { // from class: X.12RZ
                    @Override // com.bytedance.crash.AttachUserData
                    public final Map<? extends String, ? extends String> getUserData(CrashType crashType) {
                        HashMap map = new HashMap();
                        String strLIZLLL = C19800512Si.LIZLLL(meta);
                        String str = "";
                        if (strLIZLLL == null) {
                            strLIZLLL = "";
                        }
                        map.put("Hamlet/Mars/Meta", strLIZLLL);
                        String str2 = value;
                        if (str2 != null) {
                            str = str2;
                        }
                        map.put("Hamlet/Mars/EngineType", str);
                        return map;
                    }
                }, CrashType.ALL);
                WorldTechMonitor.setGameUrl(meta.getCloudGameId());
                String engineType = worldEngineType.getValue();
                Intrinsics.checkNotNullParameter(engineType, "engineType");
                C12QL.LIZ("determineEngineType", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("engineType", engineType)), null);
            } else {
                WorldActivity worldActivity3 = LJIIJJI;
                Intrinsics.checkNotNull(worldActivity3);
                NativeWorldProxy nativeWorldProxy = new NativeWorldProxy(worldActivity3, meta);
                nativeWorldProxy.LIZJ = notificationInfo;
                nativeWorldProxy.LIZLLL = bool;
                LIZJ = nativeWorldProxy;
                Intrinsics.checkNotNull(nativeWorldProxy);
                WorldTechMonitor.updateEngineType("SC");
                WorldEngineType worldEngineType2 = WorldEngineType.NATIVE;
                final String value2 = worldEngineType2.getValue();
                Intrinsics.checkNotNullParameter(meta, "meta");
                Npth.addAttachUserData(new AttachUserData() { // from class: X.12RZ
                    @Override // com.bytedance.crash.AttachUserData
                    public final Map<? extends String, ? extends String> getUserData(CrashType crashType) {
                        HashMap map = new HashMap();
                        String strLIZLLL = C19800512Si.LIZLLL(meta);
                        String str = "";
                        if (strLIZLLL == null) {
                            strLIZLLL = "";
                        }
                        map.put("Hamlet/Mars/Meta", strLIZLLL);
                        String str2 = value2;
                        if (str2 != null) {
                            str = str2;
                        }
                        map.put("Hamlet/Mars/EngineType", str);
                        return map;
                    }
                }, CrashType.ALL);
                WorldTechMonitor.setGameUrl(meta.getApkUrl());
                String engineType2 = worldEngineType2.getValue();
                Intrinsics.checkNotNullParameter(engineType2, "engineType");
                C12QL.LIZ("determineEngineType", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("engineType", engineType2)), null);
            }
            WorldTechMonitor.containerFlow(0L, "NativeLaunchEngine", null, null);
            C12QU c12qu = LIZJ;
            if (c12qu != null && c12qu.LIZ()) {
                c12qu.LIZIZ();
                return;
            }
            return;
        }
        LogUtil.LIZIZ("WorldActivity", "launchWithMeta, activity is null or finishing");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v32, types: [T, com.ss.android.ugc.aweme.hamlet.impl.model.XplayExtraInfo] */
    /* JADX WARN: Type inference failed for: r0v37, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v38, types: [T, com.ss.android.ugc.aweme.hamlet.impl.model.NotificationInfo] */
    public static void LIZLLL(String str, WorldMetaData worldMetaData, NotificationInfo notificationInfo, Boolean bool, XplayExtraInfo xplayExtraInfo) {
        String strLIZLLL;
        final boolean zLIZ;
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("launchEngine, engineType:");
        sb.append(str);
        sb.append(", metadata:");
        if (worldMetaData == null) {
            strLIZLLL = null;
        } else {
            strLIZLLL = C19800512Si.LIZLLL(worldMetaData);
        }
        sb.append(strLIZLLL);
        LogUtil.LIZ("WorldActivity", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(str, WorldEngineType.CLOUD_GAME.getValue())) {
            zLIZ = true;
        } else if (Intrinsics.areEqual(str, WorldEngineType.NATIVE.getValue())) {
            zLIZ = false;
        } else {
            zLIZ = C19796212Qr.LIZ();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("launchEngine, useCloudGame:");
        sb2.append(zLIZ);
        LogUtil.LIZ("WorldActivity", StringBuilderCache.release(sb2));
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = notificationInfo;
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = bool;
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        objectRef3.element = xplayExtraInfo;
        C12QU c12qu = LIZJ;
        if (c12qu != null) {
            if (c12qu instanceof NativeWorldProxy) {
                if (objectRef.element == 0) {
                    Intrinsics.checkNotNull(c12qu, "null cannot be cast to non-null type com.ss.android.ugc.aweme.hamlet.impl.world.proxy.NativeWorldProxy");
                    objectRef.element = ((NativeWorldProxy) c12qu).LIZJ;
                }
                if (objectRef2.element == 0) {
                    C12QU c12qu2 = LIZJ;
                    Intrinsics.checkNotNull(c12qu2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.hamlet.impl.world.proxy.NativeWorldProxy");
                    objectRef2.element = ((NativeWorldProxy) c12qu2).LIZLLL;
                }
            }
            C12QU c12qu3 = LIZJ;
            if ((c12qu3 instanceof CloudWorldProxy) && objectRef3.element == 0) {
                Intrinsics.checkNotNull(c12qu3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.hamlet.impl.world.proxy.CloudWorldProxy");
                objectRef3.element = ((CloudWorldProxy) c12qu3).LJIIIZ;
            }
        }
        if (worldMetaData != null) {
            LogUtil.LIZ("WorldActivity", "launchWithMeta directly");
            LJ(zLIZ, worldMetaData, (NotificationInfo) objectRef.element, (Boolean) objectRef2.element, (XplayExtraInfo) objectRef3.element);
            return;
        }
        Function1<WorldMetaData, Unit> function1 = new Function1<WorldMetaData, Unit>() { // from class: com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivityManager$launchEngine$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(WorldMetaData worldMetaData2) {
                WorldMetaData worldMetaData3 = worldMetaData2;
                if (worldMetaData3 != null) {
                    LogUtil.LIZ("WorldActivity", "launchWithMeta using obtainedMetaData");
                    WorldActivityManager.LJ(zLIZ, worldMetaData3, objectRef.element, objectRef2.element, objectRef3.element);
                } else {
                    LogUtil.LIZIZ("WorldActivity", "launchEngine, obtainedMetaData null");
                    C12QL.LIZ.LIZLLL("NO_META_DATA");
                }
                return Unit.INSTANCE;
            }
        };
        LogUtil.LIZ("WorldActivity", "start obtainMetaData");
        if (LIZJ != null) {
            LogUtil.LIZ("WorldActivity", "obtainMetaData, reuse from worldProxy");
            C12QU c12qu4 = LIZJ;
            Intrinsics.checkNotNull(c12qu4);
            function1.invoke(c12qu4.LIZIZ);
            return;
        }
        LogUtil.LIZ("WorldActivity", "obtainMetaData, start fetch");
        ALambdaS923S0100000_39 aLambdaS923S0100000_39 = new ALambdaS923S0100000_39(function1, (Function1<? super String, Unit>) 477);
        Call<WorldMetaResponse> apkMeta = ((HamletApi) C19797912Ri.LIZIZ.create(HamletApi.class)).getApkMeta(null, null);
        WorldTechMonitor.netApiRequest(apkMeta);
        apkMeta.enqueue(new C12R9(aLambdaS923S0100000_39));
    }
}
