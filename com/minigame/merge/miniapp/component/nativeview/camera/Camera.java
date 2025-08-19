package com.minigame.merge.miniapp.component.nativeview.camera;

import X.C0XNL;
import X.C1782500wNR;
import X.C1782530wNU;
import X.C1782560wNX;
import X.C1782570wNY;
import X.C1CB3;
import X.C1CCA;
import X.C495940JQf;
import X.C496020JQn;
import X.C496040JQp;
import X.C496360JRv;
import X.RunnableC1782550wNW;
import X.TextureViewSurfaceTextureListenerC1782580wNZ;
import Y.AComparatorS79S0000000_26;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.Image;
import android.media.ImageReader;
import android.util.Range;
import android.util.Size;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.privacy.IMglPrivacyService;
import com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.libyuv.util.YuvUtil;
import com.minigame.merge.miniapp.component.nativeview.camera.Camera;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.tt.miniapphost.AppBrandLogger;
import defpackage.v2;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class Camera extends FrameLayout {
    public static int C = 0;
    public static int D = 0;
    public final C1782530wNU A;
    public final RunnableC1782550wNW B;
    public final int a;
    public final int b;
    public final C1782560wNX c;
    public final C1CCA d;
    public String e;
    public Size f;
    public Size g;
    public float h;
    public TextureView i;
    public SurfaceTexture j;
    public Surface k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f8296m;
    public FlashMode n;
    public ImageReader o;
    public Surface p;
    public volatile boolean q;
    public final CameraManager r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public CameraCharacteristics f8297t;
    public CameraDevice u;
    public CameraCaptureSession v;
    public BdpHandler w;
    public PthreadHandlerThreadV2 x;
    public final C1782500wNR y;
    public final TextureViewSurfaceTextureListenerC1782580wNZ z;

    public final void LIZJ() {
        BdpPool.cancelRunnable(this.B);
        BdpPool.runOnMain(this.B);
    }

    public final void LIZIZ() {
        if (this.x == null || this.w == null) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("BDMACameraBackground");
            this.x = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            BdpHandler bdpHandler = new BdpHandler(this.x.getLooper());
            QmiHandler.setName2(bdpHandler, "Camera_initBackgroundThreadIfNeed_mBackgroundHandler");
            this.w = bdpHandler;
        }
    }

    public float getMaxZoom() {
        try {
            Float f = (Float) this.f8297t.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
            if (f != null) {
                return f.floatValue();
            }
            return 1.0f;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.cam1.cam22", "gmaxzo", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("tmg_CameraUtil", e);
            return 1.0f;
        }
    }

    public final void LIZLLL() {
        AppBrandLogger.d("tmg_Camera", "calling release camera");
        try {
            D = 0;
            CameraCaptureSession cameraCaptureSession = this.v;
            if (cameraCaptureSession != null) {
                cameraCaptureSession.stopRepeating();
                this.v.close();
                this.v = null;
            }
            CameraDevice cameraDevice = this.u;
            if (cameraDevice != null) {
                this.u = null;
                ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getCameraDelegate().close(cameraDevice, PrivacyTokenUtil.INSTANCE.getCameraToken("ca.comp"));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.cam1.cam6", "relcamsy", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("tmg_Camera", e);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.cam1.cam6", "com_minigame_merge_miniapp_component_nativeview_camera_Camera_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final CaptureRequest LIZ(CameraDevice cameraDevice) throws CameraAccessException {
        CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(1);
        builderCreateCaptureRequest.addTarget(this.k);
        builderCreateCaptureRequest.addTarget(this.p);
        float f = this.h;
        Rect rect = (Rect) this.f8297t.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        if (f != 0.0f) {
            int iWidth = (int) (rect.width() / f);
            int iHeight = (int) (rect.height() / f);
            int iWidth2 = (rect.width() - iWidth) / 2;
            int iHeight2 = (rect.height() - iHeight) / 2;
            rect = new Rect(iWidth2, iHeight2, iWidth + iWidth2, iHeight + iHeight2);
        }
        builderCreateCaptureRequest.set(CaptureRequest.SCALER_CROP_REGION, rect);
        Range[] rangeArr = (Range[]) this.f8297t.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        Range range = rangeArr[0];
        int iAbs = Math.abs(((Integer) range.getLower()).intValue() - 30) + Math.abs(((Integer) range.getUpper()).intValue() - 30);
        for (int i = 1; i < rangeArr.length; i++) {
            int iAbs2 = Math.abs(((Integer) rangeArr[i].getLower()).intValue() - 30) + Math.abs(((Integer) rangeArr[i].getUpper()).intValue() - 30);
            if (iAbs2 < iAbs) {
                range = rangeArr[i];
                iAbs = iAbs2;
            }
        }
        builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, range);
        builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AF_MODE, 4);
        if (FlashMode.TORCH.equals(this.n)) {
            builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AE_MODE, 1);
            builderCreateCaptureRequest.set(CaptureRequest.FLASH_MODE, 2);
        } else {
            builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AE_MODE, 2);
            builderCreateCaptureRequest.set(CaptureRequest.FLASH_MODE, 0);
        }
        AppBrandLogger.d("tmg_Camera", "zoom: ", Float.valueOf(this.h), "zoomRect: ", rect);
        return builderCreateCaptureRequest.build();
    }

    public enum DevicePosition {
        FRONT("front"),
        BACK("back");

        public final String name;

        public static DevicePosition getDevicePositionByName(String str, DevicePosition devicePosition) {
            for (DevicePosition devicePosition2 : values()) {
                if (devicePosition2.name.equals(str)) {
                    return devicePosition2;
                }
            }
            return devicePosition;
        }

        DevicePosition(String str) {
            this.name = str;
        }
    }

    public enum FlashMode {
        AUTO("auto"),
        ON("on"),
        OFF("off"),
        TORCH("torch");

        public final String name;

        public static FlashMode getFlashByName(String str, FlashMode flashMode) {
            for (FlashMode flashMode2 : values()) {
                if (flashMode2.name.equals(str)) {
                    return flashMode2;
                }
            }
            return flashMode;
        }

        FlashMode(String str) {
            this.name = str;
        }
    }

    public enum FrameSizeLevel {
        SMALL("small", new Size(ReportExperiment.MASK_REPORT, 320)),
        MEDIUM("medium", new Size(480, 640)),
        LARGE("large", new Size(OpenOptimizeTakePhotoMaxW.OPTION_W, 960));

        public final String name;
        public final Size standardSize;

        public static FrameSizeLevel getFrameSizeLevelByName(String str, FrameSizeLevel frameSizeLevel) {
            for (FrameSizeLevel frameSizeLevel2 : values()) {
                if (frameSizeLevel2.name.equals(str)) {
                    return frameSizeLevel2;
                }
            }
            return frameSizeLevel;
        }

        FrameSizeLevel(String str, Size size) {
            this.name = str;
            this.standardSize = size;
        }
    }

    public enum ResolutionLevel {
        LOW("low", new Size(320, ReportExperiment.MASK_REPORT)),
        MEDIUM("medium", new Size(640, 480)),
        HIGH("high", new Size(1024, CameraPositionConfigMaxFrameSize.DEFAULT));

        public final String name;
        public final Size standardSize;

        public static ResolutionLevel getResolutionLevelByName(String str, ResolutionLevel resolutionLevel) {
            for (ResolutionLevel resolutionLevel2 : values()) {
                if (resolutionLevel2.name.equals(str)) {
                    return resolutionLevel2;
                }
            }
            return resolutionLevel;
        }

        ResolutionLevel(String str, Size size) {
            this.name = str;
            this.standardSize = size;
        }
    }

    public final void LJ(float f, C495940JQf c495940JQf) throws JSONException {
        this.h = f;
        if (this.i.isAvailable()) {
            LIZJ();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("zoom", Float.valueOf(f));
            C496020JQn c496020JQnLIZLLL = C496020JQn.LIZLLL("setCameraZoom");
            c496020JQnLIZLLL.LIZLLL = jSONObject;
            c495940JQf.invokeHandler(c496020JQnLIZLLL.LIZ().a);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.cam1.cam6", "secamzo", "org/json/JSONException", ProfileManager.VERSION);
            c495940JQf.invokeHandler(C496040JQp.LIZIZ("setCameraZoom", e));
        }
    }

    public final boolean LJFF(C1782570wNY c1782570wNY, boolean z) {
        int iLIZIZ;
        int iLIZIZ2;
        int iLIZIZ3;
        int iLIZIZ4;
        boolean z2;
        CameraDevice cameraDevice;
        if (c1782570wNY.LIZIZ || z) {
            this.e = c1782570wNY.LIZ;
        }
        C1CB3 c1cb3 = (C1CB3) getLayoutParams();
        if (c1782570wNY.LJFF) {
            getContext();
            iLIZIZ = (int) (C496360JRv.LIZIZ(c1782570wNY.LJ) - this.d.getWebScrollX());
        } else {
            iLIZIZ = c1cb3.LIZ;
        }
        if (c1782570wNY.LIZLLL) {
            getContext();
            iLIZIZ2 = (int) (C496360JRv.LIZIZ(c1782570wNY.LIZJ) - this.d.getWebScrollY());
        } else {
            iLIZIZ2 = c1cb3.LIZIZ;
        }
        if (c1782570wNY.LJII) {
            getContext();
            iLIZIZ3 = (int) C496360JRv.LIZIZ((float) c1782570wNY.LJI);
        } else {
            iLIZIZ3 = ((ViewGroup.LayoutParams) c1cb3).width;
        }
        if (c1782570wNY.LJIIIZ) {
            getContext();
            iLIZIZ4 = (int) C496360JRv.LIZIZ((float) c1782570wNY.LJIIIIZZ);
        } else {
            iLIZIZ4 = ((ViewGroup.LayoutParams) c1cb3).height;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new C1CB3(iLIZIZ3, iLIZIZ4, iLIZIZ, iLIZIZ2));
        boolean z3 = true;
        if (!c1782570wNY.LJIILIIL && !z) {
            z2 = false;
        } else {
            boolean zEquals = DevicePosition.FRONT.name.equals(c1782570wNY.LJIIL.name);
            if (zEquals != this.s) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.s = zEquals ? 1 : 0;
            if (z2 || z) {
                this.f8297t = this.r.getCameraCharacteristics(String.valueOf(this.s));
            }
        }
        if (c1782570wNY.LJIIJJI || z) {
            CameraCharacteristics cameraCharacteristics = this.f8297t;
            ResolutionLevel resolutionLevel = c1782570wNY.LJIIJ;
            StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
            if (streamConfigurationMap != null) {
                HashSet hashSet = new HashSet(Arrays.asList(streamConfigurationMap.getOutputSizes(SurfaceTexture.class)));
                int size = hashSet.size();
                Size[] sizeArr = new Size[size];
                hashSet.toArray(sizeArr);
                if (size >= 1) {
                    Arrays.sort(sizeArr, new AComparatorS79S0000000_26(0));
                    Size size2 = sizeArr[0];
                    int i = UserPublishActiveness.INVALID_VALUE;
                    int i2 = 0;
                    do {
                        Size size3 = sizeArr[i2];
                        int iAbs = Math.abs(size3.getWidth() - resolutionLevel.standardSize.getWidth()) + Math.abs(size3.getHeight() - resolutionLevel.standardSize.getHeight());
                        if (iAbs < i) {
                            i = iAbs;
                            size2 = size3;
                        }
                        i2++;
                    } while (i2 < size);
                    AppBrandLogger.d("tmg_Camera", "calculateResolutionSize result: ", size2, ", device support size(filtered): ", hashSet);
                    if (!z2 && size2.equals(this.f)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    this.f = size2;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("failed to find support sizes, filteredSupportingSizes has ");
                    sb.append(hashSet.size());
                    throw new RuntimeException(StringBuilderCache.release(sb));
                }
            } else {
                throw new RuntimeException("camera StreamConfigurationMap map is null");
            }
        }
        if (c1782570wNY.LJIIZILJ || z) {
            FrameSizeLevel frameSizeLevel = c1782570wNY.LJIILLIIL;
            Size size4 = this.f;
            Size size5 = new Size(frameSizeLevel.standardSize.getWidth(), (int) (frameSizeLevel.standardSize.getWidth() * ((size4.getWidth() * 1.0f) / size4.getHeight())));
            AppBrandLogger.d("tmg_Camera", "calculateFrameSize result: ", size5, ", frameSizeLevel: ", frameSizeLevel, ", curResolutionSize: ", size4);
            if (!z2 && size5.equals(this.g)) {
                z3 = false;
            }
            this.g = size5;
            z2 = z3;
        }
        if (c1782570wNY.LJIILL) {
            FlashMode flashMode = this.n;
            FlashMode flashMode2 = c1782570wNY.LJIILJJIL;
            if (flashMode != flashMode2) {
                this.n = flashMode2;
                CameraCaptureSession cameraCaptureSession = this.v;
                if (cameraCaptureSession != null && (cameraDevice = this.u) != null && this.w != null) {
                    try {
                        cameraCaptureSession.setRepeatingRequest(LIZ(cameraDevice), null, this.w);
                        return z2;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.cam1.cam6", "trres6rep24re", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        }
        return z2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0wNZ] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wNU] */
    public Camera(C1782560wNX c1782560wNX, C1CCA c1cca, int i) {
        super(c1cca.getContext());
        this.q = false;
        this.s = 0;
        this.y = new C1782500wNR(this);
        this.z = new TextureView.SurfaceTextureListener() { // from class: X.0wNZ
            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                return false;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
                Camera camera = this.a;
                camera.l = i2;
                camera.f8296m = i3;
                camera.j = surfaceTexture;
                camera.LIZJ();
            }
        };
        this.A = new ImageReader.OnImageAvailableListener() { // from class: X.0wNU
            public byte[] a;
            public byte[] b;
            public byte[] c;
            public byte[] d;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v23, types: [X.0JPl] */
            @Override // android.media.ImageReader.OnImageAvailableListener
            public final void onImageAvailable(ImageReader imageReader) {
                Image imageAcquireLatestImage;
                int i2;
                int i3;
                int i4;
                int i5;
                int i6;
                try {
                    imageAcquireLatestImage = imageReader.acquireLatestImage();
                    try {
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.cam1.Camera$3", "oimava", "java/lang/Exception", ProfileManager.VERSION);
                        AppBrandLogger.e("tmg_Camera", e);
                        if (imageAcquireLatestImage == null) {
                            return;
                        }
                        imageAcquireLatestImage.close();
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    imageAcquireLatestImage = null;
                }
                if (this.e.q && Camera.D < 1) {
                    if (imageAcquireLatestImage == null) {
                        return;
                    }
                    int width = this.e.f.getWidth();
                    int height = this.e.f.getHeight();
                    byte[] bArrLIZ = C1766390vxS.LIZ(imageAcquireLatestImage);
                    if (this.e.s == 0) {
                        i2 = 90;
                    } else {
                        i2 = 270;
                    }
                    int i7 = ((width * height) * 3) / 2;
                    byte[] bArr = this.a;
                    if (bArr == null || bArr.length != i7) {
                        bArr = new byte[i7];
                    }
                    this.a = bArr;
                    YuvUtil.yuvRotateI420(bArrLIZ, width, height, bArr, i2);
                    byte[] bArr2 = this.a;
                    Size size = this.e.g;
                    if (size != null) {
                        int width2 = size.getWidth();
                        int height2 = this.e.g.getHeight();
                        float f = width;
                        float f2 = width2;
                        float f3 = height2;
                        if ((height * 1.0f) / f < (f2 * 1.0f) / f3) {
                            i5 = (height2 * height) / width2;
                            i6 = (width - i5) / 2;
                            i3 = height;
                            i4 = 0;
                        } else {
                            i3 = (int) (f2 * ((f * 1.0f) / f3));
                            i4 = (height - i3) / 2;
                            i5 = width;
                            i6 = 0;
                        }
                        int i8 = ((i3 * i5) * 3) / 2;
                        byte[] bArr3 = this.b;
                        if (bArr3 == null || bArr3.length != i8) {
                            bArr3 = new byte[i8];
                        }
                        this.b = bArr3;
                        YuvUtil.yuvCropI420(bArr2, height, width, bArr3, i3, i5, i4 - (i4 % 2), i6 - (i6 % 2));
                        int i9 = ((width2 * height2) * 3) / 2;
                        byte[] bArr4 = this.c;
                        if (bArr4 == null || bArr4.length != i9) {
                            bArr4 = new byte[i9];
                        }
                        this.c = bArr4;
                        YuvUtil.yuvScaleI420(this.b, i3, i5, bArr4, width2, height2, 0);
                        bArr2 = this.c;
                        height = width2;
                        width = height2;
                    }
                    if (this.e.s == 1) {
                        int i10 = ((height * width) * 3) / 2;
                        byte[] bArr5 = this.d;
                        if (bArr5 == null || bArr5.length != i10) {
                            bArr5 = new byte[i10];
                        }
                        this.d = bArr5;
                        YuvUtil.yuvMirrorI420(bArr2, height, width, bArr5);
                        bArr2 = this.d;
                    }
                    byte[] bArr6 = new byte[height * width * 4];
                    YuvUtil.yuvI420ToRGBAIPhone(bArr2, height, width, 0, bArr6);
                    LIZ(new JSONObject().putOpt("width", Integer.valueOf(height)).putOpt("height", Integer.valueOf(width)).putOpt("data", bArr6), new InterfaceC495770JPo() { // from class: X.0JPl
                    });
                    Camera.D++;
                    imageAcquireLatestImage.close();
                    return;
                }
                if (imageAcquireLatestImage != null) {
                    imageAcquireLatestImage.close();
                }
            }
        };
        this.B = new RunnableC1782550wNW(this);
        this.c = c1782560wNX;
        this.a = c1782560wNX.getComponentId();
        this.d = c1cca;
        this.b = i;
        this.r = (CameraManager) c1cca.getContext().getSystemService("camera");
    }
}
