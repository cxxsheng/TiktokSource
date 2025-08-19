package com.lynx.canvas;

import X.AbstractC1765730vwO;
import X.AbstractC1765740vwP;
import X.AbstractC1783300wOj;
import X.C1792140wcz;
import android.content.Context;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.canvas.KryptonApp;
import com.lynx.canvas.KryptonLLog;
import com.lynx.canvas.KryptonModule;
import com.lynx.canvas.KryptonService;
import com.lynx.canvas.callback.FirstOnScreenCanvasFrameCallback;
import com.lynx.canvas.callback.TimeToInteractiveCallback;
import com.lynx.canvas.loader.CanvasResourceLoader;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes30.dex */
public class KryptonApp {
    public final KryptonFeatureFlag LIZ;
    public final Context LIZIZ;
    public long LIZJ;
    public boolean LIZLLL;
    public Runnable LJII;
    public TransmitHandler LJIIIZ;
    public final Map<Class, KryptonService> LJ = new ConcurrentHashMap();
    public final Map<Class, AbstractC1783300wOj> LJFF = new ConcurrentHashMap();
    public final Map<Class, KryptonModule> LJI = new ConcurrentHashMap();
    public long LJIIIIZZ = 0;

    public static class KryptonImageData {
        public int height;
        public ByteBuffer pixels;
        public int width;
    }

    private native void nativeBootstrap(long j, long j2);

    private native long nativeCreateInstance(KryptonFeatureFlag kryptonFeatureFlag, CanvasResourceLoader canvasResourceLoader, KryptonVSyncMonitor kryptonVSyncMonitor);

    private native long nativeCreateWeakPtr(long j);

    private native void nativeDestroyInstance(long j);

    private native String nativeGetAndResetPerformanceStatistics(long j);

    private native String nativeGetDrawCallStatistics(long j);

    private native int[] nativeGetSizeFromTheOnlyOneOnScreenCanvas(long j);

    private native void nativeOnHide(long j);

    private native void nativeOnShow(long j);

    private native void nativePause(long j, long j2);

    private native boolean nativeReadPixelsFromTheOnlyOneOnScreenCanvas(long j, ByteBuffer byteBuffer, int i, int i2);

    private native void nativeResume(long j, long j2);

    private native void nativeSetDevicePixelRatio(long j, float f);

    private native void nativeSetEnableDrawCallStatistics(long j, boolean z);

    private native void nativeSetEnablePerformanceStatistics(long j, boolean z);

    private native void nativeSetFirstOnScreenCanvasFrameCallback(long j, FirstOnScreenCanvasFrameCallback firstOnScreenCanvasFrameCallback);

    private native void nativeSetRuntimeTaskRunner(long j, long j2);

    private native void nativeSetTimeToInteractiveCallback(long j, TimeToInteractiveCallback timeToInteractiveCallback);

    private native void nativeSetUncaughtExceptionHandler(long j, long j2);

    private native void nativeSetVsyncMonitor(long j, long j2);

    public long getJsEnv() {
        return this.LJIIIIZZ;
    }

    public final void finalize() {
        if (!this.LIZLLL) {
            KryptonLLog.e("KryptonApp", "Destroy function must be called to prevent native object leakage");
        }
    }

    public final void LIZ() {
        if (this.LIZ.isFirstOnScreenCanvasIsTheOnlyOnScreen()) {
        } else {
            throw new IllegalStateException("Only supported when KryptonFeatureFlag isFirstOnScreenCanvasIsTheOnlyOnScreen is true.");
        }
    }

    public String getDrawCallStatistics() {
        LIZ();
        long j = this.LIZJ;
        if (j != 0) {
            return nativeGetDrawCallStatistics(j);
        }
        KryptonLLog.w("KryptonApp", "native handler null");
        return null;
    }

    public long newNativeWeakPtr() {
        long jNativeCreateWeakPtr;
        synchronized (this) {
            long j = this.LIZJ;
            jNativeCreateWeakPtr = 0;
            if (j != 0) {
                jNativeCreateWeakPtr = nativeCreateWeakPtr(j);
            }
        }
        return jNativeCreateWeakPtr;
    }

    public String getAndResetPerformanceStatistics() {
        if (this.LIZ.enablePerformanceStatisticsRelatedInterface()) {
            LIZ();
            long j = this.LIZJ;
            if (j != 0) {
                return nativeGetAndResetPerformanceStatistics(j);
            }
            KryptonLLog.w("KryptonApp", "native handler null");
            return null;
        }
        throw new IllegalStateException("Only supported when KryptonFeatureFlag enablePerformanceStatisticsRelatedInterface is true.");
    }

    public final void LIZJ() {
        if (this.LIZLLL) {
            return;
        }
        KryptonLLog.i("KryptonApp", "onHide");
        long j = this.LIZJ;
        if (j != 0) {
            nativeOnHide(j);
        }
        Iterator it = ((ConcurrentHashMap) this.LJ).values().iterator();
        while (it.hasNext()) {
            ((KryptonService) it.next()).onHide();
        }
        Iterator it2 = ((ConcurrentHashMap) this.LJI).values().iterator();
        while (it2.hasNext()) {
            ((KryptonModule) it2.next()).onHide();
        }
    }

    public final void LIZLLL() {
        if (this.LIZLLL) {
            return;
        }
        KryptonLLog.i("KryptonApp", "onShow");
        long j = this.LIZJ;
        if (j != 0) {
            nativeOnShow(j);
        }
        Iterator it = ((ConcurrentHashMap) this.LJI).values().iterator();
        while (it.hasNext()) {
            ((KryptonModule) it.next()).onShow();
        }
        Iterator it2 = ((ConcurrentHashMap) this.LJ).values().iterator();
        while (it2.hasNext()) {
            ((KryptonService) it2.next()).onShow();
        }
    }

    public void destroy() {
        if (this.LIZLLL) {
            return;
        }
        KryptonLLog.i("KryptonApp", "destroy");
        this.LIZLLL = true;
        Iterator it = ((ConcurrentHashMap) this.LJ).values().iterator();
        while (it.hasNext()) {
            ((KryptonService) it.next()).onDestroy();
        }
        ((ConcurrentHashMap) this.LJ).clear();
        Iterator it2 = ((ConcurrentHashMap) this.LJI).values().iterator();
        while (it2.hasNext()) {
            ((KryptonModule) it2.next()).onDestroy();
        }
        ((ConcurrentHashMap) this.LJI).clear();
        long j = this.LIZJ;
        if (j != 0) {
            synchronized (this) {
                this.LIZJ = 0L;
            }
            nativeDestroyInstance(j);
        }
        this.LJIIIIZZ = 0L;
    }

    public void pause() {
        if (this.LIZLLL) {
            return;
        }
        KryptonLLog.i("KryptonApp", "pause");
        long j = this.LIZJ;
        if (j != 0) {
            nativePause(j, this.LJIIIIZZ);
        }
        Iterator it = ((ConcurrentHashMap) this.LJ).values().iterator();
        while (it.hasNext()) {
            ((KryptonService) it.next()).onPause();
        }
        Iterator it2 = ((ConcurrentHashMap) this.LJI).values().iterator();
        while (it2.hasNext()) {
            ((KryptonModule) it2.next()).onPause();
        }
    }

    public void resume() {
        if (this.LIZLLL) {
            return;
        }
        KryptonLLog.i("KryptonApp", "resume");
        long j = this.LIZJ;
        if (j != 0) {
            nativeResume(j, this.LJIIIIZZ);
        }
        Iterator it = ((ConcurrentHashMap) this.LJI).values().iterator();
        while (it.hasNext()) {
            ((KryptonModule) it.next()).onResume();
        }
        Iterator it2 = ((ConcurrentHashMap) this.LJ).values().iterator();
        while (it2.hasNext()) {
            ((KryptonService) it2.next()).onResume();
        }
    }

    public KryptonImageData screenshot() {
        LIZ();
        long j = this.LIZJ;
        if (j == 0) {
            KryptonLLog.e("KryptonApp", "screenshot error without native handler");
            return null;
        }
        int[] iArrNativeGetSizeFromTheOnlyOneOnScreenCanvas = nativeGetSizeFromTheOnlyOneOnScreenCanvas(j);
        if (iArrNativeGetSizeFromTheOnlyOneOnScreenCanvas != null && iArrNativeGetSizeFromTheOnlyOneOnScreenCanvas.length >= 2) {
            int i = iArrNativeGetSizeFromTheOnlyOneOnScreenCanvas[0];
            int i2 = iArrNativeGetSizeFromTheOnlyOneOnScreenCanvas[1];
            if (i > 0 && i2 > 0) {
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i * i2 * 4);
                if (!nativeReadPixelsFromTheOnlyOneOnScreenCanvas(this.LIZJ, byteBufferAllocateDirect, i, i2)) {
                    KryptonLLog.w("KryptonApp", "screenshot read pixels error");
                    return null;
                }
                KryptonImageData kryptonImageData = new KryptonImageData();
                kryptonImageData.width = i;
                kryptonImageData.height = i2;
                kryptonImageData.pixels = byteBufferAllocateDirect;
                return kryptonImageData;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("screenshot get canvas size result error: width = ");
            sb.append(i);
            sb.append(" height = ");
            sb.append(i2);
            KryptonLLog.w("KryptonApp", StringBuilderCache.release(sb));
            return null;
        }
        KryptonLLog.w("KryptonApp", "screenshot get canvas size error");
        return null;
    }

    public static CanvasVSyncMonitor createCanvasVSyncMonitor(KryptonApp kryptonApp) {
        CanvasVSyncMonitor canvasVSyncMonitor = new CanvasVSyncMonitor();
        canvasVSyncMonitor.LIZ = (KryptonFrameService) kryptonApp.LIZIZ(KryptonFrameService.class);
        return canvasVSyncMonitor;
    }

    private void onUncaughtException(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUncaughtException msg: ");
        sb.append(str);
        KryptonLLog.e("KryptonApp", StringBuilderCache.release(sb));
    }

    public final void LJFF(long j) {
        long j2 = this.LIZJ;
        if (j2 != 0) {
            nativeSetVsyncMonitor(j2, j);
        } else {
            KryptonLLog.e("KryptonApp", "setVsyncMonitor should be called after init");
        }
    }

    public void setEnableDrawCallStatistics(Boolean bool) {
        LIZ();
        long j = this.LIZJ;
        if (j != 0) {
            nativeSetEnableDrawCallStatistics(j, bool.booleanValue());
        } else {
            KryptonLLog.w("KryptonApp", "native handler null");
        }
    }

    public void setRuntimeTaskRunner(long j) {
        long j2 = this.LIZJ;
        if (j2 != 0) {
            nativeSetRuntimeTaskRunner(j2, j);
        } else {
            KryptonLLog.e("KryptonApp", "setRuntimeTaskRunner should be called after init");
        }
    }

    public void setTimeToInteractiveCallback(TimeToInteractiveCallback timeToInteractiveCallback) {
        LIZ();
        long j = this.LIZJ;
        if (j == 0) {
            KryptonLLog.e("KryptonApp", "setTimeToInteractiveCallback but no native handler");
        } else if (timeToInteractiveCallback == null) {
            KryptonLLog.w("KryptonApp", "setTimeToInteractiveCallback but with null");
        } else {
            nativeSetTimeToInteractiveCallback(j, timeToInteractiveCallback);
        }
    }

    private void setPreferredFramesPerSecond(int i) {
        KryptonFrameService kryptonFrameService = (KryptonFrameService) LIZIZ(KryptonFrameService.class);
        if (kryptonFrameService != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setPreferredFramesPerSecond ");
            sb.append(i);
            KryptonLLog.i("KryptonApp", StringBuilderCache.release(sb));
            kryptonFrameService.setPreferredFramesPerSecond(i);
        }
    }

    public void setEnablePerformanceStatistics(Boolean bool) {
        if (this.LIZ.enablePerformanceStatisticsRelatedInterface()) {
            LIZ();
            long j = this.LIZJ;
            if (j != 0) {
                nativeSetEnablePerformanceStatistics(j, bool.booleanValue());
                return;
            } else {
                KryptonLLog.w("KryptonApp", "native handler null");
                return;
            }
        }
        throw new IllegalStateException("Only supported when KryptonFeatureFlag enablePerformanceStatisticsRelatedInterface is true.");
    }

    public void setFirstOnScreenCanvasFrameCallback(Runnable runnable) {
        if (!this.LIZ.isFirstOnScreenCanvasIsTheOnlyOnScreen() && !this.LIZ.enableFirstFrameCallback()) {
            throw new IllegalStateException("KryptonFeatureFlag isFirstCanvasIsTheOnlyOnScreen and enableFirstFrameCallback is false");
        }
        if (this.LIZJ == 0) {
            KryptonLLog.e("KryptonApp", "setFirstOnScreenCanvasFrameCallback but no native handler");
            return;
        }
        this.LJII = runnable;
        nativeSetFirstOnScreenCanvasFrameCallback(this.LIZJ, new FirstOnScreenCanvasFrameCallback() { // from class: X.0wd9
            @Override // com.lynx.canvas.callback.FirstOnScreenCanvasFrameCallback
            public final void onFirstFrame() {
                this.LIZ.LJII.run();
            }
        });
    }

    public final <T extends KryptonService> T LIZIZ(Class<T> cls) {
        if (this.LIZLLL) {
            return null;
        }
        T t2 = (T) ((ConcurrentHashMap) this.LJ).get(cls);
        if (t2 != null) {
            return t2;
        }
        AbstractC1783300wOj abstractC1783300wOj = (AbstractC1783300wOj) ((ConcurrentHashMap) this.LJFF).get(cls);
        if (abstractC1783300wOj == null) {
            return null;
        }
        ((ConcurrentHashMap) this.LJFF).remove(cls);
        T t3 = (T) abstractC1783300wOj.LIZ(cls);
        if (t3 == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lazy load service for ");
            sb.append(cls.getName());
            sb.append(" failed");
            KryptonLLog.e("KryptonApp", StringBuilderCache.release(sb));
            return null;
        }
        LJ(cls, t3);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("lazy load service for ");
        sb2.append(cls.getName());
        sb2.append(" success");
        KryptonLLog.i("KryptonApp", StringBuilderCache.release(sb2));
        return t3;
    }

    public void bootstrap(long j) {
        if (this.LIZLLL) {
            return;
        }
        this.LJIIIIZZ = j;
        KryptonLLog.i("KryptonApp", "bootstrap.");
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null) {
            TransmitHandler transmitHandler = new TransmitHandler(looperMyLooper);
            QmiHandler.setName2(transmitHandler, "KryptonApp_bootstrap_mRuntimeHandler");
            this.LJIIIZ = transmitHandler;
            long j2 = this.LIZJ;
            if (j2 != 0) {
                nativeBootstrap(j2, j);
            }
            Iterator it = ((ConcurrentHashMap) this.LJI).values().iterator();
            while (it.hasNext()) {
                ((KryptonModule) it.next()).onBootstrap(this);
            }
            Iterator it2 = ((ConcurrentHashMap) this.LJ).values().iterator();
            while (it2.hasNext()) {
                ((KryptonService) it2.next()).onBootstrap(this);
            }
            return;
        }
        throw new IllegalStateException("Looper.myLooper() null on bootstrap");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v98, types: [com.lynx.canvas.KryptonModule] */
    public <T extends KryptonModule> T getModule(Class<T> cls) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        KryptonLiveModule kryptonLiveModuleNewInstance;
        String str;
        final T t2 = null;
        if (this.LIZLLL) {
            return null;
        }
        T t3 = (T) ((ConcurrentHashMap) this.LJI).get(cls);
        if (t3 != null) {
            return t3;
        }
        C1792140wcz c1792140wczLIZIZ = C1792140wcz.LIZIZ();
        c1792140wczLIZIZ.getClass();
        boolean z = true;
        if (KryptonAudioModule.class.isAssignableFrom(cls)) {
            boolean useAurumAudioEngine = this.LIZ.getUseAurumAudioEngine();
            if (c1792140wczLIZIZ.LJI == null && !c1792140wczLIZIZ.LJII) {
                if (useAurumAudioEngine) {
                    str = "KryptonAurumAudioModule";
                } else {
                    str = "KryptonAudioModuleImpl";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("com.lynx.canvas.audio.");
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                try {
                    Class<KryptonAudioModule> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(strRelease);
                    if (KryptonAudioModule.class.isAssignableFrom(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName)) {
                        c1792140wczLIZIZ.LJI = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("reflect find ");
                        sb2.append(strRelease);
                        sb2.append(" instance type error");
                        KryptonLLog.e("KryptonReflectLoader", StringBuilderCache.release(sb2));
                    }
                } catch (ClassCastException e) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("can not cast to KryptonAudioModule: ");
                    sb3.append(strRelease);
                    sb3.append(e.getMessage());
                    KryptonLLog.e("KryptonReflectLoader", StringBuilderCache.release(sb3));
                } catch (ClassNotFoundException unused) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("find module class not found: ");
                    sb4.append(strRelease);
                    sb4.append(", maybe audio module is not used.");
                    KryptonLLog.w("KryptonReflectLoader", StringBuilderCache.release(sb4));
                }
                if (c1792140wczLIZIZ.LJI != null) {
                    z = false;
                }
                c1792140wczLIZIZ.LJII = z;
            }
            Class<KryptonAudioModule> cls2 = c1792140wczLIZIZ.LJI;
            if (cls2 != null) {
                try {
                    kryptonLiveModuleNewInstance = cls2.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    t2 = kryptonLiveModuleNewInstance;
                } catch (ExceptionInInitializerError | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e2) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("create mAudioModuleClass instance error ");
                    sb5.append(e2.getMessage());
                    KryptonLLog.w("KryptonReflectLoader", StringBuilderCache.release(sb5));
                }
            }
        } else if (AbstractC1765730vwO.class.isAssignableFrom(cls)) {
            if (c1792140wczLIZIZ.LJ == null && !c1792140wczLIZIZ.LJFF) {
                try {
                    Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.lynx.canvas.rtc.KryptonDefaultRTCModule").getMethod("inst", new Class[0]), null, new Object[0]);
                    if (AbstractC1765730vwO.class.isInstance(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke)) {
                        c1792140wczLIZIZ.LJ = (AbstractC1765730vwO) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                    } else {
                        KryptonLLog.e("KryptonReflectLoader", "reflect find module for com.lynx.canvas.rtc.KryptonDefaultRTCModule instance type error");
                    }
                } catch (ClassNotFoundException unused2) {
                    KryptonLLog.w("KryptonReflectLoader", "find module class not found: com.lynx.canvas.rtc.KryptonDefaultRTCModule, maybe Krypton/RTC is not used.");
                } catch (IllegalAccessException e3) {
                    e = e3;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("invoke method inst in class: com.lynx.canvas.rtc.KryptonDefaultRTCModule failed ");
                    sb6.append(e.getMessage());
                    KryptonLLog.e("KryptonReflectLoader", StringBuilderCache.release(sb6));
                } catch (NoSuchMethodException e4) {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("find module inst method not found in class: com.lynx.canvas.rtc.KryptonDefaultRTCModule");
                    sb7.append(e4.getMessage());
                    KryptonLLog.e("KryptonReflectLoader", StringBuilderCache.release(sb7));
                } catch (InvocationTargetException e5) {
                    e = e5;
                    StringBuilder sb62 = StringBuilderCache.get();
                    sb62.append("invoke method inst in class: com.lynx.canvas.rtc.KryptonDefaultRTCModule failed ");
                    sb62.append(e.getMessage());
                    KryptonLLog.e("KryptonReflectLoader", StringBuilderCache.release(sb62));
                }
                if (c1792140wczLIZIZ.LJ != null) {
                    z = false;
                }
                c1792140wczLIZIZ.LJFF = z;
            }
            t2 = c1792140wczLIZIZ.LJ;
        } else if (KryptonLiveModule.class.isAssignableFrom(cls)) {
            if (c1792140wczLIZIZ.LJIIIIZZ == null && !c1792140wczLIZIZ.LJIIIZ) {
                try {
                    Class<KryptonLiveModule> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.lynx.canvas.live.KryptonDefaultLiveModule");
                    if (KryptonLiveModule.class.isAssignableFrom(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2)) {
                        c1792140wczLIZIZ.LJIIIIZZ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2;
                    } else {
                        KryptonLLog.e("KryptonReflectLoader", "reflect find default KryptonLiveModule instance type error");
                    }
                } catch (ClassCastException e6) {
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("can not cast to KryptonLiveModule: com.lynx.canvas.live.KryptonDefaultLiveModule");
                    sb8.append(e6.getMessage());
                    KryptonLLog.e("KryptonReflectLoader", StringBuilderCache.release(sb8));
                } catch (ClassNotFoundException unused3) {
                    KryptonLLog.w("KryptonReflectLoader", "find module class not found: com.lynx.canvas.live.KryptonDefaultLiveModule, maybe Krypton/Live is not used.");
                }
                if (c1792140wczLIZIZ.LJIIIIZZ != null) {
                    z = false;
                }
                c1792140wczLIZIZ.LJIIIZ = z;
            }
            Class<KryptonLiveModule> cls3 = c1792140wczLIZIZ.LJIIIIZZ;
            if (cls3 != null) {
                try {
                    kryptonLiveModuleNewInstance = cls3.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    t2 = kryptonLiveModuleNewInstance;
                } catch (ExceptionInInitializerError | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e7) {
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("create mKryptonDefaultLiveModuleClass instance error");
                    sb9.append(e7.getMessage());
                    KryptonLLog.w("KryptonReflectLoader", StringBuilderCache.release(sb9));
                }
            }
        } else if (AbstractC1765740vwP.class.isAssignableFrom(cls)) {
            if (c1792140wczLIZIZ.LJIIJ == null && !c1792140wczLIZIZ.LJIIJJI) {
                try {
                    Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.lynx.canvas.vecamera.KryptonDefaultVECameraModule").getMethod("inst", new Class[0]), null, new Object[0]);
                    if (AbstractC1765740vwP.class.isInstance(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2)) {
                        c1792140wczLIZIZ.LJIIJ = (AbstractC1765740vwP) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2;
                    } else {
                        KryptonLLog.w("KryptonReflectLoader", "reflect find module for com.lynx.canvas.vecamera.KryptonDefaultVECameraModule instance type error");
                    }
                } catch (ClassNotFoundException unused4) {
                    KryptonLLog.w("KryptonReflectLoader", "find module class not found: com.lynx.canvas.vecamera.KryptonDefaultVECameraModule, maybe Krypton/VECamera is not used.");
                } catch (IllegalAccessException e8) {
                    e = e8;
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append("invoke method inst in class: com.lynx.canvas.vecamera.KryptonDefaultVECameraModule failed ");
                    sb10.append(e.getMessage());
                    KryptonLLog.w("KryptonReflectLoader", StringBuilderCache.release(sb10));
                } catch (NoSuchMethodException e9) {
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append("find module inst method not found in class: com.lynx.canvas.vecamera.KryptonDefaultVECameraModule");
                    sb11.append(e9.getMessage());
                    KryptonLLog.w("KryptonReflectLoader", StringBuilderCache.release(sb11));
                } catch (InvocationTargetException e10) {
                    e = e10;
                    StringBuilder sb102 = StringBuilderCache.get();
                    sb102.append("invoke method inst in class: com.lynx.canvas.vecamera.KryptonDefaultVECameraModule failed ");
                    sb102.append(e.getMessage());
                    KryptonLLog.w("KryptonReflectLoader", StringBuilderCache.release(sb102));
                }
                if (c1792140wczLIZIZ.LJIIJ != null) {
                    z = false;
                }
                c1792140wczLIZIZ.LJIIJJI = z;
            }
            t2 = c1792140wczLIZIZ.LJIIJ;
        }
        if (t2 != null) {
            if (!this.LIZLLL) {
                if (cls != null) {
                    if (!cls.isAssignableFrom(t2.getClass())) {
                        KryptonLLog.w("KryptonApp", "module class type error");
                    } else {
                        StringBuilder sb12 = StringBuilderCache.get();
                        sb12.append("register module: ");
                        sb12.append(cls.getName());
                        KryptonLLog.i("KryptonApp", StringBuilderCache.release(sb12));
                        ((ConcurrentHashMap) this.LJI).put(cls, t2);
                        if (this.LJIIIZ != null && this.LJIIIIZZ != 0) {
                            Looper looperMyLooper = Looper.myLooper();
                            if (looperMyLooper != null && looperMyLooper.equals(this.LJIIIZ.getLooper())) {
                                if (!this.LIZLLL) {
                                    KryptonLLog.i("KryptonApp", "run onBootstrap on register module after KryptonApp's bootstrap");
                                    t2.onBootstrap(this);
                                }
                            } else {
                                this.LJIIIZ.post(new Runnable() { // from class: X.0wd6
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        KryptonApp kryptonApp = this.b;
                                        KryptonModule kryptonModule = t2;
                                        if (!kryptonApp.LIZLLL) {
                                            KryptonLLog.i("KryptonApp", "run onBootstrap on register module after KryptonApp's bootstrap");
                                            kryptonModule.onBootstrap(kryptonApp);
                                        }
                                    }
                                });
                            }
                        }
                    }
                } else {
                    throw new IllegalArgumentException("do not support unregister module or register null module");
                }
            }
            StringBuilder sb13 = StringBuilderCache.get();
            sb13.append("get default instance for module ");
            sb13.append(cls.getName());
            sb13.append(" success, auto registered.");
            KryptonLLog.i("KryptonApp", StringBuilderCache.release(sb13));
            return t2;
        }
        StringBuilder sb14 = StringBuilderCache.get();
        sb14.append("get module ");
        sb14.append(cls.getName());
        sb14.append(" failed");
        KryptonLLog.w("KryptonApp", StringBuilderCache.release(sb14));
        return t2;
    }

    public final void LJ(Class cls, final KryptonService kryptonService) {
        ((ConcurrentHashMap) this.LJ).put(cls, kryptonService);
        if (this.LJIIIZ != null && this.LJIIIIZZ != 0) {
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper != null && looperMyLooper.equals(this.LJIIIZ.getLooper())) {
                if (!this.LIZLLL) {
                    KryptonLLog.i("KryptonApp", "run onBootstrap on register service after KryptonApp's bootstrap");
                    kryptonService.onBootstrap(this);
                    return;
                }
                return;
            }
            this.LJIIIZ.post(new Runnable() { // from class: X.0wd5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    KryptonApp kryptonApp = this.b;
                    KryptonService kryptonService2 = kryptonService;
                    if (!kryptonApp.LIZLLL) {
                        KryptonLLog.i("KryptonApp", "run onBootstrap on register service after KryptonApp's bootstrap");
                        kryptonService2.onBootstrap(kryptonApp);
                    }
                }
            });
        }
    }

    public KryptonApp(KryptonFeatureFlag kryptonFeatureFlag, Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("construct with ");
        sb.append(kryptonFeatureFlag);
        KryptonLLog.i("KryptonApp", StringBuilderCache.release(sb));
        this.LIZ = kryptonFeatureFlag;
        this.LIZIZ = context;
        new CanvasPermissionManager();
        long jNativeCreateInstance = nativeCreateInstance(kryptonFeatureFlag, new CanvasResourceLoader(this), new KryptonVSyncMonitor(this));
        this.LIZJ = jNativeCreateInstance;
        if (jNativeCreateInstance != 0) {
            nativeSetDevicePixelRatio(jNativeCreateInstance, context.getResources().getDisplayMetrics().density);
        } else {
            KryptonLLog.e("KryptonApp", "construct error! nativeCreateInstance result null");
        }
    }

    public <T extends KryptonService> void registerService(Class cls, T t2) {
        if (this.LIZLLL) {
            return;
        }
        if (t2 != null && cls != null) {
            if (cls.isAssignableFrom(t2.getClass())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("register ");
                sb.append(cls.getName());
                KryptonLLog.i("KryptonApp", StringBuilderCache.release(sb));
                ((ConcurrentHashMap) this.LJFF).remove(cls);
                LJ(cls, t2);
                return;
            }
            if (AbstractC1783300wOj.class.isAssignableFrom(t2.getClass())) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("register ");
                sb2.append(cls.getName());
                sb2.append(" lazy loader");
                KryptonLLog.i("KryptonApp", StringBuilderCache.release(sb2));
                ((ConcurrentHashMap) this.LJ).remove(cls);
                ((ConcurrentHashMap) this.LJFF).put(cls, t2);
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("register ");
            sb3.append(cls.getName());
            sb3.append(" failed: service class type error");
            KryptonLLog.e("KryptonApp", StringBuilderCache.release(sb3));
            return;
        }
        KryptonLLog.e("KryptonApp", "register service failed: empty interface class or service");
    }
}
