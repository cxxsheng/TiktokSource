package com.tt.miniapp.component.nativeview.camera;

import X.C0XNL;
import X.C1CCK;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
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
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Range;
import android.util.Size;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebComponentPluginManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.CallbackDataHelper;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.json.JsonFieldConstraintException;
import com.bytedance.bdp.appbase.service.protocol.media.entity.AudioRecorderConfig;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaCameraService;
import com.bytedance.bdp.serviceapi.hostimpl.video.BdpPicScanner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.libyuv.util.YuvUtil;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.tt.frontendapiinterface.ApiCallResult;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.audio.RecordError;
import com.tt.miniapp.audio.RecordFormat;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.audio.base.AudioData;
import com.tt.miniapp.audio.base.AudioDataContainer;
import com.tt.miniapp.audio.base.IRecorderListener;
import com.tt.miniapp.audio.codec.AudioRecorder;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.component.nativeview.api.ComponentPositionEntity;
import com.tt.miniapp.component.nativeview.api.ComponentPositionEntityBuilder;
import com.tt.miniapp.component.nativeview.api.CoverCommonParam;
import com.tt.miniapp.component.nativeview.api.CoverCommonParamBuilder;
import com.tt.miniapp.component.nativeview.camera.CameraToMpeg;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import com.tt.miniapphost.monitor.AppBrandMonitor;
import com.tt.miniapphost.util.JsonBuilder;
import com.tt.option.ext.WebEventCallback;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public class Camera extends FrameLayout {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public static WebEventCallback mTakePhotoCallback;
    public final AudioDataContainer audioDataReceiver;
    public long audioRecordStartTime;
    public AudioRecorder audioRecorder;
    public final Runnable autoStopRecordRunnable;
    public CameraMode cameraMode;
    public CameraToMpeg cameraToMpeg;
    public final boolean enableFixSetZoom;
    public final boolean enableFixTakePhoto;
    public int expectedVideoHeight;
    public int expectedVideoWidth;
    public boolean hasSurfaceModeOpenCamera;
    public boolean isEmbedMode;
    public volatile boolean isFirstAudioData;
    public volatile boolean isFirstVideoFrame;
    public boolean isRecording;
    public long lastScanTimeStamp;
    public Handler mBackgroundHandler;
    public HandlerThread mBackgroundThread;
    public CameraDevice mCameraDevice;
    public final CameraDevice.StateCallback mCameraDeviceStateCallback;
    public int mCameraId;
    public final CameraManager mCameraManager;
    public float mCameraZoom;
    public CameraCaptureSession mCaptureSession;
    public final CameraComponent mComponent;
    public CameraCharacteristics mCurrentCameraCharacteristics;
    public String mData;
    public String mEmbedId;
    public FlashMode mFlashMode;
    public Size mFrameSize;
    public Handler mImageHandler;
    public HandlerThread mImageThread;
    public volatile boolean mOnCameraFrameSwitch;
    public final Runnable mOpenCameraUiThreadRunnable;
    public final AbsoluteLayout mParent;
    public int mPreviewHeight;
    public Surface mPreviewSurface;
    public SurfaceTexture mPreviewSurfaceTexture;
    public TextureView mPreviewTextureView;
    public int mPreviewWidth;
    public Handler mRecordHandler;
    public ImageReader mRecordImageReader;
    public Surface mRecordImageReaderSurface;
    public int mRecordOriginalCameraId;
    public HandlerThread mRecordThread;
    public Size mResolutionSize;
    public final TextureView.SurfaceTextureListener mSurfaceTextureListener;
    public volatile boolean mTakePhotoSwitch;
    public final int mViewId;
    public final int mWebViewId;
    public boolean needRestartCamera;
    public volatile BdpPicScanner picScanner;
    public boolean takePhotoNeedFix;
    public final File tempPath;
    public Bitmap tempPreviewPicture;
    public int timeoutCallbackId;
    public File videoFile;
    public long videoRecordStartTime;
    public static int mReopenCount = 0;
    public static int currentFrameBufferCount = 0;
    public static Quality mPhotoQuality = Quality.NORMAL;

    public enum CameraMode {
        NORMAL,
        SCAN_CODE
    }

    public enum CameraRecordError {
        START_WHEN_RECORDING,
        STOP_WHEN_NOT_RECORDING,
        NOT_ALLOW_IN_SCAN
    }

    public static class SetUpModelResult {
    }

    public boolean com_tt_miniapp_component_nativeview_camera_Camera__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public boolean onBackPressed() {
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_component_nativeview_camera_Camera_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void releaseSurfaceTexture() {
        Surface surface = this.mPreviewSurface;
        if (surface != null) {
            surface.release();
        }
    }

    private int getCameraDegree() {
        if (this.mCameraId == 0) {
            return 90;
        }
        return 270;
    }

    private void releaseImageReader() {
        Handler handler = this.mBackgroundHandler;
        if (handler != null) {
            AsyncStackHandler.postAtFrontOfQueue(handler, new Runnable() { // from class: com.tt.miniapp.component.nativeview.camera.Camera.13
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    Camera.this.releaseImageReaderSync();
                }
            });
        }
    }

    public float getMaxZoom() {
        Float maxZoom = CameraUtil.getMaxZoom(this.mCurrentCameraCharacteristics);
        if (maxZoom == null) {
            return 1.0f;
        }
        return maxZoom.floatValue();
    }

    public void openCamera() {
        BdpPool.cancelRunnable(this.mOpenCameraUiThreadRunnable);
        BdpPool.runOnMain(this.mOpenCameraUiThreadRunnable);
    }

    public boolean shouldDealFrameImage() {
        if (this.mOnCameraFrameSwitch && currentFrameBufferCount < 1) {
            return true;
        }
        return false;
    }

    private boolean isFixSetZoomEnabled() {
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_switch_fix_camera_zoom");
        if (settings == null) {
            return true;
        }
        return settings.optBoolean("enable_fix", true);
    }

    private void releaseWorkThread() {
        HandlerThread handlerThread = this.mBackgroundThread;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        HandlerThread handlerThread2 = this.mRecordThread;
        if (handlerThread2 != null) {
            handlerThread2.quitSafely();
        }
        HandlerThread handlerThread3 = this.mImageThread;
        if (handlerThread3 != null) {
            handlerThread3.quitSafely();
        }
    }

    private void tryResetRepeatingRequest() throws CameraAccessException {
        CameraDevice cameraDevice;
        CameraCaptureSession cameraCaptureSession = this.mCaptureSession;
        if (cameraCaptureSession != null && (cameraDevice = this.mCameraDevice) != null && this.mBackgroundHandler != null) {
            cameraCaptureSession.setRepeatingRequest(createPreviewCaptureRequest(cameraDevice), null, this.mBackgroundHandler);
        }
    }

    public void onDestroy() throws CameraAccessException {
        if (this.picScanner != null) {
            this.picScanner.release();
            this.picScanner = null;
        }
        stopRecord(null);
        releaseCamera();
        releaseSurfaceTexture();
        releaseImageReader();
        releaseWorkThread();
    }

    public void onViewResume() {
        TextureView textureView = this.mPreviewTextureView;
        if (textureView != null && textureView.isAvailable()) {
            TimonTransmit.android_view_View_post(this.mParent, new Runnable() { // from class: com.tt.miniapp.component.nativeview.camera.Camera.8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    Camera.this.openCamera();
                }
            });
        }
    }

    public void releaseCamera() throws CameraAccessException {
        Handler handler = this.mBackgroundHandler;
        if (handler != null) {
            AsyncStackHandler.postAtFrontOfQueue(handler, new Runnable() { // from class: com.tt.miniapp.component.nativeview.camera.Camera.14
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() throws CameraAccessException {
                    Camera.this.releaseCameraSync();
                }
            });
        } else {
            releaseCameraSync();
        }
    }

    public void releaseImageReaderSync() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("tma_Camera", "call releaseImageReaderSync");
        }
        ImageReader imageReader = this.mRecordImageReader;
        if (imageReader != null) {
            imageReader.close();
            this.mRecordImageReader = null;
        }
    }

    public void resetSurfaceTexture() {
        this.mPreviewSurfaceTexture.setDefaultBufferSize(this.mResolutionSize.getWidth(), this.mResolutionSize.getHeight());
        this.mPreviewSurface = new Surface(this.mPreviewSurfaceTexture);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Boolean shouldDealRecordImage() {
        /*
            r8 = this;
            com.tt.miniapp.component.nativeview.camera.Camera$CameraMode r1 = r8.cameraMode
            com.tt.miniapp.component.nativeview.camera.Camera$CameraMode r0 = com.tt.miniapp.component.nativeview.camera.Camera.CameraMode.SCAN_CODE
            r7 = 1
            if (r1 != r0) goto L2c
            com.bytedance.bdp.serviceapi.hostimpl.video.BdpPicScanner r0 = r8.picScanner
            if (r0 == 0) goto L2c
            long r5 = java.lang.System.currentTimeMillis()
            long r0 = r8.lastScanTimeStamp
            long r3 = r5 - r0
            r1 = 1000(0x3e8, double:4.94E-321)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L2c
            r8.lastScanTimeStamp = r5
            r1 = 1
        L1c:
            boolean r0 = r8.isRecording
            if (r0 != 0) goto L27
            boolean r0 = r8.mTakePhotoSwitch
            if (r0 != 0) goto L27
            if (r1 != 0) goto L27
            r7 = 0
        L27:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r7)
            return r0
        L2c:
            r1 = 0
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.component.nativeview.camera.Camera.shouldDealRecordImage():java.lang.Boolean");
    }

    private void initWorkThreadIfNeed() {
        if (this.mBackgroundThread == null || this.mBackgroundHandler == null) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("BDMACameraBackground");
            this.mBackgroundThread = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            BdpHandler bdpHandler = new BdpHandler(this.mBackgroundThread.getLooper());
            QmiHandler.setName2(bdpHandler, "Camera_initWorkThreadIfNeed_mBackgroundHandler");
            this.mBackgroundHandler = bdpHandler;
        }
        if (this.mRecordThread == null || this.mRecordHandler == null) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV22 = new PthreadHandlerThreadV2("BDMACameraRecord");
            this.mRecordThread = pthreadHandlerThreadV22;
            ThreadMethodProxy.start(pthreadHandlerThreadV22);
            BdpHandler bdpHandler2 = new BdpHandler(this.mRecordThread.getLooper());
            QmiHandler.setName2(bdpHandler2, "Camera_initWorkThreadIfNeed_mRecordHandler");
            this.mRecordHandler = bdpHandler2;
        }
        if (this.mImageThread == null || this.mImageHandler == null) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV23 = new PthreadHandlerThreadV2("BDMACameraImage");
            this.mImageThread = pthreadHandlerThreadV23;
            ThreadMethodProxy.start(pthreadHandlerThreadV23);
            BdpHandler bdpHandler3 = new BdpHandler(this.mImageThread.getLooper());
            QmiHandler.setName2(bdpHandler3, "Camera_initWorkThreadIfNeed_mImageHandler");
            this.mImageHandler = bdpHandler3;
        }
    }

    private boolean isFixTakePhotoEnabled() {
        String model = DevicesUtil.getModel();
        BdpLogger.i("tma_Camera", "model: ", model);
        Context context = getContext();
        Settings settings = Settings.BDP_SWITCH_FIX_CAMERA_TAKE_PHOTO;
        if (SettingsDAO.getListString(context, settings, Settings.BdpSwitchFixCameraTakePhoto.ENABLE_DEVICE_MODELS).contains(model)) {
            BdpLogger.i("tma_Camera", "hit enableModelList");
            return true;
        }
        if (SettingsDAO.getListString(getContext(), settings, Settings.BdpSwitchFixCameraTakePhoto.DISABLE_DEVICE_MODELS).contains(model)) {
            BdpLogger.i("tma_Camera", "hit disableModelList");
            return false;
        }
        if (SettingsDAO.getInt(getContext(), 0, settings, Settings.BdpSwitchFixCameraTakePhoto.ENABLE_FIX) != 1) {
            return false;
        }
        return true;
    }

    public void onViewPause() throws JSONException, CameraAccessException {
        Handler handler = this.mBackgroundHandler;
        if (handler != null) {
            AsyncStackHandler.postAtFrontOfQueue(handler, new Runnable() { // from class: com.tt.miniapp.component.nativeview.camera.Camera.9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    Camera.this.stopRecord(null);
                }
            });
        }
        releaseCamera();
        try {
            CameraComponent cameraComponent = this.mComponent;
            JSONObject jSONObjectPutOpt = new JSONObject().putOpt("data", this.mData);
            Object objValueOf = this.mEmbedId;
            if (objValueOf == null) {
                objValueOf = Integer.valueOf(this.mViewId);
            }
            cameraComponent.publishEventToJsc("onCameraStop", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPutOpt.putOpt("cameraId", objValueOf)));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.cam6", "ovpau", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("tma_Camera", e);
        }
    }

    public void releaseCameraSync() throws CameraAccessException {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("tma_Camera", "calling release camera");
        }
        try {
            currentFrameBufferCount = 0;
            CameraCaptureSession cameraCaptureSession = this.mCaptureSession;
            if (cameraCaptureSession != null) {
                cameraCaptureSession.stopRepeating();
                this.mCaptureSession.close();
                this.mCaptureSession = null;
            }
            if (this.mCameraDevice != null) {
                ((BdpBpeaCameraService) BdpManager.getInst().getService(BdpBpeaCameraService.class)).closeCamera2(this.mCameraDevice, "bpea-miniapp_camera_view_release");
                this.mCameraDevice = null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.cam6", "relcamsy", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("tma_Camera", e);
        }
    }

    public void resetPreviewImageReader() {
        ImageReader imageReaderNewInstance = ImageReader.newInstance(this.mResolutionSize.getWidth(), this.mResolutionSize.getHeight(), 35, 2);
        this.mRecordImageReader = imageReaderNewInstance;
        imageReaderNewInstance.setOnImageAvailableListener(new RecordImageAvailableListener(this.mCameraId), this.mRecordHandler);
        Surface surface = this.mRecordImageReader.getSurface();
        this.mRecordImageReaderSurface = surface;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("tma_Camera", "mRecordImageReaderSurface", Boolean.valueOf(surface.isValid()));
        }
    }

    public void setTextureViewCenterCropMatrix() {
        float f;
        float f2;
        int i;
        float f3 = this.mPreviewWidth;
        float f4 = this.mPreviewHeight;
        float f5 = (f3 * 1.0f) / f4;
        float height = this.mResolutionSize.getHeight();
        float width = this.mResolutionSize.getWidth();
        float f6 = (height * 1.0f) / width;
        this.expectedVideoWidth = (((int) height) >> 1) << 1;
        this.expectedVideoHeight = (((int) width) >> 1) << 1;
        if (f5 < f6) {
            this.expectedVideoWidth = (((int) (width * f5)) >> 1) << 1;
            f2 = ((f4 / width) * height) / f3;
            f = 1.0f;
        } else {
            this.expectedVideoHeight = (((int) (height / f5)) >> 1) << 1;
            f = ((f3 / height) * width) / f4;
            f2 = 1.0f;
        }
        Matrix matrix = new Matrix();
        matrix.setScale(f2, f, (int) (f3 / 2.0f), (int) (f4 / 2.0f));
        if (this.mCameraId == 1) {
            matrix.postScale(-1.0f, 1.0f);
            matrix.postTranslate(f3, 0.0f);
        }
        WebViewManager.IRender webViewRuntime = this.mComponent.getWebViewRuntime();
        if (this.isEmbedMode) {
            IBdpTTWebComponentPluginManager pluginManager = webViewRuntime.getWebView().getPluginManager();
            pluginManager.setTransformMatrix(this.mEmbedId, matrix);
            String str = this.mEmbedId;
            if (this.mCameraId == 0) {
                i = 1;
            } else {
                i = 3;
            }
            pluginManager.setSurfaceRotation(str, i);
        } else {
            this.mPreviewTextureView.setTransform(matrix);
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("tma_Camera", "viewW:", Float.valueOf(f3), "viewH:", Float.valueOf(f4), "resW:", Float.valueOf(height), "resH:", Float.valueOf(width), "viewAspectRatio:", Float.valueOf(f5), "resolutionAspectRatio:", Float.valueOf(f6), "scaleX:", Float.valueOf(f2), "scaleY:", Float.valueOf(f), "expectedVideoWidth", Integer.valueOf(this.expectedVideoWidth), "expectedVideoHeight", Integer.valueOf(this.expectedVideoHeight));
        }
    }

    public void stopRecord(ExtendDataFetchListener<SandboxJsonObject, CameraRecordError> extendDataFetchListener) {
        stopRecord(extendDataFetchListener, false);
    }

    public void startCameraFrame(WebEventCallback webEventCallback) {
        this.mOnCameraFrameSwitch = true;
        webEventCallback.invokeHandler(ApiCallResult.Builder.createOk("startCameraFrame").build().toString());
    }

    public void stopCameraFrame(WebEventCallback webEventCallback) {
        this.mOnCameraFrameSwitch = false;
        webEventCallback.invokeHandler(ApiCallResult.Builder.createOk("stopCameraFrame").build().toString());
    }

    public static long getTimeStamp(Image image) {
        long jNanoTime = System.nanoTime();
        long jAbs = Math.abs(jNanoTime - image.getTimestamp());
        long jAbs2 = Math.abs(SystemClock.elapsedRealtimeNanos() - image.getTimestamp());
        return jNanoTime - Math.min(Math.min(jAbs2, jAbs), Math.abs((SystemClock.uptimeMillis() * 1000000) - image.getTimestamp()));
    }

    public CaptureRequest createPreviewCaptureRequest(CameraDevice cameraDevice) throws CameraAccessException {
        CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(1);
        builderCreateCaptureRequest.addTarget(this.mPreviewSurface);
        builderCreateCaptureRequest.addTarget(this.mRecordImageReaderSurface);
        Rect zoomRect = CameraUtil.getZoomRect(this.mCameraZoom, this.mCurrentCameraCharacteristics);
        builderCreateCaptureRequest.set(CaptureRequest.SCALER_CROP_REGION, zoomRect);
        Range[] rangeArr = (Range[]) this.mCurrentCameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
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
        if (FlashMode.TORCH.equals(this.mFlashMode)) {
            builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AE_MODE, 1);
            builderCreateCaptureRequest.set(CaptureRequest.FLASH_MODE, 2);
        } else {
            builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AE_MODE, 2);
            builderCreateCaptureRequest.set(CaptureRequest.FLASH_MODE, 0);
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("tma_Camera", "zoom: ", Float.valueOf(this.mCameraZoom), "zoomRect: ", zoomRect);
        }
        return builderCreateCaptureRequest.build();
    }

    public static class CameraModel {
        public String cameraId;
        public CameraMode cameraMode;
        public CoverCommonParam coverParam;
        public String data;
        public DevicePosition devicePosition;
        public FlashMode flashMode;
        public FrameSizeLevel frameSizeLevel;
        public boolean hasData;
        public boolean hasDevicePosition;
        public boolean hasFlash;
        public boolean hasFrameSizeLevel;
        public boolean hasHeight;
        public boolean hasLeft;
        public boolean hasResolutionLevel;
        public boolean hasTop;
        public boolean hasWidth;
        public double height;
        public int left;
        public ComponentPositionEntity position;
        public ResolutionLevel resolutionLevel;
        public int top;
        public double width;

        public static CameraModel parse(ParamsProvider paramsProvider) {
            CameraModel cameraModel = new CameraModel();
            JSONObject jSONObjectAsJsonObj = paramsProvider.asJsonObj();
            cameraModel.cameraId = jSONObjectAsJsonObj.optString("cameraId");
            cameraModel.data = jSONObjectAsJsonObj.optString("data", "");
            cameraModel.hasData = jSONObjectAsJsonObj.has("data");
            cameraModel.top = jSONObjectAsJsonObj.optInt("top", 0);
            cameraModel.hasTop = jSONObjectAsJsonObj.has("top");
            cameraModel.left = jSONObjectAsJsonObj.optInt("left", 0);
            cameraModel.hasLeft = jSONObjectAsJsonObj.has("left");
            cameraModel.width = jSONObjectAsJsonObj.optDouble("width", 0.0d);
            cameraModel.hasWidth = jSONObjectAsJsonObj.has("width");
            cameraModel.height = jSONObjectAsJsonObj.optDouble("height", 0.0d);
            cameraModel.hasHeight = jSONObjectAsJsonObj.has("height");
            cameraModel.resolutionLevel = ResolutionLevel.getResolutionLevelByName(jSONObjectAsJsonObj.optString("resolution"), ResolutionLevel.MEDIUM);
            cameraModel.hasResolutionLevel = jSONObjectAsJsonObj.has("resolution");
            cameraModel.devicePosition = DevicePosition.getDevicePositionByName(jSONObjectAsJsonObj.optString("devicePosition"), DevicePosition.BACK);
            cameraModel.hasDevicePosition = jSONObjectAsJsonObj.has("devicePosition");
            cameraModel.flashMode = FlashMode.getFlashByName(jSONObjectAsJsonObj.optString("flash"), FlashMode.AUTO);
            cameraModel.hasFlash = jSONObjectAsJsonObj.has("flash");
            cameraModel.frameSizeLevel = FrameSizeLevel.getFrameSizeLevelByName(jSONObjectAsJsonObj.optString("frameSize"), FrameSizeLevel.MEDIUM);
            cameraModel.hasFrameSizeLevel = jSONObjectAsJsonObj.has("frameSize");
            if (jSONObjectAsJsonObj.optString("mode").equals("scanCode")) {
                cameraModel.cameraMode = CameraMode.SCAN_CODE;
            } else {
                cameraModel.cameraMode = CameraMode.NORMAL;
            }
            try {
                if (jSONObjectAsJsonObj.has("position")) {
                    cameraModel.position = new ComponentPositionEntityBuilder(jSONObjectAsJsonObj.optJSONObject("position")).data();
                }
                cameraModel.coverParam = new CoverCommonParamBuilder(jSONObjectAsJsonObj).data();
                return cameraModel;
            } catch (JsonFieldConstraintException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.Camera$CameraModel", "pa", "com/bytedance/bdp/appbase/json/JsonFieldConstraintException", ProfileManager.VERSION);
                BdpLogger.e("tma_Camera", "parse position error!", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return cameraModel;
            }
        }
    }

    public class RecordImageAvailableListener implements ImageReader.OnImageAvailableListener {
        public int mInnerCameraId;

        @Override // android.media.ImageReader.OnImageAvailableListener
        public void onImageAvailable(ImageReader imageReader) {
            Image imageAcquireLatestImage = imageReader.acquireLatestImage();
            if (imageAcquireLatestImage == null) {
                return;
            }
            boolean zBooleanValue = Camera.this.shouldDealRecordImage().booleanValue();
            boolean zShouldDealFrameImage = Camera.this.shouldDealFrameImage();
            if (!zBooleanValue && !zShouldDealFrameImage) {
                imageAcquireLatestImage.close();
                return;
            }
            final int width = imageAcquireLatestImage.getWidth();
            final int height = imageAcquireLatestImage.getHeight();
            if (DebugUtil.DEBUGLOG) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onImageAvailable, width: ");
                sb.append(width);
                sb.append(", height: ");
                sb.append(height);
                sb.append(" ,resolution: ");
                sb.append(Camera.this.mResolutionSize.getWidth());
                sb.append("x");
                sb.append(Camera.this.mResolutionSize.getHeight());
                BdpLogger.d("tma_Camera", StringBuilderCache.release(sb));
            }
            if (width != Camera.this.mResolutionSize.getWidth()) {
                Camera.this.takePhotoNeedFix = true;
                BdpLogger.e("tma_Camera", "resolution not match image, brand: ", DevicesUtil.getBrand(), ", model: ", DevicesUtil.getModel());
                MiniAppContext miniAppContext = Camera.this.mComponent.getMiniAppContext();
                JsonBuilder jsonBuilder = new JsonBuilder();
                jsonBuilder.put("model", DevicesUtil.getModel());
                jsonBuilder.put(Constants.PHONE_BRAND, DevicesUtil.getBrand());
                AppBrandMonitor.event(miniAppContext, null, null, "mp_camera_take_photo_error_device", jsonBuilder.build(), null, null);
            }
            Image.Plane[] planes = imageAcquireLatestImage.getPlanes();
            int[] iArr = new int[planes.length];
            int[] iArr2 = new int[planes.length];
            byte[][] bArr = new byte[planes.length][];
            for (int i = 0; i < planes.length; i++) {
                iArr[i] = planes[i].getPixelStride();
                iArr2[i] = planes[i].getRowStride();
                bArr[i] = new byte[planes[i].getBuffer().capacity()];
                planes[i].getBuffer().get(bArr[i]);
            }
            final long timestamp = imageAcquireLatestImage.getTimestamp();
            final long timeStamp = Camera.getTimeStamp(imageAcquireLatestImage);
            imageAcquireLatestImage.close();
            final byte[][] bArr2 = new byte[1][];
            try {
                byte[] bytesFromPlaneBufferAsType = CameraUtil.getBytesFromPlaneBufferAsType(bArr, iArr, iArr2, width, height, 0);
                bArr2[0] = bytesFromPlaneBufferAsType;
                if (this.mInnerCameraId == 1) {
                    byte[] bArr3 = new byte[((width * height) * 3) / 2];
                    YuvUtil.yuvMirrorI420UpDown(bytesFromPlaneBufferAsType, width, height, bArr3);
                    bArr2[0] = bArr3;
                }
                if (zBooleanValue) {
                    BdpPool.execute(BdpTask.TaskType.CPU, new Runnable() { // from class: com.tt.miniapp.component.nativeview.camera.Camera.RecordImageAvailableListener.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            Camera camera = Camera.this;
                            CameraMode cameraMode = camera.cameraMode;
                            if (cameraMode == CameraMode.NORMAL) {
                                camera.tryTakePhotoFromYuvBytes(bArr2[0], width, height);
                                RecordImageAvailableListener recordImageAvailableListener = RecordImageAvailableListener.this;
                                Camera.this.tryEncodeOneFrameVideoData(bArr2[0], timestamp, width, height, recordImageAvailableListener.mInnerCameraId);
                            } else {
                                if (cameraMode != CameraMode.SCAN_CODE) {
                                    return;
                                }
                                camera.tryScanCodeFromYuvBytes(bArr2[0], width, height);
                            }
                        }
                    });
                }
                if (zShouldDealFrameImage) {
                    Camera.this.mImageHandler.post(new Runnable() { // from class: com.tt.miniapp.component.nativeview.camera.Camera.RecordImageAvailableListener.2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            Camera.this.trySendFrame(bArr2[0], timeStamp);
                        }
                    });
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.cam33", "oimava", "java/lang/Exception", ProfileManager.VERSION);
                if (Camera.this.mTakePhotoSwitch) {
                    Camera.mTakePhotoCallback.invokeHandler(CameraTempUtils.makeFailMsg("takePhoto", "acquire image fail", 11, "F"));
                    Camera.this.mTakePhotoSwitch = false;
                    Camera.mTakePhotoCallback = null;
                }
                BdpLogger.e("tma_Camera", "image is not available, maybe imageReader is closed");
            }
        }

        public RecordImageAvailableListener(int i) {
            this.mInnerCameraId = i;
        }
    }

    private Bitmap getCroppedBitmapFromImage(byte[] bArr) {
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getCroppedBitmapFromImage, mResolutionSize width: ");
            sb.append(this.mResolutionSize.getWidth());
            sb.append(", mResolutionSize height: ");
            sb.append(this.mResolutionSize.getHeight());
            sb.append(", expectedVideoWidth=");
            sb.append(this.expectedVideoWidth);
            sb.append(", expectedVideoHeight=");
            sb.append(this.expectedVideoHeight);
            BdpLogger.d("tma_Camera", StringBuilderCache.release(sb));
        }
        int width = this.mResolutionSize.getWidth();
        int height = this.mResolutionSize.getHeight();
        int i = this.expectedVideoWidth;
        int i2 = this.expectedVideoHeight;
        byte[] bArr2 = new byte[((i * i2) * 3) / 2];
        YuvUtil.yuvCropI420(bArr, width, height, bArr2, i2, i, (((width - i2) / 2) >> 1) << 1, (((height - i) / 2) >> 1) << 1);
        byte[] bArr3 = new byte[((this.expectedVideoWidth * this.expectedVideoHeight) * 3) / 2];
        YuvUtil.yuvRotateI420(bArr2, this.expectedVideoHeight, this.expectedVideoWidth, bArr3, ((Integer) this.mCurrentCameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION)).intValue());
        int i3 = this.expectedVideoWidth;
        int i4 = this.expectedVideoHeight;
        byte[] bArr4 = new byte[i3 * i4 * 4];
        YuvUtil.yuvI420ToRGBAIPhone(bArr3, i3, i4, 0, bArr4);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(this.expectedVideoWidth, this.expectedVideoHeight, Bitmap.Config.ARGB_8888);
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr4));
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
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

    public enum Quality {
        NORMAL(LiveAudienceAvatarConfig.DEFAULT, 90),
        HIGH("high", 100),
        LOW("low", 50);

        public final String name;
        public final Integer quality;

        public static Quality getQualityByName(String str, Quality quality) {
            for (Quality quality2 : values()) {
                if (TextUtils.equals(quality2.name, str)) {
                    return quality2;
                }
            }
            return quality;
        }

        Quality(String str, Integer num) {
            this.name = str;
            this.quality = num;
        }
    }

    public enum ResolutionLevel {
        LOW("low", new Size(320, ReportExperiment.MASK_REPORT)),
        MEDIUM("medium", new Size(640, 480)),
        HIGH("high", new Size(OpenOptimizeTakePhotoMaxH.OPTION_H, OpenOptimizeTakePhotoMaxW.OPTION_W));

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

    public void tryEncodeOneFrameAudioData(byte[] bArr, long j) {
        CameraToMpeg cameraToMpeg = this.cameraToMpeg;
        if (cameraToMpeg != null && this.isRecording) {
            cameraToMpeg.pushEncodeData(new CameraToMpeg.EncodeData(bArr, j, CameraToMpeg.EncodeDataType.AUDIO));
        }
    }

    public static boolean com_tt_miniapp_component_nativeview_camera_Camera_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(Camera camera, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(camera.com_tt_miniapp_component_nativeview_camera_Camera__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, camera);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.cam6", "com_tt_miniapp_component_nativeview_camera_Camera_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void removeView(int i, WebEventCallback webEventCallback) throws CameraAccessException {
        if (!TextUtils.isEmpty(this.mEmbedId)) {
            ((NativeComponentService) this.mComponent.getMiniAppContext().getService(NativeComponentService.class)).removeEmbedIdToViewIdMap(this.mEmbedId);
            this.mComponent.getWebViewRuntime().getWebView().getPluginManager().unbindSurfaceView(this.mEmbedId);
        }
        onDestroy();
    }

    public void triggerStartPreview(CameraModel cameraModel, WebEventCallback webEventCallback) throws JSONException {
        if (this.hasSurfaceModeOpenCamera) {
            return;
        }
        this.hasSurfaceModeOpenCamera = true;
        setupCamera(cameraModel, webEventCallback);
        if (this.mResolutionSize == null) {
            BdpLogger.e("tma_Camera", "resolutionSize is null，not should open camera");
        } else {
            openCamera();
        }
    }

    private Size calculateFrameSize(FrameSizeLevel frameSizeLevel, Size size) {
        Size size2 = new Size(frameSizeLevel.standardSize.getWidth(), (int) (frameSizeLevel.standardSize.getWidth() * ((size.getWidth() * 1.0f) / size.getHeight())));
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("tma_Camera", "calculateFrameSize result: ", size2, ", frameSizeLevel: ", frameSizeLevel, ", curResolutionSize: ", size);
        }
        return size2;
    }

    private Size getFallbackExpectedVideoSize(int i, int i2) {
        float f = this.mPreviewWidth;
        float f2 = this.mPreviewHeight;
        float f3 = (f * 1.0f) / f2;
        float f4 = i;
        float f5 = i2;
        int i3 = (i >> 1) << 1;
        int i4 = (i2 >> 1) << 1;
        if (f3 < (1.0f * f4) / f5) {
            i3 = (((int) (f5 * f3)) >> 1) << 1;
        } else {
            i4 = (((int) (f4 / f3)) >> 1) << 1;
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("tma_Camera", "getFallbackExpectedVideoSize, viewW:", Float.valueOf(f), "viewH:", Float.valueOf(f2), "resW:", Integer.valueOf(i), "resH:", Integer.valueOf(i2));
        }
        return new Size(i3, i4);
    }

    private void setupCamera(CameraModel cameraModel, WebEventCallback webEventCallback) throws JSONException {
        try {
            int i = setupModel(cameraModel, true);
            initWorkThreadIfNeed();
            if (i != -1) {
                if (i == 0) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("cameraViewId", Integer.valueOf(this.mViewId)).putOpt("maxZoom", Float.valueOf(getMaxZoom()));
                    ApiCallResult.Builder builderCreateOk = ApiCallResult.Builder.createOk("insertCamera");
                    builderCreateOk.responseData(jSONObject);
                    webEventCallback.invokeHandler(builderCreateOk.build().toString());
                    return;
                }
                return;
            }
            webEventCallback.invokeHandler(ApiCallbackData.Builder.createFail("insertCamera", "feature is not supported in app", 10301, 87, "D").build().toString());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.cam6", "setupCamera", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("tma_Camera", e);
            webEventCallback.invokeHandler(CameraTempUtils.makeFailMsg("insertCamera", e, 92, "F"));
        }
    }

    public void addView(ParamsProvider paramsProvider, final WebEventCallback webEventCallback) throws JSONException {
        this.mPreviewTextureView = new TextureView(getContext());
        final CameraModel cameraModel = CameraModel.parse(paramsProvider);
        WebViewManager.IRender webViewRuntime = this.mComponent.getWebViewRuntime();
        boolean z = true;
        if (this.mComponent.getRenderType() != null) {
            if (this.mComponent.getRenderType() != NativeComponentService.RenderType.SURFACE) {
                z = false;
            }
            this.isEmbedMode = z;
        } else {
            this.isEmbedMode = !TextUtils.isEmpty(cameraModel.cameraId);
        }
        if (this.isEmbedMode) {
            this.mEmbedId = cameraModel.cameraId;
            webViewRuntime.getWebView().getPluginManager().LJFF(cameraModel.cameraId, new C1CCK() { // from class: com.tt.miniapp.component.nativeview.camera.Camera.7
                @Override // X.C1CCK
                public boolean onTouchEvent(MotionEvent motionEvent) {
                    return false;
                }

                @Override // X.C1CCK
                public void onSurfaceDestroyed() {
                    Camera.this.stopRecord(null);
                }

                @Override // X.C1CCK
                public void onBindSurface(SurfaceTexture surfaceTexture, SurfaceHolder surfaceHolder) {
                    Camera.this.mPreviewTextureView.setSurfaceTexture(surfaceTexture);
                    Camera.this.mPreviewSurfaceTexture = surfaceTexture;
                }

                @Override // X.C1CCK
                public void onSurfaceSizeChanged(int i, int i2, int i3, int i4) throws JSONException {
                    Camera camera = Camera.this;
                    camera.mPreviewWidth = i3;
                    camera.mPreviewHeight = i4;
                    camera.triggerStartPreview(cameraModel, webEventCallback);
                    TextureView.SurfaceTextureListener surfaceTextureListener = Camera.this.mPreviewTextureView.getSurfaceTextureListener();
                    if (surfaceTextureListener != null) {
                        surfaceTextureListener.onSurfaceTextureSizeChanged(Camera.this.mPreviewSurfaceTexture, i3, i4);
                    }
                    if (i3 == 0 || i4 == 0) {
                        Camera.this.stopRecord(null);
                    }
                }
            }, null);
        } else {
            this.mPreviewTextureView.setSurfaceTextureListener(this.mSurfaceTextureListener);
            addView(this.mPreviewTextureView, new FrameLayout.LayoutParams(-1, -1));
            this.mParent.addView(this);
            setupCamera(cameraModel, webEventCallback);
        }
    }

    public void setCameraZoom(float f, WebEventCallback webEventCallback) throws JSONException, CameraAccessException {
        this.mCameraZoom = f;
        if (!this.enableFixSetZoom && this.mPreviewTextureView.isAvailable()) {
            openCamera();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.enableFixSetZoom) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("tma_Camera", "enableFixSetZoom");
                }
                this.mCaptureSession.setRepeatingRequest(createPreviewCaptureRequest(this.mCameraDevice), null, this.mBackgroundHandler);
            }
            jSONObject.putOpt("zoom", Float.valueOf(f));
            ApiCallResult.Builder builderCreateOk = ApiCallResult.Builder.createOk("setCameraZoom");
            builderCreateOk.responseData(jSONObject);
            webEventCallback.invokeHandler(builderCreateOk.build().toString());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.cam6", "secamzo", "java/lang/Exception", ProfileManager.VERSION);
            webEventCallback.invokeHandler(CameraTempUtils.makeFailMsg("setCameraZoom", e, 92, "F"));
        }
    }

    public void stopRecord(final ExtendDataFetchListener<SandboxJsonObject, CameraRecordError> extendDataFetchListener, final boolean z) {
        try {
            if (this.cameraMode == CameraMode.SCAN_CODE) {
                if (extendDataFetchListener != null) {
                    extendDataFetchListener.onCompleted(ExtendDataFetchResult.createCustomizeFail(CameraRecordError.NOT_ALLOW_IN_SCAN));
                    return;
                }
                return;
            }
            Handler handler = this.mBackgroundHandler;
            if (handler != null) {
                QmiHandler.removeCallbacks2(handler, this.autoStopRecordRunnable);
            }
            if (!this.isRecording && extendDataFetchListener != null) {
                extendDataFetchListener.onCompleted(ExtendDataFetchResult.createCustomizeFail(CameraRecordError.STOP_WHEN_NOT_RECORDING));
                return;
            }
            this.audioRecorder.stop();
            CameraToMpeg cameraToMpeg = this.cameraToMpeg;
            if (cameraToMpeg == null) {
                return;
            }
            cameraToMpeg.stop(new CameraToMpeg.OnStopListener() { // from class: X.0wNd
                @Override // com.tt.miniapp.component.nativeview.camera.CameraToMpeg.OnStopListener
                public final void onStop() throws Throwable {
                    this.LIZ.lambda$stopRecord$0(extendDataFetchListener, z);
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.cam6", "storec", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("tma_Camera", e);
            if (extendDataFetchListener != null) {
                extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createInternalError("stop record fail"));
            }
        }
    }

    public void takePhoto(String str, WebEventCallback webEventCallback) {
        if (this.cameraMode == CameraMode.SCAN_CODE) {
            webEventCallback.invokeHandler(CameraTempUtils.makeFailMsg("takePhoto", "not allow to invoke at 'scanCode' mode", 14, "D"));
            return;
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("tma_Camera", "invoke take photo");
        }
        if (!this.mTakePhotoSwitch) {
            this.mTakePhotoSwitch = true;
            mTakePhotoCallback = webEventCallback;
            mPhotoQuality = Quality.getQualityByName(str, Quality.NORMAL);
            return;
        }
        webEventCallback.invokeHandler(CameraTempUtils.makeFailMsg("takePhoto", "operation is in progress, please do not call again", 13, "D"));
    }

    public void updateView(ParamsProvider paramsProvider, WebEventCallback webEventCallback) {
        try {
            setupModel(CameraModel.parse(paramsProvider), false);
            if (this.needRestartCamera) {
                openCamera();
            }
            webEventCallback.invokeHandler(ApiCallResult.Builder.createOk("updateCamera").build().toString());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.cam6", "uv", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("tma_Camera", e);
            webEventCallback.invokeHandler(CameraTempUtils.makeFailMsg("updateCamera", e, 92, "F"));
        }
    }

    private Size calculateResolutionSize(CameraCharacteristics cameraCharacteristics, ResolutionLevel resolutionLevel) {
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap != null) {
            HashSet hashSet = new HashSet(Arrays.asList(streamConfigurationMap.getOutputSizes(SurfaceTexture.class)));
            int size = hashSet.size();
            Size[] sizeArr = new Size[size];
            hashSet.toArray(sizeArr);
            if (size >= 1) {
                Arrays.sort(sizeArr, new Comparator<Size>() { // from class: com.tt.miniapp.component.nativeview.camera.Camera.10
                    @Override // java.util.Comparator
                    public int compare(Size size2, Size size3) {
                        int width = size2.getWidth() - size3.getWidth();
                        if (width >= 0) {
                            return size2.getHeight() - size3.getHeight();
                        }
                        return width;
                    }
                });
                Size size2 = sizeArr[0];
                int i = UserPublishActiveness.INVALID_VALUE;
                int i2 = 0;
                do {
                    Size size3 = sizeArr[i2];
                    int iAbs = Math.abs(size3.getWidth() - resolutionLevel.standardSize.getWidth()) + Math.abs(size3.getHeight() - resolutionLevel.standardSize.getHeight());
                    if (iAbs < i) {
                        size2 = size3;
                        i = iAbs;
                    }
                    i2++;
                } while (i2 < size);
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("tma_Camera", "calculateResolutionSize result: ", size2, ", device support size(filtered): ", hashSet);
                }
                return size2;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("failed to find support sizes, filteredSupportingSizes has ");
            sb.append(hashSet.size());
            throw new RuntimeException(StringBuilderCache.release(sb));
        }
        throw new RuntimeException("camera StreamConfigurationMap map is null");
    }

    public void trySendFrame(byte[] bArr, long j) {
        int i;
        int i2;
        int i3;
        int i4;
        try {
            int width = this.mResolutionSize.getWidth();
            int height = this.mResolutionSize.getHeight();
            byte[] bArr2 = new byte[((width * height) * 3) / 2];
            YuvUtil.yuvRotateI420(bArr, width, height, bArr2, getCameraDegree());
            Size size = this.mFrameSize;
            if (size != null) {
                int width2 = size.getWidth();
                int height2 = this.mFrameSize.getHeight();
                float f = width;
                float f2 = width2;
                float f3 = height2;
                if ((height * 1.0f) / f < (f2 * 1.0f) / f3) {
                    i3 = (height2 * height) / width2;
                    i4 = (width - i3) / 2;
                    i = height;
                    i2 = 0;
                } else {
                    i = (int) (f2 * ((f * 1.0f) / f3));
                    i2 = (height - i) / 2;
                    i3 = width;
                    i4 = 0;
                }
                byte[] bArr3 = new byte[((i * i3) * 3) / 2];
                YuvUtil.yuvCropI420(bArr2, height, width, bArr3, i, i3, i2 - (i2 % 2), i4 - (i4 % 2));
                bArr2 = new byte[((width2 * height2) * 3) / 2];
                YuvUtil.yuvScaleI420(bArr3, i, i3, bArr2, width2, height2, 0);
                width = height2;
                height = width2;
            }
            byte[] bArr4 = new byte[height * width * 4];
            YuvUtil.yuvI420ToRGBAIPhone(bArr2, height, width, 0, bArr4);
            ((JsRuntimeService) this.mComponent.getMiniAppContext().getService(JsRuntimeService.class)).sendJsonDataToJsCore("onCameraFrame", new JSONObject().putOpt("width", Integer.valueOf(height)).putOpt("height", Integer.valueOf(width)).putOpt("data", bArr4).putOpt("timestamp", Long.valueOf(j))).map((ICnCall<Throwable, N>) new ICnCall<Throwable, Object>() { // from class: com.tt.miniapp.component.nativeview.camera.Camera.4
                @Override // com.bytedance.bdp.appbase.chain.ICnCall
                public Object call(Throwable th, Flow flow) {
                    Camera.currentFrameBufferCount--;
                    return null;
                }
            }).start();
            currentFrameBufferCount++;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.cam6", "trySendFrame", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int setupModel(com.tt.miniapp.component.nativeview.camera.Camera.CameraModel r6, boolean r7) throws android.hardware.camera2.CameraAccessException {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.component.nativeview.camera.Camera.setupModel(com.tt.miniapp.component.nativeview.camera.Camera$CameraModel, boolean):int");
    }

    public void startRecord(int i, ExtendDataFetchListener<SandboxJsonObject, CameraRecordError> extendDataFetchListener) {
        if (this.cameraMode == CameraMode.SCAN_CODE) {
            extendDataFetchListener.onCompleted(ExtendDataFetchResult.createCustomizeFail(CameraRecordError.NOT_ALLOW_IN_SCAN));
            return;
        }
        synchronized (this) {
            if (this.isRecording) {
                extendDataFetchListener.onCompleted(ExtendDataFetchResult.createCustomizeFail(CameraRecordError.START_WHEN_RECORDING));
                return;
            }
            this.isRecording = true;
            CameraToMpeg.AudioParameter audioParameter = new CameraToMpeg.AudioParameter(2, 8000, 48000, 2);
            int width = (((this.mResolutionSize.getWidth() - this.expectedVideoHeight) / 2) >> 1) << 1;
            int height = (((this.mResolutionSize.getHeight() - this.expectedVideoWidth) / 2) >> 1) << 1;
            Rect rect = new Rect(width, height, this.expectedVideoHeight + width, this.expectedVideoWidth + height);
            this.mRecordOriginalCameraId = this.mCameraId;
            CameraToMpeg.VideoParameter videoParameter = new CameraToMpeg.VideoParameter(this.expectedVideoHeight, this.expectedVideoWidth, getCameraDegree(), this.mResolutionSize.getWidth(), this.mResolutionSize.getHeight(), rect);
            File file = this.tempPath;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, ""));
            sb.append(".mp4");
            this.videoFile = new File(file, StringBuilderCache.release(sb));
            this.cameraToMpeg = new CameraToMpeg(this.videoFile.getAbsolutePath(), audioParameter, videoParameter);
            this.audioRecorder = new AudioRecorder(new AudioRecorderConfig(60L, 8000, 48000, (short) 2, RecordFormat.AAC.getFormat(), 8000), this.audioDataReceiver, new IRecorderListener() { // from class: com.tt.miniapp.component.nativeview.camera.Camera.12
                @Override // com.tt.miniapp.audio.base.IRecorderListener
                public void onError(RecordError recordError) {
                }
            });
            try {
                this.isFirstVideoFrame = true;
                this.isFirstAudioData = true;
                this.cameraToMpeg.start();
                this.audioRecorder.start();
                this.timeoutCallbackId = i;
                Handler handler = this.mBackgroundHandler;
                if (handler != null) {
                    handler.postDelayed(this.autoStopRecordRunnable, 30000L);
                }
                extendDataFetchListener.onCompleted(ExtendDataFetchResult.createOK(new SandboxJsonObject()));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.cam6", "strec", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("tma_Camera", e);
                stopRecord(null);
                extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createInternalError("start record fail"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:111:0x020c A[Catch: Exception -> 0x021e, TryCatch #13 {Exception -> 0x021e, blocks: (B:109:0x0208, B:111:0x020c, B:112:0x020f, B:114:0x0213, B:115:0x0216, B:117:0x021a), top: B:132:0x0208 }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0213 A[Catch: Exception -> 0x021e, TryCatch #13 {Exception -> 0x021e, blocks: (B:109:0x0208, B:111:0x020c, B:112:0x020f, B:114:0x0213, B:115:0x0216, B:117:0x021a), top: B:132:0x0208 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x021a A[Catch: Exception -> 0x021e, TRY_LEAVE, TryCatch #13 {Exception -> 0x021e, blocks: (B:109:0x0208, B:111:0x020c, B:112:0x020f, B:114:0x0213, B:115:0x0216, B:117:0x021a), top: B:132:0x0208 }] */
    /* JADX WARN: Removed duplicated region for block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01da A[Catch: all -> 0x0203, TryCatch #2 {all -> 0x0203, blocks: (B:85:0x01d2, B:87:0x01da), top: B:124:0x01d2 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01ea A[Catch: Exception -> 0x01fc, TryCatch #14 {Exception -> 0x01fc, blocks: (B:89:0x01e6, B:91:0x01ea, B:92:0x01ed, B:94:0x01f1, B:95:0x01f4, B:97:0x01f8), top: B:134:0x01e6 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01f1 A[Catch: Exception -> 0x01fc, TryCatch #14 {Exception -> 0x01fc, blocks: (B:89:0x01e6, B:91:0x01ea, B:92:0x01ed, B:94:0x01f1, B:95:0x01f4, B:97:0x01f8), top: B:134:0x01e6 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01f8 A[Catch: Exception -> 0x01fc, TryCatch #14 {Exception -> 0x01fc, blocks: (B:89:0x01e6, B:91:0x01ea, B:92:0x01ed, B:94:0x01f1, B:95:0x01f4, B:97:0x01f8), top: B:134:0x01e6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void lambda$stopRecord$0(com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener r19, boolean r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 547
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.component.nativeview.camera.Camera.lambda$stopRecord$0(com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener, boolean):void");
    }

    public void tryScanCodeFromYuvBytes(byte[] bArr, int i, int i2) {
        Bitmap croppedBitmapFromImage;
        if (this.enableFixTakePhoto && this.takePhotoNeedFix) {
            croppedBitmapFromImage = getCroppedBitmapFromImage(bArr, i, i2);
        } else {
            croppedBitmapFromImage = getCroppedBitmapFromImage(bArr);
        }
        try {
            if (this.picScanner != null) {
                try {
                    this.picScanner.startScan(croppedBitmapFromImage, new BdpPicScanner.BdpPicScannerListener() { // from class: com.tt.miniapp.component.nativeview.camera.Camera.5
                        @Override // com.bytedance.bdp.serviceapi.hostimpl.video.BdpPicScanner.BdpPicScannerListener
                        public void onResult(String str) throws JSONException {
                            if (!TextUtils.isEmpty(str)) {
                                if (DebugUtil.DEBUGLOG) {
                                    BdpLogger.d("tma_Camera", "scanCode result: ", str);
                                }
                                try {
                                    CameraComponent cameraComponent = Camera.this.mComponent;
                                    JSONObject jSONObjectPut = new JSONObject().put("data", Camera.this.mData).put("result", str);
                                    Camera camera = Camera.this;
                                    Object objValueOf = camera.mEmbedId;
                                    if (objValueOf == null) {
                                        objValueOf = Integer.valueOf(camera.mViewId);
                                    }
                                    cameraComponent.publishEventToJsc("onCameraScanCodeResult", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut.putOpt("cameraId", objValueOf)));
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.Camera$5", "ores", "java/lang/Exception", ProfileManager.VERSION);
                                    BdpLogger.e("tma_Camera", e);
                                }
                            }
                        }
                    });
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.cam6", "tryScanCodeFromYuvBytes", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("tma_Camera", e);
                    if (!croppedBitmapFromImage.isRecycled()) {
                    }
                }
                if (!croppedBitmapFromImage.isRecycled()) {
                    croppedBitmapFromImage.recycle();
                }
            }
        } catch (Throwable th) {
            if (!croppedBitmapFromImage.isRecycled()) {
                croppedBitmapFromImage.recycle();
            }
            throw th;
        }
    }

    public Camera(CameraComponent cameraComponent, AbsoluteLayout absoluteLayout, int i) {
        super(absoluteLayout.getContext());
        this.needRestartCamera = false;
        this.hasSurfaceModeOpenCamera = false;
        this.lastScanTimeStamp = 0L;
        this.isEmbedMode = false;
        this.mOnCameraFrameSwitch = false;
        this.mTakePhotoSwitch = false;
        this.enableFixTakePhoto = isFixTakePhotoEnabled();
        this.takePhotoNeedFix = false;
        this.enableFixSetZoom = isFixSetZoomEnabled();
        this.isRecording = false;
        this.cameraToMpeg = null;
        this.isFirstVideoFrame = false;
        this.isFirstAudioData = false;
        this.audioDataReceiver = new AudioDataContainer() { // from class: com.tt.miniapp.component.nativeview.camera.Camera.1
            @Override // com.tt.miniapp.audio.base.AudioDataContainer
            public AudioData getAudioData() {
                return null;
            }

            @Override // com.tt.miniapp.audio.base.AudioDataContainer
            public void resetData() {
            }

            @Override // com.tt.miniapp.audio.base.AudioDataContainer
            public void setEndData() {
            }

            @Override // com.tt.miniapp.audio.base.AudioDataContainer
            public void setAudioData(AudioData audioData) {
                long jNanoTime = System.nanoTime();
                if (Camera.this.isFirstAudioData) {
                    Camera camera = Camera.this;
                    camera.audioRecordStartTime = jNanoTime;
                    camera.isFirstAudioData = false;
                }
                Camera.this.tryEncodeOneFrameAudioData(audioData.getBuffer(), jNanoTime - Camera.this.audioRecordStartTime);
            }
        };
        this.mCameraId = 0;
        this.mRecordOriginalCameraId = 0;
        this.mCameraDeviceStateCallback = new CameraDevice.StateCallback() { // from class: com.tt.miniapp.component.nativeview.camera.Camera.2
            public AsyncContext _async_context;

            @Override // android.hardware.camera2.CameraDevice.StateCallback
            public void onError(CameraDevice cameraDevice, int i2) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    com_tt_miniapp_component_nativeview_camera_Camera$2_fork_by_transmit_onError(cameraDevice, i2);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.hardware.camera2.CameraDevice.StateCallback
            public void onOpened(CameraDevice cameraDevice) {
                Object[] objArr = {cameraDevice};
                if (!(HeliosOptimize.shouldSkip(100200, this, objArr) | HeliosOptimize.shouldSkip(100200, this))) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/camera2/CameraDevice;)V");
                    extraInfo.setHashTokenValue(-1806495694);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(100200, "com/tt/miniapp/component/nativeview/camera/Camera$2", "onOpened", this, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    com_tt_miniapp_component_nativeview_camera_Camera$2_fork_by_transmit_onOpened(cameraDevice);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.hardware.camera2.CameraDevice.StateCallback
            public void onDisconnected(CameraDevice cameraDevice) {
                int i2;
                BdpLogger.e("tma_Camera", "camera disconnected");
                if (Build.VERSION.SDK_INT <= 23 && (i2 = Camera.mReopenCount) < 1) {
                    Camera.mReopenCount = i2 + 1;
                    Camera.this.openCamera();
                }
            }

            public void com_tt_miniapp_component_nativeview_camera_Camera$2_fork_by_transmit_onOpened(CameraDevice cameraDevice) throws CameraAccessException {
                try {
                    Camera camera = Camera.this;
                    camera.mCameraDevice = cameraDevice;
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("tma_Camera", Boolean.valueOf(camera.mRecordImageReaderSurface.isValid()), Boolean.valueOf(Camera.this.mPreviewSurface.isValid()));
                    }
                    Camera camera2 = Camera.this;
                    camera2.mCameraDevice.createCaptureSession(Arrays.asList(camera2.mRecordImageReaderSurface, camera2.mPreviewSurface), new CameraCaptureSession.StateCallback() { // from class: com.tt.miniapp.component.nativeview.camera.Camera.2.1
                        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
                        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
                            BdpLogger.e("tma_Camera", "cameraDevice configure failed");
                        }

                        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
                        public void onConfigured(CameraCaptureSession cameraCaptureSession) throws JSONException, CameraAccessException {
                            try {
                                Camera camera3 = Camera.this;
                                camera3.mCaptureSession = cameraCaptureSession;
                                cameraCaptureSession.setRepeatingRequest(camera3.createPreviewCaptureRequest(camera3.mCameraDevice), null, Camera.this.mBackgroundHandler);
                                CameraComponent cameraComponent2 = Camera.this.mComponent;
                                JSONObject jSONObjectPutOpt = new JSONObject().putOpt("data", Camera.this.mData);
                                Camera camera4 = Camera.this;
                                Object objValueOf = camera4.mEmbedId;
                                if (objValueOf == null) {
                                    objValueOf = Integer.valueOf(camera4.mViewId);
                                }
                                cameraComponent2.publishEventToJsc("onCameraInitDone", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPutOpt.putOpt("cameraId", objValueOf)));
                                Camera.mReopenCount = 0;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.Camera$2$1", "ocon72", "java/lang/Exception", ProfileManager.VERSION);
                                BdpLogger.e("tma_Camera", e);
                            }
                        }
                    }, Camera.this.mBackgroundHandler);
                } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.Camera$2", "com_tt_miniapp_component_nativeview_camera_Camera$2_fork_by_transmit_onOpened", "android/hardware/camera2/CameraAccessException", ProfileManager.VERSION);
                    BdpLogger.e("tma_Camera", e);
                }
            }

            public void com_tt_miniapp_component_nativeview_camera_Camera$2_fork_by_transmit_onError(CameraDevice cameraDevice, int i2) throws JSONException {
                try {
                    JsRuntimeService jsRuntimeService = (JsRuntimeService) Camera.this.mComponent.getMiniAppContext().getService(JsRuntimeService.class);
                    JSONObject jSONObjectPutOpt = new JSONObject().putOpt("data", Camera.this.mData).putOpt("errCode", 91).putOpt(BgAudioManagerClient.API_CALLBACK_ERRMSG, String.format("Internal error: camera open error (errCode: %s)", Integer.valueOf(i2))).putOpt("type", "error");
                    Camera camera = Camera.this;
                    Object objValueOf = camera.mEmbedId;
                    if (objValueOf == null) {
                        objValueOf = Integer.valueOf(camera.mViewId);
                    }
                    jsRuntimeService.sendMsgToJsCore("onCameraError", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPutOpt.putOpt("cameraId", objValueOf)), Camera.this.mWebViewId);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.Camera$2", "com_tt_miniapp_component_nativeview_camera_Camera$2_fork_by_transmit_onError", "org/json/JSONException", ProfileManager.VERSION);
                    BdpLogger.e("tma_Camera", e);
                }
                BdpLogger.e("tma_Camera", String.format("camera open error (errCode: %s)", Integer.valueOf(i2)));
            }
        };
        this.mSurfaceTextureListener = new TextureView.SurfaceTextureListener() { // from class: com.tt.miniapp.component.nativeview.camera.Camera.3
            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                return false;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
                Camera camera = Camera.this;
                camera.mPreviewWidth = i2;
                camera.mPreviewHeight = i3;
                camera.mPreviewSurfaceTexture = surfaceTexture;
                if (camera.mResolutionSize == null) {
                    BdpLogger.e("tma_Camera", "resolutionSize is null，not should open camera");
                } else {
                    camera.openCamera();
                }
            }
        };
        this.mOpenCameraUiThreadRunnable = new Runnable() { // from class: com.tt.miniapp.component.nativeview.camera.Camera.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws CameraAccessException {
                Camera.this.releaseCameraSync();
                Camera camera = Camera.this;
                if (camera.mResolutionSize == null) {
                    BdpLogger.e("tma_Camera", "resolutionSize is null");
                    return;
                }
                camera.releaseSurfaceTexture();
                Camera.this.resetSurfaceTexture();
                Handler handler = Camera.this.mBackgroundHandler;
                if (handler != null) {
                    AsyncStackHandler.postAtFrontOfQueue(handler, new Runnable() { // from class: com.tt.miniapp.component.nativeview.camera.Camera.6.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                Camera.this.releaseImageReaderSync();
                                Camera.this.resetPreviewImageReader();
                                if (DebugUtil.DEBUGLOG) {
                                    BdpLogger.d("tma_Camera", "calling open camera to camera manager, cameraId: ", Integer.valueOf(Camera.this.mCameraId));
                                }
                                BdpBpeaCameraService bdpBpeaCameraService = (BdpBpeaCameraService) BdpManager.getInst().getService(BdpBpeaCameraService.class);
                                Camera camera2 = Camera.this;
                                CameraManager cameraManager = camera2.mCameraManager;
                                String string = Integer.toString(camera2.mCameraId);
                                Camera camera3 = Camera.this;
                                bdpBpeaCameraService.openCamera2(cameraManager, string, camera3.mCameraDeviceStateCallback, camera3.mBackgroundHandler, "bpea-miniapp_camera_view_openCamera");
                                Camera.this.setTextureViewCenterCropMatrix();
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.Camera$6$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                BdpLogger.e("tma_Camera", e);
                            }
                        }
                    });
                }
            }
        };
        this.autoStopRecordRunnable = new Runnable() { // from class: com.tt.miniapp.component.nativeview.camera.Camera.11
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                Camera.this.stopRecord(null, true);
            }
        };
        this.mComponent = cameraComponent;
        this.mViewId = cameraComponent.getComponentId();
        this.mParent = absoluteLayout;
        this.mWebViewId = i;
        this.mCameraManager = (CameraManager) absoluteLayout.getContext().getSystemService("camera");
        this.tempPath = ((PathService) cameraComponent.getMiniAppContext().getService(PathService.class)).getCurrentContextTempDir();
    }

    private Bitmap getCroppedBitmapFromImage(byte[] bArr, int i, int i2) {
        Size fallbackExpectedVideoSize = getFallbackExpectedVideoSize(i2, i);
        byte[] bArr2 = new byte[((fallbackExpectedVideoSize.getWidth() * fallbackExpectedVideoSize.getHeight()) * 3) / 2];
        YuvUtil.yuvCropI420(bArr, i, i2, bArr2, fallbackExpectedVideoSize.getHeight(), fallbackExpectedVideoSize.getWidth(), (((i - fallbackExpectedVideoSize.getHeight()) / 2) >> 1) << 1, (((i2 - fallbackExpectedVideoSize.getWidth()) / 2) >> 1) << 1);
        byte[] bArr3 = new byte[((fallbackExpectedVideoSize.getWidth() * fallbackExpectedVideoSize.getHeight()) * 3) / 2];
        YuvUtil.yuvRotateI420(bArr2, fallbackExpectedVideoSize.getHeight(), fallbackExpectedVideoSize.getWidth(), bArr3, ((Integer) this.mCurrentCameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION)).intValue());
        byte[] bArr4 = new byte[fallbackExpectedVideoSize.getWidth() * fallbackExpectedVideoSize.getHeight() * 4];
        YuvUtil.yuvI420ToRGBAIPhone(bArr3, fallbackExpectedVideoSize.getWidth(), fallbackExpectedVideoSize.getHeight(), 0, bArr4);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(fallbackExpectedVideoSize.getWidth(), fallbackExpectedVideoSize.getHeight(), Bitmap.Config.ARGB_8888);
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr4));
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public void tryTakePhotoFromYuvBytes(byte[] bArr, int i, int i2) {
        Bitmap croppedBitmapFromImage;
        File file;
        boolean z;
        if (this.mTakePhotoSwitch) {
            this.mTakePhotoSwitch = false;
            try {
                try {
                    if (DebugUtil.DEBUGLOG) {
                        Object[] objArr = new Object[1];
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getCroppedBitmapFromImage, width: ");
                        sb.append(i);
                        sb.append(", height: ");
                        sb.append(i2);
                        sb.append(", needFix=");
                        if (this.enableFixTakePhoto && this.takePhotoNeedFix) {
                            z = true;
                        } else {
                            z = false;
                        }
                        sb.append(z);
                        objArr[0] = StringBuilderCache.release(sb);
                        BdpLogger.d("tma_Camera", objArr);
                    }
                    if (this.enableFixTakePhoto && this.takePhotoNeedFix) {
                        croppedBitmapFromImage = getCroppedBitmapFromImage(bArr, i, i2);
                    } else {
                        croppedBitmapFromImage = getCroppedBitmapFromImage(bArr);
                    }
                    File file2 = this.tempPath;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, ""));
                    sb2.append(".jpg");
                    file = new File(file2, StringBuilderCache.release(sb2));
                    croppedBitmapFromImage.compress(Bitmap.CompressFormat.JPEG, mPhotoQuality.quality.intValue(), new FileOutputStream(file));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.cam6", "tryTakePhotoFromYuvBytes", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("tma_Camera", e);
                    mTakePhotoCallback.invokeHandler(CallbackDataHelper.buildNativeException("takePhoto", e).toString());
                }
                if (!file.exists()) {
                    mTakePhotoCallback.invokeHandler(CameraTempUtils.makeFailMsg("takePhoto", "save temp file fail", 12, "F"));
                    return;
                }
                WebEventCallback webEventCallback = mTakePhotoCallback;
                ApiCallResult.Builder builderCreateOk = ApiCallResult.Builder.createOk("takePhoto");
                builderCreateOk.responseData(new JSONObject().putOpt("tempImagePath", ((PathService) this.mComponent.getMiniAppContext().getService(PathService.class)).toSchemePath(file.getCanonicalPath())).putOpt("width", String.valueOf(croppedBitmapFromImage.getWidth())).putOpt("height", String.valueOf(croppedBitmapFromImage.getHeight())).putOpt("size", Long.valueOf(file.length())));
                webEventCallback.invokeHandler(builderCreateOk.build().toString());
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("tma_Camera", "take photo success");
                }
            } finally {
                mTakePhotoCallback = null;
            }
        }
    }

    public void tryEncodeOneFrameVideoData(byte[] bArr, long j, int i, int i2, int i3) {
        if (this.cameraToMpeg != null && this.isRecording) {
            if (this.isFirstVideoFrame) {
                this.isFirstVideoFrame = false;
                this.videoRecordStartTime = j;
            }
            if (j == this.videoRecordStartTime) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("tma_Camera", "startCrop");
                }
                if (this.enableFixTakePhoto && this.takePhotoNeedFix) {
                    this.tempPreviewPicture = getCroppedBitmapFromImage(bArr, i, i2);
                } else {
                    this.tempPreviewPicture = getCroppedBitmapFromImage(bArr);
                }
            }
            if (this.mRecordOriginalCameraId != i3) {
                byte[] bArr2 = new byte[((i * i2) * 3) / 2];
                YuvUtil.yuvRotateI420(bArr, i, i2, bArr2, 180);
                bArr = bArr2;
            }
            this.cameraToMpeg.pushEncodeData(new CameraToMpeg.EncodeData(bArr, j - this.videoRecordStartTime, CameraToMpeg.EncodeDataType.VIDEO));
        }
    }
}
