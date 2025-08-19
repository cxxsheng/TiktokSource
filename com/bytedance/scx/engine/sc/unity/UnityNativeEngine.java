package com.bytedance.scx.engine.sc.unity;

import X.C0WO2;
import X.C0WO3;
import X.C12TY;
import X.C12TZ;
import X.C19802412Tb;
import X.C444710HPe;
import X.C459790Htm;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.ReflectUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.crash.Npth;
import com.bytedance.ies.security.lancet.ContextLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scx.engine.sc.unity.UnityNativeEngine;
import com.bytedance.scx.utils.SCXMonitor;
import com.bytedance.scx.utils.ScxPool;
import com.bytedance.sysoptimizer.ReceiverRegisterCrashOptimizer;
import com.bytedance.sysoptimizer.ReceiverRegisterLancet;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.splash.hook.StartLaunchActivityLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.unity3d.player.DelegateUnityPlayer2021;
import com.unity3d.player.UnityPlayer;
import com.unity3d.player.UnitySoftCallback;
import java.io.File;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes35.dex */
public final class UnityNativeEngine {
    public volatile DelegateUnityPlayer2021 LIZ;
    public C0WO3 LIZIZ;
    public SurfaceTexture LIZJ;
    public Surface LIZLLL;
    public Surface LJ;
    public UnitySoftCallback LJFF;

    public final UnityPlayer LIZLLL() {
        return this.LIZ;
    }

    public final void LJIILL() {
        DelegateUnityPlayer2021 delegateUnityPlayer2021 = this.LIZ;
        if (delegateUnityPlayer2021 != null) {
            delegateUnityPlayer2021.windowFocusChanged(true);
        }
    }

    public final void LJIIIIZZ() {
        if (this.LIZ == null) {
            C19802412Tb.LJ("UnityNativeEngine", "pause, unityPlayer is null");
            return;
        }
        DelegateUnityPlayer2021 delegateUnityPlayer2021 = this.LIZ;
        if (delegateUnityPlayer2021 != null) {
            delegateUnityPlayer2021.pause();
        }
    }

    public final void LJIILIIL() {
        if (this.LIZ == null) {
            C19802412Tb.LJ("UnityNativeEngine", "resume, unityPlayer is null");
            return;
        }
        DelegateUnityPlayer2021 delegateUnityPlayer2021 = this.LIZ;
        if (delegateUnityPlayer2021 != null) {
            delegateUnityPlayer2021.resume();
        }
    }

    public final void LJIIJ(boolean z) {
        DelegateUnityPlayer2021 delegateUnityPlayer2021 = this.LIZ;
        if (delegateUnityPlayer2021 != null) {
            delegateUnityPlayer2021.reportSoftInputIsVisible(z);
        }
    }

    public final void LIZ(Surface surface) {
        DelegateUnityPlayer2021 delegateUnityPlayer2021 = this.LIZ;
        if (delegateUnityPlayer2021 != null) {
            UnityPlayer unityPlayer = (UnityPlayer) delegateUnityPlayer2021;
            if (surface == null) {
                surface = this.LIZLLL;
            }
            LIZIZ(unityPlayer, surface);
        }
    }

    public final boolean LJII(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
        DelegateUnityPlayer2021 delegateUnityPlayer2021 = this.LIZ;
        if (delegateUnityPlayer2021 != null) {
            return delegateUnityPlayer2021.onTouchEvent(motionEvent);
        }
        return false;
    }

    public final void LJIIIZ(Rect area) {
        Intrinsics.checkNotNullParameter(area, "area");
        DelegateUnityPlayer2021 delegateUnityPlayer2021 = this.LIZ;
        if (delegateUnityPlayer2021 != null) {
            delegateUnityPlayer2021.reportSoftInputArea(area);
        }
    }

    public final void LIZJ(Context context) {
        SurfaceTexture surfaceTexture;
        int screenWidth = UIUtils.getScreenWidth(context);
        int screenHeight = UIUtils.getScreenHeight(context);
        if (this.LIZLLL == null) {
            if (Build.VERSION.SDK_INT >= 26) {
                surfaceTexture = new SurfaceTexture(false);
                surfaceTexture.setDefaultBufferSize(screenWidth, screenHeight);
            } else {
                surfaceTexture = new SurfaceTexture(0, false);
                surfaceTexture.setDefaultBufferSize(screenWidth, screenHeight);
                surfaceTexture.detachFromGLContext();
            }
            this.LIZJ = surfaceTexture;
            this.LIZLLL = new Surface(this.LIZJ);
        }
    }

    public final void LJFF(String str) {
        C0WO3 c0wo3 = this.LIZIZ;
        if (c0wo3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prepareUnityData");
            c0wo3 = null;
        }
        File parentFile = new File(c0wo3.LIZJ).getParentFile();
        if (parentFile != null && parentFile.exists()) {
            C444710HPe.LIZIZ(new File(parentFile, "oat"), str);
        }
    }

    public final void LJI(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("muteAudio:");
        sb.append(z);
        C19802412Tb.LIZ("UnityNativeEngine", StringBuilderCache.release(sb));
        DelegateUnityPlayer2021 delegateUnityPlayer2021 = this.LIZ;
        if (delegateUnityPlayer2021 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("muteAudio-->");
            sb2.append(z);
            C19802412Tb.LIZLLL("UnityNativeEngine", StringBuilderCache.release(sb2));
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.scx.eng.sc.unity.uni13", "muteAudio", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Meet exception when call Method nativeMuteMasterAudio in ");
                sb3.append(delegateUnityPlayer2021);
                sb3.append(", ");
                sb3.append(e);
                C19802412Tb.LJ("UnityNativeEngine", StringBuilderCache.release(sb3));
            }
        }
    }

    public final void LJIIJJI(int i, int i2) {
        DelegateUnityPlayer2021 delegateUnityPlayer2021 = this.LIZ;
        if (delegateUnityPlayer2021 != null) {
            delegateUnityPlayer2021.reportSoftInputSelection(i, i2);
        }
    }

    public final void LIZIZ(UnityPlayer unityPlayer, Surface surface) {
        C19802412Tb.LIZLLL("UnityNativeEngine", "changeSurface -->" + surface + ", currentSurface -->" + this.LJ + ", Thread-->" + ThreadMethodProxy.currentThread());
        if (Intrinsics.areEqual(this.LJ, surface)) {
            C19802412Tb.LJ("UnityNativeEngine", "changeSurface abort, surface is same");
            return;
        }
        this.LJ = surface;
        try {
            unityPlayer.displayChanged(0, surface);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.scx.eng.sc.unity.uni13", "changeSurface", "java/lang/Throwable", ProfileManager.VERSION);
            C19802412Tb.LIZJ("UnityNativeEngine", "unityPlayer.displayChanged", th);
        }
    }

    public final synchronized void LJ(final C0WO2 context, final Function1 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.LIZIZ == null) {
            C19802412Tb.LIZIZ("UnityNativeEngine", "initUnityPlayer abort, not set prepareUnityData");
            callback.invoke(new C12TY(false, new C12TZ(50007, "游戏加载出错"), 0L));
            return;
        }
        C19802412Tb.LIZ("UnityNativeEngine", "initUnityPlayer");
        final Ref.LongRef longRef = new Ref.LongRef();
        C0WO3 c0wo3 = null;
        if (this.LIZ != null) {
            callback.invoke(new C12TY(true, null, longRef.element));
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        LJFF("beforeInjection");
        C0WO3 c0wo32 = this.LIZIZ;
        if (c0wo32 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prepareUnityData");
            c0wo32 = null;
        }
        String str = c0wo32.LIZJ;
        C0WO3 c0wo33 = this.LIZIZ;
        if (c0wo33 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prepareUnityData");
        } else {
            c0wo3 = c0wo33;
        }
        C459790Htm.LJ(context, str, (String[]) StringsKt__StringsKt.split$default((CharSequence) c0wo3.LIZIZ, new String[]{File.pathSeparator}, false, 0, 6, (Object) null).toArray(new String[0]));
        LJFF("afterInjection");
        longRef.element = SystemClock.elapsedRealtime() - jElapsedRealtime;
        Lazy lazy = ScxPool.LIZ;
        ((Handler) ScxPool.LIZIZ.getValue()).postDelayed(new Runnable() { // from class: X.12TW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C12TY c12ty;
                try {
                    C19802412Tb.LIZ("UnityNativeEngine", "before create UnityPlayer");
                    this.a.LJFF("beforeCreateUnityPlayer");
                    UnityNativeEngine unityNativeEngine = this.a;
                    final Context context2 = context;
                    unityNativeEngine.LIZ = new DelegateUnityPlayer2021(context2) { // from class: X.12Tp
                    };
                    this.a.LJFF("afterCreateUnityPlayer");
                    C19802412Tb.LIZ("UnityNativeEngine", "UnityPlayer created");
                    UnityNativeEngine unityNativeEngine2 = this.a;
                    if (unityNativeEngine2.LJFF != null) {
                        DelegateUnityPlayer2021 delegateUnityPlayer2021 = unityNativeEngine2.LIZ;
                        Intrinsics.checkNotNull(delegateUnityPlayer2021);
                        delegateUnityPlayer2021.setSoftCallback(unityNativeEngine2.LJFF);
                    }
                    if (this.a.LIZ == null) {
                        C19802412Tb.LIZIZ("UnityNativeEngine", "create UnityPlayer error");
                        callback.invoke(new C12TY(false, new C12TZ(40001, "游戏启动失败，无法进入游戏"), longRef.element));
                    } else {
                        callback.invoke(new C12TY(true, null, longRef.element));
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.scx.eng.sc.unity.UnityNativeEngine$initUnityPlayer$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    String stackTraceString = Log.getStackTraceString(th);
                    Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
                    if (StringsKt__StringsKt.contains$default((CharSequence) stackTraceString, (CharSequence) "Attempt to register dex file", false, 2, (Object) null) && StringsKt__StringsKt.contains$default((CharSequence) stackTraceString, (CharSequence) "with multiple class loaders", false, 2, (Object) null)) {
                        c12ty = new C12TY(false, new C12TZ(40003, "创建UnityPlayer失败-multiple_class_loaders"), longRef.element);
                    } else if (StringsKt__StringsKt.contains$default((CharSequence) stackTraceString, (CharSequence) "BadTokenException", false, 2, (Object) null) && StringsKt__StringsKt.contains$default((CharSequence) stackTraceString, (CharSequence) "is your activity running", false, 2, (Object) null)) {
                        c12ty = new C12TY(false, new C12TZ(40004, "创建UnityPlayer失败-Hardware not support"), longRef.element);
                    } else {
                        c12ty = new C12TY(false, new C12TZ(40002, "创建UnityPlayer失败"), longRef.element);
                    }
                    SCXMonitor.LIZ("createUnityPlayer", stackTraceString);
                    callback.invoke(c12ty);
                }
            }
        }, 300L);
    }

    public final void LJIIL(String str, int i, boolean z) {
        DelegateUnityPlayer2021 delegateUnityPlayer2021 = this.LIZ;
        if (delegateUnityPlayer2021 != null) {
            delegateUnityPlayer2021.reportSoftInputStr(str, i, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0WO2] */
    public final synchronized void LJIILJJIL(final Context context, final Surface surface, final Function1<? super C12TY, Unit> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startUnity, surface:");
        sb.append(surface);
        C19802412Tb.LIZ("UnityNativeEngine", StringBuilderCache.release(sb));
        if (this.LIZIZ == null) {
            C19802412Tb.LIZIZ("UnityNativeEngine", "not set prepareUnityData");
            callback.invoke(new C12TY(false, new C12TZ(50007, "游戏加载出错")));
            return;
        }
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.scx.engine.sc.unity.UnityNativeEngine$startUnity$doAfterUnityPlayerCreated$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                try {
                    C19802412Tb.LIZ("UnityNativeEngine", "startUnity, doAfterUnityPlayerCreated");
                    this.this$0.LIZJ(context);
                    Surface surface2 = surface;
                    if (surface2 == null) {
                        surface2 = this.this$0.LIZLLL;
                    }
                    DelegateUnityPlayer2021 delegateUnityPlayer2021 = this.this$0.LIZ;
                    if (delegateUnityPlayer2021 != null) {
                        delegateUnityPlayer2021.requestFocus();
                    }
                    DelegateUnityPlayer2021 delegateUnityPlayer20212 = this.this$0.LIZ;
                    if (delegateUnityPlayer20212 != null) {
                        delegateUnityPlayer20212.resume();
                    }
                    UnityNativeEngine unityNativeEngine = this.this$0;
                    DelegateUnityPlayer2021 delegateUnityPlayer20213 = unityNativeEngine.LIZ;
                    Intrinsics.checkNotNull(delegateUnityPlayer20213);
                    unityNativeEngine.LIZIZ((UnityPlayer) delegateUnityPlayer20213, surface2);
                    DelegateUnityPlayer2021 delegateUnityPlayer20214 = this.this$0.LIZ;
                    if (delegateUnityPlayer20214 != null) {
                        delegateUnityPlayer20214.windowFocusChanged(true);
                    }
                    UnityNativeEngine unityNativeEngine2 = this.this$0;
                    DelegateUnityPlayer2021 delegateUnityPlayer20215 = unityNativeEngine2.LIZ;
                    Intrinsics.checkNotNull(delegateUnityPlayer20215);
                    unityNativeEngine2.LIZIZ((UnityPlayer) delegateUnityPlayer20215, surface2);
                    callback.invoke(new C12TY(true, null));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.scx.eng.sc.unity.UnityNativeEngine$startUnity$doAfterUnityPlayerCreated$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    SCXMonitor.LIZIZ("startUnity", e);
                    callback.invoke(new C12TY(false, new C12TZ(50007, "游戏加载出错")));
                }
                return Unit.INSTANCE;
            }
        };
        final C0WO3 c0wo3 = this.LIZIZ;
        if (c0wo3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prepareUnityData");
            c0wo3 = null;
        }
        ?? r2 = new Application(context, c0wo3) { // from class: X.0WO2
            public final Context a;
            public final C0WO3 b;
            public final String c;
            public final ApplicationInfo d;
            public File e;
            public File f;
            public File g;
            public File h;

            @Override // android.content.ContextWrapper, android.content.Context
            public final ApplicationInfo getApplicationInfo() {
                ApplicationInfo applicationInfo = this.d;
                if (applicationInfo == null) {
                    ApplicationInfo applicationInfo2 = super.getApplicationInfo();
                    Intrinsics.checkNotNullExpressionValue(applicationInfo2, "getApplicationInfo(...)");
                    return applicationInfo2;
                }
                return applicationInfo;
            }

            @Override // android.app.Application
            public final void onCreate() {
                super.onCreate();
                C19802412Tb.LIZ(this.c, "onCreate");
            }

            @Override // android.content.ContextWrapper, android.content.Context
            public final String getPackageCodePath() {
                String str = this.c;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getPackageCodePath:");
                sb2.append(this.b.LIZJ);
                C19802412Tb.LIZ(str, StringBuilderCache.release(sb2));
                return this.b.LIZJ;
            }

            @Override // android.content.ContextWrapper, android.content.Context
            public final File getCacheDir() {
                C19802412Tb.LIZ(this.c, "getCacheDir");
                String str = this.b.LJI;
                if (TextUtils.isEmpty(str)) {
                    C19802412Tb.LIZIZ(this.c, "getCacheDir fallback to super");
                    return null;
                }
                if (this.g == null) {
                    this.g = new File(str);
                }
                return this.g;
            }

            @Override // android.content.ContextWrapper, android.content.Context
            public final File getExternalCacheDir() {
                C19802412Tb.LIZ(this.c, "getExternalCacheDir");
                String str = this.b.LJ;
                if (str.length() == 0) {
                    C19802412Tb.LIZIZ(this.c, "getExternalCacheDir fallback to super");
                    return null;
                }
                if (this.h == null) {
                    this.h = new File(str);
                }
                return this.h;
            }

            @Override // android.content.ContextWrapper, android.content.Context
            public final File getFilesDir() {
                C19802412Tb.LIZ(this.c, "getFilesDir");
                String str = this.b.LJFF;
                if (TextUtils.isEmpty(str)) {
                    C19802412Tb.LIZIZ(this.c, "getFilesDir fallback to super");
                    return null;
                }
                if (this.e == null) {
                    this.e = new File(str);
                }
                return this.e;
            }

            @Override // android.content.ContextWrapper
            public final void attachBaseContext(Context context2) {
                super.attachBaseContext(context2);
                C19802412Tb.LIZ(this.c, "attachBaseContext");
            }

            @Override // android.content.ContextWrapper, android.content.Context
            public final Object getSystemService(String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                Object systemService = this.a.getSystemService(name);
                Intrinsics.checkNotNullExpressionValue(systemService, "getSystemService(...)");
                return systemService;
            }

            @Override // android.content.ContextWrapper, android.content.Context
            public final void startActivity(Intent intent) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZJ(this, intent);
                } else {
                    StartLaunchActivityLancet.fixLauncherIntent(intent);
                    LIZJ(this, intent);
                }
            }

            @Override // android.content.ContextWrapper, android.content.Context
            public final File getExternalFilesDir(String str) {
                C19802412Tb.LIZ(this.c, "getExternalFilesDir");
                String str2 = this.b.LIZLLL;
                if (str2.length() == 0) {
                    C19802412Tb.LIZIZ(this.c, "getExternalFilesDir fallback to super");
                    return null;
                }
                if (this.f == null) {
                    this.f = new File(str2);
                }
                return this.f;
            }

            @Override // android.app.Application
            public final void registerActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
                if (activityLifecycleCallbacks == null) {
                    RuntimeException runtimeException = new RuntimeException("cannot register null!!!!!!!!");
                    if (!"local_test".equals(AppContextManager.INSTANCE.getChannel())) {
                        Npth.reportError(runtimeException);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(runtimeException);
                        return;
                    }
                    throw runtimeException;
                }
                super.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
            }

            @Override // android.content.ContextWrapper, android.content.Context
            public final Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
                C19802412Tb.LIZ(this.c, "registerReceiver");
                try {
                    if (Build.VERSION.SDK_INT >= 33) {
                        return LIZ(this, broadcastReceiver, intentFilter);
                    }
                    return LIZIZ(this, broadcastReceiver, intentFilter);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.scx.eng.sc.unity.UnityDelegateApplication", "regrec4", "java/lang/Throwable", ProfileManager.VERSION);
                    C19802412Tb.LIZJ(this.c, "registerReceiver", th);
                    return null;
                }
            }

            {
                Intrinsics.checkNotNullParameter(context, "mContext");
                Intrinsics.checkNotNullParameter(c0wo3, "unityData");
                this.a = context;
                this.b = c0wo3;
                this.c = "UnityDelegateApplication";
                C19802412Tb.LIZ("UnityDelegateApplication", "init");
                ReflectUtil.setFieldOrThrow(this, "mBase", context);
                ApplicationInfo applicationInfo = super.getApplicationInfo();
                this.d = applicationInfo;
                Intrinsics.checkNotNull(applicationInfo);
                applicationInfo.nativeLibraryDir = ((String[]) StringsKt__StringsKt.split$default((CharSequence) c0wo3.LIZIZ, new String[]{File.pathSeparator}, false, 0, 6, (Object) null).toArray(new String[0]))[0];
            }

            @Override // android.content.ContextWrapper, android.content.Context
            public final SharedPreferences getSharedPreferences(String str, int i) {
                boolean z;
                String strRelease;
                C19802412Tb.LIZLLL(this.c, "getSharedPreferences");
                String str2 = this.b.LJII;
                if (str2.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    SharedPreferences sharedPreferences = super.getSharedPreferences(str, i);
                    Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
                    return sharedPreferences;
                }
                if (this.b.LJIIIIZZ.length() == 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("_uc_");
                    sb2.append(str2);
                    sb2.append(str);
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    strRelease = String.format("_uc_%s_%s_%s", Arrays.copyOf(new Object[]{str2, this.b.LJIIIIZZ, str}, 3));
                    Intrinsics.checkNotNullExpressionValue(strRelease, "format(...)");
                }
                C19802412Tb.LIZLLL(this.c, "getSharedPreferences newName-->" + strRelease);
                SharedPreferences sharedPreferences2 = super.getSharedPreferences(strRelease, i);
                Intrinsics.checkNotNullExpressionValue(sharedPreferences2, "getSharedPreferences(...)");
                return sharedPreferences2;
            }

            public static void LIZJ(C0WO2 c0wo2, Intent intent) {
                JatoBoostLancet.monitorFps();
                PlayerJatoHelper.onStartActivity();
                c0wo2.getClass();
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                super.startActivity(intent);
                                return;
                            } else {
                                ContextLancet.startActivityDelegate(intent, c0wo2, "startActivitySelf1");
                                super.startActivity(intent);
                                return;
                            }
                        }
                        com.ss.android.ugc.aweme.app.tea.deeplink_track.ContextLancet.startActivityDelegate(intent, c0wo2, "startActivity1");
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            super.startActivity(intent);
                            return;
                        } else {
                            ContextLancet.startActivityDelegate(intent, c0wo2, "startActivitySelf1");
                            super.startActivity(intent);
                            return;
                        }
                    }
                    com.ss.android.ugc.aweme.lancet.ContextLancet.checkRouteCid(intent);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            super.startActivity(intent);
                            return;
                        } else {
                            ContextLancet.startActivityDelegate(intent, c0wo2, "startActivitySelf1");
                            super.startActivity(intent);
                            return;
                        }
                    }
                    com.ss.android.ugc.aweme.app.tea.deeplink_track.ContextLancet.startActivityDelegate(intent, c0wo2, "startActivity1");
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        super.startActivity(intent);
                        return;
                    } else {
                        ContextLancet.startActivityDelegate(intent, c0wo2, "startActivitySelf1");
                        super.startActivity(intent);
                        return;
                    }
                }
                StartLaunchActivityLancet.fixLauncherIntent(intent);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            super.startActivity(intent);
                            return;
                        } else {
                            ContextLancet.startActivityDelegate(intent, c0wo2, "startActivitySelf1");
                            super.startActivity(intent);
                            return;
                        }
                    }
                    com.ss.android.ugc.aweme.app.tea.deeplink_track.ContextLancet.startActivityDelegate(intent, c0wo2, "startActivity1");
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        super.startActivity(intent);
                        return;
                    } else {
                        ContextLancet.startActivityDelegate(intent, c0wo2, "startActivitySelf1");
                        super.startActivity(intent);
                        return;
                    }
                }
                com.ss.android.ugc.aweme.lancet.ContextLancet.checkRouteCid(intent);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        super.startActivity(intent);
                        return;
                    } else {
                        ContextLancet.startActivityDelegate(intent, c0wo2, "startActivitySelf1");
                        super.startActivity(intent);
                        return;
                    }
                }
                com.ss.android.ugc.aweme.app.tea.deeplink_track.ContextLancet.startActivityDelegate(intent, c0wo2, "startActivity1");
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    super.startActivity(intent);
                } else {
                    ContextLancet.startActivityDelegate(intent, c0wo2, "startActivitySelf1");
                    super.startActivity(intent);
                }
            }

            public static Intent LIZ(Application application, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) throws Exception {
                if (ReceiverRegisterCrashOptimizer.fixedOpen()) {
                    ReceiverRegisterCrashOptimizer.doHWReceiverFix();
                }
                try {
                    if (ReceiverRegisterCrashOptimizer.doRegisterHandler()) {
                        ReceiverRegisterLancet.initHandler();
                        Handler handler = ReceiverRegisterLancet.sReceiverHandler;
                        if (broadcastReceiver != null) {
                            CallbackContextCarrier.captureAndSet(broadcastReceiver);
                        }
                        return application.registerReceiver(broadcastReceiver, intentFilter, null, handler);
                    }
                    if (broadcastReceiver != null) {
                        CallbackContextCarrier.captureAndSet(broadcastReceiver);
                    }
                    return super.registerReceiver(broadcastReceiver, intentFilter, 4);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.scx.eng.sc.unity.UnityDelegateApplication", "INVOKESPECIAL_com_bytedance_scx_engine_sc_unity_UnityDelegateApplication_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver", "java/lang/Exception", ProfileManager.VERSION);
                    if (ReceiverRegisterCrashOptimizer.fixedOpen()) {
                        return ReceiverRegisterCrashOptimizer.registerReceiver(broadcastReceiver, intentFilter, 4);
                    }
                    throw e;
                }
            }

            public static Intent LIZIZ(Application application, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) throws Exception {
                if (ReceiverRegisterCrashOptimizer.fixedOpen()) {
                    ReceiverRegisterCrashOptimizer.doHWReceiverFix();
                }
                try {
                    if (ReceiverRegisterCrashOptimizer.doRegisterHandler()) {
                        ReceiverRegisterLancet.initHandler();
                        Handler handler = ReceiverRegisterLancet.sReceiverHandler;
                        if (broadcastReceiver != null) {
                            CallbackContextCarrier.captureAndSet(broadcastReceiver);
                        }
                        return application.registerReceiver(broadcastReceiver, intentFilter, null, handler);
                    }
                    if (broadcastReceiver != null) {
                        CallbackContextCarrier.captureAndSet(broadcastReceiver);
                    }
                    return super.registerReceiver(broadcastReceiver, intentFilter);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.scx.eng.sc.unity.UnityDelegateApplication", "INVOKESPECIAL_com_bytedance_scx_engine_sc_unity_UnityDelegateApplication_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver", "java/lang/Exception", ProfileManager.VERSION);
                    if (ReceiverRegisterCrashOptimizer.fixedOpen()) {
                        return ReceiverRegisterCrashOptimizer.registerReceiver(broadcastReceiver, intentFilter);
                    }
                    throw e;
                }
            }
        };
        if (this.LIZ == null) {
            LJ(r2, new ALambdaS512S0200000_39((Function1) callback, (Function1<? super C12TY, Unit>) function0, (Function0<Unit>) 170));
        } else {
            function0.invoke();
        }
    }
}
