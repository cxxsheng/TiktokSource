package com.google.ar.core;

import X.C1777960wG7;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.view.Surface;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.ar.core.SharedCamera;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes30.dex */
public class SharedCamera {
    public final Session session;
    public Handler sharedCameraHandler;
    public final C1777960wG7 sharedCameraInfo = new C1777960wG7();
    public boolean cameraSharedWithAr = false;

    public static final /* synthetic */ void lambda$setDummyOnImageAvailableListener$0$SharedCamera(ImageReader imageReader) {
        Image imageAcquireLatestImage = imageReader.acquireLatestImage();
        if (imageAcquireLatestImage != null) {
            imageAcquireLatestImage.close();
        }
    }

    private native void nativeSharedCameraCaptureSessionActive(long j, CameraCaptureSession cameraCaptureSession);

    private native void nativeSharedCameraCaptureSessionClosed(long j, CameraCaptureSession cameraCaptureSession);

    private native void nativeSharedCameraCaptureSessionConfigureFailed(long j, CameraCaptureSession cameraCaptureSession);

    private native void nativeSharedCameraCaptureSessionConfigured(long j, CameraCaptureSession cameraCaptureSession);

    private native void nativeSharedCameraCaptureSessionReady(long j, CameraCaptureSession cameraCaptureSession);

    private native ImageReader nativeSharedCameraGetImageReader(long j, CameraDevice cameraDevice);

    private native ImageReader nativeSharedCameraGetImageReaderMotionTracking(long j, CameraDevice cameraDevice);

    private native Surface nativeSharedCameraGetSurface(long j, CameraDevice cameraDevice);

    private native SurfaceTexture nativeSharedCameraGetSurfaceTexture(long j, CameraDevice cameraDevice);

    private native void nativeSharedCameraOnClosed(long j, CameraDevice cameraDevice);

    private native void nativeSharedCameraOnDisconnected(long j, CameraDevice cameraDevice);

    private native void nativeSharedCameraOnOpened(long j, CameraDevice cameraDevice);

    private native void nativeSharedCameraSetAppSurfaces(long j, String str, List<Surface> list);

    private native void nativeSharedCameraSetCaptureCallback(long j, CameraCaptureSession.CaptureCallback captureCallback, Handler handler);

    public SurfaceTexture getSurfaceTexture() {
        return this.sharedCameraInfo.LIZJ;
    }

    private ImageReader getCpuImageReader() {
        return nativeSharedCameraGetImageReader(this.session.nativeWrapperHandle, this.sharedCameraInfo.LIZ);
    }

    private ImageReader getCpuImageReaderMotionTracking() {
        return nativeSharedCameraGetImageReaderMotionTracking(this.session.nativeWrapperHandle, this.sharedCameraInfo.LIZ);
    }

    public Surface getGpuSurface() {
        return nativeSharedCameraGetSurface(this.session.nativeWrapperHandle, this.sharedCameraInfo.LIZ);
    }

    public SurfaceTexture getGpuSurfaceTexture() {
        return nativeSharedCameraGetSurfaceTexture(this.session.nativeWrapperHandle, this.sharedCameraInfo.LIZ);
    }

    public void pause() {
        if (this.sharedCameraInfo.LIZ != null) {
            setDummyListenerToAvoidImageBufferStarvation();
        }
    }

    public void setDummyListenerToAvoidImageBufferStarvation() {
        setDummyOnImageAvailableListener(getCpuImageReader());
        setDummyOnImageAvailableListener(getCpuImageReaderMotionTracking());
    }

    public void close() {
        QmiHandler.removeCallbacksAndMessages2(this.sharedCameraHandler, null);
        ThreadMethodProxy.quit(this.sharedCameraHandler.getLooper());
        this.sharedCameraHandler = null;
    }

    public List<Surface> getArCoreSurfaces() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.sharedCameraInfo.LIZLLL);
        ImageReader cpuImageReaderMotionTracking = getCpuImageReaderMotionTracking();
        if (cpuImageReaderMotionTracking != null) {
            arrayList.add(cpuImageReaderMotionTracking.getSurface());
        }
        arrayList.add(getCpuImageReader().getSurface());
        return arrayList;
    }

    public void onCaptureSessionActive(CameraCaptureSession cameraCaptureSession) {
        nativeSharedCameraCaptureSessionActive(this.session.nativeWrapperHandle, cameraCaptureSession);
    }

    public void onCaptureSessionClosed(CameraCaptureSession cameraCaptureSession) {
        nativeSharedCameraCaptureSessionClosed(this.session.nativeWrapperHandle, cameraCaptureSession);
    }

    public void onCaptureSessionConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        nativeSharedCameraCaptureSessionConfigureFailed(this.session.nativeWrapperHandle, cameraCaptureSession);
    }

    public void onCaptureSessionConfigured(CameraCaptureSession cameraCaptureSession) {
        nativeSharedCameraCaptureSessionConfigured(this.session.nativeWrapperHandle, cameraCaptureSession);
    }

    public void onCaptureSessionReady(CameraCaptureSession cameraCaptureSession) {
        nativeSharedCameraCaptureSessionReady(this.session.nativeWrapperHandle, cameraCaptureSession);
    }

    private void setDummyOnImageAvailableListener(ImageReader imageReader) {
        if (imageReader != null) {
            imageReader.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: X.0wGA
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader2) {
                    SharedCamera.lambda$setDummyOnImageAvailableListener$0$SharedCamera(imageReader2);
                }
            }, this.sharedCameraHandler);
        }
    }

    public void onDeviceClosed(CameraDevice cameraDevice) {
        nativeSharedCameraOnClosed(this.session.nativeWrapperHandle, cameraDevice);
        this.cameraSharedWithAr = false;
    }

    public void onDeviceDisconnected(CameraDevice cameraDevice) {
        nativeSharedCameraOnDisconnected(this.session.nativeWrapperHandle, cameraDevice);
        this.cameraSharedWithAr = false;
        this.sharedCameraInfo.LIZ = null;
    }

    public void onDeviceOpened(CameraDevice cameraDevice) {
        this.sharedCameraInfo.LIZ = cameraDevice;
        this.cameraSharedWithAr = true;
        nativeSharedCameraOnOpened(this.session.nativeWrapperHandle, cameraDevice);
    }

    public SharedCamera(Session session) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("SharedCameraHandlerThread");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName1(transmitHandler, "SharedCamera_<init>");
        this.sharedCameraHandler = transmitHandler;
        this.session = session;
    }

    public CameraDevice.StateCallback createARDeviceStateCallback(final CameraDevice.StateCallback stateCallback, final Handler handler) {
        return new CameraDevice.StateCallback() { // from class: X.0wG5
            public static final /* synthetic */ int LIZLLL = 0;
            public AsyncContext _async_context;

            @Override // android.hardware.camera2.CameraDevice.StateCallback
            public final void onOpened(CameraDevice cameraDevice) {
                Object[] objArr = {cameraDevice};
                if (!(HeliosOptimize.shouldSkip(100200, this, objArr) | HeliosOptimize.shouldSkip(100200, this))) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/camera2/CameraDevice;)V");
                    extraInfo.setHashTokenValue(612173973);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(100200, "com/google/ar/core/al", "onOpened", this, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(cameraDevice);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.hardware.camera2.CameraDevice.StateCallback
            public final void onClosed(CameraDevice cameraDevice) {
                handler.post(new RunnableC1777930wG4(stateCallback, cameraDevice, 0));
                this.LIZJ.onDeviceClosed(cameraDevice);
            }

            @Override // android.hardware.camera2.CameraDevice.StateCallback
            public final void onDisconnected(CameraDevice cameraDevice) {
                handler.post(new RunnableC1777930wG4(stateCallback, cameraDevice, (Object) null));
                this.LIZJ.onDeviceDisconnected(cameraDevice);
            }

            public final void LIZ(CameraDevice cameraDevice) {
                this.LIZJ.sharedCameraInfo.LIZ = cameraDevice;
                handler.post(new RunnableC1777930wG4(stateCallback, cameraDevice));
                this.LIZJ.onDeviceOpened(cameraDevice);
                SharedCamera sharedCamera = this.LIZJ;
                sharedCamera.sharedCameraInfo.LIZJ = sharedCamera.getGpuSurfaceTexture();
                SharedCamera sharedCamera2 = this.LIZJ;
                sharedCamera2.sharedCameraInfo.LIZLLL = sharedCamera2.getGpuSurface();
            }

            @Override // android.hardware.camera2.CameraDevice.StateCallback
            public final void onError(final CameraDevice cameraDevice, final int i) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    Handler handler2 = handler;
                    final CameraDevice.StateCallback stateCallback2 = stateCallback;
                    handler2.post(new Runnable(stateCallback2, cameraDevice, i) { // from class: X.0wG9
                        public CallbackRunnable _d_p;
                        public final CameraDevice.StateCallback a;
                        public final CameraDevice b;
                        public final int c;

                        {
                            this.a = stateCallback2;
                            this.b = cameraDevice;
                            this.c = i;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.onError(this.b, this.c);
                        }
                    });
                    this.LIZJ.close();
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        };
    }

    public CameraCaptureSession.StateCallback createARSessionStateCallback(final CameraCaptureSession.StateCallback stateCallback, final Handler handler) {
        return new CameraCaptureSession.StateCallback() { // from class: X.0wG6
            public static final /* synthetic */ int LIZLLL = 0;

            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
            public final void onActive(CameraCaptureSession cameraCaptureSession) {
                handler.post(new RunnableC1777970wG8(stateCallback, cameraCaptureSession, (C1778000wGB) null));
                this.LIZJ.onCaptureSessionActive(cameraCaptureSession);
            }

            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
            public final void onClosed(CameraCaptureSession cameraCaptureSession) {
                handler.post(new RunnableC1777970wG8(stateCallback, cameraCaptureSession, 0));
                this.LIZJ.onCaptureSessionClosed(cameraCaptureSession);
            }

            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
            public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
                handler.post(new RunnableC1777970wG8(stateCallback, cameraCaptureSession, (Object) null));
                this.LIZJ.onCaptureSessionConfigureFailed(cameraCaptureSession);
            }

            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
            public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
                handler.post(new RunnableC1777970wG8(stateCallback, cameraCaptureSession));
                this.LIZJ.onCaptureSessionConfigured(cameraCaptureSession);
                SharedCamera sharedCamera = this.LIZJ;
                if (sharedCamera.sharedCameraInfo.LIZ != null) {
                    sharedCamera.setDummyListenerToAvoidImageBufferStarvation();
                }
            }

            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
            public final void onReady(CameraCaptureSession cameraCaptureSession) {
                handler.post(new RunnableC1777970wG8(stateCallback, cameraCaptureSession, (C1778010wGC) null));
                this.LIZJ.onCaptureSessionReady(cameraCaptureSession);
            }
        };
    }

    public void setCaptureCallback(CameraCaptureSession.CaptureCallback captureCallback, Handler handler) {
        nativeSharedCameraSetCaptureCallback(this.session.nativeWrapperHandle, captureCallback, handler);
    }

    public void setAppSurfaces(String str, List<Surface> list) {
        ((HashMap) this.sharedCameraInfo.LIZIZ).put(str, list);
        nativeSharedCameraSetAppSurfaces(this.session.nativeWrapperHandle, str, list);
    }
}
