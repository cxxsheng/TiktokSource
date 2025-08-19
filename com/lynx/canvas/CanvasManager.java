package com.lynx.canvas;

import X.AbstractC1775400wBz;
import X.C1783290wOi;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.canvas.Krypton;
import com.lynx.canvas.KryptonFeatureFlag;
import com.lynx.canvas.UICanvas;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.BehaviorRegistry;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.krypton.ICanvasManager;
import com.lynx.tasm.service.ILynxTrailService;
import com.lynx.tasm.service.LynxServiceCenter;
import com.lynx.tasm.utils.EnvUtils;

/* loaded from: classes30.dex */
public class CanvasManager extends ICanvasManager {
    public Context mContext;
    public KryptonApp mKryptonApp;
    public C1783290wOi mServiceLazyLoader;
    public String mTemporaryDirectory;

    private native long nativeCreateKryptonVsyncMonitor(long j);

    private native long nativeGetLogFunctionPtr();

    public static native void nativeRegisterTraceFunc();

    @Override // com.lynx.tasm.behavior.ui.krypton.ICanvasManager
    public void onRuntimeMediatorDestroy() {
    }

    public KryptonApp getKryptonApp() {
        return this.mKryptonApp;
    }

    @Override // com.lynx.tasm.behavior.ui.krypton.ICanvasManager
    public void deInit() {
        LLog.i("KryptonCanvasManager", "Canvas manager deInit ");
    }

    @Override // com.lynx.tasm.behavior.ui.krypton.ICanvasManager
    public void onAppEnterBackground() {
        KryptonApp kryptonApp = this.mKryptonApp;
        if (kryptonApp != null) {
            kryptonApp.LIZJ();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.krypton.ICanvasManager
    public void onAppEnterForeground() {
        KryptonApp kryptonApp = this.mKryptonApp;
        if (kryptonApp != null) {
            kryptonApp.LIZLLL();
        }
    }

    private void initJavaLoggerForKrypton() {
        Krypton.inst().registerLogger("Lynx", new Krypton.IKryptonJavaLogger() { // from class: X.0wd8
            @Override // com.lynx.canvas.Krypton.IKryptonJavaLogger
            public final void d(String str, String str2) {
                LLog.d(str, str2);
            }

            @Override // com.lynx.canvas.Krypton.IKryptonJavaLogger
            public final void e(String str, String str2) {
                LLog.e(str, str2);
            }

            @Override // com.lynx.canvas.Krypton.IKryptonJavaLogger
            public final void i(String str, String str2) {
                LLog.i(str, str2);
            }

            @Override // com.lynx.canvas.Krypton.IKryptonJavaLogger
            public final void v(String str, String str2) {
                LLog.v(str, str2);
            }

            @Override // com.lynx.canvas.Krypton.IKryptonJavaLogger
            public final void w(String str, String str2) {
                LLog.w(str, str2);
            }
        });
    }

    @Override // com.lynx.tasm.behavior.ui.krypton.ICanvasManager
    public long newNativeCanvasAppWeakPtr() {
        KryptonApp kryptonApp = this.mKryptonApp;
        if (kryptonApp != null) {
            return kryptonApp.newNativeWeakPtr();
        }
        return 0L;
    }

    @Override // com.lynx.tasm.behavior.ui.krypton.ICanvasManager
    public void onRuntimeDetach() {
        KryptonApp kryptonApp = this.mKryptonApp;
        if (kryptonApp != null) {
            kryptonApp.destroy();
            this.mKryptonApp = null;
        }
    }

    public CanvasManager() {
        initJavaLoggerForKrypton();
        if (!Krypton.inst().LIZ) {
            Krypton.inst().init(null, LynxEnv.inst().getAppContext());
        }
    }

    private KryptonApp createKryptonApp() {
        KryptonFeatureFlag.Builder builder = new KryptonFeatureFlag.Builder();
        builder.setEnableSar(true);
        builder.setUseVsyncMonitorFromService(false);
        builder.setEnableDoFrameRefactor(enableDoFrameRefactorFromSettings());
        return new KryptonApp(builder.build(), this.mContext);
    }

    private void registerLogFunc() {
        Krypton.inst().nativeRegisterLogger("Lynx", nativeGetLogFunctionPtr());
        if (TraceEvent.enableTrace()) {
            LLog.i("KryptonCanvasManager", "now in lynx debugmode, load trace func");
            nativeRegisterTraceFunc();
        }
    }

    public String getTemporaryDirectory() {
        String str = this.mTemporaryDirectory;
        if (str != null && str.length() > 0) {
            return this.mTemporaryDirectory;
        }
        return EnvUtils.getCacheDir();
    }

    @Override // com.lynx.tasm.behavior.ui.krypton.ICanvasManager
    public boolean isNativeCanvasAppReady() {
        KryptonApp kryptonApp = this.mKryptonApp;
        boolean z = false;
        if (kryptonApp == null) {
            return false;
        }
        synchronized (kryptonApp) {
            if (kryptonApp.LIZJ != 0) {
                z = true;
            }
        }
        return z;
    }

    private boolean tryLoadLynxKryptonSo() {
        if (!Krypton.inst().LIZ) {
            LLog.e("KryptonCanvasManager", "Krypton not initialized, Ensure that the host has added the krypton AAR dependency and current device supports OpenGL ES3.0 .");
            return false;
        }
        try {
            if (LynxEnv.inst().getLibraryLoader() != null) {
                LynxEnv.inst().getLibraryLoader().loadLibrary("lynx_krypton");
                LLog.i("KryptonCanvasManager", "lynx_krypton.so loaded via library loader");
                return true;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("lynx_krypton");
            LLog.i("KryptonCanvasManager", "lynx_krypton.so loaded via system loader");
            return true;
        } catch (ExceptionInInitializerError unused) {
            LLog.e("KryptonCanvasManager", "lynx_krypton.so load failed! Ensure that the host has added the krypton-lynx AAR dependency.");
            return false;
        }
    }

    private boolean enableDoFrameRefactorFromSettings() {
        Object objObjectValueForTrailKey;
        ILynxTrailService iLynxTrailService = (ILynxTrailService) LynxServiceCenter.inst().getService(ILynxTrailService.class);
        if (iLynxTrailService != null && (objObjectValueForTrailKey = iLynxTrailService.objectValueForTrailKey("KRYPTON_ENABLE_DOFRAME_REFACTOR")) != null && (objObjectValueForTrailKey instanceof String)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enableDoFrameRefactor ");
            sb.append(objObjectValueForTrailKey.toString());
            KryptonLLog.i("KryptonCanvasManager", StringBuilderCache.release(sb));
            String str = (String) objObjectValueForTrailKey;
            if (!str.equalsIgnoreCase("true") && !str.equals(ProfileManager.VERSION) && (str.equalsIgnoreCase("false") || str.equals("0"))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.krypton.ICanvasManager
    public void onNapiEnvReady(long j) {
        KryptonApp kryptonApp = this.mKryptonApp;
        if (kryptonApp != null) {
            kryptonApp.bootstrap(j);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.krypton.ICanvasManager
    public void setTaskRunner(long j) {
        this.mKryptonApp.setRuntimeTaskRunner(j);
    }

    @Override // com.lynx.tasm.behavior.ui.krypton.ICanvasManager
    public void onRuntimeInit(long j) {
        C1783290wOi c1783290wOi = this.mServiceLazyLoader;
        if (c1783290wOi != null) {
            c1783290wOi.LIZLLL = Long.valueOf(j);
        } else {
            LLog.e("KryptonCanvasManager", "onRuntimeInit should be called after init");
        }
    }

    @Override // com.lynx.tasm.behavior.ui.krypton.ICanvasManager
    public void registerCanvasBehavior(BehaviorRegistry behaviorRegistry) {
        behaviorRegistry.addBehavior(new Behavior() { // from class: X.0qZO
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                try {
                    return new UICanvas(lynxContext);
                } catch (Throwable th) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("canvas init error");
                    sb.append(th.toString());
                    LLog.e("KryptonCanvasManager", StringBuilderCache.release(sb));
                    return null;
                }
            }
        });
        behaviorRegistry.addBehavior(new Behavior() { // from class: X.0qZN
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext lynxContext) {
                try {
                    return new UICanvas(lynxContext);
                } catch (Throwable th) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("canvas-ng createUI error");
                    sb.append(th.toString());
                    LLog.e("KryptonCanvasManager", StringBuilderCache.release(sb));
                    return null;
                }
            }
        });
    }

    @Override // com.lynx.tasm.behavior.ui.krypton.ICanvasManager
    public void setTemporaryDirectory(String str) {
        this.mTemporaryDirectory = str;
        C1783290wOi c1783290wOi = this.mServiceLazyLoader;
        if (c1783290wOi != null) {
            c1783290wOi.LIZJ = str;
        } else {
            LLog.e("KryptonCanvasManager", "setTemporaryDirectory should be called after init");
        }
    }

    @Override // com.lynx.tasm.behavior.ui.krypton.ICanvasManager
    public void onRuntimeMediatorReady(long j) {
        KryptonApp kryptonApp = this.mKryptonApp;
        if (kryptonApp == null) {
            return;
        }
        if (kryptonApp.LIZ.getEnableDoFrameRefactor()) {
            this.mKryptonApp.registerService(KryptonFrameService.class, new LynxKryptonFrameService(j));
        } else {
            this.mKryptonApp.LJFF(nativeCreateKryptonVsyncMonitor(j));
        }
    }

    @Override // com.lynx.tasm.behavior.ui.krypton.ICanvasManager
    public boolean init(LynxContext lynxContext) {
        if (!tryLoadLynxKryptonSo()) {
            LLog.e("KryptonCanvasManager", "Load lynx_krypton.so failed !");
            return false;
        }
        registerLogFunc();
        this.mContext = lynxContext.getApplicationContext();
        this.mKryptonApp = createKryptonApp();
        C1783290wOi c1783290wOi = new C1783290wOi(lynxContext);
        this.mServiceLazyLoader = c1783290wOi;
        KryptonApp kryptonApp = this.mKryptonApp;
        kryptonApp.registerService(KryptonLoaderService.class, c1783290wOi);
        kryptonApp.registerService(KryptonCameraService.class, c1783290wOi);
        kryptonApp.registerService(KryptonMediaRecorderService.class, c1783290wOi);
        kryptonApp.registerService(KryptonSettingsService.class, c1783290wOi);
        kryptonApp.registerService(AbstractC1775400wBz.class, c1783290wOi);
        LLog.i("KryptonCanvasManager", "Canvas manager init success");
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.krypton.ICanvasManager
    public void registerService(Class<?> cls, Object obj) {
        if (!(obj instanceof KryptonService)) {
            LLog.e("KryptonCanvasManager", "register service class error");
            return;
        }
        KryptonApp kryptonApp = this.mKryptonApp;
        if (kryptonApp == null) {
            LLog.e("KryptonCanvasManager", "register service failed : canvas app is null");
        } else {
            kryptonApp.registerService(cls, (KryptonService) obj);
        }
    }
}
