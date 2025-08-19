package com.ss.avframework.livestreamv2.capture;

import X.C0OZX;
import X.C1767280vyt;
import X.C1767700vzZ;
import X.C626560Ob5;
import X.C632030Oju;
import X.HandlerC628270Odq;
import X.InterfaceC1766140vx3;
import X.InterfaceC1767530vzI;
import X.InterfaceC1767590vzO;
import X.InterfaceC1768100w0D;
import X.InterfaceC1768770w1I;
import X.InterfaceC628420Oe5;
import Y.AComparatorS798S0100000_15;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttvecamera.TECameraFrame;
import com.ss.android.ttvecamera.TECameraServer;
import com.ss.android.ttvecamera.TECameraSettings;
import com.ss.android.ttvecamera.TEFocusSettings;
import com.ss.android.ttvecamera.TEFrameRateRange;
import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.buffer.GlTextureFrameBuffer;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.capture.video.ExternalVideoCapturer;
import com.ss.avframework.capture.video.VideoCapturer;
import com.ss.avframework.livestreamv2.CameraResolutionSize;
import com.ss.avframework.livestreamv2.ILiveStream;
import com.ss.avframework.livestreamv2.capture.CameraVideoCapturer;
import com.ss.avframework.livestreamv2.control.IVideoCapturerControl;
import com.ss.avframework.livestreamv2.filter.ve.CameraAlgorithmChain;
import com.ss.avframework.livestreamv2.filter.ve.LiveAlgorithmParam;
import com.ss.avframework.livestreamv2.utils.PrivacyCertManager;
import com.ss.avframework.opengl.GLThread;
import com.ss.avframework.opengl.GlRenderDrawer;
import com.ss.avframework.opengl.GlUtil;
import com.ss.avframework.opengl.RendererCommon;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.MatrixUtil;
import com.ss.avframework.utils.SafeHandlerThreadPoolExecutor;
import com.ss.avframework.utils.ThreadUtils;
import com.ss.avframework.utils.TimeUtils;
import com.ss.avframework.utils.VideoFrameStatics;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class CameraVideoCapturer extends ExternalVideoCapturer implements InterfaceC1768100w0D, InterfaceC1767590vzO, InterfaceC628420Oe5, IVideoCapturerControl {
    public static final Map<String, Bundle> V2 = new HashMap();
    public static List<TEFrameSizei> o3;
    public GLThread A;
    public final Bundle B;
    public int C;
    public final boolean C1;
    public final boolean C2;
    public final int D;
    public final int E;
    public int F;
    public int G;
    public final boolean G2;
    public final boolean H;
    public final boolean H0;
    public final boolean H1;
    public final boolean H2;
    public final C626560Ob5 I;

    /* renamed from: J, reason: collision with root package name */
    public final boolean f14117J;
    public final boolean K;
    public long L;
    public long L0;
    public final boolean L1;
    public boolean M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f14118O;
    public VideoFrameStatics P;
    public JSONObject P0;
    public final boolean P1;
    public ILiveStream.CameraResolutionListener P2;
    public int Q;
    public int R;
    public final int S;
    public final boolean T;
    public TECameraFrame T1;
    public final HandlerC628270Odq T2;
    public final boolean U;
    public final int V;
    public final String V0;
    public LiveAlgorithmParam.RhythmicMotion V1;
    public final boolean W;

    /* renamed from: X, reason: collision with root package name */
    public volatile int f14119X;

    /* renamed from: Y, reason: collision with root package name */
    public volatile int f14120Y;
    public int Z;
    public Context a;
    public final int b;
    public volatile int b1;
    public CameraAlgorithmChain b2;
    public final C1767280vyt c;
    public TECameraSettings d;
    public C1767700vzZ e;
    public final VideoCapturer.VideoCapturerObserver f;
    public SurfaceTexture g;
    public GlTextureFrameBuffer g1;
    public boolean g2;
    public ThreadUtils.ThreadChecker h;
    public final Handler i;
    public int j;
    public boolean k;
    public boolean l;
    public int n;
    public int o;
    public long p;
    public GlRenderDrawer p1;
    public long p2;
    public boolean q;
    public final float[] r;
    public final Object s;

    /* renamed from: t, reason: collision with root package name */
    public long f14121t;
    public final boolean u;
    public final int u1;
    public long u2;
    public GlTextureFrameBuffer v;
    public final int v1;
    public long v2;
    public GlTextureFrameBuffer w;
    public GlRenderDrawer x;
    public final int x1;
    public long x2;
    public volatile boolean y;
    public final int y1;
    public long y2;
    public final Handler z;

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public boolean currentSupportISPControl() {
        return true;
    }

    @Override // X.InterfaceC1768100w0D
    public /* bridge */ /* synthetic */ void onInfoForTrack(int i, int i2, String str, long j) {
    }

    @Override // X.InterfaceC1767590vzO
    public void onNewSurfaceTexture(SurfaceTexture surfaceTexture) {
    }

    public void setDumpFrameParams(JSONObject jSONObject) {
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public long getAverageExposureTime() {
        return this.p2;
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public long getAvgFps() {
        return this.u2;
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public long getFirstFrameTime() {
        return this.L;
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public long getISOInfo() {
        return this.v2;
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public float getInCaptureRealFps() {
        return getInCapFps();
    }

    public boolean isBackCam() {
        if (this.j != 1) {
            return true;
        }
        return false;
    }

    public boolean isCamera2Like() {
        if (this.C != 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public long getCameraAlgorithmState() {
        if (this.b2 != null) {
            return r0.getAlgorithmValue();
        }
        return 0L;
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public int getCameraState() {
        if (this.c != null) {
            return C1767280vyt.LIZLLL();
        }
        return -1;
    }

    @Override // com.ss.avframework.capture.video.VideoCapturer
    public float getInCapFps() {
        VideoFrameStatics videoFrameStatics = this.P;
        if (videoFrameStatics != null) {
            return videoFrameStatics.getRealRatePerSecond();
        }
        return 0.0f;
    }

    public int getValidCaptureFps() {
        TEFrameRateRange tEFrameRateRange;
        int i;
        TECameraSettings tECameraSettings = this.d;
        if (tECameraSettings != null && (i = (tEFrameRateRange = tECameraSettings.c).c) > 0) {
            return tEFrameRateRange.b / i;
        }
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public void startLiveOneKeyProcess() {
        CameraAlgorithmChain cameraAlgorithmChain = this.b2;
        if (cameraAlgorithmChain != null) {
            cameraAlgorithmChain.startCameraAlgorithm(LJI());
        }
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public void stopCameraRhythmAlgorithm() {
        CameraAlgorithmChain cameraAlgorithmChain = this.b2;
        if (cameraAlgorithmChain != null) {
            cameraAlgorithmChain.stopCameraAlgorithm(1);
        }
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public void stopLiveOneKeyProcess() {
        CameraAlgorithmChain cameraAlgorithmChain = this.b2;
        if (cameraAlgorithmChain != null) {
            cameraAlgorithmChain.stopCameraAlgorithm(2);
        }
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public void cancelAudioFocus() {
        C1767280vyt c1767280vyt = this.c;
        if (c1767280vyt != null) {
            try {
                TECameraServer.INSTANCE.cancelFocus(c1767280vyt);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.liv2.cap.CameraVideoCapturer", "cancelAudioFocus", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public void cancelAutoFocus() {
        C1767280vyt c1767280vyt = this.c;
        if (c1767280vyt != null) {
            try {
                TECameraServer.INSTANCE.cancelFocus(c1767280vyt);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.liv2.cap.CameraVideoCapturer", "cancelAutoFocus", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public IVideoCapturerControl.Range getExposureCompensationRange() {
        C632030Oju cameraECInfo;
        C1767280vyt c1767280vyt = this.c;
        if (c1767280vyt != null && (cameraECInfo = TECameraServer.INSTANCE.getCameraECInfo(c1767280vyt)) != null) {
            IVideoCapturerControl.Range range = new IVideoCapturerControl.Range();
            range.max = cameraECInfo.LIZ;
            range.min = cameraECInfo.LIZJ;
            return range;
        }
        return null;
    }

    @Override // com.ss.avframework.capture.video.ExternalVideoCapturer, com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        if (this.i != null) {
            stop();
            this.i.post(new Runnable() { // from class: X.0OdB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SurfaceTexture surfaceTexture = this.a.g;
                    if (surfaceTexture != null) {
                        surfaceTexture.release();
                        this.a.g = null;
                    }
                    GlRenderDrawer glRenderDrawer = this.a.p1;
                    if (glRenderDrawer != null) {
                        glRenderDrawer.release();
                        this.a.p1 = null;
                    }
                    GlTextureFrameBuffer glTextureFrameBuffer = this.a.g1;
                    if (glTextureFrameBuffer != null) {
                        glTextureFrameBuffer.release();
                        this.a.g1 = null;
                    }
                    this.a.getClass();
                    VideoFrameStatics videoFrameStatics = this.a.P;
                    if (videoFrameStatics != null) {
                        videoFrameStatics.release();
                        this.a.P = null;
                    }
                    this.a.A = null;
                }
            });
        }
        this.a = null;
        this.P = null;
        super.release();
    }

    @Override // com.ss.avframework.capture.video.ExternalVideoCapturer
    public final void returnTexture() {
        this.h.checkIsOnValidThread();
        this.mBufferAlreadyReturn = true;
        if (this.mStatus == 1 && this.k) {
            tryDeliverFrame(this.y2, Math.max(TimeUtils.currentTimeMs(), this.L0));
        }
    }

    public final void LIZIZ() {
        String str = this.V0;
        int i = 1;
        if (str != null && (str.equals("linear_mipmap_linear") || this.V0.equals("linear_mipmap_nearest") || this.V0.equals("nearest_mipmap_nearest") || this.V0.equals("nearest_mipmap_linear"))) {
            if (this.mOutWidth > 0 && this.mOutHeight > 0 && this.f14119X > 0 && this.f14120Y > 0) {
                if (this.mOutWidth <= (this.f14119X << 1) || this.mOutHeight <= (this.f14120Y << 1)) {
                    i = -2;
                }
                this.b1 = i;
                return;
            }
            this.b1 = -1;
            return;
        }
        this.b1 = 0;
    }

    public final LiveAlgorithmParam.OneKeyProcess LJI() {
        LiveAlgorithmParam.OneKeyProcess oneKeyProcess = new LiveAlgorithmParam.OneKeyProcess();
        Bundle bundle = this.B;
        if (bundle != null) {
            oneKeyProcess.setEnableHDR(bundle.getBoolean("enableHDR"));
            oneKeyProcess.setEnableDenoise(bundle.getBoolean("enableDenoise"));
            oneKeyProcess.setEnableAfs(bundle.getBoolean("enableAfs"));
            oneKeyProcess.setEnableHdrV2(bundle.getBoolean("enableHdrV2"));
            oneKeyProcess.setEnableAsyncProcess(bundle.getBoolean("enableAsyncProcess"));
            oneKeyProcess.setEnableDayScene(bundle.getBoolean("enableDayScene"));
            oneKeyProcess.setEnableNightScene(bundle.getBoolean("enableNightScene"));
            oneKeyProcess.setAlgParams(bundle.getString("algParams"));
            oneKeyProcess.setFirstFrame(bundle.getBoolean("isFirstFrame"));
            oneKeyProcess.setEnableAlgoConfig(bundle.getBoolean("enableAlgoConfig"));
        }
        return oneKeyProcess;
    }

    @Override // com.ss.avframework.capture.video.ExternalVideoCapturer, com.ss.avframework.capture.video.VideoCapturer
    public synchronized void stop() {
        this.h.checkIsOnValidThread();
        HandlerC628270Odq handlerC628270Odq = this.T2;
        handlerC628270Odq.r = false;
        QmiHandler.removeMessages2(handlerC628270Odq, 58924);
        synchronized (this.s) {
            C1767280vyt c1767280vyt = this.c;
            CameraAlgorithmChain cameraAlgorithmChain = this.b2;
            if (cameraAlgorithmChain != null) {
                cameraAlgorithmChain.stopCameraAlgorithm(3);
            }
            this.b2 = null;
            if (c1767280vyt != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    PrivacyCertManager.cameraDisconnectWithCert(c1767280vyt);
                    c1767280vyt.LJIIIZ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Close TECamera: ");
                    sb.append(c1767280vyt);
                    sb.append(" cost time ");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    sb.append(" ms");
                    AVLog.logKibana(6, "CameraVideoCapturer", StringBuilderCache.release(sb), null);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.av.liv2.cap.CameraVideoCapturer", "sto", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Close TECamera fail. cost time ");
                    sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    sb2.append(" ms");
                    AVLog.logKibana(6, "CameraVideoCapturer", StringBuilderCache.release(sb2), th);
                }
                TECameraSettings tECameraSettings = this.d;
                if (tECameraSettings != null) {
                    tECameraSettings.a = null;
                    tECameraSettings.f8346J.clear();
                }
            }
        }
    }

    public void switchCamera() {
        int i;
        int i2;
        try {
            this.h.checkIsOnValidThread();
            AVLog.ioi("CameraVideoCapturer", "switchCamera");
            if (this.c == null) {
                this.f.onVideoCaptureError(-205, new Exception("Capture already release"));
                return;
            }
            int i3 = 1;
            if (status() != 1) {
                AVLog.ioe("CameraVideoCapturer", "Camera no ready.");
                return;
            }
            boolean zIsBackCam = isBackCam();
            if (this.R != 0) {
                i = 1;
            } else {
                i = 0;
            }
            this.R = i;
            if (this.Q != 0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            this.Q = i2;
            if (zIsBackCam) {
                this.R = -101;
            }
            if (!isCamera2Like()) {
                this.R = -100;
                this.Q = -100;
            }
            if (!zIsBackCam) {
                if (this.R == 1) {
                    i3 = 2;
                } else {
                    i3 = 0;
                }
            }
            this.j = i3;
            LIZ(false);
            PrivacyCertManager.switchCameraWithCert(this.c, this.j);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.av.liv2.cap.CameraVideoCapturer", "swcam", "java/lang/Throwable", ProfileManager.VERSION);
            this.i.post(new Runnable() { // from class: X.0OaO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.switchCamera();
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a8 A[Catch: Exception -> 0x0107, all -> 0x0117, TryCatch #1 {Exception -> 0x0107, blocks: (B:7:0x0010, B:9:0x001d, B:10:0x0024, B:12:0x0028, B:13:0x0038, B:20:0x0057, B:22:0x0066, B:34:0x00e9, B:37:0x00fa, B:38:0x00ff, B:29:0x00a0, B:30:0x00a8, B:32:0x00b1, B:33:0x00b3, B:35:0x00f1, B:21:0x005f, B:16:0x003d, B:17:0x004c), top: B:47:0x0010, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fa A[Catch: Exception -> 0x0107, all -> 0x0117, TryCatch #1 {Exception -> 0x0107, blocks: (B:7:0x0010, B:9:0x001d, B:10:0x0024, B:12:0x0028, B:13:0x0038, B:20:0x0057, B:22:0x0066, B:34:0x00e9, B:37:0x00fa, B:38:0x00ff, B:29:0x00a0, B:30:0x00a8, B:32:0x00b1, B:33:0x00b3, B:35:0x00f1, B:21:0x005f, B:16:0x003d, B:17:0x004c), top: B:47:0x0010, outer: #0 }] */
    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject getRealCameraStatus() {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.capture.CameraVideoCapturer.getRealCameraStatus():org.json.JSONObject");
    }

    public void setOpenAlgorithm(LiveAlgorithmParam.RhythmicMotion rhythmicMotion) {
        this.V1 = rhythmicMotion;
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public void startCameraRhythmAlgorithm(LiveAlgorithmParam.RhythmicMotion rhythmicMotion) {
        CameraAlgorithmChain cameraAlgorithmChain = this.b2;
        if (cameraAlgorithmChain != null) {
            cameraAlgorithmChain.startCameraAlgorithm(rhythmicMotion);
        }
    }

    public void onGetISOValue(int i) {
        this.v2 = i;
        this.f14121t = System.currentTimeMillis();
    }

    public void registerChooseResolutionCallback(ILiveStream.CameraResolutionListener cameraResolutionListener) {
        this.P2 = cameraResolutionListener;
        C1767280vyt c1767280vyt = this.c;
        if (c1767280vyt != null) {
            c1767280vyt.LIZLLL = this;
        }
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public int toggleFlashLight(boolean z) {
        final int[] iArr = {-1};
        C1767280vyt c1767280vyt = this.c;
        if (c1767280vyt != null) {
            try {
                this.N = true;
                TECameraServer.INSTANCE.toggleTorch(c1767280vyt, z);
                LJIIIZ(this.i, new Runnable() { // from class: X.0Odu
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int[] iArr2 = iArr;
                        if (this.b.N) {
                            i = 0;
                        } else {
                            i = -1;
                        }
                        iArr2[0] = i;
                    }
                }, 1000L);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.liv2.cap.CameraVideoCapturer", "tog1fla1lig", "java/lang/Throwable", ProfileManager.VERSION);
                return iArr[0];
            }
        }
        return iArr[0];
    }

    @Override // X.InterfaceC1768100w0D
    public void onCaptureStopped(final int i) {
        try {
            this.h.checkIsOnValidThread();
            if (this.e != null) {
                this.e = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCaptureStopped ");
            sb.append(i);
            AVLog.ioi("CameraVideoCapturer", StringBuilderCache.release(sb));
            super.stop();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.av.liv2.cap.CameraVideoCapturer", "ocapsto6", "java/lang/Throwable", ProfileManager.VERSION);
            if (!this.i.post(new Runnable() { // from class: X.0Odx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.onCaptureStopped(i);
                }
            }) && this.L1) {
                super.stop();
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public int setExposureCompensation(float f) {
        C1767280vyt c1767280vyt;
        final int[] iArr = {-1};
        IVideoCapturerControl.Range exposureCompensationRange = getExposureCompensationRange();
        if (exposureCompensationRange != null && ((f <= exposureCompensationRange.max || f >= exposureCompensationRange.min) && (c1767280vyt = this.c) != null)) {
            try {
                this.f14118O = true;
                TECameraServer.INSTANCE.setExposureCompensation(c1767280vyt, (int) f);
                LJIIIZ(this.i, new Runnable() { // from class: X.0Odv
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int[] iArr2 = iArr;
                        if (this.b.f14118O) {
                            i = 0;
                        } else {
                            i = -1;
                        }
                        iArr2[0] = i;
                    }
                }, 1000L);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.liv2.cap.CameraVideoCapturer", "seexp6com45", "java/lang/Throwable", ProfileManager.VERSION);
                return -1;
            }
        }
        return iArr[0];
    }

    public final void LIZ(boolean z) {
        StringBuilder sb;
        int i;
        try {
            if (!z) {
                sb = new StringBuilder();
                sb.append(this.C);
                sb.append("_");
                i = this.j;
            } else {
                sb = new StringBuilder();
                sb.append(this.d.b);
                sb.append("_");
                i = this.d.d;
            }
            sb.append(i);
            String string = sb.toString();
            Map<String, Bundle> map = V2;
            if (((Bundle) ((HashMap) map).get(string)) == null) {
                if (!z) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putParcelableArrayList("camera_support_fps_range", null);
                this.c.getClass();
                TECameraServer.INSTANCE.queryFeatures(string, bundle);
                if (bundle.get("camera_support_fps_range") != null) {
                    ((HashMap) map).put(string, bundle);
                }
            } else if (z) {
                return;
            }
            Bundle bundle2 = (Bundle) ((HashMap) map).get(string);
            if (bundle2 == null) {
                AVLog.ioe("CameraVideoCapturer", "CAMERA_FEATURES[\"" + string + "\"] is null.");
                return;
            }
            AVLog.iow("CameraVideoCapturer", "Feature of " + string + "(type_facing): " + bundle2);
            LIZLLL(bundle2, z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.cap.CameraVideoCapturer", "chcamfea1", "java/lang/Exception", ProfileManager.VERSION);
            AVLog.logToIODevice(6, "CameraVideoCapturer", "queryFeatures fail. ", e);
        }
    }

    @Override // X.InterfaceC628420Oe5
    public TEFrameSizei getPreviewSize(List<TEFrameSizei> list) {
        int i;
        int i2;
        int i3;
        if (o3 == null) {
            ArrayList arrayList = new ArrayList();
            o3 = arrayList;
            arrayList.addAll(list);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Camera supportPreviewSizes:");
            sb.append(o3.toString());
            AVLog.ioi("CameraVideoCapturer", StringBuilderCache.release(sb));
        }
        if (this.P2 != null) {
            ArrayList arrayList2 = new ArrayList();
            for (TEFrameSizei tEFrameSizei : o3) {
                arrayList2.add(new CameraResolutionSize(tEFrameSizei.b, tEFrameSizei.a));
            }
            this.P2.onSupportCaptureResolution(this.F, this.G, arrayList2);
        }
        TEFrameSizei tEFrameSizeiLIZ = C0OZX.LIZ(list, this.F, this.H2, this.G);
        if (tEFrameSizeiLIZ != null) {
            int i4 = this.F;
            int i5 = tEFrameSizeiLIZ.a;
            if (i4 == i5 && (i2 = this.G) == tEFrameSizeiLIZ.b) {
                boolean z = this.g2;
                if (z) {
                    i3 = i2;
                } else {
                    i3 = i4;
                }
                this.mOutWidth = i3;
                if (!z) {
                    i4 = i2;
                }
                this.mOutHeight = i4;
            } else {
                this.F = i5;
                int i6 = tEFrameSizeiLIZ.b;
                this.G = i6;
                boolean z2 = this.g2;
                if (z2) {
                    i = i6;
                } else {
                    i = i5;
                }
                this.mOutWidth = i;
                if (!z2) {
                    i5 = i6;
                }
                this.mOutHeight = i5;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Calling getPreviewSize and get default resolution:");
                sb2.append(this.mOutWidth);
                sb2.append("x");
                sb2.append(this.mOutHeight);
                AVLog.iow("CameraVideoCapturer", StringBuilderCache.release(sb2));
                this.f.onVideoCaptureInfo(2, this.mOutWidth, this.mOutHeight, "Capture Resolution Changed.");
            }
            this.f.onVideoCaptureInfo(3, tEFrameSizeiLIZ.a, tEFrameSizeiLIZ.b, "Camera Size Changed!");
        }
        return tEFrameSizeiLIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x013b  */
    @Override // X.InterfaceC1767590vzO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onFrameCaptured(final com.ss.android.ttvecamera.TECameraFrame r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.capture.CameraVideoCapturer.onFrameCaptured(com.ss.android.ttvecamera.TECameraFrame):void");
    }

    public final int LJFF(TEFrameRateRange tEFrameRateRange, TEFrameRateRange tEFrameRateRange2) {
        int i = tEFrameRateRange.b;
        int i2 = tEFrameRateRange.c;
        int i3 = i / i2;
        int i4 = tEFrameRateRange.a / i2;
        int i5 = tEFrameRateRange2.b;
        int i6 = tEFrameRateRange2.c;
        int i7 = i5 / i6;
        int i8 = tEFrameRateRange2.a / i6;
        if (i3 != i7) {
            return i3 - i7;
        }
        return i4 - i8;
    }

    public boolean copyCurrentFrame(final GlRenderDrawer glRenderDrawer, final GlTextureFrameBuffer glTextureFrameBuffer) {
        Handler handler;
        final boolean[] zArr = {false};
        if (this.u) {
            handler = this.z;
        } else {
            handler = this.i;
        }
        ThreadUtils.invokeAtFrontUninterruptibly(handler, new Runnable() { // from class: X.0ObH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GlTextureFrameBuffer glTextureFrameBuffer2;
                if (this.d.b > 0 && glRenderDrawer != null && (glTextureFrameBuffer2 = glTextureFrameBuffer) != null && glTextureFrameBuffer2.getFrameBufferId() > 0) {
                    if (glTextureFrameBuffer.getWidth() != this.d.mOutWidth || glTextureFrameBuffer.getHeight() != this.d.mOutHeight) {
                        try {
                            GlTextureFrameBuffer glTextureFrameBuffer3 = glTextureFrameBuffer;
                            CameraVideoCapturer cameraVideoCapturer = this.d;
                            glTextureFrameBuffer3.setSize(cameraVideoCapturer.mOutWidth, cameraVideoCapturer.mOutHeight);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.av.liv2.cap.CameraVideoCapturer$5", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("frameBuffer setSize failed (");
                            sb.append(e.getMessage());
                            sb.append(") w ");
                            sb.append(this.d.mOutWidth);
                            sb.append(" h ");
                            sb.append(this.d.mOutHeight);
                            AVLog.e("CameraVideoCapturer", StringBuilderCache.release(sb));
                            return;
                        }
                    }
                    Matrix matrixConvertMatrixToAndroidGraphicsMatrix = RendererCommon.convertMatrixToAndroidGraphicsMatrix(this.d.r);
                    if (this.d.isCamera2Like()) {
                        CameraVideoCapturer cameraVideoCapturer2 = this.d;
                        cameraVideoCapturer2.n = 0;
                        int i = cameraVideoCapturer2.o;
                        if (i != 1 && i != 3) {
                            if (i == 2) {
                                cameraVideoCapturer2.n = 180;
                            }
                        } else {
                            int i2 = (i - 2) * 90;
                            cameraVideoCapturer2.n = i2;
                            cameraVideoCapturer2.n = (i2 + 180) % 360;
                        }
                    }
                    if (this.d.n != 0) {
                        Matrix matrixObtainMatrix = MatrixUtil.obtainMatrix(1, false);
                        matrixObtainMatrix.reset();
                        matrixObtainMatrix.preTranslate(0.5f, 0.5f);
                        matrixObtainMatrix.preRotate(-this.d.n);
                        matrixObtainMatrix.preTranslate(-0.5f, -0.5f);
                        if (matrixConvertMatrixToAndroidGraphicsMatrix != null) {
                            if (this.d.isCamera2Like()) {
                                matrixObtainMatrix.postConcat(matrixConvertMatrixToAndroidGraphicsMatrix);
                            } else {
                                matrixObtainMatrix.preConcat(matrixConvertMatrixToAndroidGraphicsMatrix);
                            }
                        }
                        matrixConvertMatrixToAndroidGraphicsMatrix = matrixObtainMatrix;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("CopyFrame CameraType ");
                    sb2.append(this.d.d.b);
                    sb2.append(" mRotation ");
                    sb2.append(this.d.n);
                    sb2.append(" dpyRotation ");
                    sb2.append(this.d.o);
                    AVLog.iod("CameraVideoCapturer", StringBuilderCache.release(sb2));
                    float[] fArrConvertMatrixFromAndroidGraphicsMatrix = RendererCommon.convertMatrixFromAndroidGraphicsMatrix(matrixConvertMatrixToAndroidGraphicsMatrix);
                    try {
                        GLES20.glBindFramebuffer(36160, glTextureFrameBuffer.getFrameBufferId());
                        GlRenderDrawer glRenderDrawer2 = glRenderDrawer;
                        CameraVideoCapturer cameraVideoCapturer3 = this.d;
                        glRenderDrawer2.drawOes(cameraVideoCapturer3.b, null, fArrConvertMatrixFromAndroidGraphicsMatrix, 0, 0, cameraVideoCapturer3.mOutWidth, cameraVideoCapturer3.mOutHeight);
                        if (this.d.u) {
                            GLES20.glFinish();
                        } else {
                            GLES20.glFlush();
                        }
                        GLES20.glBindFramebuffer(36160, 0);
                        GlUtil.checkNoGLES2Error("CameraVideoCapturer.copyCurrentFrame");
                        zArr[0] = true;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.av.liv2.cap.CameraVideoCapturer$5", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("copyCurrentFrame error: ");
                        sb3.append(e2.toString());
                        AVLog.ioe("CameraVideoCapturer", StringBuilderCache.release(sb3));
                    }
                }
            }
        });
        return zArr[0];
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public int startZoom(boolean z, float f) {
        C1767280vyt c1767280vyt = this.c;
        if (c1767280vyt != null) {
            return TECameraServer.INSTANCE.startZoom(c1767280vyt, f, new InterfaceC1768770w1I() { // from class: X.0Oe3
                @Override // X.InterfaceC1768770w1I
                public final boolean enableSmooth() {
                    return true;
                }

                @Override // X.InterfaceC1768770w1I
                public final void onChange(int i, float f2, boolean z2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cameraType ");
                    sb.append(i);
                    sb.append(", zoomValue ");
                    sb.append(f2);
                    sb.append(", stopped ");
                    sb.append(z2);
                    AVLog.iow("CameraVideoCapturer", StringBuilderCache.release(sb));
                }

                @Override // X.InterfaceC1768770w1I
                public final void onZoomSupport(int i, boolean z2, boolean z3, float f2, List<Integer> list) {
                    String str;
                    Iterator<Integer> it = list.iterator();
                    String str2 = "";
                    String strRelease = "";
                    while (it.hasNext()) {
                        int iIntValue = it.next().intValue();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strRelease);
                        if (strRelease.isEmpty()) {
                            str = "[";
                        } else {
                            str = ", ";
                        }
                        sb.append(str);
                        sb.append(iIntValue);
                        strRelease = StringBuilderCache.release(sb);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    if (!strRelease.isEmpty()) {
                        str2 = "]";
                    }
                    sb2.append(str2);
                    String strRelease2 = StringBuilderCache.release(sb2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("cameraType ");
                    sb3.append(i);
                    sb3.append(", supportZoom ");
                    sb3.append(z2);
                    sb3.append(", supportSmooth ");
                    sb3.append(z3);
                    sb3.append(", maxZoom ");
                    sb3.append(f2);
                    sb3.append(", ratios ");
                    sb3.append(strRelease2);
                    AVLog.iow("CameraVideoCapturer", StringBuilderCache.release(sb3));
                }
            });
        }
        return -1;
    }

    public final C1767700vzZ LJIIIIZZ(int i, int i2) {
        this.h.checkIsOnValidThread();
        this.g.release();
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.b);
        this.g = surfaceTexture;
        surfaceTexture.updateTexImage();
        this.g.setDefaultBufferSize(i, i2);
        return new C1767700vzZ(new TEFrameSizei(i, i2), (InterfaceC1767590vzO) this, true, this.g, this.b);
    }

    public TEFrameSizei getAdaptedFrameSize(int i, int i2) {
        boolean z;
        TEFrameSizei tEFrameSizeiLIZ;
        int i3;
        int iMax = Math.max(i, i2);
        int iMin = Math.min(i, i2);
        if (i2 != iMin) {
            z = true;
        } else {
            z = false;
        }
        List<TEFrameSizei> list = o3;
        if (list != null && (tEFrameSizeiLIZ = C0OZX.LIZ(list, iMax, this.H2, iMin)) != null) {
            int i4 = tEFrameSizeiLIZ.a;
            if (iMax != i4 || iMin != tEFrameSizeiLIZ.b) {
                if (z) {
                    i3 = tEFrameSizeiLIZ.b;
                } else {
                    i3 = i4;
                    i4 = tEFrameSizeiLIZ.b;
                }
                return new TEFrameSizei(i3, i4);
            }
            return null;
        }
        return null;
    }

    @Override // X.InterfaceC1768100w0D
    public void onError(final int i, String str) throws JSONException {
        final Exception exc = new Exception(str);
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(this.i.getLooper())) {
            onErrorOnHandler(i, exc);
        } else {
            this.i.post(new Runnable() { // from class: X.0Odt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    this.c.onErrorOnHandler(i, exc);
                }
            });
        }
    }

    public void onErrorOnHandler(int i, Exception exc) throws JSONException {
        switch (i) {
            case -417:
            case -416:
                this.N = false;
                break;
            case -415:
            case -414:
            case -413:
                this.f14118O = false;
                break;
            case -412:
            case -411:
                this.M = false;
                break;
            default:
                this.mStatus = 2;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("TECaptureError", i);
                    jSONObject.put("params", this.B);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.av.liv2.cap.CameraVideoCapturer", "oerohan", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (i != -404) {
                    AVLog.logKibana(6, "CameraVideoCapturer", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), exc);
                }
                if (this.M && this.f14118O && i != -404 && i != -409 && i != -403 && i != -420 && i != -421 && i != -105) {
                    this.f.onVideoCaptureError(i, exc);
                    break;
                } else {
                    this.f.onVideoCaptureInfo(1, i, 0, "Camera error!");
                    break;
                }
                break;
        }
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public int queryZoomAbility(final boolean z, boolean z2) {
        final int[] iArr = {0, 0};
        final Object obj = new Object();
        C1767280vyt c1767280vyt = this.c;
        if (c1767280vyt != null) {
            int iQueryZoomAbility = TECameraServer.INSTANCE.queryZoomAbility(c1767280vyt, new InterfaceC1768770w1I() { // from class: X.0Oe2
                @Override // X.InterfaceC1768770w1I
                public final boolean enableSmooth() {
                    return z;
                }

                @Override // X.InterfaceC1768770w1I
                public final void onChange(int i, float f, boolean z3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("queryZoomAbility: cameraType ");
                    sb.append(i);
                    sb.append(", zoomValue ");
                    sb.append(f);
                    sb.append(", stopped ");
                    sb.append(z3);
                    AVLog.logToIODevice2(4, "CameraVideoCapturer", StringBuilderCache.release(sb), (Throwable) null, 31, 10000);
                }

                @Override // X.InterfaceC1768770w1I
                public final void onZoomSupport(int i, boolean z3, boolean z4, float f, List<Integer> list) {
                    String str;
                    String str2;
                    String strRelease = "";
                    Iterator<Integer> it = list.iterator();
                    while (it.hasNext()) {
                        int iIntValue = it.next().intValue();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strRelease);
                        if (strRelease.isEmpty()) {
                            str2 = "[";
                        } else {
                            str2 = ", ";
                        }
                        sb.append(str2);
                        sb.append(iIntValue);
                        strRelease = StringBuilderCache.release(sb);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    if (strRelease.isEmpty()) {
                        str = "";
                    } else {
                        str = "]";
                    }
                    sb2.append(str);
                    String strRelease2 = StringBuilderCache.release(sb2);
                    try {
                        synchronized (obj) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("queryZoomAbility: cameraType ");
                            sb3.append(i);
                            sb3.append(", supportZoom ");
                            sb3.append(z3);
                            sb3.append(", supportSmooth ");
                            sb3.append(z4);
                            sb3.append(", maxZoom ");
                            sb3.append(f);
                            sb3.append(", ratios ");
                            sb3.append(strRelease2);
                            AVLog.logToIODevice2(4, "CameraVideoCapturer", StringBuilderCache.release(sb3), (Throwable) null, 20, 10000);
                            iArr[1] = (int) f;
                            obj.notifyAll();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.av.liv2.cap.CameraVideoCapturer$18", "onZoomSupport", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }, z2);
            iArr[0] = iQueryZoomAbility;
            if (iQueryZoomAbility != 0) {
                return -Math.abs(iQueryZoomAbility);
            }
            try {
                synchronized (obj) {
                    obj.wait(500L);
                    if (iArr[1] == 0) {
                        AVLog.logToIODevice2(4, "CameraVideoCapturer", "queryZoomAbility: query timeout", (Throwable) null, 66, 10000);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.cap.CameraVideoCapturer", "qzoabi1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return iArr[1];
    }

    public int updateCaptureResolution(int i, int i2) {
        boolean z;
        TEFrameSizei tEFrameSizeiLIZ;
        int i3;
        int i4;
        int i5;
        this.F = Math.max(i, i2);
        int iMin = Math.min(i, i2);
        this.G = iMin;
        if (i2 != iMin) {
            z = true;
        } else {
            z = false;
        }
        this.g2 = z;
        List<TEFrameSizei> list = o3;
        if (list != null && (tEFrameSizeiLIZ = C0OZX.LIZ(list, this.F, this.H2, iMin)) != null) {
            int i6 = this.F;
            int i7 = tEFrameSizeiLIZ.a;
            if (i6 == i7 && (i4 = this.G) == tEFrameSizeiLIZ.b) {
                boolean z2 = this.g2;
                if (z2) {
                    i5 = i4;
                } else {
                    i5 = i6;
                }
                this.mOutWidth = i5;
                if (!z2) {
                    i6 = i4;
                }
                this.mOutHeight = i6;
            } else {
                this.F = i7;
                int i8 = tEFrameSizeiLIZ.b;
                this.G = i8;
                boolean z3 = this.g2;
                if (z3) {
                    i3 = i8;
                } else {
                    i3 = i7;
                }
                this.mOutWidth = i3;
                if (!z3) {
                    i7 = i8;
                }
                this.mOutHeight = i7;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Calling getPreviewSize and get default resolution:");
                sb.append(this.mOutWidth);
                sb.append("x");
                sb.append(this.mOutHeight);
                AVLog.iow("CameraVideoCapturer", StringBuilderCache.release(sb));
                this.f.onVideoCaptureInfo(2, this.mOutWidth, this.mOutHeight, "Capture Resolution Changed.");
            }
            this.f.onVideoCaptureInfo(3, tEFrameSizeiLIZ.a, tEFrameSizeiLIZ.b, "Camera Size Changed!");
        }
        long jNanoTime = TimeUtils.nanoTime();
        this.c.LJIIIZ();
        this.c.LIZIZ(LJIIIIZZ(this.F, this.G));
        int iLJIIIIZZ = this.c.LJIIIIZZ();
        long jNanoTime2 = TimeUtils.nanoTime() - jNanoTime;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("restart Camera with cost Ns:");
        sb2.append(jNanoTime2);
        AVLog.logKibana(5, "CameraVideoCapturer", StringBuilderCache.release(sb2), null);
        return iLJIIIIZZ;
    }

    public final void LIZLLL(Bundle bundle, boolean z) {
        String str;
        String str2;
        try {
            int i = this.V;
            if (i <= 0) {
                return;
            }
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("camera_support_fps_range");
            if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
                Collections.sort(parcelableArrayList, new AComparatorS798S0100000_15(this, 1));
                TEFrameRateRange tEFrameRateRange = new TEFrameRateRange(UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE);
                String string = "";
                Iterator it = parcelableArrayList.iterator();
                while (it.hasNext()) {
                    TEFrameRateRange tEFrameRateRange2 = (TEFrameRateRange) it.next();
                    int i2 = tEFrameRateRange2.b;
                    int i3 = tEFrameRateRange2.c;
                    int i4 = i2 / i3;
                    int i5 = tEFrameRateRange2.a / i3;
                    int i6 = tEFrameRateRange.b / tEFrameRateRange.c;
                    if (i4 >= i && (LJFF(tEFrameRateRange2, tEFrameRateRange) < 0 || (this.W && i6 < i))) {
                        tEFrameRateRange = new TEFrameRateRange(i5, i4);
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(string);
                    if (string.isEmpty()) {
                        str2 = "";
                    } else {
                        str2 = ", ";
                    }
                    sb.append(str2);
                    sb.append("(");
                    sb.append(i5);
                    sb.append(", ");
                    sb.append(i4);
                    sb.append(")");
                    string = sb.toString();
                }
                if (tEFrameRateRange.b != Integer.MAX_VALUE && LJFF(tEFrameRateRange, this.d.c) != 0) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Dest fps: ");
                    sb2.append(this.V);
                    sb2.append(". Fps range list: [");
                    sb2.append(string);
                    sb2.append("]. mCapture.setPreviewFpsRange(");
                    sb2.append(tEFrameRateRange.a);
                    sb2.append(", ");
                    sb2.append(tEFrameRateRange.b);
                    sb2.append(")");
                    if (!z) {
                        str = " before ";
                    } else {
                        str = " after ";
                    }
                    sb2.append(str);
                    sb2.append("open camera.");
                    AVLog.iow("CameraVideoCapturer", sb2.toString());
                    synchronized (this.s) {
                        this.d.c = tEFrameRateRange;
                        this.c.getClass();
                        TECameraServer.INSTANCE.setPreviewFpsRange(tEFrameRateRange);
                        this.mFps = tEFrameRateRange.b;
                    }
                    return;
                }
                return;
            }
            AVLog.ioe("CameraVideoCapturer", "TECameraCapture query CAMERA_SUPPORT_FPS_RANGE get null.");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.cap.CameraVideoCapturer", "chres6fpran", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00d3 A[PHI: r3 r9
      0x00d3: PHI (r3v2 java.lang.String) = (r3v1 java.lang.String), (r3v5 java.lang.String), (r3v1 java.lang.String) binds: [B:28:0x0094, B:34:0x00c2, B:31:0x00bd] A[DONT_GENERATE, DONT_INLINE]
      0x00d3: PHI (r9v1 int) = (r9v0 int), (r9v3 int), (r9v4 int) binds: [B:28:0x0094, B:34:0x00c2, B:31:0x00bd] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC1768100w0D
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCaptureStarted(final int r8, int r9) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.capture.CameraVideoCapturer.onCaptureStarted(int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x01c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void tryDeliverFrame(long r26, long r28) {
        /*
            Method dump skipped, instructions count: 573
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.capture.CameraVideoCapturer.tryDeliverFrame(long, long):void");
    }

    public final void LJIIIZ(Handler handler, final Runnable runnable, long j) {
        if (handler != null && j > 0) {
            final Object obj = new Object();
            final boolean[] zArr = {false};
            synchronized (obj) {
                if (handler.post(new Runnable() { // from class: X.0ObQ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        runnable.run();
                        zArr[0] = true;
                        synchronized (obj) {
                            obj.notify();
                        }
                    }
                })) {
                    try {
                        obj.wait(j);
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.s.av.liv2.cap.CameraVideoCapturer", "poandwa", "java/lang/InterruptedException", ProfileManager.VERSION);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1768100w0D
    public void onInfo(int i, int i2, String str) throws JSONException {
        if (i == 120) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("TECaptureInfo", i);
                jSONObject.put("Ext", i2);
                jSONObject.put("msg", str);
                jSONObject.put("CameraType", this.C);
                jSONObject.put("CameraOpenRetryCnt", this.D);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.cap.CameraVideoCapturer", "oi", "java/lang/Exception", ProfileManager.VERSION);
            }
            AVLog.logKibana(4, "CameraVideoCapturer", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), null);
            return;
        }
        if (i == 0) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("TECaptureInfo", i);
                jSONObject2.put("Ext", i2);
                jSONObject2.put("msg", str);
                jSONObject2.put("CameraType", this.C);
                jSONObject2.put("CameraRetryStartPreviewCnt", this.E);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.av.liv2.cap.CameraVideoCapturer", "oi", "java/lang/Exception", ProfileManager.VERSION);
            }
            AVLog.logKibana(4, "CameraVideoCapturer", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), null);
            return;
        }
        if (i == 1) {
            LIZ(true);
            return;
        }
        if (i == 121) {
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("TECaptureInfo", i);
                jSONObject3.put("VideoCaptureMinFps", this.u1);
                jSONObject3.put("VideoCaptureFps", this.mFps);
                jSONObject3.put("RealFpsRange", str);
                jSONObject3.put("CameraType", this.C);
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.av.liv2.cap.CameraVideoCapturer", "oi", "java/lang/Exception", ProfileManager.VERSION);
            }
            AVLog.logKibana(4, "CameraVideoCapturer", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3), null);
            return;
        }
        AVLog.iod("CameraVideoCapturer", "TECapture type " + i + " ext " + i2 + " msg " + str);
    }

    @Override // com.ss.avframework.capture.video.ExternalVideoCapturer, com.ss.avframework.capture.video.VideoCapturer
    public void start(int i, int i2, int i3) {
        boolean z;
        int i4;
        boolean z2;
        int i5;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start(");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        sb.append(", ");
        sb.append(i3);
        sb.append(")");
        AVLog.ioi("CameraVideoCapturer", StringBuilderCache.release(sb));
        this.mOutWidth = i;
        this.mOutHeight = i2;
        LIZIZ();
        this.G = Math.min(i, i2);
        this.F = Math.max(i, i2);
        if (this.mOutWidth == this.G) {
            z = true;
        } else {
            z = false;
        }
        this.g2 = z;
        this.mFps = i3;
        synchronized (this.s) {
            if (this.c != null) {
                TECameraSettings tECameraSettings = new TECameraSettings(this.a, this.C, this.F, this.G);
                this.d = tECameraSettings;
                int i6 = this.u1;
                if (i6 <= 0 || i6 > 30 || (i5 = this.mFps) <= 0 || i5 > 30 || i6 > i5) {
                    int i7 = this.mFps;
                    if (i7 < 30) {
                        i4 = i7;
                    } else {
                        i4 = this.d.c.a;
                    }
                    tECameraSettings.c = new TEFrameRateRange(i4, i7);
                } else {
                    tECameraSettings.c = new TEFrameRateRange(this.u1, this.mFps);
                }
                if (this.v1 == 1) {
                    this.d.Q = 0;
                } else {
                    this.d.Q = 3;
                }
                TECameraSettings tECameraSettings2 = this.d;
                tECameraSettings2.R = this.P1;
                tECameraSettings2.d = this.j;
                int i8 = this.x1;
                if (i8 == -1) {
                    i8 = tECameraSettings2.I;
                }
                tECameraSettings2.I = i8;
                int i9 = this.y1;
                if (i9 == -1) {
                    i9 = tECameraSettings2.H;
                }
                tECameraSettings2.H = i9;
                tECameraSettings2.N = this.U;
                int i10 = this.D;
                tECameraSettings2.y = i10;
                tECameraSettings2.A = i10;
                tECameraSettings2.z = this.E;
                tECameraSettings2.U = this.H;
                tECameraSettings2.T = this.f14117J;
                if (this.Q == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                tECameraSettings2.f8348X = z2;
                tECameraSettings2.o = this.T;
                tECameraSettings2.u1 = this.K;
                tECameraSettings2.f8346J.putBoolean("enableFrontFacingVideoContinueFocus", this.C1);
                this.d.f8346J.putInt("useCameraFaceDetect", this.S);
                this.d.f8346J.putBoolean("enablePreviewTemplate", this.H1);
                TECameraSettings tECameraSettings3 = this.d;
                Boolean bool = Boolean.TRUE;
                try {
                    Field declaredField = TECameraSettings.class.getDeclaredField("mEnableMonitorRuntimeInfo");
                    declaredField.setAccessible(true);
                    declaredField.set(tECameraSettings3, bool);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.av.liv2.cap.CameraVideoCapturer", "sefievaref1", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                TECameraSettings tECameraSettings4 = this.d;
                try {
                    Field declaredField2 = TECameraSettings.class.getDeclaredField("mRuntimeInfoMonitorPeriod");
                    declaredField2.setAccessible(true);
                    declaredField2.set(tECameraSettings4, 5000);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.av.liv2.cap.CameraVideoCapturer", "sefievaref1", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                LIZ(false);
                this.p = TimeUtils.currentTimeMs();
                this.q = false;
                int iCameraConnectWithCert = PrivacyCertManager.cameraConnectWithCert(this.c, this.d);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("TECameraCapture: ");
                sb2.append(this.c);
                sb2.append(" connect, CameraVideoCapturer: ");
                sb2.append(this);
                AVLog.logKibana(4, "CameraVideoCapturer", StringBuilderCache.release(sb2), null);
                if (iCameraConnectWithCert != 0) {
                    VideoCapturer.VideoCapturerObserver videoCapturerObserver = this.f;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Capture connect failed(");
                    sb3.append(iCameraConnectWithCert);
                    sb3.append(")");
                    videoCapturerObserver.onVideoCaptureError(iCameraConnectWithCert, new Exception(StringBuilderCache.release(sb3)));
                }
            } else {
                this.f.onVideoCaptureError(-204, new Exception("Capture already release"));
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.control.IVideoCapturerControl
    public int setFocusAreas(int i, int i2, int i3, int i4) {
        final int[] iArr = {-1};
        C1767280vyt c1767280vyt = this.c;
        if (c1767280vyt != null) {
            try {
                this.M = true;
                TEFocusSettings tEFocusSettings = new TEFocusSettings(i, i2, i3, i4, 0.15f);
                tEFocusSettings.LJFF = System.currentTimeMillis();
                TECameraServer.INSTANCE.focusAtPoint(c1767280vyt, tEFocusSettings);
                LJIIIZ(this.i, new Runnable() { // from class: X.0Odw
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i5;
                        int[] iArr2 = iArr;
                        if (this.b.M) {
                            i5 = 0;
                        } else {
                            i5 = -1;
                        }
                        iArr2[0] = i5;
                    }
                }, PageSessionHandleDelay.DEFAULT);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.liv2.cap.CameraVideoCapturer", "sefocare3", "java/lang/Throwable", ProfileManager.VERSION);
                return -1;
            }
        }
        return iArr[0];
    }

    @Override // com.ss.avframework.capture.video.VideoCapturer
    public int onFrame(VideoFrame.Buffer buffer, int i, int i2, int i3, long j) {
        return super.onFrame(buffer, i, i2, i3, j);
    }

    /* JADX WARN: Type inference failed for: r0v83, types: [X.0Ob5] */
    public CameraVideoCapturer(Handler handler, boolean z, VideoCapturer.VideoCapturerObserver videoCapturerObserver, Context context, int i, Bundle bundle) {
        int i2;
        int i3;
        int i4;
        String string;
        int i5;
        boolean z2;
        boolean z3;
        boolean z4;
        WindowManager windowManager;
        int i6;
        super(videoCapturerObserver, handler);
        this.r = new float[16];
        this.s = new Object();
        this.y = true;
        this.M = false;
        this.N = false;
        this.f14118O = false;
        this.P = null;
        this.f14119X = 0;
        this.f14120Y = 0;
        this.Z = -1;
        this.x1 = -1;
        this.y1 = -1;
        this.C1 = true;
        this.H1 = false;
        this.L1 = true;
        this.P1 = false;
        this.p2 = 0L;
        this.u2 = 0L;
        this.v2 = -2147483648L;
        this.H2 = false;
        this.b = i;
        this.B = bundle;
        boolean z5 = bundle.getBoolean("useCamera2API");
        int i7 = Build.VERSION.SDK_INT;
        if (i7 < 24 && z5) {
            if (handler != null && videoCapturerObserver != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Find using CameraV2 at SDK ");
                sb.append(i7);
                sb.append(" with force using CameraV1");
                AVLog.iow("CameraVideoCapturer", StringBuilderCache.release(sb));
            }
            bundle.putBoolean("useCamera2API", false);
            z5 = false;
        }
        if (z5) {
            i2 = 2;
            if (bundle.containsKey("cameraType") && (i6 = bundle.getInt("cameraType")) > 2) {
                i2 = i6;
            }
        } else {
            i2 = 1;
        }
        C1767280vyt c1767280vyt = new C1767280vyt(this);
        this.c = c1767280vyt;
        if (bundle.getBoolean("auto_cap_size")) {
            c1767280vyt.LIZLLL = this;
        }
        C1767280vyt.LJI(new InterfaceC1767530vzI() { // from class: X.0Odp
            @Override // X.InterfaceC1767530vzI
            public final void LIZIZ(long j, String str) throws JSONException {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(str, j);
                    AVLog.ioi("CameraVideoCapturer", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.av.liv2.cap.CameraVideoCapturer$1", "perfLong", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            @Override // X.InterfaceC1767530vzI
            public final void LIZJ(double d, String str) throws JSONException {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(str, d);
                    AVLog.ioi("CameraVideoCapturer", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.av.liv2.cap.CameraVideoCapturer$1", "perfDouble", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            @Override // X.InterfaceC1767530vzI
            public final void LIZ(String str, String str2) throws JSONException {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(str, str2);
                    AVLog.ioi("CameraVideoCapturer", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.av.liv2.cap.CameraVideoCapturer$1", "perfString", "java/lang/Exception", ProfileManager.VERSION);
                }
                if ("te_record_camera_runtime_info".equals(str)) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(str2);
                        this.LIZ.p2 = JSONObjectProtectorUtils.getLong(jSONObject2, "avgExposureTime");
                        this.LIZ.u2 = JSONObjectProtectorUtils.getLong(jSONObject2, "AvgFps");
                        if (!jSONObject2.isNull("AvgISO")) {
                            this.LIZ.onGetISOValue(JSONObjectProtectorUtils.getInt(jSONObject2, "AvgISO"));
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.av.liv2.cap.CameraVideoCapturer$1", "perfString", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        });
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("TECameraCapture: ");
        sb2.append(c1767280vyt);
        sb2.append(" is created, CameraVideoCapturer: ");
        sb2.append(this);
        sb2.append(", front ");
        sb2.append(z);
        sb2.append(", params ");
        sb2.append(bundle);
        AVLog.logKibana(4, "CameraVideoCapturer", StringBuilderCache.release(sb2), null);
        ThreadUtils.invokeAtFrontUninterruptibly(handler, new Runnable() { // from class: X.0OdJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.h = new ThreadUtils.ThreadChecker();
                this.a.g = new SurfaceTexture(this.a.b);
            }
        });
        this.i = handler;
        this.f = videoCapturerObserver;
        this.a = context;
        enableSigalMode(true);
        this.C = i2;
        this.D = bundle.getInt("camera_open_retry_cnt");
        this.E = bundle.getInt("camera_retry_start_preview_cnt");
        int i8 = bundle.getInt("camera_log_level");
        int i9 = -100;
        if (z5) {
            if (bundle.getBoolean("enableCameraStabilization")) {
                i3 = 1;
            } else {
                i3 = 0;
            }
        } else {
            i3 = -100;
        }
        this.Q = i3;
        if (z) {
            i9 = -101;
        } else if (z5) {
            if (bundle.getBoolean("enableWideAngle")) {
                i9 = 1;
            } else {
                i9 = 0;
            }
        }
        this.R = i9;
        if (z) {
            i4 = 1;
        } else if (i9 == 1) {
            i4 = 2;
        } else {
            i4 = 0;
        }
        this.j = i4;
        this.S = bundle.getInt("cameraFaceAEStrategy");
        this.T = bundle.getBoolean("enableWideFov");
        this.V = bundle.getInt("destFps");
        this.W = bundle.getBoolean("fixFpsRangeCompareBug");
        this.U = bundle.getBoolean("enableFallback");
        this.H = bundle.getBoolean("isForceCloseCamera");
        this.f14117J = bundle.getBoolean("is_camera_open_close_sync");
        HandlerC628270Odq handlerC628270Odq = new HandlerC628270Odq(this, handler.getLooper());
        QmiHandler.setName2(handlerC628270Odq, "CameraVideoCapturer_<init>_mGetISOHandler");
        this.T2 = handlerC628270Odq;
        if (bundle.containsKey("textureMinFilter")) {
            string = bundle.getString("textureMinFilter");
        } else {
            string = null;
        }
        this.V0 = string;
        LIZIZ();
        this.u1 = bundle.getInt("videoCaptureMinFps");
        this.v1 = bundle.getInt("cameraFrameRateStrategy");
        this.K = bundle.getBoolean("enableOpenCamera1Opt");
        if (bundle.containsKey("requiredCameraLevel")) {
            i5 = bundle.getInt("requiredCameraLevel");
        } else {
            i5 = -1;
        }
        this.x1 = i5;
        this.y1 = bundle.containsKey("cameraMode") ? bundle.getInt("cameraMode") : -1;
        if (bundle.containsKey("enableFrontFacingVideoContinueFocus")) {
            z2 = bundle.getBoolean("enableFrontFacingVideoContinueFocus");
        } else {
            z2 = true;
        }
        this.C1 = z2;
        if (bundle.containsKey("enablePreviewTemplate")) {
            z3 = bundle.getBoolean("enablePreviewTemplate");
        } else {
            z3 = false;
        }
        this.H1 = z3;
        if (bundle.containsKey("enableCallBackStop")) {
            z4 = bundle.getBoolean("enableCallBackStop");
        } else {
            z4 = true;
        }
        this.L1 = z4;
        boolean z6 = bundle.getBoolean("need_oes_to_2d");
        this.u = z6;
        this.H0 = bundle.getBoolean("try_delive_frame_with_time");
        this.C2 = bundle.getBoolean("using_self_define_timestamp");
        this.G2 = bundle.getBoolean("video_frame_elapse_disperse");
        this.H2 = bundle.getBoolean("enableChooseBestCaptureResolution");
        this.P1 = bundle.getBoolean("is_use_hint");
        if (z6 && this.A == null) {
            GLThread gLThreadLockGLThread = SafeHandlerThreadPoolExecutor.lockGLThread("LSOesTo2DThread");
            this.A = gLThreadLockGLThread;
            ThreadMethodProxy.start(gLThreadLockGLThread);
            this.z = this.A.getHandler();
        }
        Context context2 = this.a;
        if (context2 != null && (windowManager = (WindowManager) context2.getSystemService("window")) != null) {
            this.o = windowManager.getDefaultDisplay().getRotation();
        }
        if (i8 > 0 && i8 <= 5) {
            this.I = new InterfaceC1766140vx3() { // from class: X.0Ob5
                @Override // X.InterfaceC1766140vx3
                public final void Log(byte b, String str, String str2) {
                    if (b == 16) {
                        AVLog.iov(str, str2);
                        return;
                    }
                    if (b == 8) {
                        AVLog.iod(str, str2);
                        return;
                    }
                    if (b == 4) {
                        AVLog.ioi(str, str2);
                    } else if (b == 2) {
                        AVLog.iow(str, str2);
                    } else {
                        if (b != 1) {
                            return;
                        }
                        AVLog.ioe(str, str2);
                    }
                }
            };
        }
        C626560Ob5 c626560Ob5 = this.I;
        if (c626560Ob5 != null) {
            if (i8 != 0) {
                if (i8 != 1) {
                    if (i8 != 2) {
                        if (i8 != 3) {
                            if (i8 != 4) {
                                if (i8 != 5) {
                                    C1767280vyt.LJFF((byte) 0, c626560Ob5);
                                } else {
                                    C1767280vyt.LJFF((byte) 1, c626560Ob5);
                                }
                            } else {
                                C1767280vyt.LJFF((byte) 3, c626560Ob5);
                            }
                        } else {
                            C1767280vyt.LJFF((byte) 7, c626560Ob5);
                        }
                    } else {
                        C1767280vyt.LJFF((byte) 15, c626560Ob5);
                    }
                } else {
                    C1767280vyt.LJFF((byte) 31, c626560Ob5);
                }
            } else {
                C1767280vyt.LJFF((byte) 0, c626560Ob5);
            }
        }
        this.b2 = new CameraAlgorithmChain(c1767280vyt, handler, null);
    }
}
