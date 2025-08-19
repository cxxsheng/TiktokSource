package com.ss.android.ttvecamera.framework;

import O.O;
import X.AbstractC1768330w0a;
import X.AbstractC1769010w1g;
import X.C02OK;
import X.C1765120vvP;
import X.C1766340vxN;
import X.C1766350vxO;
import X.C1767520vzH;
import X.C1768190w0M;
import X.C1768300w0X;
import X.C1768800w1L;
import X.C1768840w1P;
import X.C1768850w1Q;
import X.C1768890w1U;
import X.C1768900w1V;
import X.C1768930w1Y;
import X.C1769030w1i;
import X.C1769160w1v;
import X.C1769190w1y;
import X.InterfaceC1766290vxI;
import X.InterfaceC1768130w0G;
import X.InterfaceC1768150w0I;
import X.InterfaceC1768170w0K;
import X.InterfaceC1768430w0k;
import X.InterfaceC1768760w1H;
import X.InterfaceC1769210w20;
import X.InterfaceC1769360w2F;
import X.InterfaceC1769370w2G;
import X.RunnableC1769280w27;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.os.Bundle;
import android.os.ConditionVariable;
import android.os.Handler;
import android.util.Log;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import android.util.SizeF;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttvecamera.TECameraServer;
import com.ss.android.ttvecamera.TECameraSettings;
import com.ss.android.ttvecamera.TEFocusParameters;
import com.ss.android.ttvecamera.TEFocusSettings;
import com.ss.android.ttvecamera.TEFrameRateRange;
import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.ttvecamera.framework.TECameraModeBase;
import com.ss.android.ttvecamera.provider.TECameraProviderManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.vesdk.VEConfigCenter;
import com.xiaomi.camera.sdk.BuildConfig;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes30.dex */
public abstract class TECameraModeBase implements InterfaceC1769370w2G {
    public static final MeteringRectangle[] LJJLIIIJ = {new MeteringRectangle(0, 0, 0, 0, 0)};
    public CameraCharacteristics LIZ;
    public final C1768850w1Q LIZIZ;
    public CaptureRequest.Builder LIZJ;
    public volatile CameraCaptureSession LIZLLL;
    public CameraManager LJ;
    public final InterfaceC1768760w1H LJFF;
    public final C1768800w1L LJI;
    public final TECameraSettings LJII;
    public AbstractC1769010w1g LJIIIIZZ;
    public CameraDevice LJIIIZ;
    public C1769160w1v LJIIJ;
    public final Handler LJIIJJI;
    public StreamConfigurationMap LJIIL;
    public CaptureRequest LJIILIIL;
    public boolean LJIILL;
    public InterfaceC1766290vxI LJIJJLI;
    public InterfaceC1768150w0I LJJ;
    public int[] LJJI;
    public TEFocusSettings LJJII;
    public int LJJIIJ;
    public Rect LJJIIZI;
    public boolean LJJIL;
    public MeteringRectangle[] LJJJ;
    public MeteringRectangle[] LJJJI;
    public volatile boolean LJJJIL;
    public boolean LJJJJ;
    public OutputConfiguration LJJJJI;
    public boolean LJJJJIZL;
    public final Map<String, Integer> LJJJJJ;
    public final HashMap<Integer, String> LJJJJJL;
    public int LJJJJL;
    public ConditionVariable LJJJJLI;
    public final TransmitHandler LJJJJLL;
    public boolean LJJJJZ;
    public boolean LJJJJZI;
    public boolean LJJJLIIL;
    public boolean LJJJLL;
    public final List<OutputConfiguration> LJJJLZIJ;
    public final RunnableC1769280w27 LJJJZ;
    public final C1769030w1i LJJL;
    public final C1768900w1V LJJLI;
    public CameraCaptureSession.CaptureCallback LJJLIIIIJ;
    public final AtomicBoolean LJIILJJIL = new AtomicBoolean(false);
    public float LJIILLIIL = 0.0f;
    public float LJIIZILJ = 1.0f;
    public Range<Float> LJIJ = null;
    public int LJIJI = 0;
    public Rect LJIJJ = null;
    public InterfaceC1768170w0K LJIL = null;
    public int LJJIFFI = 0;
    public TEFrameRateRange LJJIII = new TEFrameRateRange(7, 30);
    public TransmitHandler LJJIIJZLJL = null;
    public PthreadHandlerThreadV2 LJJIIZ = null;
    public volatile boolean LJJIJ = false;
    public long LJJIJIIJI = 0;
    public long LJJIJIIJIL = 0;
    public long LJJIJIL = 0;
    public long LJJIJL = 0;
    public int LJJIJLIJ = 0;
    public boolean LJJIZ = false;

    public void LJIIIZ(C1768190w0M c1768190w0M, int i, InterfaceC1768130w0G interfaceC1768130w0G) {
    }

    public Range<Integer> LJIILIIL(Range<Integer> range) {
        return range;
    }

    public abstract void LJIILLIIL();

    public abstract int[] LJIJJ();

    public abstract int LJIL();

    public abstract int[] LJJIIJ();

    public boolean LJJIIZI(CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        return true;
    }

    public void LJJIJ(CaptureResult captureResult) {
    }

    public void LJJJI(int i, int i2) {
    }

    public void LJJJIL(int i) {
    }

    public abstract int LJJJJIZL();

    public void LJJJJJ() {
    }

    public void LJJJJJL() {
    }

    public abstract void LJJJJZ(InterfaceC1768430w0k interfaceC1768430w0k);

    public int LJJII() {
        return this.LJJJJL;
    }

    public final void LJFF() {
        Integer num = (Integer) this.LIZJ.get(CaptureRequest.CONTROL_AF_TRIGGER);
        if (num != null && num.intValue() == 1) {
            C1766350vxO.LIZLLL("TECameraModeBase", "need cancel af trigger");
            this.LIZJ.set(CaptureRequest.CONTROL_AF_TRIGGER, 2);
            LJII(this.LIZJ, null, null);
            this.LIZJ.set(CaptureRequest.CONTROL_AF_TRIGGER, 0);
            LJJJZ(this.LIZJ);
        }
    }

    public void LJIIJJI() {
        C1768930w1Y c1768930w1YLJZI = this.LJI.LJZI(false);
        if (this.LJII.q && c1768930w1YLJZI != null) {
            c1768930w1YLJZI.LIZJ(this.LJJL, this.LJI.LJLJJLL(TECameraSettings.TECameraPrivacyCertType.UNREGISTER_SENSOR));
        }
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = this.LJJIIZ;
        if (pthreadHandlerThreadV2 != null) {
            pthreadHandlerThreadV2.quitSafely();
            this.LJJIIZ = null;
            this.LJJIIJZLJL = null;
            C1766350vxO.LIZLLL("TECameraModeBase", "releaseCameraThread");
        }
    }

    public final float[] LJIJI() {
        if (this.LIZJ == null || this.LIZLLL == null) {
            this.LJFF.LJI(-432, -432, "Capture Session is null", this.LJIIIZ);
        }
        float[] fArr = (float[]) this.LIZ.get(CameraCharacteristics.LENS_INFO_AVAILABLE_APERTURES);
        if (fArr == null) {
            return new float[]{-1.0f, -1.0f};
        }
        return fArr;
    }

    public final List<Size> LJJI() {
        if (this.LJIIL == null) {
            this.LJIIL = (StreamConfigurationMap) this.LIZ.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        }
        if (!StreamConfigurationMap.isOutputSupportedFor(SurfaceTexture.class)) {
            C1766350vxO.LIZIZ("TECameraModeBase", "Output is not supported, ignore getBestPreviewSize operation.");
            return new ArrayList();
        }
        Size[] outputSizes = this.LJIIL.getOutputSizes(SurfaceTexture.class);
        ArrayList arrayList = new ArrayList();
        for (Size size : outputSizes) {
            arrayList.add(size);
        }
        return arrayList;
    }

    public final void LJJIJIIJIL() {
        C1768800w1L c1768800w1L = this.LJI;
        if (c1768800w1L != null) {
            c1768800w1L.LL();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openCameraLock failed, ");
        sb.append(Log.getStackTraceString(new Throwable()));
        C1766350vxO.LIZ("TECameraModeBase", StringBuilderCache.release(sb));
    }

    public final void LJJJLIIL() {
        try {
            final int iLJJJLL = LJJJLL();
            if (iLJJJLL != 0) {
                LJJIJIIJIL();
                Runnable runnable = new Runnable() { // from class: X.0w1z
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        TECameraModeBase tECameraModeBase = this.b;
                        tECameraModeBase.LJFF.LIZLLL(tECameraModeBase.LJII.b, iLJJJLL, "updateCapture : something wrong.", tECameraModeBase.LJIIIZ);
                    }
                };
                if (this.LJII.n) {
                    this.LJIIJJI.post(runnable);
                } else {
                    runnable.run();
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.fra1.TECameraModeBase", "triggerUpdateCaptureRequest", "java/lang/Exception", ProfileManager.VERSION);
            LJJIJIIJIL();
            C1766350vxO.LIZIZ("TECameraModeBase", O.C("triggerUpdateCaptureRequest failed: ", e.getMessage()));
        }
    }

    public final void LJJLIIIJ() {
        C1768800w1L c1768800w1L = this.LJI;
        if (c1768800w1L != null) {
            c1768800w1L.LLFF();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("waitCameraTaskDoneOrTimeout failed, ");
        sb.append(Log.getStackTraceString(new Throwable()));
        C1766350vxO.LIZ("TECameraModeBase", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1769370w2G
    public int LIZ() {
        if (this.LIZJ == null) {
            this.LJFF.LIZLLL(this.LJII.b, -100, "rollbackMeteringSessionRequest : param is null.", this.LJIIIZ);
            return -100;
        }
        LJJLIIIIJ(this.LJJIFFI);
        this.LIZJ.set(CaptureRequest.CONTROL_AE_MODE, 1);
        if (this.LJII.q) {
            this.LIZJ.set(CaptureRequest.CONTROL_AE_REGIONS, InterfaceC1769210w20.LIZ);
        }
        LJJJZ(this.LIZJ);
        C1766350vxO.LIZLLL("TECameraModeBase", "rollbackMeteringSessionRequest");
        return 0;
    }

    public final void LIZJ() {
        if (this.LIZLLL != null && Build.VERSION.SDK_INT >= 28) {
            C1768300w0X.LIZ("TECameraModeBase-abortSession");
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                this.LIZLLL.abortCaptures();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttv2.fra1.TECameraModeBase", "abortSession", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("abort session failed, e: ");
                sb.append(e.getMessage());
                C1766350vxO.LIZIZ("TECameraModeBase", StringBuilderCache.release(sb));
            }
            this.LJJJJ = true;
            C1766350vxO.LIZLLL("TECameraModeBase", "abort session...consume = " + (System.currentTimeMillis() - jCurrentTimeMillis));
            C1768300w0X.LIZIZ();
        }
    }

    public final Rect LJ() {
        Rect rect = this.LJJIIZI;
        if (rect == null) {
            C1766350vxO.LIZIZ("TECameraModeBase", "[VE_UI_TEST]Failed event: START_ZOOM. Code: -420. Reason: mActiveArraySize is null");
            C1766350vxO.LIZIZ("TECameraModeBase", "ActiveArraySize == null.");
            this.LJFF.LJI(-420, -420, "ActiveArraySize == null.", this.LJIIIZ);
            return null;
        }
        float f = this.LJIIZILJ;
        if (f >= 1.0f && f <= this.LJIILLIIL) {
            int iWidth = rect.width() / 2;
            int iHeight = this.LJJIIZI.height() / 2;
            int iWidth2 = (int) ((this.LJJIIZI.width() * 0.5f) / this.LJIIZILJ);
            int iHeight2 = (int) ((this.LJJIIZI.height() * 0.5f) / this.LJIIZILJ);
            return new Rect(iWidth - iWidth2, iHeight - iHeight2, iWidth + iWidth2, iHeight + iHeight2);
        }
        C1766350vxO.LIZIZ("TECameraModeBase", "[VE_UI_TEST]Failed event: START_ZOOM. Code: -420. Reason: invalid factor");
        C1766350vxO.LIZIZ("TECameraModeBase", "factor invalid.");
        this.LJFF.LJI(-420, -420, "factor invalid.", this.LJIIIZ);
        return null;
    }

    public void LJIIJ() throws CameraAccessException {
        TECameraProviderManager tECameraProviderManager;
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                if (!this.LJJJLIIL && (tECameraProviderManager = this.LJI.LJI) != null && tECameraProviderManager.LIZJ() != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.LJI.LJI.LIZJ());
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((OutputConfiguration) ((ArrayList) this.LJJJLZIJ).get(i)).addSurface((Surface) arrayList.get(i));
                        this.LJJJLIIL = true;
                    }
                }
                if (!this.LJJJJZI && this.LJJJLIIL) {
                    this.LIZLLL.finalizeOutputConfigurations(this.LJJJLZIJ);
                    this.LJJJJZI = true;
                    C1766350vxO.LIZ("TECameraModeBase", "finalizeOutputConfigurations in session onConfigured");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttv2.fra1.TECameraModeBase", "checkDeferredSurfaceHasReady", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final Handler LJIJJLI() {
        Handler handler;
        if (VEConfigCenter.getInstance().getValue("veabtest_record_thread_priority", 0) < 0 && (handler = TECameraServer.INSTANCE.getHandler()) != null) {
            return handler;
        }
        if (this.LJJIIZ == null) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("camera thread");
            this.LJJIIZ = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            C1766350vxO.LIZLLL("TECameraModeBase", "getCameraHandler, init camera thread");
        }
        if (this.LJJIIJZLJL == null) {
            TransmitHandler transmitHandler = new TransmitHandler(this.LJJIIZ.getLooper());
            QmiHandler.setName2(transmitHandler, "TECameraModeBase_getCameraHandler_mCameraThreadHandler");
            this.LJJIIJZLJL = transmitHandler;
        }
        return this.LJJIIJZLJL;
    }

    public final int[] LJJIII() {
        if (this.LIZJ == null || this.LIZLLL == null) {
            this.LJFF.LJI(-430, -430, "Capture Session is null", this.LJIIIZ);
        }
        Range range = (Range) this.LIZ.get(CameraCharacteristics.SENSOR_INFO_SENSITIVITY_RANGE);
        if (range != null && ((Integer) range.getUpper()).intValue() >= 800 && ((Integer) range.getLower()).intValue() <= 100) {
            return new int[]{((Integer) range.getUpper()).intValue(), ((Integer) range.getLower()).intValue()};
        }
        return new int[]{-1, -1};
    }

    public final long[] LJJIIJZLJL() {
        if (this.LIZJ == null || this.LIZLLL == null) {
            this.LJFF.LJI(-431, -431, "Capture Session is null", this.LJIIIZ);
        }
        Range range = (Range) this.LIZ.get(CameraCharacteristics.SENSOR_INFO_EXPOSURE_TIME_RANGE);
        if (range == null) {
            return new long[]{-1, -1};
        }
        return new long[]{((Long) range.getUpper()).longValue(), ((Long) range.getLower()).longValue()};
    }

    public final int LJJIJLIJ() {
        if (this.LIZJ == null) {
            this.LJFF.LIZLLL(this.LJII.b, -100, "rollbackNormalSessionRequest : param is null.", this.LJIIIZ);
            return -100;
        }
        LJJLIIIIJ(this.LJJIFFI);
        this.LIZJ.set(CaptureRequest.CONTROL_AF_TRIGGER, 2);
        this.LIZJ.set(CaptureRequest.CONTROL_AF_MODE, Integer.valueOf(LJIL()));
        this.LIZJ.set(CaptureRequest.CONTROL_AE_MODE, 1);
        if (this.LJII.q) {
            CaptureRequest.Builder builder = this.LIZJ;
            CaptureRequest.Key key = CaptureRequest.CONTROL_AE_REGIONS;
            MeteringRectangle[] meteringRectangleArr = InterfaceC1769210w20.LIZ;
            builder.set(key, meteringRectangleArr);
            this.LIZJ.set(CaptureRequest.CONTROL_AF_REGIONS, meteringRectangleArr);
        }
        LJJJZ(this.LIZJ);
        C1766350vxO.LIZLLL("TECameraModeBase", "rollbackNormalSessionRequest");
        return 0;
    }

    public final void LJJJ() {
        C1768850w1Q c1768850w1Q = this.LIZIZ;
        CameraCharacteristics cameraCharacteristics = this.LIZ;
        TECameraSettings tECameraSettings = this.LJII;
        TEFrameRateRange tEFrameRateRange = tECameraSettings.c;
        int i = tEFrameRateRange.a;
        int i2 = tEFrameRateRange.b;
        int i3 = tECameraSettings.Q;
        int i4 = tECameraSettings.d;
        c1768850w1Q.getClass();
        this.LJJIII = C1768850w1Q.LIZJ(cameraCharacteristics, i, i2, i3, i4);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Set Fps Range: ");
        sb.append(this.LJJIII.toString());
        sb.append(", strategy: ");
        sb.append(this.LJII.Q);
        C1766350vxO.LIZLLL("TECameraModeBase", StringBuilderCache.release(sb));
    }

    public final void LJJJJL() throws CameraAccessException {
        C1769190w1y c1769190w1y = new C1769190w1y();
        if (this.LIZLLL == null) {
            c1769190w1y.LIZIZ = "Capture Session is null";
            C1766350vxO.LIZIZ("TECameraModeBase", O.C("stopRepeating: ", c1769190w1y.LIZIZ));
            return;
        }
        try {
            this.LIZLLL.stopRepeating();
        } catch (CameraAccessException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.fra1.TECameraModeBase", "stopRepeating", "android/hardware/camera2/CameraAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            e.getMessage();
        } catch (IllegalStateException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.ttv2.fra1.TECameraModeBase", "stopRepeating", "java/lang/IllegalStateException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            e2.getMessage();
        }
    }

    public void LJIIL() {
        TECameraSettings tECameraSettings;
        if (this.LJI != null && (tECameraSettings = this.LJII) != null && tECameraSettings.n) {
            C1766350vxO.LIZLLL("TECameraModeBase", "close session process...state = " + this.LJI.LJJIZ);
            if (this.LJI.LJJIZ == 2) {
                this.LJI.LLFF();
            }
        }
        boolean z = false;
        this.LJJJIL = false;
        if (this.LJIIIZ == null) {
            C1766350vxO.LIZIZ("TECameraModeBase", "close session process...device is null");
            return;
        }
        if (this.LIZLLL == null) {
            C1766350vxO.LIZIZ("TECameraModeBase", "close session process...session is null");
            return;
        }
        if (!this.LJJJJ && this.LJII.P1) {
            LIZJ();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.LJII.V1) {
            try {
                C1769160w1v c1769160w1v = this.LJIIJ;
                if (c1769160w1v != null) {
                    c1769160w1v.LIZ(true);
                }
                this.LIZLLL.stopRepeating();
                this.LIZLLL.close();
                z = true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttv2.fra1.TECameraModeBase", "closePreviewSession", "java/lang/Exception", ProfileManager.VERSION);
                C1766350vxO.LIZLLL("TECameraModeBase", "close session err: " + e.getMessage());
            }
        }
        this.LIZLLL = null;
        MeteringRectangle[] meteringRectangleArr = LJJLIIIJ;
        this.LJJJ = meteringRectangleArr;
        this.LJJJI = meteringRectangleArr;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        C1767520vzH.LIZ(jCurrentTimeMillis2, "te_record_camera2_close_session_cost");
        this.LJIIZILJ = 1.0f;
        C1766350vxO.LIZLLL("TECameraModeBase", "close session...consume = " + jCurrentTimeMillis2 + ", hasClose: " + z);
    }

    public final void LJIIZILJ() {
        Bundle bundle;
        C1768300w0X.LIZ("TECameraModeBase-fillFeatures");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJII.b);
        sb.append("_");
        sb.append(this.LJII.d);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("fillFeatures key = ");
        sb2.append(strRelease);
        C1766350vxO.LIZ("TECameraModeBase", StringBuilderCache.release(sb2));
        if (((HashMap) this.LJI.LJIIZILJ).containsKey(strRelease)) {
            bundle = (Bundle) ((HashMap) this.LJI.LJIIZILJ).get(strRelease);
        } else {
            bundle = new Bundle();
            ((HashMap) this.LJI.LJIIZILJ).put(strRelease, bundle);
        }
        bundle.putParcelable("camera_preview_size", this.LJII.v);
        if (this.LIZ != null && this.LJIILIIL != null) {
            TEFocusParameters tEFocusParameters = new TEFocusParameters();
            tEFocusParameters.a = (Rect) this.LIZ.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
            tEFocusParameters.b = (Rect) this.LJIILIIL.get(CaptureRequest.SCALER_CROP_REGION);
            tEFocusParameters.d = ((Integer) this.LIZ.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AE)).intValue();
            tEFocusParameters.c = ((Integer) this.LIZ.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AF)).intValue();
            bundle.putParcelable("camera_focus_parameters", tEFocusParameters);
        }
        bundle.putInt("camera_sensor_orientation", this.LJII.e);
        C1768300w0X.LIZIZ();
    }

    public final float[] LJJIFFI() {
        if (this.LIZIZ != null && this.LJIILIIL != null && this.LIZLLL != null && this.LIZJ != null) {
            float[] fArr = new float[2];
            double[] dArr = new double[2];
            SizeF sizeF = (SizeF) this.LIZ.get(CameraCharacteristics.SENSOR_INFO_PHYSICAL_SIZE);
            Rect rect = (Rect) this.LIZ.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
            Size size = (Size) this.LIZ.get(CameraCharacteristics.SENSOR_INFO_PIXEL_ARRAY_SIZE);
            Float f = (Float) this.LIZJ.get(CaptureRequest.LENS_FOCAL_LENGTH);
            if (f != null && f.floatValue() != 0.0f) {
                int iAbs = StrictMath.abs(rect.right - rect.left);
                int iAbs2 = StrictMath.abs(rect.top - rect.bottom);
                TEFrameSizei tEFrameSizei = this.LJII.v;
                int i = tEFrameSizei.a;
                if (iAbs * tEFrameSizei.b >= i / iAbs2) {
                    dArr[0] = StrictMath.atan(((sizeF.getWidth() * iAbs) / size.getWidth()) / (f.floatValue() * 2.0f)) * 2.0d;
                    dArr[1] = StrictMath.atan(((((sizeF.getHeight() * iAbs2) / size.getHeight()) * (i / r5)) / (iAbs / iAbs2)) / (f.floatValue() * 2.0f)) * 2.0d;
                } else {
                    dArr[1] = StrictMath.atan(((sizeF.getHeight() * iAbs2) / size.getHeight()) / (f.floatValue() * 2.0f)) * 2.0d;
                    dArr[0] = StrictMath.atan(((((sizeF.getWidth() * iAbs) / size.getWidth()) * (r5 / i)) / (iAbs2 / iAbs)) / (f.floatValue() * 2.0f)) * 2.0d;
                }
            }
            fArr[0] = (float) ((dArr[1] * 180.0d) / 3.141592653589793d);
            fArr[1] = (float) ((dArr[0] * 180.0d) / 3.141592653589793d);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Camera2:verticalFOV = ");
            sb.append(fArr[0]);
            sb.append(",horizontalFOV = ");
            sb.append(fArr[1]);
            C1766350vxO.LIZ("TECameraModeBase", StringBuilderCache.release(sb));
            return fArr;
        }
        C1766350vxO.LJ("TECameraModeBase", "Env is null");
        return new float[]{-2.0f, -2.0f};
    }

    public int LJJIJIL() {
        TEFrameSizei tEFrameSizei;
        C1768300w0X.LIZ("TECameraModeBase-prepareProvider");
        TECameraProviderManager tECameraProviderManager = this.LJI.LJI;
        if (this.LJIIIZ != null && tECameraProviderManager != null) {
            if (this.LJIIL == null) {
                this.LJIIL = (StreamConfigurationMap) this.LIZ.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
            }
            if (tECameraProviderManager.LIZLLL().LJFF) {
                InterfaceC1768170w0K interfaceC1768170w0K = this.LJIL;
                AbstractC1768330w0a abstractC1768330w0a = tECameraProviderManager.LIZ;
                if (abstractC1768330w0a == null) {
                    C1766350vxO.LIZIZ("TECameraProviderManager", "provider is null!");
                } else {
                    abstractC1768330w0a.LJIIIZ = interfaceC1768170w0K;
                }
                InterfaceC1766290vxI interfaceC1766290vxI = this.LJIJJLI;
                AbstractC1768330w0a abstractC1768330w0a2 = tECameraProviderManager.LIZ;
                if (abstractC1768330w0a2 == null) {
                    C1766350vxO.LIZIZ("TECameraProviderManager", "setPictureSizeCallback provider is null!");
                } else {
                    abstractC1768330w0a2.LJIIJ = interfaceC1766290vxI;
                }
                StreamConfigurationMap streamConfigurationMap = this.LJIIL;
                AbstractC1768330w0a abstractC1768330w0a3 = tECameraProviderManager.LIZ;
                if (abstractC1768330w0a3 != null) {
                    abstractC1768330w0a3.LJIILIIL(streamConfigurationMap, null);
                }
                this.LJII.v = tECameraProviderManager.LIZIZ();
                TEFrameSizei tEFrameSizei2 = this.LJII.v;
                if (tEFrameSizei2 != null) {
                    this.LJFF.LJI(50, 0, tEFrameSizei2.toString(), this.LJIIIZ);
                }
            } else {
                StreamConfigurationMap streamConfigurationMap2 = this.LJIIL;
                TEFrameSizei tEFrameSizei3 = this.LJII.v;
                AbstractC1768330w0a abstractC1768330w0a4 = tECameraProviderManager.LIZ;
                if (abstractC1768330w0a4 != null) {
                    abstractC1768330w0a4.LJIILIIL(streamConfigurationMap2, tEFrameSizei3);
                }
                TECameraSettings tECameraSettings = this.LJII;
                AbstractC1768330w0a abstractC1768330w0a5 = tECameraProviderManager.LIZ;
                if (!abstractC1768330w0a5.LJFF) {
                    tEFrameSizei = abstractC1768330w0a5.LIZJ;
                } else {
                    tEFrameSizei = new TEFrameSizei(1080, 1920);
                }
                tECameraSettings.w = tEFrameSizei;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Camera provider type: ");
            sb.append(tECameraProviderManager.LJ());
            C1766350vxO.LIZLLL("TECameraModeBase", StringBuilderCache.release(sb));
            if (tECameraProviderManager.LJ() != 1 && tECameraProviderManager.LJ() != 16) {
                if (tECameraProviderManager.LJ() != 2) {
                    if (tECameraProviderManager.LJ() == 8) {
                        SurfaceTexture surfaceTextureLJFF = tECameraProviderManager.LJFF();
                        TEFrameSizei tEFrameSizei4 = this.LJII.v;
                        surfaceTextureLJFF.setDefaultBufferSize(tEFrameSizei4.a, tEFrameSizei4.b);
                    } else if (tECameraProviderManager.LJ() != 32) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Unsupported camera provider type : ");
                        sb2.append(tECameraProviderManager.LJ());
                        C1766350vxO.LIZIZ("TECameraModeBase", StringBuilderCache.release(sb2));
                        return -200;
                    }
                }
            } else {
                if (tECameraProviderManager.LJFF() == null) {
                    C1766350vxO.LIZIZ("TECameraModeBase", "SurfaceTexture is null.");
                    return -100;
                }
                SurfaceTexture surfaceTextureLJFF2 = tECameraProviderManager.LJFF();
                TEFrameSizei tEFrameSizei5 = this.LJII.v;
                surfaceTextureLJFF2.setDefaultBufferSize(tEFrameSizei5.a, tEFrameSizei5.b);
            }
            C1768300w0X.LIZIZ();
            return 0;
        }
        C1766350vxO.LIZIZ("TECameraModeBase", "CameraDevice or ProviderManager is null!");
        return -100;
    }

    public int LJJJLL() {
        C1768300w0X.LIZ("TECameraModeBase-updateCapture");
        if (this.LJI.LJI != null && this.LIZJ != null) {
            C1768850w1Q c1768850w1Q = this.LIZIZ;
            CameraCharacteristics cameraCharacteristics = this.LIZ;
            c1768850w1Q.getClass();
            if (C1768850w1Q.LJIIIIZZ(cameraCharacteristics) && (!(this instanceof C1768840w1P))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Stabilization Supported, toggle = ");
                sb.append(this.LJII.f8348X);
                C1766350vxO.LIZLLL("TECameraModeBase", StringBuilderCache.release(sb));
                C1768850w1Q c1768850w1Q2 = this.LIZIZ;
                CameraCharacteristics cameraCharacteristics2 = this.LIZ;
                CaptureRequest.Builder builder = this.LIZJ;
                TECameraSettings tECameraSettings = this.LJII;
                boolean z = tECameraSettings.f8348X;
                int i = tECameraSettings.f8349Y;
                c1768850w1Q2.getClass();
                if (C1768850w1Q.LIZ(cameraCharacteristics2, builder, z, i) == 0 && this.LJII.f8348X) {
                    this.LJFF.LJI(113, 1, "enable stablization", this.LJIIIZ);
                }
            }
            this.LIZJ.set(CaptureRequest.CONTROL_MODE, 1);
            LJJJ();
            Range<Integer> rangeLJIILIIL = LJIILIIL(new Range<>(Integer.valueOf(this.LJJIII.a / this.LJII.c.c), Integer.valueOf(this.LJJIII.b / this.LJII.c.c)));
            this.LIZJ.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, rangeLJIILIIL);
            this.LJFF.LJI(BuildConfig.VERSION_CODE, 0, rangeLJIILIIL.toString(), null);
            this.LIZJ.set(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(this.LJIJI));
            LJJLIIIIJ(this.LJJIFFI);
            if (Float.compare(this.LJII.C2, 1.0f) != 0) {
                float fMin = Math.min(this.LJII.C2, this.LJIILLIIL);
                this.LJIIZILJ = fMin;
                if (this.LJII.G2) {
                    if (Build.VERSION.SDK_INT < 30) {
                        Rect rectLJ = LJ();
                        if (rectLJ == null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("calculateV2 default crop_region fail! zoom = ");
                            sb2.append(this.LJIIZILJ);
                            C1766350vxO.LJ("TECameraModeBase", StringBuilderCache.release(sb2));
                        } else {
                            this.LIZJ.set(CaptureRequest.SCALER_CROP_REGION, rectLJ);
                            this.LJIJJ = rectLJ;
                        }
                    } else {
                        this.LIZJ.set(CaptureRequest.CONTROL_ZOOM_RATIO, Float.valueOf(fMin));
                    }
                } else {
                    Rect rectLIZLLL = LIZLLL(fMin);
                    if (rectLIZLLL == null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("calculate default crop_region fail! zoom = ");
                        sb3.append(this.LJIIZILJ);
                        C1766350vxO.LJ("TECameraModeBase", StringBuilderCache.release(sb3));
                    } else {
                        this.LIZJ.set(CaptureRequest.SCALER_CROP_REGION, rectLIZLLL);
                        this.LJIJJ = rectLIZLLL;
                    }
                }
            }
            C1769190w1y c1769190w1yLJJJZ = LJJJZ(this.LIZJ);
            if (!c1769190w1yLJJJZ.LIZ) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("first request failed: ");
                sb4.append(c1769190w1yLJJJZ.LIZIZ);
                C1766350vxO.LIZIZ("TECameraModeBase", StringBuilderCache.release(sb4));
            }
            this.LJII.e = ((Integer) this.LIZ.get(CameraCharacteristics.SENSOR_ORIENTATION)).intValue();
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("mCameraSettings.mRotation = ");
            sb5.append(this.LJII.e);
            sb5.append(", mCameraSettings:");
            sb5.append(this.LJII.hashCode());
            C1766350vxO.LIZLLL("TECameraModeBase", StringBuilderCache.release(sb5));
            this.LJI.LLF(3);
            LJIIZILJ();
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("send capture request...");
            sb6.append(this.LIZLLL);
            C1766350vxO.LIZLLL("TECameraModeBase", StringBuilderCache.release(sb6));
            this.LJFF.LIZIZ("TECamera2 preview", this.LJI);
            C1768300w0X.LIZIZ();
            return 0;
        }
        C1766350vxO.LIZIZ("TECameraModeBase", "update capture failed");
        return -100;
    }

    public final C1769190w1y LJI(CaptureRequest.Builder builder) {
        return LJII(builder, this.LJJLIIIIJ, LJIJJLI());
    }

    public final C1769190w1y LJJJZ(CaptureRequest.Builder builder) {
        return LJJL(builder, this.LJJLIIIIJ, LJIJJLI());
    }

    public final CaptureRequest.Builder LJIILJJIL(int i) {
        CaptureRequest.Builder builderCreateCaptureRequest = null;
        if (i <= 6 && i >= 1) {
            CameraDevice cameraDevice = this.LJIIIZ;
            if (cameraDevice != null) {
                try {
                    builderCreateCaptureRequest = cameraDevice.createCaptureRequest(i);
                    return builderCreateCaptureRequest;
                } catch (CameraAccessException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ttv2.fra1.TECameraModeBase", "createCaptureRequestBuilder", "android/hardware/camera2/CameraAccessException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return builderCreateCaptureRequest;
                } catch (IllegalStateException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.ttv2.fra1.TECameraModeBase", "createCaptureRequestBuilder", "java/lang/IllegalStateException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }
            return builderCreateCaptureRequest;
        }
        C1766350vxO.LIZIZ("TECameraModeBase", "createCaptureRequestBuilder, template invalid, must be [1, 6]");
        return null;
    }

    public static boolean LJJIIZ(TotalCaptureResult totalCaptureResult) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        boolean z;
        if (totalCaptureResult == null) {
            C1766350vxO.LIZIZ("TECameraModeBase", "isBestCaptureState return cause by TotalCaptureResult is null.");
            return false;
        }
        try {
            Integer num = (Integer) totalCaptureResult.get(TotalCaptureResult.CONTROL_AF_STATE);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            Integer num2 = (Integer) totalCaptureResult.get(TotalCaptureResult.CONTROL_AE_STATE);
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            } else {
                iIntValue2 = 0;
            }
            Integer num3 = (Integer) totalCaptureResult.get(TotalCaptureResult.CONTROL_AWB_STATE);
            if (num3 != null) {
                iIntValue3 = num3.intValue();
            } else {
                iIntValue3 = 0;
            }
            if (iIntValue3 != 2 && iIntValue3 != 3) {
                z = false;
            } else {
                z = true;
            }
            if ((iIntValue != 4 && iIntValue != 2) || iIntValue2 != 2 || !z) {
                return false;
            }
            return true;
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.fra1.TECameraModeBase", "isBestCaptureState", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            C1766350vxO.LJ("TECameraModeBase", O.C("TotalCaptureResult was already closed: ", e.toString()));
            return false;
        }
    }

    public static void LJJJJ(TotalCaptureResult totalCaptureResult) {
        if (totalCaptureResult != null && Build.VERSION.SDK_INT >= 24) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showAEInfo iso=");
            sb.append(totalCaptureResult.get(CaptureResult.SENSOR_SENSITIVITY));
            sb.append(", exposureTime=");
            sb.append(totalCaptureResult.get(CaptureResult.SENSOR_EXPOSURE_TIME));
            sb.append(", sensitivityBoost=");
            sb.append(totalCaptureResult.get(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST));
            sb.append(", ev=");
            sb.append(totalCaptureResult.get(CaptureResult.CONTROL_AE_EXPOSURE_COMPENSATION));
            C1765120vvP.LJI("TECameraModeBase", StringBuilderCache.release(sb));
        }
    }

    public final Rect LIZLLL(float f) {
        CameraCharacteristics cameraCharacteristics = this.LIZ;
        if (cameraCharacteristics != null && this.LIZJ != null) {
            float fFloatValue = ((Float) cameraCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM)).floatValue();
            Rect rect = (Rect) this.LIZ.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
            int iWidth = (int) (rect.width() / fFloatValue);
            int iHeight = (int) (rect.height() / fFloatValue);
            int iWidth2 = (int) (((rect.width() - iWidth) / fFloatValue) * f);
            int iHeight2 = (int) (((rect.height() - iHeight) / fFloatValue) * f);
            int i = iWidth2 - (iWidth2 & 3);
            int i2 = iHeight2 - (iHeight2 & 3);
            return new Rect(i, i2, rect.width() - i, rect.height() - i2);
        }
        this.LJFF.LIZLLL(this.LJII.b, -420, "Camera info is null, may be you need reopen camera.", this.LJIIIZ);
        return null;
    }

    public final void LJJIJL(boolean z) {
        TECameraSettings tECameraSettings = this.LJII;
        if (tECameraSettings.d != 0) {
            return;
        }
        CaptureRequest.Builder builder = this.LIZJ;
        if (builder == null) {
            C1766350vxO.LIZIZ("TECameraModeBase", "resetPreviewAfterFlashCapture failed, no builder");
            return;
        }
        int i = tECameraSettings.b1;
        if (i == 3) {
            if (this.LJJIL) {
                builder.set(CaptureRequest.CONTROL_AE_MODE, 3);
                this.LIZJ.set(CaptureRequest.FLASH_MODE, 1);
            }
        } else if (i == 2 && z) {
            builder.set(CaptureRequest.CONTROL_AF_TRIGGER, 2);
            LJII(this.LIZJ, null, null);
        }
        if (z) {
            this.LIZJ.set(CaptureRequest.CONTROL_AF_TRIGGER, 0);
        }
        this.LIZJ.set(CaptureRequest.CONTROL_AF_MODE, 4);
        this.LIZJ.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 0);
        LJJJZ(this.LIZJ);
    }

    public final void LJJLIIIIJ(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("don't use faceae, strategy = ");
                    sb.append(i);
                    C1766350vxO.LIZLLL("TECameraModeBase", StringBuilderCache.release(sb));
                    return;
                }
                LJJJJI(this.LIZJ);
                C1766350vxO.LIZLLL("TECameraModeBase", "use faceae for all");
                return;
            }
            if (this.LJII.d != 0) {
                return;
            }
            LJJJJI(this.LIZJ);
            C1766350vxO.LIZLLL("TECameraModeBase", "use faceae for rear");
            return;
        }
        if (this.LJII.d != 1) {
            return;
        }
        LJJJJI(this.LIZJ);
        C1766350vxO.LIZLLL("TECameraModeBase", "use faceae for front");
    }

    public final void LJJIZ(Object obj) {
        Class[] clsArr;
        CameraDevice cameraDevice = (CameraDevice) obj;
        this.LJIIIZ = cameraDevice;
        if (this.LJII.r) {
            if (cameraDevice == null) {
                C1766350vxO.LIZIZ("TECameraModeBase", "dynamicProxyCameraDevice failed, camera device is null.");
                return;
            }
            int i = Build.VERSION.SDK_INT;
            if (i != 31 && i != 32 && i != 29) {
                return;
            }
            try {
                Field declaredField = cameraDevice.getClass().getDeclaredField("mRemoteDevice");
                declaredField.setAccessible(true);
                Object obj2 = declaredField.get(this.LJIIIZ);
                Field declaredField2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.hardware.camera2.impl.ICameraDeviceUserWrapper").getDeclaredField("mRemoteDevice");
                declaredField2.setAccessible(true);
                Object obj3 = declaredField2.get(obj2);
                C1769160w1v c1769160w1v = new C1769160w1v(obj3);
                this.LJIIJ = c1769160w1v;
                Class<?> cls = obj3.getClass();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                C02OK.LIZ(cls, linkedHashSet);
                ArrayList arrayList = new ArrayList(linkedHashSet);
                if (!arrayList.isEmpty()) {
                    clsArr = (Class[]) arrayList.toArray(new Class[0]);
                } else {
                    clsArr = new Class[0];
                }
                declaredField2.set(obj2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(obj3.getClass().getClassLoader(), clsArr, c1769160w1v));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("dynamicProxyCameraDevice success, iCameraDeviceUserWrapper = ");
                sb.append(obj2);
                sb.append(", iCameraDeviceUser = ");
                sb.append(obj3);
                C1766350vxO.LIZLLL("TECameraModeBase", StringBuilderCache.release(sb));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttv2.fra1.TECameraModeBase", "dynamicProxyCameraDevice", "java/lang/Exception", ProfileManager.VERSION);
                C1766350vxO.LIZJ("TECameraModeBase", "dynamicProxyCameraDevice failed, exception occurred: ", e);
            }
        }
    }

    public final void LJJJJI(CaptureRequest.Builder builder) {
        if (this.LJII.H1) {
            C1766350vxO.LIZ("TECameraModeBase", "startCameraFaceDetectWithFullFirst");
            int[] iArr = this.LJJI;
            if (iArr != null) {
                if (C1766340vxN.LJ(iArr, 2)) {
                    builder.set(CaptureRequest.STATISTICS_FACE_DETECT_MODE, 2);
                    builder.set(CaptureRequest.CONTROL_SCENE_MODE, 1);
                    return;
                } else if (C1766340vxN.LJ(this.LJJI, 1)) {
                    builder.set(CaptureRequest.STATISTICS_FACE_DETECT_MODE, 1);
                    builder.set(CaptureRequest.CONTROL_SCENE_MODE, 1);
                    return;
                } else {
                    if (!C1766340vxN.LJ(this.LJJI, 0)) {
                        return;
                    }
                    C1766350vxO.LJ("TECameraModeBase", "FaceDetect is not supported!");
                    return;
                }
            }
            C1766350vxO.LIZ("TECameraModeBase", "FaceDetect is not supported!");
            return;
        }
        C1766350vxO.LIZ("TECameraModeBase", "startCameraFaceDetectWithSimpleFirst");
        int[] iArr2 = this.LJJI;
        if (iArr2 != null) {
            if (C1766340vxN.LJ(iArr2, 1)) {
                builder.set(CaptureRequest.STATISTICS_FACE_DETECT_MODE, 1);
                builder.set(CaptureRequest.CONTROL_SCENE_MODE, 1);
                return;
            } else if (C1766340vxN.LJ(this.LJJI, 2)) {
                builder.set(CaptureRequest.STATISTICS_FACE_DETECT_MODE, 2);
                builder.set(CaptureRequest.CONTROL_SCENE_MODE, 1);
                return;
            } else {
                if (!C1766340vxN.LJ(this.LJJI, 0)) {
                    return;
                }
                C1766350vxO.LJ("TECameraModeBase", "FaceDetect is not supported!");
                return;
            }
        }
        C1766350vxO.LIZ("TECameraModeBase", "FaceDetect is not supported!");
    }

    public void LJJJJLI(int i) {
        boolean z;
        boolean z2;
        C1769190w1y c1769190w1yLJJJZ;
        int i2;
        if (this.LIZJ == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("switchFlashMode failed, mode: ");
            sb.append(i);
            C1766350vxO.LIZIZ("TECameraModeBase", StringBuilderCache.release(sb));
            return;
        }
        int i3 = this.LJJJJL;
        int i4 = 1;
        if (i3 != -1 && i3 != 0 && i == 0) {
            z = true;
        } else {
            z = false;
        }
        LJJJLZIJ(i);
        TECameraSettings tECameraSettings = this.LJII;
        if (tECameraSettings != null && tECameraSettings.C3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            InterfaceC1768760w1H interfaceC1768760w1H = this.LJFF;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("camera2 will change flash mode ");
            sb2.append(i);
            interfaceC1768760w1H.LJI(104, 0, StringBuilderCache.release(sb2), null);
        }
        if (z) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.LJJJJLI == null) {
                this.LJJJJLI = new ConditionVariable();
            }
            this.LJJJJLI.close();
            c1769190w1yLJJJZ = LJJL(this.LIZJ, new CameraCaptureSession.CaptureCallback() { // from class: X.0w1u
                @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
                public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
                    this.LIZ.LJJJJLI.open();
                    C1766350vxO.LIZLLL("TECameraModeBase", "onCaptureCompleted");
                }

                @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
                public final void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
                    this.LIZ.LJJJJLI.open();
                    C1766350vxO.LIZIZ("TECameraModeBase", "set flash failed");
                }

                @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
                public final void onCaptureBufferLost(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, Surface surface, long j) {
                    this.LIZ.LJJJJLI.open();
                    C1766350vxO.LIZIZ("TECameraModeBase", "set flash request abort");
                }
            }, this.LJJJJLL);
            if (!this.LJJJJLI.block(33L)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("close flash: ");
                sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb3.append("ms");
                C1766350vxO.LIZLLL("TECameraModeBase", StringBuilderCache.release(sb3));
            }
            LJJJZ(this.LIZJ);
        } else {
            c1769190w1yLJJJZ = LJJJZ(this.LIZJ);
        }
        if (z2) {
            InterfaceC1768760w1H interfaceC1768760w1H2 = this.LJFF;
            if (c1769190w1yLJJJZ.LIZ) {
                i2 = 0;
            } else {
                i2 = -418;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("camera2 did change flash mode ");
            sb4.append(i);
            interfaceC1768760w1H2.LJI(105, i2, StringBuilderCache.release(sb4), null);
        }
        if (!c1769190w1yLJJJZ.LIZ) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("[VE_UI_TEST]Failed event: TOGGLE_TORCH. Code: -100. Reason: ");
            sb5.append(c1769190w1yLJJJZ.LIZIZ);
            C1766350vxO.LIZIZ("TECameraModeBase", StringBuilderCache.release(sb5));
            this.LJFF.LJI(-100, -100, c1769190w1yLJJJZ.LIZIZ, this.LJIIIZ);
            return;
        }
        if (!z2) {
            return;
        }
        InterfaceC1768760w1H interfaceC1768760w1H3 = this.LJFF;
        if (i == 0) {
            i4 = 0;
        }
        interfaceC1768760w1H3.LJ(i4, "torch success");
    }

    public final void LJJJLZIJ(int i) {
        int iIntValue;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateFlashModeParam: ");
        sb.append(i);
        C1766350vxO.LIZLLL("TECameraModeBase", StringBuilderCache.release(sb));
        this.LJJJJL = i;
        CaptureRequest.Builder builder = this.LIZJ;
        if (builder == null) {
            C1766350vxO.LIZIZ("TECameraModeBase", "[VE_UI_TEST]Failed event: TOGGLE_TORCH. Code: -100. Reason: mCaptureRequestBuilder is null");
            this.LJFF.LIZLLL(this.LJII.b, -100, "switchFlashMode : CaptureRequest.Builder is null", this.LJIIIZ);
            return;
        }
        Integer num = (Integer) builder.get(CaptureRequest.FLASH_MODE);
        if (num == null) {
            iIntValue = 0;
        } else {
            iIntValue = num.intValue();
        }
        if (i == 1) {
            if (this.LJII.d == 1) {
                C1766350vxO.LIZIZ("TECameraModeBase", "[VE_UI_TEST]Failed event: TOGGLE_TORCH. Code: -416. Reason: not support torch");
                C1766350vxO.LJ("TECameraModeBase", "flash on is not supported in front camera!");
                return;
            } else {
                this.LIZJ.set(CaptureRequest.CONTROL_AE_MODE, 3);
                this.LIZJ.set(CaptureRequest.FLASH_MODE, 1);
                this.LJJIL = true;
                return;
            }
        }
        if (i == 0) {
            this.LJJIL = false;
            if (iIntValue == 0) {
                C1766350vxO.LIZLLL("TECameraModeBase", "switchFlashMode flashStatus == FLASH_MODE_OFF");
                return;
            } else {
                this.LIZJ.set(CaptureRequest.CONTROL_AE_MODE, 1);
                this.LIZJ.set(CaptureRequest.FLASH_MODE, 0);
                return;
            }
        }
        if (i == 2) {
            this.LJJIL = false;
            if (iIntValue == 2) {
                C1766350vxO.LIZLLL("TECameraModeBase", "switchFlashMode flashStatus == FLASH_MODE_TORCH");
                return;
            } else {
                this.LIZJ.set(CaptureRequest.CONTROL_AE_MODE, 1);
                this.LIZJ.set(CaptureRequest.FLASH_MODE, 2);
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[VE_UI_TEST]Failed event: TOGGLE_TORCH. Code: -416. Reason: not support flash mode ");
        sb2.append(i);
        C1766350vxO.LIZIZ("TECameraModeBase", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("not support flash mode: ");
        sb3.append(i);
        C1766350vxO.LIZIZ("TECameraModeBase", StringBuilderCache.release(sb3));
    }

    public final void LJJJJLL(CaptureRequest.Builder builder) {
        Integer num;
        if (this.LIZJ == null) {
            C1766350vxO.LIZIZ("TECameraModeBase", "syncPreviewParam failed, no preview builder");
            return;
        }
        builder.set(CaptureRequest.CONTROL_AE_REGIONS, this.LJJJI);
        builder.set(CaptureRequest.CONTROL_AF_REGIONS, this.LJJJ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ae regions: ");
        sb.append(Arrays.toString(this.LJJJI));
        sb.append(", af regions: ");
        sb.append(Arrays.toString(this.LJJJ));
        C1766350vxO.LIZLLL("TECameraModeBase", StringBuilderCache.release(sb));
        CaptureRequest.Builder builder2 = this.LIZJ;
        Integer num2 = (Integer) builder2.get(CaptureRequest.CONTROL_AE_MODE);
        if (num2 != null) {
            if (num2.intValue() == 3) {
                builder.set(CaptureRequest.CONTROL_AE_MODE, 3);
                builder.set(CaptureRequest.FLASH_MODE, 1);
            } else if (num2.intValue() == 1 && (num = (Integer) builder2.get(CaptureRequest.FLASH_MODE)) != null && num.intValue() == 2) {
                builder.set(CaptureRequest.CONTROL_AE_MODE, 1);
                builder.set(CaptureRequest.FLASH_MODE, 2);
            }
        }
        Object obj = this.LIZJ.get(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE);
        if (obj != null) {
            builder.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, obj);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sync fpsRange: ");
            sb2.append(obj);
            C1766350vxO.LIZ("TECameraModeBase", StringBuilderCache.release(sb2));
        }
        if (Build.VERSION.SDK_INT < 30) {
            Rect rect = this.LJIJJ;
            if (rect != null) {
                builder.set(CaptureRequest.SCALER_CROP_REGION, rect);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("sync crop region: ");
                sb3.append(this.LJIJJ);
                C1766350vxO.LIZ("TECameraModeBase", StringBuilderCache.release(sb3));
            }
        } else {
            builder.set(CaptureRequest.CONTROL_ZOOM_RATIO, Float.valueOf(this.LJIIZILJ));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("sync zoom ratio: ");
            sb4.append(this.LJIIZILJ);
            C1766350vxO.LIZ("TECameraModeBase", StringBuilderCache.release(sb4));
        }
        if (this.LIZIZ != null) {
            C1768850w1Q.LIZ(this.LIZ, builder, false, -1);
        }
        builder.set(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(this.LJIJI));
    }

    public int LJIJ(TEFocusSettings tEFocusSettings) {
        boolean z;
        boolean z2;
        boolean z3;
        C1768930w1Y c1768930w1YLJZI;
        C1768930w1Y c1768930w1YLJZI2;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        int i;
        TECameraSettings tECameraSettings = this.LJII;
        if (tECameraSettings.p) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("settings = ");
            sb.append(tEFocusSettings);
            C1766350vxO.LIZ("TECameraModeBase", StringBuilderCache.release(sb));
            this.LJJII = tEFocusSettings;
            AbstractC1769010w1g abstractC1769010w1g = this.LJIIIIZZ;
            abstractC1769010w1g.LIZIZ = tEFocusSettings;
            TECameraSettings tECameraSettings2 = this.LJII;
            abstractC1769010w1g.LIZJ = tECameraSettings2;
            abstractC1769010w1g.LIZLLL = tECameraSettings2.f8350m;
            if (this.LIZIZ != null && this.LIZLLL != null && this.LIZJ != null && this.LJJII != null) {
                C1768850w1Q c1768850w1Q = this.LIZIZ;
                CameraCharacteristics cameraCharacteristics = this.LIZ;
                c1768850w1Q.getClass();
                if (cameraCharacteristics != null && ((Integer) cameraCharacteristics.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AE)).intValue() >= 1) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                C1768850w1Q c1768850w1Q2 = this.LIZIZ;
                CameraCharacteristics cameraCharacteristics2 = this.LIZ;
                c1768850w1Q2.getClass();
                if (cameraCharacteristics2 != null && ((Integer) cameraCharacteristics2.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AF)).intValue() >= 1) {
                    z6 = true;
                } else {
                    z6 = false;
                    if (!z5) {
                        C1766350vxO.LJ("TECameraModeBase", "not support focus and meter!");
                        this.LJJII.LJIIJJI.LIZ(-412, this.LJII.d, "not support focus and meter!");
                        return -412;
                    }
                }
                boolean z8 = this.LJIILJJIL.get();
                if (z6 && this.LJJII.LJI) {
                    z7 = false;
                } else {
                    z7 = true;
                }
                if (z8 && !z7) {
                    this.LJJJZ.run();
                    try {
                        Thread.sleep(50L);
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ttv2.fra1.TECameraModeBase", "doFocusOrMeter", "java/lang/InterruptedException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    C1766350vxO.LIZLLL("TECameraModeBase", "cancel previous touch af..");
                }
                if (z5 && this.LJJII.LJII) {
                    this.LJJII.getClass();
                    TEFocusSettings tEFocusSettings2 = this.LJJII;
                    int i2 = tEFocusSettings2.LIZ;
                    int i3 = tEFocusSettings2.LIZIZ;
                    float f = tEFocusSettings2.LIZJ;
                    float f2 = tEFocusSettings2.LIZLLL;
                    int i4 = this.LJII.e;
                    TEFocusSettings.CoordinatesMode coordinatesMode = tEFocusSettings2.LJIIJ;
                    i = -100;
                    Rect rectLIZIZ = LIZIZ(i2, i3, f, f2, i4, 1, coordinatesMode);
                    if (!C1766340vxN.LJIILLIIL(rectLIZIZ)) {
                        C1766350vxO.LIZIZ("TECameraModeBase", "meteringRect is not valid!");
                        this.LJJII.LJIIJJI.LIZ(-100, this.LJII.d, "meteringRect is not valid!");
                        return -100;
                    }
                    this.LJIIIIZZ.LJ(this.LIZJ, rectLIZIZ);
                    this.LJJJI = new MeteringRectangle[]{new MeteringRectangle(rectLIZIZ, 999)};
                    if (z7) {
                        LJJL(this.LIZJ, this.LJIIIIZZ.LIZIZ(false), this.LJIIJJI);
                        this.LJIILJJIL.set(false);
                        return 0;
                    }
                } else {
                    i = -100;
                    this.LJJJI = LJJLIIIJ;
                }
                if (z6 && this.LJJII.LJI) {
                    this.LJJII.getClass();
                    TEFocusSettings tEFocusSettings3 = this.LJJII;
                    Rect rectLIZIZ2 = LIZIZ(tEFocusSettings3.LIZ, tEFocusSettings3.LIZIZ, tEFocusSettings3.LIZJ, tEFocusSettings3.LIZLLL, this.LJII.e, 0, tEFocusSettings3.LJIIJ);
                    if (!C1766340vxN.LJIILLIIL(rectLIZIZ2)) {
                        C1766350vxO.LIZIZ("TECameraModeBase", "focusRect is not valid!");
                        this.LJJII.LJIIJJI.LIZ(i, this.LJII.d, "focusRect is not valid!");
                        return -100;
                    }
                    this.LJIILJJIL.set(true);
                    if (this.LJJIL) {
                        if (tEFocusSettings.LJIIIZ) {
                            this.LIZJ.set(CaptureRequest.CONTROL_AE_MODE, 3);
                            this.LIZJ.set(CaptureRequest.FLASH_MODE, 1);
                        } else {
                            this.LIZJ.set(CaptureRequest.CONTROL_AE_MODE, 1);
                            this.LIZJ.set(CaptureRequest.FLASH_MODE, 0);
                        }
                    }
                    this.LJIIIIZZ.LIZLLL(this.LIZJ, rectLIZIZ2);
                    this.LJJJ = new MeteringRectangle[]{new MeteringRectangle(rectLIZIZ2, 999)};
                    C1769190w1y c1769190w1yLJI = LJI(this.LIZJ);
                    if (!c1769190w1yLJI.LIZ) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("doFocusOrMeter failed, e: ");
                        sb2.append(c1769190w1yLJI.LIZIZ);
                        C1766350vxO.LIZIZ("TECameraModeBase", StringBuilderCache.release(sb2));
                    }
                    this.LIZJ.set(CaptureRequest.CONTROL_AF_TRIGGER, 0);
                    this.LIZJ.set(CaptureRequest.CONTROL_AF_REGIONS, this.LJJJ);
                    this.LIZJ.set(CaptureRequest.CONTROL_AE_REGIONS, this.LJJJI);
                    this.LIZJ.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 0);
                    CaptureRequest.Builder builder = this.LIZJ;
                    C1769190w1y c1769190w1yLJJL = LJJL(builder, this.LJIIIIZZ.LIZJ(builder, this.LJIILJJIL, tEFocusSettings.LJIIIIZZ), this.LJIIJJI);
                    if (!c1769190w1yLJJL.LIZ) {
                        this.LJIILJJIL.set(false);
                        TEFocusSettings tEFocusSettings4 = this.LJJII;
                        if (tEFocusSettings4 != null) {
                            tEFocusSettings4.LJIIJJI.LIZ(-108, this.LJII.d, c1769190w1yLJJL.LIZIZ);
                        }
                        this.LJFF.LJI(-411, -411, c1769190w1yLJJL.LIZIZ, null);
                        return -108;
                    }
                    return 0;
                }
                this.LJJJ = LJJLIIIJ;
                return -412;
            }
            C1766350vxO.LJ("TECameraModeBase", "Env is null");
            TEFocusSettings tEFocusSettings5 = this.LJJII;
            if (tEFocusSettings5 != null) {
                tEFocusSettings5.LJIIJJI.LIZ(-100, this.LJII.d, "Env is null");
                return -100;
            }
            return -100;
        }
        this.LJJII = tEFocusSettings;
        AbstractC1769010w1g abstractC1769010w1g2 = this.LJIIIIZZ;
        abstractC1769010w1g2.LIZIZ = tEFocusSettings;
        abstractC1769010w1g2.LIZJ = tECameraSettings;
        abstractC1769010w1g2.LIZLLL = tECameraSettings.f8350m;
        if (this.LJII.q) {
            C1768930w1Y c1768930w1YLJZI3 = this.LJI.LJZI(true);
            if (c1768930w1YLJZI3.LIZ != null && c1768930w1YLJZI3.LIZIZ != null) {
                z4 = true;
            } else {
                z4 = false;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("isSupportGyro = ");
            sb3.append(z4);
            C1766350vxO.LIZLLL("Gyro", StringBuilderCache.release(sb3));
            abstractC1769010w1g2.LJ = z4;
        }
        if (this.LIZIZ != null && this.LIZLLL != null && this.LIZJ != null) {
            C1768850w1Q c1768850w1Q3 = this.LIZIZ;
            CameraCharacteristics cameraCharacteristics3 = this.LIZ;
            c1768850w1Q3.getClass();
            if (cameraCharacteristics3 != null && ((Integer) cameraCharacteristics3.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AE)).intValue() >= 1) {
                z = true;
            } else {
                z = false;
            }
            C1768850w1Q c1768850w1Q4 = this.LIZIZ;
            CameraCharacteristics cameraCharacteristics4 = this.LIZ;
            c1768850w1Q4.getClass();
            if (cameraCharacteristics4 != null && ((Integer) cameraCharacteristics4.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AF)).intValue() >= 1) {
                z2 = true;
            } else {
                z2 = false;
                if (!z) {
                    C1766350vxO.LJ("TECameraModeBase", "do not support MeteringAreaAF!");
                    this.LJJII.LJIIJJI.LIZ(-412, this.LJII.d, "do not support MeteringAreaAF!");
                    return -412;
                }
            }
            boolean z9 = tEFocusSettings.LJIIIIZZ;
            boolean z10 = this.LJIILJJIL.get();
            if (z2 && this.LJJII.LJI) {
                z3 = false;
            } else {
                z3 = true;
            }
            C1766350vxO.LIZ("TECameraModeBase", "focusAtPoint++");
            if (z10 && !z3) {
                this.LJJJZ.run();
                try {
                    Thread.sleep(50L);
                } catch (InterruptedException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.ttv2.fra1.TECameraModeBase", "focusAtPoint", "java/lang/InterruptedException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                C1766350vxO.LIZ("TECameraModeBase", "cancel previous touch af..");
            }
            this.LJJII.getClass();
            TEFocusSettings tEFocusSettings6 = this.LJJII;
            Rect rectLIZIZ3 = LIZIZ(tEFocusSettings6.LIZ, tEFocusSettings6.LIZIZ, tEFocusSettings6.LIZJ, tEFocusSettings6.LIZLLL, this.LJII.e, 0, tEFocusSettings6.LJIIJ);
            this.LJJII.getClass();
            TEFocusSettings tEFocusSettings7 = this.LJJII;
            Rect rectLIZIZ4 = LIZIZ(tEFocusSettings7.LIZ, tEFocusSettings7.LIZIZ, tEFocusSettings7.LIZJ, tEFocusSettings7.LIZLLL, this.LJII.e, 1, tEFocusSettings7.LJIIJ);
            if (C1766340vxN.LJIILLIIL(rectLIZIZ3) && C1766340vxN.LJIILLIIL(rectLIZIZ4)) {
                if (this.LJJII.LJII && z) {
                    this.LJIIIIZZ.LJ(this.LIZJ, rectLIZIZ4);
                }
                if (z3) {
                    if (z && this.LJJII.LJII) {
                        LJJL(this.LIZJ, this.LJIIIIZZ.LIZIZ(false), this.LJIIJJI);
                        this.LJJJI = new MeteringRectangle[]{new MeteringRectangle(rectLIZIZ4, 999)};
                        this.LJIILJJIL.set(false);
                        if (this.LJII.q && (c1768930w1YLJZI2 = this.LJI.LJZI(true)) != null) {
                            c1768930w1YLJZI2.LIZIZ(this.LJJL, this.LJIIJJI, this.LJI.LJLJJLL(TECameraSettings.TECameraPrivacyCertType.REGISTER_SENSOR));
                        }
                    } else {
                        this.LJJJI = LJJLIIIJ;
                    }
                    this.LJJJ = LJJLIIIJ;
                    return -412;
                }
                this.LJIILJJIL.set(true);
                this.LJIIIIZZ.LIZLLL(this.LIZJ, rectLIZIZ3);
                if (this.LJII.q) {
                    CaptureRequest.Builder builder2 = this.LIZJ;
                    C1769190w1y c1769190w1yLJII = LJII(builder2, this.LJIIIIZZ.LIZJ(builder2, this.LJIILJJIL, z9), this.LJIIJJI);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("focusAtPoint, capture to trigger focus, response = ");
                    sb4.append(c1769190w1yLJII.LIZ);
                    C1766350vxO.LIZLLL("TECameraModeBase", StringBuilderCache.release(sb4));
                    this.LIZJ.set(CaptureRequest.CONTROL_AF_TRIGGER, 0);
                }
                CaptureRequest.Builder builder3 = this.LIZJ;
                C1769190w1y c1769190w1yLJJL2 = LJJL(builder3, this.LJIIIIZZ.LIZJ(builder3, this.LJIILJJIL, z9), this.LJIIJJI);
                this.LJJJ = new MeteringRectangle[]{new MeteringRectangle(rectLIZIZ3, 999)};
                if (!c1769190w1yLJJL2.LIZ) {
                    this.LJIILJJIL.set(false);
                    this.LJJII.LJIIJJI.LIZ(-108, this.LJII.d, c1769190w1yLJJL2.LIZIZ);
                    this.LJFF.LJI(-411, -411, c1769190w1yLJJL2.LIZIZ, this.LJIIIZ);
                    return -108;
                }
                if (this.LJII.q && !z9 && (c1768930w1YLJZI = this.LJI.LJZI(true)) != null) {
                    c1768930w1YLJZI.LIZIZ(this.LJJL, this.LJIIJJI, this.LJI.LJLJJLL(TECameraSettings.TECameraPrivacyCertType.REGISTER_SENSOR));
                }
                C1766350vxO.LIZLLL("TECameraModeBase", "focusAtPoint, done");
                return 0;
            }
            C1766350vxO.LIZIZ("TECameraModeBase", "focusRect or meteringRect is not valid!");
            this.LJJII.LJIIJJI.LIZ(-100, this.LJII.d, "focusRect or meteringRect is not valid!");
            return -100;
        }
        C1766350vxO.LJ("TECameraModeBase", "Env is null");
        this.LJJII.LJIIJJI.LIZ(-100, this.LJII.d, "Env is null");
        return -100;
    }

    public void LJJJJZI(InterfaceC1768430w0k interfaceC1768430w0k, int i) {
        if (this.LJJIL) {
            this.LIZJ.set(CaptureRequest.CONTROL_AE_MODE, 3);
            this.LIZJ.set(CaptureRequest.FLASH_MODE, 1);
        }
    }

    public final void LJJLI(CameraCaptureSession cameraCaptureSession, CaptureRequest.Builder builder) {
        if (cameraCaptureSession == this.LIZLLL && builder == this.LIZJ) {
            C1769190w1y c1769190w1yLJJJZ = LJJJZ(builder);
            if (!c1769190w1yLJJJZ.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateRequestRepeating failed: ");
                sb.append(c1769190w1yLJJJZ.LIZIZ);
                C1766350vxO.LIZIZ("TECameraModeBase", StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        C1766350vxO.LIZIZ("TECameraModeBase", "updateRequestRepeating failed, session changed...");
    }

    public final List<Size> LJJ(int i, Class cls) {
        Size[] outputSizes;
        if (this.LJIIL == null) {
            this.LJIIL = (StreamConfigurationMap) this.LIZ.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        }
        if (cls == null) {
            if (!this.LJIIL.isOutputSupportedFor(i)) {
                C1766350vxO.LIZIZ("TECameraModeBase", "Output format is not supported");
                return new ArrayList();
            }
            outputSizes = this.LJIIL.getOutputSizes(i);
        } else {
            outputSizes = this.LJIIL.getOutputSizes(cls);
        }
        ArrayList arrayList = new ArrayList();
        for (Size size : outputSizes) {
            arrayList.add(size);
        }
        return arrayList;
    }

    public int LJJIJIIJI(int i, String str) {
        C1768300w0X.LIZ("TECameraModeBase-openCamera");
        this.LJJIJIIJI = System.currentTimeMillis();
        CameraCharacteristics cameraCharacteristics = this.LIZ;
        if (cameraCharacteristics == null) {
            C1766350vxO.LIZ("TECameraModeBase", "open failed, mCameraCharacteristics = null");
            return -439;
        }
        this.LIZIZ.getClass();
        if (!C1768850w1Q.LJII(cameraCharacteristics, i)) {
            return -403;
        }
        this.LJII.e = ((Integer) this.LIZ.get(CameraCharacteristics.SENSOR_ORIENTATION)).intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mCameraSettings.mRotation = ");
        sb.append(this.LJII.e);
        sb.append(", mCameraSettings:");
        sb.append(this.LJII.hashCode());
        C1766350vxO.LIZLLL("TECameraModeBase", StringBuilderCache.release(sb));
        if (this.LJII.T2) {
            this.LJIIL = C1768890w1U.LIZJ(this.LIZ, str);
        } else {
            this.LJIIL = (StreamConfigurationMap) this.LIZ.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        }
        if (this.LJIIL == null) {
            return -439;
        }
        C1768850w1Q c1768850w1Q = this.LIZIZ;
        CameraCharacteristics cameraCharacteristics2 = this.LIZ;
        float f = this.LJII.s;
        c1768850w1Q.getClass();
        this.LJIILLIIL = C1768850w1Q.LIZLLL(cameraCharacteristics2, f);
        TECameraSettings tECameraSettings = this.LJII;
        if (tECameraSettings.u2 != -1.0f && tECameraSettings.v2 != -1.0f) {
            this.LJIJ = new Range<>(Float.valueOf(this.LJII.v2), Float.valueOf(this.LJII.u2));
        } else {
            C1768850w1Q c1768850w1Q2 = this.LIZIZ;
            CameraCharacteristics cameraCharacteristics3 = this.LIZ;
            c1768850w1Q2.getClass();
            this.LJIJ = C1768850w1Q.LJI(cameraCharacteristics3);
        }
        this.LJIIZILJ = 1.0f;
        this.LJJIIZI = (Rect) this.LIZ.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        LJJJ();
        this.LJJIFFI = this.LJII.f8346J.getInt("useCameraFaceDetect");
        this.LJJI = (int[]) this.LIZ.get(CameraCharacteristics.STATISTICS_INFO_AVAILABLE_FACE_DETECT_MODES);
        this.LJIJI = 0;
        C1768300w0X.LIZIZ();
        return 0;
    }

    public C1769190w1y LJII(CaptureRequest.Builder builder, CameraCaptureSession.CaptureCallback captureCallback, Handler handler) {
        return LJIIIIZZ(builder, captureCallback, handler, false);
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0w1i] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0w1V] */
    public TECameraModeBase(C1768800w1L c1768800w1L, Context context, Handler handler) {
        this.LJIILL = true;
        this.LJJIL = false;
        MeteringRectangle[] meteringRectangleArr = LJJLIIIJ;
        this.LJJJ = meteringRectangleArr;
        this.LJJJI = meteringRectangleArr;
        this.LJJJIL = false;
        this.LJJJJ = false;
        this.LJJJJIZL = false;
        this.LJJJJJ = new HashMap<String, Integer>() { // from class: com.ss.android.ttvecamera.framework.TECameraModeBase.1
            {
                put("auto", 1);
                put("incandescent", 2);
                put("fluorescent", 3);
                put("warm-fluorescent", 4);
                put("daylight", 5);
                put("cloudy-daylight", 6);
                put("twilight", 7);
                put("shade", 8);
            }
        };
        this.LJJJJJL = new HashMap<>();
        this.LJJJJL = -1;
        this.LJJJJLI = null;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TECameraModeBase_<init>_mUiHandler");
        this.LJJJJLL = transmitHandler;
        this.LJJJJZ = false;
        this.LJJJJZI = false;
        this.LJJJLIIL = false;
        this.LJJJLL = false;
        this.LJJJLZIJ = new ArrayList();
        this.LJJJZ = new RunnableC1769280w27(this);
        this.LJJL = new InterfaceC1769360w2F() { // from class: X.0w1i
            @Override // X.InterfaceC1769360w2F
            public final void onChange() {
                C1768800w1L c1768800w1L2;
                TECameraModeBase tECameraModeBase = this.LIZ;
                if (tECameraModeBase.LJII.q && (c1768800w1L2 = tECameraModeBase.LJI) != null && c1768800w1L2.LJJIZ == 3) {
                    C1766350vxO.LIZLLL("TECameraModeBase", "gyro onChange set focus mode to continuous focus.");
                    this.LIZ.LIZ();
                    this.LIZ.LJJIJLIJ();
                    C1768930w1Y c1768930w1YLJZI = this.LIZ.LJI.LJZI(false);
                    if (c1768930w1YLJZI != null) {
                        TECameraModeBase tECameraModeBase2 = this.LIZ;
                        c1768930w1YLJZI.LIZJ(tECameraModeBase2.LJJL, tECameraModeBase2.LJI.LJLJJLL(TECameraSettings.TECameraPrivacyCertType.UNREGISTER_SENSOR));
                    }
                }
            }
        };
        this.LJJLI = new CameraCaptureSession.StateCallback() { // from class: X.0w1V
            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
            public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
                TECameraSettings tECameraSettings;
                C1766350vxO.LIZIZ("TECameraModeBase", "onConfigureFailed...");
                ((ArrayList) this.LIZ.LJJJLZIJ).clear();
                TECameraModeBase tECameraModeBase = this.LIZ;
                if (tECameraModeBase.LJJJLL && (tECameraSettings = tECameraModeBase.LJII) != null && tECameraSettings.h == 4) {
                    tECameraModeBase.LJJJLL = false;
                    tECameraSettings.h = 0;
                    tECameraSettings.g2 = 0;
                    C1766350vxO.LJ("TECameraModeBase", "onConfigureFailed. Retry.");
                    try {
                        this.LIZ.LJIIL();
                        this.LIZ.LJJJJIZL();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ttv2.fra1.TECameraModeBase$6", "onConfigureFailed", "java/lang/Exception", ProfileManager.VERSION);
                        C1766350vxO.LJFF("TECameraModeBase", "Retry start preview fail: ", e);
                    }
                }
                this.LIZ.LJJIJIIJIL();
                C1767520vzH.LIZ(0L, "te_record_camera2_create_session_ret");
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0078  */
            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onConfigured(android.hardware.camera2.CameraCaptureSession r8) throws android.hardware.camera2.CameraAccessException {
                /*
                    r7 = this;
                    java.lang.String r0 = "TECameraModeBase-onConfigured"
                    X.C1768300w0X.LIZ(r0)
                    long r3 = java.lang.System.currentTimeMillis()
                    com.ss.android.ttvecamera.framework.TECameraModeBase r0 = r7.LIZ
                    long r5 = r0.LJJIJIIJIL
                    long r1 = r3 - r5
                    java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "onConfigured...createSessionConsume = "
                    r5.append(r0)
                    r5.append(r1)
                    java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r5)
                    java.lang.String r0 = "TECameraModeBase"
                    X.C1766350vxO.LIZLLL(r0, r5)
                    com.ss.android.ttvecamera.framework.TECameraModeBase r0 = r7.LIZ
                    r0.LJJIJIL = r1
                    r0.LJJIJL = r3
                    r3 = 0
                    r0.LJJIJ = r3
                    com.ss.android.ttvecamera.framework.TECameraModeBase r0 = r7.LIZ
                    r0.LJJJJ = r3
                    r0.LJJJLL = r3
                    r0.LIZLLL = r8
                    com.ss.android.ttvecamera.framework.TECameraModeBase r3 = r7.LIZ
                    com.ss.android.ttvecamera.TECameraSettings r0 = r3.LJII
                    boolean r0 = r0.L1
                    if (r0 == 0) goto L78
                    r3.LJIIJ()
                    com.ss.android.ttvecamera.framework.TECameraModeBase r0 = r7.LIZ
                    boolean r0 = r0.LJJJJZI
                    if (r0 != 0) goto L78
                    com.ss.android.ttvecamera.framework.TECameraModeBase r0 = r7.LIZ
                    r0.LJJIJIIJIL()
                L4b:
                    com.ss.android.ttvecamera.framework.TECameraModeBase r0 = r7.LIZ
                    X.0w1L r0 = r0.LJI
                    com.ss.android.ttvecamera.provider.TECameraProviderManager r0 = r0.LJI
                    if (r0 == 0) goto L68
                    X.0w0a r0 = r0.LIZLLL()
                    if (r0 == 0) goto L68
                    com.ss.android.ttvecamera.provider.TECameraProviderManager$SURFACE_OPERATION r3 = r0.LJFF()
                    com.ss.android.ttvecamera.provider.TECameraProviderManager$SURFACE_OPERATION r0 = com.ss.android.ttvecamera.provider.TECameraProviderManager.SURFACE_OPERATION.ADD_SURFACE
                    if (r3 != r0) goto L68
                    com.ss.android.ttvecamera.framework.TECameraModeBase r0 = r7.LIZ
                    X.0w1L r0 = r0.LJI
                    r0.LJJLIIIJJI()
                L68:
                    java.lang.String r0 = "te_record_camera2_create_session_ret"
                    r3 = 1
                    X.C1767520vzH.LIZ(r3, r0)
                    java.lang.String r0 = "te_record_camera2_create_session_cost"
                    X.C1767520vzH.LIZ(r1, r0)
                    X.C1768300w0X.LIZIZ()
                    return
                L78:
                    com.ss.android.ttvecamera.framework.TECameraModeBase r0 = r7.LIZ
                    r0.LJJJLIIL()
                    goto L4b
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1768900w1V.onConfigured(android.hardware.camera2.CameraCaptureSession):void");
            }
        };
        this.LJJLIIIIJ = new CameraCaptureSession.CaptureCallback() { // from class: X.0w1O
            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
                this.LIZ.LJJIJ(captureResult);
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
                super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
                TECameraModeBase tECameraModeBase = this.LIZ;
                if (tECameraModeBase.LJII.g1 && !tECameraModeBase.LJJIJ && captureFailure.getReason() == 0) {
                    TECameraModeBase tECameraModeBase2 = this.LIZ;
                    int i = tECameraModeBase2.LJJIJLIJ + 1;
                    tECameraModeBase2.LJJIJLIJ = i;
                    Objects.requireNonNull(tECameraModeBase2.LJII);
                    if (i > 15) {
                        TECameraModeBase tECameraModeBase3 = this.LIZ;
                        tECameraModeBase3.LJFF.LIZ(tECameraModeBase3.LJII.b, -437, "Camera previewing failed", tECameraModeBase3.LJIIIZ);
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("failure: ");
                sb.append(captureFailure);
                sb.append(", reason: ");
                sb.append(captureFailure.getReason());
                C1766350vxO.LIZIZ("TECameraModeBase", StringBuilderCache.release(sb));
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
                AbstractC1768330w0a abstractC1768330w0aLIZLLL;
                int iIntValue;
                int iIntValue2;
                float fMax;
                TECameraSettings tECameraSettings;
                boolean z;
                Handler handler2;
                int iIntValue3;
                boolean z2;
                super.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
                int iIntValue4 = -1;
                if (totalCaptureResult != null) {
                    TECameraModeBase tECameraModeBase = this.LIZ;
                    if (totalCaptureResult.get(CaptureResult.SENSOR_SENSITIVITY) == null) {
                        iIntValue3 = -1;
                    } else {
                        iIntValue3 = ((Integer) totalCaptureResult.get(CaptureResult.SENSOR_SENSITIVITY)).intValue();
                    }
                    tECameraModeBase.LJJIIJ = iIntValue3;
                    TECameraModeBase tECameraModeBase2 = this.LIZ;
                    TECameraSettings tECameraSettings2 = tECameraModeBase2.LJII;
                    if (tECameraSettings2 != null && tECameraSettings2.mEnableMonitorRuntimeInfo) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    C1768800w1L c1768800w1L2 = tECameraModeBase2.LJI;
                    if (c1768800w1L2 != null) {
                        long jLongValue = 0;
                        if (c1768800w1L2.LJJII) {
                            c1768800w1L2.LJJ = 0L;
                            c1768800w1L2.LJJIFFI = 0L;
                            c1768800w1L2.LJJII = false;
                        }
                        Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_EXPOSURE_TIME);
                        if (l != null) {
                            jLongValue = l.longValue();
                        }
                        C1768800w1L c1768800w1L3 = this.LIZ.LJI;
                        long j = c1768800w1L3.LJJ;
                        long j2 = c1768800w1L3.LJJIFFI;
                        long j3 = (j * j2) + jLongValue;
                        long j4 = 1 + j2;
                        c1768800w1L3.LJJ = j3 / j4;
                        if (z2) {
                            c1768800w1L3.LJJI = (int) (((int) ((c1768800w1L3.LJJI * j2) + r10.LJJIIJ)) / j4);
                        }
                        c1768800w1L3.LJJIFFI = j4;
                    }
                }
                if (!this.LIZ.LJJIJ) {
                    this.LIZ.LJJIJIIJIL();
                    this.LIZ.LJJIJ = true;
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ.LJJIJL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("first preview frame callback arrived! consume = ");
                    sb.append(jCurrentTimeMillis);
                    sb.append(", session consume: ");
                    sb.append(this.LIZ.LJJIJIL);
                    C1766350vxO.LIZLLL("TECameraModeBase", StringBuilderCache.release(sb));
                    C1767520vzH.LIZ(jCurrentTimeMillis, "te_record_camera2_set_repeating_request_cost");
                    TECameraModeBase tECameraModeBase3 = this.LIZ;
                    TECameraSettings tECameraSettings3 = tECameraModeBase3.LJII;
                    if (tECameraSettings3 != null && (handler2 = tECameraModeBase3.LJIIJJI) != null && tECameraSettings3.mEnableMonitorRuntimeInfo) {
                        handler2.postDelayed(tECameraModeBase3.LJI.LJJIJLIJ, tECameraSettings3.mRuntimeInfoMonitorPeriod);
                    }
                }
                TECameraModeBase tECameraModeBase4 = this.LIZ;
                if (tECameraModeBase4.LJI != null && (tECameraSettings = tECameraModeBase4.LJII) != null && tECameraSettings.P3 && totalCaptureResult != null) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (jCurrentTimeMillis2 - this.LIZ.LJI.LJJIJIL.LJIILIIL > 800) {
                        z = true;
                    } else {
                        z = false;
                    }
                    try {
                        int iIntValue5 = ((Integer) totalCaptureResult.get(CaptureResult.SENSOR_SENSITIVITY)).intValue();
                        long jLongValue2 = ((Long) totalCaptureResult.get(CaptureResult.SENSOR_EXPOSURE_TIME)).longValue();
                        synchronized (this.LIZ.LJI.LJJIJIL) {
                            C1764120vtn c1764120vtn = this.LIZ.LJI.LJJIJIL;
                            c1764120vtn.LIZJ = iIntValue5;
                            c1764120vtn.LJIIL = jLongValue2;
                            c1764120vtn.LJIIJJI = (int) jLongValue2;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ttv2.fra1.TECameraModeBase$7", "onCaptureCompleted", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Callback preview metadata failed cause by: ");
                        sb2.append(e);
                        C1766350vxO.LJ("TECameraModeBase", StringBuilderCache.release(sb2));
                    }
                    if (z) {
                        TECameraModeBase tECameraModeBase5 = this.LIZ;
                        tECameraModeBase5.LJI.LJJIJIL.LJIILIIL = jCurrentTimeMillis2;
                        tECameraModeBase5.LJFF.LJI(128, tECameraModeBase5.LJII.b, "Preview metadata", tECameraModeBase5.LJIIIZ);
                    }
                }
                C1764120vtn c1764120vtn2 = new C1764120vtn();
                if (totalCaptureResult != null) {
                    int i = Build.VERSION.SDK_INT;
                    if (totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE) == null) {
                        iIntValue = -1;
                    } else {
                        iIntValue = ((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE)).intValue();
                    }
                    c1764120vtn2.LJFF = iIntValue;
                    if (totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE) == null) {
                        iIntValue2 = -1;
                    } else {
                        iIntValue2 = ((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE)).intValue();
                    }
                    c1764120vtn2.LJI = iIntValue2;
                    if (totalCaptureResult.get(CaptureResult.FLASH_STATE) != null) {
                        iIntValue4 = ((Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE)).intValue();
                    }
                    c1764120vtn2.LJII = iIntValue4;
                    if (i < 30) {
                        Rect rect = (Rect) totalCaptureResult.get(CaptureResult.SCALER_CROP_REGION);
                        TECameraModeBase tECameraModeBase6 = this.LIZ;
                        Rect rect2 = tECameraModeBase6.LJJIIZI;
                        ((Float) tECameraModeBase6.LIZ.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM)).floatValue();
                        if (rect != null && rect2 != null) {
                            fMax = Math.max(rect2.width() / rect.width(), rect2.height() / rect.height());
                        } else {
                            fMax = 1.0f;
                        }
                        c1764120vtn2.LJIIIIZZ = fMax;
                    } else {
                        c1764120vtn2.LJIIIIZZ = ((Float) totalCaptureResult.get(CaptureResult.CONTROL_ZOOM_RATIO)).floatValue();
                    }
                    Long l2 = (Long) totalCaptureResult.get(CaptureResult.SENSOR_EXPOSURE_TIME);
                    if (l2 != null) {
                        c1764120vtn2.LJIIJJI = new Rational((int) (l2.longValue() / 1000000), 1000).intValue();
                    }
                    if (i >= 24) {
                        Integer num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST);
                        Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.SENSOR_SENSITIVITY);
                        if (num2 != null && num != null) {
                            c1764120vtn2.LIZJ = (num2.intValue() * num.intValue()) / 100;
                        }
                    }
                }
                if (this.LIZ.LJII.C1) {
                    c1764120vtn2.LIZ = System.currentTimeMillis();
                    c1764120vtn2.LIZLLL = this.LIZ.LJJIII()[1];
                    c1764120vtn2.LJ = this.LIZ.LJJIII()[0];
                    c1764120vtn2.LJIIIZ = this.LIZ.LJJIFFI()[0];
                    c1764120vtn2.LJIIJ = this.LIZ.LJJIFFI()[1];
                    c1764120vtn2.LIZIZ = totalCaptureResult;
                }
                C1768800w1L c1768800w1L4 = this.LIZ.LJI;
                if (c1768800w1L4 != null && c1768800w1L4.LJJIZ == 3 && this.LIZ.LJJJIL && (abstractC1768330w0aLIZLLL = this.LIZ.LJI.LJI.LIZLLL()) != null) {
                    abstractC1768330w0aLIZLLL.LJII = c1764120vtn2;
                }
                TECameraModeBase tECameraModeBase7 = this.LIZ;
                if (tECameraModeBase7.LJIILL && tECameraModeBase7.LJJIIZI(captureRequest, totalCaptureResult)) {
                    this.LIZ.LJIILL = C1766340vxN.LJII(totalCaptureResult);
                }
            }
        };
        this.LJI = c1768800w1L;
        TECameraSettings tECameraSettings = c1768800w1L.LIZIZ;
        this.LJII = tECameraSettings;
        this.LIZIZ = C1768850w1Q.LIZIZ(tECameraSettings.b, context);
        this.LJFF = c1768800w1L.LIZLLL;
        this.LJIIJJI = handler;
        this.LJIILL = tECameraSettings.f8350m;
        this.LJJIL = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List<android.hardware.camera2.params.OutputConfiguration>] */
    public void LJIILL(List list, C1768900w1V c1768900w1V, final Handler handler) {
        ?? arrayList;
        C1769160w1v c1769160w1v = this.LJIIJ;
        if (c1769160w1v != null) {
            c1769160w1v.LIZ(false);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            if (list != null || !this.LJII.L1 || (arrayList = this.LJJJLZIJ) == 0) {
                arrayList = new ArrayList();
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    Surface surface = (Surface) it.next();
                    if (this.LJII.S) {
                        OutputConfiguration outputConfiguration = new OutputConfiguration(surface);
                        this.LJJJJI = outputConfiguration;
                        outputConfiguration.enableSurfaceSharing();
                        C1766350vxO.LIZ("TECameraModeBase", "enableSurfaceSharing");
                        arrayList.add(this.LJJJJI);
                    } else {
                        OutputConfiguration outputConfiguration2 = new OutputConfiguration(surface);
                        if (Build.VERSION.SDK_INT >= 33) {
                            TECameraSettings tECameraSettings = this.LJII;
                            if (tECameraSettings.B) {
                                if (((HashSet) tECameraSettings.b4).contains(Long.valueOf(tECameraSettings.C))) {
                                    outputConfiguration2.setDynamicRangeProfile(this.LJII.C);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("set dynamic profile ");
                                    sb.append(this.LJII.C);
                                    C1766350vxO.LIZLLL("TECameraModeBase", StringBuilderCache.release(sb));
                                } else {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("do not support dynamic profile ");
                                    sb2.append(this.LJII.C);
                                    C1766350vxO.LIZLLL("TECameraModeBase", StringBuilderCache.release(sb2));
                                }
                            }
                        }
                        arrayList.add(outputConfiguration2);
                    }
                }
            }
            if (Build.VERSION.SDK_INT >= 28) {
                C1766350vxO.LIZLLL("TECameraModeBase", "getSessionType, create regular session.");
            } else {
                C1766350vxO.LIZLLL("TECameraModeBase", "getSessionType, create normal session.");
            }
            SessionConfiguration sessionConfiguration = new SessionConfiguration(0, arrayList, new Executor() { // from class: X.0Ucv
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    Handler handler2 = handler;
                    if (handler2 != null) {
                        handler2.post(runnable);
                    }
                }
            }, c1768900w1V);
            sessionConfiguration.setSessionParameters(this.LIZJ.build());
            C1766350vxO.LIZLLL("TECameraModeBase", "createSession by sessionConfiguration ");
            this.LJIIIZ.createCaptureSession(sessionConfiguration);
            return;
        }
        C1766350vxO.LIZLLL("TECameraModeBase", "createSession by normally");
        this.LJIIIZ.createCaptureSession(list, c1768900w1V, handler);
    }

    public C1769190w1y LJJL(CaptureRequest.Builder builder, CameraCaptureSession.CaptureCallback captureCallback, Handler handler) throws CameraAccessException {
        C1768300w0X.LIZ("TECameraModeBase-updatePreview");
        C1769190w1y c1769190w1y = new C1769190w1y();
        if (builder == null) {
            c1769190w1y.LIZIZ = "CaptureRequest.Builder is null";
            C1766350vxO.LIZIZ("TECameraModeBase", O.C("updatePreview: ", c1769190w1y.LIZIZ));
            return c1769190w1y;
        }
        if (this.LIZLLL == null) {
            c1769190w1y.LIZIZ = "Capture Session is null";
            C1766350vxO.LIZIZ("TECameraModeBase", O.C("updatePreview: ", c1769190w1y.LIZIZ));
            return c1769190w1y;
        }
        CaptureRequest captureRequestBuild = builder.build();
        this.LJIILIIL = captureRequestBuild;
        try {
            this.LIZLLL.setRepeatingRequest(captureRequestBuild, captureCallback, handler);
            c1769190w1y.LIZ = true;
            this.LJJJIL = true;
        } catch (CameraAccessException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.fra1.TECameraModeBase", "updatePreview", "android/hardware/camera2/CameraAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            c1769190w1y.LIZIZ = e.getMessage();
        } catch (IllegalArgumentException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.ttv2.fra1.TECameraModeBase", "updatePreview", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            c1769190w1y.LIZIZ = e2.getMessage();
        } catch (IllegalStateException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.ttv2.fra1.TECameraModeBase", "updatePreview", "java/lang/IllegalStateException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            c1769190w1y.LIZIZ = e3.getMessage();
            this.LJJJIL = false;
        } catch (SecurityException e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.ttv2.fra1.TECameraModeBase", "updatePreview", "java/lang/SecurityException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
            c1769190w1y.LIZIZ = e4.getMessage();
        }
        C1768300w0X.LIZIZ();
        return c1769190w1y;
    }

    public final C1769190w1y LJIIIIZZ(CaptureRequest.Builder builder, CameraCaptureSession.CaptureCallback captureCallback, Handler handler, boolean z) {
        C1769190w1y c1769190w1y = new C1769190w1y();
        if (builder == null) {
            c1769190w1y.LIZIZ = "CaptureRequest.Builder is null";
            C1766350vxO.LIZIZ("TECameraModeBase", O.C("capture: ", c1769190w1y.LIZIZ));
            return c1769190w1y;
        }
        if (this.LIZLLL == null) {
            c1769190w1y.LIZIZ = "Capture Session is null";
            C1766350vxO.LIZIZ("TECameraModeBase", O.C("capture: ", c1769190w1y.LIZIZ));
            return c1769190w1y;
        }
        if (z) {
            try {
                C1766350vxO.LIZLLL("TECameraModeBase", "capture stopRepeating");
                this.LIZLLL.stopRepeating();
            } catch (CameraAccessException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttv2.fra1.TECameraModeBase", "capture", "android/hardware/camera2/CameraAccessException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                c1769190w1y.LIZIZ = e.getMessage();
                return c1769190w1y;
            } catch (IllegalArgumentException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.ttv2.fra1.TECameraModeBase", "capture", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                c1769190w1y.LIZIZ = e2.getMessage();
                return c1769190w1y;
            } catch (IllegalStateException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.ttv2.fra1.TECameraModeBase", "capture", "java/lang/IllegalStateException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                c1769190w1y.LIZIZ = e3.getMessage();
                return c1769190w1y;
            }
        }
        this.LIZLLL.capture(builder.build(), captureCallback, handler);
        c1769190w1y.LIZ = true;
        return c1769190w1y;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ttvecamera.TEFrameSizei LJJIL(int r8, java.lang.Class r9, int r10, int r11, int r12) {
        /*
            r7 = this;
            com.ss.android.ttvecamera.TECameraSettings r1 = r7.LJII
            boolean r0 = r1.F
            if (r0 == 0) goto Lc
            r0 = 0
            r1.F = r0
            com.ss.android.ttvecamera.TEFrameSizei r0 = r1.w
            return r0
        Lc:
            java.util.List r0 = r7.LJJ(r8, r9)
            java.util.List r4 = X.C1766340vxN.LJFF(r0)
            com.ss.android.ttvecamera.TECameraSettings r0 = r7.LJII
            boolean r0 = r0.E
            java.lang.String r2 = "TECameraModeBase"
            if (r0 == 0) goto L2c
            java.lang.String r0 = "Use max width for take picture."
            X.C1766350vxO.LIZLLL(r2, r0)
            com.ss.android.ttvecamera.TECameraSettings r0 = r7.LJII
            com.ss.android.ttvecamera.TEFrameSizei r1 = r0.v
            float r0 = r0.D
            com.ss.android.ttvecamera.TEFrameSizei r0 = X.C1766340vxN.LJIIIZ(r4, r1, r12, r0)
            return r0
        L2c:
            X.0vxI r0 = r7.LJIJJLI
            r1 = 0
            if (r0 == 0) goto L73
            java.lang.Class<android.graphics.SurfaceTexture> r0 = android.graphics.SurfaceTexture.class
            boolean r0 = android.hardware.camera2.params.StreamConfigurationMap.isOutputSupportedFor(r0)
            if (r0 != 0) goto L3f
            java.lang.String r0 = "Output SurfaceTexture is not supported"
            X.C1766350vxO.LIZIZ(r2, r0)
            return r1
        L3f:
            java.util.List r0 = r7.LJJI()
            java.util.List r1 = X.C1766340vxN.LJFF(r0)
            X.0vxI r0 = r7.LJIJJLI     // Catch: java.lang.Exception -> L50
            com.ss.android.ttvecamera.TEFrameSizei r5 = r0.LIZ(r4, r1)     // Catch: java.lang.Exception -> L50
            if (r5 == 0) goto L73
            goto L81
        L50:
            r6 = move-exception
            java.lang.String r5 = "java/lang/Exception"
            java.lang.String r3 = "1"
            java.lang.String r1 = "c.s.a.ttv2.fra1.TECameraModeBase"
            java.lang.String r0 = "selectPictureSize"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r1, r0, r5, r3)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "select pic size from client err: "
            r1.append(r0)
            java.lang.String r0 = r6.getMessage()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1766350vxO.LIZIZ(r2, r0)
        L73:
            com.ss.android.ttvecamera.TECameraSettings r0 = r7.LJII
            com.ss.android.ttvecamera.TEFrameSizei r1 = r0.v
            com.ss.android.ttvecamera.TEFrameSizei r0 = new com.ss.android.ttvecamera.TEFrameSizei
            r0.<init>(r10, r11)
            com.ss.android.ttvecamera.TEFrameSizei r5 = X.C1766340vxN.LJIIJ(r4, r1, r0)
            goto La9
        L81:
            com.ss.android.ttvecamera.TEFrameSizei r3 = X.C1766340vxN.LJIIZILJ(r4, r5)
            if (r3 == 0) goto La9
            boolean r0 = r5.equals(r3)
            if (r0 != 0) goto La9
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "mSize = "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = " not found, change to "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1766350vxO.LIZLLL(r2, r0)
            r5 = r3
        La9:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "select pic size is null, get closest size: "
            r1.<init>(r0)
            r1.append(r5)
            java.lang.String r0 = r1.toString()
            X.C1766350vxO.LIZLLL(r2, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ttvecamera.framework.TECameraModeBase.LJJIL(int, java.lang.Class, int, int, int):com.ss.android.ttvecamera.TEFrameSizei");
    }

    public final Rect LIZIZ(int i, int i2, float f, float f2, int i3, int i4, TEFocusSettings.CoordinatesMode coordinatesMode) {
        int i5;
        int i6;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        int i7;
        if (this.LJIILIIL == null) {
            C1766350vxO.LIZIZ("TECameraModeBase", "_calculateFocusRect, capture request is null, return");
            return null;
        }
        Rect rect = (Rect) this.LIZ.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SENSOR_INFO_ACTIVE_ARRAY_SIZE: [left, top, right, bottom] = [");
        sb.append(rect.left);
        sb.append(", ");
        sb.append(rect.top);
        sb.append(", ");
        sb.append(rect.right);
        sb.append(", ");
        sb.append(rect.bottom);
        sb.append("]");
        C1766350vxO.LIZ("TECameraModeBase", StringBuilderCache.release(sb));
        Size size = (Size) this.LIZ.get(CameraCharacteristics.SENSOR_INFO_PIXEL_ARRAY_SIZE);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("mCameraCharacteristics:[width, height]: [");
        sb2.append(size.getWidth());
        sb2.append(", ");
        sb2.append(size.getHeight());
        sb2.append("]");
        C1766350vxO.LIZLLL("onAreaTouchEvent", StringBuilderCache.release(sb2));
        TECameraSettings tECameraSettings = this.LJII;
        TEFrameSizei tEFrameSizei = tECameraSettings.v;
        int i8 = tEFrameSizei.a;
        int i9 = tEFrameSizei.b;
        TEFocusSettings.CoordinatesMode coordinatesMode2 = TEFocusSettings.CoordinatesMode.VIEW;
        if (coordinatesMode == coordinatesMode2 && (90 == (i7 = tECameraSettings.e) || 270 == i7)) {
            i6 = i9;
            i5 = i8;
        } else {
            i5 = i9;
            i6 = i8;
        }
        float f8 = 0.0f;
        if (i5 * i >= i6 * i2) {
            f3 = (i * 1.0f) / i6;
            f5 = ((i5 * f3) - i2) / 2.0f;
            f4 = 0.0f;
        } else {
            f3 = (i2 * 1.0f) / i5;
            f4 = ((i6 * f3) - i) / 2.0f;
            f5 = 0.0f;
        }
        float f9 = (f + f4) / f3;
        float f10 = (f2 + f5) / f3;
        if (coordinatesMode == coordinatesMode2) {
            if (90 == i3) {
                float f11 = i9 - f9;
                f9 = f10;
                f10 = f11;
            } else if (270 == i3) {
                float f12 = i8 - f10;
                f10 = f9;
                f9 = f12;
            }
        }
        Rect rect2 = (Rect) this.LJIILIIL.get(CaptureRequest.SCALER_CROP_REGION);
        if (rect2 != null && !rect2.isEmpty()) {
            rect = rect2;
        } else {
            C1766350vxO.LJ("TECameraModeBase", "can't get crop region");
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("cropRegion Rect: [left, top, right, bottom] = [");
        sb3.append(rect.left);
        sb3.append(", ");
        sb3.append(rect.top);
        sb3.append(", ");
        sb3.append(rect.right);
        sb3.append(", ");
        sb3.append(rect.bottom);
        C1766350vxO.LIZ("TECameraModeBase", StringBuilderCache.release(sb3));
        int iWidth = rect.width();
        int iHeight = rect.height();
        TECameraSettings tECameraSettings2 = this.LJII;
        TEFrameSizei tEFrameSizei2 = tECameraSettings2.v;
        int i10 = tEFrameSizei2.b;
        int i11 = i10 * iWidth;
        int i12 = tEFrameSizei2.a;
        if (i11 > i12 * iHeight) {
            f6 = (iHeight * 1.0f) / i10;
            f8 = (iWidth - (i12 * f6)) / 2.0f;
            f7 = 0.0f;
        } else {
            f6 = (iWidth * 1.0f) / i12;
            f7 = (iHeight - (i10 * f6)) / 2.0f;
        }
        float f13 = (f9 * f6) + f8 + rect.left;
        float fHeight = (f10 * f6) + f7 + rect.top;
        if (coordinatesMode == coordinatesMode2 && tECameraSettings2.d == 1) {
            fHeight = rect.height() - fHeight;
        }
        Rect rect3 = new Rect();
        if (i4 == 0) {
            double d = f13;
            rect3.left = (int) (d - (rect.width() * 0.05d));
            rect3.right = (int) (d + (rect.width() * 0.05d));
            double d2 = fHeight;
            rect3.top = (int) (d2 - (rect.height() * 0.05d));
            rect3.bottom = (int) (d2 + (0.05d * rect.height()));
        } else {
            double d3 = f13;
            rect3.left = (int) (d3 - (rect.width() * 0.1d));
            rect3.right = (int) (d3 + (rect.width() * 0.1d));
            double d4 = fHeight;
            rect3.top = (int) (d4 - (rect.height() * 0.1d));
            rect3.bottom = (int) (d4 + (rect.height() * 0.1d));
        }
        int i13 = rect3.left;
        if (i13 < 0 || i13 < rect.left) {
            rect3.left = rect.left;
        }
        int i14 = rect3.top;
        if (i14 < 0 || i14 < rect.top) {
            rect3.top = rect.top;
        }
        int i15 = rect3.right;
        if (i15 < 0 || i15 > rect.right) {
            rect3.right = rect.right;
        }
        int i16 = rect3.bottom;
        if (i16 < 0 || i16 > rect.bottom) {
            rect3.bottom = rect.bottom;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("Focus Rect: [left, top, right, bottom] = [");
        sb4.append(rect3.left);
        sb4.append(", ");
        sb4.append(rect3.top);
        sb4.append(", ");
        sb4.append(rect3.right);
        sb4.append(", ");
        sb4.append(rect3.bottom);
        sb4.append("] x: ");
        sb4.append(f13);
        sb4.append(" y: ");
        sb4.append(fHeight);
        C1766350vxO.LIZLLL("TECameraModeBase", StringBuilderCache.release(sb4));
        return rect3;
    }
}
