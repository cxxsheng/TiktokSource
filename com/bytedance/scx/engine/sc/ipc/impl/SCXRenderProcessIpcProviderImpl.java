package com.bytedance.scx.engine.sc.ipc.impl;

import X.C12TU;
import X.C12TX;
import X.C19802412Tb;
import X.C565610M0e;
import Y.AObjectS328S0100000_39;
import android.app.Application;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.net.LocalServerSocket;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.core.app.NotificationCompat;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ReflectUtil;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Npth;
import com.bytedance.crash.jni.NativeBridge;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.scx.constants.MsgBean;
import com.bytedance.scx.constants.SCXError;
import com.bytedance.scx.core.CreateSCEngineData;
import com.bytedance.scx.core.NotificationData;
import com.bytedance.scx.core.SCXMgr;
import com.bytedance.scx.engine.sc.floating.FloatLayout;
import com.bytedance.scx.engine.sc.ipc.SCXMainIpcProvider;
import com.bytedance.scx.engine.sc.ipc.SCXRenderProcessIpcProvider;
import com.bytedance.scx.engine.sc.ipc.impl.SCXRenderProcessIpcProviderImpl;
import com.bytedance.scx.engine.sc.unity.UnityNativeEngine;
import com.bytedance.scx.engine.sc.unity.channel.UnityMsgChannel;
import com.bytedance.scx.utils.SCXMonitor;
import com.bytedance.scx.utils.ScxPool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.unity3d.player.UnitySoftCallback;
import java.io.File;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS262S0300000_39;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.ALambdaS972S0100000_35;
import kotlin.jvm.internal.ALambdaS976S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes35.dex */
public final class SCXRenderProcessIpcProviderImpl implements SCXRenderProcessIpcProvider {
    public final Function2<Integer, Notification, Unit> LIZ;
    public final Function1<Boolean, Unit> LIZIZ;
    public final String LIZJ;
    public String LIZLLL;
    public UnityNativeEngine LJ;
    public Surface LJFF;
    public int LJI;
    public int LJII;
    public UnityMsgChannel LJIIIIZZ;
    public boolean LJIIIZ;
    public C12TX LJIIJ;
    public String LJIIJJI;
    public final SequentialIPCMsgSender LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final C12TU LJIILL;
    public final AObjectS328S0100000_39 LJIILLIIL;

    public final void attachGameLibsData() {
        Npth.addAttachUserData(new AttachUserData() { // from class: com.bytedance.scx.engine.sc.ipc.impl.SCXRenderProcessIpcProviderImpl.attachGameLibsData.1
            @Override // com.bytedance.crash.AttachUserData
            public final Map<? extends String, ? extends String> getUserData(CrashType crashType) throws JSONException {
                String strJoinToString$default;
                HashMap map = new HashMap();
                JSONObject jSONObject = new JSONObject();
                List listLIZIZ = C565610M0e.LIZIZ();
                if (listLIZIZ != null) {
                    strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listLIZIZ, null, null, null, 0, null, (SCXRenderProcessIpcProviderImpl$attachGameLibsData$1$1$1) new Function1<File, CharSequence>() { // from class: com.bytedance.scx.engine.sc.ipc.impl.SCXRenderProcessIpcProviderImpl$attachGameLibsData$1$1$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ CharSequence invoke(File file) {
                            File it = file;
                            Intrinsics.checkNotNullParameter(it, "it");
                            String name = it.getName();
                            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                            return name;
                        }
                    }, 31, null);
                } else {
                    strJoinToString$default = null;
                }
                jSONObject.put("files", strJoinToString$default);
                map.put("Hamlet/Mars/SC_Libs", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                return map;
            }
        }, CrashType.ALL);
    }

    @Override // com.bytedance.scx.engine.sc.ipc.SCXRenderProcessIpcProvider
    public void pauseRecording() {
        Lazy lazy = ScxPool.LIZ;
        ScxPool.LIZIZ(new Runnable() { // from class: X.0wpO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((C1799590wp0) C1799820wpN.LIZ()).LIZJ();
            }
        });
    }

    @Override // com.bytedance.scx.engine.sc.ipc.SCXRenderProcessIpcProvider
    public void releaseRecorder() {
        Lazy lazy = ScxPool.LIZ;
        ScxPool.LIZIZ(new Runnable() { // from class: X.0wpP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((C1799590wp0) C1799820wpN.LIZ()).LIZLLL();
            }
        });
    }

    @Override // com.bytedance.scx.engine.sc.ipc.SCXRenderProcessIpcProvider
    public void resumeRecording() {
        Lazy lazy = ScxPool.LIZ;
        ScxPool.LIZIZ(new Runnable() { // from class: X.0wpQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((C1799590wp0) C1799820wpN.LIZ()).LJ();
            }
        });
    }

    @Override // com.bytedance.scx.engine.sc.ipc.SCXRenderProcessIpcProvider
    public void stopRecording() {
        Lazy lazy = ScxPool.LIZ;
        ScxPool.LIZIZ(new Runnable() { // from class: X.0wpR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((C1799590wp0) C1799820wpN.LIZ()).LJII();
            }
        });
    }

    public final Application getContext() {
        return (Application) this.LJIILJJIL.getValue();
    }

    public final SCXMainIpcProvider getMainIpcProvider() {
        return (SCXMainIpcProvider) this.LJIILIIL.getValue();
    }

    @Override // com.bytedance.scx.engine.sc.ipc.SCXRenderProcessIpcProvider
    public void nativeReportKeyboardConfigChanged() {
        C19802412Tb.LIZ(this.LIZJ, "nativeReportKeyboardConfigChanged");
        ScxPool.LIZIZ(new Runnable() { // from class: X.12Tc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                UnityNativeEngine unityNativeEngine = this.a.LJ;
                if (unityNativeEngine != null) {
                    ReflectUtil.callMethod(unityNativeEngine.LIZ, "nativeReportKeyboardConfigChanged", new Object[0]);
                }
            }
        });
    }

    @Override // com.bytedance.scx.engine.sc.ipc.SCXRenderProcessIpcProvider
    public void nativeSoftInputLostFocus() {
        C19802412Tb.LIZ(this.LIZJ, "nativeSoftInputLostFocus");
        ScxPool.LIZIZ(new Runnable() { // from class: X.12Td
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                UnityNativeEngine unityNativeEngine = this.a.LJ;
                if (unityNativeEngine != null) {
                    ReflectUtil.callMethod(unityNativeEngine.LIZ, "nativeSoftInputLostFocus", new Object[0]);
                }
            }
        });
    }

    @Override // com.bytedance.scx.engine.sc.ipc.SCXRenderProcessIpcProvider
    public void onOrientationChanged() {
        ScxPool.LIZIZ(new Runnable() { // from class: X.0wpL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19802412Tb.LIZ(this.a.LIZJ, "onOrientationChanged");
                ((C1799590wp0) C1799820wpN.LIZ()).LIZIZ();
            }
        });
    }

    public final void setUnitySoftCallback() {
        UnityNativeEngine unityNativeEngine = this.LJ;
        if (unityNativeEngine != null) {
            unityNativeEngine.LJFF = new UnitySoftCallback() { // from class: X.12Tf
                @Override // com.unity3d.player.UnitySoftCallback
                public final Object callMethodListener(String str, String str2) {
                    SCXMainIpcProvider mainIpcProvider = this.LIZ.getMainIpcProvider();
                    String str3 = this.LIZ.LIZLLL;
                    Intrinsics.checkNotNull(str3);
                    Intrinsics.checkNotNull(str);
                    if (str2 == null) {
                        str2 = "";
                    }
                    return mainIpcProvider.invokeSoftMethod(str3, str, str2);
                }
            };
        }
    }

    @Override // com.bytedance.scx.engine.sc.ipc.SCXRenderProcessIpcProvider
    public void pause() {
        String str = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pause , Thread-->");
        sb.append(ThreadMethodProxy.currentThread());
        C19802412Tb.LIZ(str, StringBuilderCache.release(sb));
        ScxPool.LIZIZ(new Runnable() { // from class: X.12TV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.a.dispatchSuccess("pause_success");
                SCXRenderProcessIpcProviderImpl sCXRenderProcessIpcProviderImpl = this.a;
                UnityNativeEngine unityNativeEngine = sCXRenderProcessIpcProviderImpl.LJ;
                if (unityNativeEngine != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    unityNativeEngine.LJIIIIZZ();
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    String str2 = sCXRenderProcessIpcProviderImpl.LIZJ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("unity player pause, cost:");
                    sb2.append(jCurrentTimeMillis2);
                    C19802412Tb.LIZ(str2, StringBuilderCache.release(sb2));
                    if (jCurrentTimeMillis2 > 1000) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("cost too long :");
                        sb3.append(jCurrentTimeMillis2);
                        SCXMonitor.LIZ("UnityPlayer_pause", StringBuilderCache.release(sb3));
                        sCXRenderProcessIpcProviderImpl.dispatchUnityResponseLong("pause", jCurrentTimeMillis2);
                    }
                }
            }
        });
    }

    @Override // com.bytedance.scx.engine.sc.ipc.SCXRenderProcessIpcProvider
    public void resume() {
        String str = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resume, Thread-->");
        sb.append(ThreadMethodProxy.currentThread());
        C19802412Tb.LIZ(str, StringBuilderCache.release(sb));
        ScxPool.LIZIZ(new Runnable() { // from class: X.12TT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                SCXRenderProcessIpcProviderImpl sCXRenderProcessIpcProviderImpl = this.a;
                UnityNativeEngine unityNativeEngine = sCXRenderProcessIpcProviderImpl.LJ;
                if (unityNativeEngine != null) {
                    try {
                        if (unityNativeEngine.LIZLLL() == null) {
                            C19802412Tb.LJ(sCXRenderProcessIpcProviderImpl.LIZJ, "detected unityPlayer null when resume, try to correct state");
                            sCXRenderProcessIpcProviderImpl.dispatchSuccess("engine_data_ready");
                            return;
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.scx.eng.sc.ip.im.SCXRenderProcessIpcProviderImpl$resume$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        SCXMonitor.LIZIZ("UnityPlayer_resume", th);
                    }
                    if (!sCXRenderProcessIpcProviderImpl.LJIIIZ) {
                        SCXMonitor.LIZ("UnityPlayer_resume", "resume before unity start");
                        sCXRenderProcessIpcProviderImpl.dispatchSuccess("engine_data_ready");
                        return;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    unityNativeEngine.LJIILIIL();
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    C19802412Tb.LIZ(sCXRenderProcessIpcProviderImpl.LIZJ, "unity player resume, cost:" + jCurrentTimeMillis2);
                    if (jCurrentTimeMillis2 > 1000) {
                        SCXMonitor.LIZ("UnityPlayer_resume", "cost too long :" + jCurrentTimeMillis2);
                        sCXRenderProcessIpcProviderImpl.dispatchUnityResponseLong("resume", jCurrentTimeMillis2);
                    }
                    unityNativeEngine.LJIILL();
                    sCXRenderProcessIpcProviderImpl.dispatchSuccess("resume_success");
                }
            }
        });
    }

    @Override // com.bytedance.scx.engine.sc.ipc.SCXRenderProcessIpcProvider
    public void stop() {
        String str = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop , Thread-->");
        sb.append(ThreadMethodProxy.currentThread());
        C19802412Tb.LIZ(str, StringBuilderCache.release(sb));
        ScxPool.LIZIZ(new Runnable() { // from class: X.12TS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                WindowManager windowManager;
                Function1<Boolean, Unit> stopForegroundFunc = this.a.LIZIZ;
                Intrinsics.checkNotNullParameter(stopForegroundFunc, "stopForegroundFunc");
                C19802412Tb.LIZ("KeepAliveMgr", "stopForegroundNotification");
                try {
                    stopForegroundFunc.invoke(Boolean.TRUE);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.scx.eng.sc.KeepAliveMgr", "stopForegroundNotification", "java/lang/Exception", ProfileManager.VERSION);
                    SCXMonitor.LIZ("stopForeground", e.getMessage());
                }
                C19802412Tb.LIZ("KeepAliveMgr", "stopFloatPx");
                C19802412Tb.LIZ("FloatWindowManager", "hideFloatWindow");
                FloatLayout floatLayout = C19803712To.LIZ;
                if (floatLayout != null && floatLayout.getParent() != null && (windowManager = C19803712To.LIZJ) != null) {
                    WindowViewHook.onWindowViewRemoved(new Object[]{floatLayout});
                    windowManager.removeView(floatLayout);
                }
                C19803712To.LIZ = null;
            }
        });
        C12TX c12tx = this.LJIIJ;
        if (c12tx != null) {
            c12tx.LIZLLL();
        }
        this.LJIIJ = null;
    }

    @Override // com.bytedance.scx.engine.sc.ipc.SCXRenderProcessIpcProvider
    public void useFakeSurface() {
        String str = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("useFakeSurface , Thread-->");
        sb.append(ThreadMethodProxy.currentThread());
        C19802412Tb.LIZ(str, StringBuilderCache.release(sb));
        ScxPool.LIZIZ(new Runnable() { // from class: X.12Ta
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                UnityNativeEngine unityNativeEngine = this.a.LJ;
                if (unityNativeEngine != null) {
                    C19802412Tb.LIZ("UnityNativeEngine", "useFakeSurface");
                    unityNativeEngine.LIZ(unityNativeEngine.LIZLLL);
                }
            }
        });
    }

    @Override // com.bytedance.scx.engine.sc.ipc.SCXRenderProcessIpcProvider
    public void useRealSurface() {
        String str = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("useRealSurface , mSurface-->");
        sb.append(this.LJFF);
        sb.append(", Thread-->");
        sb.append(ThreadMethodProxy.currentThread());
        C19802412Tb.LIZ(str, StringBuilderCache.release(sb));
        ScxPool.LIZIZ(new Runnable() { // from class: X.12Te
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SCXRenderProcessIpcProviderImpl sCXRenderProcessIpcProviderImpl = this.a;
                UnityNativeEngine unityNativeEngine = sCXRenderProcessIpcProviderImpl.LJ;
                if (unityNativeEngine != null) {
                    unityNativeEngine.LIZ(sCXRenderProcessIpcProviderImpl.LJFF);
                }
            }
        });
    }

    public final void attachSandboxData(final CreateSCEngineData createSCEngineData) {
        Npth.addAttachUserData(new AttachUserData() { // from class: X.12S5
            @Override // com.bytedance.crash.AttachUserData
            public final Map<? extends String, ? extends String> getUserData(CrashType crashType) throws JSONException {
                HashMap map = new HashMap();
                JSONObject jSONObject = new JSONObject();
                CreateSCEngineData createSCEngineData2 = createSCEngineData;
                SCXRenderProcessIpcProviderImpl sCXRenderProcessIpcProviderImpl = this;
                jSONObject.put("pkgDir", createSCEngineData2.getPkgDir());
                jSONObject.put("gameLibDir", createSCEngineData2.getGameLibDir());
                jSONObject.put("scLibDir", createSCEngineData2.getScLibDir());
                jSONObject.put("commonLibDir", createSCEngineData2.getCommonLibDir());
                jSONObject.put("sandboxRootDir", createSCEngineData2.getSandboxRootDir());
                jSONObject.put("unityRecorderType", createSCEngineData2.getUnityRecorderType());
                String apkMd5 = createSCEngineData2.getApkMd5();
                if (apkMd5 == null) {
                    apkMd5 = sCXRenderProcessIpcProviderImpl.LJIIJJI;
                }
                jSONObject.put("apkMD5", apkMd5);
                map.put("Hamlet/Mars/SC_Sandbox", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                return map;
            }
        }, CrashType.ALL);
    }

    @Override // com.bytedance.scx.engine.sc.ipc.SCXRenderProcessIpcProvider
    public void getPerfData(final IpcBaseCallback<JSONObject> ipcBaseCallback) {
        ScxPool.LIZ(new Runnable() { // from class: X.0vj9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                IpcBaseCallback<JSONObject> ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("total_pss", C1263900isz.LIZ("unity", jSONObject));
                    ipcBaseCallback2.onResponse(0, "", jSONObject);
                }
            }
        });
    }

    @Override // com.bytedance.scx.engine.sc.ipc.SCXRenderProcessIpcProvider
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
        UnityNativeEngine unityNativeEngine = this.LJ;
        if (unityNativeEngine != null) {
            return unityNativeEngine.LJII(motionEvent);
        }
        return false;
    }

    @Override // com.bytedance.scx.engine.sc.ipc.SCXRenderProcessIpcProvider
    public void reportSoftInputIsVisible(final boolean z) {
        String str = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportSoftInputIsVisible-->");
        sb.append(z);
        C19802412Tb.LIZ(str, StringBuilderCache.release(sb));
        ScxPool.LIZIZ(new Runnable() { // from class: X.12Tj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                UnityNativeEngine unityNativeEngine = this.a.LJ;
                if (unityNativeEngine != null) {
                    unityNativeEngine.LJIIJ(z);
                }
            }
        });
    }

    @Override // com.bytedance.scx.engine.sc.ipc.SCXRenderProcessIpcProvider
    public void setAudioEnable(boolean z) {
        String str = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAudioEnable:");
        sb.append(z);
        C19802412Tb.LIZ(str, StringBuilderCache.release(sb));
        UnityNativeEngine unityNativeEngine = this.LJ;
        if (unityNativeEngine != null) {
            unityNativeEngine.LJI(!z);
        }
    }

    public final void attachBuildInfo(Boolean bool) {
        Npth.addAttachUserData(new AttachUserData() { // from class: X.0vmD
            @Override // com.bytedance.crash.AttachUserData
            public final Map<? extends String, ? extends String> getUserData(CrashType crashType) {
                HashMap map = new HashMap();
                JSONObject jSONObject = new JSONObject();
                this.LIZ.putApkField(jSONObject);
                map.put("Hamlet/Mars/SC_BUILD", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                return map;
            }
        }, CrashType.ALL);
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            try {
                C19802412Tb.LIZ(this.LIZJ, "NpthSignalRecover");
                NativeBridge.LJIIJ();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.scx.eng.sc.ip.im.SCXRenderProcessIpcProviderImpl", "attachBuildInfo", "java/lang/Throwable", ProfileManager.VERSION);
                SCXMonitor.LIZIZ("NpthSignalRecover", th);
            }
        }
    }

    public final void dispatchCreateUnityError(SCXError sCXError) {
        if (TextUtils.isEmpty(this.LIZLLL)) {
            SCXMonitor.LIZ("dispatchCreateUnityError", "gameUnionId empty");
            return;
        }
        String str = this.LIZLLL;
        Intrinsics.checkNotNull(str);
        getMainIpcProvider().dispatchMsg(new MsgBean(str, 1, "failed", sCXError), null, null);
    }

    public final void dispatchSuccess(String str) {
        if (TextUtils.isEmpty(this.LIZLLL)) {
            SCXMonitor.LIZ("dispatchSuccess", "gameUnionId empty");
            return;
        }
        String str2 = this.LIZLLL;
        Intrinsics.checkNotNull(str2);
        getMainIpcProvider().dispatchMsg(new MsgBean(str2, 1, str, null), null, null);
    }

    @Override // com.bytedance.scx.engine.sc.ipc.SCXRenderProcessIpcProvider
    public void reportSoftInputArea(final Rect area) {
        Intrinsics.checkNotNullParameter(area, "area");
        String str = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportSoftInputArea-->");
        sb.append(area);
        C19802412Tb.LIZ(str, StringBuilderCache.release(sb));
        ScxPool.LIZIZ(new Runnable() { // from class: X.12Tg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                UnityNativeEngine unityNativeEngine = this.a.LJ;
                if (unityNativeEngine != null) {
                    unityNativeEngine.LJIIIZ(area);
                }
            }
        });
    }

    @Override // com.bytedance.scx.engine.sc.ipc.SCXRenderProcessIpcProvider
    public void start(CreateSCEngineData engineData) {
        Intrinsics.checkNotNullParameter(engineData, "engineData");
        String str = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start, Thread-->");
        sb.append(ThreadMethodProxy.currentThread());
        C19802412Tb.LIZ(str, StringBuilderCache.release(sb));
        LIZ(null, 0, 0, new ALambdaS919S0100000_35(this, 114));
    }

    @Override // com.bytedance.scx.engine.sc.ipc.SCXRenderProcessIpcProvider
    public void preloadGame(CreateSCEngineData engineData) {
        Intrinsics.checkNotNullParameter(engineData, "engineData");
        String str = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadGame -->");
        sb.append(engineData);
        sb.append(", Thread-->");
        sb.append(ThreadMethodProxy.currentThread());
        C19802412Tb.LIZ(str, StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(this.LIZLLL)) {
            SCXMonitor.LIZ("preloadGame", "gameUnionId empty");
            return;
        }
        if (this.LJ == null) {
            SCXMonitor.LIZ("preloadGame", "nativeEngine null");
            SCXError.Companion.getClass();
            dispatchCreateUnityError(SCXError.ErrScPreparingRes);
        } else {
            Application context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "<get-context>(...)");
            ScxPool.LIZIZ(new SCXRenderProcessIpcProviderImpl$startUnity$1(this, new ALambdaS919S0100000_35(this, 113), null, true, context));
        }
    }

    public final void putApkField(JSONObject jSONObject) {
        try {
            Field[] fields = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.hamlet.BuildConfig").getFields();
            Intrinsics.checkNotNull(fields);
            for (Field field : fields) {
                if (jSONObject != null) {
                    jSONObject.put(field.getName(), field.get(null));
                }
                C19802412Tb.LIZ(this.LIZJ, "putApkField " + field.getName() + ' ' + field.get(null));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.scx.eng.sc.ip.im.SCXRenderProcessIpcProviderImpl", "putApkField", "java/lang/Throwable", ProfileManager.VERSION);
            C19802412Tb.LIZJ(this.LIZJ, "putApkField error", th);
        }
    }

    public final void startMsgServer(String str) {
        int i = C12TX.E;
        C12TX c12tx = this.LJIIJ;
        if (c12tx != null) {
            c12tx.LIZLLL();
        }
        C12TX c12tx2 = new C12TX(str, new ALambdaS976S0100000_39(this, 46));
        this.LJIIJ = c12tx2;
        ThreadMethodProxy.setName(c12tx2, "VBridgeMessenger-Server");
        String strRelease = c12tx2.u;
        if (strRelease == null) {
            StringBuilder sb = StringBuilderCache.get();
            SCXMgr sCXMgr = SCXMgr.LIZ;
            Object value = SCXMgr.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            sb.append(((ContextWrapper) value).getPackageName());
            sb.append(".hamlet.world");
            strRelease = StringBuilderCache.release(sb);
        }
        c12tx2.x = new LocalServerSocket(strRelease);
        ThreadMethodProxy.start(c12tx2);
        dispatchSuccess("message_server_ready");
    }

    @Override // com.bytedance.scx.engine.sc.ipc.SCXRenderProcessIpcProvider
    public void snapshot(final String filePath, final IpcBaseCallback<JSONObject> ipcBaseCallback) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        ScxPool.LIZIZ(new Runnable() { // from class: X.0wpM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                InterfaceC1800180wpx interfaceC1800180wpxLIZ = C1799820wpN.LIZ();
                SCXRenderProcessIpcProviderImpl sCXRenderProcessIpcProviderImpl = this.a;
                ((C1799590wp0) interfaceC1800180wpxLIZ).LJFF(sCXRenderProcessIpcProviderImpl.LJFF, sCXRenderProcessIpcProviderImpl.LJI, sCXRenderProcessIpcProviderImpl.LJII, filePath, new C1757490vj6(ipcBaseCallback));
            }
        });
    }

    public final void createUnityEnvImpl(final CreateSCEngineData createSCEngineData, final String str) {
        if (this.LJ == null) {
            ScxPool.LIZ(new Runnable() { // from class: com.bytedance.scx.engine.sc.ipc.impl.SCXRenderProcessIpcProviderImpl.createUnityEnvImpl.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SCXRenderProcessIpcProviderImpl sCXRenderProcessIpcProviderImpl = SCXRenderProcessIpcProviderImpl.this;
                    CreateSCEngineData createSCEngineData2 = createSCEngineData;
                    synchronized (sCXRenderProcessIpcProviderImpl) {
                        if (sCXRenderProcessIpcProviderImpl.LJ == null) {
                            Application context = sCXRenderProcessIpcProviderImpl.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "access$getContext(...)");
                            sCXRenderProcessIpcProviderImpl.LJ = sCXRenderProcessIpcProviderImpl.createUnityEngine(context, createSCEngineData2);
                        }
                    }
                    Lazy lazy = ScxPool.LIZ;
                    final SCXRenderProcessIpcProviderImpl sCXRenderProcessIpcProviderImpl2 = SCXRenderProcessIpcProviderImpl.this;
                    final String str2 = str;
                    ScxPool.LIZIZ(new Runnable() { // from class: com.bytedance.scx.engine.sc.ipc.impl.SCXRenderProcessIpcProviderImpl.createUnityEnvImpl.1.2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String strJoinToString$default;
                            sCXRenderProcessIpcProviderImpl2.attachGameLibsData();
                            List listLIZIZ = C565610M0e.LIZIZ();
                            if (listLIZIZ != null && (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listLIZIZ, null, null, null, 0, null, (C01241) new Function1<File, CharSequence>() { // from class: com.bytedance.scx.engine.sc.ipc.impl.SCXRenderProcessIpcProviderImpl.createUnityEnvImpl.1.2.1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ CharSequence invoke(File file) {
                                    File it = file;
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    String name = it.getName();
                                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                    return name;
                                }
                            }, 31, null)) != null) {
                                String str3 = sCXRenderProcessIpcProviderImpl2.LIZJ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("file in lib_dir: ");
                                sb.append(strJoinToString$default);
                                C19802412Tb.LIZ(str3, StringBuilderCache.release(sb));
                            }
                            SCXRenderProcessIpcProviderImpl sCXRenderProcessIpcProviderImpl3 = sCXRenderProcessIpcProviderImpl2;
                            if (sCXRenderProcessIpcProviderImpl3.LJ == null) {
                                SCXMonitor.LIZ("createUnityEnv", "nativeEngine null after createUnityEngine");
                                SCXRenderProcessIpcProviderImpl sCXRenderProcessIpcProviderImpl4 = sCXRenderProcessIpcProviderImpl2;
                                SCXError.Companion.getClass();
                                sCXRenderProcessIpcProviderImpl4.dispatchCreateUnityError(SCXError.ErrScPreparingRes);
                                return;
                            }
                            sCXRenderProcessIpcProviderImpl3.dispatchSuccess("engine_data_ready");
                            sCXRenderProcessIpcProviderImpl2.startMsgServer(str2);
                        }
                    });
                }
            });
        } else {
            ScxPool.LIZIZ(new Runnable() { // from class: X.12Ti
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.dispatchSuccess("engine_data_ready");
                    this.a.startMsgServer(str);
                }
            });
        }
    }

    @Override // com.bytedance.scx.engine.sc.ipc.SCXRenderProcessIpcProvider
    public void attachNPTHUserData(final String key, final JSONObject data) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        String str = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("attachNPTHUserData: key:");
        sb.append(key);
        sb.append(",data:");
        sb.append(data);
        C19802412Tb.LIZ(str, StringBuilderCache.release(sb));
        ScxPool.LIZIZ(new Runnable() { // from class: X.0vmE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    final String str2 = key;
                    final JSONObject jSONObject = data;
                    Npth.addAttachUserData(new AttachUserData() { // from class: X.0Lxh
                        @Override // com.bytedance.crash.AttachUserData
                        public final Map<? extends String, ? extends String> getUserData(CrashType crashType) {
                            HashMap map = new HashMap();
                            map.put(str2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                            return map;
                        }
                    }, CrashType.ALL);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.scx.eng.sc.ip.im.SCXRenderProcessIpcProviderImpl$attachNPTHUserData$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    C19802412Tb.LIZJ(this.a.LIZJ, "attachNPTHUserData error", e);
                }
            }
        });
    }

    public final void dispatchUnityResponseLong(String str, long j) throws JSONException {
        if (TextUtils.isEmpty(this.LIZLLL)) {
            SCXMonitor.LIZ("dispatchUnityResponseLong", "gameUnionId empty");
            return;
        }
        String str2 = this.LIZLLL;
        if (str2 != null) {
            MsgBean msgBean = new MsgBean(str2, 1, "unity_response_long", null);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Scene.SCENE_SERVICE, str);
            jSONObject.put("cost", j);
            getMainIpcProvider().dispatchMsg(msgBean, jSONObject, null);
        }
    }

    @Override // com.bytedance.scx.engine.sc.ipc.SCXRenderProcessIpcProvider
    public void reportSoftInputSelection(final int i, final int i2) {
        String str = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportSoftInputSelection-->");
        sb.append(i);
        sb.append(", length-->");
        sb.append(i2);
        C19802412Tb.LIZ(str, StringBuilderCache.release(sb));
        ScxPool.LIZIZ(new Runnable() { // from class: X.12Tk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                UnityNativeEngine unityNativeEngine = this.a.LJ;
                if (unityNativeEngine != null) {
                    unityNativeEngine.LJIIJJI(i, i2);
                }
            }
        });
    }

    @Override // com.bytedance.scx.engine.sc.ipc.SCXRenderProcessIpcProvider
    public void sendMsgToGame(JSONObject msg, IpcBaseCallback<String> ipcBaseCallback) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        try {
            UnityMsgChannel unityMsgChannel = this.LJIIIIZZ;
            if (unityMsgChannel != null) {
                unityMsgChannel.sendMsgToGame(msg);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.scx.eng.sc.ip.im.SCXRenderProcessIpcProviderImpl", "sendMsgToGame", "java/lang/Throwable", ProfileManager.VERSION);
            SCXMonitor.LIZIZ("unityMsgChannel_sendMsg", th);
        }
        if (ipcBaseCallback != null) {
            ipcBaseCallback.onResponse(0, "", "");
        }
    }

    public final void sendMsgToMain(JSONObject jSONObject, IpcBaseCallback<String> ipcBaseCallback) {
        if (TextUtils.isEmpty(this.LIZLLL)) {
            SCXMonitor.LIZ("sendMsgToMain", "gameUnionId empty");
            return;
        }
        String str = this.LIZLLL;
        Intrinsics.checkNotNull(str);
        getMainIpcProvider().dispatchMsg(new MsgBean(str, 2, "success", null), jSONObject, ipcBaseCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.12TU] */
    public SCXRenderProcessIpcProviderImpl(Function2<? super Integer, ? super Notification, Unit> startForegroundFunc, Function1<? super Boolean, Unit> stopForegroundFunc) {
        Intrinsics.checkNotNullParameter(startForegroundFunc, "startForegroundFunc");
        Intrinsics.checkNotNullParameter(stopForegroundFunc, "stopForegroundFunc");
        this.LIZ = startForegroundFunc;
        this.LIZIZ = stopForegroundFunc;
        this.LIZJ = "SCXRenderProcessIpc";
        this.LJIIL = new SequentialIPCMsgSender("MsgSender-Sub", new ALambdaS972S0100000_35(this, 33));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(287));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy((SCXRenderProcessIpcProviderImpl$context$2) new Function0<Application>() { // from class: com.bytedance.scx.engine.sc.ipc.impl.SCXRenderProcessIpcProviderImpl$context$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Application invoke() {
                return ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
            }
        });
        this.LJIILL = new ComponentCallbacks2() { // from class: X.12TU
            @Override // android.content.ComponentCallbacks
            public final void onConfigurationChanged(Configuration p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
            }

            @Override // android.content.ComponentCallbacks
            public final void onLowMemory() {
            }

            @Override // android.content.ComponentCallbacks2
            public final void onTrimMemory(int i) throws JSONException {
                String str = this.a.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onTrimMemory --> ");
                sb.append(i);
                C19802412Tb.LJ(str, StringBuilderCache.release(sb));
                if (TextUtils.isEmpty(this.a.LIZLLL)) {
                    SCXMonitor.LIZ("onTrimMemory", "gameUnionId empty");
                    return;
                }
                SCXRenderProcessIpcProviderImpl sCXRenderProcessIpcProviderImpl = this.a;
                String str2 = sCXRenderProcessIpcProviderImpl.LIZLLL;
                if (str2 != null) {
                    MsgBean msgBean = new MsgBean(str2, 1, "on_trim_memory", null);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("level", i);
                    sCXRenderProcessIpcProviderImpl.getMainIpcProvider().dispatchMsg(msgBean, jSONObject, null);
                }
            }
        };
        this.LJIILLIIL = new AObjectS328S0100000_39(this, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ea A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0254  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.scx.engine.sc.unity.UnityNativeEngine createUnityEngine(android.content.Context r21, com.bytedance.scx.core.CreateSCEngineData r22) {
        /*
            Method dump skipped, instructions count: 836
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.scx.engine.sc.ipc.impl.SCXRenderProcessIpcProviderImpl.createUnityEngine(android.content.Context, com.bytedance.scx.core.CreateSCEngineData):com.bytedance.scx.engine.sc.unity.UnityNativeEngine");
    }

    @Override // com.bytedance.scx.engine.sc.ipc.SCXRenderProcessIpcProvider
    public synchronized void bindSurface(Surface surface, int i, int i2) {
        LIZ(surface, i, i2, null);
    }

    @Override // com.bytedance.scx.engine.sc.ipc.SCXRenderProcessIpcProvider
    public void startRecording(final boolean z, final String filePath, final IpcBaseCallback<JSONObject> ipcBaseCallback) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        ScxPool.LIZIZ(new Runnable() { // from class: X.0wpK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                ((C1799590wp0) C1799820wpN.LIZ()).LJI(z, filePath, new C1775550wCE(ipcBaseCallback));
            }
        });
    }

    @Override // com.bytedance.scx.engine.sc.ipc.SCXRenderProcessIpcProvider
    public void reportSoftInputStr(final String str, final int i, final boolean z) {
        String str2 = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportSoftInputStr-->");
        sb.append(str);
        sb.append(", cmd-->");
        sb.append(i);
        sb.append(", canceled-->");
        sb.append(z);
        C19802412Tb.LIZ(str2, StringBuilderCache.release(sb));
        ScxPool.LIZIZ(new Runnable() { // from class: X.12Tl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                UnityNativeEngine unityNativeEngine = this.a.LJ;
                if (unityNativeEngine != null) {
                    unityNativeEngine.LJIIL(str, i, z);
                }
            }
        });
    }

    @Override // com.bytedance.scx.engine.sc.ipc.SCXRenderProcessIpcProvider
    public void createUnityEnv(final String unionId, final CreateSCEngineData engineData, final String msgAddress) {
        Intrinsics.checkNotNullParameter(unionId, "unionId");
        Intrinsics.checkNotNullParameter(engineData, "engineData");
        Intrinsics.checkNotNullParameter(msgAddress, "msgAddress");
        String str = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createUnityEnv-->");
        sb.append(engineData);
        sb.append(", this-->");
        sb.append(this);
        C19802412Tb.LIZ(str, StringBuilderCache.release(sb));
        this.LIZLLL = unionId;
        ScxPool.LIZIZ(new Runnable() { // from class: X.12TR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                WindowManager windowManager;
                int i;
                String str2;
                this.a.attachBuildInfo(engineData.getNpthSignalRecover());
                this.a.attachSandboxData(engineData);
                String str3 = this.a.LIZJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("setUnionId-->");
                sb2.append(unionId);
                sb2.append(", unityMsgChannel:");
                sb2.append(this.a.LJIIIIZZ);
                C19802412Tb.LIZ(str3, StringBuilderCache.release(sb2));
                SCXRenderProcessIpcProviderImpl sCXRenderProcessIpcProviderImpl = this.a;
                if (sCXRenderProcessIpcProviderImpl.LJIIIIZZ == null) {
                    sCXRenderProcessIpcProviderImpl.LJIIIIZZ = new UnityMsgChannel(this.a.LJIILLIIL);
                    this.a.getContext().registerComponentCallbacks(this.a.LJIILL);
                    Application context = this.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "access$getContext(...)");
                    CreateSCEngineData engineData2 = engineData;
                    Function2<Integer, Notification, Unit> startForegroundFunc = this.a.LIZ;
                    Intrinsics.checkNotNullParameter(engineData2, "engineData");
                    Intrinsics.checkNotNullParameter(startForegroundFunc, "startForegroundFunc");
                    C19802412Tb.LIZ("KeepAliveMgr", "showForegroundNotification");
                    try {
                        NotificationData notificationData = engineData2.getNotificationData();
                        if (notificationData != null) {
                            if (Build.VERSION.SDK_INT >= 26) {
                                str2 = "hamlet_stark_container";
                                NotificationChannel notificationChannel = new NotificationChannel("hamlet_stark_container", notificationData.getChannelName(), 4);
                                notificationChannel.setLightColor(-16776961);
                                notificationChannel.setLockscreenVisibility(0);
                                NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                                Intrinsics.checkNotNull(notificationManager);
                                notificationManager.createNotificationChannel(notificationChannel);
                            } else {
                                str2 = "";
                            }
                            NotificationCompat.Builder builder = new NotificationCompat.Builder(context, str2);
                            builder.setSmallIcon(notificationData.getSmallIcon());
                            builder.setContentTitle(notificationData.getContentTitle());
                            builder.setContentText(notificationData.getContentText());
                            builder.setOngoing(true);
                            builder.setAutoCancel(false);
                            builder.setPriority(1);
                            builder.setCategory("service");
                            Notification notificationBuild = builder.build();
                            Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
                            startForegroundFunc.invoke(Integer.valueOf(Process.myPid()), notificationBuild);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.scx.eng.sc.KeepAliveMgr", "showForegroundNotification", "java/lang/Exception", ProfileManager.VERSION);
                        SCXMonitor.LIZ("startForeground", e.getMessage());
                    }
                    Application context2 = this.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "access$getContext(...)");
                    C19802412Tb.LIZ("KeepAliveMgr", "startFloatPx");
                    if (C0HF2.LIZ(context2) && C19803712To.LIZ == null) {
                        C19802412Tb.LIZ("FloatWindowManager", "showFloatWindow");
                        C19803712To.LIZJ = (WindowManager) context2.getSystemService("window");
                        if (C19803712To.LIZ == null) {
                            Context applicationContext = context2.getApplicationContext();
                            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                            FloatLayout floatLayout = new FloatLayout(applicationContext);
                            View view = new View(context2.getApplicationContext());
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, -1));
                            floatLayout.addView(view);
                            C19803712To.LIZ = floatLayout;
                            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                            if (Build.VERSION.SDK_INT >= 26) {
                                i = 2038;
                            } else {
                                i = 2002;
                            }
                            layoutParams.type = i;
                            layoutParams.format = 1;
                            layoutParams.flags = 552;
                            layoutParams.gravity = 51;
                            layoutParams.width = C901403Xl.LIZ(1);
                            layoutParams.height = C901403Xl.LIZ(1);
                            layoutParams.x = C901403Xl.LIZ(10);
                            layoutParams.y = UIUtils.getScreenHeight(context2) / 2;
                            C19803712To.LIZIZ = layoutParams;
                            FloatLayout floatLayout2 = C19803712To.LIZ;
                            if (floatLayout2 != null) {
                                floatLayout2.setWindowParams(layoutParams);
                            }
                        }
                        FloatLayout floatLayout3 = C19803712To.LIZ;
                        if (floatLayout3 != null) {
                            WindowManager.LayoutParams layoutParams2 = C19803712To.LIZIZ;
                            if (layoutParams2 != null) {
                                if (floatLayout3.getParent() != null && (windowManager = C19803712To.LIZJ) != null) {
                                    WindowViewHook.onWindowViewRemoved(new Object[]{floatLayout3});
                                    windowManager.removeView(floatLayout3);
                                }
                                WindowManager windowManager2 = C19803712To.LIZJ;
                                if (windowManager2 != null) {
                                    WindowViewHook.onWindowViewAdded(new Object[]{floatLayout3, layoutParams2});
                                    windowManager2.addView(floatLayout3, layoutParams2);
                                }
                            }
                            floatLayout3.setAlpha(1.0f);
                            TimonTransmit.android_view_View_removeCallbacks(floatLayout3, floatLayout3.c);
                            TimonTransmit.android_view_View_postDelayed(floatLayout3, floatLayout3.c, 2000L);
                        }
                    }
                }
                this.a.dispatchSuccess("process_inited");
                this.a.createUnityEnvImpl(engineData, msgAddress);
            }
        });
        if (engineData.getPkgDir().length() > 0) {
            String apkMd5 = engineData.getApkMd5();
            if (apkMd5 == null || apkMd5.length() == 0) {
                ScxPool.LIZ(new Runnable() { // from class: X.12S8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.LJIIJJI = C0HG0.LIZIZ(engineData.getPkgDir());
                        String str2 = this.LIZJ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("apkMd5:");
                        sb2.append(this.LJIIJJI);
                        C19802412Tb.LIZ(str2, StringBuilderCache.release(sb2));
                    }
                });
            }
        }
    }

    public final void LIZ(Surface surface, int i, int i2, Function1<? super Boolean, Unit> function1) {
        if (TextUtils.isEmpty(this.LIZLLL)) {
            SCXMonitor.LIZ("bindSurface", "gameUnionId empty");
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        this.LJFF = surface;
        this.LJI = i;
        this.LJII = i2;
        String str = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindSurface -->");
        sb.append(surface);
        sb.append(", Thread-->");
        sb.append(ThreadMethodProxy.currentThread());
        C19802412Tb.LIZ(str, StringBuilderCache.release(sb));
        if (this.LJ == null) {
            SCXMonitor.LIZ("bindSurface", "nativeEngine null");
            SCXError.Companion.getClass();
            dispatchCreateUnityError(SCXError.ErrScPreparingRes);
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        Application context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "<get-context>(...)");
        ScxPool.LIZIZ(new SCXRenderProcessIpcProviderImpl$startUnity$1(this, new ALambdaS262S0300000_39(this, (SCXRenderProcessIpcProviderImpl) surface, (Surface) function1, (Function1<? super Boolean, Unit>) 25), surface, false, context));
    }
}
