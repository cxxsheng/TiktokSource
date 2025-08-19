package com.tt.miniapp.component.nativeview.canvas;

import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.util.Size;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaCameraService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sonic.camera.SonicCameraConfig;
import com.bytedance.sonic.camera.SonicCameraService;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.page.AppbrandSinglePage;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SonicCameraImpl implements SonicCameraService.SonicCamera, AbsCameraInPage {
    public static final Companion Companion = new Companion();
    public BdpAppContext appContext;
    public Camera camera;
    public int cameraId;
    public Size currentPreviewSize;
    public boolean isPreviewing;
    public Integer pageId;
    public WeakReference<SurfaceTexture> refSurfaceTexture;
    public boolean shouldResumeCameraWhenPageResume;

    public static final class Companion {
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    @Override // com.tt.miniapp.component.nativeview.canvas.AbsCameraInPage
    public Integer pageID() {
        return this.pageId;
    }

    @Override // com.bytedance.sonic.camera.SonicCameraService.SonicCamera
    public void focus() {
        Camera camera;
        if (this.isPreviewing && (camera = this.camera) != null) {
            camera.autoFocus(null);
        }
    }

    @Override // com.bytedance.sonic.camera.SonicCameraService.SonicCamera
    public int getHeight() {
        Size size = this.currentPreviewSize;
        if (size != null) {
            return size.getHeight();
        }
        return 0;
    }

    @Override // com.bytedance.sonic.camera.SonicCameraService.SonicCamera
    public int getWidth() {
        Size size = this.currentPreviewSize;
        if (size != null) {
            return size.getWidth();
        }
        return 0;
    }

    @Override // com.bytedance.sonic.camera.SonicCameraService.SonicCamera
    public void pause() {
        if (!this.isPreviewing) {
            return;
        }
        stopCameraInner();
        this.shouldResumeCameraWhenPageResume = false;
    }

    @Override // com.bytedance.sonic.camera.SonicCameraService.SonicCamera
    public void release() {
        CanvasRendererService canvasRendererService;
        AbsCanvasRenderer canvasRender;
        pause();
        BdpAppContext bdpAppContext = this.appContext;
        if (bdpAppContext != null && (canvasRendererService = (CanvasRendererService) bdpAppContext.getService(CanvasRendererService.class)) != null && (canvasRender = canvasRendererService.getCanvasRender(null)) != null) {
            canvasRender.removeCamera(this);
        }
        this.appContext = null;
        this.refSurfaceTexture = null;
    }

    private final void stopCameraInner() {
        Camera camera = this.camera;
        if (camera != null) {
            Intrinsics.checkNotNull(camera);
            camera.stopPreview();
            this.isPreviewing = false;
            Camera camera2 = this.camera;
            Intrinsics.checkNotNull(camera2);
            camera2.lock();
            BdpBpeaCameraService bdpBpeaCameraService = (BdpBpeaCameraService) BdpManager.getInst().getService(BdpBpeaCameraService.class);
            Camera camera3 = this.camera;
            Intrinsics.checkNotNull(camera3);
            bdpBpeaCameraService.releaseCamera(camera3, "bpea-miniapp_sonic_camera_open");
            this.camera = null;
        }
    }

    private final boolean isCameraMaybeInUse() {
        CanvasRendererService canvasRendererService;
        AbsCanvasRenderer canvasRender;
        ArrayList<AbsCameraInPage> allCamera;
        NativeComponentService nativeComponentService;
        if (this.pageId == null) {
            DebugUtil.logOrThrow("SonicCameraImpl", "Not set page id before check camera in use.");
        }
        BdpAppContext bdpAppContext = this.appContext;
        if (bdpAppContext != null && (nativeComponentService = (NativeComponentService) bdpAppContext.getService(NativeComponentService.class)) != null) {
            Integer num = this.pageId;
            Intrinsics.checkNotNull(num);
            if (nativeComponentService.getComponentsByName(num.intValue(), "camera") != null && (!r0.isEmpty())) {
                return true;
            }
        }
        BdpAppContext bdpAppContext2 = this.appContext;
        if (bdpAppContext2 != null && (canvasRendererService = (CanvasRendererService) bdpAppContext2.getService(CanvasRendererService.class)) != null && (canvasRender = canvasRendererService.getCanvasRender(null)) != null && (allCamera = canvasRender.getAllCamera()) != null) {
            Iterator<AbsCameraInPage> it = allCamera.iterator();
            while (it.hasNext()) {
                AbsCameraInPage next = it.next();
                if (!Intrinsics.areEqual(next, this) && Intrinsics.areEqual(this.pageId, next.pageID())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void setAppContext(BdpAppContext bdpAppContext) {
        this.appContext = bdpAppContext;
    }

    @Override // com.bytedance.sonic.camera.SonicCameraService.SonicCamera
    public void resume(SurfaceTexture surfaceTexture) throws InterruptedException, IOException {
        WeakReference<SurfaceTexture> weakReference;
        Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
        if (this.isPreviewing) {
            return;
        }
        if (this.camera == null) {
            openCameraInner(this.cameraId);
        }
        if (this.camera != null && (weakReference = this.refSurfaceTexture) != null) {
            Intrinsics.checkNotNull(weakReference);
            if (weakReference.get() != null) {
                play(surfaceTexture);
            }
        }
    }

    private final void openCameraInner(int i) throws InterruptedException {
        if (isCameraMaybeInUse()) {
            this.camera = null;
            return;
        }
        this.camera = null;
        int i2 = 0;
        do {
            try {
                this.camera = ((BdpBpeaCameraService) BdpManager.getInst().getService(BdpBpeaCameraService.class)).openCamera(i, "bpea-miniapp_sonic_camera_open");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.can1.son", "opcaminn", "java/lang/Exception", ProfileManager.VERSION);
            }
            try {
                Thread.sleep(i2 * 100);
            } catch (InterruptedException e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.com3.na.can1.son", "opcaminn", "java/lang/InterruptedException", ProfileManager.VERSION);
            }
            i2++;
        } while (i2 < 3);
    }

    @Override // com.bytedance.sonic.camera.SonicCameraService.SonicCamera
    public void play(SurfaceTexture surfaceTexture) throws IOException {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
        Camera camera = this.camera;
        if (camera != null) {
            Camera.Parameters parameters = camera.getParameters();
            Size size = this.currentPreviewSize;
            Intrinsics.checkNotNull(size);
            int height = size.getHeight();
            Size size2 = this.currentPreviewSize;
            Intrinsics.checkNotNull(size2);
            parameters.setPreviewSize(height, size2.getWidth());
            parameters.setPreviewFormat(17);
            if (parameters.getSupportedFocusModes().contains("continuous-video")) {
                parameters.setFocusMode("continuous-video");
            }
            camera.setParameters(parameters);
            camera.setPreviewTexture(surfaceTexture);
            camera.startPreview();
            this.refSurfaceTexture = new WeakReference<>(surfaceTexture);
            this.isPreviewing = true;
        }
    }

    public SonicCameraImpl(BdpAppContext bdpAppContext, SonicCameraConfig cameraConfig) throws InterruptedException {
        Unit unit;
        CanvasRendererService canvasRendererService;
        AbsCanvasRenderer canvasRender;
        AppbrandSinglePage page;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(cameraConfig, "cameraConfig");
        this.appContext = bdpAppContext;
        this.cameraId = -1;
        Intrinsics.checkNotNull(bdpAppContext);
        if (((AuthorizationService) bdpAppContext.getService(AuthorizationService.class)).getAuthorizeManager().isGranted(MiniAppPermissions.CAMERA)) {
            BdpAppContext bdpAppContext2 = this.appContext;
            Intrinsics.checkNotNull(bdpAppContext2);
            WebViewManager.IRender render = ((WebViewManager) bdpAppContext2.getService(WebViewManager.class)).getRender(cameraConfig.LIZLLL);
            if (render != null && (page = render.getPage()) != null && (lifecycle = page.getLifecycle()) != null) {
                lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: com.tt.miniapp.component.nativeview.canvas.SonicCameraImpl.1
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws InterruptedException, IOException {
                        if (event == Lifecycle.Event.ON_PAUSE) {
                            onPause();
                        } else if (event == Lifecycle.Event.ON_RESUME) {
                            onResume();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
                    public final void onPause() {
                        SonicCameraImpl.this.pause();
                        SonicCameraImpl.this.shouldResumeCameraWhenPageResume = true;
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                    public final void onResume() throws InterruptedException, IOException {
                        SurfaceTexture surfaceTexture;
                        SonicCameraImpl sonicCameraImpl = SonicCameraImpl.this;
                        if (sonicCameraImpl.shouldResumeCameraWhenPageResume) {
                            WeakReference<SurfaceTexture> weakReference = sonicCameraImpl.refSurfaceTexture;
                            if (weakReference != null && (surfaceTexture = weakReference.get()) != null) {
                                SonicCameraImpl.this.resume(surfaceTexture);
                            }
                            SonicCameraImpl.this.shouldResumeCameraWhenPageResume = false;
                        }
                    }
                });
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            int i = 0;
            if (unit == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Can't find page or page lifecycle, webView id: ");
                sb.append(cameraConfig.LIZLLL);
                DebugUtil.logOrThrow("SonicCameraImpl", StringBuilderCache.release(sb));
            }
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            boolean zAreEqual = Intrinsics.areEqual(cameraConfig.getDevicePosition(), "back");
            boolean exact = cameraConfig.getExact();
            int numberOfCameras = Camera.getNumberOfCameras();
            int i2 = -1;
            int i3 = -1;
            for (int i4 = 0; i4 < numberOfCameras; i4++) {
                Camera.getCameraInfo(i4, cameraInfo);
                int i5 = cameraInfo.facing;
                if (i5 == 0) {
                    if (i2 == -1) {
                        i2 = i4;
                    }
                } else if (i5 == 1 && i3 == -1) {
                    i3 = i4;
                }
                if (i2 != -1 && i3 != -1) {
                    break;
                }
            }
            if (i2 != i3) {
                if (zAreEqual) {
                    if (i2 != -1) {
                        this.cameraId = i2;
                    } else if (!exact) {
                        this.cameraId = i3;
                    }
                } else if (i3 != -1) {
                    this.cameraId = i3;
                } else if (!exact) {
                    this.cameraId = i2;
                }
                this.pageId = Integer.valueOf(cameraConfig.LIZLLL);
                openCameraInner(this.cameraId);
                Camera camera = this.camera;
                if (camera != null) {
                    int i6 = 0;
                    for (Camera.Size size : camera.getParameters().getSupportedPreviewSizes()) {
                        int i7 = size.height;
                        if (i7 <= 720 && i7 > i) {
                            i6 = size.width;
                            i = i7;
                        }
                    }
                    this.currentPreviewSize = new Size(i, i6);
                    BdpAppContext bdpAppContext3 = this.appContext;
                    if (bdpAppContext3 != null && (canvasRendererService = (CanvasRendererService) bdpAppContext3.getService(CanvasRendererService.class)) != null && (canvasRender = canvasRendererService.getCanvasRender(null)) != null) {
                        canvasRender.addCamera(this);
                        return;
                    }
                    return;
                }
                throw new IllegalStateException("camera already exist");
            }
            throw new IllegalStateException("no camera with specified config");
        }
        throw new IllegalStateException("no authorization");
    }
}
