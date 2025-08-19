package com.ss.android.vesdk.runtime;

import X.C1101260eef;
import X.C1761660vpp;
import X.C1763890vtQ;
import X.C1763920vtT;
import X.C1763970vtY;
import X.C1765120vvP;
import X.C1765520vw3;
import X.C1765580vw9;
import X.C1765600vwB;
import X.C1765650vwG;
import X.InterfaceC1756790vhy;
import X.InterfaceC1757400vix;
import X.InterfaceC1757450vj2;
import X.InterfaceC1765590vwA;
import X.InterfaceC1765640vwF;
import android.content.Context;
import android.content.res.AssetManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bef.effectsdk.AssetResourceFinder;
import com.bef.effectsdk.EffectApplicationInfo;
import com.bef.effectsdk.EffectSDKUtils;
import com.bef.effectsdk.FileResourceFinder;
import com.bef.effectsdk.ResourceFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.common.IESAppLogger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.editorInfo.TEEditorInfoInvoker;
import com.ss.android.ttve.monitor.ApplogUtilsInvoker;
import com.ss.android.ttve.monitor.IMonitor;
import com.ss.android.ttve.monitor.RuntimeInfoUtils;
import com.ss.android.ttve.nativePort.TENativeLibsLoader;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.vesdk.VEConfigCenter;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.VEVersionUtil;
import com.ss.android.vesdk.runtime.persistence.VESP;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class VERuntime {
    public C1765600vwB mAB;
    public InterfaceC1765590vwA mApplogListener;
    public Context mContext;
    public boolean mEnableAudioCapture;
    public boolean mEnableGLES3;
    public boolean mEnableRefactorRecorder;
    public boolean mEnableTransitionKeyframe;
    public C1761660vpp mEnv;
    public InterfaceC1757450vj2 mExceptionMonitorListener;
    public boolean mIsInited;
    public VESize mMaxRenderSize;
    public IMonitor mMoniter;
    public C1101260eef mResManager;
    public VESP mSP;
    public int mTransitionFrameCount;
    public int mTransitionKeyFrameMode;
    public int mTransitionKeyFrameVersion;
    public boolean mUseAssetManager;
    public boolean mUseResourceFinder;
    public WeakReference<VEListener.VEApplogListener> mVEApplogListener;
    public InterfaceC1757400vix mVEExceptionMonitorListener;
    public WeakReference<InterfaceC1756790vhy> mVEMonitorListener;

    public static native void nativeClearAllFreeMemoryCache(int i);

    public static native void nativeEnableAudioSDKApiV2(boolean z);

    public static native void nativeEnableCrossPlatGLBaseFBO(boolean z);

    public static native void nativeEnableEditorHdr2Sdr(boolean z);

    private native void nativeEnableHDByteVC1HWDecoder(boolean z, int i);

    private native void nativeEnableHDH264HWDecoder(boolean z, int i);

    private native void nativeEnableHDMpeg24VP89HWDecoder(boolean z);

    private native void nativeEnableHighFpsByteVC1HWDecoder(boolean z, int i, int i2);

    private native void nativeEnableHighFpsH264HWDecoder(boolean z, int i, int i2);

    public static native void nativeEnableImport10BitByteVC1Video(boolean z);

    public static native void nativeEnableRenderLib(boolean z);

    public static native void nativeEnableRenderLibFBOOpt(boolean z);

    private native void nativeEnableTTByteVC1Decoder(boolean z);

    public static native void nativeEnableTitanReleaseGPUResource(boolean z);

    public static native void nativeEnableTransitionKeyFrame(boolean z);

    private native long nativeGetNativeContext();

    public static native double nativeGetVirtualMemInfo();

    public static native boolean nativeIsArm64();

    public static native void nativeSetNativeLibraryDir(String str);

    public static native void nativeSetPageModeByteVC1CodecConfig(int i, int i2, int i3);

    public static native void nativeSetPageModeH264CodecConfig(int i, int i2, int i3);

    public static native void nativeSetTransitionFrameCount(int i);

    public static native void nativeSetTransitionKeyFrameMode(int i);

    public static native void nativeSetTransitionKeyFrameVersion(int i);

    public void enableNewRecorder(boolean z) {
    }

    public boolean isEnableNewRecorder() {
        return true;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class VERuntimeSingleton {
        public static final /* synthetic */ VERuntimeSingleton[] $VALUES;
        public static final VERuntimeSingleton INSTANCE;
        public VERuntime veRuntime = new VERuntime();

        public VERuntime getInstance() {
            return this.veRuntime;
        }

        static {
            VERuntimeSingleton vERuntimeSingleton = new VERuntimeSingleton();
            INSTANCE = vERuntimeSingleton;
            $VALUES = new VERuntimeSingleton[]{vERuntimeSingleton};
        }

        public static VERuntimeSingleton[] values() {
            return (VERuntimeSingleton[]) $VALUES.clone();
        }

        public static VERuntimeSingleton valueOf(String str) {
            return (VERuntimeSingleton) Enum.valueOf(VERuntimeSingleton.class, str);
        }
    }

    public Context getContext() {
        return this.mContext;
    }

    public C1761660vpp getEnv() {
        return this.mEnv;
    }

    public VESize getMaxRenderSize() {
        return this.mMaxRenderSize;
    }

    public C1101260eef getResManager() {
        return this.mResManager;
    }

    public int getTransitionFrameCount() {
        return this.mTransitionFrameCount;
    }

    public int getTransitionKeyFrameMode() {
        return this.mTransitionKeyFrameMode;
    }

    public int getTransitionKeyFrameVersion() {
        return this.mTransitionKeyFrameVersion;
    }

    public boolean isEnableRefactorRecorder() {
        return this.mEnableRefactorRecorder;
    }

    public boolean isGLES3Enabled() {
        return this.mEnableGLES3;
    }

    public boolean isTransitionKeyFrameEnable() {
        return this.mEnableTransitionKeyframe;
    }

    public boolean isUseAssetManager() {
        return this.mUseAssetManager;
    }

    public static VERuntime getInstance() {
        return VERuntimeSingleton.INSTANCE.getInstance();
    }

    public static double getVirtualMemInfo() {
        return nativeGetVirtualMemInfo();
    }

    public static boolean isArm64() {
        return nativeIsArm64();
    }

    public long getNativeContext() {
        return nativeGetNativeContext();
    }

    public C1765600vwB getAB() {
        if (this.mAB == null) {
            this.mAB = new C1765600vwB();
        }
        return this.mAB;
    }

    public void sensorReport() {
        ThreadMethodProxy.start(new TransmitThread() { // from class: X.0vlH
            public CallbackRunnable _d_p;

            @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
            public final void run() {
                try {
                    StackCarrier.replay((IContextGetter) this);
                    LIZLLL();
                } finally {
                    StackCarrier.restore((IContextGetter) this);
                }
            }

            public final void LIZLLL() {
                try {
                    if (!((Boolean) VESP.LIZIZ().LIZ("sensor_reported", Boolean.FALSE)).booleanValue()) {
                        C1763960vtX.LJ(this.u.mContext);
                        VESP.LIZIZ().LIZLLL(Boolean.TRUE, "sensor_reported", false);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ve.ru.VERuntime$4", "com_ss_android_vesdk_runtime_VERuntime$4_fork_by_async_run", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    private void initConfig() {
        Context context = this.mContext;
        if (context != null) {
            nativeSetNativeLibraryDir(context.getApplicationInfo().nativeLibraryDir);
        }
        ThreadMethodProxy.start(new TransmitThread() { // from class: X.0vlG
            public CallbackRunnable _d_p;

            @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
            public final void run() {
                try {
                    StackCarrier.replay((IContextGetter) this);
                    LIZLLL();
                } finally {
                    StackCarrier.restore((IContextGetter) this);
                }
            }

            public final void LIZLLL() throws JSONException {
                try {
                    Context context2 = this.u.mContext;
                    if (!RuntimeInfoUtils.LIZ) {
                        synchronized (RuntimeInfoUtils.class) {
                            if (!RuntimeInfoUtils.LIZ) {
                                RuntimeInfoUtils.LIZ(context2.getApplicationContext());
                                RuntimeInfoUtils.LIZ = true;
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ve.ru.VERuntime$5", "com_ss_android_vesdk_runtime_VERuntime$5_fork_by_async_run", "java/lang/Exception", ProfileManager.VERSION);
                }
                C1755910vgY c1755910vgY = new C1755910vgY();
                c1755910vgY.LIZJ("iesve_vesdk_init_finish_result", "success");
                c1755910vgY.LIZJ("iesve_vesdk_init_finish_reason", "null");
                C1763960vtX.LIZJ("iesve_vesdk_init_finish", 1, c1755910vgY);
            }
        });
    }

    public AssetManager getAssetManager() {
        if (!this.mUseAssetManager) {
            C1765120vvP.LIZJ("VERuntime", "disable use AssetManager!");
        }
        Context context = this.mContext;
        if (context == null) {
            C1765120vvP.LIZJ("VERuntime", "context is null!");
            return null;
        }
        return context.getAssets();
    }

    public boolean isEnableAudioCapture() {
        if (!this.mEnableAudioCapture && !((Boolean) VEConfigCenter.getInstance().getValue("ve_enable_lv_audio_graph_refactor").getValue()).booleanValue()) {
            return false;
        }
        return true;
    }

    public VERuntime() {
        this.mTransitionKeyFrameVersion = -1;
        this.mTransitionFrameCount = 1;
        this.mMaxRenderSize = new VESize(0, 0);
        this.mIsInited = false;
        this.mMoniter = new IMonitor() { // from class: X.0vtO
            @Override // com.ss.android.ttve.monitor.IMonitor
            public final void monitorLog(String str, JSONObject jSONObject) {
                WeakReference<InterfaceC1756790vhy> weakReference = this.LIZ.mVEMonitorListener;
                if (weakReference != null && weakReference.get() != null) {
                    this.LIZ.mVEMonitorListener.get().monitorLog(str, jSONObject);
                }
            }
        };
        this.mApplogListener = new C1765580vw9(this);
        this.mExceptionMonitorListener = new InterfaceC1757450vj2() { // from class: X.0viz
            @Override // X.InterfaceC1757450vj2
            public final void onException(Throwable th) {
                InterfaceC1757400vix interfaceC1757400vix = this.LIZ.mVEExceptionMonitorListener;
                if (interfaceC1757400vix != null) {
                    interfaceC1757400vix.onException(th);
                }
            }
        };
    }

    public int needUpdateEffectModelFiles() {
        C1761660vpp c1761660vpp = this.mEnv;
        if (c1761660vpp == null || TextUtils.isEmpty(c1761660vpp.LIZ)) {
            return -108;
        }
        if (this.mUseResourceFinder) {
            C1765120vvP.LJIIIIZZ("VERuntime", "Use resource finder. Do not need update effect model files!");
            return -1;
        }
        if (this.mUseAssetManager) {
            C1765120vvP.LJIIIIZZ("VERuntime", "Enable assetManager. Do not need update effect model files!");
            return -1;
        }
        if (EffectSDKUtils.needUpdate(this.mContext, this.mEnv.LIZ())) {
            return 0;
        }
        VEEffectConfig.configEffect(this.mEnv.LIZ(), "nexus");
        return -1;
    }

    public int updateEffectModelFiles() {
        C1761660vpp c1761660vpp = this.mEnv;
        if (c1761660vpp == null || TextUtils.isEmpty(c1761660vpp.LIZ)) {
            return -108;
        }
        File file = new File(this.mEnv.LIZ, "models");
        if (!file.exists()) {
            file.mkdirs();
        }
        try {
            String absolutePath = file.getAbsolutePath();
            EffectSDKUtils.flushAlgorithmModelFiles(this.mContext, absolutePath);
            C1761660vpp c1761660vpp2 = this.mEnv;
            c1761660vpp2.LIZIZ = absolutePath;
            VESP.LIZIZ().LIZLLL(c1761660vpp2.LIZIZ, "vesdk_models_dir_sp_key", true);
            setEffectResourceFinder(new FileResourceFinder(absolutePath));
            return 0;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ve.ru.VERuntime", "updateEffectModelFiles", "java/lang/Throwable", ProfileManager.VERSION);
            return -1;
        }
    }

    public static void clearAllFreeMemoryCache(int i) {
        nativeClearAllFreeMemoryCache(i);
    }

    public static void enableAudioSDKApiV2(boolean z) {
        nativeEnableAudioSDKApiV2(z);
    }

    public static void enableCrossPlatGLBaseFBO(boolean z) {
        nativeEnableCrossPlatGLBaseFBO(z);
    }

    public static void enableEffectAudioManagerCallback(boolean z) {
        VEEffectConfig.enableEffectAudioManagerCallback(z);
    }

    public static void enableMakeupSegmentation(boolean z) {
        VEEffectConfig.enableMakeupSegmentation(z);
    }

    public static void enableRenderLib(boolean z) {
        nativeEnableRenderLib(z);
    }

    public static void enableRenderLibFBOOpt(boolean z) {
        nativeEnableRenderLibFBOOpt(z);
    }

    private void setContextToEffect(Context context) {
        EffectApplicationInfo.setAppContext(context);
    }

    public void enableAudioCapture(boolean z) {
        this.mEnableAudioCapture = z;
    }

    public void enableEffectRT(boolean z) {
        VEEffectConfig.enableEffectRT(z);
    }

    public void enableGLES3(boolean z) {
        this.mEnableGLES3 = z;
    }

    public void enableRefactorRecorder(boolean z) {
        this.mEnableRefactorRecorder = z;
    }

    public void setAB(C1765600vwB c1765600vwB) {
        this.mAB = c1765600vwB;
    }

    public void setEnv(C1761660vpp c1761660vpp) {
        this.mEnv = c1761660vpp;
    }

    public void setUseNewEffectAlgorithmApi(boolean z) {
        VEEffectConfig.setUseNewEffectAlgorithmApi(z);
    }

    public boolean setABbUseBuildinAmazing(boolean z) {
        VEEffectConfig.setABbUseBuildinAmazing(z);
        return true;
    }

    public boolean setCommonResourceFinder(InterfaceC1765640vwF interfaceC1765640vwF) {
        VEEffectConfig.setCommonResourceFinder(interfaceC1765640vwF);
        return true;
    }

    public boolean setEffectAmazingShareDir(String str) {
        VEEffectConfig.setShareDir(str);
        return true;
    }

    public boolean setEffectJsonConfig(String str) {
        VEEffectConfig.setEffectJsonConfig(str);
        return true;
    }

    public boolean setEffectLogLevel(int i) {
        VEEffectConfig.setEffectLogLevel(i);
        return true;
    }

    public boolean setEffectMaxMemoryCache(int i) {
        VEEffectConfig.setEffectMaxMemoryCache(i);
        return true;
    }

    public void registerExceptionMonitor(InterfaceC1757400vix interfaceC1757400vix) {
        WeakReference<InterfaceC1757450vj2> weakReference;
        this.mVEExceptionMonitorListener = interfaceC1757400vix;
        InterfaceC1757450vj2 interfaceC1757450vj2 = this.mExceptionMonitorListener;
        if (interfaceC1757450vj2 == null) {
            weakReference = null;
        } else {
            weakReference = new WeakReference<>(interfaceC1757450vj2);
        }
        C1763890vtQ.LIZ = weakReference;
    }

    public int setEffectAsynAPI(boolean z) {
        if (this.mEnv == null) {
            return -108;
        }
        VEEffectConfig.setEffectAsynAPI(z);
        return 0;
    }

    public int setEffectForceDetectFace(boolean z) {
        if (this.mEnv == null) {
            return -108;
        }
        VEEffectConfig.setEffectForceDetectFace(z);
        return 0;
    }

    public int setEffectSyncTimeDomain(boolean z) {
        if (this.mEnv == null) {
            return -108;
        }
        VEEffectConfig.setEffectSyncTimeDomain(z);
        return 0;
    }

    public int setEnableStickerAmazing(boolean z) {
        if (this.mEnv == null) {
            return -108;
        }
        VEEffectConfig.setEnableStickerAmazing(z);
        return 0;
    }

    public int setEnableStickerReleaseTexture(boolean z) {
        if (this.mEnv == null) {
            return -108;
        }
        VEEffectConfig.setEnableStickerReleaseTexture(z);
        return 0;
    }

    public int enableByteVC1Decoder(boolean z) {
        if (!this.mIsInited) {
            C1765120vvP.LIZJ("VERuntime", "runtime not init");
            return -108;
        }
        nativeEnableTTByteVC1Decoder(z);
        return 0;
    }

    public int enableEditorHdr2Sdr(boolean z) {
        if (!this.mIsInited) {
            C1765120vvP.LIZJ("VERuntime", "runtime not init");
            return -108;
        }
        nativeEnableEditorHdr2Sdr(z);
        return 0;
    }

    public int enableHDMpeg24VP89HWDecoder(boolean z) {
        if (!this.mIsInited) {
            C1765120vvP.LIZJ("VERuntime", "runtime not init");
            return -108;
        }
        nativeEnableHDMpeg24VP89HWDecoder(z);
        return 0;
    }

    public int enableImport10BitByteVC1Video(boolean z) {
        if (!this.mIsInited) {
            C1765120vvP.LIZJ("VERuntime", "runtime not init");
            return -108;
        }
        nativeEnableImport10BitByteVC1Video(z);
        return 0;
    }

    public int enableTransitionKeyframe(boolean z) {
        if (!this.mIsInited) {
            C1765120vvP.LIZJ("VERuntime", "runtime not init");
            return -108;
        }
        nativeEnableTransitionKeyFrame(z);
        this.mEnableTransitionKeyframe = z;
        return 0;
    }

    public void registerApplog(VEListener.VEApplogListener vEApplogListener) {
        this.mVEApplogListener = new WeakReference<>(vEApplogListener);
        final InterfaceC1765590vwA interfaceC1765590vwA = this.mApplogListener;
        synchronized (C1765520vw3.class) {
            IESAppLogger.sharedInstance().setAppLogCallback("", new IESAppLogger.IESAppLoggerCallback() { // from class: X.0vw5
                @Override // com.bytedance.ies.common.IESAppLogger.IESAppLoggerCallback
                public final void onInternalEventV3(String str, JSONObject jSONObject, String str2) {
                    InterfaceC1765590vwA interfaceC1765590vwA2 = interfaceC1765590vwA;
                    if (interfaceC1765590vwA2 != null) {
                        C1765580vw9 c1765580vw9 = (C1765580vw9) interfaceC1765590vwA2;
                        WeakReference<VEListener.VEApplogListener> weakReference = c1765580vw9.LIZ.mVEApplogListener;
                        if (weakReference != null && weakReference.get() != null) {
                            c1765580vw9.LIZ.mVEApplogListener.get().LIZ();
                        }
                    }
                }
            }, false);
        }
    }

    public void registerMonitor(InterfaceC1756790vhy interfaceC1756790vhy) {
        this.mVEMonitorListener = new WeakReference<>(interfaceC1756790vhy);
        IMonitor iMonitor = this.mMoniter;
        if (!C1763970vtY.LIZJ) {
            C1763970vtY.LIZ = new WeakReference<>(iMonitor);
        }
    }

    public boolean setEffectResourceFinder(ResourceFinder resourceFinder) {
        VEEffectConfig.setResourceFinder(resourceFinder);
        this.mUseAssetManager = false;
        this.mUseResourceFinder = true;
        VEEffectConfig.configEffect("", "nexus");
        return true;
    }

    public int setTransitionFrameCount(int i) {
        if (!this.mIsInited) {
            C1765120vvP.LIZJ("VERuntime", "runtime not init");
            return -108;
        }
        nativeSetTransitionFrameCount(i);
        this.mTransitionFrameCount = i;
        return 0;
    }

    public int setTransitionKeyFrameMode(int i) {
        if (!this.mIsInited) {
            C1765120vvP.LIZJ("VERuntime", "runtime not init");
            return -108;
        }
        nativeSetTransitionKeyFrameMode(i);
        this.mTransitionKeyFrameMode = i;
        return 0;
    }

    public int setTransitionKeyFrameVersion(int i) {
        if (!this.mIsInited) {
            C1765120vvP.LIZJ("VERuntime", "runtime not init");
            return -108;
        }
        nativeSetTransitionKeyFrameVersion(i);
        this.mTransitionKeyFrameVersion = i;
        return 0;
    }

    public boolean setAssetManagerEnable(boolean z) {
        this.mUseAssetManager = z;
        if (z) {
            Context context = this.mContext;
            if (context != null) {
                setEffectResourceFinder(new AssetResourceFinder(context.getAssets(), ""));
                return true;
            }
            C1765120vvP.LIZ("VERuntime", "mContext is null!!! need init");
            return false;
        }
        return true;
    }

    public void enableAlgoParamIsForce(boolean z, boolean z2) {
        VEEffectConfig.enableAlgoParamIsForce(z, z2);
    }

    public void setMaxRenderSize(int i, int i2) {
        VESize vESize = this.mMaxRenderSize;
        vESize.width = i;
        vESize.height = i2;
    }

    public int setPageModeCodecConfig(C1765650vwG c1765650vwG, C1765650vwG c1765650vwG2) {
        if (!this.mIsInited) {
            C1765120vvP.LIZJ("VERuntime", "runtime not init");
            return -108;
        }
        return 0;
    }

    public int enableHDByteVC1HWDecoder(boolean z, int i) {
        if (!this.mIsInited) {
            C1765120vvP.LIZJ("VERuntime", "runtime not init");
            return -108;
        }
        if (i <= 720) {
            i = 730;
        }
        nativeEnableHDByteVC1HWDecoder(z, i);
        return 0;
    }

    public int enableHDH264HWDecoder(boolean z, int i) {
        if (!this.mIsInited) {
            C1765120vvP.LIZJ("VERuntime", "runtime not init");
            return -108;
        }
        if (i <= 320) {
            i = 330;
        }
        nativeEnableHDH264HWDecoder(z, i);
        return 0;
    }

    public void init(Context context, String str) {
        if (this.mIsInited) {
            return;
        }
        this.mIsInited = true;
        this.mContext = context;
        VEEffectConfig.setCacheDir(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context).getAbsolutePath());
        TENativeLibsLoader.setContext(context);
        C1761660vpp c1761660vpp = new C1761660vpp();
        this.mEnv = c1761660vpp;
        c1761660vpp.LIZ = str;
        this.mAB = new C1765600vwB();
        this.mResManager = new C1101260eef(getInstance().getEnv().LIZ);
        VESP vespLIZIZ = VESP.LIZIZ();
        this.mSP = vespLIZIZ;
        vespLIZIZ.LIZJ(context);
        C1763970vtY.LIZIZ(this.mContext, (String) this.mSP.LIZ("KEY_DEVICEID", ""));
        ApplogUtilsInvoker.nativeInit(VEVersionUtil.getVESDKVersion());
        TEEditorInfoInvoker.nativeInit();
        C1763920vtT.LIZIZ = new ConcurrentHashMap<>();
        initConfig();
        setContextToEffect(context);
    }

    public void init(Context context, C1761660vpp c1761660vpp) {
        if (this.mIsInited) {
            return;
        }
        this.mContext = context;
        VEEffectConfig.setCacheDir(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context).getAbsolutePath());
        this.mEnv = c1761660vpp;
        this.mAB = new C1765600vwB();
        TENativeLibsLoader.setContext(context);
        this.mResManager = new C1101260eef(getInstance().getEnv().LIZ);
        VESP vespLIZIZ = VESP.LIZIZ();
        this.mSP = vespLIZIZ;
        vespLIZIZ.LIZJ(context);
        C1763970vtY.LIZIZ(this.mContext, (String) this.mSP.LIZ("KEY_DEVICEID", ""));
        TEEditorInfoInvoker.nativeInit();
        C1763920vtT.LIZIZ = new ConcurrentHashMap<>();
        initConfig();
    }

    public int enableHighFpsByteVC1HWDecoder(boolean z, int i, int i2) {
        if (!this.mIsInited) {
            C1765120vvP.LIZJ("VERuntime", "runtime not init");
            return -108;
        }
        nativeEnableHighFpsByteVC1HWDecoder(z, i, i2);
        return 0;
    }

    public int enableHighFpsH264HWDecoder(boolean z, int i, int i2) {
        if (!this.mIsInited) {
            C1765120vvP.LIZJ("VERuntime", "runtime not init");
            return -108;
        }
        nativeEnableHighFpsH264HWDecoder(z, i, i2);
        return 0;
    }
}
