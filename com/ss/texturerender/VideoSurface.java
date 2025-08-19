package com.ss.texturerender;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.hardware.HardwareBuffer;
import android.media.ImageReader;
import android.opengl.EGLContext;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.texturerender.VideoSurfaceTexture;
import com.ss.texturerender.effect.PicoTextureObj;
import com.ss.texturerender.effect.vr.director.picodirector.PicoQuaternion;
import com.ss.texturerender.math.Quaternion;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes47.dex */
public class VideoSurface extends Surface implements VideoSurfaceTexture.TextureDrawCallback, VideoSurfaceTexture.TextureErrorCallback, Handler.Callback {
    public static final int SUPER_RES_STAT_BMF_V1 = 5;
    public static final int SUPER_RES_STAT_BMF_V1_OPT = 7;
    public static final int SUPER_RES_STAT_BMF_V2 = 6;
    public final String TAG;
    public RenderCheckDispatcher mCheckDispatcher;
    public OnDrawFrameListener mDrawFrameListener;
    public boolean mEnableNoRenderCheck;
    public ArrayList<OnErrorListenerExt> mErrorListenerExts;
    public ArrayList<OnErrorListener> mErrorListeners;
    public OnExtraSurfaceDrawListener mExtraSurfaceDrawFrameListener;
    public Object mHandlerObject;
    public boolean mHasGLContextAttached;
    public OnHeadposeChangedListener mHeadposeChangedListener;
    public Bundle mMsgObjectBundle;
    public Handler mNotifyHandler;
    public OnSetSurfaceListener mOnSetSurfaceListener;
    public float mQuatW;
    public float mQuatX;
    public float mQuatY;
    public float mQuatZ;
    public ReentrantLock mReleaseTextureLock;
    public FrameRenderChecker mRenderChecker;
    public int mRenderDevice;
    public int mSurfaceHeight;
    public VideoSurfaceTexture mSurfaceTexture;
    public VideoSurfaceTexturePicoInterface mSurfaceTexturePicoListener;
    public int mSurfaceWidth;
    public int mTexType;
    public TextureRenderer mTextureRender;

    /* loaded from: classes3.dex */
    public interface FrameRenderCallback extends Serializable {
        int onBytebufferCallbck(int i, ByteBuffer byteBuffer, int i2, int i3, long j);

        int onTextureCallback(int i, int i2, int i3, EGLContext eGLContext, int i4, int i5, long j);
    }

    public interface NotifyUIAnimationState extends Serializable {
        void onAnimationState(int i);
    }

    /* loaded from: classes3.dex */
    public interface OnDrawFrameListener {
        void onDraw(long j);
    }

    public interface OnErrorListener {
        void onError(int i);
    }

    /* loaded from: classes3.dex */
    public interface OnExtraSurfaceDrawListener {
        void onExtraSurfaceDraw(Surface surface, long j);
    }

    /* loaded from: classes36.dex */
    public interface OnHeadposeChangedListener {
        void onHeadposeChanged(Quaternion quaternion);
    }

    public interface OnNoRenderListener {
        void onNoRenderEnd(int i);

        void onNoRenderStart(int i);
    }

    /* loaded from: classes4.dex */
    public interface OnSetSurfaceListener {
        int onSetSurface(VideoSurface videoSurface, Surface surface);
    }

    /* loaded from: classes3.dex */
    public interface SaveFrameCallback extends Serializable {
        int onFrame(ByteBuffer byteBuffer, int i, int i2);
    }

    /* loaded from: classes3.dex */
    public interface VQScoreCallback extends Serializable {
        int onProcessScore(float f, long j, long j2);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_ss_texturerender_VideoSurface_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    @Override // android.view.Surface
    public void finalize() throws Throwable {
        releaseTexture();
        super.finalize();
    }

    public void playerRenderStart() {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.playerRenderStart();
        }
    }

    public void preRender() {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.preRender();
        }
    }

    public Bitmap saveFrame() {
        return saveFrame(null, null);
    }

    public int detachGLContext() {
        this.mHasGLContextAttached = false;
        TextureRenderer textureRenderer = this.mTextureRender;
        if (textureRenderer != null) {
            textureRenderer.handleDetachGLContext();
            this.mTextureRender = null;
            return 0;
        }
        return -1;
    }

    public Map<String, Object> getAllEvents() {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            return videoSurfaceTexture.getAllEvents();
        }
        return null;
    }

    public VideoSurface getExtraVideoSurface() {
        VideoSurfaceTexture extraVideoSurfaceTexture;
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture == null || (extraVideoSurfaceTexture = videoSurfaceTexture.getExtraVideoSurfaceTexture()) == null) {
            return null;
        }
        return extraVideoSurfaceTexture.getOffScreenSurface();
    }

    public int[] getFovResult() {
        VideoSurfaceTexturePicoInterface videoSurfaceTexturePicoInterface = this.mSurfaceTexturePicoListener;
        if (videoSurfaceTexturePicoInterface != null) {
            return videoSurfaceTexturePicoInterface.getFovResult();
        }
        return null;
    }

    public ImageReader.OnImageAvailableListener getFrameProducer() {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture == null) {
            return null;
        }
        return (ImageReader.OnImageAvailableListener) videoSurfaceTexture.getFrameProducer();
    }

    public Surface getRenderSurface() {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            return videoSurfaceTexture.getRenderSurface();
        }
        return null;
    }

    public Handler getRenderhandler() {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture == null) {
            return null;
        }
        return videoSurfaceTexture.getRenderHandler();
    }

    public boolean isUpdateFrame() {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            return videoSurfaceTexture.isUpdateFrame();
        }
        return false;
    }

    public int attachGLContext() {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture == null) {
            return -1;
        }
        TextureRenderer textureRender = videoSurfaceTexture.getTextureRender();
        this.mTextureRender = textureRender;
        if (textureRender == null) {
            return -1;
        }
        this.mHasGLContextAttached = true;
        return textureRender.handleAttachGLContext();
    }

    private synchronized void releaseTexture() {
        TextureRenderManager manager = TextureRenderManager.getManager();
        if (manager != null && manager.isAsyncRelaseSurfaceTexture() && this.mTexType == 0) {
            this.mReleaseTextureLock.lock();
            VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
            if (videoSurfaceTexture != null) {
                videoSurfaceTexture.releaseOffScreenSurface(false);
                this.mSurfaceTexture = null;
            } else {
                TextureRenderLog.i(this.mTexType, this.TAG, "release is null");
            }
            this.mReleaseTextureLock.unlock();
        } else {
            VideoSurfaceTexture videoSurfaceTexture2 = this.mSurfaceTexture;
            if (videoSurfaceTexture2 != null) {
                videoSurfaceTexture2.releaseOffScreenSurface(false);
                this.mSurfaceTexture = null;
            }
        }
    }

    @Override // android.view.Surface
    public void release() {
        TextureRenderLog.i(this.mTexType, this.TAG, com.xiaomi.push.BuildConfig.BUILD_TYPE);
        super.release();
        this.mRenderChecker.stop();
        releaseTexture();
        synchronized (this.mHandlerObject) {
            this.mDrawFrameListener = null;
            this.mNotifyHandler = null;
            ArrayList<OnErrorListener> arrayList = this.mErrorListeners;
            if (arrayList != null) {
                arrayList.clear();
            }
            ArrayList<OnErrorListenerExt> arrayList2 = this.mErrorListenerExts;
            if (arrayList2 != null) {
                arrayList2.clear();
            }
        }
    }

    public void setOnDrawFrameListener(OnDrawFrameListener onDrawFrameListener) {
        this.mDrawFrameListener = onDrawFrameListener;
    }

    public void setOnExtraSurfaceDrawListener(OnExtraSurfaceDrawListener onExtraSurfaceDrawListener) {
        this.mExtraSurfaceDrawFrameListener = onExtraSurfaceDrawListener;
    }

    public void setOnHeadposeChangedListener(OnHeadposeChangedListener onHeadposeChangedListener) {
        this.mHeadposeChangedListener = onHeadposeChangedListener;
    }

    public void setOnSetSurfaceListener(OnSetSurfaceListener onSetSurfaceListener) {
        this.mOnSetSurfaceListener = onSetSurfaceListener;
    }

    public long getLongOption(int i) {
        return getLongOption(i, -1);
    }

    public String getStringOption(int i) {
        return getStringOption(i, -1);
    }

    public void ignoreSRResolutionCheck(boolean z) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.ignoreSRResolutionCheck(z);
        }
    }

    public void resetSurface(Surface surface) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.resetSurface(surface);
        }
    }

    public void setEffect(Bundle bundle) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.setEffect(bundle);
        }
    }

    public void setIsPicoVRScene(boolean z) {
        VideoSurfaceTexturePicoInterface videoSurfaceTexturePicoInterface = this.mSurfaceTexturePicoListener;
        if (videoSurfaceTexturePicoInterface != null) {
            videoSurfaceTexturePicoInterface.setIsPicoVRScene(z);
        }
    }

    public void setNoRenderListener(OnNoRenderListener onNoRenderListener) {
        this.mRenderChecker.setListener(onNoRenderListener);
    }

    public void setSuperResolutionMode(int i) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.setSuperResolutionMode(i);
        }
    }

    public void updatePicoTextureObjMap(HashMap<Integer, PicoTextureObj> map) {
        VideoSurfaceTexturePicoInterface videoSurfaceTexturePicoInterface = this.mSurfaceTexturePicoListener;
        if (videoSurfaceTexturePicoInterface != null) {
            videoSurfaceTexturePicoInterface.updatePicoTextureObj(map);
        }
    }

    public Object getOption(Bundle bundle) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            return videoSurfaceTexture.getOption(bundle);
        }
        return null;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            return videoSurfaceTexture.onTouchEvent(motionEvent);
        }
        return false;
    }

    public void pause(boolean z) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.pause(z, true);
        }
    }

    public void setFrameRenderChecker(RenderCheckDispatcher renderCheckDispatcher) {
        if (renderCheckDispatcher != null) {
            renderCheckDispatcher.setEnabled(this.mEnableNoRenderCheck);
        }
        this.mCheckDispatcher = renderCheckDispatcher;
        this.mRenderChecker.setCheckDispatcher(renderCheckDispatcher);
    }

    public void setLooper(Looper looper) {
        if (looper != null) {
            TransmitHandler transmitHandler = new TransmitHandler(looper, this);
            QmiHandler.setName2(transmitHandler, "VideoSurface_setLooper_mNotifyHandler");
            this.mNotifyHandler = transmitHandler;
        }
    }

    public int getIntOption(int i) {
        if (i != 133) {
            return getIntOption(i, -1);
        }
        return this.mRenderDevice;
    }

    public void setOnErrorListener(OnErrorListener onErrorListener) {
        if (this.mErrorListeners == null) {
            this.mErrorListeners = new ArrayList<>();
        }
        if (!this.mErrorListeners.contains(onErrorListener)) {
            this.mErrorListeners.add(onErrorListener);
        }
    }

    public void setOnErrorListenerExt(OnErrorListenerExt onErrorListenerExt) {
        if (this.mErrorListenerExts == null) {
            this.mErrorListenerExts = new ArrayList<>();
        }
        if (!this.mErrorListenerExts.contains(onErrorListenerExt)) {
            this.mErrorListenerExts.add(onErrorListenerExt);
        }
    }

    public void updateRenderSurface(Surface surface) {
        VideoSurfaceTexture videoSurfaceTexture;
        OnSetSurfaceListener onSetSurfaceListener = this.mOnSetSurfaceListener;
        if ((onSetSurfaceListener == null || onSetSurfaceListener.onSetSurface(this, surface) <= 0) && (videoSurfaceTexture = this.mSurfaceTexture) != null) {
            videoSurfaceTexture.updateSurface(surface);
        }
    }

    public VideoSurface(VideoSurfaceTexture videoSurfaceTexture) {
        super(videoSurfaceTexture);
        this.mTexType = -1;
        this.mQuatW = 1.0f;
        this.mRenderDevice = -1;
        this.TAG = TextureRenderLog.getLogTag(this);
        init(videoSurfaceTexture, false);
        this.mReleaseTextureLock = new ReentrantLock();
    }

    public int drawImage(Bitmap bitmap) throws Surface.OutOfResourcesException, IllegalArgumentException {
        VideoSurfaceTexture videoSurfaceTexture;
        if (bitmap != null && !bitmap.isRecycled() && (videoSurfaceTexture = this.mSurfaceTexture) != null) {
            videoSurfaceTexture.setDefaultBufferSize(bitmap.getWidth(), bitmap.getHeight());
            updateTexDimension(bitmap.getWidth(), bitmap.getHeight());
            Canvas canvasLockCanvas = lockCanvas(null);
            canvasLockCanvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            unlockCanvasAndPost(canvasLockCanvas);
            return 0;
        }
        TextureRenderLog.e(this.mTexType, this.TAG, "drawImage error");
        return -1;
    }

    public float getFloatOption(int i) {
        switch (i) {
            case 112:
                return this.mQuatX;
            case 113:
                return this.mQuatY;
            case 114:
                return this.mQuatZ;
            case 115:
                return this.mQuatW;
            default:
                return getFloatOption(i, -1);
        }
    }

    public boolean com_ss_texturerender_VideoSurface_fork_by_async_handleMessage(Message message) {
        VideoSurfaceTexture videoSurfaceTexture;
        switch (message.what) {
            case 4096:
                if (this.mDrawFrameListener != null && (videoSurfaceTexture = this.mSurfaceTexture) != null) {
                    int i = message.arg1;
                    int serial = videoSurfaceTexture.getSerial();
                    if (i != serial) {
                        int i2 = this.mTexType;
                        String str = this.TAG;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("serial change :");
                        sb.append(i);
                        sb.append(", ");
                        sb.append(serial);
                        TextureRenderLog.i(i2, str, StringBuilderCache.release(sb));
                        break;
                    } else {
                        Bundle data = message.getData();
                        long j = data.getLong("timeStamp");
                        if (data.getParcelable("surface") == null) {
                            this.mQuatX = data.getFloat("quaternion_x");
                            this.mQuatY = data.getFloat("quaternion_y");
                            this.mQuatZ = data.getFloat("quaternion_z");
                            this.mQuatW = data.getFloat("quaternion_w");
                            OnDrawFrameListener onDrawFrameListener = this.mDrawFrameListener;
                            if (onDrawFrameListener != null) {
                                onDrawFrameListener.onDraw(j);
                                break;
                            }
                        } else {
                            Surface surface = (Surface) data.getParcelable("surface");
                            OnExtraSurfaceDrawListener onExtraSurfaceDrawListener = this.mExtraSurfaceDrawFrameListener;
                            if (onExtraSurfaceDrawListener != null) {
                                onExtraSurfaceDrawListener.onExtraSurfaceDraw(surface, j);
                                break;
                            }
                        }
                    }
                }
                break;
            case MessageConstant.MessageType.MESSAGE_NOTIFICATION /* 4097 */:
                if (this.mSurfaceTexture != null) {
                    int i3 = message.arg1;
                    int i4 = message.arg2;
                    String string = message.obj.toString();
                    ArrayList<OnErrorListener> arrayList = this.mErrorListeners;
                    if (arrayList != null) {
                        Iterator<OnErrorListener> it = arrayList.iterator();
                        while (it.hasNext()) {
                            it.next().onError(i3);
                        }
                    }
                    ArrayList<OnErrorListenerExt> arrayList2 = this.mErrorListenerExts;
                    if (arrayList2 != null) {
                        Iterator<OnErrorListenerExt> it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            it2.next().onError(i3, i4, string);
                        }
                        break;
                    }
                }
                break;
            case MessageConstant.MessageType.MESSAGE_APP /* 4098 */:
                if (this.mHeadposeChangedListener != null && this.mSurfaceTexture != null) {
                    Bundle data2 = message.getData();
                    this.mQuatX = data2.getFloat("quaternion_x");
                    this.mQuatY = data2.getFloat("quaternion_y");
                    this.mQuatZ = data2.getFloat("quaternion_z");
                    float f = data2.getFloat("quaternion_w");
                    this.mQuatW = f;
                    OnHeadposeChangedListener onHeadposeChangedListener = this.mHeadposeChangedListener;
                    if (onHeadposeChangedListener != null) {
                        onHeadposeChangedListener.onHeadposeChanged(new Quaternion(this.mQuatX, this.mQuatY, this.mQuatZ, f));
                        break;
                    }
                }
                break;
        }
        return true;
    }

    public void setDefaultSize(int i, int i2) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.setDefaultBufferSize(i, i2);
        }
    }

    public void setExtraRenderSurface(Surface surface, int i) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.setExtraSurface(surface, i);
        }
    }

    public void setFloatOption(int i, float f) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.setOption(i, f);
        }
    }

    public void setObjectOption(int i, Object obj) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.setOption(i, obj);
        }
    }

    public float getFloatOption(int i, int i2) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            return videoSurfaceTexture.getFloatOption(i, i2);
        }
        return 0.0f;
    }

    public int getIntOption(int i, int i2) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            return videoSurfaceTexture.getIntOption(i, i2);
        }
        return -1;
    }

    public long getLongOption(int i, int i2) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            return videoSurfaceTexture.getLongOption(i, i2);
        }
        return -1L;
    }

    public Bitmap saveFrame(Bundle bundle, SaveFrameCallback saveFrameCallback) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture == null) {
            return null;
        }
        return videoSurfaceTexture.saveFrame(bundle, saveFrameCallback);
    }

    public boolean supportProcessResolution(int i, int i2) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture == null) {
            return false;
        }
        return videoSurfaceTexture.supportProcessResolution(i, i2);
    }

    public void updateTexDimension(int i, int i2) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.updateTexDimension(i, i2);
            videoSurfaceTexture.mNeedCheckGeome = true;
        }
    }

    public VideoSurface(VideoSurfaceTexture videoSurfaceTexture, boolean z) {
        super(videoSurfaceTexture);
        this.mTexType = -1;
        this.mQuatW = 1.0f;
        this.mRenderDevice = -1;
        this.TAG = TextureRenderLog.getLogTag(this);
        init(videoSurfaceTexture, z);
        this.mReleaseTextureLock = new ReentrantLock();
    }

    public int drawFrame(HardwareBuffer hardwareBuffer, int[] iArr) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture == null) {
            return -1;
        }
        TextureRenderer textureRenderer = this.mTextureRender;
        if (textureRenderer != null && this.mHasGLContextAttached) {
            return textureRenderer.handleHardwareBufferDirectly(videoSurfaceTexture, hardwareBuffer, iArr);
        }
        videoSurfaceTexture.onFrameAvailable(hardwareBuffer, iArr);
        return 0;
    }

    public String getStringOption(int i, int i2) {
        if (i != 119) {
            VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
            if (videoSurfaceTexture != null) {
                return videoSurfaceTexture.getStringOption(i, i2);
            }
            return "";
        }
        return "3.236.3";
    }

    public void setSurfaceDimensions(int i, int i2) {
        this.mSurfaceWidth = i;
        this.mSurfaceHeight = i2;
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.mNeedCheckGeome = true;
        }
        int i3 = this.mTexType;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSurfaceDimensions,W:");
        sb.append(i);
        sb.append(",H:");
        sb.append(i2);
        TextureRenderLog.d(i3, str, StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void init(VideoSurfaceTexture videoSurfaceTexture, boolean z) {
        this.mSurfaceTexture = videoSurfaceTexture;
        if (z) {
            this.mSurfaceTexturePicoListener = (VideoSurfaceTexturePicoInterface) videoSurfaceTexture;
        }
        if (videoSurfaceTexture != 0) {
            this.mTexType = videoSurfaceTexture.texType();
        }
        if (Looper.myLooper() != null) {
            TransmitHandler transmitHandler = new TransmitHandler(this);
            QmiHandler.setName2(transmitHandler, "VideoSurface_init_mNotifyHandler");
            this.mNotifyHandler = transmitHandler;
        } else {
            TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
            QmiHandler.setName2(transmitHandler2, "VideoSurface_init_mNotifyHandler");
            this.mNotifyHandler = transmitHandler2;
        }
        this.mHandlerObject = new Object();
        this.mMsgObjectBundle = new Bundle();
        this.mRenderChecker = new FrameRenderChecker(this.mCheckDispatcher, videoSurfaceTexture);
    }

    @Override // com.ss.texturerender.VideoSurfaceTexture.TextureDrawCallback
    public void onTextureUpdate(int i, long j) {
        if (this.mDrawFrameListener == null) {
            return;
        }
        synchronized (this.mHandlerObject) {
            Message messageObtainMessage = this.mNotifyHandler.obtainMessage(4096);
            this.mMsgObjectBundle.putLong("timeStamp", j);
            messageObtainMessage.arg1 = i;
            messageObtainMessage.setData(this.mMsgObjectBundle);
            messageObtainMessage.sendToTarget();
        }
    }

    public void setIntOption(int i, int i2) {
        boolean z = true;
        if (i != 1) {
            if (i != 133) {
                if (i != 33) {
                    if (i != 34) {
                        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
                        if (videoSurfaceTexture != null) {
                            videoSurfaceTexture.setOption(i, i2);
                            return;
                        }
                        return;
                    }
                    if (i2 != 1) {
                        z = false;
                    }
                    this.mEnableNoRenderCheck = z;
                    RenderCheckDispatcher renderCheckDispatcher = this.mCheckDispatcher;
                    if (renderCheckDispatcher == null) {
                        return;
                    }
                    renderCheckDispatcher.setEnabled(z);
                    return;
                }
                if (i2 == 1) {
                    this.mRenderChecker.start();
                    return;
                } else {
                    this.mRenderChecker.stop();
                    return;
                }
            }
            if (this.mRenderDevice == 1) {
                return;
            }
            this.mRenderDevice = i2;
            int i3 = this.mTexType;
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("render device:");
            sb.append(this.mRenderDevice);
            TextureRenderLog.i(i3, str, StringBuilderCache.release(sb));
            return;
        }
        VideoSurfaceTexture videoSurfaceTexture2 = this.mSurfaceTexture;
        if (videoSurfaceTexture2 == null) {
            return;
        }
        videoSurfaceTexture2.updateVideoState(i2);
    }

    public void frameMetaCallback(long j, long j2, Map<Integer, String> map) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.frameMetaCallback(j, j2, map);
        }
    }

    /* loaded from: classes4.dex */
    public static class OnErrorListenerExt {
        public void onError(int i, int i2, String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("OnErrorListenerExt (default impl) onError reason=");
            sb.append(i);
            sb.append(" type=");
            sb.append(i2);
            sb.append(" msg=");
            sb.append(str);
            TextureRenderLog.i(-1, "VideoSurface", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.texturerender.VideoSurfaceTexture.TextureErrorCallback
    public void onTextureRenderError(int i, int i2, String str) {
        ArrayList<OnErrorListenerExt> arrayList;
        ArrayList<OnErrorListener> arrayList2 = this.mErrorListeners;
        if ((arrayList2 == null || arrayList2.isEmpty()) && ((arrayList = this.mErrorListenerExts) == null || arrayList.isEmpty())) {
            return;
        }
        synchronized (this.mHandlerObject) {
            this.mNotifyHandler.obtainMessage(MessageConstant.MessageType.MESSAGE_NOTIFICATION, i, i2, str).sendToTarget();
        }
    }

    @Override // com.ss.texturerender.VideoSurfaceTexture.TextureDrawCallback
    public void onTextureUpdate(int i, Surface surface, long j) {
        if (this.mDrawFrameListener == null) {
            return;
        }
        synchronized (this.mHandlerObject) {
            Message messageObtainMessage = this.mNotifyHandler.obtainMessage(4096);
            Bundle bundle = new Bundle();
            bundle.putLong("timeStamp", j);
            bundle.putParcelable("surface", surface);
            messageObtainMessage.arg1 = i;
            messageObtainMessage.setData(bundle);
            messageObtainMessage.sendToTarget();
        }
    }

    public void updateVRQuaternion(float f, float f2, float f3, float f4) {
        PicoQuaternion.updateVRCameraForaward(f, f2, f3, f4);
    }

    public void setSuperResolutionInitConfig(int i, String str, String str2, String str3) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.setSuperResolutionConfig(i, str, str2, str3, 0, 0, null);
        }
    }

    public void updateVRQuaternion(float f, float f2, float f3, float f4, int i) {
        PicoQuaternion.updateVRQuaternion(f, f2, f3, f4, i);
    }

    public void onHeadposeChanged(int i, float f, float f2, float f3, float f4) {
        if (this.mHeadposeChangedListener == null) {
            return;
        }
        synchronized (this.mHandlerObject) {
            Message messageObtainMessage = this.mNotifyHandler.obtainMessage(MessageConstant.MessageType.MESSAGE_APP);
            this.mMsgObjectBundle.putFloat("quaternion_x", f);
            this.mMsgObjectBundle.putFloat("quaternion_y", f2);
            this.mMsgObjectBundle.putFloat("quaternion_z", f3);
            this.mMsgObjectBundle.putFloat("quaternion_w", f4);
            messageObtainMessage.arg1 = i;
            messageObtainMessage.setData(this.mMsgObjectBundle);
            messageObtainMessage.sendToTarget();
        }
    }

    @Override // com.ss.texturerender.VideoSurfaceTexture.TextureDrawCallback
    public void onTextureUpdate(int i, float f, float f2, float f3, float f4) {
        if (this.mDrawFrameListener == null) {
            return;
        }
        synchronized (this.mHandlerObject) {
            Message messageObtainMessage = this.mNotifyHandler.obtainMessage(4096);
            this.mMsgObjectBundle.putFloat("quaternion_x", f);
            this.mMsgObjectBundle.putFloat("quaternion_y", f2);
            this.mMsgObjectBundle.putFloat("quaternion_z", f3);
            this.mMsgObjectBundle.putFloat("quaternion_w", f4);
            messageObtainMessage.arg1 = i;
            messageObtainMessage.setData(this.mMsgObjectBundle);
            messageObtainMessage.sendToTarget();
        }
    }

    public void setSuperResolutionInitConfig(int i, String str, String str2, String str3, int i2, int i3) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.setSuperResolutionConfig(i, str, str2, str3, i2, i3, null);
        }
    }

    public void updateVRQuaternion(float f, float f2, float f3, float f4, int i, int[] iArr, int i2) {
        PicoQuaternion.updateVRQuaternion(f, f2, f3, f4, i);
        PicoQuaternion.updateVRSubIndex(iArr, i2);
    }

    public void setSuperResolutionInitConfig(int i, String str, String str2, String str3, int i2, int i3, String str4) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.setSuperResolutionConfig(i, str, str2, str3, i2, i3, str4);
        }
    }
}
