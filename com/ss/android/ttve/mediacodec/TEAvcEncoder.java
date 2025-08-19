package com.ss.android.ttve.mediacodec;

import O.O;
import X.C1755860vgT;
import X.C1763970vtY;
import X.C1765120vvP;
import X.C1765170vvU;
import X.C1765520vw3;
import X.C1768290w0W;
import X.C1783760wPT;
import X.C1783770wPU;
import X.C1783780wPV;
import X.C1783790wPW;
import X.C1783830wPa;
import X.C1783880wPf;
import android.graphics.Bitmap;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import androidx.core.math.MathUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.common.TESharedContext;
import com.ss.android.ttve.mediacodec.TEAvcEncoder;
import com.ss.android.ttve.nativePort.TEUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.vesdk.VEConfigCenter;
import com.ss.android.vesdk.VERuntimeConfig;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.android.vesdk.runtime.VERuntime;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class TEAvcEncoder {
    public static boolean DEBUG = false;
    public static int MAX_FRAME_RATE = 2000;
    public static long MAX_PRODUCT_OF_SIZE_AND_FPS = -1;
    public static int MIN_FRAME_RATE = 7;
    public static int m_uploadSpeed = -2;
    public C1783780wPV m_eglStateSaver;
    public TESharedContext m_sharedContext;
    public C1783770wPU m_textureDrawer;
    public byte[] pps;
    public byte[] sps;
    public static List<String> mSmartCodecPathList = new ArrayList();
    public static String mJsonSettings = "";
    public static float mVmaf = 0.0f;
    public static int ENCODE_RESOLUTION_ALIGN = 16;
    public static final Object kInitSyncObj = new Object();
    public static Boolean kInitialized = Boolean.FALSE;
    public static int file_count = 0;
    public final int ENCODE_COUNT_DEFAULT = 10;
    public LinkedBlockingQueue<C1783830wPa> AVCQueue = new LinkedBlockingQueue<>();
    public Queue<Long> m_PTSQueue = new LinkedList();
    public long m_lastDts = 0;
    public boolean m_bPrintExistBFrame = false;
    public byte[] configByte = null;
    public MediaCodec m_mediaCodec = null;
    public MediaFormat m_codecFormat = null;
    public Surface m_surface = null;
    public int m_codec_type = 0;
    public int m_width = 0;
    public int m_height = 0;
    public int m_OesSrcRotation = 0;
    public int m_OesSrcWidth = 0;
    public int m_OesSrcHeight = 0;
    public boolean m_OesFlipY = false;
    public int m_width_align = 0;
    public int m_height_align = 0;
    public int m_frameRate = 0;
    public int m_colorFormat = 0;
    public int m_bitRate = 0;
    public int m_maxBitRate = 0;
    public int m_iFrameInternal = 0;
    public int m_profile = 0;
    public boolean isSupportBFrame = true;
    public int m_colorspace = 0;
    public int m_bColorRangeFull = 0;
    public int m_colorTrc = 0;
    public double m_dHpBitrateRatio = 0.75d;
    public double m_TransitionKeyframeRatio = 1.0d;
    public int m_TransitionFrameCounter = 0;
    public int m_level = 0;
    public boolean m_useInputSurface = true;
    public long m_getnerateIndex = 0;
    public int m_pageMode = -1;
    public int m_streamID = -1;
    public int m_hardWare = -1;
    public String m_mime_type = "video/avc";
    public float mSmartBitrate = 0.0f;
    public boolean mNeedIFrame = false;
    public long mProcessSCTimestamp = 0;
    public float mEncodedFrameSizeSum = -1.0f;
    public int mEncodedFrameSize = -1;
    public boolean mEnableSmartEncoder = true;
    public boolean mbEnableNewThreadModel = false;
    public C1783830wPa m_lastCodecData = null;
    public boolean m_bSuccessInit = false;
    public boolean m_isNeedReconfigure = false;
    public boolean m_bNeedSingalEnd = false;
    public boolean m_bSignalEndOfStream = false;
    public boolean m_bByteVC110BitHWDecoder = false;
    public boolean m_useHDR10Bit = false;
    public int m_configStatus = 0;
    public long m_encodeStartTime = -1;
    public C1783760wPT m_textureOESDrawer = null;
    public TEMediaCodecDecoder m_MediaCodecDecInstance = null;
    public boolean m_bEncodeOESTexture = false;
    public boolean m_bEncoderGLContextReuse = false;
    public boolean m_bEncoderBanExtraDataLoop = false;
    public boolean isEnableHwEncoderOpt = false;
    public boolean m_bEncodeGLFinish = true;
    public long mFirstFrameTimestamp = Long.MIN_VALUE;
    public long mLastKeyFramePTS = 0;
    public long MINIMUM_KEY_FRAME_PTS_DISTANCE_IN_US = 500000;
    public long mEncFrameCount = 0;
    public long mTotalFrameCount = 0;
    public long mLastFramePTS = -1;
    public long mGOPSize = -1;
    public boolean mEnableOperatingRate = true;
    public boolean mEnableEncodeBt601 = true;
    public boolean mUseForRecorder = false;
    public boolean mRecorderEncodeFail = false;
    public Handler mHandler = null;
    public long mLastEncodeFramePTS = -1;
    public long mPicBufferCount = 0;
    public long mPicEncodeCount = 0;
    public long mPicSendCount = 0;
    public TESmartCodec mSmartCodec = null;
    public C1783880wPf result = new Object() { // from class: X.0wPf
    };
    public int mSmartCodecInitNum = 0;
    public boolean isOesTexture = false;
    public ByteBuffer mByteBuf = null;
    public boolean mFirstFrame = true;
    public boolean mEndOfStream = false;
    public int mBufferIndex = -1;

    public static boolean saveFrameToFile(int i, int i2, int i3, long j) {
        return true;
    }

    public Surface getInputSurface() {
        return this.m_surface;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0392 A[Catch: Exception -> 0x07df, all -> 0x0818, TRY_ENTER, TryCatch #0 {Exception -> 0x07df, blocks: (B:107:0x0388, B:112:0x0392, B:116:0x03b2, B:125:0x03fe, B:130:0x0414, B:132:0x0423, B:134:0x0427, B:129:0x040a), top: B:311:0x0388 }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0402 A[Catch: Exception -> 0x07dd, all -> 0x0818, TRY_ENTER, TryCatch #1 {Exception -> 0x07dd, blocks: (B:109:0x038c, B:115:0x03ac, B:127:0x0402, B:123:0x03ee), top: B:313:0x038c }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x040a A[Catch: Exception -> 0x07df, all -> 0x0818, TRY_ENTER, TryCatch #0 {Exception -> 0x07df, blocks: (B:107:0x0388, B:112:0x0392, B:116:0x03b2, B:125:0x03fe, B:130:0x0414, B:132:0x0423, B:134:0x0427, B:129:0x040a), top: B:311:0x0388 }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0423 A[Catch: Exception -> 0x07df, all -> 0x0818, TryCatch #0 {Exception -> 0x07df, blocks: (B:107:0x0388, B:112:0x0392, B:116:0x03b2, B:125:0x03fe, B:130:0x0414, B:132:0x0423, B:134:0x0427, B:129:0x040a), top: B:311:0x0388 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0452 A[Catch: Exception -> 0x07db, all -> 0x0818, TryCatch #2 {Exception -> 0x07db, blocks: (B:135:0x043c, B:138:0x0495, B:139:0x049a, B:141:0x049e, B:143:0x04a2, B:144:0x04c5, B:145:0x04cb, B:147:0x04de, B:148:0x04e1, B:150:0x04fa, B:152:0x04fe, B:153:0x0501, B:156:0x050a, B:158:0x050e, B:160:0x0512, B:162:0x051c, B:164:0x0522, B:166:0x0526, B:168:0x052a, B:171:0x052f, B:173:0x054e, B:175:0x0552, B:176:0x057f, B:177:0x0584, B:180:0x05a5, B:182:0x05ab, B:188:0x05fe, B:190:0x0602, B:194:0x067c, B:196:0x068e, B:198:0x06b1, B:199:0x06b6, B:201:0x06c2, B:203:0x06c6, B:204:0x06f3, B:205:0x06f8, B:207:0x0714, B:208:0x0717, B:216:0x0779, B:211:0x0720, B:212:0x075e, B:213:0x0764, B:185:0x05b9, B:186:0x05f7, B:217:0x0799, B:219:0x07ab, B:221:0x07b3, B:137:0x0458, B:136:0x0452), top: B:315:0x0421 }] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x049e A[Catch: Exception -> 0x07db, all -> 0x0818, TryCatch #2 {Exception -> 0x07db, blocks: (B:135:0x043c, B:138:0x0495, B:139:0x049a, B:141:0x049e, B:143:0x04a2, B:144:0x04c5, B:145:0x04cb, B:147:0x04de, B:148:0x04e1, B:150:0x04fa, B:152:0x04fe, B:153:0x0501, B:156:0x050a, B:158:0x050e, B:160:0x0512, B:162:0x051c, B:164:0x0522, B:166:0x0526, B:168:0x052a, B:171:0x052f, B:173:0x054e, B:175:0x0552, B:176:0x057f, B:177:0x0584, B:180:0x05a5, B:182:0x05ab, B:188:0x05fe, B:190:0x0602, B:194:0x067c, B:196:0x068e, B:198:0x06b1, B:199:0x06b6, B:201:0x06c2, B:203:0x06c6, B:204:0x06f3, B:205:0x06f8, B:207:0x0714, B:208:0x0717, B:216:0x0779, B:211:0x0720, B:212:0x075e, B:213:0x0764, B:185:0x05b9, B:186:0x05f7, B:217:0x0799, B:219:0x07ab, B:221:0x07b3, B:137:0x0458, B:136:0x0452), top: B:315:0x0421 }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x04de A[Catch: Exception -> 0x07db, all -> 0x0818, TryCatch #2 {Exception -> 0x07db, blocks: (B:135:0x043c, B:138:0x0495, B:139:0x049a, B:141:0x049e, B:143:0x04a2, B:144:0x04c5, B:145:0x04cb, B:147:0x04de, B:148:0x04e1, B:150:0x04fa, B:152:0x04fe, B:153:0x0501, B:156:0x050a, B:158:0x050e, B:160:0x0512, B:162:0x051c, B:164:0x0522, B:166:0x0526, B:168:0x052a, B:171:0x052f, B:173:0x054e, B:175:0x0552, B:176:0x057f, B:177:0x0584, B:180:0x05a5, B:182:0x05ab, B:188:0x05fe, B:190:0x0602, B:194:0x067c, B:196:0x068e, B:198:0x06b1, B:199:0x06b6, B:201:0x06c2, B:203:0x06c6, B:204:0x06f3, B:205:0x06f8, B:207:0x0714, B:208:0x0717, B:216:0x0779, B:211:0x0720, B:212:0x075e, B:213:0x0764, B:185:0x05b9, B:186:0x05f7, B:217:0x0799, B:219:0x07ab, B:221:0x07b3, B:137:0x0458, B:136:0x0452), top: B:315:0x0421 }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x04fa A[Catch: Exception -> 0x07db, all -> 0x0818, TryCatch #2 {Exception -> 0x07db, blocks: (B:135:0x043c, B:138:0x0495, B:139:0x049a, B:141:0x049e, B:143:0x04a2, B:144:0x04c5, B:145:0x04cb, B:147:0x04de, B:148:0x04e1, B:150:0x04fa, B:152:0x04fe, B:153:0x0501, B:156:0x050a, B:158:0x050e, B:160:0x0512, B:162:0x051c, B:164:0x0522, B:166:0x0526, B:168:0x052a, B:171:0x052f, B:173:0x054e, B:175:0x0552, B:176:0x057f, B:177:0x0584, B:180:0x05a5, B:182:0x05ab, B:188:0x05fe, B:190:0x0602, B:194:0x067c, B:196:0x068e, B:198:0x06b1, B:199:0x06b6, B:201:0x06c2, B:203:0x06c6, B:204:0x06f3, B:205:0x06f8, B:207:0x0714, B:208:0x0717, B:216:0x0779, B:211:0x0720, B:212:0x075e, B:213:0x0764, B:185:0x05b9, B:186:0x05f7, B:217:0x0799, B:219:0x07ab, B:221:0x07b3, B:137:0x0458, B:136:0x0452), top: B:315:0x0421 }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0509 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x050a A[Catch: Exception -> 0x07db, all -> 0x0818, TryCatch #2 {Exception -> 0x07db, blocks: (B:135:0x043c, B:138:0x0495, B:139:0x049a, B:141:0x049e, B:143:0x04a2, B:144:0x04c5, B:145:0x04cb, B:147:0x04de, B:148:0x04e1, B:150:0x04fa, B:152:0x04fe, B:153:0x0501, B:156:0x050a, B:158:0x050e, B:160:0x0512, B:162:0x051c, B:164:0x0522, B:166:0x0526, B:168:0x052a, B:171:0x052f, B:173:0x054e, B:175:0x0552, B:176:0x057f, B:177:0x0584, B:180:0x05a5, B:182:0x05ab, B:188:0x05fe, B:190:0x0602, B:194:0x067c, B:196:0x068e, B:198:0x06b1, B:199:0x06b6, B:201:0x06c2, B:203:0x06c6, B:204:0x06f3, B:205:0x06f8, B:207:0x0714, B:208:0x0717, B:216:0x0779, B:211:0x0720, B:212:0x075e, B:213:0x0764, B:185:0x05b9, B:186:0x05f7, B:217:0x0799, B:219:0x07ab, B:221:0x07b3, B:137:0x0458, B:136:0x0452), top: B:315:0x0421 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int encodeVideoFromTexture(int r32, long r33, boolean r35, boolean r36, boolean r37) throws org.json.JSONException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 2565
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ttve.mediacodec.TEAvcEncoder.encodeVideoFromTexture(int, long, boolean, boolean, boolean):int");
    }

    public static TEAvcEncoder createEncoderObject() {
        return new TEAvcEncoder();
    }

    public byte[] getExtraData() {
        byte[] bArr = this.configByte;
        if (bArr != null) {
            return bArr;
        }
        return new byte[0];
    }

    public static boolean shouldHookImageCopy() {
        if (Build.VERSION.SDK_INT != 31 || Build.SOC_MODEL.compareToIgnoreCase("SM7325") != 0) {
            return false;
        }
        return true;
    }

    public void releaseTextureDrawer() {
        if (this.m_bEncodeOESTexture) {
            C1783760wPT c1783760wPT = this.m_textureOESDrawer;
            if (c1783760wPT != null) {
                c1783760wPT.LIZJ();
                this.m_textureOESDrawer = null;
                return;
            }
            return;
        }
        C1783770wPU c1783770wPU = this.m_textureDrawer;
        if (c1783770wPU == null) {
            return;
        }
        c1783770wPU.LIZIZ();
        this.m_textureDrawer = null;
    }

    private void startupRecordMonitor() {
        int value;
        if (!this.mUseForRecorder || (value = VEConfigCenter.getInstance().getValue("ve_hwencode_detect_duration", 0)) == 0) {
            return;
        }
        if (this.mHandler == null) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "TEAvcEncoder_startupRecordMonitor_mHandler");
            this.mHandler = transmitHandler;
        }
        this.mHandler.postDelayed(new Runnable() { // from class: X.0wPc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                TEAvcEncoder tEAvcEncoder = this.a;
                if (tEAvcEncoder.mPicEncodeCount == 0) {
                    z = true;
                } else {
                    z = false;
                }
                tEAvcEncoder.mRecorderEncodeFail = z;
            }
        }, value);
    }

    private int videoSmartCodecInit() {
        if (this.mSmartCodec == null) {
            this.mSmartCodec = new TESmartCodec();
            mSmartCodecPathList.get(0);
            mSmartCodecPathList.get(1);
            C1765120vvP.LIZJ("TEAvcEncoder", "smartEncoder initSmartCodec failed");
            mSmartCodecPathList.clear();
            this.mSmartCodec.getClass();
            this.mSmartCodec = null;
            return -116;
        }
        this.mSmartCodecInitNum++;
        return 0;
    }

    public ByteBuffer getFrameCacheBuf() {
        if (this.mByteBuf == null) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.m_width * this.m_height * 4);
            this.mByteBuf = byteBufferAllocateDirect;
            byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        }
        this.mByteBuf.position(0);
        return this.mByteBuf;
    }

    public void setSharedEGLContext() {
        if (this.m_eglStateSaver == null) {
            C1783780wPV c1783780wPV = new C1783780wPV();
            this.m_eglStateSaver = c1783780wPV;
            c1783780wPV.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("new TEEglStateSaver 2, context = ");
            sb.append(this.m_eglStateSaver.LIZ);
            sb.append(", version = ");
            sb.append(this.m_eglStateSaver.LJ);
            C1765120vvP.LJI("TEAvcEncoder", StringBuilderCache.release(sb));
        }
    }

    private void checkHDR10bitSupport() throws IOException {
        try {
            MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType("video/hevc");
            boolean z = false;
            if (mediaCodecCreateEncoderByType == null) {
                C1765120vvP.LJI("TEAvcEncoder", "ByteVC1 HW codec not supported");
                this.m_useHDR10Bit = false;
                return;
            }
            MediaCodecInfo codecInfo = mediaCodecCreateEncoderByType.getCodecInfo();
            MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfo.getCapabilitiesForType(codecInfo.getSupportedTypes()[0]);
            C1765120vvP.LIZ("TEAvcEncoder", O.C("encoder supported formats ", Arrays.toString(capabilitiesForType.colorFormats)));
            C1765120vvP.LIZ("TEAvcEncoder", O.C("encoder supported profiles: ", Arrays.toString(capabilitiesForType.profileLevels)));
            if (this.m_useHDR10Bit) {
                boolean z2 = false;
                for (int i : capabilitiesForType.colorFormats) {
                    if (i == 54) {
                        C1765120vvP.LJI("TEAvcEncoder", "Supports HDR 10 bit encoding");
                        z2 = true;
                    }
                }
                if (z2) {
                    z = true;
                }
                this.m_useHDR10Bit = z;
            }
            mediaCodecCreateEncoderByType.release();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttve.mediacodec.TEAvcEncoder", "checkHDR10bitSupport", "java/lang/Exception", ProfileManager.VERSION);
            e.printStackTrace(new PrintWriter(new StringWriter()));
        }
    }

    private int forceToPrepareKeyFrame() throws JSONException, IOException {
        C1768290w0W.LIZ("forceToPrepareKeyFrame");
        C1765120vvP.LIZ("TEAvcEncoder", "HW_ENCODE forceToPrepareKeyFrame");
        this.m_mediaCodec.signalEndOfInputStream();
        int i = 30;
        while (!this.mEndOfStream) {
            int iDrainOutputBuffer = drainOutputBuffer(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            if (iDrainOutputBuffer != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("forceToPrepareKeyFrame failed ret: ");
                sb.append(iDrainOutputBuffer);
                C1765120vvP.LIZJ("TEAvcEncoder", StringBuilderCache.release(sb));
                return iDrainOutputBuffer;
            }
            if (this.mBufferIndex >= 0 || i - 1 <= 0) {
                break;
            }
        }
        restartEncoder();
        C1768290w0W.LIZIZ();
        return 0;
    }

    public static void initializeHookImageCopy() {
        if (kInitialized.booleanValue()) {
            return;
        }
        synchronized (kInitSyncObj) {
            if (kInitialized.booleanValue()) {
                return;
            }
            kInitialized = Boolean.TRUE;
            try {
                if (VEConfigCenter.getInstance().getValue("veabtest_hook_image_copy", false).booleanValue() && shouldHookImageCopy()) {
                    TEUtils.nativeHookImageCopy();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.ttve.mediacodec.TEAvcEncoder", "initializeHookImageCopy", "java/lang/Throwable", ProfileManager.VERSION);
                C1765120vvP.LIZLLL("TEAvcEncoder", "Hook image copy failed", th);
            }
        }
    }

    private int mediaCodecStart() {
        if (!this.mUseForRecorder && VEConfigCenter.getInstance().getValue("veabtest_hook_image_copy", false).booleanValue() && shouldHookImageCopy()) {
            try {
                TEUtils.nativeSetEncodeThreadId(TEUtils.nativeGetPThreadId());
                if (TEUtils.nativeTryExecute(new Runnable() { // from class: X.0wPZ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.m_mediaCodec.start();
                    }
                })) {
                    return 0;
                }
                C1765120vvP.LIZJ("TEAvcEncoder", "MediaCodec.start() failed!");
                TEUtils.nativeSetEncodeThreadId(-1L);
                return -4;
            } finally {
            }
        } else {
            this.m_mediaCodec.start();
            return 0;
        }
    }

    private void reportEncInfo() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("picEncodeCount", String.valueOf(this.mPicEncodeCount));
            jSONObject.put("picBufferCount", String.valueOf(this.mPicBufferCount));
            jSONObject.put("picSendCount", String.valueOf(this.mPicSendCount));
            jSONObject.put("useForRecorder", String.valueOf(this.mUseForRecorder));
            C1765520vw3.onEvent("vesdk_event_hwencode_error", jSONObject, "behavior", false, true);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttve.mediacodec.TEAvcEncoder", "reportEncInfo", "org/json/JSONException", ProfileManager.VERSION);
            StringWriter stringWriter = new StringWriter();
            e.printStackTrace(new PrintWriter(stringWriter));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("releaseEncoder, Exception ");
            sb.append(stringWriter);
            C1765120vvP.LJIIIIZZ("TEAvcEncoder", C1765120vvP.LJ("TEAvcEncoder", StringBuilderCache.release(sb), new C1765170vvU[0]));
        }
    }

    private void setBFrames() {
        String value;
        JSONObject jSONObject;
        if (this.m_codecFormat != null && Build.VERSION.SDK_INT >= 29 && (value = VEConfigCenter.getInstance().getValue("ve_encoder_b_frame", "")) != null && !value.isEmpty()) {
            try {
                JSONObject jSONObject2 = new JSONObject(value);
                if (this.mUseForRecorder) {
                    jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "recorder");
                } else if (this.m_pageMode == 1) {
                    jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "crop");
                } else {
                    jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "common");
                }
                int i = JSONObjectProtectorUtils.getInt(jSONObject, "count");
                if (i > 0) {
                    this.m_codecFormat.setInteger("max-bframes", i);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttve.mediacodec.TEAvcEncoder", "setBFrames", "org/json/JSONException", ProfileManager.VERSION);
                C1765120vvP.LJIIIIZZ("TEAvcEncoder", C1765120vvP.LJ("TEAvcEncoder", O.C("setBFrames json str parse error : ", e.getLocalizedMessage()), new C1765170vvU[0]));
            }
        }
    }

    public int restartEncoder() throws JSONException, IOException {
        C1768290w0W.LIZ("restartEncoder");
        C1765120vvP.LJI("TEAvcEncoder", "HW_ENCODE restartEncoder...");
        this.m_bNeedSingalEnd = false;
        stopEncoder();
        int iConfigEncode = configEncode();
        if (iConfigEncode < 0) {
            if (VEConfigCenter.getInstance().getValue("ve_mediacodec_resource_reasonable_distribute", false).booleanValue()) {
                TEMediaCodecResourceManager.freeCodecBlocksSize(this.m_width_align * this.m_height_align * this.m_frameRate, hashCode());
            }
            return iConfigEncode;
        }
        C1768290w0W.LIZIZ();
        return startEncoder();
    }

    private int cleanUpMediaCodec() throws JSONException {
        if (this.mEndOfStream) {
            return 0;
        }
        try {
            MediaCodec mediaCodec = this.m_mediaCodec;
            if (mediaCodec != null) {
                mediaCodec.signalEndOfInputStream();
            }
            int i = 30;
            while (!this.mEndOfStream && i > 0) {
                int iDrainOutputBuffer = drainOutputBuffer(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                if (iDrainOutputBuffer != 0) {
                    C1765120vvP.LIZJ("TEAvcEncoder", "CleanUpMediaCodec drainOutputBuffer failed ret: " + iDrainOutputBuffer);
                    return iDrainOutputBuffer;
                }
                i--;
            }
            C1765120vvP.LIZ("TEAvcEncoder", "CleanUpMediaCodec: cnt= " + i + " mEndOfStream = " + this.mEndOfStream);
            if (!this.mEndOfStream) {
                C1765120vvP.LIZJ("TEAvcEncoder", "CleanUpMediaCodec: Not reaching end of stream but encoder is alive so let's keep it going!");
                return 0;
            }
            if (restartEncoder() >= 0) {
                return 0;
            }
            C1765120vvP.LIZJ("TEAvcEncoder", C1765120vvP.LJ("TEAvcEncoder", "CleanupMediaCodec restartEncoder failed", new C1765170vvU[0]));
            return -213;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttve.mediacodec.TEAvcEncoder", "cleanUpMediaCodec", "java/lang/Exception", ProfileManager.VERSION);
            StringWriter stringWriter = new StringWriter();
            e.printStackTrace(new PrintWriter(stringWriter));
            String strLJ = C1765120vvP.LJ("TEAvcEncoder", "CleanUpMediaCodec signalEndOfInputStream exception: " + stringWriter, new C1765170vvU[0]);
            C1765120vvP.LJIIIIZZ("TEAvcEncoder", strLJ);
            reportErrorInfo("CleanUpMediaCodec", strLJ);
            return -213;
        }
    }

    public int startEncoder() throws JSONException {
        int i;
        C1768290w0W.LIZ("startEncoder");
        C1765120vvP.LJI("TEAvcEncoder", "startEncoder...");
        try {
            if (this.m_useInputSurface) {
                boolean z = this.m_useHDR10Bit;
                if (z) {
                    i = 4;
                } else {
                    i = 12610;
                }
                if (this.m_bEncoderGLContextReuse) {
                    if (this.m_eglStateSaver == null) {
                        C1783780wPV c1783780wPV = new C1783780wPV();
                        this.m_eglStateSaver = c1783780wPV;
                        c1783780wPV.LIZJ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("new TEEglStateSaver 1, context = ");
                        sb.append(this.m_eglStateSaver.LIZ);
                        sb.append(", version = ");
                        sb.append(this.m_eglStateSaver.LJ);
                        C1765120vvP.LJI("TEAvcEncoder", StringBuilderCache.release(sb));
                    }
                    if (this.m_sharedContext == null) {
                        C1783780wPV c1783780wPV2 = this.m_eglStateSaver;
                        this.m_sharedContext = TESharedContext.LIZJ(c1783780wPV2.LIZ, c1783780wPV2.LIZLLL, i, this.m_useHDR10Bit);
                    }
                    if (!this.m_sharedContext.LJIIIIZZ(12610, this.m_surface) && this.mUseForRecorder) {
                        C1765120vvP.LIZJ("TEAvcEncoder", "updateSurface failed!");
                        return -2;
                    }
                } else {
                    TESharedContext tESharedContext = this.m_sharedContext;
                    if (tESharedContext == null) {
                        TESharedContext tESharedContextLIZIZ = TESharedContext.LIZIZ(this.m_eglStateSaver.LIZ, i, this.m_surface, z);
                        this.m_sharedContext = tESharedContextLIZIZ;
                        if (tESharedContextLIZIZ == null) {
                            C1765120vvP.LIZJ("TEAvcEncoder", "create shared context failed!");
                            return -2;
                        }
                    } else if (!tESharedContext.LJIIIIZZ(i, this.m_surface)) {
                        C1765120vvP.LIZJ("TEAvcEncoder", "updateSurface failed!");
                        return -2;
                    }
                }
                if (!initTextureDrawer()) {
                    return -3;
                }
            }
            int iMediaCodecStart = mediaCodecStart();
            if (iMediaCodecStart != 0) {
                return iMediaCodecStart;
            }
            this.m_encodeStartTime = System.nanoTime();
            this.m_isNeedReconfigure = false;
            this.mEndOfStream = false;
            C1768290w0W.LIZIZ();
            return 0;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ttve.mediacodec.TEAvcEncoder", "startEncoder", "java/lang/Throwable", ProfileManager.VERSION);
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("startEncoder, ERROR_OCCUR_EXCEPTION Exception ");
            sb2.append(stringWriter);
            String strLJ = C1765120vvP.LJ("TEAvcEncoder", StringBuilderCache.release(sb2), new C1765170vvU[0]);
            C1765120vvP.LJIIIIZZ("TEAvcEncoder", strLJ);
            reportErrorInfo("startEncoder", strLJ);
            return -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0039 A[Catch: Exception -> 0x0099, TryCatch #0 {Exception -> 0x0099, blocks: (B:3:0x000e, B:5:0x0014, B:7:0x0018, B:9:0x001d, B:10:0x0034, B:12:0x0039, B:13:0x003e, B:15:0x0042, B:16:0x0047, B:19:0x004d, B:21:0x0066, B:22:0x0091, B:24:0x0095), top: B:29:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0042 A[Catch: Exception -> 0x0099, TryCatch #0 {Exception -> 0x0099, blocks: (B:3:0x000e, B:5:0x0014, B:7:0x0018, B:9:0x001d, B:10:0x0034, B:12:0x0039, B:13:0x003e, B:15:0x0042, B:16:0x0047, B:19:0x004d, B:21:0x0066, B:22:0x0091, B:24:0x0095), top: B:29:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0066 A[Catch: Exception -> 0x0099, TryCatch #0 {Exception -> 0x0099, blocks: (B:3:0x000e, B:5:0x0014, B:7:0x0018, B:9:0x001d, B:10:0x0034, B:12:0x0039, B:13:0x003e, B:15:0x0042, B:16:0x0047, B:19:0x004d, B:21:0x0066, B:22:0x0091, B:24:0x0095), top: B:29:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0095 A[Catch: Exception -> 0x0099, TRY_LEAVE, TryCatch #0 {Exception -> 0x0099, blocks: (B:3:0x000e, B:5:0x0014, B:7:0x0018, B:9:0x001d, B:10:0x0034, B:12:0x0039, B:13:0x003e, B:15:0x0042, B:16:0x0047, B:19:0x004d, B:21:0x0066, B:22:0x0091, B:24:0x0095), top: B:29:0x000e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void stopEncoder() throws org.json.JSONException {
        /*
            r9 = this;
            java.lang.String r5 = "TEAvcEncoder"
            java.lang.String r7 = "stopEncoder, makeSavedStateCurrent, result = "
            java.lang.String r2 = "stopEncoder, doneCurrent ret = "
            java.lang.String r8 = "stopEncoder, ensureContextCurrent needDoneCurrent = "
            java.lang.String r4 = "stopEncoder"
            X.C1768290w0W.LIZ(r4)
            r6 = 0
            r9.m_bByteVC110BitHWDecoder = r6     // Catch: java.lang.Exception -> L99
            com.ss.android.ttve.common.TESharedContext r3 = r9.m_sharedContext     // Catch: java.lang.Exception -> L99
            if (r3 == 0) goto L1b
            boolean r0 = r9.mbEnableNewThreadModel     // Catch: java.lang.Exception -> L99
            if (r0 != 0) goto L1d
            r3.LJI()     // Catch: java.lang.Exception -> L99
        L1b:
            r3 = 0
            goto L34
        L1d:
            android.opengl.EGLSurface r1 = android.opengl.EGL14.EGL_NO_SURFACE     // Catch: java.lang.Exception -> L99
            android.opengl.EGLContext r0 = android.opengl.EGL14.EGL_NO_CONTEXT     // Catch: java.lang.Exception -> L99
            boolean r3 = r3.LJ(r1, r0)     // Catch: java.lang.Exception -> L99
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L99
            r0.<init>(r8)     // Catch: java.lang.Exception -> L99
            r0.append(r3)     // Catch: java.lang.Exception -> L99
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L99
            X.C1765120vvP.LJI(r5, r0)     // Catch: java.lang.Exception -> L99
        L34:
            X.0wPU r0 = r9.m_textureDrawer     // Catch: java.lang.Exception -> L99
            r1 = 0
            if (r0 == 0) goto L3e
            r0.LIZIZ()     // Catch: java.lang.Exception -> L99
            r9.m_textureDrawer = r1     // Catch: java.lang.Exception -> L99
        L3e:
            X.0wPT r0 = r9.m_textureOESDrawer     // Catch: java.lang.Exception -> L99
            if (r0 == 0) goto L47
            r0.LIZJ()     // Catch: java.lang.Exception -> L99
            r9.m_textureOESDrawer = r1     // Catch: java.lang.Exception -> L99
        L47:
            boolean r0 = r9.mbEnableNewThreadModel     // Catch: java.lang.Exception -> L99
            if (r0 == 0) goto L91
            if (r3 == 0) goto L91
            com.ss.android.ttve.common.TESharedContext r0 = r9.m_sharedContext     // Catch: java.lang.Exception -> L99
            boolean r1 = r0.LIZLLL()     // Catch: java.lang.Exception -> L99
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L99
            r0.<init>(r2)     // Catch: java.lang.Exception -> L99
            r0.append(r1)     // Catch: java.lang.Exception -> L99
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L99
            X.C1765120vvP.LJI(r5, r0)     // Catch: java.lang.Exception -> L99
            X.0wPV r0 = r9.m_eglStateSaver     // Catch: java.lang.Exception -> L99
            if (r0 == 0) goto L91
            android.opengl.EGLDisplay r3 = r0.LIZLLL     // Catch: java.lang.Exception -> L99
            android.opengl.EGLSurface r2 = r0.LIZIZ     // Catch: java.lang.Exception -> L99
            android.opengl.EGLSurface r1 = r0.LIZJ     // Catch: java.lang.Exception -> L99
            android.opengl.EGLContext r0 = r0.LIZ     // Catch: java.lang.Exception -> L99
            boolean r0 = android.opengl.EGL14.eglMakeCurrent(r3, r2, r1, r0)     // Catch: java.lang.Exception -> L99
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L99
            r1.<init>(r7)     // Catch: java.lang.Exception -> L99
            r1.append(r0)     // Catch: java.lang.Exception -> L99
            java.lang.String r0 = ", gl error = 0x"
            r1.append(r0)     // Catch: java.lang.Exception -> L99
            int r0 = android.opengl.EGL14.eglGetError()     // Catch: java.lang.Exception -> L99
            java.lang.String r0 = java.lang.Integer.toHexString(r0)     // Catch: java.lang.Exception -> L99
            r1.append(r0)     // Catch: java.lang.Exception -> L99
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Exception -> L99
            X.C1765120vvP.LJI(r5, r0)     // Catch: java.lang.Exception -> L99
        L91:
            android.media.MediaCodec r0 = r9.m_mediaCodec     // Catch: java.lang.Exception -> L99
            if (r0 == 0) goto Lca
            r0.stop()     // Catch: java.lang.Exception -> L99
            goto Lca
        L99:
            r3 = move-exception
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.ttve.mediacodec.TEAvcEncoder"
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r4, r0, r2)
            java.io.StringWriter r2 = new java.io.StringWriter
            r2.<init>()
            java.io.PrintWriter r0 = new java.io.PrintWriter
            r0.<init>(r2)
            r3.printStackTrace(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "stopEncoder, Exception "
            r1.<init>(r0)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            X.0vvU[] r0 = new X.C1765170vvU[r6]
            java.lang.String r0 = X.C1765120vvP.LJ(r5, r1, r0)
            X.C1765120vvP.LJIIIIZZ(r5, r0)
            r9.reportErrorInfo(r4, r0)
        Lca:
            X.C1768290w0W.LIZIZ()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ttve.mediacodec.TEAvcEncoder.stopEncoder():void");
    }

    private int configEncode() throws JSONException, IOException {
        Object objValueOf;
        C1768290w0W.LIZ("configEncode");
        try {
            if (this.m_surface != null) {
                if (VEConfigCenter.getInstance().getValue("veabtest_mediacodec_fix_powervr", false).booleanValue()) {
                    GLES20.glFramebufferTexture2D(36160, 36064, 3553, 0, 0);
                    GLES20.glBindFramebuffer(36160, 0);
                }
                this.m_surface.release();
                this.m_surface = null;
            }
            MediaCodec mediaCodec = this.m_mediaCodec;
            if (mediaCodec != null) {
                mediaCodec.release();
            }
            if (VEConfigCenter.getInstance().getValue("ve_mediacodec_resource_reasonable_distribute", false).booleanValue()) {
                TEMediaCodecResourceManager.sHWEncoderStateIsBeforeRunning = true;
                TEMediaCodecResourceManager.sExistHWEncoder = true;
                if (!TEMediaCodecResourceManager.tryUseCodecBlocksSize(this.m_width_align * this.m_height_align * this.m_frameRate, hashCode())) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ERROR_HW_OVERLOAD, MaxCodecBlocksSize is: ");
                    sb.append(TEMediaCodecResourceManager.getMaxCodecBlocksSize());
                    sb.append(", UsedCodecBlocksSize is: ");
                    sb.append(TEMediaCodecResourceManager.getUsedCodecBlocksSize());
                    C1765120vvP.LJIIIIZZ("TEAvcEncoder", StringBuilderCache.release(sb));
                }
            }
            MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(this.m_mime_type);
            this.m_mediaCodec = mediaCodecCreateEncoderByType;
            MediaCodecInfo codecInfo = mediaCodecCreateEncoderByType.getCodecInfo();
            List<String> list = mSmartCodecPathList;
            if (list != null && !list.isEmpty() && this.mEnableSmartEncoder && this.m_streamID == 1) {
                String lowerCase = codecInfo.getName().toLowerCase();
                if (!lowerCase.contains(".qcom.") && !lowerCase.contains(".qti.")) {
                    if (lowerCase.contains(".hisi.")) {
                        this.m_hardWare = 2;
                    } else if (lowerCase.contains(".mtk.")) {
                        this.m_hardWare = 3;
                    } else if (lowerCase.contains(".exynos.") || lowerCase.contains(".sec.")) {
                        this.m_hardWare = 4;
                    }
                } else {
                    this.m_hardWare = 1;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("configEncode m_hardWare ");
                sb2.append(this.m_hardWare);
                C1765120vvP.LJI("TEAvcEncoder", StringBuilderCache.release(sb2));
            }
            String[] supportedTypes = codecInfo.getSupportedTypes();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("configEncode supports ");
            sb3.append(Arrays.toString(supportedTypes));
            C1765120vvP.LIZ("TEAvcEncoder", StringBuilderCache.release(sb3));
            MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfo.getCapabilitiesForType(supportedTypes[0]);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("configEncode caps ");
            sb4.append(Arrays.toString(capabilitiesForType.colorFormats));
            C1765120vvP.LJI("TEAvcEncoder", StringBuilderCache.release(sb4));
            if (codecInfo.getName().startsWith("OMX.google.")) {
                C1765120vvP.LJIIIIZZ("TEAvcEncoder", C1765120vvP.LJ("TEAvcEncoder", "TEAvcEncoder mediaCodecInfo Name() startsWith OMX.google.", new C1765170vvU[0]));
                return -2;
            }
            if (reconfigureMediaFormat(codecInfo) != 0) {
                C1765120vvP.LJIIIIZZ("TEAvcEncoder", C1765120vvP.LJ("TEAvcEncoder", "TEAvcEncoder reconfigureMediaFormat failed", new C1765170vvU[0]));
                return -3;
            }
            this.m_mediaCodec.configure(this.m_codecFormat, (Surface) null, (MediaCrypto) null, 1);
            if (this.m_useInputSurface) {
                this.m_surface = this.m_mediaCodec.createInputSurface();
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("m_mediaCodec.createInputSurface(), m_surface.isValid=");
                Surface surface = this.m_surface;
                if (surface == null) {
                    objValueOf = "null";
                } else {
                    objValueOf = Boolean.valueOf(surface.isValid());
                }
                sb5.append(objValueOf);
                C1765120vvP.LIZJ("TEAvcEncoder", StringBuilderCache.release(sb5));
            }
            C1768290w0W.LIZIZ();
            return 0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttve.mediacodec.TEAvcEncoder", "configEncode", "java/lang/Exception", ProfileManager.VERSION);
            StringWriter stringWriter = new StringWriter();
            e.printStackTrace(new PrintWriter(stringWriter));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("TEAvcEncoder configEncode Exception");
            sb6.append(stringWriter);
            String strLJ = C1765120vvP.LJ("TEAvcEncoder", StringBuilderCache.release(sb6), new C1765170vvU[0]);
            C1765120vvP.LJIIIIZZ("TEAvcEncoder", strLJ);
            reportErrorInfo("configEncode", strLJ);
            return -4;
        }
    }

    public boolean initTextureDrawer() {
        C1783770wPU c1783770wPU = null;
        C1783760wPT c1783760wPT = null;
        if (this.m_bEncodeOESTexture) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initTextureDrawer m_bEncodeOESTexture = ");
            sb.append(this.m_bEncodeOESTexture);
            C1765120vvP.LJI("TEAvcEncoder", StringBuilderCache.release(sb));
            C1783760wPT c1783760wPT2 = new C1783760wPT();
            c1783760wPT2.LIZJ = C1783760wPT.LIZ(C1783760wPT.LJII);
            c1783760wPT2.LIZLLL = C1783760wPT.LIZ(C1783760wPT.LJIIIIZZ);
            C1783790wPW c1783790wPW = new C1783790wPW();
            c1783760wPT2.LIZ = c1783790wPW;
            if (!c1783790wPW.LIZIZ("attribute vec4 aPosition;\nattribute vec2 aTextureCoord;\nuniform mat4 uMVPMatrix;\nvarying vec2 vTextureCoord;\nvoid main()\n{\n   gl_Position = uMVPMatrix * aPosition;\n   vTextureCoord = aTextureCoord;\n}", "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nuniform samplerExternalOES uTextureSampler;\nvarying vec2 vTextureCoord;\nvoid main() \n{\n  gl_FragColor = texture2D(uTextureSampler, vTextureCoord);\n}")) {
                C1783790wPW c1783790wPW2 = c1783760wPT2.LIZ;
                int i = c1783790wPW2.LIZ;
                if (i != 0) {
                    GLES20.glDeleteProgram(i);
                    c1783790wPW2.LIZ = 0;
                }
                c1783760wPT2.LIZ = null;
                C1765120vvP.LIZJ("TETextureOESDrawer", "TETextureOESDrawer create failed!");
                c1783760wPT2.LIZJ();
            } else {
                c1783760wPT2.LIZ.LIZ();
                c1783760wPT2.LJ = GLES20.glGetUniformLocation(c1783760wPT2.LIZ.LIZ, "uMVPMatrix");
                int[] iArr = new int[2];
                c1783760wPT2.LIZIZ = iArr;
                GLES20.glGenBuffers(2, iArr, 0);
                GLES20.glBindAttribLocation(c1783760wPT2.LIZ.LIZ, 0, "aPosition");
                GLES20.glBindBuffer(34962, c1783760wPT2.LIZIZ[0]);
                c1783760wPT2.LIZJ.position(0);
                GLES20.glBufferData(34962, 32, c1783760wPT2.LIZJ, 35044);
                GLES20.glBindAttribLocation(c1783760wPT2.LIZ.LIZ, 1, "aTextureCoord");
                GLES20.glBindBuffer(34962, c1783760wPT2.LIZIZ[1]);
                c1783760wPT2.LIZLLL.position(0);
                GLES20.glBufferData(34962, 32, c1783760wPT2.LIZLLL, 35048);
                c1783760wPT2.LIZLLL(0, 0, 0, 0, 0, false);
                C1765120vvP.LJI("TETextureOESDrawer", "init: success.");
                c1783760wPT = c1783760wPT2;
            }
            this.m_textureOESDrawer = c1783760wPT;
            if (c1783760wPT != null) {
                return true;
            }
            C1765120vvP.LIZJ("TEAvcEncoder", "NULL OES texture drawer!");
            return false;
        }
        C1783770wPU c1783770wPU2 = this.m_textureDrawer;
        if (c1783770wPU2 != null) {
            c1783770wPU2.LIZIZ();
            this.m_textureDrawer = null;
        }
        C1783770wPU c1783770wPU3 = new C1783770wPU();
        C1783790wPW c1783790wPW3 = new C1783790wPW();
        c1783770wPU3.LIZ = c1783790wPW3;
        if (!c1783790wPW3.LIZIZ("attribute vec2 vPosition;\nvarying vec2 texCoord;\nuniform mat2 rotation;\nuniform vec2 flipScale;\nvoid main()\n{\n   gl_Position = vec4(vPosition, 0.0, 1.0);\n   texCoord = flipScale * (vPosition / 2.0 * rotation) + 0.5;\n}", "precision mediump float;\nvarying vec2 texCoord;\nuniform sampler2D inputImageTexture;\nvoid main()\n{\n   gl_FragColor = texture2D(inputImageTexture, texCoord);\n}")) {
            C1783790wPW c1783790wPW4 = c1783770wPU3.LIZ;
            int i2 = c1783790wPW4.LIZ;
            if (i2 != 0) {
                GLES20.glDeleteProgram(i2);
                c1783790wPW4.LIZ = 0;
            }
            c1783770wPU3.LIZ = null;
            C1765120vvP.LIZJ("TETextureDrawer", "TETextureDrawer create failed!");
            c1783770wPU3.LIZIZ();
        } else {
            c1783770wPU3.LIZ.LIZ();
            c1783770wPU3.LIZJ = GLES20.glGetUniformLocation(c1783770wPU3.LIZ.LIZ, "rotation");
            c1783770wPU3.LIZLLL = GLES20.glGetUniformLocation(c1783770wPU3.LIZ.LIZ, "flipScale");
            GLES20.glBindAttribLocation(c1783770wPU3.LIZ.LIZ, 0, "vPosition");
            int[] iArr2 = new int[1];
            GLES20.glGenBuffers(1, iArr2, 0);
            int i3 = iArr2[0];
            c1783770wPU3.LIZIZ = i3;
            GLES20.glBindBuffer(34962, i3);
            FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
            floatBufferAsFloatBuffer.put(C1783770wPU.LJ);
            floatBufferAsFloatBuffer.position(0);
            GLES20.glBufferData(34962, 32, floatBufferAsFloatBuffer, 35044);
            c1783770wPU3.LIZJ();
            c1783770wPU3.LIZ.LIZ();
            GLES20.glUniform2f(c1783770wPU3.LIZLLL, 1.0f, 1.0f);
            C1765120vvP.LJI("TETextureDrawer", "init: success.");
            c1783770wPU = c1783770wPU3;
        }
        this.m_textureDrawer = c1783770wPU;
        if (c1783770wPU == null) {
            C1765120vvP.LIZJ("TEAvcEncoder", "NULL texture drawer!");
            return false;
        }
        c1783770wPU.LIZJ();
        C1783770wPU c1783770wPU4 = this.m_textureDrawer;
        c1783770wPU4.LIZ.LIZ();
        GLES20.glUniform2f(c1783770wPU4.LIZLLL, 1.0f, -1.0f);
        return true;
    }

    public void releaseEncoder() throws JSONException {
        long j;
        boolean z;
        EGLSurface eGLSurface;
        if (this.configByte == null) {
            j = 1;
        } else {
            j = 0;
        }
        C1763970vtY.LJFF(0, j, "te_record_is_stop_before_extra_data");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TE_RECORD_IS_STOP_BEFORE_EXTRA_DATA: ");
        if (this.configByte == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C1765120vvP.LJI("TEAvcEncoder", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("releaseEncoder, HW_ENCODE AVCQueue = ");
        sb2.append(this.AVCQueue.size());
        sb2.append(", mPicSendCount = ");
        sb2.append(this.mPicSendCount);
        sb2.append(", mPicBufferCount = ");
        sb2.append(this.mPicBufferCount);
        sb2.append(", mPicEncodeCount = ");
        sb2.append(this.mPicEncodeCount);
        C1765120vvP.LJI("TEAvcEncoder", StringBuilderCache.release(sb2));
        C1765120vvP.LIZ("TEAvcEncoder", "HW_ENCODE releaseEncoder");
        stopEncoder();
        reportEncInfo();
        C1765120vvP.LJI("TEAvcEncoder", "releaseEncoder");
        if (this.mSmartCodec != null) {
            C1765120vvP.LIZJ("TEAvcEncoder", "release SmartCodec");
            this.mSmartCodec.getClass();
            this.mSmartCodec = null;
        }
        TESharedContext tESharedContext = this.m_sharedContext;
        if (tESharedContext != null) {
            if (!this.m_bEncoderGLContextReuse) {
                tESharedContext.LJII();
            } else {
                EGLDisplay eGLDisplay = tESharedContext.LIZJ;
                if (eGLDisplay != null && (eGLSurface = tESharedContext.LIZLLL) != null) {
                    EGL14.eglDestroySurface(eGLDisplay, eGLSurface);
                }
            }
            this.m_sharedContext = null;
        }
        if (this.m_surface != null) {
            C1765120vvP.LIZ("TEAvcEncoder", "release surface");
            if (VEConfigCenter.getInstance().getValue("veabtest_mediacodec_fix_powervr", false).booleanValue()) {
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, 0, 0);
                GLES20.glBindFramebuffer(36160, 0);
            }
            this.m_surface.release();
            this.m_surface = null;
        }
        if (this.m_mediaCodec != null) {
            C1765120vvP.LIZ("TEAvcEncoder", "release mediaCodec");
            this.m_mediaCodec.release();
            this.m_mediaCodec = null;
            if (VEConfigCenter.getInstance().getValue("ve_mediacodec_resource_reasonable_distribute", false).booleanValue()) {
                TEMediaCodecResourceManager.freeCodecBlocksSize(this.m_width_align * this.m_height_align * this.m_frameRate, hashCode());
                TEMediaCodecResourceManager.sExistHWEncoder = false;
            }
        }
        Handler handler = this.mHandler;
        if (handler != null) {
            QmiHandler.removeCallbacksAndMessages2(handler, null);
            this.mHandler = null;
        }
    }

    private void setByteVC110BitHWDecoderFlag(boolean z) {
        this.m_bByteVC110BitHWDecoder = z;
    }

    public void enableEncodeBt601(boolean z) {
        this.mEnableEncodeBt601 = z;
    }

    public void enableOperatingRate(boolean z) {
        this.mEnableOperatingRate = z;
    }

    public void enableSmartEncoder(boolean z) {
        this.mEnableSmartEncoder = z;
    }

    public void setUseForRecorder(boolean z) {
        this.mUseForRecorder = z;
    }

    private ByteBuffer getInputBufferByIdx(int i) {
        return this.m_mediaCodec.getInputBuffer(i);
    }

    private ByteBuffer getOutputBufferByIdx(int i) {
        return this.m_mediaCodec.getOutputBuffer(i);
    }

    public static void setEncodeParams(C1755860vgT c1755860vgT) {
        StringBuilderCache.get().append("setEncodeParams ");
        throw null;
    }

    public static void setEncodeResolutionAlign(int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            ENCODE_RESOLUTION_ALIGN = i;
        }
    }

    private void setMediaCodecDecInstance(Object obj) {
        TEMediaCodecDecoder tEMediaCodecDecoder = (TEMediaCodecDecoder) obj;
        this.m_MediaCodecDecInstance = tEMediaCodecDecoder;
        if (tEMediaCodecDecoder == null) {
            C1765120vvP.LIZJ("TEAvcEncoder", "m_MediaCodecDecInstance is null");
        }
    }

    private void setProcessFlag(int i) {
        boolean z = true;
        if ((i & 1) == 0) {
            z = false;
        }
        this.m_bEncodeOESTexture = z;
    }

    public byte[] getCodecData(int i) {
        C1783830wPa c1783830wPa = this.m_lastCodecData;
        if (c1783830wPa != null) {
            return c1783830wPa.LIZ;
        }
        return null;
    }

    private void setBitRateMode(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        String[] strArr = {"BITRATE_MODE_CQ", "BITRATE_MODE_VBR", "BITRATE_MODE_CBR"};
        MediaCodecInfo.EncoderCapabilities encoderCapabilities = codecCapabilities.getEncoderCapabilities();
        int i = 0;
        do {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strArr[i]);
            sb.append(": ");
            sb.append(encoderCapabilities.isBitrateModeSupported(i));
            C1765120vvP.LIZ("TEAvcEncoder", StringBuilderCache.release(sb));
            i++;
        } while (i < 3);
        this.m_codecFormat.setInteger("bitrate-mode", 1);
    }

    public static void setSmartCodecPath(List<String> list) {
        mSmartCodecPathList.clear();
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("smartEncoder != null path1:");
            sb.append(list.get(0));
            sb.append(" path2:");
            sb.append(list.get(1));
            C1765120vvP.LJI("TEAvcEncoder", StringBuilderCache.release(sb));
            mSmartCodecPathList.addAll(list);
        }
    }

    private void setCacMode(MediaCodecInfo mediaCodecInfo) {
        if (Build.VERSION.SDK_INT >= 29) {
            String lowerCase = mediaCodecInfo.getName().toLowerCase();
            if (lowerCase.contains(".qcom.") || lowerCase.contains(".qti.")) {
                int value = VEConfigCenter.getInstance().getValue("ve_content_adaptive_coding_mode", -1);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set cac value = ");
                sb.append(value);
                C1765120vvP.LJI("TEAvcEncoder", StringBuilderCache.release(sb));
                if (value >= 0) {
                    this.m_codecFormat.setInteger("vendor.qti-ext-enc-content-adaptive-mode.value", value);
                }
            }
        }
    }

    private int reconfigureMediaFormat(MediaCodecInfo mediaCodecInfo) {
        boolean zBooleanValue;
        String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
        C1765120vvP.LIZ("TEAvcEncoder", "CodecNames:");
        for (String str : supportedTypes) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Codec: ");
            sb.append(str);
            C1765120vvP.LIZ("TEAvcEncoder", StringBuilderCache.release(sb));
        }
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(this.m_mime_type, this.m_width_align, this.m_height_align);
        this.m_codecFormat = mediaFormatCreateVideoFormat;
        mediaFormatCreateVideoFormat.setInteger("color-format", this.m_colorFormat);
        this.m_codecFormat.setInteger("bitrate", this.m_bitRate);
        int i = this.m_frameRate;
        long j = MAX_PRODUCT_OF_SIZE_AND_FPS;
        if (j > 0) {
            long j2 = j / (this.m_width_align * this.m_height_align);
            if (i > j2) {
                i = (int) j2;
            }
        }
        this.m_codecFormat.setInteger("frame-rate", i);
        this.m_codecFormat.setInteger("i-frame-interval", this.m_iFrameInternal);
        this.mGOPSize = i * this.m_iFrameInternal;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" m_colorspace ");
        sb2.append(this.m_colorspace);
        sb2.append(" m_bColorRangeFull ");
        sb2.append(this.m_bColorRangeFull);
        sb2.append(" m_colorTrc ");
        sb2.append(this.m_colorTrc);
        C1765120vvP.LJIIIIZZ("TEAvcEncoder", StringBuilderCache.release(sb2));
        this.m_codecFormat.setInteger("color-standard", this.m_colorspace);
        this.m_codecFormat.setInteger("color-range", this.m_bColorRangeFull);
        this.m_codecFormat.setInteger("color-transfer", this.m_colorTrc);
        if (this.mEnableEncodeBt601 && this.m_useInputSurface && (zBooleanValue = VEConfigCenter.getInstance().getValue("ve_encode_color_space_bt601", true).booleanValue())) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("enableEncodeColorSpace601: ");
            sb3.append(zBooleanValue);
            C1765120vvP.LJI("TEAvcEncoder", StringBuilderCache.release(sb3));
            this.m_codecFormat.setInteger("color-standard", 2);
            this.m_codecFormat.setInteger("color-range", 2);
            this.m_codecFormat.setInteger("color-transfer", 3);
        }
        setProfile(mediaCodecInfo.getCapabilitiesForType(this.m_mime_type));
        setCacMode(mediaCodecInfo);
        setQpParameters(mediaCodecInfo);
        setBFrames();
        this.mEncFrameCount = 0L;
        C1765120vvP.LJI("TEAvcEncoder", String.format("RequestSyncFrame width:[%d] height:[%d] frameRate:[%d] iFrameInternal:[%d] bitRate:[%d] colorFormat:[%d] codec_type:[%d] gop_size: [%d]", Integer.valueOf(this.m_width_align), Integer.valueOf(this.m_height_align), Integer.valueOf(this.m_frameRate), Integer.valueOf(this.m_iFrameInternal), Integer.valueOf(this.m_bitRate), Integer.valueOf(this.m_colorFormat), Integer.valueOf(this.m_codec_type), Long.valueOf(this.mGOPSize)));
        return 0;
    }

    private void setQpParameters(MediaCodecInfo mediaCodecInfo) {
        String value;
        boolean z;
        boolean z2;
        int i;
        if (this.m_codecFormat != null) {
            String lowerCase = mediaCodecInfo.getName().toLowerCase();
            if (!this.mUseForRecorder || (value = VEConfigCenter.getInstance().getValue("ve_encoder_qp_range_for_recorder", "")) == null || value.isEmpty()) {
                value = VEConfigCenter.getInstance().getValue("ve_encoder_qp_range", "");
            }
            String value2 = VEConfigCenter.getInstance().getValue("ve_encoder_initial_qp", "");
            if (value != null && !value.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            if (value2 != null && !value2.isEmpty()) {
                z2 = true;
            } else {
                z2 = false;
            }
            C1765120vvP.LIZ("TEAvcEncoder", "setQpParameters codecName:" + lowerCase + ", hasQpRangeJson:" + z + ", hasInitialQpJson:" + z2 + ", useForRecorder:" + this.mUseForRecorder);
            if (z) {
                try {
                    JSONObject jSONObject = new JSONObject(value);
                    if (!lowerCase.contains(".qcom.") && !lowerCase.contains(".qti.")) {
                        if (!lowerCase.contains(".exynos.") && !lowerCase.contains(".sec.")) {
                            if (lowerCase.contains(".mtk.")) {
                                setQpRange(JSONObjectProtectorUtils.getJSONObject(jSONObject, "mtk"), "mtk");
                            } else if (lowerCase.contains(".hisi.")) {
                                setQpRange(JSONObjectProtectorUtils.getJSONObject(jSONObject, "hisi"), "hisi");
                            } else {
                                setQpRange(JSONObjectProtectorUtils.getJSONObject(jSONObject, "others"), "others");
                            }
                        } else {
                            setQpRange(JSONObjectProtectorUtils.getJSONObject(jSONObject, "exynos"), "exynos");
                        }
                    } else {
                        setQpRange(JSONObjectProtectorUtils.getJSONObject(jSONObject, "qcom"), "qcom");
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ttve.mediacodec.TEAvcEncoder", "setQpParameters", "org/json/JSONException", ProfileManager.VERSION);
                    C1765120vvP.LJIIIIZZ("TEAvcEncoder", C1765120vvP.LJ("TEAvcEncoder", "setQpParameters, qp range json str parse error : " + e.getLocalizedMessage(), new C1765170vvU[0]));
                }
            }
            if (z2) {
                try {
                    JSONObject jSONObject2 = new JSONObject(value2);
                    if (lowerCase.contains(".qcom.") || lowerCase.contains(".qti.")) {
                        JSONObject jSONObject3 = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "qcom");
                        int i2 = JSONObjectProtectorUtils.getInt(jSONObject3, "i");
                        int i3 = JSONObjectProtectorUtils.getInt(jSONObject3, "p");
                        int i4 = JSONObjectProtectorUtils.getInt(jSONObject3, "b");
                        C1765120vvP.LIZ("TEAvcEncoder", "parse initial QP, I:" + i2 + " P:" + i3 + " B:" + i4);
                        if (i2 >= 1 && i2 <= 51) {
                            this.m_codecFormat.setInteger("vendor.qti-ext-enc-initial-qp.qp-i-enable", 1);
                            this.m_codecFormat.setInteger("vendor.qti-ext-enc-initial-qp.qp-i", i2);
                            i = 1;
                        } else {
                            i = 1;
                        }
                        if (i3 >= i && i3 <= 51) {
                            this.m_codecFormat.setInteger("vendor.qti-ext-enc-initial-qp.qp-p-enable", i);
                            this.m_codecFormat.setInteger("vendor.qti-ext-enc-initial-qp.qp-p", i3);
                            i = 1;
                        }
                        if (i4 >= i && i4 <= 51) {
                            this.m_codecFormat.setInteger("vendor.qti-ext-enc-initial-qp.qp-b-enable", i);
                            this.m_codecFormat.setInteger("vendor.qti-ext-enc-initial-qp.qp-b", i4);
                        }
                    }
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.ttve.mediacodec.TEAvcEncoder", "setQpParameters", "org/json/JSONException", ProfileManager.VERSION);
                    C1765120vvP.LJIIIIZZ("TEAvcEncoder", C1765120vvP.LJ("TEAvcEncoder", "setQpParameters, initial qp json str parse error : " + e2.getLocalizedMessage(), new C1765170vvU[0]));
                }
            }
        }
    }

    private int drainOutputBuffer(long j) throws JSONException {
        int length;
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        C1765120vvP.LIZ("TEAvcEncoder", "drainOutputBuffer before dequeueOutputBuffer");
        this.mBufferIndex = -1;
        try {
            int iDequeueOutputBuffer = this.m_mediaCodec.dequeueOutputBuffer(bufferInfo, j);
            this.mBufferIndex = iDequeueOutputBuffer;
            if (this.configByte == null && iDequeueOutputBuffer == -1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("configByte = null and mBufferIndex = MediaCodec.INFO_TRY_AGAIN_LATER, timeoutUs: ");
                sb.append(j);
                C1765120vvP.LJIIIIZZ("TEAvcEncoder", StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("HW_ENCODE drainOutputBuffer mBufferIndex ");
            sb2.append(this.mBufferIndex);
            sb2.append(" buffer-flag= ");
            sb2.append(bufferInfo.flags);
            C1765120vvP.LIZ("TEAvcEncoder", StringBuilderCache.release(sb2));
            while (true) {
                int i = this.mBufferIndex;
                if (i < 0) {
                    break;
                }
                int i2 = bufferInfo.size;
                byte[] bArr = new byte[i2];
                try {
                    ByteBuffer outputBufferByIdx = getOutputBufferByIdx(i);
                    outputBufferByIdx.position(bufferInfo.offset);
                    outputBufferByIdx.limit(bufferInfo.offset + bufferInfo.size);
                    outputBufferByIdx.get(bArr);
                    int i3 = bufferInfo.flags;
                    if (i3 == 2) {
                        C1765120vvP.LIZ("TEAvcEncoder", "HW_ENCODE drainOutputBuffer BUFFER_FLAG_CODEC_CONFIG");
                        this.configByte = bArr;
                    } else if (i3 == 1) {
                        C1765120vvP.LIZ("TEAvcEncoder", "HW_ENCODE drainOutputBuffer data BUFFER_FLAG_KEY_FRAME");
                        byte[] bArr2 = this.configByte;
                        if (bArr2 != null && bArr2.length > 4 && i2 > bArr2.length + 4) {
                            if (bArr[4] == bArr2[4] && (bArr[bArr2.length + 4] & 31) == 5) {
                                int length2 = i2 - bArr2.length;
                                byte[] bArr3 = new byte[length2];
                                System.arraycopy(bArr, bArr2.length, bArr3, 0, length2);
                                bArr = bArr3;
                            }
                        } else {
                            C1765120vvP.LIZJ("TEAvcEncoder", "I can't find configByte!!!! NEED extract from I frame!!!");
                        }
                        addOutputData(bArr, bufferInfo);
                        this.mPicEncodeCount++;
                    } else {
                        if (i3 == 4) {
                            C1765120vvP.LJI("TEAvcEncoder", "HW_ENCODE drainOutputBuffer BUFFER_FLAG_END_OF_STREAM");
                            this.mEndOfStream = true;
                            break;
                        }
                        C1765120vvP.LIZ("TEAvcEncoder", "HW_ENCODE drainOutputBuffer data");
                        addOutputData(bArr, bufferInfo);
                        this.mPicEncodeCount++;
                    }
                    try {
                        this.m_mediaCodec.releaseOutputBuffer(this.mBufferIndex, false);
                        this.mBufferIndex = this.m_mediaCodec.dequeueOutputBuffer(bufferInfo, j);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ttve.mediacodec.TEAvcEncoder", "drainOutputBuffer", "java/lang/Exception", ProfileManager.VERSION);
                        StringWriter stringWriter = new StringWriter();
                        e.printStackTrace(new PrintWriter(stringWriter));
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("releaseOutputBuffer exception:");
                        sb3.append(stringWriter);
                        String strLJ = C1765120vvP.LJ("TEAvcEncoder", StringBuilderCache.release(sb3), new C1765170vvU[0]);
                        C1765120vvP.LIZJ("TEAvcEncoder", strLJ);
                        reportErrorInfo("releaseOutputBuffer", strLJ);
                        return -214;
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.ttve.mediacodec.TEAvcEncoder", "drainOutputBuffer", "java/lang/Exception", ProfileManager.VERSION);
                    StringWriter stringWriter2 = new StringWriter();
                    e2.printStackTrace(new PrintWriter(stringWriter2));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("getOutputBufferByIdx exception:");
                    sb4.append(stringWriter2);
                    String strLJ2 = C1765120vvP.LJ("TEAvcEncoder", StringBuilderCache.release(sb4), new C1765170vvU[0]);
                    C1765120vvP.LIZJ("TEAvcEncoder", strLJ2);
                    reportErrorInfo("getOutputBufferByIdx", strLJ2);
                    return -214;
                }
            }
            if (this.mBufferIndex == -2) {
                C1765120vvP.LIZ("TEAvcEncoder", "HW_ENCODE drainOutputBuffer INFO_OUTPUT_FORMAT_CHANGED");
                try {
                    MediaFormat outputFormat = this.m_mediaCodec.getOutputFormat();
                    ByteBuffer byteBuffer = outputFormat.getByteBuffer("csd-0");
                    ByteBuffer byteBuffer2 = outputFormat.getByteBuffer("csd-1");
                    if (byteBuffer != null) {
                        byte[] bArr4 = (byte[]) byteBuffer.array().clone();
                        this.sps = bArr4;
                        length = bArr4.length;
                    } else {
                        length = 0;
                    }
                    if (byteBuffer2 != null) {
                        byte[] bArr5 = (byte[]) byteBuffer2.array().clone();
                        this.pps = bArr5;
                        length += bArr5.length;
                    }
                    byte[] bArr6 = new byte[length];
                    this.configByte = bArr6;
                    if (byteBuffer != null) {
                        byte[] bArr7 = this.sps;
                        System.arraycopy(bArr7, 0, bArr6, 0, bArr7.length);
                    }
                    if (byteBuffer2 != null) {
                        byte[] bArr8 = this.pps;
                        System.arraycopy(bArr8, 0, this.configByte, this.sps.length, bArr8.length);
                    }
                } catch (IllegalStateException e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.ttve.mediacodec.TEAvcEncoder", "drainOutputBuffer", "java/lang/IllegalStateException", ProfileManager.VERSION);
                    StringWriter stringWriter3 = new StringWriter();
                    e3.printStackTrace(new PrintWriter(stringWriter3));
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("getOutputFormat exception:");
                    sb5.append(stringWriter3);
                    String strLJ3 = C1765120vvP.LJ("TEAvcEncoder", StringBuilderCache.release(sb5), new C1765170vvU[0]);
                    C1765120vvP.LIZJ("TEAvcEncoder", strLJ3);
                    reportErrorInfo("getOutputFormat", strLJ3);
                    return -214;
                }
            }
            return 0;
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.ttve.mediacodec.TEAvcEncoder", "drainOutputBuffer", "java/lang/Exception", ProfileManager.VERSION);
            StringWriter stringWriter4 = new StringWriter();
            e4.printStackTrace(new PrintWriter(stringWriter4));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("dequeueOutputBuffer exception:");
            sb6.append(stringWriter4);
            String strLJ4 = C1765120vvP.LJ("TEAvcEncoder", StringBuilderCache.release(sb6), new C1765170vvU[0]);
            C1765120vvP.LIZJ("TEAvcEncoder", strLJ4);
            reportErrorInfo("drainOutputBuffer", strLJ4);
            return -214;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:(4:170|112|168|113)|(3:172|114|(1:(1:(2:121|(1:123)))(1:119))(2:124|(1:(1:127))(2:128|(1:133))))|164|140|(2:142|150)(1:145)|151) */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0340, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0341, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.s.a.ttve.mediacodec.TEAvcEncoder", "setProfile", "java/lang/IllegalArgumentException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        X.C1765120vvP.LJIIIIZZ("TEAvcEncoder", r10);
        r10 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0348 A[PHI: r10
      0x0348: PHI (r10v8 int) = (r10v7 int), (r10v16 int) binds: [B:144:0x0341, B:141:0x033d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0060 A[EDGE_INSN: B:174:0x0060->B:17:0x0060 BREAK  A[LOOP:0: B:13:0x0057->B:95:0x0243], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x018b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:182:? A[LOOP:1: B:25:0x00ba->B:182:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01cb  */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v10, types: [int] */
    /* JADX WARN: Type inference failed for: r10v4, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void setProfile(android.media.MediaCodecInfo.CodecCapabilities r23) {
        /*
            Method dump skipped, instructions count: 1021
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ttve.mediacodec.TEAvcEncoder.setProfile(android.media.MediaCodecInfo$CodecCapabilities):void");
    }

    public int getInfoByFlag(long[] jArr, int i) {
        if (i == 1) {
            C1783830wPa c1783830wPa = this.m_lastCodecData;
            jArr[0] = c1783830wPa.LIZIZ;
            jArr[1] = c1783830wPa.LIZJ;
            return 4;
        }
        return -1;
    }

    private void reportErrorInfo(String str, String str2) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("errFunction", str);
            jSONObject.put("errMessage", str2);
            jSONObject.put("useForRecorder", String.valueOf(this.mUseForRecorder));
            C1765520vw3.onEvent("vesdk_event_hwencode_error", jSONObject, "behavior");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttve.mediacodec.TEAvcEncoder", "reportErrorInfo", "org/json/JSONException", ProfileManager.VERSION);
            StringWriter stringWriter = new StringWriter();
            e.printStackTrace(new PrintWriter(stringWriter));
            C1765120vvP.LJIIIIZZ("TEAvcEncoder", C1765120vvP.LJ("TEAvcEncoder", str + ", " + str2 + ", Exception " + stringWriter, new C1765170vvU[0]));
        }
    }

    public static void setSmartCodecPath(List<String> list, float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("smartEncoder set path and vmaf, vmaf: f%");
        sb.append(f);
        C1765120vvP.LJI("TEAvcEncoder", StringBuilderCache.release(sb));
        mSmartCodecPathList.clear();
        if (list != null && !list.isEmpty()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("smartEncoder != null path1:");
            sb2.append(list.get(0));
            sb2.append(" path2:");
            sb2.append(list.get(1));
            C1765120vvP.LJI("TEAvcEncoder", StringBuilderCache.release(sb2));
            mSmartCodecPathList.addAll(list);
        }
        mVmaf = f;
    }

    private int videoSmartCodecProcess(long j, int i) {
        if (this.mSmartCodec != null) {
            float f = new MediaCodec.BufferInfo().size;
            this.mEncodedFrameSizeSum = f;
            this.mEncodedFrameSize = (int) (this.mEncodedFrameSize + f);
            this.mSmartCodec.getClass();
            C1765120vvP.LIZJ("TEAvcEncoder", "smartEncoder SmartCodecProcess failed");
            mSmartCodecPathList.clear();
            this.mSmartCodec.getClass();
            this.mSmartCodec = null;
            return -117;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("smartEncoder smartBitrate: ");
        sb.append(this.mSmartBitrate);
        sb.append(", needIFrame: ");
        sb.append(this.mNeedIFrame);
        C1765120vvP.LIZ("TEAvcEncoder", StringBuilderCache.release(sb));
        return 0;
    }

    private void addOutputData(byte[] bArr, MediaCodec.BufferInfo bufferInfo) {
        long jCeil;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("encode: pts queue size = ");
        sb.append(this.m_PTSQueue.size());
        sb.append(" avc sdata size= ");
        sb.append(this.AVCQueue.size());
        C1765120vvP.LIZ("TEAvcEncoder", StringBuilderCache.release(sb));
        if (this.m_PTSQueue.size() <= 0 && this.m_profile >= 8) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("encode: no available pts!!! profile ");
            sb2.append(this.m_profile);
            C1765120vvP.LJIIIIZZ("TEAvcEncoder", StringBuilderCache.release(sb2));
            return;
        }
        if (this.m_PTSQueue.size() <= 0) {
            C1765120vvP.LJIIIIZZ("TEAvcEncoder", "encode: no available pts!!!");
            return;
        }
        C1783830wPa c1783830wPa = new C1783830wPa();
        long j = bufferInfo.presentationTimeUs;
        if (j <= 0) {
            j = 0;
        }
        if (VEConfigCenter.getInstance().getValue("ve_enable_opt_hwencode_dts", false).booleanValue()) {
            if (j == this.m_PTSQueue.poll().longValue()) {
                jCeil = j;
            } else {
                jCeil = (long) Math.ceil((this.m_lastDts + Math.min(r2, j)) / 2.0f);
                if (!this.m_bPrintExistBFrame) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("exist B frame, pts = ");
                    sb3.append(j);
                    sb3.append(", dts = ");
                    sb3.append(jCeil);
                    C1765120vvP.LJI("TEAvcEncoder", StringBuilderCache.release(sb3));
                    this.m_bPrintExistBFrame = true;
                }
            }
            this.m_lastDts = jCeil;
        } else {
            long jLongValue = this.m_PTSQueue.poll().longValue();
            if (this.isSupportBFrame) {
                jCeil = jLongValue - 200000;
            } else {
                jCeil = j;
            }
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("isSupportBFrame:");
        sb4.append(this.isSupportBFrame);
        sb4.append(", dts = ");
        sb4.append(jCeil);
        sb4.append(", pts = ");
        sb4.append(j);
        sb4.append(" add codecdata-encode AVCQueue-size= ");
        sb4.append(this.AVCQueue.size());
        C1765120vvP.LIZ("TEAvcEncoder", StringBuilderCache.release(sb4));
        c1783830wPa.LIZ = bArr;
        c1783830wPa.LIZIZ = j;
        c1783830wPa.LIZJ = jCeil;
        try {
            this.AVCQueue.add(c1783830wPa);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttve.mediacodec.TEAvcEncoder", "addOutputData", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("Add data to AVCQueue FAILED! Packet lost! ");
            sb5.append(e.getLocalizedMessage());
            C1765120vvP.LIZJ("TEAvcEncoder", StringBuilderCache.release(sb5));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void setQpRange(org.json.JSONObject r23, java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 846
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ttve.mediacodec.TEAvcEncoder.setQpRange(org.json.JSONObject, java.lang.String):void");
    }

    public static Bitmap convertTexToBitmap(int i, int i2, int i3) {
        ByteBuffer textureToByteBuffer = readTextureToByteBuffer(i, i2, i3);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(textureToByteBuffer);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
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

    public void setOESSrcFrameParams(int i, int i2, int i3, boolean z) {
        this.m_OesSrcRotation = i;
        this.m_OesSrcWidth = i2;
        this.m_OesSrcHeight = i3;
        this.m_OesFlipY = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Oes Width:");
        sb.append(this.m_OesSrcWidth);
        sb.append(" Height:");
        sb.append(this.m_OesSrcHeight);
        sb.append(" FlipY:");
        sb.append(this.m_OesFlipY);
        sb.append(" rotation:");
        sb.append(this.m_OesSrcRotation);
        C1765120vvP.LJI("TEAvcEncoder", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x008f, code lost:
    
        if (r14.AVCQueue.size() >= 1) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0091, code lost:
    
        r0 = com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings.DEFAULT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0093, code lost:
    
        r0 = drainOutputBuffer(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0097, code lost:
    
        if (r0 == 0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0099, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:?, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int encodeYUV420(byte[] r15, int r16, int r17, long r18) throws org.json.JSONException, android.media.MediaCodec.CryptoException {
        /*
            r14 = this;
            r10 = r17
            long r1 = r14.mLastEncodeFramePTS
            r11 = r18
            int r0 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            java.lang.String r4 = "TEAvcEncoder"
            r9 = 0
            if (r0 != 0) goto L13
            java.lang.String r0 = "inputBuffer repeat"
            X.C1765120vvP.LIZ(r4, r0)
            return r9
        L13:
            android.media.MediaCodec r2 = r14.m_mediaCodec     // Catch: java.lang.Exception -> L9c
            r0 = 0
            int r8 = r2.dequeueInputBuffer(r0)     // Catch: java.lang.Exception -> L9c
            r7 = 30
            r5 = 0
        L1e:
            r2 = 10000(0x2710, double:4.9407E-320)
            if (r8 >= 0) goto L48
            if (r7 <= 0) goto L88
            java.lang.StringBuilder r8 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L9a
            java.lang.String r6 = "HW_ENCODE no inputBuffer maxCount = "
            r8.append(r6)     // Catch: java.lang.Exception -> L9a
            r8.append(r7)     // Catch: java.lang.Exception -> L9a
            java.lang.String r6 = com.bytedance.memoryx.StringBuilderCache.release(r8)     // Catch: java.lang.Exception -> L9a
            X.C1765120vvP.LIZ(r4, r6)     // Catch: java.lang.Exception -> L9a
            int r5 = r14.drainOutputBuffer(r0)     // Catch: java.lang.Exception -> L9a
            if (r5 == 0) goto L3e
            goto L47
        L3e:
            android.media.MediaCodec r6 = r14.m_mediaCodec     // Catch: java.lang.Exception -> L9a
            int r8 = r6.dequeueInputBuffer(r2)     // Catch: java.lang.Exception -> L9a
            int r7 = r7 + (-1)
            goto L1e
        L47:
            return r5
        L48:
            java.nio.ByteBuffer r3 = r14.getInputBufferByIdx(r8)     // Catch: java.lang.Exception -> L9a
            r3.clear()     // Catch: java.lang.Exception -> L9a
            java.lang.StringBuilder r6 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L9a
            java.lang.String r2 = "inputBuffer "
            r6.append(r2)     // Catch: java.lang.Exception -> L9a
            r6.append(r3)     // Catch: java.lang.Exception -> L9a
            java.lang.String r2 = ", inputBufferIndex = "
            r6.append(r2)     // Catch: java.lang.Exception -> L9a
            r6.append(r8)     // Catch: java.lang.Exception -> L9a
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r6)     // Catch: java.lang.Exception -> L9a
            X.C1765120vvP.LIZ(r4, r2)     // Catch: java.lang.Exception -> L9a
            int r2 = r3.capacity()     // Catch: java.lang.Exception -> L9a
            if (r10 <= r2) goto L74
            int r10 = r3.capacity()     // Catch: java.lang.Exception -> L9a
        L74:
            r2 = r16
            r3.put(r15, r2, r10)     // Catch: java.lang.Exception -> L9a
            android.media.MediaCodec r7 = r14.m_mediaCodec     // Catch: java.lang.Exception -> L9a
            r13 = r9
            r7.queueInputBuffer(r8, r9, r10, r11, r13)     // Catch: java.lang.Exception -> L9a
            r14.mLastEncodeFramePTS = r11     // Catch: java.lang.Exception -> L9a
            long r2 = r14.mPicBufferCount     // Catch: java.lang.Exception -> L9a
            r6 = 1
            long r2 = r2 + r6
            r14.mPicBufferCount = r2     // Catch: java.lang.Exception -> L9a
        L88:
            java.util.concurrent.LinkedBlockingQueue<X.0wPa> r2 = r14.AVCQueue     // Catch: java.lang.Exception -> L9a
            int r3 = r2.size()     // Catch: java.lang.Exception -> L9a
            r2 = 1
            if (r3 >= r2) goto L93
            r0 = 10000(0x2710, double:4.9407E-320)
        L93:
            int r0 = r14.drainOutputBuffer(r0)     // Catch: java.lang.Exception -> L9a
            if (r0 == 0) goto Ldb
            return r0
        L9a:
            r6 = move-exception
            goto L9e
        L9c:
            r6 = move-exception
            r5 = 0
        L9e:
            java.lang.String r2 = "java/lang/Exception"
            java.lang.String r1 = "1"
            java.lang.String r0 = "c.s.a.ttve.mediacodec.TEAvcEncoder"
            java.lang.String r3 = "encodeYUV420"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r0, r3, r2, r1)
            java.io.StringWriter r2 = new java.io.StringWriter
            r2.<init>()
            java.io.PrintWriter r0 = new java.io.PrintWriter
            r0.<init>(r2)
            r6.printStackTrace(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "encodeYUV420, ret: "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = ", Exception "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.0vvU[] r0 = new X.C1765170vvU[r9]
            java.lang.String r0 = X.C1765120vvP.LJ(r4, r1, r0)
            X.C1765120vvP.LJIIIIZZ(r4, r0)
            r14.reportErrorInfo(r3, r0)
            r0 = 0
        Ldb:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ttve.mediacodec.TEAvcEncoder.encodeYUV420(byte[], int, int, long):int");
    }

    public int encodeVideoFromBuffer(int i, long j, boolean z, boolean z2) throws JSONException, MediaCodec.CryptoException, IOException {
        int i2;
        int length = 0;
        if (!this.m_bSuccessInit) {
            return 0;
        }
        if (this.m_mediaCodec == null) {
            return -211;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HW_ENCODE encodeVideoFromBuffer start isSignalEndStream = ");
        sb.append(z);
        sb.append(", mEndOfStream = ");
        sb.append(this.mEndOfStream);
        sb.append(", size= ");
        sb.append(i);
        C1765120vvP.LIZ("TEAvcEncoder", StringBuilderCache.release(sb));
        this.m_PTSQueue.offer(Long.valueOf(j));
        if (this.m_isNeedReconfigure || (this.m_configStatus & 4) != 0) {
            if (this.m_mediaCodec != null && this.m_configStatus == 1) {
                Bundle bundle = new Bundle();
                bundle.putInt("video-bitrate", this.m_bitRate);
                this.m_mediaCodec.setParameters(bundle);
                this.m_configStatus = 0;
            } else {
                restartEncoder();
            }
            this.m_isNeedReconfigure = false;
        }
        if (z2 && (VERuntime.getInstance().isTransitionKeyFrameEnable() || VERuntime.getInstance().getTransitionKeyFrameVersion() > -1)) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("request-sync", 0);
            bundle2.putInt("video-bitrate", (int) (this.m_bitRate * this.m_TransitionKeyframeRatio));
            this.m_mediaCodec.setParameters(bundle2);
        }
        if (this.m_encodeStartTime == -1) {
            this.m_encodeStartTime = System.nanoTime();
        }
        int iDrainOutputBuffer = drainOutputBuffer(0L);
        if (iDrainOutputBuffer != 0) {
            return iDrainOutputBuffer;
        }
        if (!z) {
            C1765120vvP.LIZ("TEAvcEncoder", "HW_ENCODE encodeYUV420");
            int iEncodeYUV420 = encodeYUV420(this.mByteBuf.array(), this.mByteBuf.arrayOffset(), i, j);
            if (iEncodeYUV420 != 0) {
                return iEncodeYUV420;
            }
        } else {
            if (this.AVCQueue.isEmpty()) {
                i2 = 300;
            } else {
                i2 = 30;
            }
            while (!this.mEndOfStream) {
                C1765120vvP.LJI("TEAvcEncoder", "HW_ENCODE signal flush() from buffer");
                try {
                    this.m_mediaCodec.queueInputBuffer(this.m_mediaCodec.dequeueInputBuffer(ImSdkSlowDbOpCostLimitSettings.DEFAULT), 0, 0, 0L, 4);
                    int iDrainOutputBuffer2 = drainOutputBuffer(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                    if (iDrainOutputBuffer2 != 0) {
                        return iDrainOutputBuffer2;
                    }
                    if (this.mBufferIndex >= 0 || i2 - 1 <= 0) {
                        break;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ttve.mediacodec.TEAvcEncoder", "encodeVideoFromBuffer", "java/lang/Exception", ProfileManager.VERSION);
                    StringWriter stringWriter = new StringWriter();
                    e.printStackTrace(new PrintWriter(stringWriter));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("encodeVideoFromBuffer, TER_MEDIA_CODEC_SIG_END_EXCEPTION, Exception ");
                    sb2.append(stringWriter);
                    String strLJ = C1765120vvP.LJ("TEAvcEncoder", StringBuilderCache.release(sb2), new C1765170vvU[0]);
                    C1765120vvP.LJIIIIZZ("TEAvcEncoder", strLJ);
                    reportErrorInfo("encodeVideoFromBuffer", strLJ);
                    return -213;
                }
            }
            if (!this.mEndOfStream && this.AVCQueue.isEmpty()) {
                C1765120vvP.LIZJ("TEAvcEncoder", "encodeVideoFromBuffer - Timeout waiting for encoder finish!");
                return -211;
            }
        }
        C1783830wPa c1783830wPaPoll = this.AVCQueue.poll();
        this.m_lastCodecData = c1783830wPaPoll;
        if (c1783830wPaPoll != null) {
            length = c1783830wPaPoll.LIZ.length;
            this.mPicSendCount++;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("encodeVideoFromBuffer, HW_ENCODE AVCQueue = ");
        sb3.append(this.AVCQueue.size());
        sb3.append(", mPicSendCount = ");
        sb3.append(this.mPicSendCount);
        sb3.append(", mPicBufferCount = ");
        sb3.append(this.mPicBufferCount);
        sb3.append(", mPicEncodeCount = ");
        sb3.append(this.mPicEncodeCount);
        C1765120vvP.LIZ("TEAvcEncoder", StringBuilderCache.release(sb3));
        return length;
    }

    private void setEncoder(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, double d, int i9, int i10, int i11) {
        this.m_configStatus = 0;
        this.m_codec_type = i;
        VEVideoEncodeSettings.ENCODE_STANDARD encode_standard = VEVideoEncodeSettings.ENCODE_STANDARD.ENCODE_STANDARD_ByteVC1;
        if (i == encode_standard.ordinal()) {
            this.m_mime_type = "video/hevc";
        } else if (i == VEVideoEncodeSettings.ENCODE_STANDARD.ENCODE_STANDARD_MPEG4.ordinal()) {
            this.m_mime_type = "video/mp4v-es";
        } else {
            this.m_mime_type = "video/avc";
        }
        if (i2 > 0) {
            this.m_width = i2;
            this.m_width_align = i2;
        }
        if (i3 > 0) {
            this.m_height = i3;
            this.m_height_align = i3;
        }
        Math.min(this.m_width_align, this.m_height_align);
        if (this.m_useInputSurface) {
            int i12 = this.m_width_align;
            int i13 = ENCODE_RESOLUTION_ALIGN;
            if (i12 % i13 != 0) {
                this.m_width_align = ((i12 / i13) + 1) * i13;
            }
            int i14 = this.m_height_align;
            if (i14 % i13 != 0) {
                this.m_height_align = ((i14 / i13) + 1) * i13;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Encoder set OutResolution align: ");
            sb.append(ENCODE_RESOLUTION_ALIGN);
            sb.append(", dstResolution: ");
            sb.append(this.m_width_align);
            sb.append("*");
            sb.append(this.m_height_align);
            sb.append(", srcResolution: ");
            sb.append(this.m_width);
            sb.append("*");
            sb.append(this.m_height);
            C1765120vvP.LJIIIIZZ("TEAvcEncoder", StringBuilderCache.release(sb));
        }
        if (i4 > 0) {
            if (!VEConfigCenter.getInstance().getValue("veabtest_aboffline_performance", false).booleanValue() && VEConfigCenter.getInstance().getValue("ve_enable_limit_min_encode_fps", true).booleanValue() && i4 < MIN_FRAME_RATE) {
                C1765120vvP.LJIIIIZZ("TEAvcEncoder", String.format(Locale.getDefault(), "_frameRate:[%d] is too small, change to %d", Integer.valueOf(i4), Integer.valueOf(MIN_FRAME_RATE)));
                i4 = MIN_FRAME_RATE;
            }
            if (i4 > MAX_FRAME_RATE) {
                C1765120vvP.LJIIIIZZ("TEAvcEncoder", String.format(Locale.getDefault(), "_frameRate:[%d] is too large, change to %d", Integer.valueOf(i4), Integer.valueOf(MAX_FRAME_RATE)));
                i4 = MAX_FRAME_RATE;
            }
            if (this.m_frameRate != i4) {
                this.m_frameRate = i4;
                if (i4 < this.m_iFrameInternal) {
                    this.m_iFrameInternal = i4;
                }
                this.m_isNeedReconfigure = true;
                this.m_configStatus |= 2;
            }
        }
        if (i5 > 0) {
            this.m_maxBitRate = i5;
            if (this.m_bitRate != i5) {
                this.m_bitRate = i5;
                this.m_isNeedReconfigure = true;
                this.m_configStatus |= 1;
            }
        }
        if (i6 >= 0) {
            this.m_iFrameInternal = i6;
        }
        if (i7 > 0) {
            this.m_colorFormat = i7;
        }
        if (this.m_codec_type == encode_standard.ordinal()) {
            if (this.m_useHDR10Bit) {
                this.m_profile = 4096;
            } else {
                this.m_profile = 1;
            }
        } else {
            this.m_profile = MathUtils.clamp(i8, 1, 64);
        }
        this.m_dHpBitrateRatio = d;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setEncoder, m_mime_type = ");
        sb2.append(this.m_mime_type);
        sb2.append(", bitRate = ");
        sb2.append(this.m_bitRate);
        sb2.append(", maxBitRate = ");
        sb2.append(this.m_maxBitRate);
        sb2.append(", m_dHpBitrateRatio = ");
        sb2.append(this.m_dHpBitrateRatio);
        C1765120vvP.LJI("TEAvcEncoder", StringBuilderCache.release(sb2));
        this.m_colorspace = i9;
        this.m_bColorRangeFull = i10;
        this.m_colorTrc = i11;
    }

    public int initEncoder(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, double d, boolean z, int i9, int i10, int i11, double d2, int i12, boolean z2, boolean z3, int i13, int i14, boolean z4) throws JSONException, IOException {
        boolean z5;
        if (!this.mUseForRecorder) {
            initializeHookImageCopy();
        }
        if (i12 > 0) {
            setEncodeResolutionAlign(i12);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("m_mediaCodec initEncoder == enter transitionRatio ");
        sb.append(d2);
        C1765120vvP.LJI("TEAvcEncoder", StringBuilderCache.release(sb));
        this.m_pageMode = i13;
        this.m_streamID = i14;
        if (!this.mUseForRecorder) {
            if (!VEConfigCenter.getInstance().getValue("ve_enable_compile_hw_encoder_opt", false).booleanValue() && !VEConfigCenter.getInstance().getValue("veabtest_aboffline_jy_android", false).booleanValue()) {
                z5 = false;
            } else {
                z5 = true;
            }
            this.isEnableHwEncoderOpt = z5;
        }
        this.m_useInputSurface = z;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isEnableHwEncoderOpt=");
        sb2.append(this.isEnableHwEncoderOpt);
        sb2.append(", m_useInputSurface=");
        sb2.append(this.m_useInputSurface);
        C1765120vvP.LJI("TEAvcEncoder", StringBuilderCache.release(sb2));
        if (this.m_useInputSurface) {
            this.m_colorFormat = 2130708361;
        } else {
            this.m_colorFormat = i5;
        }
        if (i9 == 6) {
            this.m_useHDR10Bit = true;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("HDR content detected: ");
            sb3.append(this.m_useHDR10Bit);
            C1765120vvP.LJI("TEAvcEncoder", StringBuilderCache.release(sb3));
            checkHDR10bitSupport();
            if (!this.m_useHDR10Bit) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("Hardware doesn't support 10bit HDR encode: ");
                sb4.append(this.m_useHDR10Bit);
                C1765120vvP.LJI("TEAvcEncoder", StringBuilderCache.release(sb4));
                return -200;
            }
        }
        setEncoder(i, i2, i3, i4, i7, i6, this.m_colorFormat, i8, d, i9, i10, i11);
        if (d2 > 0.0d && d2 < 5.0d) {
            this.m_TransitionKeyframeRatio = d2;
        }
        this.m_isNeedReconfigure = true;
        this.m_bSuccessInit = true;
        this.m_bSignalEndOfStream = false;
        this.m_bEncoderGLContextReuse = z2;
        this.m_bEncoderBanExtraDataLoop = z3;
        this.m_bEncodeGLFinish = z4;
        this.mbEnableNewThreadModel = VEConfigCenter.getInstance().getValue("ve_kernel_enable_new_thread_model_for_edit_compile", false).booleanValue();
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("avcencoder glcontext reuse: ");
        sb5.append(this.m_bEncoderGLContextReuse);
        sb5.append(", m_bEncoderBanExtraDataLoop=");
        sb5.append(this.m_bEncoderBanExtraDataLoop);
        sb5.append(", m_bEncodeGLFinish=");
        sb5.append(this.m_bEncodeGLFinish);
        sb5.append(", mbEnableNewThreadModel = ");
        sb5.append(this.mbEnableNewThreadModel);
        C1765120vvP.LJI("TEAvcEncoder", StringBuilderCache.release(sb5));
        int iConfigEncode = configEncode();
        if (iConfigEncode < 0) {
            if (VEConfigCenter.getInstance().getValue("ve_mediacodec_resource_reasonable_distribute", false).booleanValue()) {
                TEMediaCodecResourceManager.freeCodecBlocksSize(this.m_width_align * this.m_height_align * this.m_frameRate, hashCode());
            }
        } else if (iConfigEncode == 0 && this.m_bEncoderBanExtraDataLoop && (iConfigEncode = startEncoder()) != 0) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("Start encoder failed on initEncoder: ");
            sb6.append(iConfigEncode);
            C1765120vvP.LIZJ("TEAvcEncoder", StringBuilderCache.release(sb6));
        }
        int value = VEConfigCenter.getInstance().getValue("ve_hardware_encode_fallback", 0);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("Hardware video encoder fallback mode =");
        sb7.append(value);
        C1765120vvP.LIZ("TEAvcEncoder", StringBuilderCache.release(sb7));
        int i15 = VERuntimeConfig.LJ;
        VERuntimeConfig.HwEncFallBackMode hwEncFallBackMode = VERuntimeConfig.HwEncFallBackMode.VIDEO_ENC_INIT_FALLBACK;
        if (i15 != hwEncFallBackMode.getValue() && value != hwEncFallBackMode.getValue()) {
            List<String> list = mSmartCodecPathList;
            if (list != null && !list.isEmpty() && this.mEnableSmartEncoder && this.m_streamID == 1) {
                String value2 = VEConfigCenter.getInstance().getValue("ve_smartcodec_video_json_setting", "");
                if (value2 != null && !value2.isEmpty()) {
                    mJsonSettings = value2;
                }
                try {
                    String str = mJsonSettings;
                    if (str != null && !str.isEmpty()) {
                        JSONObject jSONObject = new JSONObject(mJsonSettings);
                        JSONObject jSONObject2 = new JSONObject();
                        String str2 = "unknow";
                        if (i == VEVideoEncodeSettings.ENCODE_STANDARD.ENCODE_STANDARD_ByteVC1.ordinal()) {
                            str2 = "bytevc1";
                        } else if (i == VEVideoEncodeSettings.ENCODE_STANDARD.ENCODE_STANDARD_H264.ordinal()) {
                            str2 = "bytevc0";
                        }
                        jSONObject2.put("codec_type", str2);
                        jSONObject2.put("hard_ware", this.m_hardWare);
                        jSONObject2.put("upload_speed", m_uploadSpeed);
                        jSONObject2.put("delta_vmaf", mVmaf);
                        jSONObject.put("param", jSONObject2);
                        mJsonSettings = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    }
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("smartEncoder jsonSettings: ");
                    sb8.append(mJsonSettings);
                    C1765120vvP.LJI("TEAvcEncoder", StringBuilderCache.release(sb8));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ttve.mediacodec.TEAvcEncoder", "initEncoder", "org/json/JSONException", ProfileManager.VERSION);
                    mJsonSettings = "";
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("smartCodec jsonSettings error: ");
                    sb9.append(e.getLocalizedMessage());
                    C1765120vvP.LIZJ("TEAvcEncoder", StringBuilderCache.release(sb9));
                }
            }
            file_count = 0;
            return iConfigEncode;
        }
        C1765120vvP.LIZJ("TEAvcEncoder", "TESTING! HW VIDEO ENC INIT FALLBACK");
        return -1;
    }
}
