package com.ss.android.ttvecamera;

import X.AbstractC1768330w0a;
import X.C1762800vrf;
import X.C1763250vsO;
import X.C1766340vxN;
import X.C1766350vxO;
import X.C1767280vyt;
import X.C1767290vyu;
import X.C1767390vz4;
import X.C1767420vz7;
import X.C1767520vzH;
import X.C1767700vzZ;
import X.C1767720vzb;
import X.C1767810vzk;
import X.C1768110w0E;
import X.C1768190w0M;
import X.C1768300w0X;
import X.C1768800w1L;
import X.C632030Oju;
import X.InterfaceC1766280vxH;
import X.InterfaceC1766290vxI;
import X.InterfaceC1766640vxr;
import X.InterfaceC1767430vz8;
import X.InterfaceC1767440vz9;
import X.InterfaceC1767450vzA;
import X.InterfaceC1767460vzB;
import X.InterfaceC1767470vzC;
import X.InterfaceC1767480vzD;
import X.InterfaceC1767560vzL;
import X.InterfaceC1767730vzc;
import X.InterfaceC1768100w0D;
import X.InterfaceC1768130w0G;
import X.InterfaceC1768150w0I;
import X.InterfaceC1768160w0J;
import X.InterfaceC1768170w0K;
import X.InterfaceC1768180w0L;
import X.InterfaceC1768430w0k;
import X.InterfaceC1768760w1H;
import X.InterfaceC1768770w1I;
import X.InterfaceC628420Oe5;
import X.InterfaceC629340OfZ;
import X.InterfaceC629560Ofv;
import X.InterfaceC629670Og6;
import X.RunnableC1767740vzd;
import Y.ARunnableS167S0200000_35;
import Y.ARunnableS371S0100000_35;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.ss.com.vboost.CapabilityScheduler;
import android.util.Printer;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttvecamera.TECameraServer;
import com.ss.android.ttvecamera.TECameraSettings;
import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.ttvecamera.cameraalgorithm.TECameraAlgorithmParam;
import com.ss.android.ttvecamera.provider.TECameraProviderManager;
import com.ss.android.ttvecamera.systemresmanager.TESystemResManager;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.vesdk.VEConfigCenter;
import com.ss.android.vesdk.VESize;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class TECameraServer {
    public static final /* synthetic */ TECameraServer[] $VALUES;
    public static final TECameraServer INSTANCE;
    public Cert cachedClosePrivacyCert;
    public Cert cachedOpenPrivacyCert;
    public final InterfaceC1768170w0K mBasePreviewSizeCallback;
    public C1767280vyt mCameraClient;
    public int mCameraCloseTaskHandlerId;
    public InterfaceC1768760w1H mCameraEvent;
    public volatile InterfaceC1767730vzc mCameraInstance;
    public TECameraSettings mCameraSettings;
    public Runnable mCheckCloseTask;
    public float mCurrentZoom;
    public boolean mEnableVBoost;
    public boolean mFirstEC;
    public boolean mFirstZoom;
    public InterfaceC629340OfZ mFpsConfigCallback;
    public final InterfaceC1768150w0I mFpsConfigCallbackProxy;
    public Handler mHandler;
    public HandlerThread mHandlerThread;
    public volatile boolean mIsCameraPendingClose;
    public volatile boolean mIsCameraProviderChanged;
    public volatile boolean mIsCameraSwitchState;
    public boolean mIsForegroundVisible;
    public volatile boolean mIsInitialized;
    public int mLastCameraFacing;
    public Handler mMainHandler;
    public boolean mOnBackGround;
    public final InterfaceC1766290vxI mPictureSizeCallBack;
    public InterfaceC1766280vxH mPictureSizeCallback;
    public InterfaceC1767460vzB mSATZoomCallback;
    public TESystemResManager mSystemResManager;
    public int mVBoostTimeoutMS;
    public boolean mbCameraUnitFallbackToCamera2;
    public boolean mbNeedDestroy;
    public InterfaceC1768180w0L satZoomCallback;
    public volatile boolean mHandlerDestroyed = true;
    public InterfaceC1768100w0D mCameraObserver = new C1767390vz4();
    public InterfaceC628420Oe5 mPreviewSizeCallback = null;
    public final Object mStateLock = new Object();
    public volatile int mCurrentCameraState = 0;
    public final Object mLock = new Object();
    public volatile int sClientCount = 0;
    public long mOpenTime = 0;
    public long mBeginTime = 0;
    public int mRetryCnt = -1;
    public boolean mStartPreviewError = false;
    public C1767700vzZ mProviderSettingsBeforeCameraOpen = null;
    public final ConditionVariable mCameraClientCondition = new ConditionVariable(true);
    public final ConcurrentHashMap<String, String> mOpenInfoMap = new ConcurrentHashMap<>();

    public void changeCaptureFormat() {
    }

    public boolean isCameraSwitchState() {
        return this.mIsCameraSwitchState;
    }

    public int getCameraState() {
        return getCameraState(false);
    }

    public synchronized Handler getHandler() {
        return this.mHandler;
    }

    public int startRecording() {
        return this.mCameraInstance.LJIILL();
    }

    public int stopRecording() {
        return this.mCameraInstance.stopRecording();
    }

    static {
        TECameraServer tECameraServer = new TECameraServer();
        INSTANCE = tECameraServer;
        $VALUES = new TECameraServer[]{tECameraServer};
    }

    public static TECameraServer[] values() {
        return (TECameraServer[]) $VALUES.clone();
    }

    public int[] getCameraCaptureSize() {
        if (this.mCameraInstance == null) {
            return null;
        }
        return this.mCameraInstance.LJLIIL();
    }

    public int getFrameInfo() {
        if (this.mCameraInstance != null) {
            return this.mCameraInstance.getFrameRotation();
        }
        return -1;
    }

    public int[] getPreviewFps() {
        if (this.mCameraInstance == null) {
            return null;
        }
        return this.mCameraInstance.getPreviewFps();
    }

    public HashMap<String, Object> getPreviewMetadata() {
        synchronized (this.mStateLock) {
            if (this.mCameraInstance != null) {
                return this.mCameraInstance.LJJLJLI();
            }
            return null;
        }
    }

    public final synchronized void LJ() {
        this.sClientCount++;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("increaseClientCount, sClientCount = ");
        sb.append(this.sClientCount);
        C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb));
    }

    public int[] getFaceDetectData() {
        if (this.mCameraInstance instanceof C1768800w1L) {
            ((C1768800w1L) this.mCameraInstance).LJJJJI.getClass();
            return new int[]{1, 2, 3};
        }
        return new int[0];
    }

    public synchronized int decreaseClientCount() {
        this.sClientCount--;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("decreaseClientCount, sClientCount = ");
        sb.append(this.sClientCount);
        C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb));
        if (this.sClientCount < 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Invalid ClientCount = ");
            sb2.append(this.sClientCount);
            C1766350vxO.LJ("TECameraServer", StringBuilderCache.release(sb2));
            this.sClientCount = 0;
        }
        return this.sClientCount;
    }

    public synchronized int destroy() {
        C1766350vxO.LIZLLL("TECameraServer", "destroy...start");
        this.mIsInitialized = false;
        this.mbNeedDestroy = false;
        Runnable runnable = this.mCheckCloseTask;
        if (runnable != null) {
            QmiHandler.removeCallbacks2(this.mMainHandler, runnable);
        }
        this.mCheckCloseTask = null;
        this.mCameraClient = null;
        this.mPictureSizeCallback = null;
        this.mPreviewSizeCallback = null;
        this.cachedClosePrivacyCert = null;
        this.cachedOpenPrivacyCert = null;
        final InterfaceC1767730vzc interfaceC1767730vzc = this.mCameraInstance;
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: X.0vzu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (interfaceC1767730vzc != null) {
                        C1766350vxO.LIZLLL("TECameraServer", "release cameraInstance resource");
                        interfaceC1767730vzc.LJJIIZI();
                        interfaceC1767730vzc.destroy();
                    }
                }
            });
        }
        this.mCameraInstance = null;
        HandlerThread handlerThread = this.mHandlerThread;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            this.mHandlerThread = null;
            this.mHandlerDestroyed = true;
            this.mHandler = null;
        }
        this.mCameraObserver = C1767390vz4.LIZ();
        C1766350vxO.LIZLLL("TECameraServer", "destroy...end");
        return 0;
    }

    public void handlePreviewingFallback() {
        boolean z;
        if (this.mCameraSettings.b == 1) {
            return;
        }
        synchronized (this.mStateLock) {
            if (this.mCurrentCameraState == 3) {
                if (this.mCameraInstance != null) {
                    this.mCameraInstance.stopCapture();
                    updateCameraState(4);
                    this.mCameraInstance.close(this.cachedOpenPrivacyCert);
                    C1766350vxO.LIZLLL("TECameraServer", "handlePreviewingFallback cameraInstance is null");
                    this.mCameraInstance = null;
                    updateCameraState(0);
                }
                z = true;
            } else {
                z = false;
            }
        }
        if (z) {
            this.mCameraSettings.b = 1;
            this.mCameraEvent.LJI(51, 0, "need recreate surfacetexture", null);
            INSTANCE.open(this.mCameraClient, this.mCameraSettings, this.cachedOpenPrivacyCert);
        }
    }

    public final synchronized void init() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init...start, mIsInitialized = ");
        sb.append(this.mIsInitialized);
        C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb));
        if (this.mIsInitialized) {
            return;
        }
        this.mHandler = LIZLLL();
        this.mHandlerDestroyed = false;
        this.mIsInitialized = true;
        this.mbCameraUnitFallbackToCamera2 = false;
        this.mCurrentZoom = 0.0f;
        this.mOnBackGround = false;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TECameraServer_init_mMainHandler");
        this.mMainHandler = transmitHandler;
        this.mSystemResManager = new TESystemResManager();
        this.mbNeedDestroy = false;
    }

    public boolean isCameraPermitted() {
        boolean z;
        Context context = this.mCameraSettings.a;
        String str = C1766340vxN.LIZ;
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECameraUtils", "isCameraPermissionGranted", "java/lang/Exception", ProfileManager.VERSION);
            C1766350vxO.LIZJ("TECameraUtils", "check camera permission failed!", e);
        }
        if (ContextCompat.checkSelfPermission(context, "android.permission.CAMERA") != 0) {
            z = false;
        } else {
            z = true;
        }
        C1766350vxO.LJ("TECameraUtils", "isCameraPermissionGranted = " + z);
        ConcurrentHashMap<String, String> concurrentHashMap = this.mOpenInfoMap;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CamPerm-");
        sb.append(this.mRetryCnt);
        concurrentHashMap.put(StringBuilderCache.release(sb), String.valueOf(z));
        return z;
    }

    public TECameraServer() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TECameraServer_<init>_mMainHandler");
        this.mMainHandler = transmitHandler;
        this.cachedOpenPrivacyCert = null;
        this.cachedClosePrivacyCert = null;
        this.mOnBackGround = false;
        this.mFirstEC = true;
        this.mFirstZoom = true;
        this.mEnableVBoost = false;
        this.mVBoostTimeoutMS = 0;
        this.mIsForegroundVisible = false;
        this.mbCameraUnitFallbackToCamera2 = false;
        this.mCameraCloseTaskHandlerId = -1;
        this.mIsCameraSwitchState = false;
        this.mLastCameraFacing = 0;
        this.mbNeedDestroy = false;
        this.mCameraEvent = new C1767720vzb(this);
        this.mFpsConfigCallbackProxy = new C1768110w0E(this);
        this.mPictureSizeCallBack = new InterfaceC1766290vxI() { // from class: X.0vxF
            @Override // X.InterfaceC1766290vxI
            public final TEFrameSizei LIZ(List<TEFrameSizei> list, List<TEFrameSizei> list2) {
                InterfaceC1766280vxH interfaceC1766280vxH = this.LIZ.mPictureSizeCallback;
                if (interfaceC1766280vxH == null) {
                    return null;
                }
                C1766270vxG c1766270vxG = (C1766270vxG) interfaceC1766280vxH;
                if (c1766270vxG.LIZ.i == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (TEFrameSizei tEFrameSizei : list) {
                    arrayList.add(new VESize(tEFrameSizei.a, tEFrameSizei.b));
                }
                for (TEFrameSizei tEFrameSizei2 : list2) {
                    arrayList2.add(new VESize(tEFrameSizei2.a, tEFrameSizei2.b));
                }
                VESize vESizeLIZ = c1766270vxG.LIZ.i.LIZ(arrayList, arrayList2);
                if (vESizeLIZ == null) {
                    return null;
                }
                TEFrameSizei tEFrameSizei3 = new TEFrameSizei();
                tEFrameSizei3.a = vESizeLIZ.width;
                tEFrameSizei3.b = vESizeLIZ.height;
                return tEFrameSizei3;
            }
        };
        this.mBasePreviewSizeCallback = new C1767810vzk(this);
        this.satZoomCallback = new InterfaceC1768180w0L() { // from class: X.0w0F
        };
    }

    public final TransmitHandler LIZLLL() {
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper;
        try {
            HandlerThread handlerThread = this.mHandlerThread;
            if (handlerThread != null) {
                handlerThread.quit();
            }
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("TECameraServer");
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            pthreadHandlerThreadV2.getLooper().setMessageLogging(new Printer() { // from class: X.0vzn
                public long LIZ;
                public int LIZIZ;
                public long LIZJ;

                @Override // android.util.Printer
                public final void println(String str) {
                    if (str.startsWith(">>>>> Dispatching to Handler")) {
                        this.LIZ = System.currentTimeMillis();
                        return;
                    }
                    if (!str.startsWith("<<<<< Finished to Handler")) {
                        return;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ;
                    if (jCurrentTimeMillis <= 1000) {
                        return;
                    }
                    int i = this.LIZIZ + 1;
                    this.LIZIZ = i;
                    C1767520vzH.LIZ(i, "te_record_camera_task_time_out_count");
                    if (jCurrentTimeMillis <= this.LIZJ) {
                        return;
                    }
                    this.LIZJ = jCurrentTimeMillis;
                    C1767520vzH.LIZ(jCurrentTimeMillis, "te_record_camera_max_lag_task_cost");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("task: ");
                    sb.append(str);
                    sb.append(", cost: ");
                    sb.append(jCurrentTimeMillis);
                    sb.append("ms");
                    C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb));
                }
            });
            this.mHandlerThread = pthreadHandlerThreadV2;
            TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper(), new Handler.Callback(this) { // from class: X.0vzh
                public final WeakReference<TECameraServer> a;

                @Override // android.os.Handler.Callback
                public final boolean handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        LIZ(message);
                        StackCarrier.restore();
                        return false;
                    } catch (Throwable th) {
                        StackCarrier.restore();
                        throw th;
                    }
                }

                {
                    this.a = new WeakReference<>(this);
                }

                public final void LIZ(Message message) {
                    int i = message.what;
                    Object obj = message.obj;
                    TECameraServer tECameraServer = this.a.get();
                    if (i == 1) {
                        C1766350vxO.LIZ("TECameraServer", "startZoom...");
                        synchronized (tECameraServer.mStateLock) {
                            if (tECameraServer.mCameraInstance != null) {
                                tECameraServer.mCameraInstance.LJIIJ(message.arg1 / 100.0f, (InterfaceC1768770w1I) obj);
                            }
                            if (tECameraServer.mFirstZoom) {
                                tECameraServer.mCameraEvent.LJI(114, 0, "startzoom", tECameraServer.mCameraInstance);
                                tECameraServer.mFirstZoom = false;
                            }
                        }
                    }
                }
            });
            QmiHandler.setName2(transmitHandler, "TECameraServer_createHandler_handler");
            TransmitHandler transmitHandler2 = transmitHandler;
            final int iMax = Math.max(-20, Math.min((int) ((byte) ((VEConfigCenter.getInstance().getValue("veabtest_record_thread_priority", 0) >> 8) & 255)), 19));
            if (iMax != 0) {
                transmitHandler2.post(new Runnable() { // from class: X.0vzs
                    @Override // java.lang.Runnable
                    public final void run() throws SecurityException, IllegalArgumentException {
                        int i = iMax;
                        TECameraServer tECameraServer = TECameraServer.INSTANCE;
                        Process.setThreadPriority(i);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("TECameraServer thread priority:");
                        sb.append(i);
                        C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb));
                    }
                });
            }
            return transmitHandler2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.tec", "chan", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CreateHandler failed!: ");
            sb.append(e.toString());
            C1766350vxO.LIZIZ("TECameraServer", StringBuilderCache.release(sb));
            if (Looper.myLooper() != null) {
                looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = Looper.myLooper();
            } else {
                looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            }
            TransmitHandler transmitHandler3 = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
            QmiHandler.setName2(transmitHandler3, "TECameraServer_createHandler");
            return transmitHandler3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x014e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC1767730vzc LIZJ() {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ttvecamera.TECameraServer.LIZJ():X.0vzc");
    }

    public void appLifeCycleChanged(boolean z) {
        this.mOnBackGround = z;
    }

    public void registerFpsConfigListener(InterfaceC629340OfZ interfaceC629340OfZ) {
        this.mFpsConfigCallback = interfaceC629340OfZ;
    }

    public void registerPreviewSizeListener(InterfaceC628420Oe5 interfaceC628420Oe5) {
        this.mPreviewSizeCallback = interfaceC628420Oe5;
    }

    public void setSATZoomCallback(InterfaceC1767460vzB interfaceC1767460vzB) {
        this.mSATZoomCallback = interfaceC1767460vzB;
    }

    public int close(Cert cert) {
        return close(true, cert);
    }

    public int stop(C1767280vyt c1767280vyt) {
        return stop(c1767280vyt, false);
    }

    public static TECameraServer valueOf(String str) {
        return (TECameraServer) Enum.valueOf(TECameraServer.class, str);
    }

    public long getAvgExpTime(boolean z) {
        if (this.mCameraInstance != null) {
            return this.mCameraInstance.getAvgExpTime(z);
        }
        return 0L;
    }

    public int getCameraState(boolean z) {
        int i;
        if (z) {
            synchronized (this.mStateLock) {
                i = this.mCurrentCameraState;
            }
            return i;
        }
        return this.mCurrentCameraState;
    }

    public int getFlashMode(C1767280vyt c1767280vyt) {
        if (this.mCameraInstance == null) {
            return -1;
        }
        return this.mCameraInstance.i0();
    }

    public void setDeviceRotation(int i) {
        if (this.mCameraInstance != null) {
            this.mCameraInstance.LJFF(i);
        }
    }

    public void addCameraAlgorithm(TECameraAlgorithmParam tECameraAlgorithmParam) {
        if (this.mCameraInstance == null) {
            C1766350vxO.LIZIZ("TECameraServer", "addCameraAlgorithm failed mCameraInstance is null!");
        } else {
            this.mCameraInstance.LJIILJJIL(tECameraAlgorithmParam);
        }
    }

    public C632030Oju getCameraECInfo(C1767280vyt c1767280vyt) {
        if (!LIZIZ(c1767280vyt) || this.mCameraInstance == null) {
            return null;
        }
        return this.mCameraInstance.getCameraECInfo();
    }

    public int[] getPictureSize(C1767280vyt c1767280vyt) {
        if (!LIZIZ(c1767280vyt)) {
            C1766350vxO.LJ("TECameraServer", "getPictureSize fail client is null");
            return null;
        }
        if (this.mCameraInstance == null) {
            C1766350vxO.LJ("TECameraServer", "getPictureSize fail camera is null");
            return null;
        }
        return this.mCameraInstance.LJJLIIIJLJLI();
    }

    public boolean isHDR10BitSupported(C1767280vyt c1767280vyt) {
        InterfaceC1767730vzc interfaceC1767730vzc;
        if (!LIZIZ(c1767280vyt) || (interfaceC1767730vzc = this.mCameraInstance) == null || !interfaceC1767730vzc.LJJIZ()) {
            return false;
        }
        return true;
    }

    public boolean isSupportWhileBalance(C1767280vyt c1767280vyt) {
        boolean z = false;
        if (!LIZIZ(c1767280vyt)) {
            return false;
        }
        synchronized (this.mStateLock) {
            if (this.mCameraInstance != null && this.mCameraInstance.LJJI()) {
                z = true;
            }
        }
        return z;
    }

    public boolean isTorchSupported(C1767280vyt c1767280vyt) {
        InterfaceC1767730vzc interfaceC1767730vzc;
        if (!LIZIZ(c1767280vyt) || (interfaceC1767730vzc = this.mCameraInstance) == null || !interfaceC1767730vzc.LJJLIIIJL()) {
            return false;
        }
        return true;
    }

    public TECameraFrame processAlgorithm(TECameraFrame tECameraFrame) {
        if (this.mCameraInstance == null) {
            C1766350vxO.LIZIZ("TECameraServer", "processAlgorithm failed mCameraInstance is null!");
            return null;
        }
        return this.mCameraInstance.LJIJJ(tECameraFrame);
    }

    public void removeCameraAlgorithm(int i) {
        if (this.mCameraInstance == null) {
            C1766350vxO.LIZIZ("TECameraServer", "removeCameraAlgorithm failed mCameraInstance is null!");
        } else {
            this.mCameraInstance.LJJIIJZLJL(i);
        }
    }

    public void setLensCallback(InterfaceC1766640vxr interfaceC1766640vxr) {
        if (this.mCameraInstance == null) {
            C1766350vxO.LIZIZ("TECameraServer", "setLensCallback failed mCameraInstance is null!");
        } else {
            this.mCameraInstance.LJJJI(interfaceC1766640vxr);
        }
    }

    public void setPreviewFpsRange(TEFrameRateRange tEFrameRateRange) {
        if (this.mCameraSettings != null && this.mCameraInstance != null) {
            TECameraSettings tECameraSettings = this.mCameraSettings;
            tECameraSettings.c = tEFrameRateRange;
            tECameraSettings.Q = 1;
            if (tECameraSettings.H == 1) {
                tECameraSettings.Q = 4;
                tECameraSettings.L0 = false;
            }
            this.mCameraInstance.LJJIIZ();
        }
    }

    public void setPreviewFpsRangeWhenRunning(TEFrameRateRange tEFrameRateRange) {
        if (this.mCameraSettings != null && this.mCameraInstance != null) {
            this.mCameraSettings.c = tEFrameRateRange;
            this.mCameraInstance.LJJZZI(tEFrameRateRange);
        }
    }

    public void updateCameraAlgorithmParam(TECameraAlgorithmParam tECameraAlgorithmParam) {
        if (this.mCameraInstance == null) {
            C1766350vxO.LIZIZ("TECameraServer", "updateCameraAlgorithmParam failed mCameraInstance is null!");
        } else {
            this.mCameraInstance.LJJJJJL(tECameraAlgorithmParam);
        }
    }

    public final boolean LIZIZ(C1767280vyt c1767280vyt) {
        synchronized (this.mLock) {
            C1767280vyt c1767280vyt2 = this.mCameraClient;
            if (c1767280vyt2 != c1767280vyt) {
                if (c1767280vyt2 == null) {
                    C1766350vxO.LJ("TECameraServer", "Internal CameraClient is null. Must call connect first!");
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Invalid CameraClient, need : ");
                    sb.append(this.mCameraClient);
                    C1766350vxO.LJ("TECameraServer", StringBuilderCache.release(sb));
                }
                return false;
            }
            return true;
        }
    }

    public int abortSession(C1767280vyt c1767280vyt) {
        if (!LIZIZ(c1767280vyt)) {
            return -108;
        }
        Handler handler = this.mHandler;
        if (handler == null) {
            C1766350vxO.LIZIZ("TECameraServer", "abortSession, mHandler is null!");
            return -112;
        }
        handler.post(new Runnable() { // from class: X.0w0B
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.mCameraInstance != null) {
                    this.a.mCameraInstance.LJJLJ();
                }
            }
        });
        return 0;
    }

    public int cancelFocus(final C1767280vyt c1767280vyt) {
        if (!LIZIZ(c1767280vyt)) {
            return -108;
        }
        if (Looper.myLooper() != this.mHandler.getLooper()) {
            this.mHandler.post(new Runnable() { // from class: X.0Oe8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.cancelFocus(c1767280vyt);
                }
            });
            return 0;
        }
        C1766350vxO.LIZLLL("TECameraServer", "cancelFocus...");
        synchronized (this.mStateLock) {
            if (this.mCameraInstance != null) {
                this.mCameraInstance.LJIIIIZZ();
            }
        }
        return 0;
    }

    public void collectCameraCapabilities(Runnable runnable) {
        Handler handler = this.mHandler;
        if (handler == null) {
            return;
        }
        if (!this.mHandlerDestroyed && Looper.myLooper() != handler.getLooper()) {
            handler.post(new ARunnableS167S0200000_35(this, runnable, 2));
            return;
        }
        synchronized (this.mStateLock) {
            InterfaceC1767730vzc interfaceC1767730vzc = this.mCameraInstance;
            if (interfaceC1767730vzc != null) {
                interfaceC1767730vzc.LJJJ();
                if (runnable != null) {
                    runnable.run();
                }
            }
        }
    }

    public int enableCaf(final C1767280vyt c1767280vyt) {
        if (!LIZIZ(c1767280vyt)) {
            return -108;
        }
        if (Looper.myLooper() != this.mHandler.getLooper()) {
            this.mHandler.post(new Runnable() { // from class: X.0w07
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.enableCaf(c1767280vyt);
                }
            });
            return 0;
        }
        C1766350vxO.LIZLLL("TECameraServer", "enableCaf...");
        synchronized (this.mStateLock) {
            if (this.mCameraInstance != null) {
                this.mCameraInstance.LJJ();
            }
        }
        return 0;
    }

    public List<TEFrameSizei> getSupportedPictureSizes(C1767280vyt c1767280vyt) {
        if (!LIZIZ(c1767280vyt) || this.mCameraInstance == null) {
            return null;
        }
        try {
            return this.mCameraInstance.LJJIFFI();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.tec", "gsup1pic1siz1", "java/lang/Exception", ProfileManager.VERSION);
            C1766350vxO.LJFF("TECameraServer", "getSupportedPictureSizes, exception occured.", e);
            return null;
        }
    }

    public List<TEFrameSizei> getSupportedPreviewSizes(C1767280vyt c1767280vyt) {
        if (!LIZIZ(c1767280vyt) || this.mCameraInstance == null) {
            return null;
        }
        try {
            return this.mCameraInstance.LJJLL();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.tec", "gsup1pre4siz1", "java/lang/Exception", ProfileManager.VERSION);
            C1766350vxO.LJFF("TECameraServer", "getSupportedPreviewSizes, exception occured.", e);
            return null;
        }
    }

    public boolean isAutoExposureLockSupported(C1767280vyt c1767280vyt) {
        if (!LIZIZ(c1767280vyt)) {
            return false;
        }
        synchronized (this.mStateLock) {
            if ((this.mCurrentCameraState == 3 || this.mCurrentCameraState == 2) && this.mCameraInstance != null) {
                return this.mCameraInstance.LJLI();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Can not get ae lock supported on state : ");
            sb.append(this.mCurrentCameraState);
            C1766350vxO.LJ("TECameraServer", StringBuilderCache.release(sb));
            return false;
        }
    }

    public boolean isAutoFocusLockSupported(C1767280vyt c1767280vyt) {
        if (!LIZIZ(c1767280vyt)) {
            return false;
        }
        synchronized (this.mStateLock) {
            if ((this.mCurrentCameraState == 3 || this.mCurrentCameraState == 2) && this.mCameraInstance != null) {
                return this.mCameraInstance.LJJIJLIJ();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Can not get ae lock supported on state : ");
            sb.append(this.mCurrentCameraState);
            C1766350vxO.LJ("TECameraServer", StringBuilderCache.release(sb));
            return false;
        }
    }

    public boolean isSupportedExposureCompensation(C1767280vyt c1767280vyt) {
        if (!LIZIZ(c1767280vyt)) {
            return false;
        }
        if ((this.mCurrentCameraState == 3 || this.mCurrentCameraState == 2) && this.mCameraInstance != null) {
            return this.mCameraInstance.LIZIZ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Can not set ec on state : ");
        sb.append(this.mCurrentCameraState);
        C1766350vxO.LJ("TECameraServer", StringBuilderCache.release(sb));
        return false;
    }

    public synchronized void needToReleaseSurfaceTexture(boolean z) {
        if (this.mCameraInstance == null) {
            C1766350vxO.LIZIZ("TECameraServer", "can not release SurfaceTexture, cameraInstance is null");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needToReleaseSurfaceTexture, needRelease = ");
        sb.append(z);
        C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb));
        this.mCameraInstance.LJJLIIJ(z);
    }

    public void updateCameraState(int i) {
        if (this.mCurrentCameraState == i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("No need update state: ");
            sb.append(i);
            C1766350vxO.LJ("TECameraServer", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[updateCameraState]: ");
        sb2.append(this.mCurrentCameraState);
        sb2.append(" -> ");
        sb2.append(i);
        C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb2));
        this.mCurrentCameraState = i;
    }

    public void updateSurfaceTexture(SurfaceTexture surfaceTexture) {
        if (this.mCameraInstance != null && this.mCameraInstance.LJIL() != null) {
            C1767700vzZ c1767700vzZ = this.mCameraInstance.LJIL().LIZIZ;
            if (c1767700vzZ != null) {
                c1767700vzZ.LIZLLL = surfaceTexture;
                return;
            }
            return;
        }
        C1766350vxO.LIZIZ("TECameraServer", "updateSurfaceTexture, camInstance or providerManager is null");
    }

    public boolean couldForwardState(int i) {
        if (i == this.mCurrentCameraState) {
            C1766350vxO.LJ("TECameraServer", "No need this");
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2 && i != 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Invalidate camera state = ");
                    sb.append(i);
                    C1766350vxO.LIZIZ("TECameraServer", StringBuilderCache.release(sb));
                    return false;
                }
                if (this.mCurrentCameraState == 1) {
                    return true;
                }
                return false;
            }
            if (this.mCurrentCameraState != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("No need open camera again, state = ");
                sb2.append(this.mCurrentCameraState);
                C1766350vxO.LJ("TECameraServer", StringBuilderCache.release(sb2));
            }
        }
        return true;
    }

    public void downExposureCompensation(final C1767280vyt c1767280vyt) {
        if (!LIZIZ(c1767280vyt)) {
            return;
        }
        if (Looper.myLooper() != this.mHandler.getLooper()) {
            this.mHandler.post(new Runnable() { // from class: X.0vzX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.downExposureCompensation(c1767280vyt);
                }
            });
            return;
        }
        C1766350vxO.LIZLLL("TECameraServer", "downExposureCompensation...");
        synchronized (this.mStateLock) {
            if ((this.mCurrentCameraState == 3 || this.mCurrentCameraState == 2) && this.mCameraInstance != null) {
                if (this.mCameraInstance.getCameraECInfo() == null) {
                    this.mCameraObserver.onError(-112, "downExposureCompensation get ec info failed");
                    return;
                } else {
                    this.mCameraInstance.setExposureCompensation(r0.LIZIZ - 1);
                    return;
                }
            }
            InterfaceC1768100w0D interfaceC1768100w0D = this.mCameraObserver;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Can not set ec on state : ");
            sb.append(this.mCurrentCameraState);
            interfaceC1768100w0D.onError(-105, StringBuilderCache.release(sb));
        }
    }

    public int getExposureCompensation(C1767280vyt c1767280vyt) {
        if (LIZIZ(c1767280vyt)) {
            synchronized (this.mStateLock) {
                if ((this.mCurrentCameraState == 3 || this.mCurrentCameraState == 2) && this.mCameraInstance != null) {
                    return this.mCameraInstance.LJIIIZ();
                }
                InterfaceC1768100w0D interfaceC1768100w0D = this.mCameraObserver;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Can not get ec on state : ");
                sb.append(this.mCurrentCameraState);
                interfaceC1768100w0D.onError(-105, StringBuilderCache.release(sb));
                return -105;
            }
        }
        throw new RuntimeException("Client is not connected!!!");
    }

    public int removeCameraProvider(final C1767280vyt c1767280vyt) {
        if (!LIZIZ(c1767280vyt)) {
            return -108;
        }
        if (Looper.myLooper() != this.mHandler.getLooper()) {
            this.mHandler.post(new Runnable() { // from class: X.0w0A
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.removeCameraProvider(c1767280vyt);
                }
            });
            return 0;
        }
        C1766350vxO.LIZLLL("TECameraServer", "removeCameraProvider");
        synchronized (this.mStateLock) {
            if (this.mCameraInstance != null && this.mCameraInstance.LJIL() != null) {
                this.mCameraInstance.LJIL().LJI();
            }
        }
        return 0;
    }

    public void upExposureCompensation(final C1767280vyt c1767280vyt) {
        if (!LIZIZ(c1767280vyt)) {
            return;
        }
        if (Looper.myLooper() != this.mHandler.getLooper()) {
            this.mHandler.post(new Runnable() { // from class: X.0vzW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.upExposureCompensation(c1767280vyt);
                }
            });
            return;
        }
        C1766350vxO.LIZLLL("TECameraServer", "upExposureCompensation...");
        synchronized (this.mStateLock) {
            if ((this.mCurrentCameraState == 3 || this.mCurrentCameraState == 2) && this.mCameraInstance != null) {
                C632030Oju cameraECInfo = this.mCameraInstance.getCameraECInfo();
                if (cameraECInfo == null) {
                    this.mCameraObserver.onError(-112, "upExposureCompensation get ec info failed");
                    return;
                } else {
                    this.mCameraInstance.setExposureCompensation(cameraECInfo.LIZIZ + 1);
                    return;
                }
            }
            InterfaceC1768100w0D interfaceC1768100w0D = this.mCameraObserver;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Can not set ec on state : ");
            sb.append(this.mCurrentCameraState);
            interfaceC1768100w0D.onError(-105, StringBuilderCache.release(sb));
        }
    }

    public final boolean LJFF(TECameraSettings tECameraSettings) {
        TECameraSettings.ARConfig aRConfig;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shouldReOpenCamera, mCameraSettings = ");
        sb.append(this.mCameraSettings);
        sb.append(", params = ");
        sb.append(tECameraSettings);
        C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb));
        TECameraSettings tECameraSettings2 = this.mCameraSettings;
        if (tECameraSettings2 == null) {
            return false;
        }
        if (tECameraSettings2.b == tECameraSettings.b) {
            TEFrameSizei tEFrameSizei = tECameraSettings2.v;
            int i = tEFrameSizei.a;
            TEFrameSizei tEFrameSizei2 = tECameraSettings.v;
            if (i == tEFrameSizei2.a && tEFrameSizei.b == tEFrameSizei2.b && tECameraSettings2.d == tECameraSettings.d && tECameraSettings2.P == tECameraSettings.P && tECameraSettings2.f8348X == tECameraSettings.f8348X && tECameraSettings2.I == tECameraSettings.I && tECameraSettings2.x == tECameraSettings.x && tECameraSettings2.E == tECameraSettings.E) {
                int i2 = tECameraSettings2.H;
                int i3 = tECameraSettings.H;
                if (i2 == i3 && (i3 != 2 || ((aRConfig = tECameraSettings2.V3) != null && aRConfig.LIZ.ordinal() == tECameraSettings.V3.LIZ.ordinal() && this.mCameraSettings.V3.LIZIZ.ordinal() == tECameraSettings.V3.LIZIZ.ordinal() && this.mCameraSettings.V3.LIZJ.ordinal() == tECameraSettings.V3.LIZJ.ordinal() && this.mCameraSettings.V3.LIZLLL.ordinal() == tECameraSettings.V3.LIZLLL.ordinal() && this.mCameraSettings.V3.LJ.ordinal() == tECameraSettings.V3.LJ.ordinal() && this.mCameraSettings.V3.LJFF.ordinal() == tECameraSettings.V3.LJFF.ordinal()))) {
                    TECameraSettings tECameraSettings3 = this.mCameraSettings;
                    if (tECameraSettings3.h == tECameraSettings.h && (tECameraSettings3.C3 == tECameraSettings.C3 || !tECameraSettings.G3)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public int realCloseCamera(Cert cert) {
        boolean z;
        int iClose;
        synchronized (this.mStateLock) {
            TECameraSettings tECameraSettings = this.mCameraSettings;
            if (tECameraSettings != null && tECameraSettings.T1) {
                z = true;
            } else {
                z = false;
            }
            InterfaceC1767730vzc interfaceC1767730vzc = this.mCameraInstance;
            if (this.mCurrentCameraState == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("realCloseCamera, no need to close camera, state: ");
                sb.append(this.mCurrentCameraState);
                C1766350vxO.LJ("TECameraServer", StringBuilderCache.release(sb));
                this.mCameraInstance = null;
                iClose = -423;
            } else {
                updateCameraState(4);
                if (interfaceC1767730vzc != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    iClose = interfaceC1767730vzc.close(cert);
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("system call close() cost: ");
                    sb2.append(jCurrentTimeMillis2);
                    C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb2));
                } else {
                    iClose = 0;
                }
                if (z && (this.mCurrentCameraState != 4 || this.mCurrentCameraState != 0)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("realCloseCamera, state switch err, cur: ");
                    sb3.append(this.mCurrentCameraState);
                    C1766350vxO.LJ("TECameraServer", StringBuilderCache.release(sb3));
                    iClose = -105;
                }
                updateCameraState(0);
            }
        }
        return iClose;
    }

    public int start(final C1767280vyt c1767280vyt) {
        int cameraType;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CAMERA_COST start: client ");
        sb.append(c1767280vyt);
        C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb));
        if (!LIZIZ(c1767280vyt)) {
            return -108;
        }
        TECameraSettings tECameraSettings = this.mCameraSettings;
        if (tECameraSettings != null && tECameraSettings.a != null) {
            Handler handler = this.mHandler;
            if (handler == null) {
                C1766350vxO.LIZIZ("TECameraServer", "start, mHandler is null!");
                return -112;
            }
            if (Looper.myLooper() != handler.getLooper()) {
                handler.post(new Runnable() { // from class: X.0vzq
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.b.start(c1767280vyt);
                        TECameraServer tECameraServer = this.b;
                        if (tECameraServer.mCameraSettings.n) {
                            tECameraServer.mCameraClientCondition.open();
                        }
                    }
                });
                if (this.mCameraSettings.n) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.mCameraClientCondition.close();
                    this.mCameraClientCondition.block(2000L);
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Camera start cost: ");
                    sb2.append(jCurrentTimeMillis2);
                    sb2.append("ms");
                    C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb2));
                }
                return 0;
            }
            synchronized (this.mStateLock) {
                if (this.mCurrentCameraState == 3) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("start, no need to start capture, camera state is running, mIsCameraProviderChanged = ");
                    sb3.append(this.mIsCameraProviderChanged);
                    sb3.append(", mStartPreviewError = ");
                    sb3.append(this.mStartPreviewError);
                    C1766350vxO.LJ("TECameraServer", StringBuilderCache.release(sb3));
                    if (!this.mIsCameraProviderChanged && !this.mStartPreviewError) {
                        return 0;
                    }
                    if (this.mCameraSettings.P2 && this.mCameraInstance != null && this.mCameraInstance.LJIL() != null) {
                        this.mCameraInstance.LJIL().LJII(true);
                    }
                    if (this.mCameraInstance != null) {
                        this.mCameraInstance.stopCapture();
                    }
                    updateCameraState(2);
                }
                if (this.mCurrentCameraState != 2) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("start, invalid state: ");
                    sb4.append(this.mCurrentCameraState);
                    String strRelease = StringBuilderCache.release(sb4);
                    C1766350vxO.LJ("TECameraServer", strRelease);
                    this.mCameraObserver.onError(-105, strRelease);
                    return -105;
                }
                this.mCameraObserver.onInfo(6, this.mCurrentCameraState, "Camera state: opened");
                if (this.mCameraSettings.P2 && this.mCameraInstance != null && this.mCameraInstance.LJIL() != null) {
                    this.mCameraInstance.LJIL().LJII(false);
                }
                if (this.mCameraInstance != null) {
                    this.mCameraInstance.startCapture();
                }
                this.mIsCameraProviderChanged = false;
                updateCameraState(3);
                if (this.mCameraInstance == null) {
                    cameraType = this.mCameraSettings.b;
                } else {
                    cameraType = this.mCameraInstance.getCameraType();
                }
                C1767520vzH.LIZ(cameraType, "te_record_camera_type");
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(this.mCameraSettings.v.a);
                sb5.append("*");
                sb5.append(this.mCameraSettings.v.b);
                C1767520vzH.LIZIZ("te_preview_camera_resolution", StringBuilderCache.release(sb5));
                double d = this.mCameraSettings.c.b;
                if (C1767520vzH.LIZ != null) {
                    C1767520vzH.LIZ.LIZJ(d, "te_record_camera_frame_rate");
                }
                C1767520vzH.LIZ(this.mCameraSettings.d, "te_record_camera_direction");
                return 0;
            }
        }
        C1766350vxO.LIZIZ("TECameraServer", "mCameraSettings has some error");
        return -100;
    }

    public int disConnect(C1767280vyt c1767280vyt, Cert cert) {
        return disConnect(c1767280vyt, true, cert);
    }

    public boolean isDynamicRangeProfileSupported(C1767280vyt c1767280vyt, long j) {
        InterfaceC1767730vzc interfaceC1767730vzc;
        if (!LIZIZ(c1767280vyt) || (interfaceC1767730vzc = this.mCameraInstance) == null || !interfaceC1767730vzc.LJJLIIIJ(j)) {
            return false;
        }
        return true;
    }

    public void notifyHostForegroundVisible(C1767280vyt c1767280vyt, boolean z) {
        if (LIZIZ(c1767280vyt)) {
            this.mIsForegroundVisible = z;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("is foreground visible: ");
            sb.append(z);
            C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb));
        }
    }

    public void setExposureCompensation(C1767280vyt c1767280vyt, final int i) {
        Handler handler;
        if (LIZIZ(c1767280vyt) && (handler = this.mHandler) != null) {
            handler.post(new Runnable() { // from class: X.0vzr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    synchronized (this.b.mStateLock) {
                        if (this.b.mCameraInstance == null) {
                            return;
                        }
                        boolean exposureCompensation = this.b.mCameraInstance.setExposureCompensation(i);
                        TECameraServer tECameraServer = this.b;
                        if (tECameraServer.mFirstEC && exposureCompensation) {
                            tECameraServer.mCameraEvent.LJI(115, 0, "exposure compensation", tECameraServer.mCameraInstance);
                            this.b.mFirstEC = false;
                        }
                    }
                }
            });
        } else {
            C1766350vxO.LIZIZ("TECameraServer", "setExposureCompensation failed");
        }
    }

    public int getISO(final C1767280vyt c1767280vyt, final InterfaceC629670Og6 interfaceC629670Og6) {
        int iLJJII = -1;
        if (!LIZIZ(c1767280vyt)) {
            return -1;
        }
        if (Looper.myLooper() != this.mHandler.getLooper()) {
            this.mHandler.post(new Runnable() { // from class: X.0Og7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int iso = this.c.getISO(c1767280vyt, interfaceC629670Og6);
                    if (iso >= 0) {
                        interfaceC629670Og6.getCurrentISO(iso);
                    }
                }
            });
            return -1;
        }
        synchronized (this.mStateLock) {
            if (this.mCameraInstance != null) {
                iLJJII = this.mCameraInstance.LJJII();
            }
        }
        return iLJJII;
    }

    public int[] getISORange(final C1767280vyt c1767280vyt, final InterfaceC629560Ofv interfaceC629560Ofv) {
        int[] iArrLJJLIL = new int[2];
        if (!LIZIZ(c1767280vyt)) {
            return new int[]{-1, -1};
        }
        if (Looper.myLooper() != this.mHandler.getLooper()) {
            this.mHandler.post(new Runnable() { // from class: X.0Ofw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int[] iSORange = this.c.getISORange(c1767280vyt, interfaceC629560Ofv);
                    if (iSORange != null) {
                        interfaceC629560Ofv.getISORange(iSORange);
                    }
                }
            });
            return iArrLJJLIL;
        }
        synchronized (this.mStateLock) {
            if (this.mCameraInstance != null) {
                iArrLJJLIL = this.mCameraInstance.LJJLIL();
            }
        }
        return iArrLJJLIL;
    }

    public float getManualFocusAbility(final C1767280vyt c1767280vyt, InterfaceC1767450vzA interfaceC1767450vzA) {
        float fLJJLI = -1.0f;
        if (!LIZIZ(c1767280vyt)) {
            return -1.0f;
        }
        if (Looper.myLooper() != this.mHandler.getLooper()) {
            this.mHandler.post(new Runnable() { // from class: X.0vzy
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.b.getManualFocusAbility(c1767280vyt, null) < 0.0f) {
                    } else {
                        throw null;
                    }
                }
            });
            return -1.0f;
        }
        synchronized (this.mStateLock) {
            if (this.mCameraInstance != null) {
                fLJJLI = this.mCameraInstance.LJJLI();
            }
        }
        return fLJJLI;
    }

    public int process(final C1767280vyt c1767280vyt, final C1767420vz7 c1767420vz7) {
        if (!LIZIZ(c1767280vyt)) {
            return -108;
        }
        if (Looper.myLooper() != this.mHandler.getLooper()) {
            this.mHandler.post(new Runnable() { // from class: X.0vzK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.c.process(c1767280vyt, c1767420vz7);
                }
            });
            return 0;
        }
        C1766350vxO.LIZLLL("TECameraServer", "setFeatureParameters...");
        synchronized (this.mStateLock) {
            if (this.mCameraInstance != null) {
                this.mCameraInstance.LJJLIIIJILLIZJL(c1767420vz7);
            }
        }
        return 0;
    }

    public float queryShaderZoomStep(final C1767280vyt c1767280vyt, final InterfaceC1767470vzC interfaceC1767470vzC) {
        if (!LIZIZ(c1767280vyt)) {
            return -108.0f;
        }
        if (Looper.myLooper() != this.mHandler.getLooper()) {
            this.mHandler.post(new Runnable() { // from class: X.0vzJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.c.queryShaderZoomStep(c1767280vyt, interfaceC1767470vzC);
                }
            });
            return 0.0f;
        }
        C1766350vxO.LIZLLL("TECameraServer", "queryShaderZoomStep...");
        synchronized (this.mStateLock) {
            if (this.mCameraInstance != null) {
                this.mCameraInstance.LJJJJ(interfaceC1767470vzC);
            }
        }
        return 0.0f;
    }

    public void setAperture(final C1767280vyt c1767280vyt, final float f) {
        if (!LIZIZ(c1767280vyt)) {
            return;
        }
        if (Looper.myLooper() != this.mHandler.getLooper()) {
            this.mHandler.post(new Runnable() { // from class: X.0vzz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.c.setAperture(c1767280vyt, f);
                }
            });
            return;
        }
        synchronized (this.mStateLock) {
            if (this.mCameraInstance != null) {
                this.mCameraInstance.LJIJI(f);
            }
        }
    }

    public int setFeatureParameters(final C1767280vyt c1767280vyt, final Bundle bundle) {
        if (!LIZIZ(c1767280vyt)) {
            return -108;
        }
        if (Looper.myLooper() != this.mHandler.getLooper()) {
            this.mHandler.post(new Runnable() { // from class: X.0vzS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.c.setFeatureParameters(c1767280vyt, bundle);
                }
            });
            return 0;
        }
        C1766350vxO.LIZLLL("TECameraServer", "setFeatureParameters...");
        synchronized (this.mStateLock) {
            if (this.mCameraInstance != null) {
                this.mCameraInstance.LJIIZILJ(bundle);
            }
        }
        return 0;
    }

    public void setISO(final C1767280vyt c1767280vyt, final int i) {
        if (!LIZIZ(c1767280vyt)) {
            return;
        }
        if (Looper.myLooper() != this.mHandler.getLooper()) {
            this.mHandler.post(new Runnable() { // from class: X.0w05
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.c.setISO(c1767280vyt, i);
                }
            });
            return;
        }
        synchronized (this.mStateLock) {
            if (this.mCameraInstance != null) {
                this.mCameraInstance.LJJJJZ(i);
            }
        }
    }

    public void setManualFocusDistance(final C1767280vyt c1767280vyt, final float f) {
        if (!LIZIZ(c1767280vyt)) {
            return;
        }
        if (Looper.myLooper() != this.mHandler.getLooper()) {
            this.mHandler.post(new Runnable() { // from class: X.0w00
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.c.setManualFocusDistance(c1767280vyt, f);
                }
            });
            return;
        }
        synchronized (this.mStateLock) {
            if (this.mCameraInstance != null) {
                this.mCameraInstance.LJIJJLI(f);
            }
        }
    }

    public void setSceneMode(C1767280vyt c1767280vyt, final int i) {
        if (LIZIZ(c1767280vyt)) {
            Handler handler = this.mHandler;
            if (handler != null) {
                handler.post(new Runnable() { // from class: X.0w01
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (this.b.mCameraInstance != null) {
                            this.b.mCameraInstance.LJJJIL(i);
                        }
                    }
                });
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set scnen failed: ");
        sb.append(i);
        C1766350vxO.LJ("TECameraServer", StringBuilderCache.release(sb));
    }

    public void setShutterTime(final C1767280vyt c1767280vyt, final long j) {
        if (!LIZIZ(c1767280vyt)) {
            return;
        }
        if (Looper.myLooper() != this.mHandler.getLooper()) {
            this.mHandler.post(new Runnable() { // from class: X.0w06
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.c.setShutterTime(c1767280vyt, j);
                }
            });
            return;
        }
        synchronized (this.mStateLock) {
            if (this.mCameraInstance != null) {
                this.mCameraInstance.LJJJJIZL(j);
            }
        }
    }

    public int stopZoom(final C1767280vyt c1767280vyt, final InterfaceC1768770w1I interfaceC1768770w1I) {
        if (!LIZIZ(c1767280vyt)) {
            C1766350vxO.LIZIZ("TECameraServer", "[VE_UI_TEST]Failed event: STOP_ZOOM. Code: -108. Reason: invalid CameraClient");
            return -108;
        }
        if (Looper.myLooper() != this.mHandler.getLooper()) {
            this.mHandler.post(new Runnable() { // from class: X.0vzR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.c.stopZoom(c1767280vyt, interfaceC1768770w1I);
                }
            });
            return 0;
        }
        C1766350vxO.LIZLLL("TECameraServer", "stopZoom...");
        synchronized (this.mStateLock) {
            if (this.mCameraInstance != null) {
                this.mCameraInstance.LJLIL(interfaceC1768770w1I);
            }
        }
        return 0;
    }

    public int changeCurrentControlCam(final C1767280vyt c1767280vyt, final int i) {
        if (!LIZIZ(c1767280vyt)) {
            return -108;
        }
        if (!this.mHandlerDestroyed && Looper.myLooper() != this.mHandler.getLooper()) {
            this.mHandler.post(new Runnable() { // from class: X.0w08
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.c.changeCurrentControlCam(c1767280vyt, i);
                }
            });
            return 0;
        }
        synchronized (this.mStateLock) {
            if (this.mCameraInstance == null) {
                this.mCameraObserver.onError(-100, "Invalidate Camera Instance!!");
                return -100;
            }
            this.mCameraInstance.LJJIIJ(i);
            return 0;
        }
    }

    public int enableMulticamZoom(final C1767280vyt c1767280vyt, final boolean z) {
        if (!LIZIZ(c1767280vyt)) {
            return -108;
        }
        if (Looper.myLooper() != this.mHandler.getLooper()) {
            this.mHandler.post(new Runnable() { // from class: X.0w09
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.c.enableMulticamZoom(c1767280vyt, z);
                }
            });
            return 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableMulticamZoom: ");
        sb.append(z);
        C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb));
        synchronized (this.mStateLock) {
            if (this.mCameraInstance != null) {
                this.mCameraInstance.LJJZ(z);
            }
        }
        return 0;
    }

    public int focusAtPoint(final C1767280vyt c1767280vyt, final TEFocusSettings tEFocusSettings) {
        if (!LIZIZ(c1767280vyt)) {
            return -108;
        }
        if (Looper.myLooper() != this.mHandler.getLooper()) {
            this.mHandler.post(new Runnable() { // from class: X.0vzp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1768140w0H interfaceC1768140w0H;
                    int iFocusAtPoint = this.c.focusAtPoint(c1767280vyt, tEFocusSettings);
                    if (iFocusAtPoint != 0 && (interfaceC1768140w0H = tEFocusSettings.LJIIJJI) != null) {
                        interfaceC1768140w0H.LIZ(iFocusAtPoint, this.c.mCameraSettings.d, "");
                    }
                }
            });
            return 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("focusAtPoint at: ");
        sb.append(tEFocusSettings);
        C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb));
        synchronized (this.mStateLock) {
            if (this.mCurrentCameraState != 3) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Can not set focus on state : ");
                sb2.append(this.mCurrentCameraState);
                String strRelease = StringBuilderCache.release(sb2);
                C1766350vxO.LJ("TECameraServer", strRelease);
                this.mCameraObserver.onError(-105, strRelease);
                return -105;
            }
            if (this.mCameraInstance != null) {
                this.mCameraInstance.LJIIJJI(tEFocusSettings);
            }
            return 0;
        }
    }

    public float[] getApertureRange(final C1767280vyt c1767280vyt, InterfaceC1767430vz8 interfaceC1767430vz8) {
        float[] fArrLJJLIIIJLLLLLLLZ = {0.0f};
        if (!LIZIZ(c1767280vyt)) {
            return new float[]{-1.0f, -1.0f};
        }
        if (Looper.myLooper() != this.mHandler.getLooper()) {
            this.mHandler.post(new Runnable() { // from class: X.0vzx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.b.getApertureRange(c1767280vyt, null) == null) {
                    } else {
                        throw null;
                    }
                }
            });
            return fArrLJJLIIIJLLLLLLLZ;
        }
        synchronized (this.mStateLock) {
            if (this.mCameraInstance != null) {
                fArrLJJLIIIJLLLLLLLZ = this.mCameraInstance.LJJLIIIJLLLLLLLZ();
            }
        }
        return fArrLJJLIIIJLLLLLLLZ;
    }

    public JSONObject getCameraCapbilitiesForBytebench(final C1767280vyt c1767280vyt, final InterfaceC1767440vz9 interfaceC1767440vz9) {
        JSONObject jSONObject = new JSONObject();
        if (!LIZIZ(c1767280vyt) || this.mHandler == null) {
            return null;
        }
        if (Looper.myLooper() != this.mHandler.getLooper()) {
            this.mHandler.post(new Runnable() { // from class: X.0vyz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    JSONObject cameraCapbilitiesForBytebench = this.c.getCameraCapbilitiesForBytebench(c1767280vyt, interfaceC1767440vz9);
                    InterfaceC1767440vz9 interfaceC1767440vz92 = interfaceC1767440vz9;
                    if (interfaceC1767440vz92 != null) {
                        ((C1767400vz5) interfaceC1767440vz92).LIZ.LJJIJIIJIL(cameraCapbilitiesForBytebench);
                    }
                }
            });
            return jSONObject;
        }
        C1766350vxO.LIZLLL("TECameraServer", "getCameraCapbilitiesForBytebench");
        synchronized (this.mStateLock) {
            if (this.mCameraInstance != null) {
                jSONObject = this.mCameraInstance.LJJJZ();
            }
        }
        return jSONObject;
    }

    public float[] getFOV(final C1767280vyt c1767280vyt, final InterfaceC1767560vzL interfaceC1767560vzL) {
        float[] fArr = new float[2];
        if (!LIZIZ(c1767280vyt)) {
            return new float[]{-2.0f, -2.0f};
        }
        if (Looper.myLooper() != this.mHandler.getLooper()) {
            this.mHandler.post(new Runnable() { // from class: X.0vzM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    float[] fov = this.c.getFOV(c1767280vyt, interfaceC1767560vzL);
                    InterfaceC1767560vzL interfaceC1767560vzL2 = interfaceC1767560vzL;
                    if (interfaceC1767560vzL2 != null) {
                        interfaceC1767560vzL2.LIZ(fov);
                    }
                }
            });
            return fArr;
        }
        C1766350vxO.LIZLLL("TECameraServer", "getFOV");
        synchronized (this.mStateLock) {
            if (this.mCurrentCameraState == 3 && this.mCameraInstance != null) {
                return this.mCameraInstance.LJJIII();
            }
            InterfaceC1768100w0D interfaceC1768100w0D = this.mCameraObserver;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Can not getFOV on state : ");
            sb.append(this.mCurrentCameraState);
            interfaceC1768100w0D.onError(-105, StringBuilderCache.release(sb));
            return new float[]{-2.0f, -2.0f};
        }
    }

    public long[] getShutterTimeRange(final C1767280vyt c1767280vyt, InterfaceC1767480vzD interfaceC1767480vzD) {
        long[] jArrLJLIIIL = new long[2];
        if (!LIZIZ(c1767280vyt)) {
            return new long[]{-1, -1};
        }
        if (Looper.myLooper() != this.mHandler.getLooper()) {
            this.mHandler.post(new Runnable() { // from class: X.0vzw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.b.getShutterTimeRange(c1767280vyt, null) == null) {
                    } else {
                        throw null;
                    }
                }
            });
            return jArrLJLIIIL;
        }
        synchronized (this.mStateLock) {
            if (this.mCameraInstance != null) {
                jArrLJLIIIL = this.mCameraInstance.LJLIIIL();
            }
        }
        return jArrLJLIIIL;
    }

    public void setAutoExposureLock(final C1767280vyt c1767280vyt, final boolean z) {
        if (!LIZIZ(c1767280vyt)) {
            return;
        }
        if (Looper.myLooper() != this.mHandler.getLooper()) {
            this.mHandler.post(new Runnable() { // from class: X.0w0C
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.c.setAutoExposureLock(c1767280vyt, z);
                }
            });
            return;
        }
        C1766350vxO.LIZLLL("TECameraServer", "setAutoExposureLock...");
        synchronized (this.mStateLock) {
            if (this.mCurrentCameraState != 3 && this.mCurrentCameraState != 2) {
                InterfaceC1768100w0D interfaceC1768100w0D = this.mCameraObserver;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Can not set auto exposure lock on state : ");
                sb.append(this.mCurrentCameraState);
                interfaceC1768100w0D.onError(-105, StringBuilderCache.release(sb));
                return;
            }
            if (this.mCameraInstance != null) {
                this.mCameraInstance.LJJJJLI(z);
            }
        }
    }

    public void setAutoFocusLock(final C1767280vyt c1767280vyt, final boolean z) {
        if (!LIZIZ(c1767280vyt)) {
            return;
        }
        if (Looper.myLooper() != this.mHandler.getLooper()) {
            this.mHandler.post(new Runnable() { // from class: X.0w03
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.c.setAutoFocusLock(c1767280vyt, z);
                }
            });
            return;
        }
        C1766350vxO.LIZ("TECameraServer", "setAutoExposureLock...");
        synchronized (this.mStateLock) {
            if (this.mCurrentCameraState != 3 && this.mCurrentCameraState != 2) {
                InterfaceC1768100w0D interfaceC1768100w0D = this.mCameraObserver;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Can not set auto exposure lock on state : ");
                sb.append(this.mCurrentCameraState);
                interfaceC1768100w0D.onError(-105, StringBuilderCache.release(sb));
                return;
            }
            if (this.mCameraInstance != null) {
                this.mCameraInstance.LJJJLZIJ(z);
            }
        }
    }

    public int switchFlashMode(final C1767280vyt c1767280vyt, final int i) {
        if (!LIZIZ(c1767280vyt)) {
            return -108;
        }
        if (Looper.myLooper() != this.mHandler.getLooper()) {
            this.mHandler.post(new Runnable() { // from class: X.0vzU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.c.switchFlashMode(c1767280vyt, i);
                }
            });
            return 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchFlashMode: ");
        sb.append(i);
        C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb));
        synchronized (this.mStateLock) {
            if (this.mCameraInstance != null) {
                this.mCameraInstance.LJI(i);
                this.mCameraEvent.LJI(116, i, "", this.mCameraInstance);
            }
        }
        return 0;
    }

    public int takePicture(C1767280vyt c1767280vyt, InterfaceC1768430w0k interfaceC1768430w0k) {
        if (!LIZIZ(c1767280vyt)) {
            return -108;
        }
        this.mCameraClientCondition.close();
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.mHandler.post(new RunnableC1767740vzd(this, interfaceC1768430w0k));
        if (this.mCameraSettings.b == 1 && (!this.mCameraClientCondition.block(500L))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("takePicture lock timeout: ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb.append("ms");
            C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb));
            return 0;
        }
        return 0;
    }

    public int toggleTorch(final C1767280vyt c1767280vyt, final boolean z) {
        if (!LIZIZ(c1767280vyt)) {
            C1766350vxO.LIZIZ("TECameraServer", "[VE_UI_TEST]Failed event: TOGGLE_TORCH. Code: -108. Reason: invalid CameraClient");
            return -108;
        }
        if (Looper.myLooper() != this.mHandler.getLooper()) {
            this.mHandler.post(new Runnable() { // from class: X.0OeA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.c.toggleTorch(c1767280vyt, z);
                }
            });
            return 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("toggleTorch: ");
        sb.append(z);
        C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb));
        synchronized (this.mStateLock) {
            if (this.mCameraInstance != null) {
                this.mCameraInstance.LJLILLLLZI(z);
            }
        }
        return 0;
    }

    public void updateCameraProvider(C1767280vyt c1767280vyt, C1767700vzZ c1767700vzZ) {
        if (c1767700vzZ != null) {
            this.mProviderSettingsBeforeCameraOpen = c1767700vzZ;
            if (this.mCameraInstance != null && this.mCameraInstance.LJIL() != null && this.mCameraInstance.LJIL().LIZLLL() != null) {
                this.mCameraInstance.LJIL().LIZLLL().LJJI(c1767700vzZ.LIZLLL, c1767700vzZ.LJII);
                this.mCameraInstance.LJIL().LIZLLL().LJIL(c1767700vzZ.LJIIIIZZ, c1767700vzZ.LJII);
                TECameraProviderManager.SURFACE_OPERATION surface_operation = c1767700vzZ.LJII;
                if (surface_operation == TECameraProviderManager.SURFACE_OPERATION.CHANGE_SURFACE || surface_operation == TECameraProviderManager.SURFACE_OPERATION.REMOVE_SURFACE || surface_operation == TECameraProviderManager.SURFACE_OPERATION.REMOVE_SURFACE_TEXTURE) {
                    this.mCameraInstance.LJJLIIIJJI();
                }
            }
        }
    }

    public void updateTextureId(Object obj, int i) {
        AbstractC1768330w0a abstractC1768330w0aLIZLLL;
        if (this.mCameraInstance != null && this.mCameraInstance.LJIL() != null) {
            C1767700vzZ c1767700vzZ = this.mCameraInstance.LJIL().LIZIZ;
            if (c1767700vzZ != null) {
                c1767700vzZ.LJ = i;
            }
            if (this.mCameraInstance != null && this.mCameraInstance.LJIL() != null && (abstractC1768330w0aLIZLLL = this.mCameraInstance.LJIL().LIZLLL()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateTextureId, key=");
                sb.append(obj);
                sb.append(", textureId=");
                sb.append(i);
                C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb));
                abstractC1768330w0aLIZLLL.LJJIFFI(i, obj);
                return;
            }
            return;
        }
        C1766350vxO.LIZIZ("TECameraServer", "updateTextureId, camInstance or providerManager is null");
    }

    public void queryFeatures(String str, Bundle bundle) {
        Object obj;
        if (this.mCameraInstance != null) {
            Bundle bundleLJJJJLL = this.mCameraInstance.LJJJJLL(str);
            if (bundleLJJJJLL == null) {
                C1766350vxO.LIZIZ("TECameraServer", "queryFeatures: getFeatures is null");
                return;
            }
            for (String str2 : bundle.keySet()) {
                if (bundleLJJJJLL.containsKey(str2)) {
                    HashMap map = (HashMap) C1767290vyu.LIZ;
                    if (map.containsKey(str2)) {
                        obj = map.get(str2);
                    } else {
                        obj = null;
                    }
                    if (obj == Boolean.class) {
                        bundle.putBoolean(str2, bundleLJJJJLL.getBoolean(str2));
                    } else if (obj == Integer.class) {
                        bundle.putInt(str2, bundleLJJJJLL.getInt(str2));
                    } else if (obj == Long.class) {
                        bundle.putLong(str2, bundleLJJJJLL.getLong(str2));
                    } else if (obj == Float.class) {
                        bundle.putFloat(str2, bundleLJJJJLL.getFloat(str2));
                    } else if (obj == Double.class) {
                        bundle.putDouble(str2, bundleLJJJJLL.getDouble(str2));
                    } else if (obj == String.class) {
                        bundle.putString(str2, bundleLJJJJLL.getString(str2));
                    } else if (obj == ArrayList.class) {
                        bundle.putParcelableArrayList(str2, bundleLJJJJLL.getParcelableArrayList(str2));
                    } else if (obj == TEFrameSizei.class) {
                        bundle.putParcelable(str2, bundleLJJJJLL.getParcelable(str2));
                    } else if (obj == TEFocusParameters.class) {
                        bundle.putParcelable(str2, bundleLJJJJLL.getParcelable(str2));
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Not supported key:");
                        sb.append(str2);
                        C1766350vxO.LJ("TECameraServer", StringBuilderCache.release(sb));
                    }
                }
            }
            return;
        }
        C1766350vxO.LIZIZ("TECameraServer", "queryFeatures: camera instance null");
    }

    public int switchCameraMode(final C1767280vyt c1767280vyt, final int i) {
        if (!LIZIZ(c1767280vyt)) {
            return -108;
        }
        TECameraSettings tECameraSettings = c1767280vyt.LIZ;
        if (tECameraSettings.b != 1) {
            if (i != 1 && i != 0 && i != 2) {
                return -100;
            }
            if (tECameraSettings.H == i) {
                return 0;
            }
            if (Looper.myLooper() != this.mHandler.getLooper()) {
                this.mHandler.post(new Runnable() { // from class: X.0vzV
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.c.switchCameraMode(c1767280vyt, i);
                    }
                });
                return 0;
            }
            C1766350vxO.LIZLLL("TECameraServer", "switchCameraMode");
            synchronized (this.mStateLock) {
                if (this.mCurrentCameraState != 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("switchCameraMode, can not switchCameraMode, invalid state: ");
                    sb.append(this.mCurrentCameraState);
                    C1766350vxO.LJ("TECameraServer", StringBuilderCache.release(sb));
                    InterfaceC1768100w0D interfaceC1768100w0D = this.mCameraObserver;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("can not switchCameraMode, invalid state: ");
                    sb2.append(this.mCurrentCameraState);
                    interfaceC1768100w0D.onError(-105, StringBuilderCache.release(sb2));
                    return -105;
                }
                if (this.mCameraInstance != null) {
                    this.mCameraInstance.LJII(i);
                }
                return 0;
            }
        }
        return -100;
    }

    public int addCameraProvider(final C1767280vyt c1767280vyt, final C1767700vzZ c1767700vzZ) {
        boolean z;
        TECameraProviderManager tECameraProviderManagerLJIL;
        if (!LIZIZ(c1767280vyt)) {
            return -108;
        }
        InterfaceC1767730vzc interfaceC1767730vzc = this.mCameraInstance;
        C1767700vzZ c1767700vzZ2 = null;
        if (interfaceC1767730vzc != null && (tECameraProviderManagerLJIL = interfaceC1767730vzc.LJIL()) != null) {
            c1767700vzZ2 = tECameraProviderManagerLJIL.LIZIZ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addCameraProvider, oldSettings = ");
        sb.append(c1767700vzZ2);
        sb.append(", providerSettings = ");
        sb.append(c1767700vzZ);
        C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb));
        if (c1767700vzZ2 != null && c1767700vzZ2.LIZ(c1767700vzZ) && this.mCameraInstance != null && this.mCameraInstance.LJIL().LIZLLL() != null) {
            C1766350vxO.LJ("TECameraServer", "addCameraProvider, 2 providerSettings are the same, return directly.");
            return -423;
        }
        if (!this.mHandlerDestroyed && Looper.myLooper() != this.mHandler.getLooper()) {
            this.mHandler.post(new Runnable() { // from class: X.0vzT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.c.addCameraProvider(c1767280vyt, c1767700vzZ);
                }
            });
            return 0;
        }
        synchronized (this.mStateLock) {
            if (this.mCameraInstance != null && this.mCameraInstance.LJIL() != null) {
                C1767700vzZ c1767700vzZ3 = this.mCameraInstance.LJIL().LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("addCameraProvider, last ProviderSettings = ");
                sb2.append(c1767700vzZ3);
                sb2.append(", new providerSettings = ");
                sb2.append(c1767700vzZ);
                C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb2));
                if (c1767700vzZ3 != null && c1767700vzZ3.LIZ(c1767700vzZ) && this.mCameraInstance.LJIL().LIZLLL() != null) {
                    this.mIsCameraProviderChanged = false;
                } else {
                    C1766350vxO.LIZLLL("TECameraServer", "addCameraProvider, create new provider");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("cameraInstance is ");
                    sb3.append(this.mCameraInstance);
                    C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb3));
                    this.mCameraInstance.LJIL().LIZ(c1767700vzZ, this.mCameraInstance);
                    if (!c1767700vzZ.LIZ && this.mCameraSettings.h == 4) {
                        return 0;
                    }
                    if (this.mCameraSettings.d != 7) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.mIsCameraProviderChanged = z;
                    if (this.mProviderSettingsBeforeCameraOpen != null && this.mCameraInstance.LJIL().LIZLLL() != null) {
                        AbstractC1768330w0a abstractC1768330w0aLIZLLL = this.mCameraInstance.LJIL().LIZLLL();
                        C1767700vzZ c1767700vzZ4 = this.mProviderSettingsBeforeCameraOpen;
                        abstractC1768330w0aLIZLLL.LJIL(c1767700vzZ4.LJIIIIZZ, c1767700vzZ4.LJII);
                        AbstractC1768330w0a abstractC1768330w0aLIZLLL2 = this.mCameraInstance.LJIL().LIZLLL();
                        C1767700vzZ c1767700vzZ5 = this.mProviderSettingsBeforeCameraOpen;
                        abstractC1768330w0aLIZLLL2.LJJI(c1767700vzZ5.LIZLLL, c1767700vzZ5.LJII);
                    }
                    this.mCameraInstance.LJIL().LIZIZ = new C1767700vzZ(c1767700vzZ);
                }
                return 0;
            }
            this.mCameraObserver.onError(-100, "Invalidate Camera Instance or no providerManager!!");
            return -100;
        }
    }

    public int close(final boolean z, final Cert cert) {
        boolean z2;
        Handler handler = this.mHandler;
        int iRealCloseCamera = 0;
        if (handler == null) {
            this.mCameraCloseTaskHandlerId = -1;
            updateCameraState(4);
            if (this.mCameraInstance != null) {
                C1766350vxO.LIZIZ("TECameraServer", "call camera close process, handler is null");
                this.mCameraInstance.LJJIJL(this.cachedClosePrivacyCert);
                this.mCameraInstance.destroy();
                this.mCameraInstance = null;
                C1766350vxO.LJ("TECameraServer", "call camera close process, handler is null, force close done");
            }
            updateCameraState(0);
            return -112;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call camera close process...sync: ");
        sb.append(z);
        sb.append(", handler: ");
        sb.append(handler);
        C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb));
        if (!this.mHandlerDestroyed && Looper.myLooper() != handler.getLooper()) {
            int iHashCode = handler.hashCode();
            int i = this.mCameraCloseTaskHandlerId;
            if (i != -1 && i != iHashCode) {
                this.mCameraCloseTaskHandlerId = -1;
                C1766350vxO.LIZIZ("TECameraServer", "camera close task discard...handler id has changed");
                return 0;
            }
            this.mCameraCloseTaskHandlerId = iHashCode;
            final long jCurrentTimeMillis = System.currentTimeMillis();
            if (z) {
                this.mCameraClientCondition.block(2000L);
                this.mCameraClientCondition.close();
            }
            this.mIsCameraPendingClose = true;
            final int[] iArr = new int[1];
            handler.post(new Runnable() { // from class: X.0vzi
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Push close task cost: ");
                    sb2.append(jCurrentTimeMillis2);
                    C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb2));
                    iArr[0] = this.e.close(z, cert);
                    this.e.mIsCameraPendingClose = false;
                    if (z) {
                        this.e.mCameraClientCondition.open();
                    }
                    long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                    C1767520vzH.LIZ(jCurrentTimeMillis2, "te_record_camera_push_close_task_time");
                    C1767520vzH.LIZ(jCurrentTimeMillis3, "te_record_camera_close_cost");
                }
            });
            if (z) {
                boolean z3 = !this.mCameraClientCondition.block(1500L);
                this.mIsCameraPendingClose = false;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (z3) {
                    this.mCameraCloseTaskHandlerId = -1;
                    TECameraSettings tECameraSettings = this.mCameraSettings;
                    if (tECameraSettings != null && tECameraSettings.T1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Camera close timeout, mCurrentCameraState ");
                    sb2.append(this.mCurrentCameraState);
                    sb2.append(", opt: ");
                    sb2.append(z2);
                    C1766350vxO.LIZIZ("TECameraServer", StringBuilderCache.release(sb2));
                    if (this.mCurrentCameraState != 4 || !z2) {
                        updateCameraState(4);
                        if (this.mCameraInstance != null) {
                            this.mCameraInstance.LJJIJL(this.cachedClosePrivacyCert);
                        }
                    }
                    updateCameraState(0);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Camera close cost: ");
                    sb3.append(jCurrentTimeMillis2);
                    sb3.append("ms");
                    C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb3));
                }
                return iArr[0];
            }
        } else {
            this.mCameraCloseTaskHandlerId = -1;
            if (this.mEnableVBoost) {
                this.mSystemResManager.LIZ(new C1762800vrf(TESystemResManager.ActionType.BOOST_CPU, this.mVBoostTimeoutMS));
                iRealCloseCamera = realCloseCamera(cert);
                this.mSystemResManager.LIZ(new C1762800vrf(TESystemResManager.ActionType.RESTORE_CPU));
            } else {
                iRealCloseCamera = realCloseCamera(cert);
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("close: remove mCheckCloseTask Callbacks, ");
            sb4.append(this.mCheckCloseTask);
            C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb4));
            QmiHandler.removeCallbacks2(this.mMainHandler, this.mCheckCloseTask);
            if (!z) {
                if (iRealCloseCamera != -114) {
                    if (decreaseClientCount() == 0) {
                        return destroy();
                    }
                } else {
                    this.mbNeedDestroy = true;
                }
            }
        }
        return iRealCloseCamera;
    }

    public int stop(final C1767280vyt c1767280vyt, final boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop，sync = ");
        sb.append(z);
        sb.append(", client = ");
        sb.append(c1767280vyt);
        C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb));
        if (!LIZIZ(c1767280vyt)) {
            return -108;
        }
        Handler handler = this.mHandler;
        if (handler == null) {
            C1766350vxO.LIZIZ("TECameraServer", "stop, mHandler is null!");
            return -112;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("TECameraServer-stop sync=");
        sb2.append(z);
        C1768300w0X.LIZ(StringBuilderCache.release(sb2));
        if (Looper.myLooper() != handler.getLooper()) {
            if (z) {
                this.mCameraClientCondition.close();
            }
            handler.post(new Runnable() { // from class: X.0vza
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1768300w0X.LIZ("TECameraServer-post-stop");
                    this.c.stop(c1767280vyt, z);
                    if (z) {
                        this.c.mCameraClientCondition.open();
                    }
                    C1768300w0X.LIZIZ();
                }
            });
            if (z && (!this.mCameraClientCondition.block(1500L))) {
                C1766350vxO.LIZIZ("TECameraServer", "Camera stop timeout!");
            }
        } else {
            synchronized (this.mStateLock) {
                if (this.mCurrentCameraState == 2) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("stop, no need to stop capture, state: ");
                    sb3.append(this.mCurrentCameraState);
                    C1766350vxO.LJ("TECameraServer", StringBuilderCache.release(sb3));
                    return 0;
                }
                if (this.mCurrentCameraState != 3) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("stop, can not stop capture, invalid state: ");
                    sb4.append(this.mCurrentCameraState);
                    C1766350vxO.LJ("TECameraServer", StringBuilderCache.release(sb4));
                    InterfaceC1768100w0D interfaceC1768100w0D = this.mCameraObserver;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("can not stop capture, invalid state: ");
                    sb5.append(this.mCurrentCameraState);
                    interfaceC1768100w0D.onError(-105, StringBuilderCache.release(sb5));
                    return -105;
                }
                updateCameraState(2);
                if (this.mCameraSettings.P2 && this.mCameraInstance != null && this.mCameraInstance.LJIL() != null) {
                    this.mCameraInstance.LJIL().LJII(true);
                }
                if (this.mCameraInstance != null) {
                    this.mCameraInstance.stopCapture();
                }
            }
        }
        C1768300w0X.LIZIZ();
        return 0;
    }

    public int captureBurst(C1767280vyt c1767280vyt, final InterfaceC1768130w0G interfaceC1768130w0G, final C1768190w0M c1768190w0M) {
        if (!LIZIZ(c1767280vyt)) {
            return -108;
        }
        this.mHandler.post(new Runnable() { // from class: X.0vzg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (this.c.mStateLock) {
                    if (this.c.mCurrentCameraState != 3) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Can not takePicture on state : ");
                        sb.append(this.c.mCurrentCameraState);
                        String strRelease = StringBuilderCache.release(sb);
                        this.c.mCameraObserver.onError(-105, strRelease);
                        C1766350vxO.LIZIZ("TECameraServer", strRelease);
                        InterfaceC1768130w0G interfaceC1768130w0G2 = interfaceC1768130w0G;
                        if (interfaceC1768130w0G2 != null) {
                            new Exception(strRelease);
                            interfaceC1768130w0G2.onError();
                        }
                        return;
                    }
                    TECameraServer tECameraServer = this.c;
                    if (tECameraServer.mCameraSettings.b == 1) {
                        tECameraServer.updateCameraState(2);
                    }
                    if (this.c.mCameraInstance != null) {
                        this.c.mCameraInstance.LJJLIIIIJ(interfaceC1768130w0G, c1768190w0M);
                    }
                }
            }
        });
        return 0;
    }

    public TEFrameSizei getBestPreviewSize(C1767280vyt c1767280vyt, float f, TEFrameSizei tEFrameSizei) {
        if (!LIZIZ(c1767280vyt) || this.mCurrentCameraState == 0 || this.mCurrentCameraState == 1 || this.mCameraInstance == null) {
            return null;
        }
        return this.mCameraInstance.LJJJJZI(f, tEFrameSizei);
    }

    public int queryZoomAbility(final C1767280vyt c1767280vyt, final InterfaceC1768770w1I interfaceC1768770w1I, final boolean z) {
        if (!LIZIZ(c1767280vyt)) {
            return -108;
        }
        if (Looper.myLooper() != this.mHandler.getLooper()) {
            this.mHandler.post(new Runnable() { // from class: X.0Oe9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.d.queryZoomAbility(c1767280vyt, interfaceC1768770w1I, z);
                }
            });
            return 0;
        }
        C1766350vxO.LIZLLL("TECameraServer", "queryZoomAbility...");
        synchronized (this.mStateLock) {
            if (this.mCameraInstance != null) {
                this.mCameraInstance.LJJJLIIL(interfaceC1768770w1I, z);
            }
        }
        return 0;
    }

    public void setPictureSize(C1767280vyt c1767280vyt, final int i, final int i2) {
        if (LIZIZ(c1767280vyt)) {
            Handler handler = this.mHandler;
            if (handler != null) {
                handler.post(new Runnable() { // from class: X.0vzl
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (this.c.mCurrentCameraState != 3) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("set picture size failed, w: ");
                            sb.append(i);
                            sb.append(", h: ");
                            sb.append(i2);
                            sb.append(", state: ");
                            sb.append(this.c.mCurrentCameraState);
                            C1766350vxO.LIZIZ("TECameraServer", StringBuilderCache.release(sb));
                            return;
                        }
                        if (this.c.mCameraInstance != null) {
                            this.c.mCameraInstance.LJJJLL(i, i2);
                        }
                    }
                });
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set picture size failed, w: ");
        sb.append(i);
        sb.append(", h: ");
        sb.append(i2);
        C1766350vxO.LJ("TECameraServer", StringBuilderCache.release(sb));
    }

    public void setWhileBalance(final C1767280vyt c1767280vyt, final boolean z, final String str) {
        if (!LIZIZ(c1767280vyt)) {
            return;
        }
        if (Looper.myLooper() != this.mHandler.getLooper()) {
            this.mHandler.post(new Runnable() { // from class: X.0w04
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.d.setWhileBalance(c1767280vyt, z, str);
                }
            });
            return;
        }
        synchronized (this.mStateLock) {
            C1766350vxO.LIZLLL("TECameraServer", "setWhiteBalance...");
            if (this.mCameraInstance != null) {
                this.mCameraInstance.LJIJ(str);
            }
        }
    }

    public int changeRecorderState(final C1767280vyt c1767280vyt, final int i, InterfaceC1768160w0J interfaceC1768160w0J) {
        if (!LIZIZ(c1767280vyt)) {
            return -108;
        }
        if (!this.mHandlerDestroyed && Looper.myLooper() != this.mHandler.getLooper()) {
            this.mHandler.post(new Runnable() { // from class: X.0w02
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.c.changeRecorderState(c1767280vyt, i, null);
                }
            });
            return 0;
        }
        synchronized (this.mStateLock) {
            if (this.mCameraInstance == null) {
                this.mCameraObserver.onError(-100, "Invalidate Camera Instance!!");
                return -100;
            }
            this.mCameraInstance.LJJZZIII();
            return 0;
        }
    }

    public int disConnect(C1767280vyt c1767280vyt, boolean z, Cert cert) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("disConnect with client: ");
        sb.append(c1767280vyt);
        sb.append(", mCameraClient: ");
        sb.append(this.mCameraClient);
        C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb));
        this.mIsCameraSwitchState = false;
        synchronized (this.mLock) {
            C1767280vyt c1767280vyt2 = this.mCameraClient;
            if (c1767280vyt2 == c1767280vyt && c1767280vyt2 != null) {
                this.mCameraClient = null;
                QmiHandler.removeCallbacksAndMessages2(this.mHandler, null);
                this.cachedClosePrivacyCert = cert;
                int iClose = close(z, cert);
                if (z) {
                    if (decreaseClientCount() == 0) {
                        destroy();
                        return iClose;
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("setAsyncCloseCheckMsg: ");
                    sb2.append(this.mCheckCloseTask);
                    C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb2));
                    QmiHandler.removeCallbacks2(this.mMainHandler, this.mCheckCloseTask);
                    this.mMainHandler.postDelayed(this.mCheckCloseTask, 2000L);
                }
                return iClose;
            }
            return -100;
        }
    }

    public int startZoom(C1767280vyt c1767280vyt, float f, InterfaceC1768770w1I interfaceC1768770w1I) {
        Message messageObtainMessage;
        if (!LIZIZ(c1767280vyt)) {
            C1766350vxO.LIZIZ("TECameraServer", "[VE_UI_TEST]Failed event: START_ZOOM. Code: -108. Reason: invalid CameraClient");
            return -108;
        }
        Looper.myLooper();
        this.mHandler.getLooper();
        InterfaceC1767730vzc interfaceC1767730vzc = this.mCameraInstance;
        if (interfaceC1767730vzc == null) {
            C1766350vxO.LIZIZ("TECameraServer", "[VE_UI_TEST]Failed event: START_ZOOM. Code: -105. Reason: mCameraInstance is null");
            C1766350vxO.LJ("TECameraServer", "camera is null, no need to start zoom");
            return -105;
        }
        float fAbs = Math.abs(f - this.mCurrentZoom);
        if (Math.abs(f - interfaceC1767730vzc.LJ()) < 0.1f) {
            f = interfaceC1767730vzc.LJ();
        } else if (Math.abs(f) < 0.1f) {
            f = 0.0f;
        } else if (fAbs < 0.1f) {
            return 0;
        }
        this.mCurrentZoom = f;
        Handler handler = this.mHandler;
        if (QmiHandler.hasMessages2(handler, 1)) {
            QmiHandler.removeMessages2(handler, 1);
            messageObtainMessage = new Message();
        } else {
            messageObtainMessage = handler.obtainMessage();
        }
        messageObtainMessage.what = 1;
        messageObtainMessage.arg1 = (int) (f * 100.0f);
        messageObtainMessage.obj = interfaceC1768770w1I;
        this.mHandler.sendMessage(messageObtainMessage);
        return 0;
    }

    public int zoomV2(final C1767280vyt c1767280vyt, final float f, final InterfaceC1768770w1I interfaceC1768770w1I) {
        if (!LIZIZ(c1767280vyt)) {
            C1766350vxO.LIZIZ("TECameraServer", "[VE_UI_TEST]Failed event: START_ZOOM. Code: -108. Reason: invalid CameraClient");
            return -108;
        }
        if (Looper.myLooper() != this.mHandler.getLooper()) {
            this.mHandler.post(new Runnable() { // from class: X.0vzY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.d.zoomV2(c1767280vyt, f, interfaceC1768770w1I);
                }
            });
            return 0;
        }
        C1766350vxO.LIZLLL("TECameraServer", "zoomV2...");
        synchronized (this.mStateLock) {
            if (this.mCameraInstance != null) {
                this.mCameraInstance.LJJJJI(f, interfaceC1768770w1I);
            }
            if (this.mFirstZoom) {
                this.mCameraEvent.LJI(114, 0, "zoomV2", this.mCameraInstance);
                this.mFirstZoom = false;
            }
        }
        return 0;
    }

    public int open(final C1767280vyt c1767280vyt, final TECameraSettings tECameraSettings, final Cert cert) {
        int iLJJL;
        if (!LIZIZ(c1767280vyt)) {
            return -108;
        }
        if (this.mIsCameraPendingClose) {
            C1766350vxO.LIZIZ("TECameraServer", "pending close");
            return -105;
        }
        if (tECameraSettings.p1 && this.mOnBackGround) {
            C1766350vxO.LIZIZ("TECameraServer", "in background");
            return -105;
        }
        Handler handler = this.mHandler;
        if (handler == null) {
            C1766350vxO.LIZIZ("TECameraServer", "open, mHandler is null!");
            return -112;
        }
        if (this.mIsCameraPendingClose) {
            C1766350vxO.LIZIZ("TECameraServer", "had called disConnect(), abandon open camera!");
            return -113;
        }
        if (!this.mHandlerDestroyed && Looper.myLooper() != handler.getLooper()) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            handler.post(new Runnable() { // from class: X.0vzj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Push open task cost: ");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    C1766350vxO.LIZ("TECameraServer", StringBuilderCache.release(sb));
                    C1767520vzH.LIZ(System.currentTimeMillis() - jCurrentTimeMillis, "te_record_camera_push_open_task_time");
                    this.e.open(c1767280vyt, tECameraSettings, cert);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Camera open cost: ");
                    sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    sb2.append("ms");
                    C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb2));
                }
            });
            return 0;
        }
        C1768300w0X.LIZ("TECameraServer-open");
        this.mCameraSettings = tECameraSettings;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is force close camera=");
        sb.append(this.mCameraSettings.U);
        sb.append(", Camera2Detect=");
        sb.append(this.mCameraSettings.p2);
        C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb));
        this.mCheckCloseTask = new Runnable() { // from class: X.0vzf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.mCurrentCameraState > 1 && this.a.mCurrentCameraState < 4) {
                    C1766350vxO.LIZLLL("TECameraServer", "close camera in main thread");
                    TECameraServer tECameraServer = this.a;
                    if (tECameraServer.mCameraSettings.U && tECameraServer.mCameraInstance != null) {
                        this.a.updateCameraState(4);
                        this.a.mCameraInstance.LJJIJL(this.a.cachedClosePrivacyCert);
                        this.a.updateCameraState(0);
                    } else {
                        TECameraServer tECameraServer2 = this.a;
                        tECameraServer2.realCloseCamera(tECameraServer2.cachedClosePrivacyCert);
                    }
                    if (this.a.decreaseClientCount() == 0) {
                        this.a.destroy();
                        return;
                    }
                    return;
                }
                if (this.a.mCurrentCameraState != 1) {
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("push mCheckCloseTask ");
                sb2.append(this.a.mCheckCloseTask);
                C1766350vxO.LIZ("TECameraServer", StringBuilderCache.release(sb2));
                this.a.mMainHandler.postDelayed(this, 2000L);
            }
        };
        this.mCurrentZoom = 0.0f;
        if (this.mRetryCnt < 0) {
            this.mRetryCnt = tECameraSettings.y;
        }
        synchronized (this.mStateLock) {
            if (this.mCurrentCameraState != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("No need open camera again, state = ");
                sb2.append(this.mCurrentCameraState);
                C1766350vxO.LJ("TECameraServer", StringBuilderCache.release(sb2));
                if (this.mCurrentCameraState != 1) {
                    this.mCameraObserver.onInfo(1, 0, "Camera features is ready");
                }
                C1768300w0X.LIZIZ();
                return 0;
            }
            updateCameraState(1);
            if (this.mCameraInstance == null) {
                this.mCameraInstance = LIZJ();
                if (this.mCameraInstance == null) {
                    updateCameraState(0);
                    this.mCameraObserver.onError(-100, "open : mCameraInstance is null.");
                    return -1;
                }
                this.mCameraInstance.LJJJJJ();
            }
            this.mBeginTime = System.currentTimeMillis();
            if (this.mEnableVBoost) {
                this.mSystemResManager.LIZ(new C1762800vrf(TESystemResManager.ActionType.BOOST_CPU, this.mVBoostTimeoutMS));
                iLJJL = this.mCameraInstance.LJJL(this.mCameraSettings, cert);
                this.mSystemResManager.LIZ(new C1762800vrf(TESystemResManager.ActionType.RESTORE_CPU));
            } else {
                iLJJL = this.mCameraInstance.LJJL(this.mCameraSettings, cert);
            }
            if (iLJJL != 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Open camera failed, ret = ");
                sb3.append(iLJJL);
                C1766350vxO.LJ("TECameraServer", StringBuilderCache.release(sb3));
            }
            C1768300w0X.LIZIZ();
            return 0;
        }
    }

    public int switchCamera(final C1767280vyt c1767280vyt, final TECameraSettings tECameraSettings, final Cert cert) {
        boolean z;
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchCamera, cameraSettings = ");
        sb.append(tECameraSettings);
        C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb));
        if (!LIZIZ(c1767280vyt)) {
            return -108;
        }
        if (!LJFF(tECameraSettings)) {
            C1766350vxO.LIZLLL("TECameraServer", "switchCamera, shouldReOpenCamera = false");
            return -423;
        }
        if (this.mbCameraUnitFallbackToCamera2 && tECameraSettings.b == 2 && tECameraSettings.d == 7) {
            C1766350vxO.LIZIZ("TECameraServer", "open, camera was fallback to camera2 from cameraunit, don't support to open dual-camera.");
            InterfaceC1768100w0D interfaceC1768100w0D = this.mCameraObserver;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Open camera failed @");
            sb2.append(tECameraSettings.b);
            sb2.append(", facing: ");
            sb2.append(tECameraSettings.d);
            interfaceC1768100w0D.onError(-409, StringBuilderCache.release(sb2));
            return -105;
        }
        if (Looper.myLooper() != this.mHandler.getLooper()) {
            this.mHandler.post(new Runnable() { // from class: X.0vzP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.d.switchCamera(c1767280vyt, tECameraSettings, cert);
                }
            });
            return 0;
        }
        synchronized (this.mStateLock) {
            if (this.mCameraSettings.H != tECameraSettings.H) {
                z = true;
            } else {
                z = false;
            }
            if (this.mCurrentCameraState == 1 && !z) {
                this.mCameraObserver.onError(-105, "Camera is opening, ignore this switch request...");
                C1766350vxO.LIZLLL("TECameraServer", "Camera is opening, ignore this switch request...");
                return -105;
            }
            TECameraSettings tECameraSettings2 = this.mCameraSettings;
            if (tECameraSettings2.b == tECameraSettings.b && ((i = tECameraSettings.d) != 7 ? i == 7 || tECameraSettings2.d != 7 : tECameraSettings2.d == 7) && tECameraSettings2.H == tECameraSettings.H) {
                InterfaceC1767730vzc interfaceC1767730vzcLIZJ = this.mCameraInstance;
                if (interfaceC1767730vzcLIZJ == null) {
                    C1766350vxO.LIZLLL("TECameraServer", "switch camera, create instance...");
                    interfaceC1767730vzcLIZJ = LIZJ();
                    if (interfaceC1767730vzcLIZJ == null) {
                        this.mCurrentCameraState = 0;
                        this.mCameraObserver.onError(-100, "open : mCameraInstance is null.");
                        return -1;
                    }
                    interfaceC1767730vzcLIZJ.LJJJJJ();
                    this.mCameraInstance = interfaceC1767730vzcLIZJ;
                }
                if (this.mCurrentCameraState != 0) {
                    updateCameraState(4);
                    interfaceC1767730vzcLIZJ.close(cert);
                    updateCameraState(0);
                }
                this.mCameraSettings = tECameraSettings;
                this.mCurrentZoom = 0.0f;
                updateCameraState(1);
                if (this.mRetryCnt < 0) {
                    this.mRetryCnt = this.mCameraSettings.y;
                }
                this.mBeginTime = System.currentTimeMillis();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("switch mode = ");
                sb3.append(this.mCameraSettings.H);
                C1766350vxO.LIZ("TECameraServer", StringBuilderCache.release(sb3));
                int iLJJL = interfaceC1767730vzcLIZJ.LJJL(this.mCameraSettings, cert);
                if (iLJJL != 0) {
                    InterfaceC1768100w0D interfaceC1768100w0D2 = this.mCameraObserver;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("Switch camera failed @");
                    sb4.append(this.mCameraSettings.b);
                    sb4.append(",face:");
                    sb4.append(this.mCameraSettings.d);
                    sb4.append(" ");
                    sb4.append(this.mCameraSettings.v.toString());
                    interfaceC1768100w0D2.onError(iLJJL, StringBuilderCache.release(sb4));
                }
                return 0;
            }
            close(cert);
            open(c1767280vyt, tECameraSettings, cert);
            return 0;
        }
    }

    public int switchCamera(final C1767280vyt c1767280vyt, final int i, final Cert cert) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchCamera: ");
        sb.append(i);
        sb.append(", mCurrentCameraState=");
        sb.append(this.mCurrentCameraState);
        C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb));
        if (!LIZIZ(c1767280vyt)) {
            return -108;
        }
        TECameraSettings tECameraSettings = this.mCameraSettings;
        if (tECameraSettings == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("switchCamera failed: ");
            sb2.append(i);
            C1766350vxO.LIZIZ("TECameraServer", StringBuilderCache.release(sb2));
            return -108;
        }
        if (tECameraSettings.d == i) {
            return -423;
        }
        this.mIsCameraSwitchState = true;
        if (Looper.myLooper() != this.mHandler.getLooper()) {
            this.mHandler.post(new Runnable() { // from class: X.0Ofi
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.d.switchCamera(c1767280vyt, i, cert);
                }
            });
            return 0;
        }
        synchronized (this.mStateLock) {
            if (this.mCurrentCameraState == 1) {
                this.mIsCameraSwitchState = false;
                this.mCameraObserver.onError(-105, "Camera is opening, ignore this switch request.");
                return -105;
            }
            if (i == 7) {
                if (this.mCameraSettings.d == 7) {
                    z = false;
                }
                z = true;
            } else if (i != 7 && this.mCameraSettings.d == 7) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                TECameraSettings tECameraSettings2 = this.mCameraSettings;
                this.mLastCameraFacing = tECameraSettings2.d;
                tECameraSettings2.d = i;
                this.mCurrentZoom = 0.0f;
                close(cert);
                open(c1767280vyt, this.mCameraSettings, cert);
                return 0;
            }
            this.mCameraSettings.d = i;
            this.mCurrentZoom = 0.0f;
            if (this.mCameraInstance == null) {
                this.mCameraInstance = LIZJ();
                if (this.mCameraInstance == null) {
                    this.mCurrentCameraState = 0;
                    this.mCameraObserver.onError(-100, "open : mCameraInstance is null.");
                    this.mIsCameraSwitchState = false;
                    return -1;
                }
            }
            if (this.mCurrentCameraState != 0) {
                updateCameraState(4);
                this.mCameraInstance.close(cert);
                updateCameraState(0);
            }
            updateCameraState(1);
            this.mIsCameraSwitchState = false;
            if (this.mRetryCnt < 0) {
                this.mRetryCnt = this.mCameraSettings.y;
            }
            this.mBeginTime = System.currentTimeMillis();
            int iLJJL = this.mCameraInstance.LJJL(this.mCameraSettings, cert);
            if (iLJJL != 0) {
                InterfaceC1768100w0D interfaceC1768100w0D = this.mCameraObserver;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Switch camera failed @");
                sb3.append(this.mCameraSettings.b);
                sb3.append(",face:");
                sb3.append(this.mCameraSettings.d);
                sb3.append(" ");
                sb3.append(this.mCameraSettings.v.toString());
                interfaceC1768100w0D.onError(iLJJL, StringBuilderCache.release(sb3));
            }
            return 0;
        }
    }

    public int takePicture(C1767280vyt c1767280vyt, final int i, final int i2, final InterfaceC1768430w0k interfaceC1768430w0k) {
        if (!LIZIZ(c1767280vyt)) {
            return -108;
        }
        this.mHandler.post(new Runnable() { // from class: X.0vze
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (this.d.mStateLock) {
                    if (this.d.mCurrentCameraState != 3) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Can not takePicture on state : ");
                        sb.append(this.d.mCurrentCameraState);
                        String strRelease = StringBuilderCache.release(sb);
                        this.d.mCameraObserver.onError(-105, strRelease);
                        C1766350vxO.LIZIZ("TECameraServer", strRelease);
                        InterfaceC1768430w0k interfaceC1768430w0k2 = interfaceC1768430w0k;
                        if (interfaceC1768430w0k2 != null) {
                            interfaceC1768430w0k2.LIZ(new Exception(strRelease));
                        }
                        return;
                    }
                    TECameraServer tECameraServer = this.d;
                    TECameraSettings tECameraSettings = tECameraServer.mCameraSettings;
                    if (tECameraSettings.C3 && tECameraSettings.b != 2) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Not support takePicture on camera type=");
                        sb2.append(this.d.mCameraSettings.b);
                        String strRelease2 = StringBuilderCache.release(sb2);
                        InterfaceC1768430w0k interfaceC1768430w0k3 = interfaceC1768430w0k;
                        if (interfaceC1768430w0k3 != null) {
                            interfaceC1768430w0k3.LIZ(new Exception(strRelease2));
                        }
                        return;
                    }
                    if (tECameraSettings.b == 1) {
                        tECameraServer.updateCameraState(2);
                    }
                    if (this.d.mCameraInstance != null) {
                        this.d.mCameraInstance.LJJIJIIJI(i, i2, interfaceC1768430w0k);
                    }
                }
            }
        });
        return 0;
    }

    public int connect(C1767280vyt c1767280vyt, InterfaceC1768100w0D interfaceC1768100w0D, TECameraSettings tECameraSettings, InterfaceC1766280vxH interfaceC1766280vxH, Cert cert) {
        HandlerThread handlerThread;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("connect with client: ");
        sb.append(c1767280vyt);
        C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb));
        if (c1767280vyt != null) {
            if (interfaceC1768100w0D != null) {
                if (tECameraSettings != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("connect: remove mCheckCloseTask Callbacks, ");
                    sb2.append(this.mCheckCloseTask);
                    C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb2));
                    QmiHandler.removeCallbacks2(this.mMainHandler, this.mCheckCloseTask);
                    synchronized (this.mLock) {
                        boolean zLJFF = LJFF(tECameraSettings);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("connect, client = ");
                        sb3.append(c1767280vyt);
                        sb3.append(", mCameraClient = ");
                        sb3.append(this.mCameraClient);
                        sb3.append(", reOpen = ");
                        sb3.append(zLJFF);
                        C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb3));
                        if (c1767280vyt == this.mCameraClient && !zLJFF) {
                            C1766350vxO.LJ("TECameraServer", "No need reconnect.");
                            return -423;
                        }
                        if (!this.mIsInitialized) {
                            init();
                            zLJFF = false;
                        }
                        this.mCameraClient = c1767280vyt;
                        this.mCameraObserver = interfaceC1768100w0D;
                        this.mPictureSizeCallback = interfaceC1766280vxH;
                        boolean z = tECameraSettings.V;
                        this.mEnableVBoost = z;
                        this.mRetryCnt = -1;
                        if (z) {
                            this.mVBoostTimeoutMS = tECameraSettings.W;
                            TESystemResManager tESystemResManager = this.mSystemResManager;
                            C1763250vsO c1763250vsO = new C1763250vsO();
                            tESystemResManager.LIZ = false;
                            tESystemResManager.LIZIZ = c1763250vsO;
                            CapabilityScheduler.registerApplication(tECameraSettings.a);
                            C1766350vxO.LIZLLL("TEVBoostInterface", "init");
                            tESystemResManager.LIZ = true;
                        }
                        synchronized (this) {
                            if (this.mCameraObserver != null && (handlerThread = this.mHandlerThread) != null) {
                                int threadId = handlerThread.getThreadId();
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("ve booster TET_BOOSTER_CAMERA_SERVER_TID = ");
                                sb4.append(threadId);
                                C1766350vxO.LIZLLL("TECameraServer", StringBuilderCache.release(sb4));
                                this.mCameraObserver.onInfo(125, threadId, "cameraserver");
                            }
                        }
                        LJ();
                        if (zLJFF) {
                            C1766350vxO.LIZLLL("TECameraServer", "reopen camera.");
                            int iClose = close(cert);
                            Handler handler = this.mHandler;
                            if (handler != null) {
                                handler.post(new ARunnableS371S0100000_35(this, 13));
                            }
                            if (iClose == 0) {
                                decreaseClientCount();
                            }
                        }
                        this.mIsCameraPendingClose = false;
                        this.cachedOpenPrivacyCert = cert;
                        return open(c1767280vyt, tECameraSettings, cert);
                    }
                }
                throw new IllegalArgumentException("mParams must not be null");
            }
            throw new IllegalArgumentException("observer must not be null");
        }
        throw new IllegalArgumentException("client must not be null");
    }
}
