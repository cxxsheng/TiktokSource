package com.ss.android.ttve.mediacodec;

import X.C1763350vsY;
import X.C1765120vvP;
import X.C1765170vvU;
import X.C1783780wPV;
import X.C1783810wPY;
import X.C2387691ISe;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.media.Image;
import android.media.ImageReader;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.opengl.EGL14;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Build;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.Range;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.common.TEImageUtils;
import com.ss.android.ttve.common.TESharedContext;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateOnFrameAvailableListener;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.vesdk.VEConfigCenter;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public class TEMediaCodecDecoder implements SurfaceTexture.OnFrameAvailableListener, ImageReader.OnImageAvailableListener {
    public static int file_count = 0;
    public static int sDequeueOutputTimeoutUs = 10000;
    public static int sPendingInputBufferThreshold = 5;
    public DelegateOnFrameAvailableListener _d_p;
    public boolean mIs10bit;
    public Handler m_MediaCodechandler;
    public int m_bGlobalDecoderPoolOption;
    public boolean m_bNeedConfigure;
    public boolean m_bUseImageReader;
    public ByteBuffer m_codecSpecificData;
    public ByteBuffer m_extraDataBuf;
    public MediaFormat m_format;
    public int m_iFps;
    public int m_iHeight;
    public int m_iOutputHeight;
    public int m_iOutputWidth;
    public int m_iRotateDegree;
    public int m_iWidth;
    public long m_nativeHandler;
    public Surface m_surface;
    public SurfaceTexture m_surfaceTexture;
    public static Object mCodecListLock = new Object();
    public static ArrayList<MediaCodecInfo> mVideoHWDecoderCodecs = new ArrayList<>();
    public static boolean mIsByteVC1Blocklist = false;
    public static boolean m_useCreateDecoderByName = true;
    public static volatile boolean sDequeueHWDecodeInputBufferOpt = true;
    public static boolean sHWDecodeSupportRtAndOr = false;
    public String VIDEO_MIME_TYPE = "video/avc";
    public int m_iCodecID = 28;
    public int[] m_surfaceTexID = new int[1];
    public int m_pageMode = -1;
    public MediaCodec.BufferInfo m_bufferInfo = new MediaCodec.BufferInfo();
    public MediaCodec m_decoder = null;
    public volatile boolean m_decoderStarted = false;
    public final Object m_frameSyncObject = new Object();
    public boolean m_frameAvailable = false;
    public volatile long m_timestampOfLastDecodedFrame = Long.MIN_VALUE;
    public volatile long m_timestampOfCurTexFrame = Long.MIN_VALUE;
    public volatile boolean m_inputBufferQueued = false;
    public volatile int m_pendingInputFrameCount = 0;
    public volatile boolean m_sawInputEOS = false;
    public volatile boolean m_sawOutputEOS = false;
    public OESTextureRender m_textureRender = null;
    public TESharedContext m_sharedContext = null;
    public C1783780wPV m_eglStateSaver = null;
    public HandlerThread m_handleThread = new PthreadHandlerThreadV2("VE-MediaCodecHandler");
    public HandlerThread mReaderHandlerThread = null;
    public ImageReader mImageReader = null;
    public Image mImage = null;
    public VEFrame mConvertFrame = null;
    public VEFrame mScaleFrame = null;
    public final long MAX_SLEEP_MS = 0;
    public final int MAX_DELAY_COUNT = 10;
    public int m_iCurCount = 0;
    public boolean m_needSendPacketAgain = false;
    public volatile boolean m_awaitNewImageSuccess = false;
    public int m_indexOfOutputBuffer = -1;
    public volatile boolean m_bReEnableOpt = false;
    public ConditionVariable m_ReEncodeOptCV = new ConditionVariable(true);
    public C1783810wPY m_renderParam = new C1783810wPY();
    public int mMinCompressionRatio = 1;
    public boolean m_bHWOverload = false;
    public final float Max_Playback_Speed = 4.0f;
    public final float Normal_Video_Fps = 30.0f;

    public static boolean codecNeedsFlushWorkaround(String str) {
        return false;
    }

    private native boolean nativeOnFrameAvailable(long j, ByteBuffer byteBuffer, int i);

    public static void setHWDecodeBoolConfigFromNative(String str, boolean z) {
    }

    public static void setHWDecodeIntConfigFromNative(String str, int i) {
    }

    private boolean isNeedSendPacketAgain() {
        return this.m_needSendPacketAgain;
    }

    public C1783810wPY getRenderParam() {
        return this.m_renderParam;
    }

    private boolean IsValid() {
        if (this.m_decoder != null) {
            return true;
        }
        return false;
    }

    private int restartDecoder() {
        stopDecoder();
        return startDecoder();
    }

    public int getOESTexture() {
        return this.m_surfaceTexID[0];
    }

    private void deleteTexture() {
        int[] iArr = this.m_surfaceTexID;
        if (iArr[0] != 0) {
            GLES20.glDeleteTextures(1, iArr, 0);
            this.m_surfaceTexID[0] = 0;
        }
    }

    public static boolean isSupportByteVC10bit() {
        return isSupportFormat("video/hevc", 2, 16384);
    }

    public int closeDecoder() {
        C1765120vvP.LJIIIIZZ("TEMediaCodecDecoder", "closeHwDecoder");
        stopDecoder();
        deleteTexture();
        return 0;
    }

    public void signalReEncodeOptCV() {
        if (!this.m_bReEnableOpt) {
            return;
        }
        this.m_ReEncodeOptCV.open();
        C1765120vvP.LIZ("TEMediaCodecDecoder", "signalReEncodeOptCV...");
    }

    private int createTexture() {
        GLES20.glGenTextures(1, this.m_surfaceTexID, 0);
        int i = this.m_surfaceTexID[0];
        if (i <= 0) {
            C1765120vvP.LIZJ("TEMediaCodecDecoder", "createTexture failed");
            return 0;
        }
        GLES20.glBindTexture(36197, i);
        GLES20.glTexParameterf(36197, 10241, 9728.0f);
        GLES20.glTexParameterf(36197, 10240, 9729.0f);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        return this.m_surfaceTexID[0];
    }

    public static int getMaxMediaCodecVideoDecoderCount() {
        MediaCodecInfo mediaCodecInfo21 = getMediaCodecInfo21("video/avc");
        if (mediaCodecInfo21 == null) {
            C1765120vvP.LIZJ("TEMediaCodecDecoder", "MediaCodecInfo is null!");
            return -2;
        }
        int maxSupportedInstances = mediaCodecInfo21.getCapabilitiesForType("video/avc").getMaxSupportedInstances();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getMaxMediaCodecVideoDecoderCount ");
        sb.append(maxSupportedInstances);
        C1765120vvP.LJI("TEMediaCodecDecoder", StringBuilderCache.release(sb));
        return maxSupportedInstances;
    }

    private boolean isHarmonyOS() {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.huawei.system.BuildEx");
            return "harmony".equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getOsBrand", new Class[0]), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[0]));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttve.mediacodec.TEMediaCodecDecoder", "isHarmonyOS", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    private boolean isMtkByteVC1BlockList() {
        String lowerCase = Build.HARDWARE.toLowerCase(Locale.US);
        if (!lowerCase.startsWith("mt6763") && !lowerCase.startsWith("mt6757") && !lowerCase.startsWith("mt6739") && !lowerCase.startsWith("mt6750")) {
            return false;
        }
        return true;
    }

    private boolean isHisiByteVC1BlockList() {
        String property = getProperty("ro.board.platform", null);
        if (Build.VERSION.SDK_INT != 26 || property == null) {
            return false;
        }
        if (!property.startsWith("kirin960") && !property.startsWith("hi3660")) {
            return false;
        }
        try {
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttve.mediacodec.TEMediaCodecDecoder", "isHisiByteVC1BlockList", "java/lang/NumberFormatException", ProfileManager.VERSION);
        }
        if (Double.parseDouble(getProperty("ro.config.hw_codec_support", "0.0")) >= 0.18041d) {
            return false;
        }
        return true;
    }

    private int stopDecoder() {
        cleanupDecoder();
        this.m_handleThread.quit();
        HandlerThread handlerThread = this.mReaderHandlerThread;
        if (handlerThread != null) {
            handlerThread.quit();
            this.mReaderHandlerThread = null;
        }
        OESTextureRender oESTextureRender = this.m_textureRender;
        if (oESTextureRender != null) {
            synchronized (oESTextureRender) {
                int i = oESTextureRender.LJ;
                if (i != 0) {
                    GLES20.glDeleteProgram(i);
                    oESTextureRender.LJ = 0;
                }
                int[] iArr = oESTextureRender.LJIIJJI;
                if (iArr[0] != 0) {
                    GLES20.glDeleteFramebuffers(1, iArr, 0);
                }
            }
            this.m_textureRender = null;
        }
        if (VEConfigCenter.getInstance().getValue("veabtest_mediacodec_fix_powervr", false).booleanValue()) {
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, 0, 0);
            GLES20.glBindFramebuffer(36160, 0);
        }
        Surface surface = this.m_surface;
        if (surface != null) {
            surface.release();
            this.m_surface = null;
        }
        SurfaceTexture surfaceTexture = this.m_surfaceTexture;
        if (surfaceTexture != null) {
            TimonTransmit.android_graphics_SurfaceTexture_setOnFrameAvailableListener(surfaceTexture, null);
            this.m_surfaceTexture.release();
            this.m_surfaceTexture = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopDecoder, this: ");
        sb.append(this);
        C1765120vvP.LJI("TEMediaCodecDecoder", StringBuilderCache.release(sb));
        return 0;
    }

    public void cleanupDecoder() {
        C1765120vvP.LJI("TEMediaCodecDecoder", "cleanupDecoder, this: " + this);
        if (this.m_decoder != null) {
            if (this.m_decoderStarted) {
                try {
                    if (this.m_inputBufferQueued) {
                        this.m_decoder.flush();
                        this.m_inputBufferQueued = false;
                    }
                    this.m_decoder.stop();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ttve.mediacodec.TEMediaCodecDecoder", "cleanupDecoder", "java/lang/Exception", ProfileManager.VERSION);
                    C1765120vvP.LIZJ("TEMediaCodecDecoder", "" + e.getMessage());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                this.m_decoderStarted = false;
            }
            this.m_decoder.release();
            this.m_decoder = null;
            this.m_iRotateDegree = 0;
        }
        if (VEConfigCenter.getInstance().getValue("ve_mediacodec_resource_reasonable_distribute", false).booleanValue()) {
            TEMediaCodecResourceManager.freeCodecBlocksSize(this.m_iWidth * this.m_iHeight * this.m_iFps, hashCode());
        }
        this.m_timestampOfLastDecodedFrame = Long.MIN_VALUE;
        this.m_timestampOfCurTexFrame = Long.MIN_VALUE;
        this.m_pendingInputFrameCount = 0;
        this.m_sawInputEOS = false;
        this.m_sawOutputEOS = false;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:28|8|(9:10|(0)|15|30|17|32|18|23|24)(1:16)|14|15|30|17|32|18|23|24) */
    /* JADX WARN: Can't wrap try/catch for region: R(12:7|28|8|(9:10|(0)|15|30|17|32|18|23|24)(1:16)|14|15|30|17|32|18|23|24) */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00b5, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00b6, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, "c.s.a.ttve.mediacodec.TEMediaCodecDecoder", "getMaxBlocksSizePerSecond", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("call ApplogUtils.onEvent method err ");
        r1.append(r2.getMessage());
        X.C1765120vvP.LIZJ("TEMediaCodecDecoder", com.bytedance.memoryx.StringBuilderCache.release(r1));
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00d4, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00d5, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, "c.s.a.ttve.mediacodec.TEMediaCodecDecoder", "getMaxBlocksSizePerSecond", "org/json/JSONException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("report maxBlocksSizePerSecond json err ");
        r1.append(r2.getMessage());
        X.C1765120vvP.LIZJ("TEMediaCodecDecoder", com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int getMaxBlocksSizePerSecond() throws org.json.JSONException, java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ttve.mediacodec.TEMediaCodecDecoder.getMaxBlocksSizePerSecond():int");
    }

    private void onImageFrameAvailable() {
        VEFrame vEFrameCreateYUVPlanFrame;
        if (this.mImage.getFormat() == 35) {
            int width = this.mImage.getWidth();
            int height = this.mImage.getHeight();
            if (this.mImage.getPlanes() != null && this.mImage.getPlanes()[1].getPixelStride() > 1) {
                VEFrame vEFrameCreateYUVPlanFrame2 = VEFrame.createYUVPlanFrame(new C1763350vsY(this.mImage.getPlanes()), width, height, 0, 0L, VEFrame.ETEPixelFormat.TEPixFmt_NV12);
                if (this.mConvertFrame == null) {
                    ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(((width * height) * 3) / 2);
                    byteBufferAllocateDirect.clear();
                    this.mConvertFrame = VEFrame.createByteBufferFrame(byteBufferAllocateDirect, width, height, 0, 0L, VEFrame.ETEPixelFormat.TEPixFmt_YUV420P);
                }
                TEImageUtils.LIZ(vEFrameCreateYUVPlanFrame2, this.mConvertFrame, VEFrame.Operation.OP_CONVERT);
                vEFrameCreateYUVPlanFrame = this.mConvertFrame;
            } else {
                vEFrameCreateYUVPlanFrame = VEFrame.createYUVPlanFrame(new C1763350vsY(this.mImage.getPlanes()), width, height, 0, 0L, VEFrame.ETEPixelFormat.TEPixFmt_YUV420P);
            }
            if (width == this.m_iOutputWidth && height == this.m_iOutputHeight && (vEFrameCreateYUVPlanFrame.getFrame() instanceof VEFrame.ByteBufferFrame)) {
                ByteBuffer byteBuffer = ((VEFrame.ByteBufferFrame) vEFrameCreateYUVPlanFrame.getFrame()).getByteBuffer();
                nativeOnFrameAvailable(this.m_nativeHandler, byteBuffer, byteBuffer.remaining());
                return;
            }
            if (this.mScaleFrame == null) {
                ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(((this.m_iOutputWidth * this.m_iOutputHeight) * 3) / 2);
                byteBufferAllocateDirect2.clear();
                this.mScaleFrame = VEFrame.createByteBufferFrame(byteBufferAllocateDirect2, this.m_iOutputWidth, this.m_iOutputHeight, 0, 0L, VEFrame.ETEPixelFormat.TEPixFmt_YUV420P);
            }
            if (this.m_iWidth == this.m_iOutputWidth && this.m_iHeight == this.m_iOutputHeight) {
                TEImageUtils.LIZ(vEFrameCreateYUVPlanFrame, this.mScaleFrame, VEFrame.Operation.OP_COPY);
            } else {
                TEImageUtils.LIZ(vEFrameCreateYUVPlanFrame, this.mScaleFrame, VEFrame.Operation.OP_SCALE);
            }
            ByteBuffer byteBuffer2 = ((VEFrame.ByteBufferFrame) this.mScaleFrame.getFrame()).getByteBuffer();
            nativeOnFrameAvailable(this.m_nativeHandler, byteBuffer2, byteBuffer2.remaining());
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("image format: ");
        sb.append(this.mImage.getFormat());
        C1765120vvP.LIZJ("TEMediaCodecDecoder", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x023c A[PHI: r1
      0x023c: PHI (r1v28 int) = (r1v27 int), (r1v35 int) binds: [B:82:0x0231, B:79:0x022c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0270 A[Catch: JSONException -> 0x0282, Exception -> 0x02c7, TryCatch #0 {JSONException -> 0x0282, blocks: (B:49:0x0173, B:77:0x020e, B:78:0x0218, B:84:0x023d, B:86:0x0270, B:88:0x027c, B:82:0x0231), top: B:102:0x0173, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int configureMediaFormat() {
        /*
            Method dump skipped, instructions count: 745
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ttve.mediacodec.TEMediaCodecDecoder.configureMediaFormat():int");
    }

    private int startDecoder() {
        int iCreateTexture;
        if (IsValid()) {
            C1765120vvP.LIZJ("TEMediaCodecDecoder", "You can't call startDecoder() twice!");
            return -1;
        }
        if (!this.m_bUseImageReader) {
            iCreateTexture = this.m_surfaceTexID[0];
            if (iCreateTexture == 0 && (iCreateTexture = createTexture()) == 0) {
                return -1;
            }
        } else {
            iCreateTexture = 0;
        }
        try {
            if (!this.m_bUseImageReader) {
                this.m_surfaceTexture = new SurfaceTexture(iCreateTexture);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Surface texture with texture (id=");
                sb.append(iCreateTexture);
                sb.append(") has been created.");
                C1765120vvP.LJI("TEMediaCodecDecoder", StringBuilderCache.release(sb));
            }
            ThreadMethodProxy.start(this.m_handleThread);
            TransmitHandler transmitHandler = new TransmitHandler(this.m_handleThread.getLooper());
            QmiHandler.setName2(transmitHandler, "TEMediaCodecDecoder_startDecoder_m_MediaCodechandler");
            TransmitHandler transmitHandler2 = transmitHandler;
            this.m_MediaCodechandler = transmitHandler2;
            if (!this.m_bUseImageReader) {
                TimonTransmit.android_graphics_SurfaceTexture_setOnFrameAvailableListener(this.m_surfaceTexture, this, transmitHandler2);
                this.m_surface = new Surface(this.m_surfaceTexture);
            } else {
                this.mReaderHandlerThread = new PthreadHandlerThreadV2("VE-ImageReaderHandler");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getVideoFramesHW: mReaderHandlerThread = ");
                sb2.append(this.mReaderHandlerThread.getThreadId());
                C1765120vvP.LJI("TEMediaCodecDecoder", StringBuilderCache.release(sb2));
                ThreadMethodProxy.start(this.mReaderHandlerThread);
                TransmitHandler transmitHandler3 = new TransmitHandler(this.mReaderHandlerThread.getLooper());
                QmiHandler.setName2(transmitHandler3, "TEMediaCodecDecoder_startDecoder_readerHandler");
                ImageReader imageReaderNewInstance = ImageReader.newInstance(this.m_iWidth, this.m_iHeight, 35, 2);
                this.mImageReader = imageReaderNewInstance;
                imageReaderNewInstance.setOnImageAvailableListener(this, transmitHandler3);
            }
            if (!this.m_bUseImageReader) {
                OESTextureRender oESTextureRender = new OESTextureRender(this.m_surfaceTexture);
                this.m_textureRender = oESTextureRender;
                C1783780wPV c1783780wPV = this.m_eglStateSaver;
                if (c1783780wPV != null) {
                    oESTextureRender.LJIILJJIL = c1783780wPV.LJ;
                }
                if (VEConfigCenter.getInstance().getValue("ve_enable_opt_hwdecode_moire", false).booleanValue() && oESTextureRender.LJIILJJIL >= 3) {
                    oESTextureRender.LJ = OESTextureRender.LIZ("#extension GL_OES_EGL_image_external : require\nprecision highp float;\nvarying vec2 vTextureCoord;\nuniform vec2 uTexelScale;\nuniform vec2 uTexelSrc;\nuniform samplerExternalOES sTexture;\nvec4 texture2DArea(vec2 coord)\n    {\n        vec4 color = vec4(0.0);\n        vec2 p = max(coord * uTexelSrc - 0.5, 0.0);\n        vec2 q = min(p + uTexelScale, uTexelSrc);\n        vec2 r = 1.0 / uTexelSrc;\n        vec2 r2 = r * 0.5;\n        vec2 s = ceil(p);\n        vec2 t = floor(q);\n        vec2 c0 = s - p;\n        vec2 c1 = q - t;\n        float e = 1.5e-2;\n        if (c0.y > e)\n        {\n            vec4 c = vec4(0.0);\n            if (c0.x > e)\n                c += texture2D(sTexture, (s - 1.0) * r + r2) * c0.x;\n            for (float x = s.x; x < t.x; x += 1.0)\n                c += texture2D(sTexture, vec2(x, s.y - 1.0) * r + r2);\n            if (c1.x > e)\n                c += texture2D(sTexture, vec2(t.x, s.y - 1.0) * r + r2) * c1.x;\n            color += c * c0.y;\n        }\n        for (float y = s.y; y < t.y; y += 1.0)\n        {\n            if (c0.x > e)\n                color += texture2D(sTexture, vec2(s.x - 1.0, y) * r + r2) * c0.x;\n            for (float x = s.x; x < t.x; x += 1.0)\n                color += texture2D(sTexture, vec2(x, y) * r + r2);\n            if (c1.x > e)\n                color += texture2D(sTexture, vec2(t.x, y) * r + r2) * c1.x;\n        }\n        if (c1.y > e)\n        {\n            vec4 c = vec4(0.0);\n            if (c0.x > e)\n                c += texture2D(sTexture, vec2(s.x - 1.0, t.y) * r + r2) * c0.x;\n            for (float x = s.x; x < t.x; x += 1.0)\n                c += texture2D(sTexture, vec2(x, t.y) * r + r2);\n            if (c1.x > e)\n                c += texture2D(sTexture, t * r + r2) * c1.x;\n            color += c * c1.y;\n        }\n        return clamp(color / (uTexelScale.x * uTexelScale.y), 0.0, 1.0);\n    }\nvoid main() {\n  if (uTexelScale.x >= 2.0)\n  {\n     gl_FragColor = texture2DArea(vTextureCoord);\n  } else {\n     gl_FragColor = texture2D(sTexture, vTextureCoord);\n  }\n}\n");
                } else {
                    oESTextureRender.LJ = OESTextureRender.LIZ("#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n");
                }
                if (oESTextureRender.LJ == 0) {
                    C1765120vvP.LIZJ("TEMediaCodecDecoder", "failed create program");
                }
                int iGlGetAttribLocation = GLES20.glGetAttribLocation(oESTextureRender.LJ, "aPosition");
                oESTextureRender.LJII = iGlGetAttribLocation;
                if (iGlGetAttribLocation == -1) {
                    C1765120vvP.LIZJ("TEMediaCodecDecoder", "Could not get attrib location for aPosition");
                }
                int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(oESTextureRender.LJ, "aTextureCoord");
                oESTextureRender.LJIIIIZZ = iGlGetAttribLocation2;
                if (iGlGetAttribLocation2 == -1) {
                    C1765120vvP.LIZJ("TEMediaCodecDecoder", "Could not get attrib location for aTextureCoord");
                }
                int iGlGetUniformLocation = GLES20.glGetUniformLocation(oESTextureRender.LJ, "uMVPMatrix");
                oESTextureRender.LJFF = iGlGetUniformLocation;
                if (iGlGetUniformLocation == -1) {
                    C1765120vvP.LIZJ("TEMediaCodecDecoder", "Could not get attrib location for uMVPMatrix");
                }
                oESTextureRender.LJI = GLES20.glGetUniformLocation(oESTextureRender.LJ, "uSTMatrix");
                C1765120vvP.LIZ("TEMediaCodecDecoder", "glGetUniformLocation uSTMatrix");
                if (oESTextureRender.LJI == -1) {
                    C1765120vvP.LJIIIIZZ("TEMediaCodecDecoder", "Could not get attrib location for uSTMatrix");
                }
                if (VEConfigCenter.getInstance().getValue("ve_enable_opt_hwdecode_moire", false).booleanValue() && oESTextureRender.LJIILJJIL >= 3) {
                    int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(oESTextureRender.LJ, "uTexelScale");
                    oESTextureRender.LJIIJ = iGlGetUniformLocation2;
                    if (iGlGetUniformLocation2 == -1) {
                        C1765120vvP.LIZJ("TEMediaCodecDecoder", "Could not get uniform location for uTexelScale");
                    }
                    oESTextureRender.LJIIIZ = GLES20.glGetUniformLocation(oESTextureRender.LJ, "uTexelSrc");
                    if (oESTextureRender.LJIIJ == -1) {
                        C1765120vvP.LIZJ("TEMediaCodecDecoder", "Could not get uniform location for uTexelSrc");
                    }
                    oESTextureRender.LJIIIZ = GLES20.glGetUniformLocation(oESTextureRender.LJ, "uTexelSrc");
                    if (oESTextureRender.LJIIJ == -1) {
                        C1765120vvP.LIZJ("TEMediaCodecDecoder", "Could not get uniform location for uTexelSrc");
                    }
                }
                GLES20.glGenFramebuffers(1, oESTextureRender.LJIIJJI, 0);
                C1765120vvP.LIZ("TEMediaCodecDecoder", "glGenFramebuffers");
            }
            if (setupDecoder(this.VIDEO_MIME_TYPE)) {
                return 0;
            }
            stopDecoder();
            if (this.m_bHWOverload) {
                this.m_bHWOverload = false;
                if (VEConfigCenter.getInstance().getValue("ve_enable_video_reader_hw_overload_fallback_opt", false).booleanValue() || VEConfigCenter.getInstance().getValue("veabtest_aboffline_jy_android", false).booleanValue()) {
                    return -104;
                }
            }
            return -1;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttve.mediacodec.TEMediaCodecDecoder", "startDecoder", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("");
            sb3.append(e.getMessage());
            C1765120vvP.LIZJ("TEMediaCodecDecoder", StringBuilderCache.release(sb3));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            stopDecoder();
            return -1;
        }
    }

    private ByteBuffer getInputBufferByIdx(int i) {
        return this.m_decoder.getInputBuffer(i);
    }

    private void setRenderParam(int i) {
        this.m_renderParam.LIZIZ = i;
    }

    private void setProcessFlag(int i) {
        boolean z = true;
        if ((i & 1) == 0) {
            z = false;
        }
        this.m_bReEnableOpt = z;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        synchronized (this.m_frameSyncObject) {
            if (this.m_frameAvailable) {
                C1765120vvP.LIZ("TEMediaCodecDecoder", "m_frameAvailable already set, frame could be dropped!");
            }
            this.m_frameAvailable = true;
            this.m_frameSyncObject.notifyAll();
        }
    }

    private boolean AwaitNewImage(int i) {
        synchronized (this.m_frameSyncObject) {
            while (!this.m_frameAvailable) {
                try {
                    this.m_frameSyncObject.wait(i);
                    if (!this.m_frameAvailable) {
                        return false;
                    }
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ttve.mediacodec.TEMediaCodecDecoder", "AwaitNewImage", "java/lang/InterruptedException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return false;
                }
            }
            this.m_frameAvailable = false;
            return true;
        }
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public void onImageAvailable(ImageReader imageReader) {
        synchronized (this.m_frameSyncObject) {
            if (this.m_frameAvailable) {
                C1765120vvP.LIZ("TEMediaCodecDecoder", "m_frameAvailable already set, frame could be dropped!");
            }
            Image imageAcquireNextImage = imageReader.acquireNextImage();
            Image image = this.mImage;
            if (image != null) {
                image.close();
            }
            this.mImage = imageAcquireNextImage;
            this.m_frameAvailable = true;
            this.m_frameSyncObject.notifyAll();
        }
    }

    public static class OESTextureRender {
        public final float[] LIZ;
        public final FloatBuffer LIZIZ;
        public final float[] LIZLLL;
        public int LJ;
        public int LJFF;
        public int LJI;
        public int LJII;
        public int LJIIIIZZ;
        public int LJIIIZ;
        public int LJIIJ;
        public int LJIIL;
        public final float[] LIZJ = new float[16];
        public final int[] LJIIJJI = new int[1];
        public TextureMinFilterType LJIILIIL = TextureMinFilterType.UNKNOWN;
        public int LJIILJJIL = 2;

        public enum TextureMinFilterType {
            UNKNOWN,
            NEAREST,
            LINEAR
        }

        public OESTextureRender(SurfaceTexture surfaceTexture) {
            float[] fArr = {-1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};
            this.LIZ = fArr;
            float[] fArr2 = new float[16];
            this.LIZLLL = fArr2;
            FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.LIZIZ = floatBufferAsFloatBuffer;
            floatBufferAsFloatBuffer.put(fArr);
            floatBufferAsFloatBuffer.position(0);
            if (surfaceTexture != null) {
                surfaceTexture.getTransformMatrix(fArr2);
            } else {
                Matrix.setIdentityM(fArr2, 0);
            }
        }

        public static int LIZ(String str) {
            int iLIZJ;
            int iLIZJ2 = LIZJ(35633, "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n");
            if (iLIZJ2 == 0 || (iLIZJ = LIZJ(35632, str)) == 0) {
                return 0;
            }
            int iGlCreateProgram = GLES20.glCreateProgram();
            if (iGlCreateProgram == 0) {
                C1765120vvP.LIZJ("TEMediaCodecDecoder", "Could not create program");
            }
            GLES20.glAttachShader(iGlCreateProgram, iLIZJ2);
            GLES20.glAttachShader(iGlCreateProgram, iLIZJ);
            GLES20.glLinkProgram(iGlCreateProgram);
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
            if (iArr[0] != 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Could not link program: ");
                sb.append(GLES20.glGetProgramInfoLog(iGlCreateProgram));
                C1765120vvP.LIZJ("TEMediaCodecDecoder", StringBuilderCache.release(sb));
                GLES20.glDeleteProgram(iGlCreateProgram);
                return 0;
            }
            return iGlCreateProgram;
        }

        public static int LIZJ(int i, String str) {
            int iGlCreateShader = GLES20.glCreateShader(i);
            GLES20.glShaderSource(iGlCreateShader, str);
            GLES20.glCompileShader(iGlCreateShader);
            int[] iArr = new int[1];
            GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
            if (iArr[0] == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Could not compile shader ");
                sb.append(i);
                sb.append(Constants.COLON_SEPARATOR);
                C1765120vvP.LIZJ("TEMediaCodecDecoder", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" ");
                sb2.append(GLES20.glGetShaderInfoLog(iGlCreateShader));
                C1765120vvP.LIZJ("TEMediaCodecDecoder", StringBuilderCache.release(sb2));
                GLES20.glDeleteShader(iGlCreateShader);
                return 0;
            }
            return iGlCreateShader;
        }

        public final void LJ(int i, int i2, int i3, int i4, int i5, int i6) {
            if (i > 0 && i2 > 0 && i4 >= i3 && i6 >= i5 && i6 <= i && i4 <= i2) {
                float[] fArr = this.LIZ;
                float f = i;
                float f2 = (i5 * 1.0f) / f;
                fArr[3] = f2;
                float f3 = i2;
                float f4 = (i3 * 1.0f) / f3;
                fArr[4] = f4;
                float f5 = (i6 * 1.0f) / f;
                fArr[8] = f5;
                fArr[9] = f4;
                fArr[13] = f2;
                float f6 = (i4 * 1.0f) / f3;
                fArr[14] = f6;
                fArr[18] = f5;
                fArr[19] = f6;
                this.LIZIZ.clear();
                FloatBuffer floatBuffer = this.LIZIZ;
                floatBuffer.put(this.LIZ);
                floatBuffer.position(0);
            }
        }

        public final void LIZLLL(int i, int i2, int i3, int i4, int i5, boolean z) {
            float f;
            float f2;
            if (i2 > 0 && i3 > 0 && i4 > 0 && i5 > 0) {
                int i6 = this.LJIIL;
                this.LJIIL = i;
                float[] fArr = new float[16];
                Matrix.setIdentityM(fArr, 0);
                Matrix.rotateM(fArr, 0, i, 0.0f, 0.0f, 1.0f);
                if (z) {
                    Matrix.rotateM(fArr, 0, 180.0f, 1.0f, 0.0f, 0.0f);
                }
                if (Math.abs(i) != 90 && Math.abs(i) != 270) {
                    f = i2;
                } else {
                    f = i3;
                }
                if (Math.abs(i) != 90 && Math.abs(i) != 270) {
                    f2 = i3;
                } else {
                    f2 = i2;
                }
                float f3 = i4;
                float f4 = f3 / f;
                float f5 = i5;
                float f6 = f5 / f2;
                if (f4 <= f6) {
                    f4 = f6;
                }
                Matrix.scaleM(fArr, 0, (i2 / 2.0f) * f4, (i3 / 2.0f) * f4, 1.0f);
                float[] fArr2 = new float[16];
                Matrix.setIdentityM(fArr2, 0);
                Matrix.setLookAtM(fArr2, 0, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f);
                float[] fArr3 = new float[16];
                Matrix.setIdentityM(fArr3, 0);
                Matrix.orthoM(fArr3, 0, (-i4) / 2.0f, f3 / 2.0f, (-i5) / 2.0f, f5 / 2.0f, -2.0f, 2.0f);
                float[] fArr4 = new float[16];
                Matrix.setIdentityM(fArr4, 0);
                Matrix.multiplyMM(fArr4, 0, fArr2, 0, fArr, 0);
                Matrix.setIdentityM(this.LIZJ, 0);
                Matrix.multiplyMM(this.LIZJ, 0, fArr3, 0, fArr4, 0);
                return;
            }
            Matrix.setIdentityM(this.LIZJ, 0);
        }

        public final void LIZIZ(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
            boolean z;
            TextureMinFilterType textureMinFilterType;
            TextureMinFilterType textureMinFilterType2;
            int i8;
            float f;
            GLES20.glViewport(0, 0, i3, i4);
            if (VEConfigCenter.getInstance().getValue("veabtest_mediacodec_fix_powervr", false).booleanValue()) {
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, 0, 0);
                GLES20.glBindFramebuffer(36160, 0);
            }
            OESTextureRender oESTextureRender = this;
            GLES20.glBindFramebuffer(36160, oESTextureRender.LJIIJJI[0]);
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, i6, 0);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
            GLES20.glClear(16640);
            GLES20.glUseProgram(oESTextureRender.LJ);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(36197, i5);
            if (Math.min(i, i2) >= Math.min(i3, i4) * 2) {
                z = true;
            } else {
                z = false;
            }
            if (VEConfigCenter.getInstance().getValue("ve_editor_gbu_size_opt", 0) != 2 && 2 != (VEConfigCenter.getInstance().getValue("ve_enable_odd_display", 0) & 2)) {
                if (VEConfigCenter.getInstance().getValue("ve_enable_opt_hwdecode_moire", false).booleanValue() && oESTextureRender.LJIILJJIL >= 3 && z) {
                    TextureMinFilterType textureMinFilterType3 = oESTextureRender.LJIILIIL;
                    TextureMinFilterType textureMinFilterType4 = TextureMinFilterType.NEAREST;
                    if (textureMinFilterType3 != textureMinFilterType4) {
                        GLES20.glTexParameterf(36197, 10241, 9728.0f);
                        oESTextureRender.LJIILIIL = textureMinFilterType4;
                    }
                }
            } else {
                int i9 = i * i2;
                int i10 = i3 * i4;
                if (i9 == i10 && ((textureMinFilterType2 = oESTextureRender.LJIILIIL) == TextureMinFilterType.UNKNOWN || textureMinFilterType2 == TextureMinFilterType.LINEAR)) {
                    GLES20.glTexParameterf(36197, 10241, 9728.0f);
                    oESTextureRender.LJIILIIL = TextureMinFilterType.NEAREST;
                } else if (i9 != i10 && ((textureMinFilterType = oESTextureRender.LJIILIIL) == TextureMinFilterType.UNKNOWN || textureMinFilterType == TextureMinFilterType.NEAREST)) {
                    if (VEConfigCenter.getInstance().getValue("ve_enable_opt_hwdecode_moire", false).booleanValue() && oESTextureRender.LJIILJJIL >= 3) {
                        if (z) {
                            TextureMinFilterType textureMinFilterType5 = oESTextureRender.LJIILIIL;
                            TextureMinFilterType textureMinFilterType6 = TextureMinFilterType.NEAREST;
                            if (textureMinFilterType5 != textureMinFilterType6) {
                                GLES20.glTexParameterf(36197, 10241, 9728.0f);
                                oESTextureRender.LJIILIIL = textureMinFilterType6;
                            }
                        }
                    } else {
                        GLES20.glTexParameterf(36197, 10241, 9729.0f);
                        oESTextureRender.LJIILIIL = TextureMinFilterType.LINEAR;
                    }
                }
            }
            oESTextureRender.LIZIZ.position(0);
            GLES20.glVertexAttribPointer(oESTextureRender.LJII, 3, 5126, false, 20, (Buffer) oESTextureRender.LIZIZ);
            GLES20.glEnableVertexAttribArray(oESTextureRender.LJII);
            oESTextureRender.LIZIZ.position(3);
            GLES20.glVertexAttribPointer(oESTextureRender.LJIIIIZZ, 2, 5126, false, 20, (Buffer) oESTextureRender.LIZIZ);
            GLES20.glEnableVertexAttribArray(oESTextureRender.LJIIIIZZ);
            int i11 = i7;
            if (VEConfigCenter.getInstance().getValue("ve_enable_hw_decoder_support_rotate", false).booleanValue()) {
                if (VEConfigCenter.getInstance().getValue("ve_enable_hw_decoder_use_surfacetexture_matrix", false).booleanValue()) {
                    i8 = 1;
                    f = 1.0f;
                    oESTextureRender.LIZLLL(i11, i, i2, i3, i4, true);
                } else {
                    i8 = 1;
                    f = 1.0f;
                    oESTextureRender = oESTextureRender;
                    i11 = i11;
                    oESTextureRender.LIZLLL(i11, i, i2, i3, i4, false);
                }
            } else {
                i8 = 1;
                f = 1.0f;
                Matrix.setIdentityM(oESTextureRender.LIZJ, 0);
            }
            GLES20.glUniformMatrix4fv(oESTextureRender.LJFF, i8, false, oESTextureRender.LIZJ, 0);
            GLES20.glUniformMatrix4fv(oESTextureRender.LJI, i8, false, oESTextureRender.LIZLLL, 0);
            if (VEConfigCenter.getInstance().getValue("ve_enable_opt_hwdecode_moire", false).booleanValue() && oESTextureRender.LJIILJJIL >= 3) {
                float f2 = i * f;
                float f3 = i3;
                float f4 = f2 / f3;
                float f5 = i2 * f;
                float f6 = i4;
                float f7 = f5 / f6;
                if (VEConfigCenter.getInstance().getValue("ve_enable_hw_decoder_support_rotate", false).booleanValue() && (Math.abs(i11) == 90 || Math.abs(i11) == 270)) {
                    f4 = f2 / f6;
                    f7 = f5 / f3;
                }
                GLES20.glUniform2f(oESTextureRender.LJIIJ, f4, f7);
                GLES20.glUniform2f(oESTextureRender.LJIIIZ, f2, f5);
            }
            GLES20.glDrawArrays(5, 0, 4);
            GLES20.glDisableVertexAttribArray(oESTextureRender.LJII);
            GLES20.glDisableVertexAttribArray(oESTextureRender.LJIIIIZZ);
            GLES20.glBindTexture(36197, 0);
            GLES20.glBindTexture(3553, 0);
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, 0, 0);
            GLES20.glBindFramebuffer(36160, 0);
            GLES20.glFinish();
        }
    }

    public static MediaCodecInfo getMediaCodecInfo(String str) {
        int codecCount = MediaCodecList.getCodecCount();
        for (int i = 0; i < codecCount; i++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
            if (!codecInfoAt.isEncoder()) {
                String name = codecInfoAt.getName();
                if (!name.startsWith("OMX.google.") && !name.startsWith("OMX.Nvidia.") && !name.equals("OMX.TI.DUCATI1.VIDEO.H264E")) {
                    for (String str2 : codecInfoAt.getSupportedTypes()) {
                        if (str2.equalsIgnoreCase(str)) {
                            return codecInfoAt;
                        }
                    }
                }
            }
        }
        return null;
    }

    public static MediaCodecInfo getMediaCodecInfo21(String str) {
        try {
            MediaCodecInfo[] codecInfos = new MediaCodecList(1).getCodecInfos();
            if (codecInfos != null && codecInfos.length != 0) {
                for (MediaCodecInfo mediaCodecInfo : codecInfos) {
                    if (mediaCodecInfo != null && !mediaCodecInfo.isEncoder()) {
                        String name = mediaCodecInfo.getName();
                        if (!name.startsWith("OMX.google.") && !name.startsWith("OMX.Nvidia.") && !name.equals("OMX.TI.DUCATI1.VIDEO.H264E")) {
                            for (String str2 : mediaCodecInfo.getSupportedTypes()) {
                                if (str2.equalsIgnoreCase(str)) {
                                    return mediaCodecInfo;
                                }
                            }
                        }
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ttve.mediacodec.TEMediaCodecDecoder", "getMediaCodecInfo21", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    private boolean isSupportSize(MediaCodecInfo mediaCodecInfo) {
        Range<Integer> range;
        int i;
        if (mediaCodecInfo == null) {
            return false;
        }
        Range<Integer> supportedWidths = mediaCodecInfo.getCapabilitiesForType(this.VIDEO_MIME_TYPE).getVideoCapabilities().getSupportedWidths();
        Range<Integer> supportedHeights = mediaCodecInfo.getCapabilitiesForType(this.VIDEO_MIME_TYPE).getVideoCapabilities().getSupportedHeights();
        if (((Integer) supportedWidths.getUpper()).intValue() < ((Integer) supportedHeights.getUpper()).intValue()) {
            range = supportedWidths;
        } else {
            range = supportedHeights;
        }
        if (((Integer) supportedWidths.getUpper()).intValue() <= ((Integer) supportedHeights.getUpper()).intValue()) {
            supportedWidths = supportedHeights;
        }
        int i2 = this.m_iWidth;
        int i3 = this.m_iHeight;
        if (i2 < i3) {
            i = i2;
        } else {
            i = i3;
        }
        if (i2 <= i3) {
            i2 = i3;
        }
        if (!range.contains((Range<Integer>) Integer.valueOf(i)) || !supportedWidths.contains((Range<Integer>) Integer.valueOf(i2))) {
            return false;
        }
        return true;
    }

    public int flushDecoder(boolean z) {
        if (this.m_decoder == null) {
            return -3;
        }
        if (z) {
            try {
                if (this.m_sawInputEOS || this.m_sawOutputEOS) {
                    cleanupDecoder();
                    if (setupDecoder(this.VIDEO_MIME_TYPE)) {
                        C1765120vvP.LJIIIIZZ("TEMediaCodecDecoder", "Decoder has been recreated.");
                        return 0;
                    }
                    return -2;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttve.mediacodec.TEMediaCodecDecoder", "flushDecoder", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return -3;
            }
        }
        if (!this.m_inputBufferQueued) {
            return -3;
        }
        if (!z) {
            this.m_timestampOfLastDecodedFrame = Long.MIN_VALUE;
            this.m_timestampOfCurTexFrame = Long.MIN_VALUE;
            this.m_pendingInputFrameCount = 0;
            this.m_sawInputEOS = false;
            this.m_sawOutputEOS = false;
        }
        this.m_decoder.flush();
        this.m_inputBufferQueued = false;
        this.m_pendingInputFrameCount = 0;
        if (VEConfigCenter.getInstance().getValue("ve_mediacodec_resource_reasonable_distribute", false).booleanValue()) {
            TEMediaCodecResourceManager.freeCodecBlocksSize(this.m_iWidth * this.m_iHeight * this.m_iFps, hashCode());
        }
        C1765120vvP.LJI("TEMediaCodecDecoder", "media decoder has been flushed.");
        return 0;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|2|(5:(2:4|(1:6)(0))|7|10|(2:12|(2:14|15)(2:16|(3:18|(2:19|(1:21)(1:28))|(1:23))))|25)(0)|26|7|10|(0)|25) */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002c, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002d, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, "c.s.a.ttve.mediacodec.TEMediaCodecDecoder", "releaseOutBuffer", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r5);
        X.C1765120vvP.LIZJ("TEMediaCodecDecoder", r5.getMessage());
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int releaseOutBuffer(boolean r8) {
        /*
            r7 = this;
            int r0 = r7.m_bGlobalDecoderPoolOption
            java.lang.String r4 = "TEMediaCodecDecoder"
            r6 = 1
            if (r0 <= r6) goto L1f
        L7:
            int r2 = android.opengl.GLES20.glGetError()
            if (r2 == 0) goto L1f
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "before releaseOutBuffer, glError:"
            r1.<init>(r0)
            r1.append(r2)
            java.lang.String r0 = r1.toString()
            X.C1765120vvP.LIZJ(r4, r0)
            goto L7
        L1f:
            int r0 = r7.m_pendingInputFrameCount     // Catch: java.lang.Exception -> L2c
            int r0 = r0 - r6
            r7.m_pendingInputFrameCount = r0     // Catch: java.lang.Exception -> L2c
            android.media.MediaCodec r1 = r7.m_decoder     // Catch: java.lang.Exception -> L2c
            int r0 = r7.m_indexOfOutputBuffer     // Catch: java.lang.Exception -> L2c
            r1.releaseOutputBuffer(r0, r8)     // Catch: java.lang.Exception -> L2c
            goto L42
        L2c:
            r5 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.ttve.mediacodec.TEMediaCodecDecoder"
            java.lang.String r0 = "releaseOutBuffer"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r5)
            java.lang.String r0 = r5.getMessage()
            X.C1765120vvP.LIZJ(r4, r0)
        L42:
            r3 = 0
            if (r8 == 0) goto L7a
            r0 = 500(0x1f4, float:7.0E-43)
            boolean r0 = r7.AwaitNewImage(r0)
            if (r0 != 0) goto L55
            java.lang.String r0 = "release output buffer to surface texture failed!"
            X.C1765120vvP.LIZJ(r4, r0)
            r0 = -103(0xffffffffffffff99, float:NaN)
            return r0
        L55:
            r7.m_awaitNewImageSuccess = r6
            int r0 = r7.m_bGlobalDecoderPoolOption
            if (r0 <= r6) goto L7a
            r0 = 0
        L5c:
            int r2 = android.opengl.GLES20.glGetError()
            if (r2 == 0) goto L75
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "after releaseOutBuffer, glError:"
            r1.<init>(r0)
            r1.append(r2)
            java.lang.String r0 = r1.toString()
            X.C1765120vvP.LIZJ(r4, r0)
            r0 = 1
            goto L5c
        L75:
            if (r0 == 0) goto L7a
            r0 = -105(0xffffffffffffff97, float:NaN)
            return r0
        L7a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ttve.mediacodec.TEMediaCodecDecoder.releaseOutBuffer(boolean):int");
    }

    private boolean setupDecoder(String str) {
        boolean z = true;
        if (VEConfigCenter.getInstance().getValue("ve_mediacodec_resource_reasonable_distribute", false).booleanValue() && !TEMediaCodecResourceManager.tryUseCodecBlocksSize(this.m_iWidth * this.m_iHeight * this.m_iFps, hashCode())) {
            C1765120vvP.LJIIIIZZ("TEMediaCodecDecoder", C1765120vvP.LJ("TEMediaCodecDecoder", "setupDecoder ERROR_HW_OVERLOAD", new C1765170vvU("MaxCodecBlocksSize is", Integer.valueOf(TEMediaCodecResourceManager.getMaxCodecBlocksSize())), new C1765170vvU("UsedCodecBlocksSize is", Integer.valueOf(TEMediaCodecResourceManager.getUsedCodecBlocksSize()))));
            if (TEMediaCodecResourceManager.sHWEncoderStateIsBeforeRunning) {
                C1765120vvP.LJI("TEMediaCodecDecoder", "guarantee HWEncoder strategy");
                return false;
            }
        }
        try {
            if (!m_useCreateDecoderByName) {
                this.m_decoder = MediaCodec.createDecoderByType(str);
            } else {
                String bestCodecName = getBestCodecName(str);
                this.m_decoder = MediaCodec.createByCodecName(bestCodecName);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setupDecoder, codecName = ");
                sb.append(bestCodecName);
                C1765120vvP.LJI("TEMediaCodecDecoder", StringBuilderCache.release(sb));
            }
            C1765120vvP.LJI("TEMediaCodecDecoder", "setupDecoder, m_useCreateDecoderByName = " + m_useCreateDecoderByName);
            Surface surface = this.m_surface;
            if (surface != null) {
                this.m_decoder.configure(this.m_format, surface, (MediaCrypto) null, 0);
            } else {
                this.m_decoder.configure(this.m_format, this.mImageReader.getSurface(), (MediaCrypto) null, 0);
            }
            this.m_decoder.start();
            this.m_decoderStarted = true;
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttve.mediacodec.TEMediaCodecDecoder", "setupDecoder", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("");
            sb2.append(e.getMessage());
            C1765120vvP.LIZJ("TEMediaCodecDecoder", StringBuilderCache.release(sb2));
            if (e.getMessage() == null || !e.getMessage().contains("0xffffec77")) {
                z = false;
            }
            this.m_bHWOverload = z;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            cleanupDecoder();
            return false;
        }
    }

    public String getBestCodecName(String str) {
        int codecCount;
        MediaCodecInfo codecInfoAt;
        String[] supportedTypes;
        C2387691ISe c2387691ISeLIZ;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.equals("video/hevc") && mIsByteVC1Blocklist) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        synchronized (mCodecListLock) {
            boolean z = !mVideoHWDecoderCodecs.isEmpty();
            try {
                if (z) {
                    codecCount = mVideoHWDecoderCodecs.size();
                } else {
                    codecCount = MediaCodecList.getCodecCount();
                }
                for (int i = 0; i < codecCount && (!z || arrayList.isEmpty()); i++) {
                    if (z) {
                        codecInfoAt = mVideoHWDecoderCodecs.get(i);
                    } else {
                        codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                    }
                    String name = codecInfoAt.getName();
                    if (!codecInfoAt.isEncoder() && !name.startsWith("OMX.google") && !name.startsWith("c2.android") && (supportedTypes = codecInfoAt.getSupportedTypes()) != null) {
                        for (String str2 : supportedTypes) {
                            if (!TextUtils.isEmpty(str2)) {
                                if (!z && str2.startsWith("video/")) {
                                    mVideoHWDecoderCodecs.add(codecInfoAt);
                                }
                                if (str2.equalsIgnoreCase(str) && ((name.startsWith("OMX.") || name.startsWith("c2.")) && !name.startsWith("OMX.pv") && !name.startsWith("OMX.ittiam") && !name.contains("ffmpeg") && !name.contains("avcodec") && !name.contains("secure"))) {
                                    name.startsWith("OMX.MTK.");
                                    if (!codecNeedsFlushWorkaround(name) && (c2387691ISeLIZ = C2387691ISe.LIZ(codecInfoAt, str)) != null && c2387691ISeLIZ.LIZIZ != 20) {
                                        arrayList.add(c2387691ISeLIZ);
                                    }
                                }
                            }
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                C2387691ISe c2387691ISe = (C2387691ISe) arrayList.get(0);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C2387691ISe c2387691ISe2 = (C2387691ISe) it.next();
                    if (c2387691ISe2.LIZIZ > c2387691ISe.LIZIZ) {
                        c2387691ISe = c2387691ISe2;
                    }
                }
                return c2387691ISe.LIZ.getName();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttve.mediacodec.TEMediaCodecDecoder", "getBestCodecName", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
    }

    public int getInfoByFlag(long[] jArr, int i) {
        if (i == 1) {
            jArr[0] = this.m_timestampOfLastDecodedFrame;
        } else if (i == 2) {
            jArr[0] = this.m_timestampOfCurTexFrame;
            return 0;
        }
        return 0;
    }

    public static String getProperty(String str, String str2) {
        try {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
                return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(FetchV3Method.METHOD_GET, String.class, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{str, str2});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttve.mediacodec.TEMediaCodecDecoder", "getProperty", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return str2;
            }
        } catch (Throwable unused) {
            return str2;
        }
    }

    public static Bitmap convertTexToBitmap(int i, int i2, int i3) {
        ByteBuffer textureToByteBuffer = readTextureToByteBuffer(i, i2, i3);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(textureToByteBuffer);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static boolean checkHDVideoCanFastImport(int i, int i2, int i3) {
        if (!VEConfigCenter.getInstance().getValue("ve_mediacodec_resource_reasonable_distribute", false).booleanValue()) {
            return false;
        }
        return TEMediaCodecResourceManager.checkCanFastImport(i, i2, i3);
    }

    public static boolean isSupportFormat(String str, int i, int i2) {
        MediaCodecInfo mediaCodecInfo21 = getMediaCodecInfo21(str);
        if (mediaCodecInfo21 == null) {
            C1765120vvP.LIZJ("TEMediaCodecDecoder", "MediaCodecInfo is null!");
            return false;
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : mediaCodecInfo21.getCapabilitiesForType(str).profileLevels) {
            if (codecProfileLevel.profile == i && codecProfileLevel.level >= i2) {
                return true;
            }
        }
        return false;
    }

    public static ByteBuffer readTextureToByteBuffer(int i, int i2, int i3) {
        int[] iArr = new int[1];
        int[] iArr2 = new int[1];
        GLES20.glGetIntegerv(36006, iArr2, 0);
        GLES20.glGenFramebuffers(1, iArr, 0);
        GLES20.glBindFramebuffer(36160, iArr[0]);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i, 0);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i2 * i3 * 4);
        GLES20.glReadPixels(0, 0, i2, i3, 6408, 5121, byteBufferAllocate);
        GLES20.glFinish();
        GLES20.glBindFramebuffer(36160, iArr2[0]);
        GLES20.glDeleteFramebuffers(1, iArr, 0);
        return byteBufferAllocate;
    }

    public static boolean saveFrameToFile(int i, int i2, int i3) {
        Bitmap bitmapConvertTexToBitmap = convertTexToBitmap(i, i2, i3);
        String str = "/data/data/com.lemon.lv/files/2D_" + file_count + "_" + i + ".jpg";
        file_count++;
        File file = new File(str);
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        try {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                bitmapConvertTexToBitmap.compress(Bitmap.CompressFormat.JPEG, 20, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                if (!bitmapConvertTexToBitmap.isRecycled()) {
                    bitmapConvertTexToBitmap.recycle();
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttve.mediacodec.TEMediaCodecDecoder", "saveFrameToFile", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                if (!bitmapConvertTexToBitmap.isRecycled()) {
                    bitmapConvertTexToBitmap.recycle();
                    return false;
                }
                return false;
            }
        } catch (Throwable th) {
            if (!bitmapConvertTexToBitmap.isRecycled()) {
                bitmapConvertTexToBitmap.recycle();
            }
            throw th;
        }
    }

    public int decodeFrameWithoutDraw(byte[] bArr, int i, long j) throws MediaCodec.CryptoException, InterruptedException {
        int iDecodeFrameWithInputOutput = -2;
        if (this.m_decoder == null) {
            return -2;
        }
        if (VEConfigCenter.getInstance().getValue("ve_mediacodec_resource_reasonable_distribute", false).booleanValue() && !TEMediaCodecResourceManager.tryUseCodecBlocksSize(this.m_iWidth * this.m_iHeight * this.m_iFps, hashCode())) {
            C1765120vvP.LIZ("TEMediaCodecDecoder", C1765120vvP.LJ("TEMediaCodecDecoder", "decodeFrameWithoutDraw ERROR_HW_OVERLOAD", new C1765170vvU("MaxCodecBlocksSize is", Integer.valueOf(TEMediaCodecResourceManager.getMaxCodecBlocksSize())), new C1765170vvU("UsedCodecBlocksSize is", Integer.valueOf(TEMediaCodecResourceManager.getUsedCodecBlocksSize()))));
        }
        try {
            iDecodeFrameWithInputOutput = decodeFrameWithInputOutput(bArr, i, j);
            return iDecodeFrameWithInputOutput;
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttve.mediacodec.TEMediaCodecDecoder", "decodeFrameWithoutDraw", "java/lang/IllegalStateException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return iDecodeFrameWithInputOutput;
        }
    }

    public static boolean dumpOESTexture(int i, int i2, int i3) {
        int[] iArr = new int[1];
        int[] iArr2 = new int[1];
        GLES20.glGetIntegerv(36006, iArr2, 0);
        GLES20.glGenFramebuffers(1, iArr, 0);
        GLES20.glViewport(0, 0, i2, i3);
        GLES20.glBindTexture(36197, i);
        GLES20.glBindFramebuffer(36160, iArr[0]);
        GLES20.glFramebufferTexture2D(36160, 36064, 36197, i, 0);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i2 * i3 * 4);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        byteBufferAllocateDirect.position(0);
        GLES20.glReadPixels(0, 0, i2, i3, 6408, 5121, byteBufferAllocateDirect);
        GLES20.glFinish();
        GLES20.glBindFramebuffer(36160, iArr2[0]);
        GLES20.glBindTexture(36197, 0);
        GLES20.glDeleteFramebuffers(1, iArr, 0);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(byteBufferAllocateDirect);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/data/data/com.lemon.lv/files/OES_");
        sb.append(file_count);
        sb.append("_");
        sb.append(i);
        sb.append(".jpg");
        String strRelease = StringBuilderCache.release(sb);
        file_count++;
        File file = new File(strRelease);
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        try {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.compress(Bitmap.CompressFormat.JPEG, 20, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                if (!bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.isRecycled()) {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttve.mediacodec.TEMediaCodecDecoder", "dumpOESTexture", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                if (!bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.isRecycled()) {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                }
                return false;
            }
        } catch (Throwable th) {
            if (!bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.isRecycled()) {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x004c -> B:11:0x0022). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int decodeFrame2Surface(byte[] r20, int r21, long r22) throws android.media.MediaCodec.CryptoException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 831
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ttve.mediacodec.TEMediaCodecDecoder.decodeFrame2Surface(byte[], int, long):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0026  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x004c -> B:11:0x0024). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int decodeFrameWithInputOutput(byte[] r21, int r22, long r23) throws android.media.MediaCodec.CryptoException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 781
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ttve.mediacodec.TEMediaCodecDecoder.decodeFrameWithInputOutput(byte[], int, long):int");
    }

    public void updateAndRenderOES(int i, int i2, int i3, int i4) {
        this.m_iOutputWidth = i2;
        this.m_iOutputHeight = i3;
        this.m_iRotateDegree = i4;
        if (!this.m_bUseImageReader && this.m_eglStateSaver == null) {
            C1783780wPV c1783780wPV = new C1783780wPV();
            this.m_eglStateSaver = c1783780wPV;
            c1783780wPV.LIZJ();
            this.m_textureRender.LJIILJJIL = this.m_eglStateSaver.LJ;
        }
        if (!this.m_bUseImageReader && !EGL14.eglGetCurrentContext().equals(this.m_eglStateSaver.LIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("eglGetCurrentContext = ");
            sb.append(EGL14.eglGetCurrentContext());
            sb.append(" getSavedEGLContext = ");
            sb.append(this.m_eglStateSaver.LIZ);
            C1765120vvP.LJIIIIZZ("TEMediaCodecDecoder", StringBuilderCache.release(sb));
        }
        if (!this.m_sawOutputEOS) {
            C1765120vvP.LIZ("TEMediaCodecDecoder", "Rendering decoded frame to surface texture.");
            if (this.m_awaitNewImageSuccess) {
                this.m_timestampOfCurTexFrame = this.m_bufferInfo.presentationTimeUs;
                if (this.m_bReEnableOpt) {
                    this.m_ReEncodeOptCV.block();
                }
                SurfaceTexture surfaceTexture = this.m_surfaceTexture;
                if (surfaceTexture != null) {
                    surfaceTexture.updateTexImage();
                    if (VEConfigCenter.getInstance().getValue("ve_enable_hw_decoder_use_surfacetexture_matrix", false).booleanValue()) {
                        this.m_surfaceTexture.getTransformMatrix(this.m_textureRender.LIZLLL);
                    }
                }
                if (this.m_bReEnableOpt) {
                    this.m_ReEncodeOptCV.close();
                    this.m_awaitNewImageSuccess = false;
                    return;
                }
                OESTextureRender oESTextureRender = this.m_textureRender;
                if (oESTextureRender != null && i > 0) {
                    oESTextureRender.LIZIZ(this.m_iWidth, this.m_iHeight, this.m_iOutputWidth, this.m_iOutputHeight, this.m_surfaceTexID[0], i, this.m_iRotateDegree);
                }
                if (this.m_bUseImageReader) {
                    onImageFrameAvailable();
                }
                this.m_awaitNewImageSuccess = false;
                return;
            }
            C1765120vvP.LIZJ("TEMediaCodecDecoder", "Render OES to 2D texture failed: m_awaitNewImageSuccess is false!");
            return;
        }
        C1765120vvP.LIZ("TEMediaCodecDecoder", "Render OES to 2D texture failed: m_sawOutputEOS");
    }

    public int decodeFrame(byte[] bArr, int i, long j, int i2, int i3, int i4, int i5) throws MediaCodec.CryptoException, InterruptedException {
        this.m_iOutputWidth = i3;
        this.m_iOutputHeight = i4;
        this.m_iRotateDegree = i5;
        if (!this.m_bUseImageReader && this.m_eglStateSaver == null) {
            C1783780wPV c1783780wPV = new C1783780wPV();
            this.m_eglStateSaver = c1783780wPV;
            c1783780wPV.LIZJ();
        }
        if (!this.m_bUseImageReader && !EGL14.eglGetCurrentContext().equals(this.m_eglStateSaver.LIZ)) {
            this.m_bNeedConfigure = true;
        }
        if (this.m_bNeedConfigure) {
            if (!this.m_bUseImageReader) {
                this.m_eglStateSaver.LIZJ();
            }
            restartDecoder();
            this.m_bNeedConfigure = false;
        }
        int iDecodeFrame2Surface = -2;
        if (this.m_decoder == null) {
            return -2;
        }
        if (VEConfigCenter.getInstance().getValue("ve_mediacodec_resource_reasonable_distribute", false).booleanValue() && !TEMediaCodecResourceManager.tryUseCodecBlocksSize(this.m_iWidth * this.m_iHeight * this.m_iFps, hashCode())) {
            C1765120vvP.LIZ("TEMediaCodecDecoder", C1765120vvP.LJ("TEMediaCodecDecoder", "decodeFrame ERROR_HW_OVERLOAD", new C1765170vvU("MaxCodecBlocksSize is", Integer.valueOf(TEMediaCodecResourceManager.getMaxCodecBlocksSize())), new C1765170vvU("UsedCodecBlocksSize is", Integer.valueOf(TEMediaCodecResourceManager.getUsedCodecBlocksSize()))));
        }
        try {
            iDecodeFrame2Surface = decodeFrame2Surface(bArr, i, j);
            if (iDecodeFrame2Surface == 0) {
                if (this.m_bReEnableOpt) {
                    this.m_ReEncodeOptCV.block();
                }
                SurfaceTexture surfaceTexture = this.m_surfaceTexture;
                if (surfaceTexture != null) {
                    surfaceTexture.updateTexImage();
                    if (VEConfigCenter.getInstance().getValue("ve_enable_hw_decoder_use_surfacetexture_matrix", false).booleanValue()) {
                        this.m_surfaceTexture.getTransformMatrix(this.m_textureRender.LIZLLL);
                    }
                }
                if (this.m_bReEnableOpt) {
                    this.m_ReEncodeOptCV.close();
                    return iDecodeFrame2Surface;
                }
                OESTextureRender oESTextureRender = this.m_textureRender;
                if (oESTextureRender != null && i2 > 0) {
                    oESTextureRender.LIZIZ(this.m_iWidth, this.m_iHeight, this.m_iOutputWidth, this.m_iOutputHeight, this.m_surfaceTexID[0], i2, this.m_iRotateDegree);
                }
                if (this.m_bUseImageReader) {
                    onImageFrameAvailable();
                    return iDecodeFrame2Surface;
                }
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttve.mediacodec.TEMediaCodecDecoder", "decodeFrame", "java/lang/IllegalStateException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return iDecodeFrame2Surface;
    }

    public int setDecoderParams(int i, int i2, int i3, byte[] bArr, int i4, int i5, int i6, int i7) {
        this.m_iWidth = i;
        this.m_iHeight = i2;
        this.m_iFps = i3;
        this.m_iOutputWidth = i5;
        this.m_iOutputHeight = i6;
        this.m_codecSpecificData = null;
        this.m_iCodecID = i7;
        if (i7 != 2) {
            if (i7 != 13) {
                if (i7 != 28) {
                    if (i7 != 140) {
                        if (i7 != 168) {
                            if (i7 == 174) {
                                this.VIDEO_MIME_TYPE = "video/hevc";
                                this.mMinCompressionRatio = 4;
                            }
                        } else {
                            this.VIDEO_MIME_TYPE = "video/x-vnd.on2.vp9";
                        }
                    } else {
                        this.VIDEO_MIME_TYPE = "video/x-vnd.on2.vp8";
                    }
                } else {
                    this.VIDEO_MIME_TYPE = "video/avc";
                    this.mMinCompressionRatio = 2;
                }
            } else {
                this.VIDEO_MIME_TYPE = "video/mp4v-es";
            }
        } else {
            this.VIDEO_MIME_TYPE = "video/mpeg2";
        }
        if (i4 > 0) {
            this.m_codecSpecificData = ByteBuffer.wrap(bArr, 0, i4);
        }
        this.m_bNeedConfigure = true;
        return 0;
    }

    public int initDecoder(long j, int i, int i2, int i3, byte[] bArr, int i4, int i5, int i6, int i7, boolean z, boolean z2, boolean z3, int i8) {
        this.m_nativeHandler = j;
        this.m_bUseImageReader = z2;
        this.mIs10bit = z3;
        this.m_pageMode = i8;
        this.m_bGlobalDecoderPoolOption = VEConfigCenter.getInstance().getValue("ve_enable_global_decoder_pool", 0);
        m_useCreateDecoderByName = z;
        if (174 == i7 && (isHisiByteVC1BlockList() || isMtkByteVC1BlockList())) {
            mIsByteVC1Blocklist = true;
        }
        int decoderParams = setDecoderParams(i, i2, i3, bArr, i4, i5, i6, i7);
        if (this.m_bNeedConfigure) {
            decoderParams = configureMediaFormat();
        }
        if (decoderParams != 0) {
            return decoderParams;
        }
        if (this.m_eglStateSaver == null && !this.m_bUseImageReader) {
            C1783780wPV c1783780wPV = new C1783780wPV();
            this.m_eglStateSaver = c1783780wPV;
            c1783780wPV.LIZJ();
        }
        if (this.m_bNeedConfigure && (decoderParams = restartDecoder()) == 0) {
            this.m_bNeedConfigure = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initHwDecoder srcSize:(");
        sb.append(i);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(i2);
        sb.append("), dstSize:(");
        sb.append(i5);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(i6);
        sb.append(") ret=");
        sb.append(decoderParams);
        C1765120vvP.LJIIIIZZ("TEMediaCodecDecoder", StringBuilderCache.release(sb));
        return decoderParams;
    }
}
