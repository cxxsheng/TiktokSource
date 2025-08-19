package com.ss.android.vesdk;

import X.C02P1;
import X.C0IPW;
import X.C0IPX;
import X.C1094860eUL;
import X.C1755330vfc;
import X.C1755350vfe;
import X.C1755430vfm;
import X.C1755440vfn;
import X.C1755540vfx;
import X.C1755560vfz;
import X.C1755580vg1;
import X.C1755610vg4;
import X.C1755620vg5;
import X.C1755630vg6;
import X.C1755640vg7;
import X.C1755690vgC;
import X.C1755730vgG;
import X.C1755760vgJ;
import X.C1755770vgK;
import X.C1755860vgT;
import X.C1755910vgY;
import X.C1756080vgp;
import X.C1763960vtX;
import X.C1763970vtY;
import X.C1765120vvP;
import X.C1765520vw3;
import X.C1768290w0W;
import X.HandlerC1755820vgP;
import X.InterfaceC1097140eY1;
import X.InterfaceC1098760ead;
import X.InterfaceC1114780f0T;
import X.InterfaceC1114790f0U;
import X.InterfaceC1114870f0c;
import X.InterfaceC1755340vfd;
import X.InterfaceC1755380vfh;
import X.InterfaceC1755390vfi;
import X.InterfaceC1755570vg0;
import X.InterfaceC1755590vg2;
import X.InterfaceC1755660vg9;
import X.InterfaceC1755670vgA;
import X.InterfaceC1755700vgD;
import X.InterfaceC1755740vgH;
import X.InterfaceC1755750vgI;
import X.InterfaceC1755780vgL;
import X.InterfaceC1755790vgM;
import X.InterfaceC1755800vgN;
import X.InterfaceC1755810vgO;
import X.InterfaceC1755840vgR;
import X.InterfaceC1755850vgS;
import X.InterfaceC1755870vgU;
import X.InterfaceC1755890vgW;
import X.InterfaceC1755930vga;
import X.InterfaceC1755970vge;
import X.InterfaceC1755980vgf;
import X.InterfaceC1755990vgg;
import X.InterfaceC1756000vgh;
import X.InterfaceC1756010vgi;
import X.InterfaceC730850Seu;
import X.InterfaceC730860Sev;
import X.InterfaceC730870Sew;
import X.InterfaceC783270UhG;
import X.RunnableC1755370vfg;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.MediaExtractor;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.heytap.mcssdk.constant.MessageConstant;
import com.huawei.updatesdk.service.appmgr.bean.a;
import com.ss.android.medialib.FFMpegInvoker;
import com.ss.android.ttve.common.TETrackIndexManager;
import com.ss.android.ttve.mediacodec.TEAvcEncoder;
import com.ss.android.ttve.mediacodec.TEMediaCodecDecoder;
import com.ss.android.ttve.model.MVInfoBean;
import com.ss.android.ttve.model.MVResourceBean;
import com.ss.android.ttve.model.VEAudioTrackIndex;
import com.ss.android.ttve.model.VEMVAudioAlgorithmResult;
import com.ss.android.ttve.nativePort.TEInterface;
import com.ss.android.ttve.nativePort.TEReverseCallback;
import com.ss.android.ttve.nativePort.TEVideoUtils;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateOnFrameAvailableListener;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.vesdk.VEBitmapWithInfo;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEConfigCenter;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VEMVAlgorithmConfig;
import com.ss.android.vesdk.VERecordData;
import com.ss.android.vesdk.VERuntimeConfig;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.android.vesdk.algorithm.VEAlgorithmRuntimeParamKey;
import com.ss.android.vesdk.clipparam.VEAICutOutClipParam;
import com.ss.android.vesdk.clipparam.VEAlgorithmPath;
import com.ss.android.vesdk.clipparam.VEClipAlgorithmParam;
import com.ss.android.vesdk.clipparam.VEClipAuxiliaryParam;
import com.ss.android.vesdk.clipparam.VEClipParam;
import com.ss.android.vesdk.clipparam.VEClipSourceParam;
import com.ss.android.vesdk.clipparam.VEClipTimelineParam;
import com.ss.android.vesdk.clipparam.VEClipVideoFileInfoParam;
import com.ss.android.vesdk.clipparam.VECommonClipParam;
import com.ss.android.vesdk.filterparam.VEBaseFilterParam;
import com.ss.android.vesdk.filterparam.VECanvasFilterParam;
import com.ss.android.vesdk.filterparam.VEEffectFilterParam;
import com.ss.android.vesdk.filterparam.VERepeatFilterParam;
import com.ss.android.vesdk.filterparam.VESlowMotionFilterParam;
import com.ss.android.vesdk.filterparam.VEStickerPinAreaParam;
import com.ss.android.vesdk.filterparam.VETransitionFilterParam;
import com.ss.android.vesdk.filterparam.VEVideoTransformFilterParam;
import com.ss.android.vesdk.jni.TEAudioEffectInterface;
import com.ss.android.vesdk.runtime.VEEditorResManager;
import com.ss.android.vesdk.runtime.VEPublishSettingManager;
import com.ss.android.vesdk.runtime.VERuntime;
import com.ss.android.vesdk.settings.VEVideoCompileEncodeSettings;
import com.ss.android.vesdk.settings.VEVideoSWEncodeSettings;
import com.ss.android.vesdk.utils.BitmapLoader;
import com.ss.android.vesdk.utils.DigestUtils;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class VEEditor implements SurfaceTexture.OnFrameAvailableListener {
    public static volatile boolean mSAutoPrepare = true;
    public DelegateOnFrameAvailableListener _d_p;
    public long editor_time;
    public volatile InterfaceC1756000vgh mAsyncReleaseEngineListener;
    public volatile InterfaceC1755750vgI mAudioDisplayListener;
    public boolean mAutoPrepare;
    public boolean mBCompileHighQualityGif;
    public boolean mBReversePlay;
    public int mBackGroundColor;
    public C1755730vgG mBusinessManager;
    public boolean mCancelReverse;
    public int mCanvasWrapFilterIndex;
    public volatile VEListener.VEEditorCompileListener mCompileListener;
    public String mCompileType;
    public int mConcatVideoErrorForInvalidCodecs;
    public final String mConcatVideoPath;
    public Bitmap mCurrentBmp;
    public int mEditorMode;
    public InterfaceC1755840vgR mEncoderDataCallback;
    public InterfaceC1114790f0U mEncoderListener;
    public boolean mFirstFrameDrawed;
    public volatile InterfaceC730870Sew mFirstFrameListener;
    public boolean mFirstTimeSurfaceCreate;
    public InterfaceC1755850vgS mGetCompileFirstFrameCallback;
    public InterfaceC1755740vgH mGetCompileFirstFrameListener;
    public InterfaceC1755590vg2 mGetImageCallback;
    public InterfaceC730850Seu mGetImageListener;
    public InterfaceC1755590vg2 mGetSeekFrameCallback;
    public InterfaceC730850Seu mGetSeekFrameListener;
    public int mInPoint;
    public int mInitDisplayHeight;
    public int mInitDisplayWidth;
    public VESize mInitSize;
    public boolean mInitSuccess;
    public AtomicBoolean mIsDestroying;
    public volatile InterfaceC1755660vg9 mKeyFrameListener;
    public Map<Integer, String> mKeyFrameMap;
    public int mMasterTrackIndex;
    public InterfaceC1755890vgW mMattingCallback;
    public volatile InterfaceC1755970vge mMattingListener;
    public HandlerC1755820vgP mMessageHandler;
    public InterfaceC1755570vg0 mOpenGLCallback;
    public int mOutPoint;
    public String mOutputFile;
    public int mPageMode;
    public float mPlayFps;
    public boolean mReDrawSurface;
    public boolean mReDrawSurfaceOnce;
    public VERecordData mRecordData;
    public VEEditorResManager mResManager;
    public boolean mReverseDone;
    public volatile InterfaceC730860Sev mSeekListener;
    public Surface mSurface;
    public SurfaceHolder.Callback2 mSurfaceCallback;
    public volatile InterfaceC1755700vgD mSurfaceCreatedDoneListener;
    public int mSurfaceHeight;
    public SurfaceTexture mSurfaceTexture;
    public SurfaceView mSurfaceView;
    public int mSurfaceWidth;
    public C0IPW mTEMonitorFilterMgr;
    public InterfaceC1755810vgO mTeCommonErrorCallback;
    public InterfaceC1755810vgO mTeCommonInfoCallback;
    public final TextureView.SurfaceTextureListener mTextureListener;
    public TextureView mTextureView;
    public TETrackIndexManager mTrackIndexManager;
    public String mUsageType;
    public VECommonCallback mUserCommonErrorCallback;
    public VECommonCallback mUserCommonInfoCallback;
    public int mVideoBackGroundColor;
    public TEInterface mVideoEditor;
    public VIDEO_GRAVITY mVideoGravity;
    public VIDEO_RATIO mVideoOutRes;
    public volatile InterfaceC1114870f0c mVideoOutputListener;
    public VIDEO_SCALETYPE mVideoScaletype;
    public InterfaceC1755780vgL mWrapperAudioExtend;
    public InterfaceC1755390vfi mWrapperBingo;
    public InterfaceC1755790vgM mWrapperFilter;
    public InterfaceC1755380vfh mWrapperMV;
    public InterfaceC1755800vgN mWrapperSequence;
    public InterfaceC1755340vfd mWrapperSticker;
    public Boolean mbSeparateAV;
    public int miCacheHitCount;
    public int miCacheMissCount;
    public int miFrameCount;
    public InterfaceC1755870vgU mkeyFrameCallback;
    public long mlCompileStartTime;
    public long mlCurTimeMS;
    public long mlFirstFrameWithoutSurfaceTimeMS;
    public long mlFirstPlayTimeMS;
    public long mlFirstSeekTimeMS;
    public long mlInitTimeMS;
    public long mlLastSeekTimeMS;
    public long mlLastTimeMS;
    public long model_sequence_time;
    public RunnableC1755370vfg mp4ToGIFConverter;
    public float rotate;
    public float scaleH;
    public float scaleW;
    public VETimelineParams veTimelineParams;
    public String waterMarkFile;
    public double waterMarkHeight;
    public double waterMarkOffsetX;
    public double waterMarkOffsetY;
    public double waterMarkWidth;
    public static Map<String, Pair<Long, String>> mFileInfoCacheMap = new HashMap();
    public static final Object mCompileProbeLock = new Object();
    public static volatile boolean mCompileProbeRunning = false;
    public static int genReverseCount = 0;

    public enum PREVIEW_SCALE_MODE {
        SCALE_MODE_CENTER_CROP,
        SCALE_MODE_CENTER_INSIDE,
        SCALE_MODE_FIT_FULL
    }

    public enum SCALE_MODE {
        SCALE_MODE_CENTER_INSIDE,
        SCALE_MODE_CENTER_CROP,
        SCALE_MODE_CENTER_INSIDE_WITH_2DENGINE,
        SCALE_MODE_FIT_START_WITH_2DENGINE,
        SCALE_MODE_FIT_END_WITH_2DENGINE,
        SCALE_MODE_CANVAS
    }

    /* loaded from: classes10.dex */
    public enum TIME_MODE {
        EDITOR_NORMAl_MODE,
        EDITOR_SLOMO_MODE
    }

    /* loaded from: classes9.dex */
    public enum VEGetCompileFirstFrameType {
        GET_COMPILE_FIRST_FRAME_TYPE_VEBITMAP,
        GET_COMPILE_FIRST_FRAME_TYPE_BITMAP,
        GET_COMPILE_FIRST_FRAME_TYPE_DATA
    }

    /* loaded from: classes19.dex */
    public enum VIDEO_GRAVITY {
        ALIGN_PARENT_LEFT,
        ALIGN_PARENT_TOP,
        ALIGN_PARENT_RIGHT,
        ALIGN_PARENT_BOTTOM,
        CENTER_IN_PARENT,
        CENTER_HORIZONTAL,
        CENTER_VERTICAL
    }

    /* loaded from: classes13.dex */
    public enum VIDEO_RATIO {
        VIDEO_OUT_RATIO_1_1,
        VIDEO_OUT_RATIO_4_3,
        VIDEO_OUT_RATIO_3_4,
        VIDEO_OUT_RATIO_16_9,
        VIDEO_OUT_RATIO_9_16,
        VIDEO_OUT_RATIO_ORIGINAL
    }

    /* loaded from: classes19.dex */
    public enum VIDEO_SCALETYPE {
        MATRIX,
        FIT_XY,
        FIT_START,
        FIT_CENTER,
        FIT_END,
        CENTER,
        CENTER_CROP,
        CENTER_INSIDE
    }

    private int addSticker(Bitmap bitmap, VESize vESize, int i, int i2) {
        return 0;
    }

    private int addWaterMark(Bitmap[] bitmapArr, int i, VESize vESize, int i2, int i3) {
        return 0;
    }

    public static void android_view_SurfaceHolder_fork_by_transmit_addCallback(SurfaceHolder surfaceHolder, SurfaceHolder.Callback callback) {
        if (callback != null) {
            CallbackContextCarrier.captureAndSet(callback);
        }
        surfaceHolder.addCallback(callback);
    }

    public static void enableAVSync2(boolean z) {
    }

    private void onMonitorCompile(int i) {
    }

    public int deleteWaterMark(int i) {
        return 0;
    }

    public void setAudioDisplayListener(InterfaceC1755750vgI interfaceC1755750vgI) {
    }

    public int setInfoStickerEditMode(boolean z) {
        return -1;
    }

    public boolean testSerialization() {
        return false;
    }

    /* loaded from: classes10.dex */
    public enum GET_FRAMES_FLAGS {
        GET_FRAMES_MODE_NORMAL(1),
        GET_FRAMES_MODE_NOEFFECT(2),
        GET_FRAMES_MODE_ORIGINAL(4),
        GET_FRAMES_MODE_NORMAL_SCORE(9),
        GET_FRAMES_MODE_NOEFFECT_SCORE(10),
        GET_FRAMES_MODE_ORIGINAL_SCORE(12);

        public int mValue;

        public int getValue() {
            return this.mValue;
        }

        GET_FRAMES_FLAGS(int i) {
            this.mValue = i;
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EDITOR_SEEK_FLAG_LAST_UpdateIn' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:372)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:337)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:322)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:293)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:266)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* loaded from: classes10.dex */
    public static final class SEEK_MODE {
        public static final /* synthetic */ SEEK_MODE[] $VALUES;
        public static final SEEK_MODE EDITOR_REFRESH_MODE;
        public static final SEEK_MODE EDITOR_REFRESH_MODE_FOECE;
        public static final SEEK_MODE EDITOR_SEEK_FLAG_Forward;
        public static final SEEK_MODE EDITOR_SEEK_FLAG_LAST_Accurate;
        public static final SEEK_MODE EDITOR_SEEK_FLAG_LAST_Accurate_Clear;
        public static final SEEK_MODE EDITOR_SEEK_FLAG_LAST_Clear;
        public static final SEEK_MODE EDITOR_SEEK_FLAG_LAST_Forward;
        public static final SEEK_MODE EDITOR_SEEK_FLAG_LAST_UpdateIn;
        public static final SEEK_MODE EDITOR_SEEK_FLAG_LAST_UpdateInOut;
        public static final SEEK_MODE EDITOR_SEEK_FLAG_LAST_UpdateOut;
        public static final SEEK_MODE EDITOR_SEEK_FLAG_LAST_Without_EffectAndSticker;
        public static final SEEK_MODE EDITOR_SEEK_FLAG_LastSeek;
        public static final SEEK_MODE EDITOR_SEEK_FLAG_OnGoing = new SEEK_MODE("EDITOR_SEEK_FLAG_OnGoing", 0, 0);
        public static final SEEK_MODE EDITOR_SEEK_FLAG_ToIframe;
        public int mValue;

        public int getValue() {
            return this.mValue;
        }

        public static SEEK_MODE[] values() {
            return (SEEK_MODE[]) $VALUES.clone();
        }

        public static /* synthetic */ SEEK_MODE[] $values() {
            return new SEEK_MODE[]{EDITOR_SEEK_FLAG_OnGoing, EDITOR_SEEK_FLAG_LastSeek, EDITOR_SEEK_FLAG_ToIframe, EDITOR_SEEK_FLAG_LAST_UpdateIn, EDITOR_SEEK_FLAG_LAST_UpdateOut, EDITOR_SEEK_FLAG_LAST_UpdateInOut, EDITOR_SEEK_FLAG_Forward, EDITOR_SEEK_FLAG_LAST_Forward, EDITOR_SEEK_FLAG_LAST_Clear, EDITOR_SEEK_FLAG_LAST_Accurate, EDITOR_SEEK_FLAG_LAST_Accurate_Clear, EDITOR_REFRESH_MODE, EDITOR_SEEK_FLAG_LAST_Without_EffectAndSticker, EDITOR_REFRESH_MODE_FOECE};
        }

        static {
            SEEK_MODE seek_mode = new SEEK_MODE("EDITOR_SEEK_FLAG_LastSeek", 1, 1);
            EDITOR_SEEK_FLAG_LastSeek = seek_mode;
            EDITOR_SEEK_FLAG_ToIframe = new SEEK_MODE("EDITOR_SEEK_FLAG_ToIframe", 2, 2);
            EDITOR_SEEK_FLAG_LAST_UpdateIn = new SEEK_MODE("EDITOR_SEEK_FLAG_LAST_UpdateIn", 3, seek_mode.getValue() | 4);
            EDITOR_SEEK_FLAG_LAST_UpdateOut = new SEEK_MODE("EDITOR_SEEK_FLAG_LAST_UpdateOut", 4, seek_mode.getValue() | 8);
            EDITOR_SEEK_FLAG_LAST_UpdateInOut = new SEEK_MODE("EDITOR_SEEK_FLAG_LAST_UpdateInOut", 5, seek_mode.getValue() | 16);
            SEEK_MODE seek_mode2 = new SEEK_MODE("EDITOR_SEEK_FLAG_Forward", 6, 128);
            EDITOR_SEEK_FLAG_Forward = seek_mode2;
            EDITOR_SEEK_FLAG_LAST_Forward = new SEEK_MODE("EDITOR_SEEK_FLAG_LAST_Forward", 7, seek_mode2.getValue() | seek_mode.getValue());
            EDITOR_SEEK_FLAG_LAST_Clear = new SEEK_MODE("EDITOR_SEEK_FLAG_LAST_Clear", 8, seek_mode.getValue() | 256);
            EDITOR_SEEK_FLAG_LAST_Accurate = new SEEK_MODE("EDITOR_SEEK_FLAG_LAST_Accurate", 9, seek_mode.getValue() | 640);
            EDITOR_SEEK_FLAG_LAST_Accurate_Clear = new SEEK_MODE("EDITOR_SEEK_FLAG_LAST_Accurate_Clear", 10, seek_mode.getValue() | 896);
            EDITOR_REFRESH_MODE = new SEEK_MODE("EDITOR_REFRESH_MODE", 11, 1024);
            EDITOR_SEEK_FLAG_LAST_Without_EffectAndSticker = new SEEK_MODE("EDITOR_SEEK_FLAG_LAST_Without_EffectAndSticker", 12, 24577);
            EDITOR_REFRESH_MODE_FOECE = new SEEK_MODE("EDITOR_REFRESH_MODE_FOECE", 13, 536870912);
            $VALUES = $values();
        }

        public static SEEK_MODE valueOf(String str) {
            return (SEEK_MODE) Enum.valueOf(SEEK_MODE.class, str);
        }

        public SEEK_MODE(String str, int i, int i2) {
            this.mValue = i2;
        }
    }

    /* loaded from: classes13.dex */
    public enum SET_RANGE_MODE {
        EDITOR_TIMERANGE_FLAG_BEFORE_SPEED(0),
        EDITOR_TIMERANGE_FLAG_AFTER_SPEED(1);

        public int mValue;

        public int getValue() {
            return this.mValue;
        }

        SET_RANGE_MODE(int i) {
            this.mValue = i;
        }
    }

    public enum VEState {
        ANY(65535),
        ERROR(0),
        NOTHING(1048576),
        IDLE(1),
        INITIALIZED(2),
        PREPARED(4),
        STARTED(8),
        PAUSED(16),
        SEEKING(32),
        STOPPED(64),
        COMPLETED(128);

        public int mValue;

        public int getValue() {
            return this.mValue;
        }

        public static VEState valueOf(int i) {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 4) {
                            if (i != 8) {
                                if (i != 16) {
                                    if (i != 32) {
                                        if (i != 64) {
                                            if (i != 128) {
                                                if (i != 65535) {
                                                    if (i != 1048576) {
                                                        return null;
                                                    }
                                                    return NOTHING;
                                                }
                                                return ANY;
                                            }
                                            return COMPLETED;
                                        }
                                        return STOPPED;
                                    }
                                    return SEEKING;
                                }
                                return PAUSED;
                            }
                            return STARTED;
                        }
                        return PREPARED;
                    }
                    return INITIALIZED;
                }
                return IDLE;
            }
            return ERROR;
        }

        VEState(int i) {
            this.mValue = i;
        }
    }

    public static void cancelCompileProbe() {
        TEVideoUtils.nativeCancelCompileProbe();
    }

    public C1755730vgG getBusinessManager() {
        return this.mBusinessManager;
    }

    public int getCanvasWrapFilterIndex() {
        return this.mCanvasWrapFilterIndex;
    }

    public VESize getFieldInitSize() {
        return this.mInitSize;
    }

    public TEInterface getInternalNativeEditor() {
        return this.mVideoEditor;
    }

    public long getLastTimeMS() {
        return this.mlLastTimeMS;
    }

    public int getMasterTrackIndex() {
        return this.mMasterTrackIndex;
    }

    public int getOutPoint() {
        return this.mOutPoint;
    }

    public float getPlayFps() {
        return this.mPlayFps;
    }

    public VEEditorResManager getResManager() {
        return this.mResManager;
    }

    public Boolean getSeparateAV() {
        return this.mbSeparateAV;
    }

    public int getSurfaceHeight() {
        return this.mSurfaceHeight;
    }

    public SurfaceView getSurfaceView() {
        return this.mSurfaceView;
    }

    public int getSurfaceWidth() {
        return this.mSurfaceWidth;
    }

    public C0IPW getTEMonitorFilterMgr() {
        return this.mTEMonitorFilterMgr;
    }

    public TETrackIndexManager getTrackIndexManager() {
        return this.mTrackIndexManager;
    }

    public VEEditor(String str, SurfaceView surfaceView, boolean z, VEUserConfig vEUserConfig) {
        this.mInitSize = new VESize(-1, -1);
        this.mCompileType = "mp4";
        HandlerC1755820vgP handlerC1755820vgP = new HandlerC1755820vgP(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(handlerC1755820vgP, "VEEditor_<init>_mMessageHandler");
        this.mMessageHandler = handlerC1755820vgP;
        this.mSeekListener = null;
        this.mCompileListener = null;
        this.mFirstFrameListener = null;
        this.mVideoOutputListener = null;
        this.mKeyFrameListener = null;
        this.mSurfaceCreatedDoneListener = null;
        this.mUserCommonInfoCallback = null;
        this.mUserCommonErrorCallback = null;
        this.mTrackIndexManager = new TETrackIndexManager();
        this.mBusinessManager = new C1755730vgG();
        this.mAutoPrepare = true;
        this.mUsageType = "unknown";
        this.mRecordData = null;
        this.mConcatVideoPath = "/concatShootVideo";
        this.mKeyFrameMap = new HashMap();
        this.mIsDestroying = new AtomicBoolean(false);
        this.mConcatVideoErrorForInvalidCodecs = -1;
        this.mTeCommonInfoCallback = new InterfaceC1755810vgO() { // from class: X.0vfk
            public AsyncContext _async_context;

            @Override // X.InterfaceC1755810vgO
            public final /* synthetic */ void LIZ(int i, int i2, float f, long j) {
            }

            @Override // X.InterfaceC1755810vgO
            public final void onCallback(int i, int i2, float f, String str2) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZIZ(i, i2, f, str2);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZIZ(int i, int i2, float f, String str2) {
                RunnableC1755370vfg runnableC1755370vfg;
                RunnableC1755370vfg runnableC1755370vfg2;
                if (i != 4101) {
                    if (i != 4103) {
                        if (i != 4105) {
                            if (i != 4129) {
                                if (i != 4157) {
                                    if (i != 4371) {
                                        if (i != 4133) {
                                            if (i != 4134) {
                                                if (i != 4144) {
                                                    if (i != 4145) {
                                                        if (i != 4160) {
                                                            if (i != 4161) {
                                                                if (this.LIZ.mUserCommonInfoCallback != null) {
                                                                    StringBuilder sb = StringBuilderCache.get();
                                                                    sb.append("TECommonCallback type:");
                                                                    sb.append(i);
                                                                    C1765120vvP.LIZ("VEEditor", StringBuilderCache.release(sb));
                                                                    this.LIZ.mUserCommonInfoCallback.onCallback(i, i2, f, str2);
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            VEEditor vEEditor = this.LIZ;
                                                            if (!vEEditor.mBCompileHighQualityGif || (runnableC1755370vfg2 = vEEditor.mp4ToGIFConverter) == null) {
                                                                return;
                                                            }
                                                            runnableC1755370vfg2.f3734m = i2;
                                                            return;
                                                        }
                                                        VEEditor vEEditor2 = this.LIZ;
                                                        if (!vEEditor2.mBCompileHighQualityGif || (runnableC1755370vfg = vEEditor2.mp4ToGIFConverter) == null) {
                                                            return;
                                                        }
                                                        runnableC1755370vfg.l = i2;
                                                        return;
                                                    }
                                                    this.LIZ.getClass();
                                                    if (this.LIZ.mUserCommonInfoCallback == null) {
                                                        return;
                                                    }
                                                    StringBuilder sb2 = StringBuilderCache.get();
                                                    sb2.append("TECommonCallback type:");
                                                    sb2.append(i);
                                                    C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb2));
                                                    this.LIZ.mUserCommonInfoCallback.onCallback(i, i2, f, str2);
                                                    return;
                                                }
                                                this.LIZ.getClass();
                                                if (this.LIZ.mUserCommonInfoCallback == null) {
                                                    return;
                                                }
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("TECommonCallback type:");
                                                sb3.append(i);
                                                C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb3));
                                                this.LIZ.mUserCommonInfoCallback.onCallback(i, i2, f, str2);
                                                return;
                                            }
                                            this.LIZ.mPlayFps = f;
                                            return;
                                        }
                                        if (this.LIZ.mVideoOutputListener == null || this.LIZ.mMessageHandler == null) {
                                            return;
                                        }
                                        Message message = new Message();
                                        message.what = 4133;
                                        message.arg1 = i2;
                                        message.arg2 = (int) f;
                                        this.LIZ.mMessageHandler.sendMessage(message);
                                        return;
                                    }
                                    InterfaceC1755850vgS interfaceC1755850vgS = this.LIZ.mGetCompileFirstFrameCallback;
                                    if (interfaceC1755850vgS == null) {
                                        return;
                                    }
                                    ((C1755640vg7) interfaceC1755850vgS).LIZ.getClass();
                                    return;
                                }
                                this.LIZ.getClass();
                                return;
                            }
                            VEEditor vEEditor3 = this.LIZ;
                            if (vEEditor3.mlFirstFrameWithoutSurfaceTimeMS != 0) {
                                return;
                            }
                            vEEditor3.mlFirstFrameWithoutSurfaceTimeMS = System.currentTimeMillis();
                            C1765120vvP.LJI("VEEditor", "TECommonCallback TE_INFO_FIRST_FRAME_WITHOUT_SURFACE");
                            return;
                        }
                        if (this.LIZ.mCompileListener != null && this.LIZ.mMessageHandler != null) {
                            Message message2 = new Message();
                            message2.what = i;
                            message2.obj = Float.valueOf(f);
                            this.LIZ.mMessageHandler.sendMessage(message2);
                            return;
                        }
                        VECommonCallback vECommonCallback = this.LIZ.mUserCommonInfoCallback;
                        if (vECommonCallback == null) {
                            return;
                        }
                        vECommonCallback.onCallback(i, i2, f, str2);
                        return;
                    }
                    VEEditor vEEditor4 = this.LIZ;
                    if (vEEditor4.mBCompileHighQualityGif) {
                        vEEditor4.mp4ToGIFConverter.d = vEEditor4.mUserCommonInfoCallback;
                        ThreadMethodProxy.start(new TransmitThread(this.LIZ.mp4ToGIFConverter));
                        this.LIZ.mBCompileHighQualityGif = false;
                        return;
                    } else {
                        if (vEEditor4.mCompileListener != null && this.LIZ.mMessageHandler != null) {
                            C1765120vvP.LJIIIIZZ("VEEditor", "mCompileListener TE_INFO_COMPILE_DONE");
                            Message message3 = new Message();
                            message3.what = MessageConstant.MessageType.MESSAGE_DATA;
                            message3.arg1 = i2;
                            message3.obj = str2;
                            this.LIZ.mMessageHandler.sendMessage(message3);
                            return;
                        }
                        if (this.LIZ.mUserCommonInfoCallback == null) {
                            return;
                        }
                        C1765120vvP.LJIIIIZZ("VEEditor", "TECommonCallback TE_INFO_COMPILE_DONE");
                        this.LIZ.mUserCommonInfoCallback.onCallback(i, i2, f, str2);
                        return;
                    }
                }
                if (this.LIZ.mlLastSeekTimeMS > 0) {
                    System.currentTimeMillis();
                }
                if (this.LIZ.mSeekListener != null && this.LIZ.mMessageHandler != null) {
                    C1765120vvP.LJIIIIZZ("VEEditor", "mSeekListener TE_INFO_SEEK_DONE");
                    this.LIZ.mMessageHandler.sendEmptyMessage(MessageConstant.MessageType.MESSAGE_FIND_PHONE);
                } else {
                    if (this.LIZ.mUserCommonInfoCallback == null) {
                        return;
                    }
                    C1765120vvP.LJIIIIZZ("VEEditor", "TECommonCallback TE_INFO_SEEK_DONE");
                    this.LIZ.mUserCommonInfoCallback.onCallback(i, i2, f, str2);
                }
            }
        };
        this.mTeCommonErrorCallback = new C1755440vfn(this);
        this.mSurfaceWidth = 0;
        this.mSurfaceHeight = 0;
        this.mInitDisplayWidth = 0;
        this.mInitDisplayHeight = 0;
        this.mbSeparateAV = Boolean.FALSE;
        this.mMasterTrackIndex = 0;
        this.miFrameCount = 0;
        this.mlCurTimeMS = 0L;
        this.mlLastTimeMS = 0L;
        this.mlInitTimeMS = 0L;
        this.mlFirstSeekTimeMS = 0L;
        this.mlFirstPlayTimeMS = 0L;
        this.mlLastSeekTimeMS = 0L;
        this.mlFirstFrameWithoutSurfaceTimeMS = 0L;
        this.mFirstFrameDrawed = false;
        this.miCacheHitCount = 0;
        this.miCacheMissCount = 0;
        this.mInPoint = 0;
        this.mOutPoint = -1;
        this.mVideoGravity = VIDEO_GRAVITY.ALIGN_PARENT_BOTTOM;
        this.mVideoScaletype = VIDEO_SCALETYPE.CENTER;
        this.mInitSuccess = false;
        this.mReverseDone = false;
        this.mCancelReverse = false;
        this.mCanvasWrapFilterIndex = -1;
        this.mOutputFile = null;
        this.mlCompileStartTime = 0L;
        this.mBReversePlay = false;
        this.mBCompileHighQualityGif = false;
        this.mp4ToGIFConverter = null;
        this.mEncoderListener = null;
        this.mGetImageListener = null;
        this.mGetSeekFrameListener = null;
        this.mTEMonitorFilterMgr = new C0IPW();
        this.mReDrawSurface = false;
        this.mFirstTimeSurfaceCreate = true;
        this.mReDrawSurfaceOnce = false;
        this.mCurrentBmp = null;
        this.rotate = 0.0f;
        this.scaleW = 1.0f;
        this.scaleH = 1.0f;
        this.mPageMode = -1;
        this.mEditorMode = -1;
        this.mBackGroundColor = ViewCompat.MEASURED_STATE_MASK;
        this.mVideoBackGroundColor = ViewCompat.MEASURED_STATE_MASK;
        this.model_sequence_time = 0L;
        this.editor_time = 0L;
        this.mPlayFps = 0.0f;
        this.mTextureListener = new TextureView.SurfaceTextureListener() { // from class: X.0vfr
            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                this.a.onSurfaceDestroyed();
                Surface surface = this.a.mSurface;
                if (surface != null) {
                    surface.release();
                    return true;
                }
                return true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
                VEEditor vEEditor = this.a;
                vEEditor.mSurfaceWidth = i;
                vEEditor.mSurfaceHeight = i2;
                vEEditor.updateInitDisplaySize();
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) throws Surface.OutOfResourcesException, IllegalArgumentException {
                VEEditor vEEditor = this.a;
                if (vEEditor.mSurfaceTexture == surfaceTexture) {
                    vEEditor.onSurfaceCreated(vEEditor.mSurface);
                } else {
                    vEEditor.mSurface = new Surface(surfaceTexture);
                    VEEditor vEEditor2 = this.a;
                    vEEditor2.onSurfaceCreated(vEEditor2.mSurface);
                }
                this.a.mSurfaceTexture = surfaceTexture;
            }
        };
        this.mSurfaceCallback = new SurfaceHolder.Callback2() { // from class: X.0vfj
            public AsyncContext _async_context;

            @Override // android.view.SurfaceHolder.Callback2
            public final void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
                C1765120vvP.LIZ("VEEditor", "surfaceRedrawNeeded...");
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceCreated(SurfaceHolder surfaceHolder) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    this.a.onSurfaceCreated(surfaceHolder.getSurface());
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                if (this.a.mIsDestroying.get()) {
                    C1765120vvP.LJIIIIZZ("VEEditor", "surfaceDestroyed, is destroying, just return");
                } else {
                    this.a.onSurfaceDestroyed();
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
                C1765120vvP.LIZ("VEEditor", String.format(Locale.US, "surfaceChanged: pixel format [%d], size [%d, %d]", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)));
                this.a.onSurfaceChanged(i2, i3);
            }
        };
        this.mOpenGLCallback = new InterfaceC1755570vg0() { // from class: X.0vff
            @Override // X.InterfaceC1755570vg0
            public final void LIZLLL(int i) {
            }

            @Override // X.InterfaceC1755570vg0
            public final void LJ(double d) {
            }

            @Override // X.InterfaceC1755570vg0
            public final void LIZ(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onOpenGLDestroy: ret = ");
                sb.append(i);
                C1765120vvP.LIZ("VEEditor", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1755570vg0
            public final void LIZJ(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onOpenGLCreate: ret = ");
                sb.append(i);
                C1765120vvP.LIZ("VEEditor", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1755570vg0
            public final void LIZIZ(double d, int i) throws JSONException {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onOpenGLDrawing: tex = ");
                sb.append(i);
                sb.append(" timeStamp = ");
                sb.append(d);
                C1765120vvP.LJII("VEEditor", StringBuilderCache.release(sb));
                VEEditor vEEditor = this.LIZ;
                if (!vEEditor.mFirstFrameDrawed) {
                    vEEditor.mFirstFrameDrawed = true;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    VEEditor vEEditor2 = this.LIZ;
                    long j = vEEditor2.mlFirstFrameWithoutSurfaceTimeMS;
                    if (j <= 0) {
                        j = jCurrentTimeMillis;
                    }
                    long j2 = vEEditor2.mlFirstPlayTimeMS;
                    if (j2 <= 0) {
                        j2 = vEEditor2.mlFirstSeekTimeMS;
                    }
                    if (j2 == 0 || j2 < vEEditor2.mlInitTimeMS) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onOpenGLDrawAfter time report error, mlFirstPlayTimeMS = ");
                        sb2.append(this.LIZ.mlFirstPlayTimeMS);
                        sb2.append(", mlFirstSeekTimeMS = ");
                        sb2.append(this.LIZ.mlFirstSeekTimeMS);
                        sb2.append(", mlInitTimeMS = ");
                        sb2.append(this.LIZ.mlInitTimeMS);
                        C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb2));
                        j2 = this.LIZ.mlInitTimeMS;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("time_init", j2 - this.LIZ.mlInitTimeMS);
                        jSONObject.put("time_seek", j - j2);
                        jSONObject.put("time_waiting_surface", jCurrentTimeMillis - j);
                        jSONObject.put("time_total", jCurrentTimeMillis - this.LIZ.mlInitTimeMS);
                        jSONObject.put("usage_type", this.LIZ.mUsageType);
                        C1765520vw3.onEvent("vesdk_event_editor_first_frame_draw", jSONObject, "performance");
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("first frame draw cost:");
                        sb3.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb3));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ve.VEEditor$5", "onOpenGLDrawAfter", "org/json/JSONException", ProfileManager.VERSION);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("report first frame json err ");
                        sb4.append(e);
                        C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb4));
                    }
                    C1763970vtY.LJFF(1, jCurrentTimeMillis - this.LIZ.mlInitTimeMS, "te_edit_first_frame_time");
                    if (this.LIZ.mFirstFrameListener != null) {
                        this.LIZ.mFirstFrameListener.LJIILLIIL();
                    }
                }
                VEEditor vEEditor3 = this.LIZ;
                int i2 = vEEditor3.miFrameCount + 1;
                vEEditor3.miFrameCount = i2;
                if (i2 == 30) {
                    vEEditor3.mlCurTimeMS = System.currentTimeMillis();
                    VEEditor vEEditor4 = this.LIZ;
                    if (vEEditor4.mlLastTimeMS != vEEditor4.mlCurTimeMS) {
                        float f = 30000.0f / (r1 - r3);
                        if (VERuntimeConfig.LIZIZ) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("Render FPS = ");
                            sb5.append(f);
                            C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb5));
                        }
                        VEEditor vEEditor5 = this.LIZ;
                        vEEditor5.mlLastTimeMS = vEEditor5.mlCurTimeMS;
                        vEEditor5.miFrameCount = 0;
                    }
                }
            }
        };
        this.mEncoderDataCallback = new C1755630vg6(this);
        this.mGetImageCallback = new InterfaceC1755590vg2() { // from class: X.0vfp
            @Override // X.InterfaceC1755590vg2
            public final int LIZ(byte[] bArr, int i, int i2, int i3, float f) {
                VEEditor vEEditor = this.LIZ;
                InterfaceC730850Seu interfaceC730850Seu = vEEditor.mGetImageListener;
                if (interfaceC730850Seu == null) {
                    return -100;
                }
                if (bArr == null && vEEditor.mMessageHandler != null) {
                    Message message = new Message();
                    message.what = 4117;
                    this.LIZ.mMessageHandler.sendMessage(message);
                    return 0;
                }
                return interfaceC730850Seu.LIZ(bArr, i, i2, i3, f);
            }
        };
        this.mGetSeekFrameCallback = new InterfaceC1755590vg2() { // from class: X.0vfy
            @Override // X.InterfaceC1755590vg2
            public final int LIZ(byte[] bArr, int i, int i2, int i3, float f) {
                InterfaceC730850Seu interfaceC730850Seu = this.LIZ.mGetSeekFrameListener;
                if (interfaceC730850Seu == null) {
                    return -100;
                }
                if (bArr == null) {
                    return -1;
                }
                return interfaceC730850Seu.LIZ(bArr, i, i2, i3, f);
            }
        };
        this.mGetCompileFirstFrameCallback = new C1755640vg7(this);
        this.mMattingCallback = new C1755610vg4(this);
        this.mkeyFrameCallback = new C1755620vg5(this);
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1768290w0W.LIZ("VEEditor-surfaceView");
        if (TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("workspace is: ");
            sb.append(str);
            throw new VEException(-100, StringBuilderCache.release(sb));
        }
        C1765120vvP.LJI("VEEditor", "VEEditor surfaceView");
        this.mVideoEditor = TEInterface.createEngine(vEUserConfig);
        this.mResManager = new VEEditorResManager(str);
        this.mSurfaceView = surfaceView;
        if (z) {
            android_view_SurfaceHolder_fork_by_transmit_addCallback(surfaceView.getHolder(), this.mSurfaceCallback);
        }
        this.mVideoEditor.setOpenGLListeners(this.mOpenGLCallback);
        this.mVideoEditor.setInfoListener(this.mTeCommonInfoCallback);
        this.mVideoEditor.setErrorListener(this.mTeCommonErrorCallback);
        enableEffectAmazing(false);
        createWrapperInvokers();
        C1768290w0W.LIZIZ();
        this.editor_time += System.currentTimeMillis() - jCurrentTimeMillis;
    }

    public VEEditor(String str, SurfaceView surfaceView, long j) {
        this.mInitSize = new VESize(-1, -1);
        this.mCompileType = "mp4";
        HandlerC1755820vgP handlerC1755820vgP = new HandlerC1755820vgP(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(handlerC1755820vgP, "VEEditor_<init>_mMessageHandler");
        this.mMessageHandler = handlerC1755820vgP;
        this.mSeekListener = null;
        this.mCompileListener = null;
        this.mFirstFrameListener = null;
        this.mVideoOutputListener = null;
        this.mKeyFrameListener = null;
        this.mSurfaceCreatedDoneListener = null;
        this.mUserCommonInfoCallback = null;
        this.mUserCommonErrorCallback = null;
        this.mTrackIndexManager = new TETrackIndexManager();
        this.mBusinessManager = new C1755730vgG();
        this.mAutoPrepare = true;
        this.mUsageType = "unknown";
        this.mRecordData = null;
        this.mConcatVideoPath = "/concatShootVideo";
        this.mKeyFrameMap = new HashMap();
        this.mIsDestroying = new AtomicBoolean(false);
        this.mConcatVideoErrorForInvalidCodecs = -1;
        this.mTeCommonInfoCallback = new InterfaceC1755810vgO() { // from class: X.0vfk
            public AsyncContext _async_context;

            @Override // X.InterfaceC1755810vgO
            public final /* synthetic */ void LIZ(int i, int i2, float f, long j2) {
            }

            @Override // X.InterfaceC1755810vgO
            public final void onCallback(int i, int i2, float f, String str2) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZIZ(i, i2, f, str2);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZIZ(int i, int i2, float f, String str2) {
                RunnableC1755370vfg runnableC1755370vfg;
                RunnableC1755370vfg runnableC1755370vfg2;
                if (i != 4101) {
                    if (i != 4103) {
                        if (i != 4105) {
                            if (i != 4129) {
                                if (i != 4157) {
                                    if (i != 4371) {
                                        if (i != 4133) {
                                            if (i != 4134) {
                                                if (i != 4144) {
                                                    if (i != 4145) {
                                                        if (i != 4160) {
                                                            if (i != 4161) {
                                                                if (this.LIZ.mUserCommonInfoCallback != null) {
                                                                    StringBuilder sb = StringBuilderCache.get();
                                                                    sb.append("TECommonCallback type:");
                                                                    sb.append(i);
                                                                    C1765120vvP.LIZ("VEEditor", StringBuilderCache.release(sb));
                                                                    this.LIZ.mUserCommonInfoCallback.onCallback(i, i2, f, str2);
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            VEEditor vEEditor = this.LIZ;
                                                            if (!vEEditor.mBCompileHighQualityGif || (runnableC1755370vfg2 = vEEditor.mp4ToGIFConverter) == null) {
                                                                return;
                                                            }
                                                            runnableC1755370vfg2.f3734m = i2;
                                                            return;
                                                        }
                                                        VEEditor vEEditor2 = this.LIZ;
                                                        if (!vEEditor2.mBCompileHighQualityGif || (runnableC1755370vfg = vEEditor2.mp4ToGIFConverter) == null) {
                                                            return;
                                                        }
                                                        runnableC1755370vfg.l = i2;
                                                        return;
                                                    }
                                                    this.LIZ.getClass();
                                                    if (this.LIZ.mUserCommonInfoCallback == null) {
                                                        return;
                                                    }
                                                    StringBuilder sb2 = StringBuilderCache.get();
                                                    sb2.append("TECommonCallback type:");
                                                    sb2.append(i);
                                                    C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb2));
                                                    this.LIZ.mUserCommonInfoCallback.onCallback(i, i2, f, str2);
                                                    return;
                                                }
                                                this.LIZ.getClass();
                                                if (this.LIZ.mUserCommonInfoCallback == null) {
                                                    return;
                                                }
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("TECommonCallback type:");
                                                sb3.append(i);
                                                C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb3));
                                                this.LIZ.mUserCommonInfoCallback.onCallback(i, i2, f, str2);
                                                return;
                                            }
                                            this.LIZ.mPlayFps = f;
                                            return;
                                        }
                                        if (this.LIZ.mVideoOutputListener == null || this.LIZ.mMessageHandler == null) {
                                            return;
                                        }
                                        Message message = new Message();
                                        message.what = 4133;
                                        message.arg1 = i2;
                                        message.arg2 = (int) f;
                                        this.LIZ.mMessageHandler.sendMessage(message);
                                        return;
                                    }
                                    InterfaceC1755850vgS interfaceC1755850vgS = this.LIZ.mGetCompileFirstFrameCallback;
                                    if (interfaceC1755850vgS == null) {
                                        return;
                                    }
                                    ((C1755640vg7) interfaceC1755850vgS).LIZ.getClass();
                                    return;
                                }
                                this.LIZ.getClass();
                                return;
                            }
                            VEEditor vEEditor3 = this.LIZ;
                            if (vEEditor3.mlFirstFrameWithoutSurfaceTimeMS != 0) {
                                return;
                            }
                            vEEditor3.mlFirstFrameWithoutSurfaceTimeMS = System.currentTimeMillis();
                            C1765120vvP.LJI("VEEditor", "TECommonCallback TE_INFO_FIRST_FRAME_WITHOUT_SURFACE");
                            return;
                        }
                        if (this.LIZ.mCompileListener != null && this.LIZ.mMessageHandler != null) {
                            Message message2 = new Message();
                            message2.what = i;
                            message2.obj = Float.valueOf(f);
                            this.LIZ.mMessageHandler.sendMessage(message2);
                            return;
                        }
                        VECommonCallback vECommonCallback = this.LIZ.mUserCommonInfoCallback;
                        if (vECommonCallback == null) {
                            return;
                        }
                        vECommonCallback.onCallback(i, i2, f, str2);
                        return;
                    }
                    VEEditor vEEditor4 = this.LIZ;
                    if (vEEditor4.mBCompileHighQualityGif) {
                        vEEditor4.mp4ToGIFConverter.d = vEEditor4.mUserCommonInfoCallback;
                        ThreadMethodProxy.start(new TransmitThread(this.LIZ.mp4ToGIFConverter));
                        this.LIZ.mBCompileHighQualityGif = false;
                        return;
                    } else {
                        if (vEEditor4.mCompileListener != null && this.LIZ.mMessageHandler != null) {
                            C1765120vvP.LJIIIIZZ("VEEditor", "mCompileListener TE_INFO_COMPILE_DONE");
                            Message message3 = new Message();
                            message3.what = MessageConstant.MessageType.MESSAGE_DATA;
                            message3.arg1 = i2;
                            message3.obj = str2;
                            this.LIZ.mMessageHandler.sendMessage(message3);
                            return;
                        }
                        if (this.LIZ.mUserCommonInfoCallback == null) {
                            return;
                        }
                        C1765120vvP.LJIIIIZZ("VEEditor", "TECommonCallback TE_INFO_COMPILE_DONE");
                        this.LIZ.mUserCommonInfoCallback.onCallback(i, i2, f, str2);
                        return;
                    }
                }
                if (this.LIZ.mlLastSeekTimeMS > 0) {
                    System.currentTimeMillis();
                }
                if (this.LIZ.mSeekListener != null && this.LIZ.mMessageHandler != null) {
                    C1765120vvP.LJIIIIZZ("VEEditor", "mSeekListener TE_INFO_SEEK_DONE");
                    this.LIZ.mMessageHandler.sendEmptyMessage(MessageConstant.MessageType.MESSAGE_FIND_PHONE);
                } else {
                    if (this.LIZ.mUserCommonInfoCallback == null) {
                        return;
                    }
                    C1765120vvP.LJIIIIZZ("VEEditor", "TECommonCallback TE_INFO_SEEK_DONE");
                    this.LIZ.mUserCommonInfoCallback.onCallback(i, i2, f, str2);
                }
            }
        };
        this.mTeCommonErrorCallback = new C1755440vfn(this);
        this.mSurfaceWidth = 0;
        this.mSurfaceHeight = 0;
        this.mInitDisplayWidth = 0;
        this.mInitDisplayHeight = 0;
        this.mbSeparateAV = Boolean.FALSE;
        this.mMasterTrackIndex = 0;
        this.miFrameCount = 0;
        this.mlCurTimeMS = 0L;
        this.mlLastTimeMS = 0L;
        this.mlInitTimeMS = 0L;
        this.mlFirstSeekTimeMS = 0L;
        this.mlFirstPlayTimeMS = 0L;
        this.mlLastSeekTimeMS = 0L;
        this.mlFirstFrameWithoutSurfaceTimeMS = 0L;
        this.mFirstFrameDrawed = false;
        this.miCacheHitCount = 0;
        this.miCacheMissCount = 0;
        this.mInPoint = 0;
        this.mOutPoint = -1;
        this.mVideoGravity = VIDEO_GRAVITY.ALIGN_PARENT_BOTTOM;
        this.mVideoScaletype = VIDEO_SCALETYPE.CENTER;
        this.mInitSuccess = false;
        this.mReverseDone = false;
        this.mCancelReverse = false;
        this.mCanvasWrapFilterIndex = -1;
        this.mOutputFile = null;
        this.mlCompileStartTime = 0L;
        this.mBReversePlay = false;
        this.mBCompileHighQualityGif = false;
        this.mp4ToGIFConverter = null;
        this.mEncoderListener = null;
        this.mGetImageListener = null;
        this.mGetSeekFrameListener = null;
        this.mTEMonitorFilterMgr = new C0IPW();
        this.mReDrawSurface = false;
        this.mFirstTimeSurfaceCreate = true;
        this.mReDrawSurfaceOnce = false;
        this.mCurrentBmp = null;
        this.rotate = 0.0f;
        this.scaleW = 1.0f;
        this.scaleH = 1.0f;
        this.mPageMode = -1;
        this.mEditorMode = -1;
        this.mBackGroundColor = ViewCompat.MEASURED_STATE_MASK;
        this.mVideoBackGroundColor = ViewCompat.MEASURED_STATE_MASK;
        this.model_sequence_time = 0L;
        this.editor_time = 0L;
        this.mPlayFps = 0.0f;
        this.mTextureListener = new TextureView.SurfaceTextureListener() { // from class: X.0vfr
            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                this.a.onSurfaceDestroyed();
                Surface surface = this.a.mSurface;
                if (surface != null) {
                    surface.release();
                    return true;
                }
                return true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
                VEEditor vEEditor = this.a;
                vEEditor.mSurfaceWidth = i;
                vEEditor.mSurfaceHeight = i2;
                vEEditor.updateInitDisplaySize();
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) throws Surface.OutOfResourcesException, IllegalArgumentException {
                VEEditor vEEditor = this.a;
                if (vEEditor.mSurfaceTexture == surfaceTexture) {
                    vEEditor.onSurfaceCreated(vEEditor.mSurface);
                } else {
                    vEEditor.mSurface = new Surface(surfaceTexture);
                    VEEditor vEEditor2 = this.a;
                    vEEditor2.onSurfaceCreated(vEEditor2.mSurface);
                }
                this.a.mSurfaceTexture = surfaceTexture;
            }
        };
        this.mSurfaceCallback = new SurfaceHolder.Callback2() { // from class: X.0vfj
            public AsyncContext _async_context;

            @Override // android.view.SurfaceHolder.Callback2
            public final void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
                C1765120vvP.LIZ("VEEditor", "surfaceRedrawNeeded...");
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceCreated(SurfaceHolder surfaceHolder) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    this.a.onSurfaceCreated(surfaceHolder.getSurface());
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                if (this.a.mIsDestroying.get()) {
                    C1765120vvP.LJIIIIZZ("VEEditor", "surfaceDestroyed, is destroying, just return");
                } else {
                    this.a.onSurfaceDestroyed();
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
                C1765120vvP.LIZ("VEEditor", String.format(Locale.US, "surfaceChanged: pixel format [%d], size [%d, %d]", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)));
                this.a.onSurfaceChanged(i2, i3);
            }
        };
        this.mOpenGLCallback = new InterfaceC1755570vg0() { // from class: X.0vff
            @Override // X.InterfaceC1755570vg0
            public final void LIZLLL(int i) {
            }

            @Override // X.InterfaceC1755570vg0
            public final void LJ(double d) {
            }

            @Override // X.InterfaceC1755570vg0
            public final void LIZ(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onOpenGLDestroy: ret = ");
                sb.append(i);
                C1765120vvP.LIZ("VEEditor", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1755570vg0
            public final void LIZJ(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onOpenGLCreate: ret = ");
                sb.append(i);
                C1765120vvP.LIZ("VEEditor", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1755570vg0
            public final void LIZIZ(double d, int i) throws JSONException {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onOpenGLDrawing: tex = ");
                sb.append(i);
                sb.append(" timeStamp = ");
                sb.append(d);
                C1765120vvP.LJII("VEEditor", StringBuilderCache.release(sb));
                VEEditor vEEditor = this.LIZ;
                if (!vEEditor.mFirstFrameDrawed) {
                    vEEditor.mFirstFrameDrawed = true;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    VEEditor vEEditor2 = this.LIZ;
                    long j2 = vEEditor2.mlFirstFrameWithoutSurfaceTimeMS;
                    if (j2 <= 0) {
                        j2 = jCurrentTimeMillis;
                    }
                    long j22 = vEEditor2.mlFirstPlayTimeMS;
                    if (j22 <= 0) {
                        j22 = vEEditor2.mlFirstSeekTimeMS;
                    }
                    if (j22 == 0 || j22 < vEEditor2.mlInitTimeMS) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onOpenGLDrawAfter time report error, mlFirstPlayTimeMS = ");
                        sb2.append(this.LIZ.mlFirstPlayTimeMS);
                        sb2.append(", mlFirstSeekTimeMS = ");
                        sb2.append(this.LIZ.mlFirstSeekTimeMS);
                        sb2.append(", mlInitTimeMS = ");
                        sb2.append(this.LIZ.mlInitTimeMS);
                        C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb2));
                        j22 = this.LIZ.mlInitTimeMS;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("time_init", j22 - this.LIZ.mlInitTimeMS);
                        jSONObject.put("time_seek", j2 - j22);
                        jSONObject.put("time_waiting_surface", jCurrentTimeMillis - j2);
                        jSONObject.put("time_total", jCurrentTimeMillis - this.LIZ.mlInitTimeMS);
                        jSONObject.put("usage_type", this.LIZ.mUsageType);
                        C1765520vw3.onEvent("vesdk_event_editor_first_frame_draw", jSONObject, "performance");
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("first frame draw cost:");
                        sb3.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb3));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ve.VEEditor$5", "onOpenGLDrawAfter", "org/json/JSONException", ProfileManager.VERSION);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("report first frame json err ");
                        sb4.append(e);
                        C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb4));
                    }
                    C1763970vtY.LJFF(1, jCurrentTimeMillis - this.LIZ.mlInitTimeMS, "te_edit_first_frame_time");
                    if (this.LIZ.mFirstFrameListener != null) {
                        this.LIZ.mFirstFrameListener.LJIILLIIL();
                    }
                }
                VEEditor vEEditor3 = this.LIZ;
                int i2 = vEEditor3.miFrameCount + 1;
                vEEditor3.miFrameCount = i2;
                if (i2 == 30) {
                    vEEditor3.mlCurTimeMS = System.currentTimeMillis();
                    VEEditor vEEditor4 = this.LIZ;
                    if (vEEditor4.mlLastTimeMS != vEEditor4.mlCurTimeMS) {
                        float f = 30000.0f / (r1 - r3);
                        if (VERuntimeConfig.LIZIZ) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("Render FPS = ");
                            sb5.append(f);
                            C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb5));
                        }
                        VEEditor vEEditor5 = this.LIZ;
                        vEEditor5.mlLastTimeMS = vEEditor5.mlCurTimeMS;
                        vEEditor5.miFrameCount = 0;
                    }
                }
            }
        };
        this.mEncoderDataCallback = new C1755630vg6(this);
        this.mGetImageCallback = new InterfaceC1755590vg2() { // from class: X.0vfp
            @Override // X.InterfaceC1755590vg2
            public final int LIZ(byte[] bArr, int i, int i2, int i3, float f) {
                VEEditor vEEditor = this.LIZ;
                InterfaceC730850Seu interfaceC730850Seu = vEEditor.mGetImageListener;
                if (interfaceC730850Seu == null) {
                    return -100;
                }
                if (bArr == null && vEEditor.mMessageHandler != null) {
                    Message message = new Message();
                    message.what = 4117;
                    this.LIZ.mMessageHandler.sendMessage(message);
                    return 0;
                }
                return interfaceC730850Seu.LIZ(bArr, i, i2, i3, f);
            }
        };
        this.mGetSeekFrameCallback = new InterfaceC1755590vg2() { // from class: X.0vfy
            @Override // X.InterfaceC1755590vg2
            public final int LIZ(byte[] bArr, int i, int i2, int i3, float f) {
                InterfaceC730850Seu interfaceC730850Seu = this.LIZ.mGetSeekFrameListener;
                if (interfaceC730850Seu == null) {
                    return -100;
                }
                if (bArr == null) {
                    return -1;
                }
                return interfaceC730850Seu.LIZ(bArr, i, i2, i3, f);
            }
        };
        this.mGetCompileFirstFrameCallback = new C1755640vg7(this);
        this.mMattingCallback = new C1755610vg4(this);
        this.mkeyFrameCallback = new C1755620vg5(this);
        C1768290w0W.LIZ("VEEditor-surfaceView-handler");
        if (TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("workspace is: ");
            sb.append(str);
            throw new VEException(-100, StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("VEEditor surfaceView with handler = ");
        sb2.append(j);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb2));
        this.mVideoEditor = TEInterface.createEngine(j);
        this.mResManager = new VEEditorResManager(str);
        this.mSurfaceView = surfaceView;
        android_view_SurfaceHolder_fork_by_transmit_addCallback(surfaceView.getHolder(), this.mSurfaceCallback);
        this.mVideoEditor.setOpenGLListeners(this.mOpenGLCallback);
        this.mVideoEditor.setInfoListener(this.mTeCommonInfoCallback);
        this.mVideoEditor.setErrorListener(this.mTeCommonErrorCallback);
        enableEffectAmazing(false);
        createWrapperInvokers();
        C1768290w0W.LIZIZ();
    }

    public void disableAlgorithmReplay() {
        this.mVideoEditor.setAlgorithmReplay(0, null);
    }

    public int faceCoverClearCache() {
        return this.mVideoEditor.faceCoverClearCache();
    }

    public int faceCoverRestoreAll() {
        return this.mVideoEditor.faceCoverRestoreAll();
    }

    public int genRandomSolve() {
        return this.mWrapperBingo.LIZLLL();
    }

    public int genSmartCutting() {
        return this.mWrapperBingo.LJIIIIZZ();
    }

    public List<VEClipAlgorithmParam> getAllVideoRangeData() {
        return this.mWrapperBingo.LJI();
    }

    public C1755540vfx getCurColorFilter() {
        return ((C1755330vfc) this.mWrapperFilter).LJIIIIZZ;
    }

    public int getCurPosition() {
        return this.mVideoEditor.getCurPosition();
    }

    public int getMusicSRTEffectFilterIndex() {
        return ((C1755330vfc) this.mWrapperFilter).LJII;
    }

    public long getPCMDeliverHandle() {
        return this.mVideoEditor.getPCMDeliverHandle();
    }

    public String[] getVideoPaths() {
        return this.mResManager.mVideoPaths;
    }

    public int initBingoAlgorithm() {
        return this.mWrapperBingo.LJIIZILJ();
    }

    public void initColorAndHDRFilter() {
        ((C1755330vfc) this.mWrapperFilter).LJFF();
    }

    public int isCompileEncode() {
        return this.mVideoEditor.isCompileEncode();
    }

    public int isWatermarkCompileEncode() {
        return this.mVideoEditor.isWatermarkCompileEncode();
    }

    public int removeAllVideoSound() {
        return this.mWrapperBingo.LIZJ();
    }

    public int removeEffectListener() {
        this.mVideoEditor.removeEffectCallback();
        return 0;
    }

    public int removeMessageCenterListener() {
        return this.mVideoEditor.removeMessageCenterListener();
    }

    public void resetTrackIndexManager() {
        this.mTrackIndexManager.LIZLLL();
    }

    public int restoreAllVideoSound() {
        return this.mWrapperBingo.LJFF();
    }

    public int reverseFilter() {
        return reverseFilter(0, 0);
    }

    public int updateAlgorithmFromNormal() {
        return this.mWrapperBingo.LJIIJJI();
    }

    public void clearFileInfoCache() {
        synchronized (this) {
            mFileInfoCacheMap.clear();
        }
    }

    public int doLensOneKeyHdrDetect() {
        int iDoLensOneKeyHdrDetect;
        synchronized (this) {
            iDoLensOneKeyHdrDetect = this.mVideoEditor.doLensOneKeyHdrDetect();
        }
        return iDoLensOneKeyHdrDetect;
    }

    public ArrayList<VEAudioTrackIndex> getAllAudioTracks() {
        C1765120vvP.LJIIIIZZ("VEEditor", "getAllAudioTracks...");
        return (ArrayList) this.mVideoEditor.getAllAudioTracks();
    }

    public Bitmap getCurrDisplayImage() {
        C1765120vvP.LJI("VEEditor", "getCurrDisplayImage...");
        return getCurrDisplayImage(-1);
    }

    public int getDuration() {
        int duration;
        synchronized (this) {
            duration = this.mVideoEditor.getDuration();
        }
        return duration;
    }

    public String[] getReverseAudioPaths() {
        VEEditorResManager vEEditorResManager = this.mResManager;
        if (vEEditorResManager.mReverseDone) {
            return vEEditorResManager.mReverseAudioPaths;
        }
        return null;
    }

    public String[] getReverseVideoPaths() {
        VEEditorResManager vEEditorResManager = this.mResManager;
        if (vEEditorResManager.mReverseDone) {
            return vEEditorResManager.mReverseVideoPath;
        }
        return null;
    }

    public String getSequenceUniqueKey() {
        return ((C1755560vfz) this.mWrapperSequence).LIZIZ.getSequenceUniqueKey();
    }

    public int initFilters() {
        ((C1755330vfc) this.mWrapperFilter).LJFF();
        return 0;
    }

    public void invalidate() {
        this.mVideoEditor.setDisplayState(-1.0f, -1.0f, -1.0f, -1.0f, -80000, -80000, 1);
    }

    public int pause() {
        int iPause;
        synchronized (this) {
            iPause = pause(false);
        }
        return iPause;
    }

    public VEEditorModel save() {
        throw new VEException(-200, "Deprecated, no longer supported!");
    }

    private void addCopyright() {
        String strGenerateMd5Checkcode = DigestUtils.generateMd5Checkcode(Build.MODEL.toLowerCase());
        C1765120vvP.LJIIIIZZ("VEEditor", "addCopyright... ");
        this.mVideoEditor.addMetaData("copyright", strGenerateMd5Checkcode);
    }

    public int begin2DBrush() {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "begin2DBrush STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJIIIZ();
    }

    public int cancelAudioExtendToFile() {
        C1755580vg1 c1755580vg1 = (C1755580vg1) this.mWrapperAudioExtend;
        c1755580vg1.getClass();
        C1765120vvP.LJIIIIZZ("VEEditor_VESmartBGMInvoker", "cancelAudioExtendToFile");
        return c1755580vg1.LIZ.cancelAudioExtendToFile();
    }

    public int cancelGetVideoFrames() {
        int iCancelGetImages;
        synchronized (this) {
            C1765120vvP.LJIIIIZZ("VEEditor", "cancelGetVideoFrames...");
            iCancelGetImages = this.mVideoEditor.cancelGetImages();
        }
        return iCancelGetImages;
    }

    public int cancelReverseVideo() {
        if (this.mResManager.mReverseDone) {
            return -105;
        }
        synchronized (this) {
            new FFMpegInvoker().stopReverseVideo();
            this.mCancelReverse = true;
        }
        return 0;
    }

    public boolean checkMateData() {
        String metadata = getMetadata("copyright");
        String lowerCase = Build.MODEL.toLowerCase();
        C1765120vvP.LJIIIIZZ("VEEditor", "checkMatedata... ");
        return DigestUtils.checkInfoByMd5(lowerCase, metadata);
    }

    public String dumpSequence() {
        String strDumpSequence;
        synchronized (this) {
            strDumpSequence = this.mVideoEditor.dumpSequence();
        }
        return strDumpSequence;
    }

    public int excAICutOutTask() {
        int iExcAICutOutTask;
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        synchronized (c1755330vfc.LIZ) {
            C1765120vvP.LJI("VEEditor_VEFilterInvoker", "excAICutOutTask... ");
            iExcAICutOutTask = c1755330vfc.LIZIZ.excAICutOutTask();
        }
        return iExcAICutOutTask;
    }

    public int get2DBrushStrokeCount() {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "get2DBrushStrokeCount STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJJJI();
    }

    public List<VEClipVideoFileInfoParam> getAllVideoFileInfos() {
        List<VEClipVideoFileInfoParam> allVideoFileInfos;
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        synchronized (c1755560vfz.LIZ) {
            allVideoFileInfos = c1755560vfz.LIZIZ.getAllVideoFileInfos();
        }
        return allVideoFileInfos;
    }

    public int getMVBackgroundAudioRid() {
        InterfaceC1755380vfh interfaceC1755380vfh = this.mWrapperMV;
        if (interfaceC1755380vfh == null) {
            C1765120vvP.LIZJ("VEEditor", "MV IS NOT SUPPORT !!!");
            return -900;
        }
        return interfaceC1755380vfh.LJIIL();
    }

    public int getMVBackgroundAudioTrackIndex() {
        InterfaceC1755380vfh interfaceC1755380vfh = this.mWrapperMV;
        if (interfaceC1755380vfh == null) {
            C1765120vvP.LIZJ("VEEditor", "MV IS NOT SUPPORT !!!");
            return -900;
        }
        return interfaceC1755380vfh.LJIJJLI();
    }

    public MVInfoBean getMVInfo() {
        InterfaceC1755380vfh interfaceC1755380vfh = this.mWrapperMV;
        if (interfaceC1755380vfh == null) {
            C1765120vvP.LIZJ("VEEditor", "MV IS NOT SUPPORT !!!");
            return null;
        }
        return interfaceC1755380vfh.LJJII();
    }

    public int getMVKaraokeAudioTrackIndex() {
        InterfaceC1755380vfh interfaceC1755380vfh = this.mWrapperMV;
        if (interfaceC1755380vfh == null) {
            C1765120vvP.LIZJ("VEEditor", "MV IS NOT SUPPORT !!!");
            return -900;
        }
        return interfaceC1755380vfh.LJJIII();
    }

    public VEMVAudioInfo getMVOriginalBackgroundAudio() {
        InterfaceC1755380vfh interfaceC1755380vfh = this.mWrapperMV;
        if (interfaceC1755380vfh == null) {
            C1765120vvP.LIZJ("VEEditor", "MV IS NOT SUPPORT !!!");
            return null;
        }
        return interfaceC1755380vfh.LJIILL();
    }

    public float getProjectMattingProgress() {
        float projectMattingProgress;
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        synchronized (c1755330vfc.LIZ) {
            C1765120vvP.LJI("VEEditor_VEFilterInvoker", "getProjectMattingProgress... ");
            projectMattingProgress = c1755330vfc.LIZIZ.getProjectMattingProgress();
        }
        return projectMattingProgress;
    }

    public Bitmap getReDrawBmp() {
        C1765120vvP.LJI("VEEditor", "getReDrawBmp...");
        Bitmap bitmap = this.mCurrentBmp;
        if (bitmap != null && !bitmap.isRecycled()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(this.mCurrentBmp);
        }
        return null;
    }

    public int getRuntimeGLVersion() {
        int runtimeGLVersion = this.mVideoEditor.getRuntimeGLVersion();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRuntimeGLVersion ");
        sb.append(runtimeGLVersion);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        return runtimeGLVersion;
    }

    public VEMVAlgorithmConfig getServerAlgorithmConfig() {
        InterfaceC1755380vfh interfaceC1755380vfh = this.mWrapperMV;
        if (interfaceC1755380vfh == null) {
            C1765120vvP.LIZJ("VEEditor", "MV IS NOT SUPPORT !!!");
            return null;
        }
        return interfaceC1755380vfh.LJ();
    }

    public int getTextLimitCount() {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "getTextLimitCount STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJJLL();
    }

    public boolean is2DBrushEmpty() {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "is2DBrushEmpty STICKER IS NOT SUPPORT !!!");
            return false;
        }
        return interfaceC1755340vfd.LJIILJJIL();
    }

    public boolean isAudioExtendToFileProcessing() {
        C1755580vg1 c1755580vg1 = (C1755580vg1) this.mWrapperAudioExtend;
        c1755580vg1.getClass();
        C1765120vvP.LJIIIIZZ("VEEditor_VESmartBGMInvoker", "isAudioExtendToFileProcessing");
        return c1755580vg1.LIZ.isAudioExtendToFileProcessing();
    }

    public boolean isValid() {
        boolean z;
        synchronized (this) {
            if (this.mVideoEditor.getNativeHandler() != 0) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public int pauseSync() {
        int iPauseSync;
        synchronized (this) {
            C1765120vvP.LJI("VEEditor", "pauseSync...");
            iPauseSync = this.mVideoEditor.pauseSync();
        }
        return iPauseSync;
    }

    public int refreshCurrentFrame() {
        int iRefreshCurrentFrame;
        synchronized (this) {
            C1765120vvP.LIZ("VEEditor", "refreshCurrentFrame...");
            iRefreshCurrentFrame = this.mVideoEditor.refreshCurrentFrame(0);
        }
        return iRefreshCurrentFrame;
    }

    public void releaseEngineUnitResourceAsync() {
        synchronized (this) {
            if (this.mVideoEditor != null) {
                C1765120vvP.LJIIIIZZ("VEEditor", "onRelease Async... ");
                this.mVideoEditor.stop();
                this.mVideoEditor.releaseEngineAsync();
            }
        }
    }

    public void startEffectMonitor() {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        synchronized (c1755330vfc.LIZ) {
            c1755330vfc.LIZIZ.startEffectMonitor();
        }
    }

    public void stop() {
        synchronized (this) {
            if (this.mVideoEditor != null) {
                C1765120vvP.LJIIIIZZ("VEEditor", "stop... ");
                this.mVideoEditor.stop();
            }
        }
    }

    public void stopEffectMonitor() {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        synchronized (c1755330vfc.LIZ) {
            c1755330vfc.LIZIZ.stopEffectMonitor();
        }
    }

    public int stopStickerAnimationPreview() {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "stopStickerAnimationPreview STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LIZIZ();
    }

    public int undo2DBrush() {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "undo2DBrush STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJIJJ();
    }

    public int uninitAudioExtendToFile() {
        C1755580vg1 c1755580vg1 = (C1755580vg1) this.mWrapperAudioExtend;
        c1755580vg1.getClass();
        C1765120vvP.LJIIIIZZ("VEEditor_VESmartBGMInvoker", "uninitAudioExtendToFile");
        return c1755580vg1.LIZ.uninitAudioExtendToFile();
    }

    private void clearNativeFromInvokers() {
        C1765120vvP.LJIIIIZZ("VEEditor", "clearNativeFromInvokers... ");
        InterfaceC1755380vfh interfaceC1755380vfh = this.mWrapperMV;
        if (interfaceC1755380vfh != null) {
            interfaceC1755380vfh.LJIJI();
        }
        InterfaceC1755390vfi interfaceC1755390vfi = this.mWrapperBingo;
        if (interfaceC1755390vfi != null) {
            interfaceC1755390vfi.LJIIIZ();
        }
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd != null) {
            interfaceC1755340vfd.LJFF();
        }
        InterfaceC1755790vgM interfaceC1755790vgM = this.mWrapperFilter;
        if (interfaceC1755790vgM != null) {
            ((C1755330vfc) interfaceC1755790vgM).LIZJ.clearNative();
        }
    }

    public int addInfoStickerWithBuffer() {
        if (this.mIsDestroying.get()) {
            C1765120vvP.LJIIIIZZ("VEEditor", "no need to addInfoStickerWithBuffer, is destroying, just return");
            return 0;
        }
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "addInfoStickerWithBuffer STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJIILLIIL();
    }

    public int flushSeekCmd() {
        int iFlushSeekCmd;
        synchronized (this) {
            C1765120vvP.LJI("VEEditor", "flushSeekCmd... ");
            iFlushSeekCmd = this.mVideoEditor.flushSeekCmd();
            if (iFlushSeekCmd < 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("flush error the ret: ");
                sb.append(iFlushSeekCmd);
                C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb));
            }
        }
        return iFlushSeekCmd;
    }

    public long getHandler() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getHandler... ");
        sb.append(this.mVideoEditor.getNativeHandler());
        C1765120vvP.LJIIIIZZ("VEEditor", StringBuilderCache.release(sb));
        return this.mVideoEditor.getNativeHandler();
    }

    public VESize getInitSize() {
        VESize vESize = new VESize(this.mInitDisplayWidth, this.mInitDisplayHeight);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getInitSize... initWidth:");
        sb.append(vESize.width);
        sb.append(", initHeight:");
        sb.append(vESize.height);
        C1765120vvP.LIZ("VEEditor", StringBuilderCache.release(sb));
        return vESize;
    }

    public VEState getState() {
        synchronized (this) {
            TEInterface tEInterface = this.mVideoEditor;
            if (tEInterface == null) {
                C1765120vvP.LJIIIIZZ("VEEditor", "video editor is created yet");
                return VEState.IDLE;
            }
            int curState = tEInterface.getCurState();
            if (curState < 0) {
                C1765120vvP.LJIIIIZZ("VEEditor", "native video editor is not inited, already released or releasing");
                return VEState.IDLE;
            }
            return VEState.valueOf(curState);
        }
    }

    public VESize getVideoResolution() {
        VESize vESize = this.mInitSize;
        VESize vESize2 = new VESize(vESize.width, vESize.height);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getVideoResolution... width:");
        sb.append(vESize2.width);
        sb.append(", height:");
        sb.append(vESize2.height);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        return vESize2;
    }

    public int initAudioExtendToFile() {
        C1755580vg1 c1755580vg1 = (C1755580vg1) this.mWrapperAudioExtend;
        c1755580vg1.getClass();
        C1765120vvP.LJI("VEEditor_VESmartBGMInvoker", "initAudioExtendToFile");
        int iInitAudioExtendToFile = c1755580vg1.LIZ.initAudioExtendToFile();
        if (iInitAudioExtendToFile != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initAudioExtendToFile failed, ret = ");
            sb.append(iInitAudioExtendToFile);
            C1765120vvP.LIZJ("VEEditor_VESmartBGMInvoker", StringBuilderCache.release(sb));
        }
        return iInitAudioExtendToFile;
    }

    public int initColorFilter() {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        c1755330vfc.getClass();
        C1765120vvP.LJI("VEEditor_VEFilterInvoker", "initColorFilter...");
        int i = c1755330vfc.LIZIZ.addFilters(new int[]{0}, new String[]{"color filter"}, new int[]{0}, new int[]{c1755330vfc.LIZ.getOutPoint()}, new int[]{0}, new int[]{7}, new int[]{1})[0];
        c1755330vfc.LIZLLL = i;
        return i;
    }

    public boolean isUseFilterProcess() {
        synchronized (this) {
            if (this.mInitSuccess) {
                if (this.mVideoEditor.getNativeHandler() == 0) {
                    return false;
                }
                this.mVideoEditor.genEditorStatus();
                return VEPublishSettingManager.LIZIZ().LIZLLL();
            }
            throw new VEException(-105, "Make sure the initialization is successful before calling!!!");
        }
    }

    public void onSurfaceDestroyed() {
        if (this.mIsDestroying.get()) {
            C1765120vvP.LJIIIIZZ("VEEditor", "no need to releasePreviewSurface, is destroying, just return");
            return;
        }
        synchronized (this) {
            if (this.mIsDestroying.get()) {
                C1765120vvP.LJIIIIZZ("VEEditor", "no need to releasePreviewSurface, just lock return");
            } else {
                C1765120vvP.LJIIIIZZ("VEEditor", "surfaceDestroyed...");
                this.mVideoEditor.releasePreviewSurface();
            }
        }
    }

    public int prepareOnlyAudio() {
        int iPrepareEngine;
        synchronized (this) {
            C1765120vvP.LJIIIIZZ("VEEditor", "prepareOnlyAudio...");
            this.mVideoEditor.setEnableRemuxVideo(false);
            this.mVideoEditor.setUsrRotate(0);
            iPrepareEngine = this.mVideoEditor.prepareEngine(3);
            if (iPrepareEngine != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("prepareOnlyAudio() prepareEngine failed: result: ");
                sb.append(iPrepareEngine);
                C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb));
                onMonitorError();
            }
        }
        return iPrepareEngine;
    }

    public void releaseEngine() {
        this.mIsDestroying.set(true);
        C1765120vvP.LJIIIIZZ("VEEditor", "releaseEngine... set destroying true");
        synchronized (this) {
            if (this.mVideoEditor != null) {
                C1765120vvP.LJIIIIZZ("VEEditor", "releaseEngine... ");
                this.mVideoEditor.stop();
                this.mVideoEditor.releaseEngine();
            }
            this.mIsDestroying.set(false);
        }
    }

    public void updateFilters() {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        c1755330vfc.getClass();
        C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", "updateFilters");
        int duration = c1755330vfc.LIZIZ.getDuration();
        int i = c1755330vfc.LIZLLL;
        if (i > -1) {
            c1755330vfc.LIZIZ.adjustFilterInOut(i, 0, duration);
        }
        int i2 = c1755330vfc.LJ;
        if (i2 > -1) {
            c1755330vfc.LIZIZ.adjustFilterInOut(i2, 0, duration);
        }
        int i3 = c1755330vfc.LJFF;
        if (i3 > -1) {
            c1755330vfc.LIZIZ.adjustFilterInOut(i3, 0, duration);
        }
    }

    private void createWrapperInvokers() {
        this.mWrapperMV = (InterfaceC1755380vfh) C02P1.LIZLLL("com.ss.android.vesdk.VEMVInvoker", new Class[]{VEEditor.class}, this);
        this.mWrapperBingo = (InterfaceC1755390vfi) C02P1.LIZLLL("com.ss.android.vesdk.VEBingoInvoker", new Class[]{VEEditor.class}, this);
        this.mWrapperSticker = (InterfaceC1755340vfd) C02P1.LIZLLL("com.ss.android.vesdk.VEStickerInvoker", new Class[]{VEEditor.class}, this);
        this.mWrapperFilter = new C1755330vfc(this);
        this.mWrapperSequence = new C1755560vfz(this);
        this.mWrapperAudioExtend = new C1755580vg1(this);
        if (this.mWrapperSticker == null) {
            C1765120vvP.LIZJ("VEEditor", "VEStickerInvoker is NULL");
        }
    }

    public void onMonitorError() {
        boolean zIsEmpty;
        long j;
        C0IPW c0ipw = this.mTEMonitorFilterMgr;
        synchronized (c0ipw) {
            zIsEmpty = ((HashMap) c0ipw.LIZ).isEmpty();
        }
        long j2 = 0;
        if (zIsEmpty) {
            j = 0;
        } else {
            j = 1;
        }
        C1763970vtY.LJFF(1, j, "te_composition_effect_add");
        if (!zIsEmpty) {
            C1763970vtY.LJI(1, "te_composition_effect_json", this.mTEMonitorFilterMgr.LIZLLL(0));
        }
        boolean zLIZIZ = this.mTEMonitorFilterMgr.LIZIZ();
        if (!zLIZIZ) {
            j2 = 1;
        }
        C1763970vtY.LJFF(1, j2, "te_composition_info_sticker_add");
        if (!zLIZIZ) {
            C1763970vtY.LJI(1, "te_composition_info_sticker_json", this.mTEMonitorFilterMgr.LIZLLL(1));
        }
        this.mTEMonitorFilterMgr.LIZJ();
        C1763970vtY.LJI(1, "iesve_veeditor_composition_finish_file", this.mCompileType);
        C1763970vtY.LJI(1, "iesve_veeditor_composition_finish_result", "fail");
        C1763970vtY.LJI(1, "iesve_veeditor_composition_finish_reason", "");
        C1763970vtY.LJIIIZ(1);
    }

    public int play() {
        if (this.mIsDestroying.get()) {
            C1765120vvP.LJIIIIZZ("VEEditor", "no need to play, is destroying, just return");
            return 0;
        }
        synchronized (this) {
            if (this.mIsDestroying.get()) {
                C1765120vvP.LJIIIIZZ("VEEditor", "no need to play, is destroying, just lock return");
                return 0;
            }
            C1765120vvP.LJIIIIZZ("VEEditor", "play...");
            this.miFrameCount = 0;
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.mlLastTimeMS = jCurrentTimeMillis;
            if (this.mlFirstPlayTimeMS == 0) {
                this.mlFirstPlayTimeMS = jCurrentTimeMillis;
            }
            return this.mVideoEditor.start();
        }
    }

    public VEEditorModel saveModel() {
        C1765120vvP.LJI("VEEditor", "saveModel...");
        if (this.mInitSuccess) {
            VEEditorModel vEEditorModel = new VEEditorModel();
            vEEditorModel.reverseDone = this.mResManager.mReverseDone;
            vEEditorModel.videoOutRes = this.mVideoOutRes;
            vEEditorModel.videoGravity = this.mVideoGravity;
            vEEditorModel.videoScaleType = this.mVideoScaletype;
            vEEditorModel.separateAV = this.mbSeparateAV.booleanValue();
            vEEditorModel.masterTrackIndex = this.mMasterTrackIndex;
            vEEditorModel.hostTrackIndex = this.mVideoEditor.getHostTrackIndex();
            InterfaceC1755790vgM interfaceC1755790vgM = this.mWrapperFilter;
            vEEditorModel.audioEffectFilterIndex = ((C1755330vfc) interfaceC1755790vgM).LJI;
            vEEditorModel.colorFilterIndex = ((C1755330vfc) interfaceC1755790vgM).LIZLLL;
            vEEditorModel.effectHDRFilterIndex = ((C1755330vfc) interfaceC1755790vgM).LJ;
            vEEditorModel.mLensHDRFilterIndex = ((C1755330vfc) interfaceC1755790vgM).LJFF;
            VEEditorResManager vEEditorResManager = this.mResManager;
            vEEditorModel.videoPaths = vEEditorResManager.mVideoPaths;
            vEEditorModel.audioPaths = vEEditorResManager.mAudioPaths;
            vEEditorModel.transitions = vEEditorResManager.mTransitions;
            vEEditorModel.backgroundColor = this.mBackGroundColor;
            vEEditorModel.videoBackgroundColor = this.mVideoBackGroundColor;
            return vEEditorModel;
        }
        C1765120vvP.LIZJ("VEEditor", "saveModel error, editor is not init...");
        return null;
    }

    public void updateInitDisplaySize() {
        VESize vESize = this.mInitSize;
        int i = vESize.width;
        int i2 = vESize.height;
        float f = i / i2;
        int i3 = this.mSurfaceWidth;
        int i4 = this.mSurfaceHeight;
        if (f > i3 / i4) {
            this.mInitDisplayWidth = i3;
            this.mInitDisplayHeight = (int) (i3 / (i / i2));
        } else {
            this.mInitDisplayHeight = i4;
            this.mInitDisplayWidth = (int) (i4 / (i2 / i));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateInitDisplaySize... mInitDisplayWidth:");
        sb.append(this.mInitDisplayWidth);
        sb.append(", mInitDisplayHeight:");
        sb.append(this.mInitDisplayHeight);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
    }

    public void destroy() {
        this.mIsDestroying.set(true);
        C1765120vvP.LJIIIIZZ("VEEditor", "destroy... set destroying true");
        synchronized (this) {
            this.mInitSuccess = false;
            C1765120vvP.LJIIIIZZ("VEEditor", "onDestroy... ");
            cancelCompileProbe();
            if (this.mVideoEditor.getNativeHandler() == 0) {
                return;
            }
            this.mVideoEditor.stop();
            if (this.mPageMode == 1) {
                C1763970vtY.LJIIIZ(3);
            }
            SurfaceView surfaceView = this.mSurfaceView;
            if (surfaceView != null) {
                surfaceView.getHolder().removeCallback(this.mSurfaceCallback);
            } else {
                TextureView textureView = this.mTextureView;
                if (textureView != null && textureView.getSurfaceTextureListener() == this.mTextureListener) {
                    this.mTextureView.setSurfaceTextureListener(null);
                }
            }
            this.mSurfaceView = null;
            this.mTextureView = null;
            this.mSurfaceTexture = null;
            TEInterface tEInterface = this.mVideoEditor;
            if (tEInterface != null) {
                tEInterface.setOpenGLListeners(null);
                this.mVideoEditor.setInfoListener(null);
                this.mVideoEditor.setErrorListener(null);
                this.mVideoEditor.destroyEngine();
                clearNativeFromInvokers();
            }
            this.mResManager = null;
            Bitmap bitmap = this.mCurrentBmp;
            if (bitmap != null && !bitmap.isRecycled()) {
                this.mCurrentBmp.recycle();
                this.mCurrentBmp = null;
            }
            this.mIsDestroying.set(false);
        }
    }

    public int genReverseVideo() {
        C1765120vvP.LJIIIIZZ("VEEditor", "genReverseVideo");
        String[] strArr = this.mResManager.mVideoPaths;
        if (strArr != null && strArr.length > 0) {
            cancelCompileProbe();
            long jCurrentTimeMillis = System.currentTimeMillis();
            FFMpegInvoker fFMpegInvoker = new FFMpegInvoker();
            VEEditorResManager vEEditorResManager = this.mResManager;
            vEEditorResManager.mReverseVideoPath = new String[vEEditorResManager.mVideoPaths.length];
            int i = 0;
            while (true) {
                VEEditorResManager vEEditorResManager2 = this.mResManager;
                if (i < vEEditorResManager2.mVideoPaths.length) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(i);
                    sb.append("");
                    String strGenReverseVideoPath = vEEditorResManager2.genReverseVideoPath(StringBuilderCache.release(sb));
                    int iAddFastReverseVideo = fFMpegInvoker.addFastReverseVideo(this.mResManager.mVideoPaths[i], strGenReverseVideoPath);
                    if (this.mCancelReverse) {
                        C1765120vvP.LJIIIIZZ("VEEditor", "genReverseVideo fail: cancel reverse");
                        this.mCancelReverse = false;
                        return -1;
                    }
                    if (iAddFastReverseVideo != 0) {
                        if (iAddFastReverseVideo == -4) {
                            C1765120vvP.LIZJ("VEEditor", "genReverseVideo fail: not video (-4)");
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("reverse mResManager.mVideoPaths[i] failed: ");
                            sb2.append(iAddFastReverseVideo);
                            throw new VEException(-1, StringBuilderCache.release(sb2));
                        }
                    }
                    this.mResManager.mReverseVideoPath[i] = strGenReverseVideoPath;
                    i++;
                } else {
                    vEEditorResManager2.mReverseDone = true;
                    C1763970vtY.LJFF(1, System.currentTimeMillis() - jCurrentTimeMillis, "te_edit_reverse_time");
                    return 0;
                }
            }
        } else {
            C1765120vvP.LIZJ("VEEditor", "genReverseVideo error:invalid videoPaths");
            return -100;
        }
    }

    public synchronized Bitmap getCurrTransparentImage() {
        int i;
        C1765120vvP.LJI("VEEditor", "getCurrTransparentImage in.");
        VESize videoResolution = getVideoResolution();
        int i2 = videoResolution.width;
        Bitmap bitmap = null;
        if (i2 == 0 || (i = videoResolution.height) == 0) {
            return null;
        }
        if (i2 % 2 == 1) {
            i2++;
        }
        if (i % 2 == 1) {
            i++;
        }
        try {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            int transparentImage = this.mVideoEditor.getTransparentImage(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            if (transparentImage != 0) {
                C1765120vvP.LIZJ("VEEditor", "getCurrTransparentImage failed " + transparentImage);
                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null && !bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.isRecycled()) {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                }
            } else {
                bitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            }
            C1765120vvP.LJI("VEEditor", "getCurrTransparentImage done.");
            return bitmap;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VEEditor", "getCurrTransparentImage", "java/lang/Exception", ProfileManager.VERSION);
            C1765120vvP.LIZJ("VEEditor", "getCurrTransparentImage createBitmap failed " + e.getMessage());
            return null;
        }
    }

    public int prepare() {
        int iPrepareEngine;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init start---> init end  VE cost: ");
        sb.append(this.editor_time + this.model_sequence_time);
        C1765120vvP.LJIIIIZZ("VEEditor", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("init start---> init end  VE sequence cost: ");
        sb2.append(this.model_sequence_time);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("init start---> init end  VE editor cost: ");
        sb3.append(this.editor_time);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb3));
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this) {
            C1765120vvP.LJIIIIZZ("VEEditor", "prepare...");
            setVideoBackgroudColor(this.mVideoBackGroundColor);
            this.mVideoEditor.setEnableRemuxVideo(false);
            this.mVideoEditor.setUsrRotate(0);
            iPrepareEngine = this.mVideoEditor.prepareEngine(0);
            if (iPrepareEngine != 0) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("prepare() prepareEngine failed: result: ");
                sb4.append(iPrepareEngine);
                C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb4));
                onMonitorError();
            }
            int[] initResolution = this.mVideoEditor.getInitResolution();
            VESize vESize = this.mInitSize;
            vESize.width = initResolution[0];
            vESize.height = initResolution[1];
            if (this.mSurfaceWidth > 0 && this.mSurfaceHeight > 0) {
                updateInitDisplaySize();
            }
            setBackgroundColor(this.mBackGroundColor);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("prepare... cost ");
            sb5.append(System.currentTimeMillis() - jCurrentTimeMillis);
            C1765120vvP.LJIIIIZZ("VEEditor", StringBuilderCache.release(sb5));
        }
        return iPrepareEngine;
    }

    public void releaseResource() {
        synchronized (this) {
            this.mInitSuccess = false;
            C1765120vvP.LJIIIIZZ("VEEditor", "onReleaseResource... ");
            if (this.mVideoEditor.getNativeHandler() == 0) {
                return;
            }
            if (this.mPageMode == 1) {
                C1763970vtY.LJIIIZ(3);
            }
            this.mVideoEditor.releasePreviewSurface();
            SurfaceView surfaceView = this.mSurfaceView;
            if (surfaceView != null) {
                surfaceView.getHolder().removeCallback(this.mSurfaceCallback);
            } else {
                TextureView textureView = this.mTextureView;
                if (textureView != null && textureView.getSurfaceTextureListener() == this.mTextureListener) {
                    this.mTextureView.setSurfaceTextureListener(null);
                }
            }
            this.mSurfaceView = null;
            this.mTextureView = null;
            TEInterface tEInterface = this.mVideoEditor;
            if (tEInterface != null) {
                tEInterface.setOpenGLListeners(null);
                this.mVideoEditor.setInfoListener(null);
                this.mVideoEditor.setErrorListener(null);
                C1765120vvP.LJIIIIZZ("VEEditor", "onReleaseResource... setNativeHandler 0");
                this.mVideoEditor.setNativeHandler(0L);
                clearNativeFromInvokers();
            }
            this.mResManager = null;
            Bitmap bitmap = this.mCurrentBmp;
            if (bitmap != null && !bitmap.isRecycled()) {
                this.mCurrentBmp.recycle();
                this.mCurrentBmp = null;
            }
        }
    }

    public static void setHWEncodeParam(C1755860vgT c1755860vgT) {
        TEAvcEncoder.setEncodeParams(c1755860vgT);
    }

    public static void setLensOneKeyHdrMaxCacheSize(int i) {
        TEInterface.setLensOneKeyHdrMaxCacheSize(i);
    }

    public void setCompileListener(VEListener.VEEditorCompileListener vEEditorCompileListener) {
        this.mCompileListener = vEEditorCompileListener;
    }

    public void setFirstFrameListener(InterfaceC730870Sew interfaceC730870Sew) {
        this.mFirstFrameListener = interfaceC730870Sew;
    }

    public void setInitSuccess(boolean z) {
        this.mInitSuccess = z;
    }

    public void setInitTimeMS(long j) {
        this.mlInitTimeMS = j;
    }

    public void setLastTimeMS(long j) {
        this.mlLastTimeMS = j;
    }

    public void setMasterTrackIndex(int i) {
        this.mMasterTrackIndex = i;
    }

    public void setSeparateAV(Boolean bool) {
        this.mbSeparateAV = bool;
    }

    public void setSurfaceCreatedDoneLister(InterfaceC1755700vgD interfaceC1755700vgD) {
        this.mSurfaceCreatedDoneListener = interfaceC1755700vgD;
    }

    public void setVEEncoderListener(InterfaceC1114790f0U interfaceC1114790f0U) {
        this.mEncoderListener = interfaceC1114790f0U;
    }

    public void setVideoOutRes(VIDEO_RATIO video_ratio) {
        this.mVideoOutRes = video_ratio;
    }

    public static int enableDisplayP3ReEncode(boolean z) {
        return TEInterface.enableDisplayP3ReEncode(z);
    }

    public static int enableDisplayP3Render(boolean z) {
        return TEInterface.enableDisplayP3Render(z);
    }

    public static int enableFirstFrameOpt(boolean z) {
        return TEInterface.enableFirstFrameOpt(z);
    }

    public static void setSmartCodecPath(List<String> list) {
        TEAvcEncoder.setSmartCodecPath(list);
    }

    public int addVidoeClipWithAlgorithm(String[] strArr) {
        return this.mWrapperBingo.LIZ();
    }

    public int cancelGenVideoFrame(int i) {
        return this.mWrapperBingo.LJIIJ();
    }

    public int checkScoresFile(String str) {
        return this.mWrapperBingo.LJIILLIIL();
    }

    public int deleteAudioTrack(int i) {
        return deleteAudioTrack(i, false);
    }

    public int deleteVideoClipWithAlgorithm(int i) {
        return this.mWrapperBingo.LJIIL();
    }

    public int enableHighSpeedForSingle(boolean z) {
        return this.mVideoEditor.enableHighSpeedForSingle(z);
    }

    public int faceCoverSetDir(String str) {
        return this.mVideoEditor.faceCoverSetDir(str);
    }

    public int initWithCanvas(C1755760vgJ c1755760vgJ) {
        synchronized (this) {
            throw null;
        }
    }

    public boolean isGestureRegistered(VEGestureEvent vEGestureEvent) {
        return this.mVideoEditor.isGestureRegistered(vEGestureEvent);
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        C1765120vvP.LJII("VEEditor", "onFrameAvailable...");
    }

    public int removeMusic(int i) {
        return this.mWrapperBingo.V3();
    }

    public void setAlgorithmReplayModePlay(String str) {
        this.mVideoEditor.setAlgorithmReplay(2, str);
    }

    public void setAlgorithmReplayModeSave(String str) {
        this.mVideoEditor.setAlgorithmReplay(1, str);
    }

    public void setCompileDumpFilePath(String str) {
        this.mVideoEditor.setCompileDumpFilePath(str);
    }

    public int setDestroyVersion(boolean z) {
        return this.mVideoEditor.setDestroyVersion(z);
    }

    public int setEffectListener(VEListener.VEEditorEffectListener vEEditorEffectListener) {
        this.mVideoEditor.setEffectCallback(vEEditorEffectListener);
        return 0;
    }

    public void setForceDetectForFirstFrameByClip(boolean z) {
        this.mVideoEditor.setForceDetectForFirstFrameByClip(z);
    }

    public int setInterimScoresToFile(String str) {
        return this.mWrapperBingo.LJIILL();
    }

    public int setMessageCenterListener(VEListener.VEMessageCenterListener vEMessageCenterListener) {
        return this.mVideoEditor.setMessageCenterListener(vEMessageCenterListener);
    }

    public void setMultiComposer(boolean z) {
        this.mVideoEditor.setMultiComposer(z);
    }

    public int setMusicCropRatio(int i) {
        return this.mWrapperBingo.LIZIZ();
    }

    public void setMusicSRTEffectFilterIndex(int i) {
        ((C1755330vfc) this.mWrapperFilter).LJII = i;
    }

    public void dumpSequence(String str) {
        synchronized (this) {
            this.mVideoEditor.dumpSequence(str);
        }
    }

    public int enableEffectAmazing(boolean z) {
        int iEnableEffectAmazing;
        synchronized (this) {
            iEnableEffectAmazing = this.mVideoEditor.enableEffectAmazing(z);
        }
        return iEnableEffectAmazing;
    }

    public void enableFaceDetect(boolean z) {
        synchronized (this) {
            this.mVideoEditor.enableFaceDetect(z);
        }
    }

    public void enableGenderDetect(boolean z) {
        synchronized (this) {
            this.mVideoEditor.enableGenderDetect(z);
        }
    }

    public void enableHDRSetting(boolean z) {
        ((C1755330vfc) this.mWrapperFilter).LIZIZ.enableHDRSetting(z);
    }

    public boolean restore(VEEditorModel vEEditorModel) {
        throw new VEException(-200, "Deprecated, no longer supported!");
    }

    public int setDeviceRotation(float[] fArr) {
        return setDeviceRotation(fArr, -1.0d);
    }

    public synchronized void setDldEnabled(boolean z) {
        ((C1755330vfc) this.mWrapperFilter).LIZIZ.setDldEnabled(z);
    }

    public synchronized void setDldThrVal(int i) {
        ((C1755330vfc) this.mWrapperFilter).LIZIZ.setDldThrVal(i);
    }

    public void setEnableMultipleAudioFilter(boolean z) {
        ((C1755330vfc) this.mWrapperFilter).LIZIZ.setEnableMultipleAudioFilter(z);
    }

    public void setExpandLastFrame(boolean z) {
        C1765120vvP.LJI("VEEditor", "setExpandLastFrame...");
        this.mVideoEditor.setExpandLastFrame(z);
    }

    public void setListenerForMV(InterfaceC1756010vgi interfaceC1756010vgi) {
        InterfaceC1755380vfh interfaceC1755380vfh = this.mWrapperMV;
        if (interfaceC1755380vfh == null) {
            C1765120vvP.LIZJ("VEEditor", "MV IS NOT SUPPORT !!!");
        } else {
            interfaceC1755380vfh.LJIIIIZZ();
        }
    }

    public void setLoopPlay(boolean z) {
        C1765120vvP.LJI("VEEditor", "setLoopPlay");
        this.mVideoEditor.setLooping(z);
    }

    public void setOnErrorListener(VECommonCallback vECommonCallback) {
        this.mUserCommonErrorCallback = vECommonCallback;
        C1765120vvP.LJI("VEEditor", "setOnErrorListener...");
    }

    public void setOnInfoListener(VECommonCallback vECommonCallback) {
        C1765120vvP.LJI("VEEditor", "setOnInfoListener...");
        this.mUserCommonInfoCallback = vECommonCallback;
    }

    public void setSurfaceReDraw(boolean z) {
        C1765120vvP.LJI("VEEditor", "setSurfaceReDraw...");
        this.mReDrawSurface = z;
        if (!z) {
            this.mCurrentBmp = null;
        }
    }

    public void setUseLargeMattingModel(boolean z) {
        synchronized (this) {
            this.mVideoEditor.setUseLargeMattingModel(z);
        }
    }

    public void setVideoOutputListener(InterfaceC1114870f0c interfaceC1114870f0c) {
        this.mVideoOutputListener = interfaceC1114870f0c;
        if (this.mVideoOutputListener != null) {
            TEInterface.openOutputCallback(true);
        }
    }

    public void setVideoPaths(String[] strArr) {
        C1765120vvP.LJIIIIZZ("VEEditor", "setVideoPaths");
        this.mResManager.mVideoPaths = strArr;
    }

    public void setmKeyFrameListener(InterfaceC1755660vg9 interfaceC1755660vg9) {
        this.mKeyFrameListener = interfaceC1755660vg9;
        if (interfaceC1755660vg9 != null) {
            this.mVideoEditor.setKeyFrameCallback(this.mkeyFrameCallback);
        }
    }

    public void setmMattingListener(InterfaceC1755970vge interfaceC1755970vge) {
        if (interfaceC1755970vge != null) {
            this.mVideoEditor.setMattingCallback(this.mMattingCallback);
        }
    }

    public void updateMVFilterInternal(int i) {
        InterfaceC1755380vfh interfaceC1755380vfh = this.mWrapperMV;
        if (interfaceC1755380vfh != null && interfaceC1755380vfh.LJJIFFI()) {
            this.mWrapperMV.LJI();
        }
    }

    public static int enableHighSpeed(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableHighSpeed ");
        sb.append(z);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        return TEInterface.enableHighSpeed(z);
    }

    public static int enableMultiThreadDecode(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableMultiThreadDecode ");
        sb.append(z);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        return TEInterface.enableMultiThreadDecode(z);
    }

    public static int enableOptPlayBackDropFrame(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableOptPlayBackDropFrame ");
        sb.append(z);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        return TEInterface.enableOptPlayBackDropFrame(z);
    }

    public static int enableSeekAndPreloadOpt(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableSeekAndPreloadOpt ");
        sb.append(z);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        return TEInterface.enableSeekAndPreloadOpt(z);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0eUL] */
    public static C1094860eUL getMVInfoStatic(String str) {
        C1765120vvP.LJIIIIZZ("VEEditor", "getMVInfoStatic...");
        final ArrayList<MVResourceBean> arrayList = ((MVInfoBean) TEInterface.getMVInfoStatic(str)).resources;
        return new Object(arrayList) { // from class: X.0eUL
            public final List<MVResourceBean> LIZ;

            {
                if (arrayList == null) {
                    new ArrayList();
                }
                this.LIZ = arrayList;
            }
        };
    }

    public static void openEditorFpsLog(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openEditorFpsLog ");
        sb.append(z);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        VERuntimeConfig.LIZIZ = z;
        TEInterface.openEditorFpsLog(z);
    }

    public static void setAutoPrepareStatic(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAutoPrepare... ");
        sb.append(z);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        mSAutoPrepare = z;
    }

    public static int setEnableEffectCanvas(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEnableEffectCanvas: ");
        sb.append(z);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        return TEInterface.setEnableEffectCanvas(z);
    }

    public static int setEnableEffectTransition(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEnableEffectTransition: ");
        sb.append(z);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        return TEInterface.setEnableEffectTransition(z);
    }

    public static int setEnableRefaComposer(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEnableRefaComposer: ");
        sb.append(z);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        return TEInterface.setEnableRefaComposer(z);
    }

    public static int setForceDropFrameWithoutAudio(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setForceDropFrameWithoutAudio: ");
        sb.append(z);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        return TEInterface.setForceDropFrameWithoutAudio(z);
    }

    public static int setInfoStickerTransEnable(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setInfoStickerTransEnable enable:");
        sb.append(z);
        C1765120vvP.LJIIIIZZ("VEEditor", StringBuilderCache.release(sb));
        return TEInterface.setInfoStickerTransEnable(z);
    }

    public static int setMaxAudioReaderLimits(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMaxAudioReaderLimits... ");
        sb.append(i);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        return TEInterface.setMaxAudioReaderCount(i);
    }

    public static int setMaxImageBufferCount(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMaxImageBufferCount: ");
        sb.append(i);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        return TEInterface.setImageBufferLimit(i, 1920, 1920);
    }

    public static int setMaxSoftWareReaderCount(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMaxSoftWareReaderCount... ");
        sb.append(i);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        return TEInterface.setMaxSoftWareVideoReaderCount(i, -1, -1, -1);
    }

    public int addEmojiSticker(String str) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "addEmojiSticker STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJLIIIJ();
    }

    public int addTextSticker(String str) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "addTextSticker1, STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LIZLLL();
    }

    public int beginInfoStickerPin(int i) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "beginInfoStickerPin STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJIIZILJ();
    }

    public int cancelInfoStickerPin(int i) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "cancelInfoStickerPin STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJIFFI();
    }

    public void clearDisplay(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearDisplay... color:");
        sb.append(i);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        this.mVideoEditor.clearDisplay(i);
    }

    public int deleteFilters(int[] iArr) {
        int iRemoveFilter;
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        synchronized (c1755330vfc.LIZ) {
            C1765120vvP.LJI("VEEditor_VEFilterInvoker", "deleteFilters...");
            iRemoveFilter = c1755330vfc.LIZIZ.removeFilter(iArr);
        }
        return iRemoveFilter;
    }

    public int deleteSticker(int i) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "deleteSticker STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJIIJZLJL();
    }

    public void enableWatermarkMetadata(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableWatermarkMetadata:");
        sb.append(z);
        C1765120vvP.LJIIIIZZ("VEEditor", StringBuilderCache.release(sb));
        this.mVideoEditor.enableWatermarkMetadata(z);
    }

    public int end2DBrush(String str) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "end2DBrush STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJJJL();
    }

    public float getColorFilterIntensity(String str) {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        c1755330vfc.getClass();
        if (TextUtils.isEmpty(str)) {
            return -1.0f;
        }
        return c1755330vfc.LIZIZ.getColorFilterIntensity(str);
    }

    public Bitmap getCurrDisplayImage(int i) {
        return getCurrDisplayImage(i, VEQualityScoreType.VQScoreNone, "");
    }

    public float[] getInfoStickerBoundingBox(int i) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "getInfoStickerBoundingBox STICKER IS NOT SUPPORT !!!");
            return null;
        }
        return interfaceC1755340vfd.LJIJJLI();
    }

    public float[] getInfoStickerBoundingBoxWithoutRotate(int i) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "getInfoStickerBoundingBoxWithoutRotate STICKER IS NOT SUPPORT !!!");
            return null;
        }
        return interfaceC1755340vfd.LJIIJ();
    }

    public int getInfoStickerPinState(int i) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "getInfoStickerPinState STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJJJZ();
    }

    public float getInfoStickerRotate(int i) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "getInfoStickerRotate STICKER IS NOT SUPPORT !!!");
            return -901.0f;
        }
        return interfaceC1755340vfd.LJIILIIL();
    }

    public float getInfoStickerScale(int i) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "getInfoStickerScale STICKER IS NOT SUPPORT !!!");
            return -901.0f;
        }
        return interfaceC1755340vfd.LJJLIIIIJ();
    }

    public String getInfoStickerTemplateParams(int i) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "getInfoStickerTemplateParams STICKER IS NOT SUPPORT !!!");
            return null;
        }
        return interfaceC1755340vfd.LJIIJJI();
    }

    public boolean getInfoStickerVisible(int i) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "getInfoStickerVisible STICKER IS NOT SUPPORT !!!");
            return false;
        }
        return interfaceC1755340vfd.LJJJ();
    }

    public String getInfostickertemplateParams(String str) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "getInfostickertemplateParams STICKER IS NOT SUPPORT !!!");
            return null;
        }
        return interfaceC1755340vfd.LJJJLZIJ();
    }

    public Map<Integer, List<MVResourceBean>> getMVUserVideoInfo(String str) {
        InterfaceC1755380vfh interfaceC1755380vfh = this.mWrapperMV;
        if (interfaceC1755380vfh == null) {
            C1765120vvP.LIZJ("VEEditor", "MV IS NOT SUPPORT !!!");
            return null;
        }
        return interfaceC1755380vfh.LJIL();
    }

    public String getMetadata(String str) {
        synchronized (this) {
            C1765120vvP.LJIIIIZZ("VEEditor", "getMetadata...");
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            return this.mVideoEditor.getMetaData(str);
        }
    }

    public boolean getStickerIsDynamic(int i) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "getStickerIsDynamic fail !!!");
            return false;
        }
        return interfaceC1755340vfd.LJJLIIIJLLLLLLLZ();
    }

    public int getTextContent(InterfaceC783270UhG interfaceC783270UhG) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "getTextContent STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.getTextContent();
    }

    public long getVideoClipEndTime(int i) {
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        c1755560vfz.LIZ.getBusinessManager().getClass();
        return c1755560vfz.LIZIZ.getClipSequenceOut(0, 0, i);
    }

    public boolean[] isFileInfoCacheExist(String[] strArr) {
        boolean[] zArr;
        synchronized (this) {
            int length = strArr.length;
            zArr = new boolean[length];
            for (int i = 0; i < length; i++) {
                String str = strArr[i];
                if (str != null && !str.isEmpty()) {
                    zArr[i] = true;
                }
            }
        }
        return zArr;
    }

    public boolean isInfoStickerAnimatable(int i) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "isInfoStickerAnimatable STICKER IS NOT SUPPORT !!!");
            return false;
        }
        return interfaceC1755340vfd.LJJIJ();
    }

    public int lockSeekVideoClip(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lockSeekVideoClip ");
        sb.append(i);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        return this.mVideoEditor.lockSeekVideoClip(i);
    }

    public int notifyHideKeyBoard(boolean z) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "notifyHideKeyBoard STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJJJIZL();
    }

    public int pause(int i) {
        synchronized (this) {
            if (i == 0) {
                return pause();
            }
            return this.mVideoEditor.pause(1);
        }
    }

    public int pauseEffectAudio(boolean z) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "pauseEffectAudio STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJ();
    }

    public int pauseInfoStickerAnimation(boolean z) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "pauseInfoStickerAnimation STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJLIIIJL();
    }

    public int refreshWithCallback(InterfaceC730860Sev interfaceC730860Sev) {
        int iRefreshCurrentFrame;
        synchronized (this) {
            C1765120vvP.LJI("VEEditor", "refresh with cb... ");
            this.mSeekListener = interfaceC730860Sev;
            iRefreshCurrentFrame = this.mVideoEditor.refreshCurrentFrame(SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek.getValue());
        }
        return iRefreshCurrentFrame;
    }

    public int removeInfoSticker(int i) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "removeInfoSticker STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LIZJ();
    }

    public int removeSegmentVolume(int i) {
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        if (i < 0) {
            c1755560vfz.getClass();
            return -100;
        }
        return c1755560vfz.LIZIZ.removeFilter(new int[]{i});
    }

    public int set2DBrushCanvasAlpha(float f) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "set2DBrushCanvasAlpha STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJIL();
    }

    public int set2DBrushColor(int i) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "set2DBrushColor STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJJJLI();
    }

    public int set2DBrushSize(float f) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "set2DBrushSize STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJLIIIL();
    }

    public void setAutoPrepare(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAutoPrepare... ");
        sb.append(z);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        this.mAutoPrepare = z;
    }

    public void setBackgroundColor(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setBackgroundColor... color:");
        sb.append(i);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        this.mBackGroundColor = i;
        this.mVideoEditor.setBackGroundColor(i);
    }

    public int setColorFilter(String str) {
        return ((C1755330vfc) this.mWrapperFilter).LJII(str, 0.0f, true, false);
    }

    public synchronized void setDleEnabled(boolean z) {
        if (z) {
            C1765120vvP.LIZJ("VEEditor", "compileProbe setDleEnabled enabled = false");
            cancelCompileProbe();
            ((C1755330vfc) this.mWrapperFilter).LIZIZ.setDleEnabled(z);
        } else {
            ((C1755330vfc) this.mWrapperFilter).LIZIZ.setDleEnabled(z);
        }
    }

    public synchronized void setDleEnabledPreview(boolean z) {
        if (z) {
            C1765120vvP.LIZJ("VEEditor", "compileProbe setDleEnabledPreview enabled = false");
            cancelCompileProbe();
            ((C1755330vfc) this.mWrapperFilter).LIZIZ.setDleEnabledPreview(z);
        } else {
            ((C1755330vfc) this.mWrapperFilter).LIZIZ.setDleEnabledPreview(z);
        }
    }

    public void setEditorMode(int i) {
        this.mEditorMode = i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEditorMode: ");
        sb.append(i);
        C1765120vvP.LJIIIIZZ("VEEditor", StringBuilderCache.release(sb));
    }

    public void setEditorUsageType(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEditorUsageType... ");
        sb.append(str);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        this.mUsageType = str;
    }

    public int setEffectBgmEnable(boolean z) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "setEffectBgmEnable STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJLIIIJJIZ();
    }

    public void setHeightWidthRatio(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setHeightWidthRatio... ratio:");
        sb.append(f);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        this.mVideoEditor.setHeightWidthRatio(f);
    }

    public int setInfoStickerBufferCallback(VEListener.VEInfoStickerBufferListener vEInfoStickerBufferListener) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "setInfoStickerBufferCallback STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJIIJ();
    }

    public int setInfoStickerCallSync(boolean z) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "setInfoStickerCallSync STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJLIIIJILLIZJL();
    }

    public int setInfoStickerRestoreMode(int i) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "setInfoStickerRestoreMode STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJJZ();
    }

    public int setLanguage(String str) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "setLanguage STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJIL();
    }

    public int setLensHDRFilter(String str) {
        return ((C1755330vfc) this.mWrapperFilter).LJIIJJI(1.0d, str);
    }

    public int setMVAudioBeatAlgorithmResult(VEMVAudioAlgorithmResult vEMVAudioAlgorithmResult) {
        InterfaceC1755380vfh interfaceC1755380vfh = this.mWrapperMV;
        if (interfaceC1755380vfh == null) {
            C1765120vvP.LIZJ("VEEditor", "MV IS NOT SUPPORT !!!");
            return -900;
        }
        return interfaceC1755380vfh.LJJ();
    }

    public int setMVDataJson(String str) {
        InterfaceC1755380vfh interfaceC1755380vfh = this.mWrapperMV;
        if (interfaceC1755380vfh == null) {
            C1765120vvP.LIZJ("VEEditor", "MV IS NOT SUPPORT !!!");
            return -900;
        }
        return interfaceC1755380vfh.LJIIJJI();
    }

    public void setMessageHandlerLooper(Looper looper) {
        if (looper != null) {
            HandlerC1755820vgP handlerC1755820vgP = new HandlerC1755820vgP(this, looper);
            QmiHandler.setName2(handlerC1755820vgP, "VEEditor_setMessageHandlerLooper_mMessageHandler");
            this.mMessageHandler = handlerC1755820vgP;
        } else {
            QmiHandler.removeCallbacksAndMessages2(this.mMessageHandler, null);
            this.mMessageHandler = null;
        }
    }

    public int setMusicSrtEffect(VEMusicSRTEffectParam vEMusicSRTEffectParam) {
        return ((C1755330vfc) this.mWrapperFilter).LJIIL(vEMusicSRTEffectParam, false);
    }

    public int setPreviewFps(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPreviewFps = ");
        sb.append(i);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        this.mVideoEditor.setPreviewFps(i);
        return 0;
    }

    public int setReverseVideoPaths(String[] strArr) {
        C1765120vvP.LJIIIIZZ("VEEditor", "setReverseVideoPaths");
        if (strArr != null && strArr.length > 0) {
            VEEditorResManager vEEditorResManager = this.mResManager;
            if (vEEditorResManager != null) {
                vEEditorResManager.mReverseVideoPath = strArr;
                vEEditorResManager.mReverseDone = true;
                return 0;
            }
            return 0;
        }
        C1765120vvP.LIZJ("VEEditor", "setReverseVideoPaths error, reverseVideoPaths is null");
        return -100;
    }

    public int setScaleMode(SCALE_MODE scale_mode) {
        if (this.mIsDestroying.get()) {
            C1765120vvP.LJIIIIZZ("VEEditor", "set scale mode failed,is destroying, just return");
            return 0;
        }
        return setScaleMode(scale_mode, 0.0f, 0.0f);
    }

    public int setSpeedRatio(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSpeedRatio = ");
        sb.append(f);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        this.mVideoEditor.setSpeedRatio(f);
        return 0;
    }

    public int setTextBitmapCallback(InterfaceC1097140eY1 interfaceC1097140eY1) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "setTextBitmapCallback STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJII();
    }

    public void setVideoBackgroudColor(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVideoBackgroudColor... color:");
        sb.append(i);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        this.mVideoBackGroundColor = i;
        this.mVideoEditor.setVideoBackGroundColor(i);
    }

    public int stopInfoStickerPin(int i) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "stopInfoStickerPin STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJIJIIJI();
    }

    public void updateMVFiltersInternal(int[] iArr) {
        InterfaceC1755380vfh interfaceC1755380vfh = this.mWrapperMV;
        if (interfaceC1755380vfh != null && interfaceC1755380vfh.LJJIFFI()) {
            int length = iArr.length;
            for (int i = 0; i < length; i++) {
                this.mWrapperMV.LJI();
            }
        }
    }

    private void setBitrateOptions(VEVideoEncodeSettings vEVideoEncodeSettings) {
        this.mVideoEditor.setCompileSoftwareEncodeOptions(vEVideoEncodeSettings.getSwCRF(), vEVideoEncodeSettings.getSwMaxRate(), vEVideoEncodeSettings.getSwPreset(), vEVideoEncodeSettings.getSwQP());
        this.mVideoEditor.setCompileHardwareEncodeOptions(vEVideoEncodeSettings.getBps());
        this.mVideoEditor.setCompileCommonEncodeOptions(vEVideoEncodeSettings.getBitrateMode().ordinal(), vEVideoEncodeSettings.getEncodeProfile());
    }

    public int appendComposerNodes(String[] strArr) {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        synchronized (c1755330vfc.LIZ) {
            C1765120vvP.LJIIIIZZ("VEEditor_VEFilterInvoker", "appendComposerNodes");
            int iAppendComposerNodes = c1755330vfc.LIZIZ.appendComposerNodes(strArr);
            if (iAppendComposerNodes != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("appendComposerNodes failed, ret = ");
                sb.append(iAppendComposerNodes);
                C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
                return iAppendComposerNodes;
            }
            return iAppendComposerNodes;
        }
    }

    public int deleteAICutOutClipParam(int i) {
        int iDeleteAICutOutClipParam;
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        synchronized (c1755330vfc.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("deleteAICutOutClipParam... ");
            sb.append(i);
            C1765120vvP.LJI("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
            iDeleteAICutOutClipParam = c1755330vfc.LIZIZ.deleteAICutOutClipParam(i);
        }
        return iDeleteAICutOutClipParam;
    }

    public int deleteAudioFilters(int[] iArr) {
        int iRemoveFilter;
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        synchronized (c1755330vfc.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("deleteAudioFilter...");
            sb.append(iArr[0]);
            C1765120vvP.LJIIIIZZ("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
            iRemoveFilter = c1755330vfc.LIZIZ.removeFilter(iArr);
        }
        return iRemoveFilter;
    }

    public int deleteFilterEffects(int[] iArr) {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        c1755330vfc.getClass();
        C1765120vvP.LJI("VEEditor_VEFilterInvoker", "deleteFilterEffects...");
        for (int i : iArr) {
            C0IPW tEMonitorFilterMgr = c1755330vfc.LIZ.getTEMonitorFilterMgr();
            synchronized (tEMonitorFilterMgr) {
                ((HashMap) tEMonitorFilterMgr.LIZ).remove(Integer.valueOf(i));
            }
        }
        return c1755330vfc.LIZIZ.removeFilter(iArr);
    }

    public int enableEffect(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableEffect... enable = ");
        sb.append(z);
        C1765120vvP.LJIIIIZZ("VEEditor", StringBuilderCache.release(sb));
        int iEnableEffect = this.mVideoEditor.enableEffect(z);
        if (iEnableEffect != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("enableEffect failed, ret = ");
            sb2.append(iEnableEffect);
            C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb2));
        }
        return iEnableEffect;
    }

    public int enableImageEditor(boolean z) {
        C1765120vvP.LJIIIIZZ("VEEditor", "enableImageEditor");
        int iEnableImageEditor = this.mVideoEditor.enableImageEditor(z);
        if (iEnableImageEditor != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enableImageEditor failed, ret = ");
            sb.append(iEnableImageEditor);
            C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb));
        }
        return iEnableImageEditor;
    }

    public synchronized void enableSimpleProcessor(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableSimpleProcessor: ");
        sb.append(String.valueOf(z));
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        this.mVideoEditor.enableSimpleProcessor(z);
    }

    public int expandTimeline(int i) {
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        c1755560vfz.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("expandTimeline: ");
        sb.append(i);
        C1765120vvP.LJIIIIZZ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb));
        return c1755560vfz.LIZIZ.expandTimeline(i);
    }

    public String[] getAllFileInfoCacheList(String[] strArr) {
        String[] strArr2;
        synchronized (this) {
            int length = strArr.length;
            this.miCacheHitCount = 0;
            this.miCacheMissCount = 0;
            strArr2 = new String[length];
            for (int i = 0; i < length; i++) {
                String fileInfoCache = getFileInfoCache(strArr[i]);
                if (fileInfoCache != null && !fileInfoCache.isEmpty()) {
                    strArr2[i] = fileInfoCache;
                } else {
                    strArr2[i] = "";
                }
            }
        }
        return strArr2;
    }

    public float getClipMattingProgress(int i) {
        float clipMattingProgress;
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        synchronized (c1755330vfc.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getClipMattingProgress... ");
            sb.append(i);
            C1765120vvP.LJI("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
            clipMattingProgress = c1755330vfc.LIZIZ.getClipMattingProgress(i);
        }
        return clipMattingProgress;
    }

    public int initMV(VEMVParams vEMVParams) {
        InterfaceC1755380vfh interfaceC1755380vfh = this.mWrapperMV;
        if (interfaceC1755380vfh == null) {
            C1765120vvP.LIZJ("VEEditor", "MV IS NOT SUPPORT !!!");
            return -900;
        }
        return interfaceC1755380vfh.LIZJ();
    }

    public boolean isEnableRemuxVideo(VEVideoEncodeSettings vEVideoEncodeSettings) {
        synchronized (this) {
            if (this.mInitSuccess) {
                if (this.mVideoEditor.getNativeHandler() == 0) {
                    return false;
                }
                this.mVideoEditor.genEditorStatus();
                VEPublishSettingManager.LIZIZ().LJ(vEVideoEncodeSettings, VERuntime.getInstance().getNativeContext());
                return VEPublishSettingManager.LIZIZ().LIZJ();
            }
            throw new VEException(-105, "Make sure the initialization is successful before calling!!!");
        }
    }

    public int mapTimeEffectDurationToOriginalDuration(int i) {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        synchronized (c1755330vfc.LIZ) {
            C1755350vfe c1755350vfe = c1755330vfc.LJIIIZ;
            int iLJFF = c1755350vfe.LJFF();
            if (iLJFF == 1) {
                VERepeatFilterParam vERepeatFilterParam = (VERepeatFilterParam) c1755350vfe.LIZ.LJFF;
                i -= vERepeatFilterParam.repeatDuration * (vERepeatFilterParam.repeatTime - 1);
            } else if (iLJFF == 2) {
                VESlowMotionFilterParam vESlowMotionFilterParam = (VESlowMotionFilterParam) c1755350vfe.LIZ.LJFF;
                int i2 = vESlowMotionFilterParam.slowMotionDuration;
                i -= ((int) (i2 / vESlowMotionFilterParam.slowMotionSpeed)) - i2;
            }
        }
        return i;
    }

    public int pause(boolean z) {
        int iPause;
        synchronized (this) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pause... refreshFrame:");
            sb.append(z);
            C1765120vvP.LJIIIIZZ("VEEditor", StringBuilderCache.release(sb));
            iPause = this.mVideoEditor.pause(0);
            if (z) {
                iPause = refreshCurrentFrame();
            }
        }
        return iPause;
    }

    public int pushImageToBuffer(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pushImageToBuffer: ");
        sb.append(str);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        if (str != null && !str.isEmpty()) {
            return this.mVideoEditor.pushImageToBuffer(str);
        }
        C1765120vvP.LIZJ("VEEditor", "pushImageToBuffer: filePath invalid!");
        return -100;
    }

    public int refreshCurrentFrameWithMode(int i) {
        int iRefreshCurrentFrame;
        synchronized (this) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refreshCurrentFrameWithMode...mode:");
            sb.append(i);
            C1765120vvP.LIZ("VEEditor", StringBuilderCache.release(sb));
            iRefreshCurrentFrame = this.mVideoEditor.refreshCurrentFrame(i);
        }
        return iRefreshCurrentFrame;
    }

    public void releaseEngineUnitResourceAsync(InterfaceC1756000vgh interfaceC1756000vgh) {
        synchronized (this) {
            if (this.mVideoEditor != null) {
                C1765120vvP.LJIIIIZZ("VEEditor", "onRelease Async... ");
                this.mVideoEditor.stop();
                this.mVideoEditor.releaseEngineAsync();
            }
        }
    }

    public int reloadComposerNodes(String[] strArr) {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        synchronized (c1755330vfc.LIZ) {
            C1765120vvP.LJIIIIZZ("VEEditor_VEFilterInvoker", "reloadComposerNodes");
            int iReloadComposerNodes = c1755330vfc.LIZIZ.reloadComposerNodes(strArr);
            if (iReloadComposerNodes != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reloadComposerNodes failed, ret = ");
                sb.append(iReloadComposerNodes);
                C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
                return iReloadComposerNodes;
            }
            return iReloadComposerNodes;
        }
    }

    public int removeComposerNodes(String[] strArr) {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        synchronized (c1755330vfc.LIZ) {
            C1765120vvP.LJIIIIZZ("VEEditor_VEFilterInvoker", "removeComposerNodes");
            int iRemoveComposerNodes = c1755330vfc.LIZIZ.removeComposerNodes(strArr);
            if (iRemoveComposerNodes != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("removeComposerNodes failed, ret = ");
                sb.append(iRemoveComposerNodes);
                C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
                return iRemoveComposerNodes;
            }
            return iRemoveComposerNodes;
        }
    }

    public int setAgeMakeupState(boolean z) {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        c1755330vfc.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAgeMakeupState:");
        sb.append(z);
        C1765120vvP.LJIIIIZZ("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
        int ageMakeupState = c1755330vfc.LIZIZ.setAgeMakeupState(z);
        if (ageMakeupState != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setAgeMakeupState failed, ret = ");
            sb2.append(ageMakeupState);
            C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb2));
        }
        return ageMakeupState;
    }

    public int setClientState(int i) {
        C1765120vvP.LJIIIIZZ("VEEditor", "setClientState");
        int clientState = this.mVideoEditor.setClientState(i);
        if (clientState != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setClientState failed, ret = ");
            sb.append(clientState);
            C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb));
        }
        return clientState;
    }

    public int setComposerNodes(String[] strArr) {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        synchronized (c1755330vfc.LIZ) {
            C1765120vvP.LJIIIIZZ("VEEditor_VEFilterInvoker", "setComposerNodes");
            int composerNodes = c1755330vfc.LIZIZ.setComposerNodes(strArr);
            if (composerNodes != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setComposerNodes failed, ret = ");
                sb.append(composerNodes);
                C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
                return composerNodes;
            }
            return composerNodes;
        }
    }

    public int setEffectHDRFilter(String str) {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        c1755330vfc.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEffectHDRFilter filterPath=");
        sb.append(str);
        C1765120vvP.LJI("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
        return c1755330vfc.LJIIJ(str, 1.0f);
    }

    public int setEffectMaxMemoryCache(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEffectMaxMemoryCache size:");
        sb.append(i);
        C1765120vvP.LJIIIIZZ("VEEditor", StringBuilderCache.release(sb));
        if (i < 0) {
            return -100;
        }
        int effectMaxMemoryCache = this.mVideoEditor.setEffectMaxMemoryCache(i);
        if (effectMaxMemoryCache != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setEffectMaxMemoryCache failed, ret = ");
            sb2.append(effectMaxMemoryCache);
            C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb2));
        }
        return effectMaxMemoryCache;
    }

    public int setMaleMakeupState(boolean z) {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        c1755330vfc.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMaleMakeupState:");
        sb.append(z);
        C1765120vvP.LJIIIIZZ("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
        int maleMakeupState = c1755330vfc.LIZIZ.setMaleMakeupState(z);
        if (maleMakeupState != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setMaleMakeupState failed, ret = ");
            sb2.append(maleMakeupState);
            C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb2));
        }
        return maleMakeupState;
    }

    public synchronized void setPageMode(int i) {
        this.mPageMode = i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPageMode: ");
        sb.append(i);
        C1765120vvP.LJIIIIZZ("VEEditor", StringBuilderCache.release(sb));
        this.mVideoEditor.setPageMode(i);
    }

    public int setPreviewScaleMode(int i) {
        C1765120vvP.LJIIIIZZ("VEEditor", "setPreviewScaleMode");
        int previewScaleMode = this.mVideoEditor.setPreviewScaleMode(i);
        if (previewScaleMode != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setPreviewScaleMode failed, ret = ");
            sb.append(previewScaleMode);
            C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb));
        }
        return previewScaleMode;
    }

    public void setPreviewSurfaceBitmap(Bitmap bitmap) {
        if (this.mIsDestroying.get()) {
            C1765120vvP.LJIIIIZZ("VEEditor", "no need to setPreviewSurfaceBitmap, is destroying, just return");
        } else {
            C1765120vvP.LJI("VEEditor", "setPreviewSurfaceBitmap...");
            this.mVideoEditor.setPreviewSurfaceBitmap(bitmap, true);
        }
    }

    public void setReDrawBmp(Bitmap bitmap) {
        C1765120vvP.LJI("VEEditor", "setReDrawBmp...");
        if (!this.mFirstTimeSurfaceCreate) {
            return;
        }
        Bitmap bitmap2 = this.mCurrentBmp;
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            this.mCurrentBmp.recycle();
        }
        this.mCurrentBmp = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap);
        this.mReDrawSurface = true;
        this.mReDrawSurfaceOnce = true;
    }

    public int updateMVResources(VEMVParams vEMVParams) {
        InterfaceC1755380vfh interfaceC1755380vfh = this.mWrapperMV;
        if (interfaceC1755380vfh == null) {
            C1765120vvP.LIZJ("VEEditor", "MV IS NOT SUPPORT !!!");
            return -900;
        }
        return interfaceC1755380vfh.LJIIJ();
    }

    public int updateMVResourcesRecreateEngine(VEMVParams vEMVParams) {
        InterfaceC1755380vfh interfaceC1755380vfh = this.mWrapperMV;
        if (interfaceC1755380vfh == null) {
            C1765120vvP.LIZJ("VEEditor", "MV IS NOT SUPPORT !!!");
            return -900;
        }
        return interfaceC1755380vfh.LJII();
    }

    private String addFileInfoCache(String str) {
        synchronized (this) {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            String strAddFileInfoCache = this.mVideoEditor.addFileInfoCache(str);
            if (strAddFileInfoCache != null && !strAddFileInfoCache.equals("")) {
                long jLastModified = new File(str).lastModified();
                if (jLastModified == 0) {
                    return "";
                }
                mFileInfoCacheMap.put(str, new Pair<>(Long.valueOf(jLastModified), strAddFileInfoCache));
                return strAddFileInfoCache;
            }
            return "";
        }
    }

    public int deleteExternalVideoTrack(int i) {
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        synchronized (c1755560vfz.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("deleteExternalVideoTrack... trackIndex:");
            sb.append(i);
            C1765120vvP.LJI("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb));
            if (i < 0) {
                return -100;
            }
            c1755560vfz.LIZIZ.stop();
            int iLIZIZ = c1755560vfz.LIZ.getTrackIndexManager().LIZIZ(2, i);
            c1755560vfz.LIZ.getTrackIndexManager().LIZJ(2, i);
            int iDeleteExternalVideoTrack = c1755560vfz.LIZIZ.deleteExternalVideoTrack(iLIZIZ);
            TEInterface tEInterface = c1755560vfz.LIZIZ;
            tEInterface.setTimeRange(0, tEInterface.getDuration(), 1);
            int iPrepareWithCallback = c1755560vfz.LIZ.prepareWithCallback(0);
            if (iPrepareWithCallback != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("deleteExternalVideoTrack Prepare Engine failed, ret = ");
                sb2.append(iPrepareWithCallback);
                C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb2));
                return iPrepareWithCallback;
            }
            return iDeleteExternalVideoTrack;
        }
    }

    public int deleteRepeatEffect(int i) {
        boolean z;
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        synchronized (c1755330vfc.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("deleteRepeatEffect... ");
            sb.append(i);
            C1765120vvP.LJIIIIZZ("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
            if (c1755330vfc.LIZIZ.getCurState() != -20000) {
                z = true;
                int iStop = c1755330vfc.LIZIZ.stop();
                if (iStop != 0 && iStop != -101) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("pauseSync failed, ret ");
                    sb2.append(iStop);
                    C1765120vvP.LJI("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb2));
                    return -1;
                }
            } else {
                z = false;
            }
            int iRemoveFilter = c1755330vfc.LIZIZ.removeFilter(new int[]{i});
            c1755330vfc.LIZ.getTEMonitorFilterMgr().getClass();
            if (z) {
                c1755330vfc.LIZIZ.createTimeline();
                c1755330vfc.LIZIZ.prepareEngine(0);
            }
            return iRemoveFilter;
        }
    }

    public int deleteSlowEffect(int i) {
        boolean z;
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        synchronized (c1755330vfc.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("deleteSlowEffect... ");
            sb.append(i);
            C1765120vvP.LJIIIIZZ("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
            if (c1755330vfc.LIZIZ.getCurState() != -20000) {
                z = true;
                int iStop = c1755330vfc.LIZIZ.stop();
                if (iStop != 0 && iStop != -101) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("pauseSync failed, ret ");
                    sb2.append(iStop);
                    C1765120vvP.LJIIIIZZ("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb2));
                    return -1;
                }
            } else {
                z = false;
            }
            int iRemoveFilter = c1755330vfc.LIZIZ.removeFilter(new int[]{i});
            if (z) {
                c1755330vfc.LIZIZ.createTimeline();
                c1755330vfc.LIZIZ.prepareEngine(0);
            }
            c1755330vfc.LIZ.getTEMonitorFilterMgr().getClass();
            return iRemoveFilter;
        }
    }

    public int mapOriginalPositionToTimeEffectPosition(int i) {
        C1755350vfe c1755350vfe = ((C1755330vfc) this.mWrapperFilter).LJIIIZ;
        int iLJFF = c1755350vfe.LJFF();
        if (iLJFF == 1) {
            VERepeatFilterParam vERepeatFilterParam = (VERepeatFilterParam) c1755350vfe.LIZ.LJFF;
            int i2 = vERepeatFilterParam.seqIn;
            int i3 = vERepeatFilterParam.repeatDuration;
            if (i >= i2 + i3) {
                return i + (i3 * (vERepeatFilterParam.repeatTime - 1));
            }
        }
        if (iLJFF != 2) {
            return i;
        }
        VESlowMotionFilterParam vESlowMotionFilterParam = (VESlowMotionFilterParam) c1755350vfe.LIZ.LJFF;
        int i4 = vESlowMotionFilterParam.seqIn;
        int i5 = vESlowMotionFilterParam.slowMotionDuration;
        int i6 = i4 + i5;
        if (i < i4) {
            return i;
        }
        if (i >= i4 && i < i6) {
            return ((int) ((i - i4) / vESlowMotionFilterParam.slowMotionSpeed)) + i4;
        }
        float f = i5;
        return i + ((int) ((f / vESlowMotionFilterParam.slowMotionSpeed) - f));
    }

    public int mapTimeEffectPositionToOriginalPosition(int i) {
        C1755350vfe c1755350vfe = ((C1755330vfc) this.mWrapperFilter).LJIIIZ;
        int iLJFF = c1755350vfe.LJFF();
        if (iLJFF == 1) {
            VERepeatFilterParam vERepeatFilterParam = (VERepeatFilterParam) c1755350vfe.LIZ.LJFF;
            int i2 = vERepeatFilterParam.seqIn;
            int i3 = vERepeatFilterParam.repeatDuration;
            int i4 = vERepeatFilterParam.repeatTime;
            int i5 = (i3 * i4) + i2;
            if (i >= i2) {
                if (i >= i2 && i < i5) {
                    return ((i - i2) % i3) + i2;
                }
                return i - (i3 * (i4 - 1));
            }
        }
        if (iLJFF != 2) {
            return i;
        }
        VESlowMotionFilterParam vESlowMotionFilterParam = (VESlowMotionFilterParam) c1755350vfe.LIZ.LJFF;
        int i6 = vESlowMotionFilterParam.seqIn;
        float f = vESlowMotionFilterParam.slowMotionDuration;
        float f2 = vESlowMotionFilterParam.slowMotionSpeed;
        float f3 = f / f2;
        int i7 = (int) (i6 + f3);
        if (i < i6) {
            return i;
        }
        if (i >= i6 && i < i7) {
            return ((int) ((i - i6) * f2)) + i6;
        }
        return i - ((int) (f3 - f));
    }

    public int setPreviewScaleMode(PREVIEW_SCALE_MODE preview_scale_mode) {
        C1765120vvP.LJIIIIZZ("VEEditor", "setPreviewScaleMode");
        int previewScaleMode = this.mVideoEditor.setPreviewScaleMode(preview_scale_mode.ordinal());
        if (previewScaleMode != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setPreviewScaleMode failed, ret = ");
            sb.append(previewScaleMode);
            C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb));
        }
        return previewScaleMode;
    }

    public synchronized int setSpeedRatioAndUpdate(float f) {
        if (this.mIsDestroying.get()) {
            C1765120vvP.LJIIIIZZ("VEEditor", "no need to setSpeedRatioAndUpdate, is destroying, just return");
            return 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSpeedRatioAndUpdate = ");
        sb.append(f);
        C1765120vvP.LJIIIIZZ("VEEditor", StringBuilderCache.release(sb));
        this.mVideoEditor.stop();
        if (f > 3.0f) {
            f = 3.0f;
        }
        this.mVideoEditor.setSpeedRatio(f);
        this.mVideoEditor.createTimeline();
        return this.mVideoEditor.prepareEngine(0);
    }

    public int updateSceneFileOrder(VETimelineParams vETimelineParams) {
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        synchronized (c1755560vfz.LIZ) {
            c1755560vfz.LIZIZ.stop();
            int iUpdateSceneFileOrder = c1755560vfz.LIZIZ.updateSceneFileOrder(vETimelineParams);
            if (iUpdateSceneFileOrder < 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateSceneFileOrder failed, ret = ");
                sb.append(iUpdateSceneFileOrder);
                C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb));
                return iUpdateSceneFileOrder;
            }
            c1755560vfz.LIZ.setMasterTrackIndex(0);
            c1755560vfz.LIZIZ.createTimeline();
            if (c1755560vfz.LIZ.getBusinessManager().LIZ == 1) {
                TEInterface tEInterface = c1755560vfz.LIZIZ;
                tEInterface.setTimeRange(0, tEInterface.getDuration(), 1);
            } else {
                c1755560vfz.LIZIZ.setTimeRange(0, iUpdateSceneFileOrder, 0);
            }
            int iPrepareWithCallback = c1755560vfz.LIZ.prepareWithCallback(0);
            if (iPrepareWithCallback != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Prepare Engine failed, ret = ");
                sb2.append(iPrepareWithCallback);
                C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb2));
                return iPrepareWithCallback;
            }
            return 0;
        }
    }

    public static int setOptConfig(int i) throws JSONException {
        boolean z;
        boolean z2;
        C1765120vvP.LJI("VEEditor", "setOptConfig... " + i);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("config", i);
            C1765520vw3.onEvent("vesdk_event_editor_opt_config", jSONObject, "performance");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VEEditor", "setOptConfig", "org/json/JSONException", ProfileManager.VERSION);
            C1765120vvP.LIZJ("VEEditor", "report optConfig json err " + e);
        }
        boolean z3 = false;
        if (VEConfigCenter.getInstance().getValue("crossplat_glbase_fbo", false).booleanValue()) {
            i |= 2097152;
        }
        if (VEConfigCenter.getInstance().getValue("use_byte264", false).booleanValue()) {
            i |= a.PARSE_IS_REMOVABLE_PREINSTALLED_APK;
        }
        if (VEConfigCenter.getInstance().getValue("color_space", false).booleanValue()) {
            i |= 536870912;
        }
        if (VEConfigCenter.getInstance().getValue("ve_enable_render_encode_resolution_align4", false).booleanValue() && Build.VERSION.SDK_INT >= 24) {
            C1765120vvP.LJI("VEEditor", "enableRenderEncodeAlign4: true");
            i |= ViewCompat.MEASURED_STATE_TOO_SMALL;
            TEAvcEncoder.setEncodeResolutionAlign(4);
        }
        boolean z4 = VERuntimeConfig.LIZ;
        if ((i & 8) == 8) {
            z = true;
        } else {
            z = false;
        }
        VERuntimeConfig.LIZ = z;
        if ((i & 8192) == 8192) {
            z2 = true;
        } else {
            z2 = false;
        }
        VERuntimeConfig.LIZJ = z2;
        if ((i & ViewCompat.MEASURED_STATE_TOO_SMALL) == 16777216) {
            z3 = true;
        }
        VERuntimeConfig.LIZLLL = z3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setConfig, sUseSingleGLThread = ");
        sb.append(VERuntimeConfig.LIZ);
        sb.append(", sSeekTimeCostOpt = ");
        sb.append(VERuntimeConfig.LIZJ);
        sb.append(", sOutResolutionBase4 = ");
        sb.append(VERuntimeConfig.LIZLLL);
        C1765120vvP.LJI("VERuntimeConfig", StringBuilderCache.release(sb));
        return TEInterface.setEnableOpt(i);
    }

    public int getRemuxErrorCode(VEVideoEncodeSettings vEVideoEncodeSettings) {
        synchronized (this) {
            if (this.mInitSuccess) {
                if (this.mVideoEditor.getNativeHandler() == 0) {
                    return -1;
                }
                if (-1 == vEVideoEncodeSettings.getEnableRemuxVideoRes()) {
                    VEConfigCenter.ValuePkt value = VEConfigCenter.getInstance().getValue("remux_video_res");
                    if (value != null && value.getValue() != null && (value.getValue() instanceof Integer)) {
                        int iIntValue = ((Integer) value.getValue()).intValue();
                        vEVideoEncodeSettings.setEnableRemuxVideoRes(iIntValue);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getRemuxErrorCode::remuxVideoRes = ");
                        sb.append(iIntValue);
                        C1765120vvP.LJI("VESDK", StringBuilderCache.release(sb));
                    } else {
                        C1765120vvP.LJI("VESDK", "getRemuxErrorCode::No remux video resolution config");
                    }
                }
                this.mVideoEditor.genEditorStatus();
                VEPublishSettingManager.LIZIZ().LJ(vEVideoEncodeSettings, VERuntime.getInstance().getNativeContext());
                VEVideoEncodeSettings vEVideoEncodeSettingsLJFF = VEPublishSettingManager.LIZIZ().LJFF();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("VideoEncodeSettings = ");
                sb2.append(vEVideoEncodeSettingsLJFF.toString());
                C1765120vvP.LJIIIIZZ("VEEditor", StringBuilderCache.release(sb2));
                int iLIZ = VEPublishSettingManager.LIZIZ().LIZ();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("before synthesis report remux error code = ");
                sb3.append(iLIZ);
                C1765120vvP.LJIIIIZZ("VEEditor", StringBuilderCache.release(sb3));
                return iLIZ;
            }
            throw new VEException(-105, "Make sure the initialization is successful before calling!!!");
        }
    }

    public void onSurfaceCreated(Surface surface) throws Surface.OutOfResourcesException, IllegalArgumentException {
        Rect rect;
        C1768290w0W.LIZ("VEEditor-onSurfaceCreated.");
        C1765120vvP.LJIIIIZZ("VEEditor", "surfaceCreated...");
        this.mFirstTimeSurfaceCreate = false;
        if (this.mReDrawSurface && this.mCurrentBmp != null) {
            Canvas canvasLockCanvas = surface.lockCanvas(null);
            int width = canvasLockCanvas.getWidth();
            int height = canvasLockCanvas.getHeight();
            int width2 = this.mCurrentBmp.getWidth();
            int height2 = this.mCurrentBmp.getHeight();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("width ");
            sb.append(width);
            sb.append(" height ");
            sb.append(height);
            sb.append(" image width ");
            sb.append(width2);
            sb.append(" image height ");
            sb.append(height2);
            C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
            float f = width;
            float f2 = height;
            float f3 = width2 / height2;
            if (f3 > f / f2) {
                int i = (height - ((int) (f / f3))) / 2;
                rect = new Rect(0, i, width, height - i);
            } else {
                int i2 = (width - ((int) (f2 * f3))) / 2;
                rect = new Rect(i2, 0, width - i2, height);
            }
            canvasLockCanvas.drawBitmap(this.mCurrentBmp, (Rect) null, rect, (Paint) null);
            surface.unlockCanvasAndPost(canvasLockCanvas);
            if (this.mReDrawSurfaceOnce) {
                Bitmap bitmap = this.mCurrentBmp;
                if (bitmap != null && !bitmap.isRecycled()) {
                    this.mCurrentBmp.recycle();
                    this.mCurrentBmp = null;
                }
                this.mReDrawSurfaceOnce = false;
            }
        }
        this.mVideoEditor.setPreviewSurface(surface);
        if (this.mSurfaceCreatedDoneListener != null) {
            this.mSurfaceCreatedDoneListener.LIZ(surface);
        }
        C1768290w0W.LIZIZ();
    }

    public int prepareWithCallback(int i) {
        if (!this.mAutoPrepare || !mSAutoPrepare) {
            return 0;
        }
        setVideoBackgroudColor(this.mVideoBackGroundColor);
        if (this.mUserCommonInfoCallback != null) {
            VEState state = VEState.ERROR;
            try {
                state = getState();
                int curPosition = getCurPosition();
                this.mVideoEditor.setEnableRemuxVideo(false);
                this.mVideoEditor.setUsrRotate(0);
                int iPrepareEngine = this.mVideoEditor.prepareEngine(i);
                if (iPrepareEngine != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("prepareEngine error: ");
                    sb.append(iPrepareEngine);
                    C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb));
                    this.mUserCommonInfoCallback.onCallback(4120, state.ordinal(), curPosition, null);
                    return iPrepareEngine;
                }
                int[] initResolution = this.mVideoEditor.getInitResolution();
                VESize vESize = this.mInitSize;
                vESize.width = initResolution[0];
                vESize.height = initResolution[1];
                if (this.mSurfaceWidth > 0 && this.mSurfaceHeight > 0) {
                    updateInitDisplaySize();
                }
                this.mUserCommonInfoCallback.onCallback(4120, state.ordinal(), curPosition, null);
                return 0;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ve.VEEditor", "prepareWithCallback", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("prepareWithCallback error: ");
                sb2.append(e);
                C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb2));
                this.mUserCommonInfoCallback.onCallback(4120, state.ordinal(), 0, null);
                return -1;
            }
        }
        this.mVideoEditor.setEnableRemuxVideo(false);
        this.mVideoEditor.setUsrRotate(0);
        return this.mVideoEditor.prepareEngine(i);
    }

    public int updateCanvasResolutionParam(VECanvasFilterParam vECanvasFilterParam) {
        int iUpdateCanvasResolution;
        if (this.mIsDestroying.get()) {
            C1765120vvP.LJIIIIZZ("VEEditor", "no need to play, is destroying, just return");
            return 0;
        }
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        synchronized (c1755560vfz.LIZ) {
            C1765120vvP.LJI("VEEditor_VESequenceInvoker", "updateCanvasResolutionParam " + vECanvasFilterParam.width + ", " + vECanvasFilterParam.height);
            iUpdateCanvasResolution = c1755560vfz.LIZIZ.updateCanvasResolution(vECanvasFilterParam.width, vECanvasFilterParam.height);
            int[] initResolution = c1755560vfz.LIZIZ.getInitResolution();
            c1755560vfz.LIZ.getFieldInitSize().width = initResolution[0];
            c1755560vfz.LIZ.getFieldInitSize().height = initResolution[1];
            if (c1755560vfz.LIZ.getSurfaceWidth() > 0 && c1755560vfz.LIZ.getSurfaceHeight() > 0) {
                c1755560vfz.LIZ.updateInitDisplaySize();
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("sourceType", vECanvasFilterParam.sourceType);
                jSONObject.put("color", vECanvasFilterParam.color);
                jSONObject.put("radius", vECanvasFilterParam.radius);
                jSONObject.put("imagePath", vECanvasFilterParam.imagePath);
                jSONObject.put("height", vECanvasFilterParam.height);
                jSONObject.put("width", vECanvasFilterParam.width);
                jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, iUpdateCanvasResolution);
                C1765520vw3.onEvent("vesdk_event_editor_canvas", jSONObject, "business");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ve.VESequenceInvoker", "updateCanvasResolutionParam", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return iUpdateCanvasResolution;
    }

    public VEEditor(String str) throws JSONException {
        this.mInitSize = new VESize(-1, -1);
        this.mCompileType = "mp4";
        HandlerC1755820vgP handlerC1755820vgP = new HandlerC1755820vgP(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(handlerC1755820vgP, "VEEditor_<init>_mMessageHandler");
        this.mMessageHandler = handlerC1755820vgP;
        this.mSeekListener = null;
        this.mCompileListener = null;
        this.mFirstFrameListener = null;
        this.mVideoOutputListener = null;
        this.mKeyFrameListener = null;
        this.mSurfaceCreatedDoneListener = null;
        this.mUserCommonInfoCallback = null;
        this.mUserCommonErrorCallback = null;
        this.mTrackIndexManager = new TETrackIndexManager();
        this.mBusinessManager = new C1755730vgG();
        this.mAutoPrepare = true;
        this.mUsageType = "unknown";
        this.mRecordData = null;
        this.mConcatVideoPath = "/concatShootVideo";
        this.mKeyFrameMap = new HashMap();
        this.mIsDestroying = new AtomicBoolean(false);
        this.mConcatVideoErrorForInvalidCodecs = -1;
        this.mTeCommonInfoCallback = new InterfaceC1755810vgO() { // from class: X.0vfk
            public AsyncContext _async_context;

            @Override // X.InterfaceC1755810vgO
            public final /* synthetic */ void LIZ(int i, int i2, float f, long j2) {
            }

            @Override // X.InterfaceC1755810vgO
            public final void onCallback(int i, int i2, float f, String str2) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZIZ(i, i2, f, str2);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZIZ(int i, int i2, float f, String str2) {
                RunnableC1755370vfg runnableC1755370vfg;
                RunnableC1755370vfg runnableC1755370vfg2;
                if (i != 4101) {
                    if (i != 4103) {
                        if (i != 4105) {
                            if (i != 4129) {
                                if (i != 4157) {
                                    if (i != 4371) {
                                        if (i != 4133) {
                                            if (i != 4134) {
                                                if (i != 4144) {
                                                    if (i != 4145) {
                                                        if (i != 4160) {
                                                            if (i != 4161) {
                                                                if (this.LIZ.mUserCommonInfoCallback != null) {
                                                                    StringBuilder sb = StringBuilderCache.get();
                                                                    sb.append("TECommonCallback type:");
                                                                    sb.append(i);
                                                                    C1765120vvP.LIZ("VEEditor", StringBuilderCache.release(sb));
                                                                    this.LIZ.mUserCommonInfoCallback.onCallback(i, i2, f, str2);
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            VEEditor vEEditor = this.LIZ;
                                                            if (!vEEditor.mBCompileHighQualityGif || (runnableC1755370vfg2 = vEEditor.mp4ToGIFConverter) == null) {
                                                                return;
                                                            }
                                                            runnableC1755370vfg2.f3734m = i2;
                                                            return;
                                                        }
                                                        VEEditor vEEditor2 = this.LIZ;
                                                        if (!vEEditor2.mBCompileHighQualityGif || (runnableC1755370vfg = vEEditor2.mp4ToGIFConverter) == null) {
                                                            return;
                                                        }
                                                        runnableC1755370vfg.l = i2;
                                                        return;
                                                    }
                                                    this.LIZ.getClass();
                                                    if (this.LIZ.mUserCommonInfoCallback == null) {
                                                        return;
                                                    }
                                                    StringBuilder sb2 = StringBuilderCache.get();
                                                    sb2.append("TECommonCallback type:");
                                                    sb2.append(i);
                                                    C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb2));
                                                    this.LIZ.mUserCommonInfoCallback.onCallback(i, i2, f, str2);
                                                    return;
                                                }
                                                this.LIZ.getClass();
                                                if (this.LIZ.mUserCommonInfoCallback == null) {
                                                    return;
                                                }
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("TECommonCallback type:");
                                                sb3.append(i);
                                                C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb3));
                                                this.LIZ.mUserCommonInfoCallback.onCallback(i, i2, f, str2);
                                                return;
                                            }
                                            this.LIZ.mPlayFps = f;
                                            return;
                                        }
                                        if (this.LIZ.mVideoOutputListener == null || this.LIZ.mMessageHandler == null) {
                                            return;
                                        }
                                        Message message = new Message();
                                        message.what = 4133;
                                        message.arg1 = i2;
                                        message.arg2 = (int) f;
                                        this.LIZ.mMessageHandler.sendMessage(message);
                                        return;
                                    }
                                    InterfaceC1755850vgS interfaceC1755850vgS = this.LIZ.mGetCompileFirstFrameCallback;
                                    if (interfaceC1755850vgS == null) {
                                        return;
                                    }
                                    ((C1755640vg7) interfaceC1755850vgS).LIZ.getClass();
                                    return;
                                }
                                this.LIZ.getClass();
                                return;
                            }
                            VEEditor vEEditor3 = this.LIZ;
                            if (vEEditor3.mlFirstFrameWithoutSurfaceTimeMS != 0) {
                                return;
                            }
                            vEEditor3.mlFirstFrameWithoutSurfaceTimeMS = System.currentTimeMillis();
                            C1765120vvP.LJI("VEEditor", "TECommonCallback TE_INFO_FIRST_FRAME_WITHOUT_SURFACE");
                            return;
                        }
                        if (this.LIZ.mCompileListener != null && this.LIZ.mMessageHandler != null) {
                            Message message2 = new Message();
                            message2.what = i;
                            message2.obj = Float.valueOf(f);
                            this.LIZ.mMessageHandler.sendMessage(message2);
                            return;
                        }
                        VECommonCallback vECommonCallback = this.LIZ.mUserCommonInfoCallback;
                        if (vECommonCallback == null) {
                            return;
                        }
                        vECommonCallback.onCallback(i, i2, f, str2);
                        return;
                    }
                    VEEditor vEEditor4 = this.LIZ;
                    if (vEEditor4.mBCompileHighQualityGif) {
                        vEEditor4.mp4ToGIFConverter.d = vEEditor4.mUserCommonInfoCallback;
                        ThreadMethodProxy.start(new TransmitThread(this.LIZ.mp4ToGIFConverter));
                        this.LIZ.mBCompileHighQualityGif = false;
                        return;
                    } else {
                        if (vEEditor4.mCompileListener != null && this.LIZ.mMessageHandler != null) {
                            C1765120vvP.LJIIIIZZ("VEEditor", "mCompileListener TE_INFO_COMPILE_DONE");
                            Message message3 = new Message();
                            message3.what = MessageConstant.MessageType.MESSAGE_DATA;
                            message3.arg1 = i2;
                            message3.obj = str2;
                            this.LIZ.mMessageHandler.sendMessage(message3);
                            return;
                        }
                        if (this.LIZ.mUserCommonInfoCallback == null) {
                            return;
                        }
                        C1765120vvP.LJIIIIZZ("VEEditor", "TECommonCallback TE_INFO_COMPILE_DONE");
                        this.LIZ.mUserCommonInfoCallback.onCallback(i, i2, f, str2);
                        return;
                    }
                }
                if (this.LIZ.mlLastSeekTimeMS > 0) {
                    System.currentTimeMillis();
                }
                if (this.LIZ.mSeekListener != null && this.LIZ.mMessageHandler != null) {
                    C1765120vvP.LJIIIIZZ("VEEditor", "mSeekListener TE_INFO_SEEK_DONE");
                    this.LIZ.mMessageHandler.sendEmptyMessage(MessageConstant.MessageType.MESSAGE_FIND_PHONE);
                } else {
                    if (this.LIZ.mUserCommonInfoCallback == null) {
                        return;
                    }
                    C1765120vvP.LJIIIIZZ("VEEditor", "TECommonCallback TE_INFO_SEEK_DONE");
                    this.LIZ.mUserCommonInfoCallback.onCallback(i, i2, f, str2);
                }
            }
        };
        this.mTeCommonErrorCallback = new C1755440vfn(this);
        this.mSurfaceWidth = 0;
        this.mSurfaceHeight = 0;
        this.mInitDisplayWidth = 0;
        this.mInitDisplayHeight = 0;
        this.mbSeparateAV = Boolean.FALSE;
        this.mMasterTrackIndex = 0;
        this.miFrameCount = 0;
        this.mlCurTimeMS = 0L;
        this.mlLastTimeMS = 0L;
        this.mlInitTimeMS = 0L;
        this.mlFirstSeekTimeMS = 0L;
        this.mlFirstPlayTimeMS = 0L;
        this.mlLastSeekTimeMS = 0L;
        this.mlFirstFrameWithoutSurfaceTimeMS = 0L;
        this.mFirstFrameDrawed = false;
        this.miCacheHitCount = 0;
        this.miCacheMissCount = 0;
        this.mInPoint = 0;
        this.mOutPoint = -1;
        this.mVideoGravity = VIDEO_GRAVITY.ALIGN_PARENT_BOTTOM;
        this.mVideoScaletype = VIDEO_SCALETYPE.CENTER;
        this.mInitSuccess = false;
        this.mReverseDone = false;
        this.mCancelReverse = false;
        this.mCanvasWrapFilterIndex = -1;
        this.mOutputFile = null;
        this.mlCompileStartTime = 0L;
        this.mBReversePlay = false;
        this.mBCompileHighQualityGif = false;
        this.mp4ToGIFConverter = null;
        this.mEncoderListener = null;
        this.mGetImageListener = null;
        this.mGetSeekFrameListener = null;
        this.mTEMonitorFilterMgr = new C0IPW();
        this.mReDrawSurface = false;
        this.mFirstTimeSurfaceCreate = true;
        this.mReDrawSurfaceOnce = false;
        this.mCurrentBmp = null;
        this.rotate = 0.0f;
        this.scaleW = 1.0f;
        this.scaleH = 1.0f;
        this.mPageMode = -1;
        this.mEditorMode = -1;
        this.mBackGroundColor = ViewCompat.MEASURED_STATE_MASK;
        this.mVideoBackGroundColor = ViewCompat.MEASURED_STATE_MASK;
        this.model_sequence_time = 0L;
        this.editor_time = 0L;
        this.mPlayFps = 0.0f;
        this.mTextureListener = new TextureView.SurfaceTextureListener() { // from class: X.0vfr
            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                this.a.onSurfaceDestroyed();
                Surface surface = this.a.mSurface;
                if (surface != null) {
                    surface.release();
                    return true;
                }
                return true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
                VEEditor vEEditor = this.a;
                vEEditor.mSurfaceWidth = i;
                vEEditor.mSurfaceHeight = i2;
                vEEditor.updateInitDisplaySize();
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) throws Surface.OutOfResourcesException, IllegalArgumentException {
                VEEditor vEEditor = this.a;
                if (vEEditor.mSurfaceTexture == surfaceTexture) {
                    vEEditor.onSurfaceCreated(vEEditor.mSurface);
                } else {
                    vEEditor.mSurface = new Surface(surfaceTexture);
                    VEEditor vEEditor2 = this.a;
                    vEEditor2.onSurfaceCreated(vEEditor2.mSurface);
                }
                this.a.mSurfaceTexture = surfaceTexture;
            }
        };
        this.mSurfaceCallback = new SurfaceHolder.Callback2() { // from class: X.0vfj
            public AsyncContext _async_context;

            @Override // android.view.SurfaceHolder.Callback2
            public final void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
                C1765120vvP.LIZ("VEEditor", "surfaceRedrawNeeded...");
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceCreated(SurfaceHolder surfaceHolder) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    this.a.onSurfaceCreated(surfaceHolder.getSurface());
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                if (this.a.mIsDestroying.get()) {
                    C1765120vvP.LJIIIIZZ("VEEditor", "surfaceDestroyed, is destroying, just return");
                } else {
                    this.a.onSurfaceDestroyed();
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
                C1765120vvP.LIZ("VEEditor", String.format(Locale.US, "surfaceChanged: pixel format [%d], size [%d, %d]", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)));
                this.a.onSurfaceChanged(i2, i3);
            }
        };
        this.mOpenGLCallback = new InterfaceC1755570vg0() { // from class: X.0vff
            @Override // X.InterfaceC1755570vg0
            public final void LIZLLL(int i) {
            }

            @Override // X.InterfaceC1755570vg0
            public final void LJ(double d) {
            }

            @Override // X.InterfaceC1755570vg0
            public final void LIZ(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onOpenGLDestroy: ret = ");
                sb.append(i);
                C1765120vvP.LIZ("VEEditor", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1755570vg0
            public final void LIZJ(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onOpenGLCreate: ret = ");
                sb.append(i);
                C1765120vvP.LIZ("VEEditor", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1755570vg0
            public final void LIZIZ(double d, int i) throws JSONException {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onOpenGLDrawing: tex = ");
                sb.append(i);
                sb.append(" timeStamp = ");
                sb.append(d);
                C1765120vvP.LJII("VEEditor", StringBuilderCache.release(sb));
                VEEditor vEEditor = this.LIZ;
                if (!vEEditor.mFirstFrameDrawed) {
                    vEEditor.mFirstFrameDrawed = true;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    VEEditor vEEditor2 = this.LIZ;
                    long j2 = vEEditor2.mlFirstFrameWithoutSurfaceTimeMS;
                    if (j2 <= 0) {
                        j2 = jCurrentTimeMillis;
                    }
                    long j22 = vEEditor2.mlFirstPlayTimeMS;
                    if (j22 <= 0) {
                        j22 = vEEditor2.mlFirstSeekTimeMS;
                    }
                    if (j22 == 0 || j22 < vEEditor2.mlInitTimeMS) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onOpenGLDrawAfter time report error, mlFirstPlayTimeMS = ");
                        sb2.append(this.LIZ.mlFirstPlayTimeMS);
                        sb2.append(", mlFirstSeekTimeMS = ");
                        sb2.append(this.LIZ.mlFirstSeekTimeMS);
                        sb2.append(", mlInitTimeMS = ");
                        sb2.append(this.LIZ.mlInitTimeMS);
                        C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb2));
                        j22 = this.LIZ.mlInitTimeMS;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("time_init", j22 - this.LIZ.mlInitTimeMS);
                        jSONObject.put("time_seek", j2 - j22);
                        jSONObject.put("time_waiting_surface", jCurrentTimeMillis - j2);
                        jSONObject.put("time_total", jCurrentTimeMillis - this.LIZ.mlInitTimeMS);
                        jSONObject.put("usage_type", this.LIZ.mUsageType);
                        C1765520vw3.onEvent("vesdk_event_editor_first_frame_draw", jSONObject, "performance");
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("first frame draw cost:");
                        sb3.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb3));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ve.VEEditor$5", "onOpenGLDrawAfter", "org/json/JSONException", ProfileManager.VERSION);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("report first frame json err ");
                        sb4.append(e);
                        C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb4));
                    }
                    C1763970vtY.LJFF(1, jCurrentTimeMillis - this.LIZ.mlInitTimeMS, "te_edit_first_frame_time");
                    if (this.LIZ.mFirstFrameListener != null) {
                        this.LIZ.mFirstFrameListener.LJIILLIIL();
                    }
                }
                VEEditor vEEditor3 = this.LIZ;
                int i2 = vEEditor3.miFrameCount + 1;
                vEEditor3.miFrameCount = i2;
                if (i2 == 30) {
                    vEEditor3.mlCurTimeMS = System.currentTimeMillis();
                    VEEditor vEEditor4 = this.LIZ;
                    if (vEEditor4.mlLastTimeMS != vEEditor4.mlCurTimeMS) {
                        float f = 30000.0f / (r1 - r3);
                        if (VERuntimeConfig.LIZIZ) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("Render FPS = ");
                            sb5.append(f);
                            C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb5));
                        }
                        VEEditor vEEditor5 = this.LIZ;
                        vEEditor5.mlLastTimeMS = vEEditor5.mlCurTimeMS;
                        vEEditor5.miFrameCount = 0;
                    }
                }
            }
        };
        this.mEncoderDataCallback = new C1755630vg6(this);
        this.mGetImageCallback = new InterfaceC1755590vg2() { // from class: X.0vfp
            @Override // X.InterfaceC1755590vg2
            public final int LIZ(byte[] bArr, int i, int i2, int i3, float f) {
                VEEditor vEEditor = this.LIZ;
                InterfaceC730850Seu interfaceC730850Seu = vEEditor.mGetImageListener;
                if (interfaceC730850Seu == null) {
                    return -100;
                }
                if (bArr == null && vEEditor.mMessageHandler != null) {
                    Message message = new Message();
                    message.what = 4117;
                    this.LIZ.mMessageHandler.sendMessage(message);
                    return 0;
                }
                return interfaceC730850Seu.LIZ(bArr, i, i2, i3, f);
            }
        };
        this.mGetSeekFrameCallback = new InterfaceC1755590vg2() { // from class: X.0vfy
            @Override // X.InterfaceC1755590vg2
            public final int LIZ(byte[] bArr, int i, int i2, int i3, float f) {
                InterfaceC730850Seu interfaceC730850Seu = this.LIZ.mGetSeekFrameListener;
                if (interfaceC730850Seu == null) {
                    return -100;
                }
                if (bArr == null) {
                    return -1;
                }
                return interfaceC730850Seu.LIZ(bArr, i, i2, i3, f);
            }
        };
        this.mGetCompileFirstFrameCallback = new C1755640vg7(this);
        this.mMattingCallback = new C1755610vg4(this);
        this.mkeyFrameCallback = new C1755620vg5(this);
        C1768290w0W.LIZ("VEEditor-offscreen");
        if (!TextUtils.isEmpty(str)) {
            C1765120vvP.LJI("VEEditor", "VEEditor offscreen");
            this.mVideoEditor = TEInterface.createEngine();
            this.mResManager = new VEEditorResManager(str);
            this.mVideoEditor.setOpenGLListeners(this.mOpenGLCallback);
            this.mVideoEditor.setInfoListener(this.mTeCommonInfoCallback);
            this.mVideoEditor.setErrorListener(this.mTeCommonErrorCallback);
            C1763960vtX.LIZJ("iesve_veeditor_offscreen", 1, null);
            enableEffectAmazing(false);
            createWrapperInvokers();
            C1768290w0W.LIZIZ();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("workspace is: ");
        sb.append(str);
        throw new VEException(-100, StringBuilderCache.release(sb));
    }

    private boolean concatShootVideo(VEVideoEncodeSettings vEVideoEncodeSettings) throws IOException {
        VEEditorResManager vEEditorResManager;
        String str;
        if (this.mRecordData != null && (vEEditorResManager = this.mResManager) != null) {
            String workspace = vEEditorResManager.getWorkspace();
            if (workspace.isEmpty()) {
                C1765120vvP.LIZJ("VEEditor", "workSpace is empty ");
                return false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(workspace);
            sb.append("/concatShootVideo");
            sb.append(System.currentTimeMillis());
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("concatVideoPath = ");
            sb2.append(strRelease);
            C1765120vvP.LIZ("VEEditor", StringBuilderCache.release(sb2));
            List<VERecordData.VERecordSegmentData> segmentData = this.mRecordData.getSegmentData();
            if (segmentData != null && segmentData.size() > 1) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("listRecordSegmentData size() = ");
                sb3.append(segmentData.size());
                C1765120vvP.LIZ("VEEditor", StringBuilderCache.release(sb3));
                int size = segmentData.size();
                String[] strArr = new String[size];
                long[] jArr = new long[segmentData.size()];
                for (int i = 0; i < segmentData.size(); i++) {
                    VERecordData.VERecordSegmentData vERecordSegmentData = segmentData.get(i);
                    strArr[i] = vERecordSegmentData.mVideo;
                    jArr[i] = vERecordSegmentData.mVideoLength;
                }
                if (isEnableRemuxVideo(vEVideoEncodeSettings) && vEVideoEncodeSettings.isEnableRemuxVideoForShoot() && this.mRecordData.isSegmentOriginLenth()) {
                    int i2 = 0;
                    String str2 = null;
                    while (i2 < size) {
                        String str3 = strArr[i2];
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        try {
                            mediaExtractor.setDataSource(str3);
                            str = null;
                            for (int i3 = 0; i3 < mediaExtractor.getTrackCount(); i3++) {
                                try {
                                    String string = mediaExtractor.getTrackFormat(i3).getString("mime");
                                    if (string != null && string.startsWith("video/")) {
                                        str = string;
                                    }
                                } catch (Exception e) {
                                    e = e;
                                    CatcherTrace.reportThrowable(e, "c.s.a.ve.VEConcatHelper", "gvimimty", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    i2 = str2 != null ? i2 + 1 : i2 + 1;
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("isCodecsValid false mime= ");
                                    sb4.append(str);
                                    sb4.append(" lastMime ");
                                    sb4.append(str2);
                                    C1765120vvP.LIZJ("VEConcatHelper", StringBuilderCache.release(sb4));
                                    C1765120vvP.LIZJ("VEEditor", "isCodecsValid false ");
                                    this.mConcatVideoErrorForInvalidCodecs = 1025;
                                    return false;
                                }
                            }
                            mediaExtractor.release();
                        } catch (Exception e2) {
                            e = e2;
                            str = null;
                        }
                        if ((str2 != null && (str2 = str) == null) || !str2.equals(str)) {
                            StringBuilder sb42 = StringBuilderCache.get();
                            sb42.append("isCodecsValid false mime= ");
                            sb42.append(str);
                            sb42.append(" lastMime ");
                            sb42.append(str2);
                            C1765120vvP.LIZJ("VEConcatHelper", StringBuilderCache.release(sb42));
                            C1765120vvP.LIZJ("VEEditor", "isCodecsValid false ");
                            this.mConcatVideoErrorForInvalidCodecs = 1025;
                            return false;
                        }
                    }
                    C1765120vvP.LJI("VEConcatHelper", "isCodecsValid");
                    boolean z_concatShootVideo = _concatShootVideo(strRelease, strArr, jArr);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("_concatShootVideo ret = ");
                    sb5.append(z_concatShootVideo);
                    C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb5));
                    if (z_concatShootVideo && VEFileUtils.exists(strRelease)) {
                        this.mVideoEditor.stop();
                        if (this.mVideoEditor.updateTrackClips(0, 0, new String[]{strRelease}) != 0) {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("updateTrackClips failed, ret = ");
                            sb6.append(z_concatShootVideo);
                            C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb6));
                            return false;
                        }
                        this.mVideoEditor.createTimeline();
                        return true;
                    }
                }
            }
            return false;
        }
        C1765120vvP.LIZJ("VEEditor", "concatShootVideo mRecordData or mResManager is empty ");
        return false;
    }

    private String getFileInfoCache(String str) {
        synchronized (this) {
            if (TextUtils.isEmpty(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("file info cache miss: ");
                sb.append(str);
                C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
                this.miCacheMissCount++;
                return "";
            }
            Pair<Long, String> pair = mFileInfoCacheMap.get(str);
            if (pair == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("file info cache miss: ");
                sb2.append(str);
                C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb2));
                this.miCacheMissCount++;
                String strAddFileInfoCache = addFileInfoCache(str);
                if (strAddFileInfoCache.equals("")) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("add file info cache for ");
                    sb3.append(str);
                    sb3.append(" failed");
                    C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb3));
                    return "";
                }
                return strAddFileInfoCache;
            }
            long jLastModified = new File(str).lastModified();
            if (jLastModified == 0) {
                mFileInfoCacheMap.remove(str);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("file info cache miss: ");
                sb4.append(str);
                C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb4));
                this.miCacheMissCount++;
                return "";
            }
            if (jLastModified > ((Long) pair.first).longValue()) {
                mFileInfoCacheMap.remove(str);
                String strAddFileInfoCache2 = addFileInfoCache(str);
                if (strAddFileInfoCache2.equals("")) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("file info cache miss: ");
                    sb5.append(str);
                    C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb5));
                    return "";
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("update file info cache for ");
                sb6.append(str);
                C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb6));
                this.miCacheMissCount++;
                return strAddFileInfoCache2;
            }
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("file info cache hit: ");
            sb7.append(str);
            C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb7));
            this.miCacheHitCount++;
            return (String) pair.second;
        }
    }

    public int enableReversePlay(boolean z) {
        String[] strArr;
        boolean z2;
        boolean z3;
        synchronized (this) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enableReversePlay:");
            sb.append(z);
            C1765120vvP.LJIIIIZZ("VEEditor", StringBuilderCache.release(sb));
            VEEditorResManager vEEditorResManager = this.mResManager;
            if (!vEEditorResManager.mReverseDone) {
                C1765120vvP.LIZJ("VEEditor", "enableReversePlay error: reverse video is not ready!");
                return -100;
            }
            String[] strArr2 = vEEditorResManager.mReverseVideoPath;
            if (strArr2 != null && strArr2.length > 0) {
                cancelCompileProbe();
                long durationUs = this.mVideoEditor.getDurationUs();
                this.mVideoEditor.stop();
                if (z) {
                    strArr = this.mResManager.mReverseVideoPath;
                } else {
                    strArr = this.mResManager.mVideoPaths;
                }
                int iUpdateTrackClips = this.mVideoEditor.updateTrackClips(0, 0, strArr);
                if (iUpdateTrackClips != 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("updateTrackClips failed, ret = ");
                    sb2.append(iUpdateTrackClips);
                    C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb2));
                    return iUpdateTrackClips;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("enableReversePlay: mReverseAudioPaths == null: ");
                if (this.mResManager.mReverseAudioPaths == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sb3.append(z2);
                C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("enableReversePlay: mOriginalSoundTrackType = ");
                sb4.append(this.mResManager.mOriginalSoundTrackType);
                C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb4));
                VEEditorResManager vEEditorResManager2 = this.mResManager;
                String[] strArr3 = vEEditorResManager2.mReverseAudioPaths;
                if (strArr3 != null && vEEditorResManager2.mOriginalSoundTrackType != 1) {
                    TEInterface tEInterface = this.mVideoEditor;
                    int iAddAudioTrack = tEInterface.addAudioTrack(strArr3[0], 0, tEInterface.getDuration(), 0, this.mVideoEditor.getDuration(), false);
                    this.mResManager.mOriginalSoundTrackIndex = this.mTrackIndexManager.LIZ(1, iAddAudioTrack);
                    VEEditorResManager vEEditorResManager3 = this.mResManager;
                    vEEditorResManager3.mOriginalSoundTrackType = 1;
                    vEEditorResManager3.mReverseAudioDone = true;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("enableReversePlay: add org audio track index = ");
                    sb5.append(this.mResManager.mOriginalSoundTrackIndex);
                    sb5.append(" mOriginalSoundTrackType = ");
                    sb5.append(this.mResManager.mOriginalSoundTrackType);
                    C1765120vvP.LJIIIIZZ("VEEditor", StringBuilderCache.release(sb5));
                }
                TEInterface tEInterface2 = this.mVideoEditor;
                if (z != this.mBReversePlay) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                tEInterface2.updateTrackFilterDuration(0, 0, z3, durationUs);
                this.mVideoEditor.createTimeline();
                int iPrepareEngine = this.mVideoEditor.prepareEngine(0);
                if (iPrepareEngine != 0) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("enableReversePlay() prepareEngine failed: result: ");
                    sb6.append(iPrepareEngine);
                    C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb6));
                    return iPrepareEngine;
                }
                ((C1755330vfc) this.mWrapperFilter).LJII = -1;
                seek(0, SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek);
                this.mBReversePlay = z;
                if (z) {
                    C1755910vgY c1755910vgY = new C1755910vgY();
                    c1755910vgY.LIZJ("iesve_veeditor_time_effect_id", "reverse");
                    C1763960vtX.LIZJ("iesve_veeditor_time_effect", 1, c1755910vgY);
                    this.mTEMonitorFilterMgr.getClass();
                }
                return 0;
            }
            C1765120vvP.LIZJ("VEEditor", "enableReversePlay error: reverse video path is invalid!");
            return -105;
        }
    }

    public int updateSceneTime(VETimelineParams vETimelineParams) {
        int i;
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        c1755560vfz.getClass();
        C1765120vvP.LJIIIIZZ("VEEditor_VESequenceInvoker", "updateSceneTime... " + vETimelineParams.toString());
        synchronized (c1755560vfz.LIZ) {
            c1755560vfz.LIZIZ.stop();
            int iUpdateSenceTime = c1755560vfz.LIZIZ.updateSenceTime(vETimelineParams);
            try {
                JSONObject jSONObject = new JSONObject();
                if (iUpdateSenceTime >= 0) {
                    i = 0;
                } else {
                    i = iUpdateSenceTime;
                }
                jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, String.valueOf(i));
                jSONObject.put("sceneTime", vETimelineParams.toString());
                C1765520vw3.onEvent("vesdk_event_editor_update_scene_time", jSONObject, "business");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ve.VESequenceInvoker", "updateSceneTime", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (iUpdateSenceTime < 0) {
                C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", "updateSceneTime failed, ret = " + iUpdateSenceTime);
                return iUpdateSenceTime;
            }
            c1755560vfz.LIZ.setMasterTrackIndex(0);
            c1755560vfz.LIZ.updateFilters();
            c1755560vfz.LIZIZ.setTimeRange(0, iUpdateSenceTime, 0);
            int iPrepareEngine = c1755560vfz.LIZIZ.prepareEngine(0);
            if (iPrepareEngine != 0) {
                C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", "Prepare Engine failed, ret = " + iPrepareEngine);
                return iPrepareEngine;
            }
            return 0;
        }
    }

    public int deleteTimeEffect(int i) {
        boolean z;
        int i2;
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        synchronized (c1755330vfc.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TimeEffect deleteTimeEffect...  filterIndexes: ");
            sb.append(i);
            sb.append(" audioFilterIndex:");
            sb.append(c1755330vfc.LJIIIZ.LIZ.LJ);
            C1765120vvP.LIZJ("VETimeEffectManager", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("deleteTimeEffect before getDuration =");
            sb2.append(c1755330vfc.LIZIZ.getDuration());
            C1765120vvP.LIZJ("VETimeEffectManager", StringBuilderCache.release(sb2));
            if (i < 0) {
                return -1;
            }
            if (c1755330vfc.LIZIZ.getCurState() != -20000) {
                z = true;
                int iStop = c1755330vfc.LIZIZ.stop();
                if (iStop != 0 && iStop != -101) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("pauseSync failed, ret ");
                    sb3.append(iStop);
                    C1765120vvP.LJI("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb3));
                    return -1;
                }
            } else {
                z = false;
            }
            int iRemoveFilter = c1755330vfc.LIZIZ.removeFilter(new int[]{i});
            if (c1755330vfc.LIZ.getResManager().mOriginalSoundTrackType == 1 && (i2 = c1755330vfc.LJIIIZ.LIZ.LJ) >= 0) {
                iRemoveFilter = c1755330vfc.LIZIZ.removeFilter(new int[]{i2});
            }
            c1755330vfc.LIZ.getResManager().mTimeMode = TIME_MODE.EDITOR_NORMAl_MODE.ordinal();
            if (c1755330vfc.LJIIIZ.LJFF() == 0) {
                c1755330vfc.LJIIIZ.LJI();
            } else {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                c1755330vfc.LJIIIZ.LIZLLL(arrayList, arrayList2, arrayList3, arrayList4);
                C1765120vvP.LIZJ("VETimeEffectManager", "deleteTimeEffect deleteVideoClip begin");
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    VEClipParam vEClipParam = (VEClipParam) it.next();
                    int iDeleteClip = c1755330vfc.LIZIZ.deleteClip(0, c1755330vfc.LIZ.getMasterTrackIndex(), vEClipParam.clipIndex);
                    if (iDeleteClip < 0) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("deleteTimeEffect deleteVideoClip failed, ret = ");
                        sb4.append(iDeleteClip);
                        C1765120vvP.LIZJ("VETimeEffectManager", StringBuilderCache.release(sb4));
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("deleteTimeEffect deleteVideoClip =");
                    sb5.append(vEClipParam.toString());
                    C1765120vvP.LIZ("VETimeEffectManager", StringBuilderCache.release(sb5));
                }
                C1765120vvP.LIZJ("VETimeEffectManager", "deleteTimeEffect deleteVideoClip end");
                C1765120vvP.LIZJ("VETimeEffectManager", "deleteTimeEffect updateVideoClip begin");
                VEClipTimelineParam[] vEClipTimelineParamArr = new VEClipTimelineParam[arrayList2.size()];
                int[] iArr = new int[arrayList2.size()];
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    VEClipTimelineParam vEClipTimelineParam = new VEClipTimelineParam();
                    vEClipTimelineParamArr[i3] = vEClipTimelineParam;
                    vEClipTimelineParam.trimIn = ((VEClipParam) arrayList2.get(i3)).trimIn;
                    vEClipTimelineParamArr[i3].trimOut = ((VEClipParam) arrayList2.get(i3)).trimOut;
                    vEClipTimelineParamArr[i3].speed = ((VEClipParam) arrayList2.get(i3)).speed;
                    iArr[i3] = ((VEClipParam) arrayList2.get(i3)).clipIndex;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("deleteTimeEffect updateVideoClip =");
                    sb6.append(((VEClipParam) arrayList2.get(i3)).toString());
                    C1765120vvP.LIZJ("VETimeEffectManager", StringBuilderCache.release(sb6));
                }
                int iUpdateClipsTimelineParam = c1755330vfc.LIZIZ.updateClipsTimelineParam(0, c1755330vfc.LIZ.getMasterTrackIndex(), iArr, vEClipTimelineParamArr);
                if (iUpdateClipsTimelineParam < 0) {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("deleteTimeEffect updateClipsTimelineParam failed, ret = ");
                    sb7.append(iUpdateClipsTimelineParam);
                    C1765120vvP.LIZJ("VETimeEffectManager", StringBuilderCache.release(sb7));
                }
                C1765120vvP.LIZJ("VETimeEffectManager", "deleteTimeEffect updateVideoClip end");
                if (c1755330vfc.LIZ.getResManager().mOriginalSoundTrackType == 1 && (arrayList3.size() > 0 || arrayList4.size() > 0)) {
                    C1765120vvP.LIZJ("VETimeEffectManager", "deleteTimeEffect deleteAuidoClip begin");
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        VEClipParam vEClipParam2 = (VEClipParam) it2.next();
                        int iDeleteClip2 = c1755330vfc.LIZIZ.deleteClip(1, c1755330vfc.LIZ.getResManager().mOriginalSoundTrackIndex, vEClipParam2.clipIndex);
                        if (iDeleteClip2 < 0) {
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append("deleteTimeEffect deleteAuidoClip failed, ret = ");
                            sb8.append(iDeleteClip2);
                            C1765120vvP.LIZJ("VETimeEffectManager", StringBuilderCache.release(sb8));
                        }
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append("deleteTimeEffect deleteAuidoClip =");
                        sb9.append(vEClipParam2.toString());
                        C1765120vvP.LIZ("VETimeEffectManager", StringBuilderCache.release(sb9));
                    }
                    C1765120vvP.LIZJ("VETimeEffectManager", "deleteTimeEffect deleteAuidoClip end");
                    C1765120vvP.LIZJ("VETimeEffectManager", "deleteTimeEffect updateAudioClip begin");
                    VEClipTimelineParam[] vEClipTimelineParamArr2 = new VEClipTimelineParam[arrayList4.size()];
                    arrayList4.size();
                    for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                        VEClipTimelineParam vEClipTimelineParam2 = new VEClipTimelineParam();
                        vEClipTimelineParamArr2[i4] = vEClipTimelineParam2;
                        vEClipTimelineParam2.trimIn = ((VEClipParam) arrayList4.get(i4)).trimIn;
                        vEClipTimelineParamArr2[i4].trimOut = ((VEClipParam) arrayList4.get(i4)).trimOut;
                        vEClipTimelineParamArr2[i4].speed = ((VEClipParam) arrayList4.get(i4)).speed;
                        StringBuilder sb10 = StringBuilderCache.get();
                        sb10.append("deleteTimeEffect updateAudioClip =");
                        sb10.append(((VEClipParam) arrayList4.get(i4)).toString());
                        C1765120vvP.LIZJ("VETimeEffectManager", StringBuilderCache.release(sb10));
                    }
                    int iUpdateClipsTimelineParam2 = c1755330vfc.LIZIZ.updateClipsTimelineParam(1, c1755330vfc.LIZ.getResManager().mOriginalSoundTrackIndex, iArr, vEClipTimelineParamArr2);
                    if (iUpdateClipsTimelineParam2 < 0) {
                        StringBuilder sb11 = StringBuilderCache.get();
                        sb11.append("deleteTimeEffect updateClipsTimelineParam failed, ret = ");
                        sb11.append(iUpdateClipsTimelineParam2);
                        C1765120vvP.LIZJ("VETimeEffectManager", StringBuilderCache.release(sb11));
                    }
                    C1765120vvP.LIZJ("VETimeEffectManager", "deleteTimeEffect updateAudioClip end");
                }
                StringBuilder sb12 = StringBuilderCache.get();
                sb12.append("deleteTimeEffect after getDuration =");
                sb12.append(c1755330vfc.LIZIZ.getDuration());
                C1765120vvP.LIZJ("VETimeEffectManager", StringBuilderCache.release(sb12));
            }
            TEInterface tEInterface = c1755330vfc.LIZIZ;
            tEInterface.setTimeRange(0, tEInterface.getDuration(), 1);
            c1755330vfc.LIZ.getTEMonitorFilterMgr().getClass();
            if (z) {
                c1755330vfc.LIZIZ.createTimeline();
                c1755330vfc.LIZIZ.prepareEngine(0);
            }
            return iRemoveFilter;
        }
    }

    public static void setSmartCodecPath(List<String> list, float f) {
        TEAvcEncoder.setSmartCodecPath(list, f);
    }

    public VEEditor(String str, TextureView textureView) {
        this(str, textureView, (VEUserConfig) null);
    }

    public int init(VERecordData vERecordData, boolean z) {
        return init(vERecordData, z, true);
    }

    public int initWithAlgorithm(String[] strArr, VIDEO_RATIO video_ratio) {
        return this.mWrapperBingo.LJII();
    }

    public int moveVideoClipWithAlgorithm(int i, int i2) {
        return this.mWrapperBingo.LJIJ();
    }

    public int processRotationEvent(float f, float f2) {
        return this.mVideoEditor.processRotationEvent(f, f2);
    }

    public int processScaleEvent(float f, float f2) {
        return this.mVideoEditor.processScaleEvent(f, f2);
    }

    public int setAIRotation(int i, ROTATE_DEGREE rotate_degree) {
        return this.mWrapperBingo.LJ();
    }

    public int setDeviceRotation(float[] fArr, double d) {
        return this.mVideoEditor.setDeviceRotation(fArr, d);
    }

    public boolean suspendGestureRecognizer(VEGestureEvent vEGestureEvent, boolean z) {
        return this.mVideoEditor.suspendGestureRecognizer(vEGestureEvent, z);
    }

    public int switchResourceLoadMode(boolean z, int i) {
        return this.mVideoEditor.switchResourceLoadMode(z, i);
    }

    public int enableFilterEffect(int i, String str) {
        return ((C1755330vfc) this.mWrapperFilter).LJ(i, str, 0, 0, "");
    }

    public int setEffectHDRFilter(String str, float f) {
        return ((C1755330vfc) this.mWrapperFilter).LJIIJ(str, f);
    }

    public int setLensHDRFilter(String str, int i) {
        return ((C1755330vfc) this.mWrapperFilter).LJIIJJI(i, str);
    }

    public int setMusicSrtEffect(VEMusicSRTEffectParam vEMusicSRTEffectParam, boolean z) {
        return ((C1755330vfc) this.mWrapperFilter).LJIIL(vEMusicSRTEffectParam, z);
    }

    public void updateLoudnessFilter(int i, float f) {
        ((C1755330vfc) this.mWrapperFilter).LIZIZ.setFilterParam(i, "audio_loudness_volume", String.valueOf(f));
    }

    public int addInfoSticker(String str, String[] strArr) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "addInfoSticker 1 STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJJI();
    }

    public int addInfoStickerOrEmoji(String str, String str2) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "addInfoStickerOrEmoji STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJJJJ();
    }

    public int addInfoStickerTemplate(String str, String str2) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "addInfoStickerTemplate STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJI();
    }

    public int addTextStickerWithInitInfo(String str, String str2) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "addTextStickerWithInitInfo2 STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJIJI();
    }

    public int enableStickerAnimationPreview(int i, boolean z) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "enableStickerAnimationPreview STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJZZIII();
    }

    public int enableStickerResourceLoadSync(int i, boolean z) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "enableStickerResourceLoadSync STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJJJZI();
    }

    public int forceUpdateInfoSticker(int i, boolean z) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "forceUpdateInfoSticker STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJLIIIJLJLI();
    }

    public int getInfoStickerFlip(int i, boolean[] zArr) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "getInfoStickerFlip STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJIJIIJIL();
    }

    public int getInfoStickerPinData(int i, ByteBuffer[] byteBufferArr) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "getInfoStickerPinData STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJLI();
    }

    public int getInfoStickerPosition(int i, float[] fArr) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "getInfoStickerPosition STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJLI();
    }

    public String getKeyFrameParam(int i, int i2) {
        String str;
        synchronized (this) {
            str = this.mKeyFrameMap.get(Integer.valueOf(i));
        }
        return str;
    }

    public int getSrtInfoStickerInitPosition(int i, float[] fArr) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "getSrtInfoStickerInitPosition STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJLJ();
    }

    public int processDoubleClickEvent(float f, float f2) {
        if (this.mSurfaceWidth != 0 && this.mSurfaceHeight != 0) {
            return this.mVideoEditor.processDoubleClickEvent(f, f2);
        }
        return -105;
    }

    public int processLongPressEvent(float f, float f2) {
        if (this.mSurfaceWidth != 0 && this.mSurfaceHeight != 0) {
            return this.mVideoEditor.processLongPressEvent(f, f2);
        }
        return -105;
    }

    public boolean processTouchEvent(VETouchPointer vETouchPointer, int i) {
        if (vETouchPointer.getEvent() != null && i >= 0) {
            return this.mVideoEditor.processTouchEvent(vETouchPointer, i);
        }
        return false;
    }

    public int processTouchMoveEvent(float f, float f2) {
        if (this.mSurfaceWidth != 0 && this.mSurfaceHeight != 0) {
            return this.mVideoEditor.processTouchMoveEvent(f, f2);
        }
        return -105;
    }

    public int restoreInfoStickerPinWithData(int i, ByteBuffer byteBuffer) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "restoreInfoStickerPinWithData STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJIIZI();
    }

    public int seekIFrame(int i, SEEK_MODE seek_mode) {
        C1765120vvP.LJIIIIZZ("VEEditor", "seekIFrame...");
        return this.mVideoEditor.seek(i, this.mSurfaceWidth, this.mSurfaceHeight, seek_mode.getValue() | 2);
    }

    public void setCompileListener(VEListener.VEEditorCompileListener vEEditorCompileListener, Looper looper) {
        this.mCompileListener = vEEditorCompileListener;
        if (looper != null) {
            HandlerC1755820vgP handlerC1755820vgP = new HandlerC1755820vgP(this, looper);
            QmiHandler.setName2(handlerC1755820vgP, "VEEditor_setCompileListener_mMessageHandler");
            this.mMessageHandler = handlerC1755820vgP;
            return;
        }
        this.mMessageHandler = null;
    }

    public int setInfoStickerAlpha(int i, float f) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "setInfoStickerAlpha STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJLIIJ();
    }

    public int setInfoStickerLayer(int i, int i2) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "setInfoStickerLayer STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJLIL();
    }

    public int setInfoStickerRotation(int i, float f) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "setInfoStickerRotation STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJLIIIJJI();
    }

    public int setInfoStickerScale(int i, float f) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "setInfoStickerScale STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJJJ();
    }

    public float setInfoStickerScaleSync(int i, float f) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "setInfoStickerScaleSync STICKER IS NOT SUPPORT !!!");
            return -901.0f;
        }
        return interfaceC1755340vfd.LJLIIL();
    }

    public int setInfoStickerTemplateParams(int i, String str) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "setInfoStickerTemplateParams STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJIIIIZZ();
    }

    public int setInfoStickerVisible(int i, boolean z) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "setInfoStickerVisible STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJIJL();
    }

    public int setMVoriginalAudio(boolean z, float f) {
        InterfaceC1755380vfh interfaceC1755380vfh = this.mWrapperMV;
        if (interfaceC1755380vfh == null) {
            C1765120vvP.LIZJ("VEEditor", "MV IS NOT SUPPORT !!!");
            return -900;
        }
        return interfaceC1755380vfh.LJJI();
    }

    public void setPreviewSurfaceBitmap(Bitmap bitmap, boolean z) {
        if (this.mIsDestroying.get()) {
            C1765120vvP.LJIIIIZZ("VEEditor", "no need to setPreviewSurfaceBitmap, is destroying, just return");
        } else {
            C1765120vvP.LJI("VEEditor", "setPreviewSurfaceBitmap...");
            this.mVideoEditor.setPreviewSurfaceBitmap(bitmap, z);
        }
    }

    public int setSrtColor(int i, int i2) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "setSrtColor STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJZ();
    }

    public int setSrtFont(int i, String str) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "setSrtFont STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJJLIIL();
    }

    public int setSrtManipulateState(int i, boolean z) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "setSrtManipulateState STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJJIL();
    }

    public int setStickerAnimator(int i, VEStickerAnimator vEStickerAnimator) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "setStickerAnimator STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJIIL();
    }

    public int setStickerPinArea(int i, VEStickerPinAreaParam vEStickerPinAreaParam) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "setStickerPinArea STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJIJ();
    }

    public int startStickerAnimationPreview(int i, int i2) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "startStickerAnimationPreview STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LIZ();
    }

    public int updateTextSticker(int i, String str) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "updateTextSticker STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJI();
    }

    public VEEditor(String str, SurfaceView surfaceView) {
        this(str, surfaceView, true, null);
    }

    public static int genReverseVideo(String str, String str2) {
        C1765120vvP.LJIIIIZZ("VEEditor", "genReverseVideo width path");
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            new FFMpegInvoker().addFastReverseVideo(str, str2);
            return 0;
        }
        return -100;
    }

    public static int setTexturePoolLimit(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setTexturePoolLimit: ");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        return TEInterface.setTexturePoolLimit(i, i2);
    }

    public int addMetadata(String str, String str2) {
        synchronized (this) {
            C1765120vvP.LJIIIIZZ("VEEditor", "addMetadata...");
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                this.mVideoEditor.addMetaData(str, str2);
                return 0;
            }
            return -100;
        }
    }

    public int disableAudioEffect(int i, int i2) {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        c1755330vfc.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("disableAudioEffect... filterIndex ");
        sb.append(i);
        sb.append(", outPoint ");
        sb.append(i2);
        C1765120vvP.LJIIIIZZ("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
        if (i == -1) {
            return -100;
        }
        return c1755330vfc.LIZIZ.adjustFilterInOut(i, -1, i2);
    }

    public int enableAudioEffect(int i, VEAudioEffectBean vEAudioEffectBean) {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        c1755330vfc.getClass();
        C1765120vvP.LJIIIIZZ("VEEditor_VEFilterInvoker", "enableAudioEffect...");
        boolean zBooleanValue = c1755330vfc.LIZ.getSeparateAV().booleanValue();
        cancelCompileProbe();
        int iLIZLLL = c1755330vfc.LIZLLL(0, zBooleanValue ? 1 : 0, i, vEAudioEffectBean);
        c1755330vfc.LJI = iLIZLLL;
        return iLIZLLL;
    }

    public List<VEClipParam> getAllClips(int i, int i2) {
        List<VEClipParam> allClips = ((C1755560vfz) this.mWrapperSequence).LIZIZ.getAllClips(i, i2);
        for (int i3 = 0; i3 < allClips.size(); i3++) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getAllClips: ");
            sb.append(allClips.get(i3).toString());
            C1765120vvP.LJIIIIZZ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb));
        }
        return allClips;
    }

    public void onSurfaceChanged(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSurfaceChanged... ");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        this.mSurfaceWidth = i;
        this.mSurfaceHeight = i2;
        updateInitDisplaySize();
        if (i != 0 && i2 != 0) {
            this.mVideoEditor.setSurfaceSize(i, i2);
        }
    }

    public int processTouchEvent(float f, float f2) {
        C1765120vvP.LJIIIIZZ("VEEditor", "processTouchEvent");
        int iProcessTouchEvent = this.mVideoEditor.processTouchEvent(f, f2);
        if (iProcessTouchEvent != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("processTouchEvent failed, ret = ");
            sb.append(iProcessTouchEvent);
            C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb));
        }
        return iProcessTouchEvent;
    }

    public int setAlgorithmPreConfig(int i, int i2) {
        C1765120vvP.LJIIIIZZ("VEEditor", "setAlgorithmPreConfig");
        int algorithmPreConfig = this.mVideoEditor.setAlgorithmPreConfig(i, i2);
        if (algorithmPreConfig != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setAlgorithmPreConfig failed, ret = ");
            sb.append(algorithmPreConfig);
            C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb));
        }
        return algorithmPreConfig;
    }

    public int setAlgorithmSyncAndNum(boolean z, int i) {
        C1765120vvP.LJIIIIZZ("VEEditor", "setAlgorithmSyncAndNum");
        int algorithmSyncAndNum = this.mVideoEditor.setAlgorithmSyncAndNum(z, i);
        if (algorithmSyncAndNum != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setAlgorithmSyncAndNum failed, ret = ");
            sb.append(algorithmSyncAndNum);
            C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb));
        }
        return algorithmSyncAndNum;
    }

    public int setAudioOffset(int i, int i2) {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        c1755330vfc.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAudioOffset, track=");
        sb.append(i);
        sb.append(", offset=");
        sb.append(i2);
        C1765120vvP.LJI("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
        return c1755330vfc.LIZIZ.setAudioOffset(i, i2);
    }

    public int setColorFilter(String str, float f) {
        return ((C1755330vfc) this.mWrapperFilter).LJII(str, f, false, false);
    }

    public int setComposerMode(int i, int i2) {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        synchronized (c1755330vfc.LIZ) {
            C1765120vvP.LJIIIIZZ("VEEditor_VEFilterInvoker", "setComposerMode");
            int composerMode = c1755330vfc.LIZIZ.setComposerMode(i, i2);
            if (composerMode != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setComposerMode failed, ret = ");
                sb.append(composerMode);
                C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
                return composerMode;
            }
            return composerMode;
        }
    }

    public int setFilterInTimeOffset(int i, int i2) {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        synchronized (c1755330vfc.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setFilterOffsetIn... index: ");
            sb.append(i);
            sb.append("offsetIn: ");
            sb.append(i2);
            C1765120vvP.LJI("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
            if (i < 0) {
                return -100;
            }
            return c1755330vfc.LIZIZ.setFilterParam(i, "filter in time offset", String.valueOf(i2));
        }
    }

    public void setMaxWidthHeight(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMaxWidthHeight... width:");
        sb.append(i);
        sb.append(", height:");
        sb.append(i2);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        this.mVideoEditor.setMaxWidthHeight(i, i2);
    }

    public int setReverseMediaPaths(String[] strArr, String[] strArr2) {
        C1765120vvP.LJIIIIZZ("VEEditor", "setReverseMediaPaths");
        if (strArr != null && strArr.length > 0) {
            if (strArr2 == null || strArr2.length <= 0) {
                C1765120vvP.LJIIIIZZ("VEEditor", "setReverseMediaPaths with reverseAudioPaths is null");
            }
            VEEditorResManager vEEditorResManager = this.mResManager;
            if (vEEditorResManager != null) {
                vEEditorResManager.mReverseAudioPaths = strArr2;
                vEEditorResManager.mReverseVideoPath = strArr;
                vEEditorResManager.mReverseDone = true;
                return 0;
            }
            return 0;
        }
        C1765120vvP.LIZJ("VEEditor", "setReverseMediaPaths error, reverseVideoPaths = null");
        return -100;
    }

    public void setWidthHeight(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setWidthHeight... width:");
        sb.append(i);
        sb.append(", height:");
        sb.append(i2);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        this.mVideoEditor.setWidthHeight(i, i2);
    }

    public int updateAlgorithmRuntimeParam(VEAlgorithmRuntimeParamKey vEAlgorithmRuntimeParamKey, float f) {
        C1765120vvP.LJIIIIZZ("VEEditor", "updateAlgorithmRuntimeParam");
        int iUpdateAlgorithmRuntimeParam = this.mVideoEditor.updateAlgorithmRuntimeParam(vEAlgorithmRuntimeParamKey.getValue(), f);
        if (iUpdateAlgorithmRuntimeParam != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateAlgorithmRuntimeParam failed, ret = ");
            sb.append(iUpdateAlgorithmRuntimeParam);
            C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb));
        }
        return iUpdateAlgorithmRuntimeParam;
    }

    public int updateSegmentVolume(int i, float f) {
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        c1755560vfz.getClass();
        if (i < 0) {
            return -100;
        }
        if (f < 0.0f) {
            f = 0.0f;
        } else if (f > 1.0f) {
            f = 1.0f;
        }
        TEInterface tEInterface = c1755560vfz.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(f);
        return tEInterface.setFilterParam(i, "audio volume", StringBuilderCache.release(sb));
    }

    private boolean _compileOnlyAudio(String str, VEAudioEncodeSettings vEAudioEncodeSettings) {
        synchronized (this) {
            if (this.mInitSuccess) {
                if (this.mVideoEditor.getNativeHandler() != 0 && !TextUtils.isEmpty(str)) {
                    this.mlCompileStartTime = System.currentTimeMillis();
                    C1765120vvP.LJI("VEEditor", "_compileOnlyAudio...");
                    this.mVideoEditor.stop();
                    this.mVideoEditor.setCompileType(16);
                    TEInterface tEInterface = this.mVideoEditor;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(".tmp");
                    tEInterface.setEngineCompilePath(StringBuilderCache.release(sb), str);
                    this.mVideoEditor.setEnableRemuxVideo(true);
                    this.mVideoEditor.setAudioCompileSetting(vEAudioEncodeSettings.getSampleRate(), vEAudioEncodeSettings.getChannelCount(), vEAudioEncodeSettings.getBps());
                    addCopyright();
                    this.mVideoEditor.prepareEngine(1);
                    this.mVideoEditor.start();
                    return true;
                }
                return false;
            }
            throw new VEException(-105, "Make sure the initialization is successful before coding!!!");
        }
    }

    private int calSeekToleranceBySpeed(float f, float f2) {
        boolean z;
        int i = 10;
        if (f2 == 0.0f || f == 0.0f) {
            return 10;
        }
        if (f2 < 0.0f) {
            z = true;
        } else {
            z = false;
        }
        float fAbs = Math.abs(f);
        float fAbs2 = Math.abs(f2);
        if (fAbs2 <= 0.1d) {
            float f3 = 10;
            float f4 = ((fAbs / fAbs2) * f3) / 2.0f;
            if (f4 <= f3) {
                return 10;
            }
            return (int) f4;
        }
        if (z) {
            i = 5;
        }
        float f5 = ((1000.0f / i) * fAbs) / 2.0f;
        if (f5 <= 100) {
            return 100;
        }
        return (int) f5;
    }

    private int reverseFilter(int i, int i2) {
        synchronized (this) {
            C1765120vvP.LJIIIIZZ("VEEditor", "reverseFilter");
            TEInterface tEInterface = this.mVideoEditor;
            if (tEInterface == null) {
                C1765120vvP.LJIIIIZZ("VEEditor", "VideoEditorgit is null ,init it first");
                return -1;
            }
            tEInterface.stop();
            TEInterface tEInterface2 = this.mVideoEditor;
            tEInterface2.updateTrackFilterDuration(i, i2, true, tEInterface2.getDurationUs());
            int iPrepareEngine = this.mVideoEditor.prepareEngine(0);
            if (iPrepareEngine == 0) {
                return 0;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reverseFilter prepareEngine failed: result: ");
            sb.append(iPrepareEngine);
            C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb));
            return iPrepareEngine;
        }
    }

    public int deleteAudioTrack(int i, boolean z) {
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        synchronized (c1755560vfz.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("deleteAudioTrack... trackIndex:");
            sb.append(i);
            sb.append(" needPrepare:");
            sb.append(z);
            C1765120vvP.LJIIIIZZ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb));
            if (i >= 0) {
                if (z) {
                    c1755560vfz.LIZIZ.stop();
                }
                int iLIZIZ = c1755560vfz.LIZ.getTrackIndexManager().LIZIZ(1, i);
                c1755560vfz.LIZ.getTrackIndexManager().LIZJ(1, i);
                int iDeleteAudioTrack = c1755560vfz.LIZIZ.deleteAudioTrack(iLIZIZ, z);
                if (z) {
                    TEInterface tEInterface = c1755560vfz.LIZIZ;
                    tEInterface.setTimeRange(0, tEInterface.getDuration(), 1);
                    int iPrepareWithCallback = c1755560vfz.LIZ.prepareWithCallback(0);
                    if (iPrepareWithCallback != 0) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("deleteAudioTrack Prepare Engine failed, ret = ");
                        sb2.append(iPrepareWithCallback);
                        C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb2));
                        return iPrepareWithCallback;
                    }
                }
                return iDeleteAudioTrack;
            }
            return -100;
        }
    }

    public int deleteClip(int i, int i2) {
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        synchronized (c1755560vfz.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("deleteClip, trackType:");
            sb.append(i);
            sb.append("clipIndex:");
            sb.append(i2);
            C1765120vvP.LJI("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb));
            c1755560vfz.LIZIZ.stop();
            int iDeleteClip = c1755560vfz.LIZIZ.deleteClip(i, 0, i2);
            if (iDeleteClip < 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("deleteClip failed, ret = ");
                sb2.append(iDeleteClip);
                C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb2));
                return iDeleteClip;
            }
            c1755560vfz.LIZ.setMasterTrackIndex(0);
            TEInterface tEInterface = c1755560vfz.LIZIZ;
            tEInterface.setTimeRange(0, tEInterface.getDuration(), 1);
            int iPrepareWithCallback = c1755560vfz.LIZ.prepareWithCallback(0);
            if (iPrepareWithCallback == 0) {
                return 0;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Prepare Engine failed, ret = ");
            sb3.append(iPrepareWithCallback);
            C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb3));
            return iPrepareWithCallback;
        }
    }

    public VESize getInitSize(int i, int i2) {
        VESize vESize = new VESize(0, 0);
        VESize vESize2 = this.mInitSize;
        int i3 = vESize2.width;
        int i4 = vESize2.height;
        float f = i;
        float f2 = i2;
        if (i3 / i4 > f / f2) {
            vESize.width = i;
            vESize.height = (int) (f / (vESize2.width / i4));
        } else {
            vESize.height = i2;
            vESize.width = (int) (f2 / (vESize2.height / i3));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getInitSize... surfaceWidth:");
        sb.append(i);
        sb.append(", surfaceHeight:");
        sb.append(i2);
        sb.append(", width:");
        sb.append(vESize.width);
        sb.append(", height:");
        sb.append(vESize.height);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        return vESize;
    }

    public int seekWithResult(int i, InterfaceC730850Seu interfaceC730850Seu) {
        int iSeekWithResult;
        synchronized (this) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("seekWithResult... ");
            sb.append(i);
            C1765120vvP.LJIIIIZZ("VEEditor", StringBuilderCache.release(sb));
            this.mGetSeekFrameListener = interfaceC730850Seu;
            this.mVideoEditor.setSeekFrameCallback(this.mGetSeekFrameCallback);
            iSeekWithResult = this.mVideoEditor.seekWithResult(i, -1, -1);
            if (iSeekWithResult != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("seek failed, result = ");
                sb2.append(iSeekWithResult);
                C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb2));
                this.mGetSeekFrameListener = null;
            }
        }
        return iSeekWithResult;
    }

    public int setCanvasMinDuration(int i, boolean z) {
        int iPrepareWithCallback;
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        synchronized (c1755560vfz.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setCanvasMinDuration: ");
            sb.append(i);
            sb.append(", needPrepare: ");
            sb.append(z);
            C1765120vvP.LJI("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb));
            if (z) {
                c1755560vfz.LIZIZ.stop();
            }
            int trackMinMaxDuration = c1755560vfz.LIZIZ.setTrackMinMaxDuration(0, 0, i, -1);
            TEInterface tEInterface = c1755560vfz.LIZIZ;
            tEInterface.setTimeRange(0, tEInterface.getDuration(), 1);
            if (z && (iPrepareWithCallback = c1755560vfz.LIZ.prepareWithCallback(0)) != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("addAudioTrack Prepare Engine failed, ret = ");
                sb2.append(iPrepareWithCallback);
                C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb2));
                return iPrepareWithCallback;
            }
            return trackMinMaxDuration;
        }
    }

    public int setExtVideoTrackSeqIn(int i, int i2) {
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        synchronized (c1755560vfz.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setExtVideoTrackSeqIn trackIndex:");
            sb.append(i);
            sb.append(", sequenceIn:");
            sb.append(i2);
            C1765120vvP.LJI("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb));
            if (i > 0 && i2 >= 0) {
                c1755560vfz.LIZIZ.stop();
                int extTrackSeqIn = c1755560vfz.LIZIZ.setExtTrackSeqIn(0, c1755560vfz.LIZ.getTrackIndexManager().LIZIZ(2, i), i2);
                TEInterface tEInterface = c1755560vfz.LIZIZ;
                tEInterface.setTimeRange(0, tEInterface.getDuration(), 1);
                int iPrepareWithCallback = c1755560vfz.LIZ.prepareWithCallback(0);
                if (iPrepareWithCallback != 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("setExtVideoTrackSeqIn Prepare Engine failed, ret = ");
                    sb2.append(iPrepareWithCallback);
                    C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb2));
                    return iPrepareWithCallback;
                }
                return extTrackSeqIn;
            }
            C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", "setExtVideoTrackSeqIn invalid param");
            return -100;
        }
    }

    public int setExternalVideoTrackLayer(int i, int i2) {
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        synchronized (c1755560vfz.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setExternalVideoTrackLayer trackIndex:");
            sb.append(i);
            sb.append(", layer:");
            sb.append(i2);
            C1765120vvP.LJI("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb));
            if (i > 0 && i2 > 0) {
                return c1755560vfz.LIZIZ.setTrackLayer(0, c1755560vfz.LIZ.getTrackIndexManager().LIZIZ(2, i), i2);
            }
            C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", "setExternalVideoTrackLayer invalid param");
            return -100;
        }
    }

    public int setInOut(int i, int i2) {
        int iPrepareEngine;
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        synchronized (c1755560vfz.LIZ) {
            C1755910vgY c1755910vgY = new C1755910vgY();
            c1755910vgY.LIZIZ(i2 - i, "iesve_veeditor_cut_duration");
            C1763960vtX.LIZJ("iesve_veeditor_cut_duration", 1, c1755910vgY);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setInOut... ");
            sb.append(i);
            sb.append(" ");
            sb.append(i2);
            C1765120vvP.LJI("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb));
            c1755560vfz.LIZIZ.stop();
            c1755560vfz.LIZIZ.setTimeRange(i, i2, 0);
            iPrepareEngine = c1755560vfz.LIZIZ.prepareEngine(0);
        }
        return iPrepareEngine;
    }

    public int setTransitionAt(long j, String str) {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        c1755330vfc.getClass();
        if (str == null) {
            str = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setTransitionAt transTimePoint");
        sb.append(j);
        sb.append(", transName: ");
        sb.append(str);
        C1765120vvP.LJI("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
        c1755330vfc.LIZ.getBusinessManager().getClass();
        int transitionAt = c1755330vfc.LIZIZ.setTransitionAt(0, j, str);
        if (transitionAt != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setTransitionAt trackIndex");
            sb2.append(0);
            sb2.append(", transTimePoint: ");
            sb2.append(j);
            sb2.append(", transName: ");
            sb2.append(str);
            sb2.append(" failed, result = ");
            sb2.append(transitionAt);
            C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb2));
            return transitionAt;
        }
        c1755330vfc.LIZIZ.stop();
        return c1755330vfc.LIZIZ.prepareEngine(0);
    }

    public int updateTrackFilterParam(int i, VEBaseFilterParam vEBaseFilterParam) {
        int iUpdateFilterParam;
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        synchronized (c1755330vfc.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateTrackFilterParam, filterIndex: ");
            sb.append(i);
            sb.append(", param = ");
            sb.append(vEBaseFilterParam.toString());
            C1765120vvP.LJI("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
            int i2 = -1;
            if (vEBaseFilterParam.filterType == 1) {
                TEAudioEffectInterface tEAudioEffectInterface = c1755330vfc.LIZJ;
                if (tEAudioEffectInterface == null) {
                    C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", "DON'T SUPPORT AUDIO EFFECT!");
                    return -1;
                }
                iUpdateFilterParam = tEAudioEffectInterface.updateAudioFilterParam(-1, i, vEBaseFilterParam);
            } else {
                iUpdateFilterParam = c1755330vfc.LIZIZ.updateFilterParam(-1, i, vEBaseFilterParam);
            }
            if (iUpdateFilterParam >= 0) {
                i2 = 0;
            }
            return i2;
        }
    }

    public int addAudioTrackWithStruct(VECommonClipParam vECommonClipParam, boolean z) {
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        synchronized (c1755560vfz.LIZ) {
            if (TextUtils.isEmpty(vECommonClipParam.path)) {
                return -100;
            }
            int i = vECommonClipParam.trimOut;
            int i2 = vECommonClipParam.trimIn;
            if (i <= i2 || i2 < 0) {
                return -100;
            }
            int i3 = vECommonClipParam.seqOut;
            int i4 = vECommonClipParam.seqIn;
            int i5 = 0;
            if (i3 <= i4 || i4 < 0) {
                vECommonClipParam.seqIn = 0;
                vECommonClipParam.seqOut = i - i2;
            }
            int iAddAudioTrackWithStruct = c1755560vfz.LIZIZ.addAudioTrackWithStruct(vECommonClipParam, z);
            int iLIZ = c1755560vfz.LIZ.getTrackIndexManager().LIZ(1, iAddAudioTrackWithStruct);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, vECommonClipParam.path);
                jSONObject.put("sequenceIn", vECommonClipParam.seqIn);
                jSONObject.put("sequenceOut", vECommonClipParam.seqOut);
                jSONObject.put("trimIn", vECommonClipParam.trimIn);
                jSONObject.put("trimOut", vECommonClipParam.trimOut);
                if (iLIZ < 0) {
                    i5 = iLIZ;
                }
                jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, i5);
                C1765520vw3.onEvent("vesdk_event_editor_audio_track", jSONObject, "business");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ve.VESequenceInvoker", "addAudioTrackWithStruct", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            C1765120vvP.LJIIIIZZ("VEEditor_VESequenceInvoker", "addAudioTrackWithStruct, trackIndexNative: " + iAddAudioTrackWithStruct + ", trackIndex: " + iLIZ);
            return iLIZ;
        }
    }

    public int changeTransitionAt(int i, String str) {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        synchronized (c1755330vfc.LIZ) {
            if (str == null) {
                str = "";
            }
            C1765120vvP.LJI("VEEditor_VEFilterInvoker", "changeTransition " + i + ", transName = " + str);
            if (i < 0) {
                return -100;
            }
            VETransitionFilterParam vETransitionFilterParam = new VETransitionFilterParam();
            vETransitionFilterParam.transName = str;
            vETransitionFilterParam.tranDuration = LivePhotoEditExperiments.DEFAULT;
            vETransitionFilterParam.tranType = VETransitionFilterParam.TransitionType.TransitionType_DEFAULT.ordinal();
            c1755330vfc.LIZIZ.stop();
            int iChangeTransitionAt = c1755330vfc.LIZIZ.changeTransitionAt(i, vETransitionFilterParam);
            if (!C1763970vtY.LIZJ) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("transIndex", i);
                    jSONObject.put("transName", str);
                    jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, iChangeTransitionAt);
                    C1765520vw3.onEvent("vesdk_event_editor_transition_change_by_name", jSONObject, "behavior");
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ve.VEFilterInvoker", "changeTransitionAt", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            if (iChangeTransitionAt != 0) {
                C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", "changeTransition " + i + " ,VETransitionFilterParam=" + vETransitionFilterParam.toString() + " failed, result = " + iChangeTransitionAt);
                return iChangeTransitionAt;
            }
            int iPrepareWithCallback = c1755330vfc.LIZ.prepareWithCallback(0);
            if (iPrepareWithCallback != 0) {
                C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", "Prepare Engine failed, ret = " + iPrepareWithCallback);
                return iPrepareWithCallback;
            }
            return 0;
        }
    }

    public int disableFilterEffect(int i, int i2) throws JSONException {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        c1755330vfc.getClass();
        C1765120vvP.LJIIIIZZ("VEEditor_VEFilterInvoker", "disableFilterEffect... " + i + " " + i2);
        if (i >= 0 && i2 >= 0) {
            C0IPX c0ipx = (C0IPX) ((HashMap) c1755330vfc.LIZ.getTEMonitorFilterMgr().LIZ).get(Integer.valueOf(i));
            if (c0ipx != null) {
                c0ipx.LIZJ = i2 - c0ipx.LIZIZ;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("outPoint", i2);
                jSONObject.put("effectIndex", i);
                C1765520vw3.onEvent("vesdk_event_editor_filter_effect_end", jSONObject, "behavior");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ve.VEFilterInvoker", "disableFilterEffect", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return c1755330vfc.LIZIZ.adjustFilterInOut(i, -1, i2);
        }
        C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", "disableFilterEffect... error. effectIndex = " + i + ", outPoint = " + i2);
        return -100;
    }

    public Bitmap getCurrDecodeImage(int i, int i2) {
        int iLIZIZ = this.mTrackIndexManager.LIZIZ(2, i);
        C1765120vvP.LJI("VEEditor", "getCurrDecodeImage... trackIndex:" + iLIZIZ + " clipIndex:" + i2);
        synchronized (this) {
            VERect decodeRect = this.mVideoEditor.getDecodeRect(iLIZIZ, i2);
            int i3 = decodeRect.width;
            int i4 = decodeRect.height;
            if (i3 <= 0 || i4 <= 0) {
                return null;
            }
            try {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i3, i4, Bitmap.Config.ARGB_8888);
                int decodeImage = this.mVideoEditor.getDecodeImage(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, iLIZIZ, i2);
                if (decodeImage != 0) {
                    C1765120vvP.LIZJ("VEEditor", "getCurrDecodeImage failed " + decodeImage);
                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null && !bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.isRecycled()) {
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                    }
                    return null;
                }
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ve.VEEditor", "getCurrDecodeImage", "java/lang/Exception", ProfileManager.VERSION);
                C1765120vvP.LIZJ("VEEditor", "getCurrDecodeImage createBitmap failed " + e.getMessage());
                return null;
            }
        }
    }

    public VEBitmapWithInfo getCurrDecodeImageWithInfo(int i, int i2) {
        int iLIZIZ = this.mTrackIndexManager.LIZIZ(2, i);
        C1765120vvP.LJI("VEEditor", "getCurrDecodeImage... trackIndex:" + iLIZIZ + " clipIndex:" + i2);
        synchronized (this) {
            int[] decodeInfo = this.mVideoEditor.getDecodeInfo(iLIZIZ, i2);
            int i3 = decodeInfo[2];
            int i4 = decodeInfo[3];
            int i5 = decodeInfo[7];
            if (i3 <= 0 || i4 <= 0) {
                return null;
            }
            try {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i3, i4, Bitmap.Config.ARGB_8888);
                int decodeImage = this.mVideoEditor.getDecodeImage(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, iLIZIZ, i2);
                if (decodeImage != 0) {
                    C1765120vvP.LIZJ("VEEditor", "getCurrDecodeImage failed " + decodeImage);
                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null && !bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.isRecycled()) {
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                    }
                    return null;
                }
                VEBitmapWithInfo vEBitmapWithInfo = new VEBitmapWithInfo(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                if (i5 == 16) {
                    VEBitmapWithInfo.COLOR_TYPE color_type = VEBitmapWithInfo.COLOR_TYPE.BT2020_PQ;
                    vEBitmapWithInfo.setColorInfo(color_type.ordinal(), color_type.ordinal(), color_type.ordinal());
                } else if (i5 == 18) {
                    VEBitmapWithInfo.COLOR_TYPE color_type2 = VEBitmapWithInfo.COLOR_TYPE.BT2020_HLG;
                    vEBitmapWithInfo.setColorInfo(color_type2.ordinal(), color_type2.ordinal(), color_type2.ordinal());
                    return vEBitmapWithInfo;
                }
                return vEBitmapWithInfo;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ve.VEEditor", "getCurrDecodeImageWithInfo", "java/lang/Exception", ProfileManager.VERSION);
                C1765120vvP.LIZJ("VEEditor", "getCurrDecodeImage createBitmap failed " + e.getMessage());
                return null;
            }
        }
    }

    public Bitmap getCurrProcessedImage(int i, int i2) {
        synchronized (this) {
            C1765120vvP.LJI("VEEditor", "getCurrProcessedImage... width:" + i + ",height:" + i2);
            try {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                int processedImage = this.mVideoEditor.getProcessedImage(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                VEState state = getState();
                VEState vEState = VEState.PAUSED;
                if (state != vEState && state != VEState.STARTED && state != VEState.SEEKING) {
                    C1765120vvP.LIZJ("VEEditor", "getCurrProcessedImage createBitmap failed for invalid engine state:" + state);
                    return null;
                }
                if (state == vEState) {
                    refreshCurrentFrame();
                }
                if (state == VEState.STARTED) {
                    pause();
                    play();
                }
                if (processedImage != 0) {
                    C1765120vvP.LIZJ("VEEditor", "getDisplayImage failed " + processedImage);
                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null && !bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.isRecycled()) {
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                    }
                    return null;
                }
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ve.VEEditor", "getCurrProcessedImage", "java/lang/Exception", ProfileManager.VERSION);
                C1765120vvP.LIZJ("VEEditor", "getCurrProcessedImage createBitmap failed " + e.getMessage());
                return null;
            }
        }
    }

    public int init(VEEditorModel vEEditorModel, VETimelineParams vETimelineParams) {
        synchronized (this) {
            C1763970vtY.LIZ(1);
            C1763970vtY.LIZJ(1);
            this.mlLastTimeMS = System.currentTimeMillis();
            this.mlInitTimeMS = System.currentTimeMillis();
            C1765120vvP.LJI("VEEditor", "init with model...");
            setDisplayState(1.0f, 1.0f, 0.0f, 0, 0);
            VEEditorResManager vEEditorResManager = this.mResManager;
            if (vEEditorResManager == null) {
                C1765120vvP.LIZJ("VEEditor", "init mResManager is null");
                return -112;
            }
            this.mInitSuccess = true;
            vEEditorResManager.mReverseDone = vEEditorModel.reverseDone;
            this.mVideoOutRes = vEEditorModel.videoOutRes;
            vEEditorResManager.mAudioPaths = vEEditorModel.audioPaths;
            vEEditorResManager.mVideoPaths = vEEditorModel.videoPaths;
            vEEditorResManager.mTransitions = vEEditorModel.transitions;
            ((C1755330vfc) this.mWrapperFilter).LJII = -1;
            this.mbSeparateAV = Boolean.valueOf(vEEditorModel.separateAV);
            this.mResManager.mOriginalSoundTrackIndex = 0;
            this.mMasterTrackIndex = vEEditorModel.masterTrackIndex;
            this.mVideoEditor.setHostTrackIndex(vEEditorModel.hostTrackIndex);
            if (vETimelineParams != null) {
                int iUpdateSenceTime = this.mVideoEditor.updateSenceTime(vETimelineParams);
                if (iUpdateSenceTime < 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("updateSceneTime failed, ret = ");
                    sb.append(iUpdateSenceTime);
                    C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb));
                    return iUpdateSenceTime;
                }
                this.mVideoEditor.setTimeRange(0, iUpdateSenceTime, 0);
            }
            C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
            c1755330vfc.getClass();
            c1755330vfc.LIZLLL = vEEditorModel.colorFilterIndex;
            c1755330vfc.LJ = vEEditorModel.effectHDRFilterIndex;
            c1755330vfc.LJFF = vEEditorModel.mLensHDRFilterIndex;
            c1755330vfc.LJI = vEEditorModel.audioEffectFilterIndex;
            return 0;
        }
    }

    public int seek(int i, SEEK_MODE seek_mode) {
        int iSeek;
        synchronized (this) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("seek... ");
            sb.append(i);
            sb.append(" flags ");
            sb.append(seek_mode);
            C1765120vvP.LJIIIIZZ("VEEditor", StringBuilderCache.release(sb));
            if ((seek_mode.getValue() & SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek.getValue()) != 0) {
                this.mSeekListener = null;
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.mlLastSeekTimeMS = jCurrentTimeMillis;
                if (this.mlFirstSeekTimeMS == 0) {
                    this.mlFirstSeekTimeMS = jCurrentTimeMillis;
                }
            }
            iSeek = this.mVideoEditor.seek(i, this.mSurfaceWidth, this.mSurfaceHeight, seek_mode.getValue());
        }
        return iSeek;
    }

    public int changeTransitionAt(int i, VETransitionFilterParam vETransitionFilterParam) {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        synchronized (c1755330vfc.LIZ) {
            C1765120vvP.LJI("VEEditor_VEFilterInvoker", "changeTransition " + i + ", VETransitionFilterParam = " + vETransitionFilterParam);
            if (i >= 0 && vETransitionFilterParam != null) {
                if (vETransitionFilterParam.transName == null) {
                    vETransitionFilterParam.transName = "";
                }
                if (vETransitionFilterParam.tranType < 0) {
                    vETransitionFilterParam.tranType = VETransitionFilterParam.TransitionType.TransitionType_DEFAULT.ordinal();
                }
                if (vETransitionFilterParam.tranDuration <= 0) {
                    vETransitionFilterParam.tranDuration = LivePhotoEditExperiments.DEFAULT;
                }
                c1755330vfc.LIZIZ.stop();
                int iChangeTransitionAt = c1755330vfc.LIZIZ.changeTransitionAt(i, vETransitionFilterParam);
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("transIndex", i);
                    jSONObject.put("param", vETransitionFilterParam.toString());
                    jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, iChangeTransitionAt);
                    C1765520vw3.onEvent("vesdk_event_editor_transition_change_by_params", jSONObject, "behavior");
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ve.VEFilterInvoker", "changeTransitionAt", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                if (iChangeTransitionAt != 0) {
                    C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", "changeTransition " + i + ", VETransitionFilterParam=" + vETransitionFilterParam.toString() + " failed, result = " + iChangeTransitionAt);
                }
                int iPrepareWithCallback = c1755330vfc.LIZ.prepareWithCallback(0);
                if (iPrepareWithCallback != 0) {
                    C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", "Prepare Engine failed, ret = " + iPrepareWithCallback);
                    return iPrepareWithCallback;
                }
                return iPrepareWithCallback;
            }
            return -100;
        }
    }

    public int setColorFilterNew(String str, float f) {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        c1755330vfc.getClass();
        C1765120vvP.LJI("VEEditor_VEFilterInvoker", "setColorFilterNew normal...");
        synchronized (c1755330vfc.LIZ) {
            if (c1755330vfc.LIZLLL < 0) {
                C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", "setColorFilterNew... mColorFilterIndex error.");
                return -105;
            }
            if (str == null) {
                C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", "setColorFilterNew... param error.");
                return -100;
            }
            if (f > 1.0f) {
                f = 1.0f;
            } else if (f < 0.0f) {
                f = -1.0f;
            }
            if (c1755330vfc.LJIIIIZZ == null) {
                c1755330vfc.LJIIIIZZ = new C1755540vfx();
            }
            if (str.equals(c1755330vfc.LJIIIIZZ.LIZ) && c1755330vfc.LJIIIIZZ.LIZIZ.length() == 0) {
                C1755540vfx c1755540vfx = c1755330vfc.LJIIIIZZ;
                if (c1755540vfx.LIZLLL == f && c1755540vfx.LIZJ == 1.0f) {
                    return 0;
                }
            }
            C1755540vfx c1755540vfx2 = c1755330vfc.LJIIIIZZ;
            c1755540vfx2.LIZ = str;
            c1755540vfx2.LIZIZ = "";
            c1755540vfx2.LIZJ = 1.0f;
            c1755540vfx2.LIZLLL = f;
            c1755540vfx2.LJ = f;
            c1755540vfx2.LJFF = false;
            c1755330vfc.LIZIZ.setFilterParam(c1755330vfc.LIZLLL, "left filter", str);
            TEInterface tEInterface = c1755330vfc.LIZIZ;
            int i = c1755330vfc.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(f);
            tEInterface.setFilterParam(i, "left filter intensity", StringBuilderCache.release(sb));
            c1755330vfc.LIZIZ.setFilterParam(c1755330vfc.LIZLLL, "right filter", "");
            c1755330vfc.LIZIZ.setFilterParam(c1755330vfc.LIZLLL, "filter position", "1.0");
            c1755330vfc.LIZIZ.setFilterParam(c1755330vfc.LIZLLL, "filter use v3", String.valueOf(true));
            C1755910vgY c1755910vgY = new C1755910vgY();
            String str2 = "";
            if (!TextUtils.isEmpty(str)) {
                String[] strArrSplit = str.split(File.separator);
                if (strArrSplit.length > 0) {
                    str2 = strArrSplit[strArrSplit.length - 1];
                }
            }
            c1755910vgY.LIZJ("iesve_veeditor_set_filter_click_filter_id", str2);
            C1763960vtX.LIZJ("iesve_veeditor_set_filter_click", 1, c1755910vgY);
            C1763970vtY.LJI(1, "te_composition_filter_id", str);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("filterPath", str);
                jSONObject.put("intensity", String.valueOf(f));
                jSONObject.put("tag", "setColorFilterNew");
                C1765520vw3.onEvent("vesdk_event_editor_color_filter", jSONObject, "behavior");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ve.VEFilterInvoker", "setColorFilterNew", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return 0;
        }
    }

    public VEEditor(String str, VEUserConfig vEUserConfig) throws JSONException {
        this.mInitSize = new VESize(-1, -1);
        this.mCompileType = "mp4";
        HandlerC1755820vgP handlerC1755820vgP = new HandlerC1755820vgP(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(handlerC1755820vgP, "VEEditor_<init>_mMessageHandler");
        this.mMessageHandler = handlerC1755820vgP;
        this.mSeekListener = null;
        this.mCompileListener = null;
        this.mFirstFrameListener = null;
        this.mVideoOutputListener = null;
        this.mKeyFrameListener = null;
        this.mSurfaceCreatedDoneListener = null;
        this.mUserCommonInfoCallback = null;
        this.mUserCommonErrorCallback = null;
        this.mTrackIndexManager = new TETrackIndexManager();
        this.mBusinessManager = new C1755730vgG();
        this.mAutoPrepare = true;
        this.mUsageType = "unknown";
        this.mRecordData = null;
        this.mConcatVideoPath = "/concatShootVideo";
        this.mKeyFrameMap = new HashMap();
        this.mIsDestroying = new AtomicBoolean(false);
        this.mConcatVideoErrorForInvalidCodecs = -1;
        this.mTeCommonInfoCallback = new InterfaceC1755810vgO() { // from class: X.0vfk
            public AsyncContext _async_context;

            @Override // X.InterfaceC1755810vgO
            public final /* synthetic */ void LIZ(int i, int i2, float f, long j2) {
            }

            @Override // X.InterfaceC1755810vgO
            public final void onCallback(int i, int i2, float f, String str2) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZIZ(i, i2, f, str2);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZIZ(int i, int i2, float f, String str2) {
                RunnableC1755370vfg runnableC1755370vfg;
                RunnableC1755370vfg runnableC1755370vfg2;
                if (i != 4101) {
                    if (i != 4103) {
                        if (i != 4105) {
                            if (i != 4129) {
                                if (i != 4157) {
                                    if (i != 4371) {
                                        if (i != 4133) {
                                            if (i != 4134) {
                                                if (i != 4144) {
                                                    if (i != 4145) {
                                                        if (i != 4160) {
                                                            if (i != 4161) {
                                                                if (this.LIZ.mUserCommonInfoCallback != null) {
                                                                    StringBuilder sb = StringBuilderCache.get();
                                                                    sb.append("TECommonCallback type:");
                                                                    sb.append(i);
                                                                    C1765120vvP.LIZ("VEEditor", StringBuilderCache.release(sb));
                                                                    this.LIZ.mUserCommonInfoCallback.onCallback(i, i2, f, str2);
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            VEEditor vEEditor = this.LIZ;
                                                            if (!vEEditor.mBCompileHighQualityGif || (runnableC1755370vfg2 = vEEditor.mp4ToGIFConverter) == null) {
                                                                return;
                                                            }
                                                            runnableC1755370vfg2.f3734m = i2;
                                                            return;
                                                        }
                                                        VEEditor vEEditor2 = this.LIZ;
                                                        if (!vEEditor2.mBCompileHighQualityGif || (runnableC1755370vfg = vEEditor2.mp4ToGIFConverter) == null) {
                                                            return;
                                                        }
                                                        runnableC1755370vfg.l = i2;
                                                        return;
                                                    }
                                                    this.LIZ.getClass();
                                                    if (this.LIZ.mUserCommonInfoCallback == null) {
                                                        return;
                                                    }
                                                    StringBuilder sb2 = StringBuilderCache.get();
                                                    sb2.append("TECommonCallback type:");
                                                    sb2.append(i);
                                                    C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb2));
                                                    this.LIZ.mUserCommonInfoCallback.onCallback(i, i2, f, str2);
                                                    return;
                                                }
                                                this.LIZ.getClass();
                                                if (this.LIZ.mUserCommonInfoCallback == null) {
                                                    return;
                                                }
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("TECommonCallback type:");
                                                sb3.append(i);
                                                C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb3));
                                                this.LIZ.mUserCommonInfoCallback.onCallback(i, i2, f, str2);
                                                return;
                                            }
                                            this.LIZ.mPlayFps = f;
                                            return;
                                        }
                                        if (this.LIZ.mVideoOutputListener == null || this.LIZ.mMessageHandler == null) {
                                            return;
                                        }
                                        Message message = new Message();
                                        message.what = 4133;
                                        message.arg1 = i2;
                                        message.arg2 = (int) f;
                                        this.LIZ.mMessageHandler.sendMessage(message);
                                        return;
                                    }
                                    InterfaceC1755850vgS interfaceC1755850vgS = this.LIZ.mGetCompileFirstFrameCallback;
                                    if (interfaceC1755850vgS == null) {
                                        return;
                                    }
                                    ((C1755640vg7) interfaceC1755850vgS).LIZ.getClass();
                                    return;
                                }
                                this.LIZ.getClass();
                                return;
                            }
                            VEEditor vEEditor3 = this.LIZ;
                            if (vEEditor3.mlFirstFrameWithoutSurfaceTimeMS != 0) {
                                return;
                            }
                            vEEditor3.mlFirstFrameWithoutSurfaceTimeMS = System.currentTimeMillis();
                            C1765120vvP.LJI("VEEditor", "TECommonCallback TE_INFO_FIRST_FRAME_WITHOUT_SURFACE");
                            return;
                        }
                        if (this.LIZ.mCompileListener != null && this.LIZ.mMessageHandler != null) {
                            Message message2 = new Message();
                            message2.what = i;
                            message2.obj = Float.valueOf(f);
                            this.LIZ.mMessageHandler.sendMessage(message2);
                            return;
                        }
                        VECommonCallback vECommonCallback = this.LIZ.mUserCommonInfoCallback;
                        if (vECommonCallback == null) {
                            return;
                        }
                        vECommonCallback.onCallback(i, i2, f, str2);
                        return;
                    }
                    VEEditor vEEditor4 = this.LIZ;
                    if (vEEditor4.mBCompileHighQualityGif) {
                        vEEditor4.mp4ToGIFConverter.d = vEEditor4.mUserCommonInfoCallback;
                        ThreadMethodProxy.start(new TransmitThread(this.LIZ.mp4ToGIFConverter));
                        this.LIZ.mBCompileHighQualityGif = false;
                        return;
                    } else {
                        if (vEEditor4.mCompileListener != null && this.LIZ.mMessageHandler != null) {
                            C1765120vvP.LJIIIIZZ("VEEditor", "mCompileListener TE_INFO_COMPILE_DONE");
                            Message message3 = new Message();
                            message3.what = MessageConstant.MessageType.MESSAGE_DATA;
                            message3.arg1 = i2;
                            message3.obj = str2;
                            this.LIZ.mMessageHandler.sendMessage(message3);
                            return;
                        }
                        if (this.LIZ.mUserCommonInfoCallback == null) {
                            return;
                        }
                        C1765120vvP.LJIIIIZZ("VEEditor", "TECommonCallback TE_INFO_COMPILE_DONE");
                        this.LIZ.mUserCommonInfoCallback.onCallback(i, i2, f, str2);
                        return;
                    }
                }
                if (this.LIZ.mlLastSeekTimeMS > 0) {
                    System.currentTimeMillis();
                }
                if (this.LIZ.mSeekListener != null && this.LIZ.mMessageHandler != null) {
                    C1765120vvP.LJIIIIZZ("VEEditor", "mSeekListener TE_INFO_SEEK_DONE");
                    this.LIZ.mMessageHandler.sendEmptyMessage(MessageConstant.MessageType.MESSAGE_FIND_PHONE);
                } else {
                    if (this.LIZ.mUserCommonInfoCallback == null) {
                        return;
                    }
                    C1765120vvP.LJIIIIZZ("VEEditor", "TECommonCallback TE_INFO_SEEK_DONE");
                    this.LIZ.mUserCommonInfoCallback.onCallback(i, i2, f, str2);
                }
            }
        };
        this.mTeCommonErrorCallback = new C1755440vfn(this);
        this.mSurfaceWidth = 0;
        this.mSurfaceHeight = 0;
        this.mInitDisplayWidth = 0;
        this.mInitDisplayHeight = 0;
        this.mbSeparateAV = Boolean.FALSE;
        this.mMasterTrackIndex = 0;
        this.miFrameCount = 0;
        this.mlCurTimeMS = 0L;
        this.mlLastTimeMS = 0L;
        this.mlInitTimeMS = 0L;
        this.mlFirstSeekTimeMS = 0L;
        this.mlFirstPlayTimeMS = 0L;
        this.mlLastSeekTimeMS = 0L;
        this.mlFirstFrameWithoutSurfaceTimeMS = 0L;
        this.mFirstFrameDrawed = false;
        this.miCacheHitCount = 0;
        this.miCacheMissCount = 0;
        this.mInPoint = 0;
        this.mOutPoint = -1;
        this.mVideoGravity = VIDEO_GRAVITY.ALIGN_PARENT_BOTTOM;
        this.mVideoScaletype = VIDEO_SCALETYPE.CENTER;
        this.mInitSuccess = false;
        this.mReverseDone = false;
        this.mCancelReverse = false;
        this.mCanvasWrapFilterIndex = -1;
        this.mOutputFile = null;
        this.mlCompileStartTime = 0L;
        this.mBReversePlay = false;
        this.mBCompileHighQualityGif = false;
        this.mp4ToGIFConverter = null;
        this.mEncoderListener = null;
        this.mGetImageListener = null;
        this.mGetSeekFrameListener = null;
        this.mTEMonitorFilterMgr = new C0IPW();
        this.mReDrawSurface = false;
        this.mFirstTimeSurfaceCreate = true;
        this.mReDrawSurfaceOnce = false;
        this.mCurrentBmp = null;
        this.rotate = 0.0f;
        this.scaleW = 1.0f;
        this.scaleH = 1.0f;
        this.mPageMode = -1;
        this.mEditorMode = -1;
        this.mBackGroundColor = ViewCompat.MEASURED_STATE_MASK;
        this.mVideoBackGroundColor = ViewCompat.MEASURED_STATE_MASK;
        this.model_sequence_time = 0L;
        this.editor_time = 0L;
        this.mPlayFps = 0.0f;
        this.mTextureListener = new TextureView.SurfaceTextureListener() { // from class: X.0vfr
            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                this.a.onSurfaceDestroyed();
                Surface surface = this.a.mSurface;
                if (surface != null) {
                    surface.release();
                    return true;
                }
                return true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
                VEEditor vEEditor = this.a;
                vEEditor.mSurfaceWidth = i;
                vEEditor.mSurfaceHeight = i2;
                vEEditor.updateInitDisplaySize();
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) throws Surface.OutOfResourcesException, IllegalArgumentException {
                VEEditor vEEditor = this.a;
                if (vEEditor.mSurfaceTexture == surfaceTexture) {
                    vEEditor.onSurfaceCreated(vEEditor.mSurface);
                } else {
                    vEEditor.mSurface = new Surface(surfaceTexture);
                    VEEditor vEEditor2 = this.a;
                    vEEditor2.onSurfaceCreated(vEEditor2.mSurface);
                }
                this.a.mSurfaceTexture = surfaceTexture;
            }
        };
        this.mSurfaceCallback = new SurfaceHolder.Callback2() { // from class: X.0vfj
            public AsyncContext _async_context;

            @Override // android.view.SurfaceHolder.Callback2
            public final void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
                C1765120vvP.LIZ("VEEditor", "surfaceRedrawNeeded...");
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceCreated(SurfaceHolder surfaceHolder) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    this.a.onSurfaceCreated(surfaceHolder.getSurface());
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                if (this.a.mIsDestroying.get()) {
                    C1765120vvP.LJIIIIZZ("VEEditor", "surfaceDestroyed, is destroying, just return");
                } else {
                    this.a.onSurfaceDestroyed();
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
                C1765120vvP.LIZ("VEEditor", String.format(Locale.US, "surfaceChanged: pixel format [%d], size [%d, %d]", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)));
                this.a.onSurfaceChanged(i2, i3);
            }
        };
        this.mOpenGLCallback = new InterfaceC1755570vg0() { // from class: X.0vff
            @Override // X.InterfaceC1755570vg0
            public final void LIZLLL(int i) {
            }

            @Override // X.InterfaceC1755570vg0
            public final void LJ(double d) {
            }

            @Override // X.InterfaceC1755570vg0
            public final void LIZ(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onOpenGLDestroy: ret = ");
                sb.append(i);
                C1765120vvP.LIZ("VEEditor", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1755570vg0
            public final void LIZJ(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onOpenGLCreate: ret = ");
                sb.append(i);
                C1765120vvP.LIZ("VEEditor", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1755570vg0
            public final void LIZIZ(double d, int i) throws JSONException {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onOpenGLDrawing: tex = ");
                sb.append(i);
                sb.append(" timeStamp = ");
                sb.append(d);
                C1765120vvP.LJII("VEEditor", StringBuilderCache.release(sb));
                VEEditor vEEditor = this.LIZ;
                if (!vEEditor.mFirstFrameDrawed) {
                    vEEditor.mFirstFrameDrawed = true;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    VEEditor vEEditor2 = this.LIZ;
                    long j2 = vEEditor2.mlFirstFrameWithoutSurfaceTimeMS;
                    if (j2 <= 0) {
                        j2 = jCurrentTimeMillis;
                    }
                    long j22 = vEEditor2.mlFirstPlayTimeMS;
                    if (j22 <= 0) {
                        j22 = vEEditor2.mlFirstSeekTimeMS;
                    }
                    if (j22 == 0 || j22 < vEEditor2.mlInitTimeMS) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onOpenGLDrawAfter time report error, mlFirstPlayTimeMS = ");
                        sb2.append(this.LIZ.mlFirstPlayTimeMS);
                        sb2.append(", mlFirstSeekTimeMS = ");
                        sb2.append(this.LIZ.mlFirstSeekTimeMS);
                        sb2.append(", mlInitTimeMS = ");
                        sb2.append(this.LIZ.mlInitTimeMS);
                        C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb2));
                        j22 = this.LIZ.mlInitTimeMS;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("time_init", j22 - this.LIZ.mlInitTimeMS);
                        jSONObject.put("time_seek", j2 - j22);
                        jSONObject.put("time_waiting_surface", jCurrentTimeMillis - j2);
                        jSONObject.put("time_total", jCurrentTimeMillis - this.LIZ.mlInitTimeMS);
                        jSONObject.put("usage_type", this.LIZ.mUsageType);
                        C1765520vw3.onEvent("vesdk_event_editor_first_frame_draw", jSONObject, "performance");
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("first frame draw cost:");
                        sb3.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb3));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ve.VEEditor$5", "onOpenGLDrawAfter", "org/json/JSONException", ProfileManager.VERSION);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("report first frame json err ");
                        sb4.append(e);
                        C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb4));
                    }
                    C1763970vtY.LJFF(1, jCurrentTimeMillis - this.LIZ.mlInitTimeMS, "te_edit_first_frame_time");
                    if (this.LIZ.mFirstFrameListener != null) {
                        this.LIZ.mFirstFrameListener.LJIILLIIL();
                    }
                }
                VEEditor vEEditor3 = this.LIZ;
                int i2 = vEEditor3.miFrameCount + 1;
                vEEditor3.miFrameCount = i2;
                if (i2 == 30) {
                    vEEditor3.mlCurTimeMS = System.currentTimeMillis();
                    VEEditor vEEditor4 = this.LIZ;
                    if (vEEditor4.mlLastTimeMS != vEEditor4.mlCurTimeMS) {
                        float f = 30000.0f / (r1 - r3);
                        if (VERuntimeConfig.LIZIZ) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("Render FPS = ");
                            sb5.append(f);
                            C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb5));
                        }
                        VEEditor vEEditor5 = this.LIZ;
                        vEEditor5.mlLastTimeMS = vEEditor5.mlCurTimeMS;
                        vEEditor5.miFrameCount = 0;
                    }
                }
            }
        };
        this.mEncoderDataCallback = new C1755630vg6(this);
        this.mGetImageCallback = new InterfaceC1755590vg2() { // from class: X.0vfp
            @Override // X.InterfaceC1755590vg2
            public final int LIZ(byte[] bArr, int i, int i2, int i3, float f) {
                VEEditor vEEditor = this.LIZ;
                InterfaceC730850Seu interfaceC730850Seu = vEEditor.mGetImageListener;
                if (interfaceC730850Seu == null) {
                    return -100;
                }
                if (bArr == null && vEEditor.mMessageHandler != null) {
                    Message message = new Message();
                    message.what = 4117;
                    this.LIZ.mMessageHandler.sendMessage(message);
                    return 0;
                }
                return interfaceC730850Seu.LIZ(bArr, i, i2, i3, f);
            }
        };
        this.mGetSeekFrameCallback = new InterfaceC1755590vg2() { // from class: X.0vfy
            @Override // X.InterfaceC1755590vg2
            public final int LIZ(byte[] bArr, int i, int i2, int i3, float f) {
                InterfaceC730850Seu interfaceC730850Seu = this.LIZ.mGetSeekFrameListener;
                if (interfaceC730850Seu == null) {
                    return -100;
                }
                if (bArr == null) {
                    return -1;
                }
                return interfaceC730850Seu.LIZ(bArr, i, i2, i3, f);
            }
        };
        this.mGetCompileFirstFrameCallback = new C1755640vg7(this);
        this.mMattingCallback = new C1755610vg4(this);
        this.mkeyFrameCallback = new C1755620vg5(this);
        C1768290w0W.LIZ("VEEditor-offscreen-config");
        if (!TextUtils.isEmpty(str)) {
            C1765120vvP.LJI("VEEditor", "VEEditor offscreen");
            this.mVideoEditor = TEInterface.createEngine(vEUserConfig);
            this.mResManager = new VEEditorResManager(str);
            this.mVideoEditor.setOpenGLListeners(this.mOpenGLCallback);
            this.mVideoEditor.setInfoListener(this.mTeCommonInfoCallback);
            this.mVideoEditor.setErrorListener(this.mTeCommonErrorCallback);
            C1763960vtX.LIZJ("iesve_veeditor_offscreen", 1, null);
            enableEffectAmazing(false);
            createWrapperInvokers();
            C1768290w0W.LIZIZ();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("workspace is: ");
        sb.append(str);
        throw new VEException(-100, StringBuilderCache.release(sb));
    }

    public static VEEditor genReverseVideo2(VEEditorResManager vEEditorResManager, VERecordData vERecordData, InterfaceC1755670vgA interfaceC1755670vgA) {
        return genReverseVideo2(vEEditorResManager, vERecordData, -1, -1, interfaceC1755670vgA);
    }

    public static int setDropFrameParam(boolean z, long j, long j2) {
        return TEInterface.setDropFrameParam(z, j, j2);
    }

    public boolean compileOnlyAudio(String str, VEAudioEncodeSettings vEAudioEncodeSettings, VEListener.VEEditorCompileListener vEEditorCompileListener) {
        this.mCompileListener = vEEditorCompileListener;
        return _compileOnlyAudio(str, vEAudioEncodeSettings);
    }

    public int faceCoverClear(int i, String str, boolean z) {
        return this.mVideoEditor.faceCoverClear(i, str, z);
    }

    public int moveClip(int i, int i2, int i3) {
        return moveClip(i, i2, i3, true);
    }

    public int processTouchDownEvent(float f, float f2, VEGestureType vEGestureType) {
        return this.mVideoEditor.processTouchDownEvent(f, f2, vEGestureType);
    }

    public void setImageResizeInfo(int i, int i2, int i3) {
        setImageResizeInfo(i, i2, i3, 0);
    }

    public int updateClipSourceParam(int i, int[] iArr, VEClipSourceParam[] vEClipSourceParamArr) {
        return updateClipSourceParam(i, 0, iArr, vEClipSourceParamArr);
    }

    public int updateClipsTimelineParam(int i, int[] iArr, VEClipTimelineParam[] vEClipTimelineParamArr) {
        return updateClipsTimelineParam(i, 0, iArr, vEClipTimelineParamArr);
    }

    public VEEditor(String str, SurfaceView surfaceView, boolean z) {
        this(str, surfaceView, z, null);
    }

    public int addTimeEffect(int i, int i2, VEBaseFilterParam vEBaseFilterParam) {
        return ((C1755330vfc) this.mWrapperFilter).LIZIZ(i, i2, vEBaseFilterParam);
    }

    public int removeKeyFrameParam(int i, int i2, int i3) {
        int iDeleteKeyFrameParam;
        synchronized (this) {
            iDeleteKeyFrameParam = this.mVideoEditor.deleteKeyFrameParam(i, i2, i3);
        }
        return iDeleteKeyFrameParam;
    }

    public int setTrackDurationType(int i, int i2, int i3) {
        return ((C1755560vfz) this.mWrapperSequence).LIZIZ.setTrackDurationType(i, i2, i3);
    }

    public VEEditor(String str, SurfaceView surfaceView, VEUserConfig vEUserConfig) {
        this(str, surfaceView, true, vEUserConfig);
    }

    public int addInfoStickerWithInitInfo(String str, String[] strArr, String str2) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "addInfoStickerWithInitInfo STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJII();
    }

    public int addTrackFilter(int i, int i2, VEBaseFilterParam vEBaseFilterParam) {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        return c1755330vfc.LIZJ(i, i2, vEBaseFilterParam, 0, c1755330vfc.LIZ.getOutPoint());
    }

    public boolean compile(String str, String str2, VEVideoEncodeSettings vEVideoEncodeSettings) {
        this.mCompileListener = null;
        boolean z_compile = _compile(str, str2, vEVideoEncodeSettings, VEAudioEncodeSettings.DEFAULT);
        if (!z_compile) {
            C1765120vvP.LIZJ("VEEditor", "_compile failed");
        }
        return z_compile;
    }

    public int initMV(String str, String[] strArr, String[] strArr2) {
        InterfaceC1755380vfh interfaceC1755380vfh = this.mWrapperMV;
        if (interfaceC1755380vfh == null) {
            C1765120vvP.LIZJ("VEEditor", "MV IS NOT SUPPORT !!!");
            return -900;
        }
        return interfaceC1755380vfh.LIZLLL();
    }

    public int processTouchUpEvent(float f, float f2, VEGestureType vEGestureType) {
        if (this.mSurfaceWidth != 0 && this.mSurfaceHeight != 0) {
            return this.mVideoEditor.processTouchUpEvent(f, f2, vEGestureType);
        }
        return -105;
    }

    public int setEffectFontPath(int i, String str, int i2) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "setEffectFontPath STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJIII();
    }

    public int setEffectHDRFilter(int i, String str, float f) {
        return ((C1755330vfc) this.mWrapperFilter).LJIIIZ(i, str, f);
    }

    public int setExternalAlgorithmResult(String str, String str2, String str3) {
        InterfaceC1755380vfh interfaceC1755380vfh = this.mWrapperMV;
        if (interfaceC1755380vfh == null) {
            C1765120vvP.LIZJ("VEEditor", "MV IS NOT SUPPORT !!!");
            return -900;
        }
        return interfaceC1755380vfh.LJFF();
    }

    public int setInfoStickerFlip(int i, boolean z, boolean z2) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "setInfoStickerFlip STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJZZI();
    }

    public int setInfoStickerPosition(int i, float f, float f2) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "setInfoStickerPosition STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJIIZ();
    }

    public int setInfoStickerTime(int i, int i2, int i3) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "setInfoStickerTime STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJLJLI();
    }

    public int setSrtInfo(int i, int i2, String str) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "setSrtInfo STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJJJJL();
    }

    public int setSrtInitialPosition(int i, float f, float f2) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "setSrtInitialPosition STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJIILL();
    }

    public int setTimeRange(int i, int i2, SET_RANGE_MODE set_range_mode) {
        int timeRange;
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        synchronized (c1755560vfz.LIZ) {
            timeRange = c1755560vfz.LIZIZ.setTimeRange(i, i2, set_range_mode.getValue());
        }
        return timeRange;
    }

    public int updateMVBackgroundAudioTrack(String str, int i, int i2) {
        InterfaceC1755380vfh interfaceC1755380vfh = this.mWrapperMV;
        if (interfaceC1755380vfh == null) {
            C1765120vvP.LIZJ("VEEditor", "MV IS NOT SUPPORT !!!");
            return -900;
        }
        return interfaceC1755380vfh.LJIILIIL();
    }

    public int updateMVBackgroundAudioTrack2(String str, int i, int i2) {
        InterfaceC1755380vfh interfaceC1755380vfh = this.mWrapperMV;
        if (interfaceC1755380vfh == null) {
            C1765120vvP.LIZJ("VEEditor", "MV IS NOT SUPPORT !!!");
            return -900;
        }
        return interfaceC1755380vfh.LJIIIZ();
    }

    public int updateMVResources(String str, String[] strArr, String[] strArr2) {
        InterfaceC1755380vfh interfaceC1755380vfh = this.mWrapperMV;
        if (interfaceC1755380vfh == null) {
            C1765120vvP.LIZJ("VEEditor", "MV IS NOT SUPPORT !!!");
            return -900;
        }
        return interfaceC1755380vfh.LJIILLIIL();
    }

    public int updateMVResourcesRecreateEngine(String str, String[] strArr, String[] strArr2) {
        InterfaceC1755380vfh interfaceC1755380vfh = this.mWrapperMV;
        if (interfaceC1755380vfh == null) {
            C1765120vvP.LIZJ("VEEditor", "MV IS NOT SUPPORT !!!");
            return -900;
        }
        return interfaceC1755380vfh.LIZ();
    }

    public static int setImageBufferLimit(int i, int i2, int i3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setImageBufferLimit: ");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        sb.append(", ");
        sb.append(i3);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        return TEInterface.setImageBufferLimit(i, i2, i3);
    }

    public int appendComposerNodesWithTag(String[] strArr, int i, String[] strArr2) {
        int effectParams;
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        synchronized (c1755330vfc.LIZ) {
            VEEffectParams vEEffectParams = new VEEffectParams();
            vEEffectParams.TYPE = VEEffectParams.EFFECT_TYPE_APPEND_COMPOSER_WITH_TAG;
            vEEffectParams.intValueOne = i;
            vEEffectParams.stringArrayOne = new ArrayList<>(Arrays.asList(strArr));
            vEEffectParams.stringArrayTwo = new ArrayList<>(Arrays.asList(strArr2));
            C1765120vvP.LJIIIIZZ("VEEditor_VEFilterInvoker", "appendComposerNodes...");
            effectParams = c1755330vfc.LIZIZ.setEffectParams(vEEffectParams);
        }
        return effectParams;
    }

    public int[] checkComposerNodeExclusion(String str, String str2, String str3) {
        if (str != null && str3 != null) {
            C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
            c1755330vfc.getClass();
            return c1755330vfc.LIZIZ.checkComposerNodeExclusion(str, str2, str3);
        }
        return new int[]{-1, 0};
    }

    public float getVolume(int i, int i2, int i3) {
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        c1755560vfz.getClass();
        C1765120vvP.LJIIIIZZ("VEEditor_VESequenceInvoker", "getVolume...");
        if (i3 >= 0 && i3 <= c1755560vfz.LIZIZ.getDuration()) {
            return c1755560vfz.LIZIZ.getTrackVolume(i2, c1755560vfz.LIZ.getTrackIndexManager().LIZIZ(1, i), i3);
        }
        return -100.0f;
    }

    public int reloadComposerNodesWithTag(String[] strArr, int i, String[] strArr2) {
        int effectParams;
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        synchronized (c1755330vfc.LIZ) {
            VEEffectParams vEEffectParams = new VEEffectParams();
            vEEffectParams.TYPE = VEEffectParams.EFFECT_TYPE_RELOAD_COMPOSER_WITH_TAG;
            vEEffectParams.intValueOne = i;
            vEEffectParams.stringArrayOne = new ArrayList<>(Arrays.asList(strArr));
            vEEffectParams.stringArrayTwo = new ArrayList<>(Arrays.asList(strArr2));
            C1765120vvP.LJIIIIZZ("VEEditor_VEFilterInvoker", "reloadComposerNodes...");
            effectParams = c1755330vfc.LIZIZ.setEffectParams(vEEffectParams);
        }
        return effectParams;
    }

    public int setComposerNodesWithTag(String[] strArr, int i, String[] strArr2) {
        int effectParams;
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        synchronized (c1755330vfc.LIZ) {
            VEEffectParams vEEffectParams = new VEEffectParams();
            vEEffectParams.TYPE = VEEffectParams.EFFECT_TYPE_SET_COMPOSER_WITH_TAG;
            vEEffectParams.intValueOne = i;
            vEEffectParams.stringArrayOne = new ArrayList<>(Arrays.asList(strArr));
            vEEffectParams.stringArrayTwo = new ArrayList<>(Arrays.asList(strArr2));
            C1765120vvP.LJIIIIZZ("VEEditor_VEFilterInvoker", "setComposerNodesWithTag...");
            effectParams = c1755330vfc.LIZIZ.setEffectParams(vEEffectParams);
        }
        return effectParams;
    }

    public int setTrackFilterEnable(int i, boolean z, boolean z2) {
        int trackFilterEnable;
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        synchronized (c1755330vfc.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setTrackFilterEnable... ");
            sb.append(i);
            sb.append(", ");
            sb.append(z);
            sb.append(", ");
            sb.append(z2);
            C1765120vvP.LJI("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
            trackFilterEnable = c1755330vfc.LIZIZ.setTrackFilterEnable(i, z, z2);
        }
        return trackFilterEnable;
    }

    public int updateAICutOutClipParam(int i, int i2, VEAICutOutClipParam vEAICutOutClipParam) {
        int iUpdateAICutOutClipParam;
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        synchronized (c1755330vfc.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addAIProcessFilter... ");
            sb.append(i);
            sb.append(", ");
            sb.append(i2);
            C1765120vvP.LJI("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
            iUpdateAICutOutClipParam = c1755330vfc.LIZIZ.updateAICutOutClipParam(c1755330vfc.LIZ.getTrackIndexManager().LIZIZ(2, i), i2, vEAICutOutClipParam);
        }
        return iUpdateAICutOutClipParam;
    }

    public int updateComposerNode(String str, String str2, float f) {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        synchronized (c1755330vfc.LIZ) {
            C1765120vvP.LJIIIIZZ("VEEditor_VEFilterInvoker", "updateComposerNode");
            int iUpdateComposerNode = c1755330vfc.LIZIZ.updateComposerNode(str, str2, f);
            if (iUpdateComposerNode != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateComposerNode failed, ret = ");
                sb.append(iUpdateComposerNode);
                C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
                return iUpdateComposerNode;
            }
            return iUpdateComposerNode;
        }
    }

    public int updateTrackFilterTime(int i, int i2, int i3) {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        c1755330vfc.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateTrackFilterTime, filterIndex: ");
        sb.append(i);
        sb.append(", sequenceIn: ");
        sb.append(i2);
        sb.append(", sequenceOut: ");
        sb.append(i3);
        C1765120vvP.LJI("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
        return c1755330vfc.LIZIZ.updateFilterTime(-1, i, i2, i3);
    }

    private boolean _concatShootVideo(String str, String[] strArr, long[] jArr) {
        boolean zBooleanValue;
        synchronized (this) {
            if (this.mInitSuccess) {
                if (this.mVideoEditor.getNativeHandler() == 0) {
                    return false;
                }
                VEConfigCenter.ValuePkt value = VEConfigCenter.getInstance().getValue("video_duration_opt");
                if (value != null && value.getValue() != null && (value.getValue() instanceof Boolean)) {
                    zBooleanValue = ((Boolean) value.getValue()).booleanValue();
                } else {
                    zBooleanValue = false;
                }
                int iConcatShootVideo = this.mVideoEditor.concatShootVideo(str, strArr, jArr, zBooleanValue);
                if (iConcatShootVideo != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("concatShootVideo failed = ret: ");
                    sb.append(iConcatShootVideo);
                    C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb));
                    return false;
                }
                return true;
            }
            throw new VEException(-105, "Make sure the initialization is successful before coding!!!");
        }
    }

    public static LoudnessDetectResult[] detectAudioLoudness(String[] strArr, int[] iArr, int[] iArr2) {
        int length;
        int length2;
        int length3 = 0;
        if (strArr == null) {
            length = 0;
        } else {
            length = strArr.length;
        }
        if (iArr == null) {
            length2 = 0;
        } else {
            length2 = iArr.length;
        }
        if (iArr2 != null) {
            length3 = iArr2.length;
        }
        if (length <= 0 || length2 != length3 || (length2 > 0 && length2 != length)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("detectAudioLoudness invalid param, audioPathLength:");
            sb.append(length);
            sb.append(" trimInLength: ");
            sb.append(length2);
            sb.append(", trimOutLength: ");
            sb.append(length3);
            C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb));
            return null;
        }
        return TEInterface.detectAudioLoudness(strArr, iArr, iArr2);
    }

    public int[] addCherEffect(int i, int i2, VECherEffectParam vECherEffectParam) {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        c1755330vfc.getClass();
        int length = vECherEffectParam.getMatrix().length;
        int[] iArr = new int[length];
        int[] iArr2 = new int[length];
        int[] iArr3 = new int[length];
        String[] strArr = new String[length];
        int[] iArr4 = new int[length];
        int[] iArr5 = new int[length];
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = i;
            iArr2[i3] = i2;
            strArr[i3] = "audio chereffect";
            iArr3[i3] = 1;
            int i4 = i3 * 2;
            iArr4[i3] = (int) vECherEffectParam.getDuration()[i4];
            iArr5[i3] = (int) vECherEffectParam.getDuration()[i4 + 1];
        }
        int[] iArrAddFilters = c1755330vfc.LIZIZ.addFilters(iArr, strArr, iArr4, iArr5, iArr2, iArr3);
        for (int i5 = 0; i5 < length; i5++) {
            c1755330vfc.LIZIZ.setFilterParam(iArrAddFilters[i5], "cher_matrix", vECherEffectParam.getMatrix()[i5]);
        }
        return iArrAddFilters;
    }

    public int[] addFilterEffects(int[] iArr, int[] iArr2, String[] strArr) {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        c1755330vfc.getClass();
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            int i2 = iArr[i];
            if (i2 < 0 || i2 > c1755330vfc.LIZIZ.getDuration() || TextUtils.isEmpty(strArr[i])) {
                return new int[]{-100};
            }
        }
        int[] iArr3 = new int[length];
        int[] iArr4 = new int[length];
        for (int i3 = 0; i3 < length; i3++) {
            iArr3[i3] = 0;
            iArr4[i3] = 0;
        }
        int length2 = strArr.length;
        String[] strArr2 = new String[length2];
        for (int i4 = 0; i4 < length2; i4++) {
            strArr2[i4] = "";
        }
        return c1755330vfc.LIZ(iArr, iArr2, strArr, iArr3, iArr4, strArr2);
    }

    public VESize[] genVideoTrackSizeFromPath(String[] strArr, String[] strArr2, List<VESize> list) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr2) {
            int i = 0;
            while (true) {
                if (i >= strArr.length) {
                    break;
                }
                if (str.equals(strArr[i])) {
                    arrayList.add(list.get(i));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strArr[i]);
                    sb.append("... (");
                    sb.append(list.get(i).width);
                    sb.append(", ");
                    sb.append(list.get(i).height);
                    sb.append(")");
                    C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb));
                    break;
                }
                i++;
            }
        }
        return (VESize[]) arrayList.toArray(new VESize[0]);
    }

    public String getClipFileInfoString(int i, int i2, int i3) {
        String clipInfoString;
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        synchronized (c1755560vfz.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getClipFileInfoString... ");
            sb.append(i);
            sb.append(", ");
            sb.append(i2);
            sb.append(", ");
            sb.append(i3);
            C1765120vvP.LJI("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb));
            clipInfoString = c1755560vfz.LIZIZ.getClipInfoString(i, i2, i3);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getClipFileInfoString result ");
            sb2.append(clipInfoString);
            C1765120vvP.LJI("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb2));
        }
        return clipInfoString;
    }

    public int replaceOnlyAudioClip(int i, VEClipSourceParam vEClipSourceParam, VEClipTimelineParam vEClipTimelineParam) {
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        synchronized (c1755560vfz.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("replaceAudioClip, clipIndex:");
            sb.append(i);
            C1765120vvP.LJI("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb));
            c1755560vfz.LIZIZ.stop();
            int iReplaceClip = c1755560vfz.LIZIZ.replaceClip(1, i, vEClipSourceParam, vEClipTimelineParam);
            if (iReplaceClip < 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("replaceClip failed, ret = ");
                sb2.append(iReplaceClip);
                C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb2));
                return iReplaceClip;
            }
            c1755560vfz.LIZ.setMasterTrackIndex(0);
            TEInterface tEInterface = c1755560vfz.LIZIZ;
            tEInterface.setTimeRange(0, tEInterface.getDuration(), 1);
            int iPrepareWithCallback = c1755560vfz.LIZ.prepareWithCallback(3);
            if (iPrepareWithCallback != 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Prepare Engine failed, ret = ");
                sb3.append(iPrepareWithCallback);
                C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb3));
                return iPrepareWithCallback;
            }
            return 0;
        }
    }

    public int seek(int i, SEEK_MODE seek_mode, InterfaceC730860Sev interfaceC730860Sev) {
        int iSeek;
        synchronized (this) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("seek with cb... ");
            sb.append(i);
            sb.append(" flags ");
            sb.append(seek_mode);
            C1765120vvP.LJIIIIZZ("VEEditor", StringBuilderCache.release(sb));
            if ((seek_mode.getValue() & SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek.getValue()) != 0) {
                this.mSeekListener = interfaceC730860Sev;
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.mlLastSeekTimeMS = jCurrentTimeMillis;
                if (this.mlFirstSeekTimeMS == 0) {
                    this.mlFirstSeekTimeMS = jCurrentTimeMillis;
                }
            }
            iSeek = this.mVideoEditor.seek(i, this.mSurfaceWidth, this.mSurfaceHeight, seek_mode.getValue());
            if (iSeek != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("seek failed, result = ");
                sb2.append(iSeek);
                C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb2));
                this.mSeekListener = null;
            }
        }
        return iSeek;
    }

    public int setColorFilter(String str, String str2, float f) {
        return ((C1755330vfc) this.mWrapperFilter).LJIIIIZZ(str, str2, f, 0.0f, true);
    }

    public int setEffectCacheInt(int i, String str, int i2) {
        int effectCacheInt;
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        synchronized (c1755330vfc.LIZ) {
            effectCacheInt = c1755330vfc.LIZIZ.setEffectCacheInt(str, i2);
            if (effectCacheInt != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setEffectCacheInt failed, ret = ");
                sb.append(effectCacheInt);
                C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
            }
            c1755330vfc.LIZIZ.setFilterParam(i, "effect cache int key", str);
            TEInterface tEInterface = c1755330vfc.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(i2);
            sb2.append("");
            tEInterface.setFilterParam(i, "effect cache int value", StringBuilderCache.release(sb2));
        }
        return effectCacheInt;
    }

    public int setFileRotate(int i, int i2, ROTATE_DEGREE rotate_degree) {
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        c1755560vfz.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setFileRotate...");
        sb.append(i);
        sb.append(" ");
        sb.append(i2);
        sb.append(" ");
        sb.append(rotate_degree);
        C1765120vvP.LJI("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb));
        TEInterface tEInterface = c1755560vfz.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("");
        sb2.append(rotate_degree.ordinal());
        return tEInterface.setClipAttr(0, i, i2, "clip rotate", StringBuilderCache.release(sb2));
    }

    public int setScaleMode(SCALE_MODE scale_mode, float f, float f2) {
        if (this.mIsDestroying.get()) {
            C1765120vvP.LJIIIIZZ("VEEditor", "set scale mode failed,is destroying, just return");
            return 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setScaleMode... mode:");
        sb.append(scale_mode);
        sb.append(", x = ");
        sb.append(f);
        sb.append(", y = ");
        sb.append(f2);
        C1765120vvP.LJIIIIZZ("VEEditor", StringBuilderCache.release(sb));
        switch (C1756080vgp.LIZ[scale_mode.ordinal()]) {
            case 1:
                this.mVideoEditor.setResizer(2, f, f2);
                break;
            case 2:
                this.mVideoEditor.setResizer(1, f, f2);
                break;
            case 3:
                this.mVideoEditor.setResizer(3, f, f2);
                break;
            case 4:
                this.mVideoEditor.setResizer(4, f, f2);
                break;
            case 5:
                this.mVideoEditor.setResizer(5, f, f2);
                break;
            case 6:
                this.mVideoEditor.setResizer(6, f, f2);
                break;
        }
        return 0;
    }

    public boolean setVolume(int i, int i2, float f) {
        boolean trackVolume;
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        synchronized (c1755560vfz.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setVolume... index:");
            sb.append(i);
            sb.append(" type:");
            sb.append(i2);
            sb.append(" volume:");
            sb.append(f);
            C1765120vvP.LJIIIIZZ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb));
            trackVolume = c1755560vfz.LIZIZ.setTrackVolume(i2, c1755560vfz.LIZ.getTrackIndexManager().LIZIZ(1, i), f);
        }
        return trackVolume;
    }

    public int updateTrackClipFilter(int i, int i2, VEBaseFilterParam vEBaseFilterParam) {
        int iUpdateFilterParam;
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        synchronized (c1755330vfc.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateClipFilterParam, clipIndex:");
            sb.append(i);
            sb.append(",filterIndex:");
            sb.append(i2);
            C1765120vvP.LIZ("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
            int i3 = -1;
            if (vEBaseFilterParam.filterType == 1) {
                TEAudioEffectInterface tEAudioEffectInterface = c1755330vfc.LIZJ;
                if (tEAudioEffectInterface == null) {
                    C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", "DON'T SUPPORT AUDIO EFFECT!");
                    return -1;
                }
                iUpdateFilterParam = tEAudioEffectInterface.updateAudioFilterParam(i, i2, vEBaseFilterParam);
            } else {
                iUpdateFilterParam = c1755330vfc.LIZIZ.updateFilterParam(i, i2, vEBaseFilterParam);
            }
            if (iUpdateFilterParam >= 0) {
                i3 = 0;
            }
            return i3;
        }
    }

    public int updateVideoClips(String[] strArr, int[] iArr, int[] iArr2) {
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        synchronized (c1755560vfz.LIZ) {
            C1765120vvP.LJI("VEEditor_VESequenceInvoker", "update video clips reinit...");
            c1755560vfz.LIZIZ.stop();
            c1755560vfz.LIZ.setMusicSRTEffectFilterIndex(-1);
            c1755560vfz.LIZIZ.updateScene(strArr, iArr, iArr2);
            c1755560vfz.LIZ.getResManager().mVideoPaths = strArr;
            c1755560vfz.LIZ.setMasterTrackIndex(0);
            c1755560vfz.LIZIZ.createTimeline();
            int iPrepareEngine = c1755560vfz.LIZIZ.prepareEngine(0);
            if (iPrepareEngine != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Prepare Engine failed, ret = ");
                sb.append(iPrepareEngine);
                C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb));
                return iPrepareEngine;
            }
            c1755560vfz.LIZ.seek(0, SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek);
            return 0;
        }
    }

    public int addClipAuxiliaryParam(int i, int i2, VEClipAuxiliaryParam[] vEClipAuxiliaryParamArr) {
        int iLIZIZ;
        int iAddClipAuxiliaryParam;
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        c1755560vfz.getClass();
        if ((i == 1 || i == 0) && i2 >= 0) {
            if (vEClipAuxiliaryParamArr != null && vEClipAuxiliaryParamArr.length > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addClipAuxiliaryParam, trackType: ");
                sb.append(i);
                sb.append(", trackIndex: ");
                sb.append(i2);
                sb.append(", auxiliaryParamArray size: ");
                sb.append(vEClipAuxiliaryParamArr.length);
                C1765120vvP.LJI("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb));
                synchronized (c1755560vfz.LIZ) {
                    if (i == 1) {
                        iLIZIZ = c1755560vfz.LIZ.getTrackIndexManager().LIZIZ(1, i2);
                    } else {
                        iLIZIZ = c1755560vfz.LIZ.getTrackIndexManager().LIZIZ(2, i2);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("addClipAuxiliaryParam, trackIndex: ");
                    sb2.append(i2);
                    sb2.append(", nativeTrackType: ");
                    sb2.append(iLIZIZ);
                    C1765120vvP.LJI("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb2));
                    iAddClipAuxiliaryParam = c1755560vfz.LIZIZ.addClipAuxiliaryParam(i, iLIZIZ, vEClipAuxiliaryParamArr);
                }
                return iAddClipAuxiliaryParam;
            }
            C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", "addClipAuxiliaryParam, auxiliaryParamArray is empty");
            return -100;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("addClipAuxiliaryParam, invalid trackType: ");
        sb3.append(i);
        sb3.append(", trackIndex: ");
        sb3.append(i2);
        C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb3));
        return -100;
    }

    public int[] addFilterEffectsWithTagSync(int[] iArr, int[] iArr2, VEEffectFilterParam[] vEEffectFilterParamArr) {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        c1755330vfc.getClass();
        if (vEEffectFilterParamArr != null && iArr != null && iArr2 != null && vEEffectFilterParamArr.length == iArr.length && iArr.length == iArr2.length) {
            int length = iArr.length;
            int[] iArr3 = new int[length];
            int[] iArr4 = new int[length];
            int[] iArr5 = new int[length];
            String[] strArr = new String[length];
            for (int i = 0; i < length; i++) {
                c1755330vfc.LIZ.getBusinessManager().getClass();
                iArr3[i] = 0;
                iArr4[i] = 0;
                strArr[i] = "filter effect";
                iArr5[i] = 8;
            }
            int[] iArrAddFilters = c1755330vfc.LIZIZ.addFilters(iArr3, strArr, iArr, iArr2, iArr4, iArr5);
            if (length != iArrAddFilters.length) {
                int[] iArr6 = new int[length];
                Arrays.fill(iArr6, -1);
                return iArr6;
            }
            for (int i2 = 0; i2 < length; i2++) {
                c1755330vfc.LIZIZ.setFilterParam(iArrAddFilters[i2], "effectStickAndComposer", vEEffectFilterParamArr[i2]);
                C0IPX c0ipx = new C0IPX();
                c0ipx.LIZ = vEEffectFilterParamArr[i2].effectPath;
                int i3 = iArr[i2];
                c0ipx.LIZIZ = i3;
                c0ipx.LIZJ = iArr2[i2] - i3;
                c1755330vfc.LIZ.getTEMonitorFilterMgr().LIZ(iArrAddFilters[i2], c0ipx);
            }
            return iArrAddFilters;
        }
        C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", "addFilterEffectsWithTagSync param is invalid");
        return null;
    }

    public boolean compileSingleImage(String str, VEVideoEncodeSettings vEVideoEncodeSettings, VEListener.VEEditorCompileListener vEEditorCompileListener) {
        this.mCompileListener = vEEditorCompileListener;
        synchronized (this) {
            if (this.mInitSuccess) {
                if (this.mVideoEditor.getNativeHandler() != 0 && !TextUtils.isEmpty(str)) {
                    int iLastIndexOf = str.lastIndexOf(".");
                    if (iLastIndexOf != -1) {
                        this.mVideoEditor.stop();
                        if (vEVideoEncodeSettings.getCompileType() == VEVideoEncodeSettings.COMPILE_TYPE.COMPILE_TYPE_WEBP) {
                            this.mVideoEditor.setCompileType(256);
                        } else if (vEVideoEncodeSettings.getCompileType() == VEVideoEncodeSettings.COMPILE_TYPE.COMPILE_TYPE_JPEG) {
                            this.mVideoEditor.setCompileType(64);
                        } else if (vEVideoEncodeSettings.getCompileType() == VEVideoEncodeSettings.COMPILE_TYPE.COMPILE_TYPE_PNG) {
                            this.mVideoEditor.setCompileType(128);
                        }
                        this.mCompileType = str.substring(iLastIndexOf + 1);
                        this.mVideoEditor.setResizer(vEVideoEncodeSettings.getResizeMode(), vEVideoEncodeSettings.getResizeX(), vEVideoEncodeSettings.getResizeY());
                        this.mVideoEditor.setEngineCompilePath(str, null);
                        this.mVideoEditor.setWidthHeight(vEVideoEncodeSettings.getVideoRes().width, vEVideoEncodeSettings.getVideoRes().height);
                        this.mVideoEditor.setImageCompileQuality(vEVideoEncodeSettings.image_compile_quality);
                        this.mVideoEditor.prepareEngine(1);
                        this.mVideoEditor.start();
                        return true;
                    }
                    throw new VEException(-105, "Compile single image outPath should contains *.png/*.jpg suffix!!!");
                }
                return false;
            }
            throw new VEException(-105, "Make sure the initialization is successful before coding!!!");
        }
    }

    public Bitmap getCurrDisplayImage(int i, VEQualityScoreType vEQualityScoreType, String str) {
        int i2;
        C1765120vvP.LJI("VEEditor", "getCurrDisplayImage... width:" + i);
        synchronized (this) {
            VESize videoResolution = getVideoResolution();
            int i3 = videoResolution.width;
            if (i3 == 0 || (i2 = videoResolution.height) == 0) {
                return null;
            }
            if (i <= 0 || i >= i3) {
                i = i3;
            } else {
                i2 = (i2 * i) / i3;
            }
            if (i % 2 == 1) {
                i++;
            }
            if (i2 % 2 == 1) {
                i2++;
            }
            try {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                int displayImage = this.mVideoEditor.getDisplayImage(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, vEQualityScoreType, str);
                if (displayImage != 0) {
                    C1765120vvP.LIZJ("VEEditor", "getDisplayImage failed " + displayImage);
                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null && !bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.isRecycled()) {
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                    }
                    return null;
                }
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ve.VEEditor", "getCurrDisplayImage", "java/lang/Exception", ProfileManager.VERSION);
                C1765120vvP.LIZJ("VEEditor", "getDisplayImage createBitmap failed " + e.getMessage());
                return null;
            }
        }
    }

    public Bitmap getSingleTrackProcessedImage(int i, int i2, int i3) {
        synchronized (this) {
            C1765120vvP.LJI("VEEditor", "getSingleTrackProcessedImage... width:" + i + ",height:" + i2 + ",trackIndex:" + i3);
            if (i3 < 0) {
                return null;
            }
            try {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                int singleTrackProcessedImage = this.mVideoEditor.getSingleTrackProcessedImage(this.mTrackIndexManager.LIZIZ(2, i3), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                VEState state = getState();
                if (state != VEState.PAUSED && state != VEState.STARTED && state != VEState.SEEKING) {
                    C1765120vvP.LIZJ("VEEditor", "getSingleTrackProcessedImage createBitmap failed for invalid engine state:" + state);
                    return null;
                }
                if (singleTrackProcessedImage != 0) {
                    C1765120vvP.LIZJ("VEEditor", "getSingleTrackProcessedImage failed " + singleTrackProcessedImage);
                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null && !bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.isRecycled()) {
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                    }
                    return null;
                }
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ve.VEEditor", "getSingleTrackProcessedImage", "java/lang/Exception", ProfileManager.VERSION);
                C1765120vvP.LIZJ("VEEditor", "getSingleTrackProcessedImage createBitmap failed " + e.getMessage());
                return null;
            }
        }
    }

    public int seekWithResult(int i, int i2, InterfaceC730850Seu interfaceC730850Seu) {
        int i3;
        synchronized (this) {
            this.mGetSeekFrameListener = interfaceC730850Seu;
            this.mVideoEditor.setSeekFrameCallback(this.mGetSeekFrameCallback);
            int i4 = -1;
            if (i2 > 0) {
                VESize videoResolution = getVideoResolution();
                int i5 = videoResolution.width;
                if (i5 == 0 || (i3 = videoResolution.height) == 0) {
                    return -1;
                }
                if (i2 >= i5) {
                    i2 = i5;
                } else {
                    i3 = (i3 * i2) / i5;
                }
                if (i2 % 2 == 1) {
                    i2++;
                }
                i4 = i2;
                if (i3 % 2 == 1) {
                    i3++;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("seekWithResult... ");
                sb.append(i);
                sb.append(", (");
                sb.append(i4);
                sb.append(", ");
                sb.append(i3);
                sb.append(")");
                C1765120vvP.LJIIIIZZ("VEEditor", StringBuilderCache.release(sb));
            } else {
                i3 = -1;
            }
            int iSeekWithResult = this.mVideoEditor.seekWithResult(i, i4, i3);
            if (iSeekWithResult != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("seek failed, result = ");
                sb2.append(iSeekWithResult);
                C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb2));
                this.mGetSeekFrameListener = null;
            }
            return iSeekWithResult;
        }
    }

    public int setInOut(int i, int i2, SET_RANGE_MODE set_range_mode) {
        int iPrepareEngine;
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        synchronized (c1755560vfz.LIZ) {
            C1755910vgY c1755910vgY = new C1755910vgY();
            c1755910vgY.LIZIZ(i2 - i, "iesve_veeditor_cut_duration");
            C1763960vtX.LIZJ("iesve_veeditor_cut_duration", 1, c1755910vgY);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setInOut... ");
            sb.append(i);
            sb.append(" ");
            sb.append(i2);
            sb.append(" mode ");
            sb.append(set_range_mode.getValue());
            C1765120vvP.LJI("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb));
            c1755560vfz.LIZIZ.stop();
            c1755560vfz.LIZIZ.setTimeRange(i, i2, set_range_mode.getValue());
            iPrepareEngine = c1755560vfz.LIZIZ.prepareEngine(0);
        }
        return iPrepareEngine;
    }

    public int updateSceneTime(VETimelineParams vETimelineParams, int i, int i2) {
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        c1755560vfz.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateSceneTime with start/end time");
        sb.append(vETimelineParams.toString());
        sb.append(" startTime: ");
        sb.append(i);
        sb.append(" endTime: ");
        sb.append(i2);
        C1765120vvP.LJIIIIZZ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb));
        synchronized (c1755560vfz.LIZ) {
            c1755560vfz.LIZIZ.stop();
            int iUpdateSenceTime = c1755560vfz.LIZIZ.updateSenceTime(vETimelineParams);
            if (iUpdateSenceTime < 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("updateSceneTime failed, ret = ");
                sb2.append(iUpdateSenceTime);
                C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb2));
                return iUpdateSenceTime;
            }
            c1755560vfz.LIZ.setMasterTrackIndex(0);
            c1755560vfz.LIZIZ.setTimeRange(i, i2, 0);
            int iPrepareEngine = c1755560vfz.LIZIZ.prepareEngine(0);
            if (iPrepareEngine != 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Prepare Engine failed, ret = ");
                sb3.append(iPrepareEngine);
                C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb3));
                return iPrepareEngine;
            }
            return 0;
        }
    }

    public int init(VERecordData vERecordData, boolean z, boolean z2) {
        String[] strArr;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.mRecordData = vERecordData;
        if (z) {
            if (vERecordData.concatVideo.isEmpty()) {
                C1765120vvP.LIZJ("VEEditor", "Merged video file path unconfigured!");
                return -100;
            }
            TETrackIndexManager tETrackIndexManager = this.mTrackIndexManager;
            tETrackIndexManager.LIZ = -1;
            tETrackIndexManager.LIZIZ = -1;
            ((ArrayList) tETrackIndexManager.LIZJ).clear();
            ((ArrayList) tETrackIndexManager.LIZLLL).clear();
            ((C1755330vfc) this.mWrapperFilter).LJIIIIZZ = null;
            this.mVideoEditor.clearFilter();
            String[] strArr2 = {vERecordData.concatVideo};
            if (vERecordData.isUseMusic()) {
                strArr = null;
            } else {
                strArr = new String[]{vERecordData.concatAudio};
            }
            return init(strArr2, null, strArr, VIDEO_RATIO.VIDEO_OUT_RATIO_ORIGINAL);
        }
        int size = vERecordData.getSegmentData().size();
        String[] strArr3 = new String[size];
        String[] strArr4 = new String[size];
        int[] iArr = new int[size];
        int[] iArr2 = new int[size];
        int[] iArr3 = new int[size];
        int[] iArr4 = new int[size];
        float[] fArr = new float[size];
        float[] fArr2 = new float[size];
        ROTATE_DEGREE[] rotate_degreeArr = new ROTATE_DEGREE[size];
        int i = 0;
        for (VERecordData.VERecordSegmentData vERecordSegmentData : vERecordData.getSegmentData()) {
            if (vERecordSegmentData.mEnable) {
                strArr3[i] = vERecordSegmentData.mVideo;
                strArr4[i] = vERecordSegmentData.mAudio;
                iArr[i] = (int) (vERecordSegmentData.getCutTrimIn() / 1000);
                iArr2[i] = (int) (vERecordSegmentData.getCutTrimOut() / 1000);
                float f = vERecordSegmentData.mSpeed;
                if (f == 0.0f) {
                    f = 1.0f;
                }
                fArr[i] = f;
                float f2 = vERecordSegmentData.mVideoSpeed;
                if (f2 == 0.0f) {
                    f2 = 1.0f;
                }
                fArr2[i] = f2;
                rotate_degreeArr[i] = vERecordSegmentData.mRotate;
                if (vERecordSegmentData.mWithNoSpeedBoth) {
                    iArr3[i] = (int) (iArr[i] * 1.0f);
                    iArr4[i] = (int) (iArr2[i] * 1.0f);
                } else {
                    float f3 = iArr[i];
                    float f4 = fArr[i];
                    iArr3[i] = (int) (f3 * f4);
                    iArr4[i] = (int) (iArr2[i] * f4);
                }
                i++;
            }
        }
        if (i == 0) {
            C1765120vvP.LIZJ("VEEditor", "There are no valid clips!");
            return -100;
        }
        String[] strArr5 = (String[]) Arrays.copyOf(strArr3, i);
        String[] strArr6 = (String[]) Arrays.copyOf(strArr4, i);
        int[] iArrCopyOf = Arrays.copyOf(iArr, i);
        int[] iArrCopyOf2 = Arrays.copyOf(iArr2, i);
        int[] iArrCopyOf3 = Arrays.copyOf(iArr3, i);
        int[] iArrCopyOf4 = Arrays.copyOf(iArr4, i);
        float[] fArrCopyOf = Arrays.copyOf(fArr, i);
        float[] fArrCopyOf2 = Arrays.copyOf(fArr2, i);
        ROTATE_DEGREE[] rotate_degreeArr2 = (ROTATE_DEGREE[]) Arrays.copyOf(rotate_degreeArr, i);
        ((C1755330vfc) this.mWrapperFilter).LJIIIIZZ = null;
        this.mVideoEditor.clearFilter();
        TETrackIndexManager tETrackIndexManager2 = this.mTrackIndexManager;
        tETrackIndexManager2.LIZ = -1;
        tETrackIndexManager2.LIZIZ = -1;
        ((ArrayList) tETrackIndexManager2.LIZJ).clear();
        ((ArrayList) tETrackIndexManager2.LIZLLL).clear();
        if (vERecordData.isUseMusic()) {
            strArr6 = null;
            iArrCopyOf3 = null;
            iArrCopyOf4 = null;
            fArrCopyOf = null;
        }
        int iInit2 = init2(strArr5, iArrCopyOf, iArrCopyOf2, null, strArr6, iArrCopyOf3, iArrCopyOf4, fArrCopyOf2, fArrCopyOf, rotate_degreeArr2, VIDEO_RATIO.VIDEO_OUT_RATIO_ORIGINAL, z2);
        this.model_sequence_time += System.currentTimeMillis() - jCurrentTimeMillis;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init with VERecordData: ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        return iInit2;
    }

    public VEEditor(String str, TextureView textureView, VEUserConfig vEUserConfig) {
        this.mInitSize = new VESize(-1, -1);
        this.mCompileType = "mp4";
        HandlerC1755820vgP handlerC1755820vgP = new HandlerC1755820vgP(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(handlerC1755820vgP, "VEEditor_<init>_mMessageHandler");
        this.mMessageHandler = handlerC1755820vgP;
        this.mSeekListener = null;
        this.mCompileListener = null;
        this.mFirstFrameListener = null;
        this.mVideoOutputListener = null;
        this.mKeyFrameListener = null;
        this.mSurfaceCreatedDoneListener = null;
        this.mUserCommonInfoCallback = null;
        this.mUserCommonErrorCallback = null;
        this.mTrackIndexManager = new TETrackIndexManager();
        this.mBusinessManager = new C1755730vgG();
        this.mAutoPrepare = true;
        this.mUsageType = "unknown";
        this.mRecordData = null;
        this.mConcatVideoPath = "/concatShootVideo";
        this.mKeyFrameMap = new HashMap();
        this.mIsDestroying = new AtomicBoolean(false);
        this.mConcatVideoErrorForInvalidCodecs = -1;
        this.mTeCommonInfoCallback = new InterfaceC1755810vgO() { // from class: X.0vfk
            public AsyncContext _async_context;

            @Override // X.InterfaceC1755810vgO
            public final /* synthetic */ void LIZ(int i, int i2, float f, long j2) {
            }

            @Override // X.InterfaceC1755810vgO
            public final void onCallback(int i, int i2, float f, String str2) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZIZ(i, i2, f, str2);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZIZ(int i, int i2, float f, String str2) {
                RunnableC1755370vfg runnableC1755370vfg;
                RunnableC1755370vfg runnableC1755370vfg2;
                if (i != 4101) {
                    if (i != 4103) {
                        if (i != 4105) {
                            if (i != 4129) {
                                if (i != 4157) {
                                    if (i != 4371) {
                                        if (i != 4133) {
                                            if (i != 4134) {
                                                if (i != 4144) {
                                                    if (i != 4145) {
                                                        if (i != 4160) {
                                                            if (i != 4161) {
                                                                if (this.LIZ.mUserCommonInfoCallback != null) {
                                                                    StringBuilder sb = StringBuilderCache.get();
                                                                    sb.append("TECommonCallback type:");
                                                                    sb.append(i);
                                                                    C1765120vvP.LIZ("VEEditor", StringBuilderCache.release(sb));
                                                                    this.LIZ.mUserCommonInfoCallback.onCallback(i, i2, f, str2);
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            VEEditor vEEditor = this.LIZ;
                                                            if (!vEEditor.mBCompileHighQualityGif || (runnableC1755370vfg2 = vEEditor.mp4ToGIFConverter) == null) {
                                                                return;
                                                            }
                                                            runnableC1755370vfg2.f3734m = i2;
                                                            return;
                                                        }
                                                        VEEditor vEEditor2 = this.LIZ;
                                                        if (!vEEditor2.mBCompileHighQualityGif || (runnableC1755370vfg = vEEditor2.mp4ToGIFConverter) == null) {
                                                            return;
                                                        }
                                                        runnableC1755370vfg.l = i2;
                                                        return;
                                                    }
                                                    this.LIZ.getClass();
                                                    if (this.LIZ.mUserCommonInfoCallback == null) {
                                                        return;
                                                    }
                                                    StringBuilder sb2 = StringBuilderCache.get();
                                                    sb2.append("TECommonCallback type:");
                                                    sb2.append(i);
                                                    C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb2));
                                                    this.LIZ.mUserCommonInfoCallback.onCallback(i, i2, f, str2);
                                                    return;
                                                }
                                                this.LIZ.getClass();
                                                if (this.LIZ.mUserCommonInfoCallback == null) {
                                                    return;
                                                }
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("TECommonCallback type:");
                                                sb3.append(i);
                                                C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb3));
                                                this.LIZ.mUserCommonInfoCallback.onCallback(i, i2, f, str2);
                                                return;
                                            }
                                            this.LIZ.mPlayFps = f;
                                            return;
                                        }
                                        if (this.LIZ.mVideoOutputListener == null || this.LIZ.mMessageHandler == null) {
                                            return;
                                        }
                                        Message message = new Message();
                                        message.what = 4133;
                                        message.arg1 = i2;
                                        message.arg2 = (int) f;
                                        this.LIZ.mMessageHandler.sendMessage(message);
                                        return;
                                    }
                                    InterfaceC1755850vgS interfaceC1755850vgS = this.LIZ.mGetCompileFirstFrameCallback;
                                    if (interfaceC1755850vgS == null) {
                                        return;
                                    }
                                    ((C1755640vg7) interfaceC1755850vgS).LIZ.getClass();
                                    return;
                                }
                                this.LIZ.getClass();
                                return;
                            }
                            VEEditor vEEditor3 = this.LIZ;
                            if (vEEditor3.mlFirstFrameWithoutSurfaceTimeMS != 0) {
                                return;
                            }
                            vEEditor3.mlFirstFrameWithoutSurfaceTimeMS = System.currentTimeMillis();
                            C1765120vvP.LJI("VEEditor", "TECommonCallback TE_INFO_FIRST_FRAME_WITHOUT_SURFACE");
                            return;
                        }
                        if (this.LIZ.mCompileListener != null && this.LIZ.mMessageHandler != null) {
                            Message message2 = new Message();
                            message2.what = i;
                            message2.obj = Float.valueOf(f);
                            this.LIZ.mMessageHandler.sendMessage(message2);
                            return;
                        }
                        VECommonCallback vECommonCallback = this.LIZ.mUserCommonInfoCallback;
                        if (vECommonCallback == null) {
                            return;
                        }
                        vECommonCallback.onCallback(i, i2, f, str2);
                        return;
                    }
                    VEEditor vEEditor4 = this.LIZ;
                    if (vEEditor4.mBCompileHighQualityGif) {
                        vEEditor4.mp4ToGIFConverter.d = vEEditor4.mUserCommonInfoCallback;
                        ThreadMethodProxy.start(new TransmitThread(this.LIZ.mp4ToGIFConverter));
                        this.LIZ.mBCompileHighQualityGif = false;
                        return;
                    } else {
                        if (vEEditor4.mCompileListener != null && this.LIZ.mMessageHandler != null) {
                            C1765120vvP.LJIIIIZZ("VEEditor", "mCompileListener TE_INFO_COMPILE_DONE");
                            Message message3 = new Message();
                            message3.what = MessageConstant.MessageType.MESSAGE_DATA;
                            message3.arg1 = i2;
                            message3.obj = str2;
                            this.LIZ.mMessageHandler.sendMessage(message3);
                            return;
                        }
                        if (this.LIZ.mUserCommonInfoCallback == null) {
                            return;
                        }
                        C1765120vvP.LJIIIIZZ("VEEditor", "TECommonCallback TE_INFO_COMPILE_DONE");
                        this.LIZ.mUserCommonInfoCallback.onCallback(i, i2, f, str2);
                        return;
                    }
                }
                if (this.LIZ.mlLastSeekTimeMS > 0) {
                    System.currentTimeMillis();
                }
                if (this.LIZ.mSeekListener != null && this.LIZ.mMessageHandler != null) {
                    C1765120vvP.LJIIIIZZ("VEEditor", "mSeekListener TE_INFO_SEEK_DONE");
                    this.LIZ.mMessageHandler.sendEmptyMessage(MessageConstant.MessageType.MESSAGE_FIND_PHONE);
                } else {
                    if (this.LIZ.mUserCommonInfoCallback == null) {
                        return;
                    }
                    C1765120vvP.LJIIIIZZ("VEEditor", "TECommonCallback TE_INFO_SEEK_DONE");
                    this.LIZ.mUserCommonInfoCallback.onCallback(i, i2, f, str2);
                }
            }
        };
        this.mTeCommonErrorCallback = new C1755440vfn(this);
        this.mSurfaceWidth = 0;
        this.mSurfaceHeight = 0;
        this.mInitDisplayWidth = 0;
        this.mInitDisplayHeight = 0;
        this.mbSeparateAV = Boolean.FALSE;
        this.mMasterTrackIndex = 0;
        this.miFrameCount = 0;
        this.mlCurTimeMS = 0L;
        this.mlLastTimeMS = 0L;
        this.mlInitTimeMS = 0L;
        this.mlFirstSeekTimeMS = 0L;
        this.mlFirstPlayTimeMS = 0L;
        this.mlLastSeekTimeMS = 0L;
        this.mlFirstFrameWithoutSurfaceTimeMS = 0L;
        this.mFirstFrameDrawed = false;
        this.miCacheHitCount = 0;
        this.miCacheMissCount = 0;
        this.mInPoint = 0;
        this.mOutPoint = -1;
        this.mVideoGravity = VIDEO_GRAVITY.ALIGN_PARENT_BOTTOM;
        this.mVideoScaletype = VIDEO_SCALETYPE.CENTER;
        this.mInitSuccess = false;
        this.mReverseDone = false;
        this.mCancelReverse = false;
        this.mCanvasWrapFilterIndex = -1;
        this.mOutputFile = null;
        this.mlCompileStartTime = 0L;
        this.mBReversePlay = false;
        this.mBCompileHighQualityGif = false;
        this.mp4ToGIFConverter = null;
        this.mEncoderListener = null;
        this.mGetImageListener = null;
        this.mGetSeekFrameListener = null;
        this.mTEMonitorFilterMgr = new C0IPW();
        this.mReDrawSurface = false;
        this.mFirstTimeSurfaceCreate = true;
        this.mReDrawSurfaceOnce = false;
        this.mCurrentBmp = null;
        this.rotate = 0.0f;
        this.scaleW = 1.0f;
        this.scaleH = 1.0f;
        this.mPageMode = -1;
        this.mEditorMode = -1;
        this.mBackGroundColor = ViewCompat.MEASURED_STATE_MASK;
        this.mVideoBackGroundColor = ViewCompat.MEASURED_STATE_MASK;
        this.model_sequence_time = 0L;
        this.editor_time = 0L;
        this.mPlayFps = 0.0f;
        TextureView.SurfaceTextureListener surfaceTextureListener = new TextureView.SurfaceTextureListener() { // from class: X.0vfr
            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                this.a.onSurfaceDestroyed();
                Surface surface = this.a.mSurface;
                if (surface != null) {
                    surface.release();
                    return true;
                }
                return true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
                VEEditor vEEditor = this.a;
                vEEditor.mSurfaceWidth = i;
                vEEditor.mSurfaceHeight = i2;
                vEEditor.updateInitDisplaySize();
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) throws Surface.OutOfResourcesException, IllegalArgumentException {
                VEEditor vEEditor = this.a;
                if (vEEditor.mSurfaceTexture == surfaceTexture) {
                    vEEditor.onSurfaceCreated(vEEditor.mSurface);
                } else {
                    vEEditor.mSurface = new Surface(surfaceTexture);
                    VEEditor vEEditor2 = this.a;
                    vEEditor2.onSurfaceCreated(vEEditor2.mSurface);
                }
                this.a.mSurfaceTexture = surfaceTexture;
            }
        };
        this.mTextureListener = surfaceTextureListener;
        this.mSurfaceCallback = new SurfaceHolder.Callback2() { // from class: X.0vfj
            public AsyncContext _async_context;

            @Override // android.view.SurfaceHolder.Callback2
            public final void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
                C1765120vvP.LIZ("VEEditor", "surfaceRedrawNeeded...");
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceCreated(SurfaceHolder surfaceHolder) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    this.a.onSurfaceCreated(surfaceHolder.getSurface());
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                if (this.a.mIsDestroying.get()) {
                    C1765120vvP.LJIIIIZZ("VEEditor", "surfaceDestroyed, is destroying, just return");
                } else {
                    this.a.onSurfaceDestroyed();
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
                C1765120vvP.LIZ("VEEditor", String.format(Locale.US, "surfaceChanged: pixel format [%d], size [%d, %d]", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)));
                this.a.onSurfaceChanged(i2, i3);
            }
        };
        this.mOpenGLCallback = new InterfaceC1755570vg0() { // from class: X.0vff
            @Override // X.InterfaceC1755570vg0
            public final void LIZLLL(int i) {
            }

            @Override // X.InterfaceC1755570vg0
            public final void LJ(double d) {
            }

            @Override // X.InterfaceC1755570vg0
            public final void LIZ(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onOpenGLDestroy: ret = ");
                sb.append(i);
                C1765120vvP.LIZ("VEEditor", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1755570vg0
            public final void LIZJ(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onOpenGLCreate: ret = ");
                sb.append(i);
                C1765120vvP.LIZ("VEEditor", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1755570vg0
            public final void LIZIZ(double d, int i) throws JSONException {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onOpenGLDrawing: tex = ");
                sb.append(i);
                sb.append(" timeStamp = ");
                sb.append(d);
                C1765120vvP.LJII("VEEditor", StringBuilderCache.release(sb));
                VEEditor vEEditor = this.LIZ;
                if (!vEEditor.mFirstFrameDrawed) {
                    vEEditor.mFirstFrameDrawed = true;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    VEEditor vEEditor2 = this.LIZ;
                    long j2 = vEEditor2.mlFirstFrameWithoutSurfaceTimeMS;
                    if (j2 <= 0) {
                        j2 = jCurrentTimeMillis;
                    }
                    long j22 = vEEditor2.mlFirstPlayTimeMS;
                    if (j22 <= 0) {
                        j22 = vEEditor2.mlFirstSeekTimeMS;
                    }
                    if (j22 == 0 || j22 < vEEditor2.mlInitTimeMS) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onOpenGLDrawAfter time report error, mlFirstPlayTimeMS = ");
                        sb2.append(this.LIZ.mlFirstPlayTimeMS);
                        sb2.append(", mlFirstSeekTimeMS = ");
                        sb2.append(this.LIZ.mlFirstSeekTimeMS);
                        sb2.append(", mlInitTimeMS = ");
                        sb2.append(this.LIZ.mlInitTimeMS);
                        C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb2));
                        j22 = this.LIZ.mlInitTimeMS;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("time_init", j22 - this.LIZ.mlInitTimeMS);
                        jSONObject.put("time_seek", j2 - j22);
                        jSONObject.put("time_waiting_surface", jCurrentTimeMillis - j2);
                        jSONObject.put("time_total", jCurrentTimeMillis - this.LIZ.mlInitTimeMS);
                        jSONObject.put("usage_type", this.LIZ.mUsageType);
                        C1765520vw3.onEvent("vesdk_event_editor_first_frame_draw", jSONObject, "performance");
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("first frame draw cost:");
                        sb3.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb3));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ve.VEEditor$5", "onOpenGLDrawAfter", "org/json/JSONException", ProfileManager.VERSION);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("report first frame json err ");
                        sb4.append(e);
                        C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb4));
                    }
                    C1763970vtY.LJFF(1, jCurrentTimeMillis - this.LIZ.mlInitTimeMS, "te_edit_first_frame_time");
                    if (this.LIZ.mFirstFrameListener != null) {
                        this.LIZ.mFirstFrameListener.LJIILLIIL();
                    }
                }
                VEEditor vEEditor3 = this.LIZ;
                int i2 = vEEditor3.miFrameCount + 1;
                vEEditor3.miFrameCount = i2;
                if (i2 == 30) {
                    vEEditor3.mlCurTimeMS = System.currentTimeMillis();
                    VEEditor vEEditor4 = this.LIZ;
                    if (vEEditor4.mlLastTimeMS != vEEditor4.mlCurTimeMS) {
                        float f = 30000.0f / (r1 - r3);
                        if (VERuntimeConfig.LIZIZ) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("Render FPS = ");
                            sb5.append(f);
                            C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb5));
                        }
                        VEEditor vEEditor5 = this.LIZ;
                        vEEditor5.mlLastTimeMS = vEEditor5.mlCurTimeMS;
                        vEEditor5.miFrameCount = 0;
                    }
                }
            }
        };
        this.mEncoderDataCallback = new C1755630vg6(this);
        this.mGetImageCallback = new InterfaceC1755590vg2() { // from class: X.0vfp
            @Override // X.InterfaceC1755590vg2
            public final int LIZ(byte[] bArr, int i, int i2, int i3, float f) {
                VEEditor vEEditor = this.LIZ;
                InterfaceC730850Seu interfaceC730850Seu = vEEditor.mGetImageListener;
                if (interfaceC730850Seu == null) {
                    return -100;
                }
                if (bArr == null && vEEditor.mMessageHandler != null) {
                    Message message = new Message();
                    message.what = 4117;
                    this.LIZ.mMessageHandler.sendMessage(message);
                    return 0;
                }
                return interfaceC730850Seu.LIZ(bArr, i, i2, i3, f);
            }
        };
        this.mGetSeekFrameCallback = new InterfaceC1755590vg2() { // from class: X.0vfy
            @Override // X.InterfaceC1755590vg2
            public final int LIZ(byte[] bArr, int i, int i2, int i3, float f) {
                InterfaceC730850Seu interfaceC730850Seu = this.LIZ.mGetSeekFrameListener;
                if (interfaceC730850Seu == null) {
                    return -100;
                }
                if (bArr == null) {
                    return -1;
                }
                return interfaceC730850Seu.LIZ(bArr, i, i2, i3, f);
            }
        };
        this.mGetCompileFirstFrameCallback = new C1755640vg7(this);
        this.mMattingCallback = new C1755610vg4(this);
        this.mkeyFrameCallback = new C1755620vg5(this);
        C1768290w0W.LIZ("VEEditor-textureView");
        if (!TextUtils.isEmpty(str)) {
            C1765120vvP.LJI("VEEditor", "VEEditor textureView");
            this.mVideoEditor = TEInterface.createEngine(vEUserConfig);
            this.mResManager = new VEEditorResManager(str);
            this.mTextureView = textureView;
            textureView.setSurfaceTextureListener(surfaceTextureListener);
            this.mVideoEditor.setOpenGLListeners(this.mOpenGLCallback);
            this.mVideoEditor.setInfoListener(this.mTeCommonInfoCallback);
            this.mVideoEditor.setErrorListener(this.mTeCommonErrorCallback);
            enableEffectAmazing(false);
            createWrapperInvokers();
            C1768290w0W.LIZIZ();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("workspace is: ");
        sb.append(str);
        throw new VEException(-100, StringBuilderCache.release(sb));
    }

    public int beginGenVideoFrames(int i, int i2, boolean z, InterfaceC1114780f0T interfaceC1114780f0T) {
        return this.mWrapperBingo.LJIILJJIL();
    }

    public int setMusicAndResult(String str, int i, int i2, VEAlgorithmPath vEAlgorithmPath) {
        return this.mWrapperBingo.LJIILIIL();
    }

    public void updatePreViewResolution(int i, int i2, int i3, int i4) {
        this.mVideoEditor.updateResolution(i, i2, i3, i4);
    }

    public static String audioExtend(String str, float f, float f2, float f3) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return TEInterface.audioExtend(str, f, f2, f3);
    }

    public void changeMvUserVideoInfo(int i, int[] iArr, VEClipTimelineParam[] vEClipTimelineParamArr, VEClipSourceParam[] vEClipSourceParamArr) {
        InterfaceC1755380vfh interfaceC1755380vfh = this.mWrapperMV;
        if (interfaceC1755380vfh != null && interfaceC1755380vfh.LJJIFFI()) {
            this.mWrapperMV.LJIJJ();
        }
    }

    public boolean compile(String str, String str2, VEVideoEncodeSettings vEVideoEncodeSettings, VEListener.VEEditorCompileListener vEEditorCompileListener) {
        this.mCompileListener = vEEditorCompileListener;
        boolean z_compile = _compile(str, str2, vEVideoEncodeSettings, VEAudioEncodeSettings.DEFAULT);
        if (!z_compile) {
            this.mCompileListener = null;
        }
        return z_compile;
    }

    public int enableAudioEffect(int i, int i2, int i3, VEAudioEffectBean vEAudioEffectBean) {
        return ((C1755330vfc) this.mWrapperFilter).LIZLLL(i, i2, i3, vEAudioEffectBean);
    }

    public int setColorFilter(String str, float f, boolean z, boolean z2) {
        return ((C1755330vfc) this.mWrapperFilter).LJII(str, f, z, z2);
    }

    public int setKeyFrameParam(int i, int i2, int i3, String str) {
        int keyFrameParam;
        synchronized (this) {
            keyFrameParam = this.mVideoEditor.setKeyFrameParam(i, i2, i3, str);
        }
        return keyFrameParam;
    }

    public void setCrop(int i, int i2, int i3, int i4) throws JSONException {
        C1755910vgY c1755910vgY = new C1755910vgY();
        c1755910vgY.LIZIZ(i4 / i3, "iesve_veeditor_cut_scale");
        C1763960vtX.LIZJ("iesve_veeditor_cut_scale", 1, c1755910vgY);
        this.mVideoEditor.setCrop(i, i2, i3, i4);
    }

    public static int setMaxVideoReaderLimits(int i, int i2, int i3, int i4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMaxVideoReaderLimits... ");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        sb.append(", ");
        sb.append(i3);
        sb.append(", ");
        sb.append(i4);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        if (i4 != 0) {
            int maxMediaCodecVideoDecoderCount = TEMediaCodecDecoder.getMaxMediaCodecVideoDecoderCount();
            if (maxMediaCodecVideoDecoderCount > 0) {
                if (i4 <= 0 || i4 > maxMediaCodecVideoDecoderCount) {
                    i4 = maxMediaCodecVideoDecoderCount;
                }
            } else {
                i4 = 0;
            }
        }
        return TEInterface.setMaxSoftWareVideoReaderCount(i, i2, i3, i4);
    }

    public int addAudioCleanFilter(int i, int i2, int i3, int i4) {
        return ((C1755330vfc) this.mWrapperFilter).LIZIZ.addFilters(new int[]{i}, new String[]{"audio cleaner"}, new int[]{i3}, new int[]{i4}, new int[]{i2}, new int[]{1})[0];
    }

    public int addLoudnessFilter(int i, float f, int i2, int i3) {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        int[] iArrAddFilters = c1755330vfc.LIZIZ.addFilters(new int[]{i}, new String[]{"audio loudness"}, new int[]{i2}, new int[]{i3}, new int[]{1}, new int[]{1});
        c1755330vfc.LIZIZ.setFilterParam(iArrAddFilters[0], "audio_loudness_volume", String.valueOf(f));
        return iArrAddFilters[0];
    }

    public int addReverb(int i, String str, int i2, int i3) {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        int[] iArrAddFilters = c1755330vfc.LIZIZ.addFilters(new int[]{i}, new String[]{"audio reverb"}, new int[]{i2}, new int[]{i3}, new int[]{1}, new int[]{1});
        c1755330vfc.LIZIZ.setFilterParam(iArrAddFilters[0], "reverb_params", str);
        return iArrAddFilters[0];
    }

    public void setCompileAudioDriver(String str, int i, int i2, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEEditor-setCompileAudioDriver, path = ");
        sb.append(str);
        sb.append(", trimIn = ");
        sb.append(i);
        sb.append(", trimOut = ");
        sb.append(i2);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        this.mVideoEditor.setCompileAudioDriver(str, i, i2, str2);
    }

    public int setExternalAlgorithmResult(String str, String str2, String str3, VEMVAlgorithmConfig.MV_REESULT_IN_TYPE mv_reesult_in_type) {
        InterfaceC1755380vfh interfaceC1755380vfh = this.mWrapperMV;
        if (interfaceC1755380vfh == null) {
            C1765120vvP.LIZJ("VEEditor", "MV IS NOT SUPPORT !!!");
            return -900;
        }
        return interfaceC1755380vfh.LJIJ();
    }

    public void setImageResizeInfo(int i, int i2, int i3, int i4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setImageResizeInfo... width:");
        sb.append(i);
        sb.append(", height:");
        sb.append(i2);
        sb.append(", resfillmode:");
        sb.append(i3);
        sb.append(", resizeAlgro");
        sb.append(i4);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        this.mVideoEditor.setImageResizeinfo(i, i2, i3, i4);
    }

    public int updateClipFilterTime(int i, int i2, int i3, int i4) {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        c1755330vfc.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateClipFilterTime, filterIndex: ");
        sb.append(i);
        sb.append("clipIndex: ");
        sb.append(i2);
        sb.append(", startTime: ");
        sb.append(i3);
        sb.append(", endTime: ");
        sb.append(i4);
        C1765120vvP.LIZ("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
        return c1755330vfc.LIZIZ.updateFilterTime(i2, i, i3, i4);
    }

    public int updateMultiComposerNodes(int i, String[] strArr, String[] strArr2, float[] fArr) {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        synchronized (c1755330vfc.LIZ) {
            if (i != 0) {
                if (strArr.length == strArr2.length && strArr2.length == fArr.length) {
                    int iUpdateMultiComposerNodes = c1755330vfc.LIZIZ.updateMultiComposerNodes(i, strArr, strArr2, fArr);
                    if (iUpdateMultiComposerNodes != 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("updateMultiComposerNodes failed, ret = ");
                        sb.append(iUpdateMultiComposerNodes);
                        C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
                    }
                    return iUpdateMultiComposerNodes;
                }
            }
            return -100;
        }
    }

    public int addAudioDRCFilter(int i, float[] fArr, int i2, int i3) {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        c1755330vfc.getClass();
        if (13 != fArr.length) {
            return -1;
        }
        int[] iArrAddFilters = c1755330vfc.LIZIZ.addFilters(new int[]{i}, new String[]{"audio drc"}, new int[]{i2}, new int[]{i3}, new int[]{1}, new int[]{1});
        for (int i4 = 0; i4 < fArr.length; i4++) {
            TEInterface tEInterface = c1755330vfc.LIZIZ;
            int i5 = iArrAddFilters[0];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("drc_params_");
            sb.append(i4);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("");
            sb2.append(fArr[i4]);
            tEInterface.setFilterParam(i5, strRelease, StringBuilderCache.release(sb2));
        }
        return iArrAddFilters[0];
    }

    public int addReverb2(int i, C1755770vgK c1755770vgK, int i2, int i3) {
        int[] iArrAddFilters = ((C1755330vfc) this.mWrapperFilter).LIZIZ.addFilters(new int[]{i}, new String[]{"audio reverb2"}, new int[]{i2}, new int[]{i3}, new int[]{1}, new int[]{1});
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addReverb2...");
        sb.append(iArrAddFilters[0]);
        C1765120vvP.LJIIIIZZ("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
        StringBuilderCache.get().append("");
        throw null;
    }

    public String getClipFileInfoStringWithPath(int i, int i2, int i3, String str) {
        String clipInfoStringWithPath;
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        synchronized (c1755560vfz.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getClipFileInfoStringWithPath... ");
            sb.append(i);
            sb.append(", ");
            sb.append(i2);
            sb.append(", ");
            sb.append(i3);
            C1765120vvP.LJI("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb));
            clipInfoStringWithPath = c1755560vfz.LIZIZ.getClipInfoStringWithPath(i, i2, i3, str);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getClipInfoStringWithPath result ");
            sb2.append(clipInfoStringWithPath);
            C1765120vvP.LJI("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb2));
        }
        return clipInfoStringWithPath;
    }

    public int initOnlyAudio(String[] strArr, int[] iArr, int[] iArr2, float[] fArr) {
        synchronized (this) {
            this.mlLastTimeMS = System.currentTimeMillis();
            this.mlInitTimeMS = System.currentTimeMillis();
            C1765120vvP.LJI("VEEditor", "initOnlyAudio...");
            VEEditorResManager vEEditorResManager = this.mResManager;
            if (vEEditorResManager == null) {
                C1765120vvP.LIZJ("VEEditor", "init mResManager is null");
                return -112;
            }
            int iInitAudioEditor = this.mVideoEditor.initAudioEditor(vEEditorResManager.getWorkspace(), strArr, iArr, iArr2, fArr);
            if (iInitAudioEditor != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initAudioEditor failed, ret = ");
                sb.append(iInitAudioEditor);
                C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb));
                return iInitAudioEditor;
            }
            this.mInitSuccess = true;
            VEEditorResManager vEEditorResManager2 = this.mResManager;
            vEEditorResManager2.mReverseDone = false;
            vEEditorResManager2.mAudioPaths = strArr;
            vEEditorResManager2.mVideoPaths = null;
            vEEditorResManager2.mTransitions = null;
            this.mVideoOutRes = null;
            ((C1755330vfc) this.mWrapperFilter).LJII = -1;
            this.mbSeparateAV = Boolean.TRUE;
            vEEditorResManager2.mOriginalSoundTrackType = 1;
            vEEditorResManager2.mOriginalSoundTrackIndex = 0;
            this.mMasterTrackIndex = 0;
            return 0;
        }
    }

    public int replaceClip(int i, int i2, VEClipSourceParam vEClipSourceParam, VEClipTimelineParam vEClipTimelineParam) {
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        synchronized (c1755560vfz.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("replaceClip, trackType:");
            sb.append(i);
            sb.append("clipIndex:");
            sb.append(i2);
            C1765120vvP.LJI("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb));
            c1755560vfz.LIZIZ.stop();
            int iReplaceClip = c1755560vfz.LIZIZ.replaceClip(i, i2, vEClipSourceParam, vEClipTimelineParam);
            if (iReplaceClip < 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("replaceClip failed, ret = ");
                sb2.append(iReplaceClip);
                C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb2));
                return iReplaceClip;
            }
            c1755560vfz.LIZ.setMasterTrackIndex(0);
            TEInterface tEInterface = c1755560vfz.LIZIZ;
            tEInterface.setTimeRange(0, tEInterface.getDuration(), 1);
            int iPrepareWithCallback = c1755560vfz.LIZ.prepareWithCallback(0);
            if (iPrepareWithCallback != 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Prepare Engine failed, ret = ");
                sb3.append(iPrepareWithCallback);
                C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb3));
                return iPrepareWithCallback;
            }
            return 0;
        }
    }

    public int seekWithSpeed(int i, SEEK_MODE seek_mode, float f, float f2) {
        int iCalSeekToleranceBySpeed;
        int iSeekWithTolerance;
        synchronized (this) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("seekWithSpeed... ");
            sb.append(i);
            sb.append(" flags ");
            sb.append(seek_mode);
            sb.append(" durationSpeed ");
            sb.append(f);
            sb.append(" pxSpeed ");
            sb.append(f2);
            C1765120vvP.LJIIIIZZ("VEEditor", StringBuilderCache.release(sb));
            if ((seek_mode.getValue() & SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek.getValue()) != 0) {
                this.mSeekListener = null;
            }
            if (i <= 0) {
                iCalSeekToleranceBySpeed = 10;
            } else {
                iCalSeekToleranceBySpeed = calSeekToleranceBySpeed(f, f2);
            }
            iSeekWithTolerance = this.mVideoEditor.seekWithTolerance(i, this.mSurfaceWidth, this.mSurfaceHeight, seek_mode.getValue(), iCalSeekToleranceBySpeed);
        }
        return iSeekWithTolerance;
    }

    public int setClipReservePitch(int i, int i2, int i3, boolean z) {
        String str;
        int clipAttr;
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        synchronized (c1755560vfz.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setClipReservePitch ");
            sb.append(i);
            sb.append(", ");
            sb.append(i2);
            sb.append(", ");
            sb.append(i3);
            sb.append(", ");
            sb.append(z);
            C1765120vvP.LJI("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb));
            TEInterface tEInterface = c1755560vfz.LIZIZ;
            if (z) {
                str = "1.0";
            } else {
                str = "0.0";
            }
            clipAttr = tEInterface.setClipAttr(i, i2, i3, "audio reserve pitch", str);
        }
        return clipAttr;
    }

    public void setDisplayPos(int i, int i2, int i3, int i4) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setDisplayPos... ");
        sb.append(i);
        sb.append(" ");
        sb.append(i2);
        sb.append(" ");
        sb.append(i3);
        sb.append(" ");
        sb.append(i4);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        setDisplayState(i3 / this.mInitDisplayWidth, i4 / this.mInitDisplayHeight, 0.0f, -(((this.mSurfaceWidth / 2) - (i3 / 2)) - i), ((this.mSurfaceHeight / 2) - (i4 / 2)) - i2);
    }

    public int addAudioTrack(String str, int i, int i2, boolean z) {
        int i3;
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        synchronized (c1755560vfz.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addAudioTrack... ");
            sb.append(str);
            sb.append(" In ");
            sb.append(i);
            sb.append(" Out ");
            sb.append(i2);
            sb.append(" ");
            sb.append(z);
            C1765120vvP.LJIIIIZZ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb));
            if (TextUtils.isEmpty(str)) {
                return -100;
            }
            if (i2 <= i || i < 0) {
                return -100;
            }
            C1763960vtX.LIZJ("iesve_veeditor_import_music", 1, null);
            int iAddAudioTrack = c1755560vfz.LIZIZ.addAudioTrack(str, 0, i2 - i, i, i2, z);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("trackIndexNative=");
            sb2.append(iAddAudioTrack);
            C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb2));
            int iLIZ = c1755560vfz.LIZ.getTrackIndexManager().LIZ(1, iAddAudioTrack);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
                jSONObject.put("trimIn", i);
                jSONObject.put("trimOut", i2);
                if (iLIZ >= 0) {
                    i3 = 0;
                } else {
                    i3 = -1;
                }
                jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, i3);
                C1765520vw3.onEvent("vesdk_event_editor_audio_track", jSONObject, "business");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ve.VESequenceInvoker", "addAudioTrack", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("addAudioTrack... ");
            sb3.append(iLIZ);
            C1765120vvP.LJIIIIZZ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb3));
            return iLIZ;
        }
    }

    public int insertClip(int i, int i2, VEClipSourceParam vEClipSourceParam, VEClipTimelineParam vEClipTimelineParam) {
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        synchronized (c1755560vfz.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("insertClip, trackType:");
            sb.append(i);
            sb.append("clipIndex:");
            sb.append(i2);
            C1765120vvP.LJI("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb));
            c1755560vfz.LIZIZ.stop();
            int iInsertClip = c1755560vfz.LIZIZ.insertClip(i, 0, i2, vEClipSourceParam, vEClipTimelineParam);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("trackType", i);
                jSONObject.put("clipIndex", i2);
                jSONObject.put("clipFilePath", vEClipSourceParam.clipFilePath);
                jSONObject.put("sourceType", vEClipSourceParam.sourceType);
                jSONObject.put("clipHeight", vEClipSourceParam.clipHeight);
                jSONObject.put("clipWidth", vEClipSourceParam.clipWidth);
                jSONObject.put("trimIn", vEClipTimelineParam.trimIn);
                jSONObject.put("trimOut", vEClipTimelineParam.trimOut);
                jSONObject.put("speed", vEClipTimelineParam.speed);
                jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, iInsertClip);
                C1765520vw3.onEvent("vesdk_event_editor_clip_insert", jSONObject, "business");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ve.VESequenceInvoker", "insertClip", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (iInsertClip < 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("insertClip failed, ret = ");
                sb2.append(iInsertClip);
                C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb2));
                return iInsertClip;
            }
            c1755560vfz.LIZ.setMasterTrackIndex(0);
            TEInterface tEInterface = c1755560vfz.LIZIZ;
            tEInterface.setTimeRange(0, tEInterface.getDuration(), 1);
            int iPrepareWithCallback = c1755560vfz.LIZ.prepareWithCallback(0);
            if (iPrepareWithCallback == 0) {
                return 0;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Prepare Engine failed, ret = ");
            sb3.append(iPrepareWithCallback);
            C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb3));
            return iPrepareWithCallback;
        }
    }

    public int insertClips(int i, int i2, ArrayList<VEClipSourceParam> arrayList, ArrayList<VEClipTimelineParam> arrayList2) {
        int i3 = i2;
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        synchronized (c1755560vfz.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("insertClip, trackType:");
            sb.append(i);
            sb.append("clipIndex:");
            sb.append(i3);
            C1765120vvP.LJIIIIZZ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb));
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("index: ");
                sb2.append(i4);
                sb2.append("clipSourceParams: ");
                sb2.append(arrayList.get(i4).toString());
                C1765120vvP.LJIIIIZZ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb2));
            }
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("index: ");
                sb3.append(i5);
                sb3.append("clipTimelineParams: ");
                sb3.append(arrayList2.get(i5).toString());
                C1765120vvP.LJIIIIZZ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb3));
            }
            c1755560vfz.LIZIZ.stop();
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                int iInsertClip = c1755560vfz.LIZIZ.insertClip(i, 0, i3, arrayList.get(i6), arrayList2.get(i6));
                if (iInsertClip < 0) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("insertClip failed, ret = ");
                    sb4.append(iInsertClip);
                    C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb4));
                    return iInsertClip;
                }
                i3++;
            }
            c1755560vfz.LIZ.setMasterTrackIndex(0);
            TEInterface tEInterface = c1755560vfz.LIZIZ;
            tEInterface.setTimeRange(0, tEInterface.getDuration(), 1);
            int iPrepareWithCallback = c1755560vfz.LIZ.prepareWithCallback(0);
            if (iPrepareWithCallback == 0) {
                return 0;
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("Prepare Engine failed, ret = ");
            sb5.append(iPrepareWithCallback);
            C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb5));
            return iPrepareWithCallback;
        }
    }

    public int moveClip(int i, int i2, int i3, boolean z) {
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        synchronized (c1755560vfz.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("moveClip, trackType:");
            sb.append(i);
            sb.append(" from:");
            sb.append(i2);
            sb.append(" to:");
            sb.append(i3);
            sb.append(" isMoveEffect:");
            sb.append(z);
            C1765120vvP.LJIIIIZZ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb));
            c1755560vfz.LIZIZ.stop();
            int iMoveClip = c1755560vfz.LIZIZ.moveClip(i, i2, i3, z);
            if (iMoveClip < 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("moveClip failed, ret = ");
                sb2.append(iMoveClip);
                C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb2));
                return iMoveClip;
            }
            c1755560vfz.LIZ.setMasterTrackIndex(0);
            int iPrepareWithCallback = c1755560vfz.LIZ.prepareWithCallback(0);
            if (iPrepareWithCallback != 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Prepare Engine failed, ret = ");
                sb3.append(iPrepareWithCallback);
                C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb3));
                return iPrepareWithCallback;
            }
            return 0;
        }
    }

    public int updateAudioTrack(int i, int i2, int i3, boolean z) {
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        synchronized (c1755560vfz.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateAudioTrack...  Index ");
            sb.append(i);
            sb.append(" In ");
            sb.append(i2);
            sb.append(" Out ");
            sb.append(i3);
            sb.append(" ");
            sb.append(z);
            C1765120vvP.LJIIIIZZ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb));
            if (i < 0) {
                return -100;
            }
            if (i3 <= i2 || i2 < 0) {
                return -100;
            }
            return c1755560vfz.LIZIZ.updateAudioTrack(c1755560vfz.LIZ.getTrackIndexManager().LIZIZ(1, i), 0, i3 - i2, i2, i3, z, false);
        }
    }

    public int updateClipSourceParam(int i, int i2, int[] iArr, VEClipSourceParam[] vEClipSourceParamArr) {
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        synchronized (c1755560vfz.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateClipSourceParam, trackType:");
            sb.append(i);
            sb.append(" trackIndex:");
            sb.append(i2);
            C1765120vvP.LJI("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb));
            c1755560vfz.LIZ.changeMvUserVideoInfo(i2, iArr, null, vEClipSourceParamArr);
            if (iArr.length == vEClipSourceParamArr.length && iArr.length > 0) {
                c1755560vfz.LIZIZ.stop();
                if (i == 1) {
                    i2 = c1755560vfz.LIZ.getTrackIndexManager().LIZIZ(1, i2);
                } else if (i == 0) {
                    i2 = c1755560vfz.LIZ.getTrackIndexManager().LIZIZ(2, i2);
                }
                int iUpdateClipsSourceParam = c1755560vfz.LIZIZ.updateClipsSourceParam(i, i2, iArr, vEClipSourceParamArr);
                if (iUpdateClipsSourceParam < 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("updateClipSourceParam failed, ret = ");
                    sb2.append(iUpdateClipsSourceParam);
                    C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb2));
                }
                c1755560vfz.LIZ.setMasterTrackIndex(0);
                TEInterface tEInterface = c1755560vfz.LIZIZ;
                tEInterface.setTimeRange(0, tEInterface.getDuration(), 1);
                int iPrepareWithCallback = c1755560vfz.LIZ.prepareWithCallback(0);
                if (iPrepareWithCallback == 0) {
                    return 0;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Prepare Engine failed, ret = ");
                sb3.append(iPrepareWithCallback);
                C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb3));
                return iPrepareWithCallback;
            }
            C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", "updateClipSourceParam failed, clipIndexes not match clipSourceParams");
            return -100;
        }
    }

    public int updateClipsTimelineParam(int i, int i2, int[] iArr, VEClipTimelineParam[] vEClipTimelineParamArr) {
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        synchronized (c1755560vfz.LIZ) {
            c1755560vfz.LIZ.changeMvUserVideoInfo(i2, iArr, vEClipTimelineParamArr, null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateClipsTimelineParam, trackType:");
            sb.append(i);
            sb.append(" trackIndex:");
            sb.append(i2);
            C1765120vvP.LJI("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb));
            if (iArr.length == vEClipTimelineParamArr.length && iArr.length > 0) {
                for (int i3 = 0; i3 < vEClipTimelineParamArr.length; i3++) {
                    VEClipTimelineParam vEClipTimelineParam = vEClipTimelineParamArr[i3];
                    int i4 = vEClipTimelineParam.trimOut;
                    if (i4 >= 0 && i4 <= vEClipTimelineParam.trimIn) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("updateClipsTimelineParam invalid param trimIn[");
                        sb2.append(i3);
                        sb2.append("]=");
                        sb2.append(vEClipTimelineParamArr[i3].trimIn);
                        sb2.append(", trimOut[");
                        sb2.append(i3);
                        sb2.append("]=");
                        sb2.append(vEClipTimelineParamArr[i3].trimOut);
                        C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb2));
                        return -100;
                    }
                }
                c1755560vfz.LIZIZ.stop();
                if (i == 1) {
                    i2 = c1755560vfz.LIZ.getTrackIndexManager().LIZIZ(1, i2);
                } else if (i == 0) {
                    i2 = c1755560vfz.LIZ.getTrackIndexManager().LIZIZ(2, i2);
                }
                int iUpdateClipsTimelineParam = c1755560vfz.LIZIZ.updateClipsTimelineParam(i, i2, iArr, vEClipTimelineParamArr);
                if (iUpdateClipsTimelineParam < 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("updateClipsTimelineParam failed, ret = ");
                    sb3.append(iUpdateClipsTimelineParam);
                    C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb3));
                    return iUpdateClipsTimelineParam;
                }
                c1755560vfz.LIZ.setMasterTrackIndex(0);
                TEInterface tEInterface = c1755560vfz.LIZIZ;
                tEInterface.setTimeRange(0, tEInterface.getDuration(), 1);
                int iPrepareWithCallback = c1755560vfz.LIZ.prepareWithCallback(0);
                if (iPrepareWithCallback != 0) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("Prepare Engine failed, ret = ");
                    sb4.append(iPrepareWithCallback);
                    C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb4));
                    return iPrepareWithCallback;
                }
                return 0;
            }
            C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", "updateClipsTimelineParam failed, clipIndexes not match clipTimelineParams");
            return -100;
        }
    }

    public int addEqualizer(int i, VEEqualizerParams vEEqualizerParams, int i2, int i3) {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        int[] iArrAddFilters = c1755330vfc.LIZIZ.addFilters(new int[]{i}, new String[]{"audio equalizer"}, new int[]{i2}, new int[]{i3}, new int[]{1}, new int[]{1});
        TEInterface tEInterface = c1755330vfc.LIZIZ;
        int i4 = iArrAddFilters[0];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        vEEqualizerParams.getClass();
        sb.append(vEEqualizerParams.a + Constants.ACCEPT_TIME_SEPARATOR_SP + vEEqualizerParams.b + Constants.ACCEPT_TIME_SEPARATOR_SP + vEEqualizerParams.c + Constants.ACCEPT_TIME_SEPARATOR_SP + vEEqualizerParams.d + Constants.ACCEPT_TIME_SEPARATOR_SP + vEEqualizerParams.e + Constants.ACCEPT_TIME_SEPARATOR_SP + vEEqualizerParams.f + Constants.ACCEPT_TIME_SEPARATOR_SP + vEEqualizerParams.g + Constants.ACCEPT_TIME_SEPARATOR_SP + vEEqualizerParams.h + Constants.ACCEPT_TIME_SEPARATOR_SP + vEEqualizerParams.i + Constants.ACCEPT_TIME_SEPARATOR_SP + vEEqualizerParams.j + Constants.ACCEPT_TIME_SEPARATOR_SP + vEEqualizerParams.k + Constants.ACCEPT_TIME_SEPARATOR_SP + vEEqualizerParams.l + Constants.ACCEPT_TIME_SEPARATOR_SP + vEEqualizerParams.f14109m + Constants.ACCEPT_TIME_SEPARATOR_SP + vEEqualizerParams.n + Constants.ACCEPT_TIME_SEPARATOR_SP + vEEqualizerParams.o + Constants.ACCEPT_TIME_SEPARATOR_SP + vEEqualizerParams.p + Constants.ACCEPT_TIME_SEPARATOR_SP + vEEqualizerParams.q + Constants.ACCEPT_TIME_SEPARATOR_SP + vEEqualizerParams.r + Constants.ACCEPT_TIME_SEPARATOR_SP + vEEqualizerParams.s + Constants.ACCEPT_TIME_SEPARATOR_SP + vEEqualizerParams.f14110t + Constants.ACCEPT_TIME_SEPARATOR_SP + vEEqualizerParams.u + Constants.ACCEPT_TIME_SEPARATOR_SP + vEEqualizerParams.v);
        tEInterface.setFilterParam(i4, "equalizer_params", StringBuilderCache.release(sb));
        return iArrAddFilters[0];
    }

    public int setColorFilter(String str, String str2, float f, float f2) {
        return ((C1755330vfc) this.mWrapperFilter).LJIIIIZZ(str, str2, f, f2, false);
    }

    public int init(String[] strArr, String[] strArr2, String[] strArr3, VIDEO_RATIO video_ratio) {
        String string;
        boolean z;
        String string2;
        synchronized (this) {
            C1763970vtY.LIZ(1);
            C1763970vtY.LIZJ(1);
            this.mlLastTimeMS = System.currentTimeMillis();
            this.mlInitTimeMS = System.currentTimeMillis();
            C1765120vvP.LJI("VEEditor", "init...");
            if (this.mResManager == null) {
                C1765120vvP.LIZJ("VEEditor", "init mResManager is null");
                return -112;
            }
            C1765120vvP.LJI("VEEditor", "disable file info cache");
            int iInitVideoEditor = this.mVideoEditor.initVideoEditor(this.mResManager.getWorkspace(), strArr, strArr3, strArr2, null, video_ratio.ordinal());
            JSONObject jSONObject = new JSONObject();
            if (strArr != null) {
                try {
                    string = Arrays.toString(strArr);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ve.VEEditor", "in", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } else {
                string = "";
            }
            jSONObject.put("videoFilePaths", string);
            if (strArr3 != null) {
                string2 = Arrays.toString(strArr3);
            } else {
                string2 = "";
            }
            jSONObject.put("audioFilePaths", string2);
            jSONObject.put("vTrimIn", "");
            jSONObject.put("vTrimOut", "");
            jSONObject.put("aTrimIn", "");
            jSONObject.put("aTrimOut", "");
            jSONObject.put("videoSpeed", "");
            jSONObject.put("audioSpeed", "");
            jSONObject.put("rotate", "");
            jSONObject.put("videoOutRes", video_ratio.name());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(0L);
            jSONObject.put("cacheCheckTime", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("");
            sb2.append(System.currentTimeMillis() - this.mlInitTimeMS);
            jSONObject.put("createSceneTime", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("");
            sb3.append(this.miCacheHitCount / (this.miCacheMissCount + r1));
            jSONObject.put("hitRate", StringBuilderCache.release(sb3));
            jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, iInitVideoEditor);
            C1765520vw3.onEvent("vesdk_event_editor_init_video", jSONObject, "business");
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("file info cache json: ");
            sb4.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            C1765120vvP.LIZ("VEEditor", StringBuilderCache.release(sb4));
            if (iInitVideoEditor != 0) {
                C1765120vvP.LIZJ("VEEditor", "initVideoEditor failed, ret = " + iInitVideoEditor);
                onMonitorError();
                this.mInitSuccess = false;
                return iInitVideoEditor;
            }
            this.mInitSuccess = true;
            VEEditorResManager vEEditorResManager = this.mResManager;
            vEEditorResManager.mReverseDone = false;
            this.mVideoOutRes = video_ratio;
            vEEditorResManager.mAudioPaths = strArr3;
            vEEditorResManager.mVideoPaths = strArr;
            vEEditorResManager.mTransitions = strArr2;
            ((C1755330vfc) this.mWrapperFilter).LJII = -1;
            if (strArr3 != null && strArr3.length != 0) {
                z = true;
            } else {
                z = false;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            this.mbSeparateAV = boolValueOf;
            if (boolValueOf.booleanValue()) {
                this.mResManager.mOriginalSoundTrackType = 1;
            } else {
                this.mResManager.mOriginalSoundTrackType = 0;
            }
            this.mResManager.mOriginalSoundTrackIndex = 0;
            this.mMasterTrackIndex = 0;
            ((C1755330vfc) this.mWrapperFilter).LJFF();
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b7 A[Catch: JSONException -> 0x01a8, all -> 0x0227, TRY_ENTER, TryCatch #2 {JSONException -> 0x01a8, blocks: (B:15:0x0059, B:17:0x005c, B:22:0x00b7), top: B:68:0x0059 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01bb A[Catch: all -> 0x0227, TryCatch #3 {, blocks: (B:5:0x0004, B:9:0x0029, B:13:0x0038, B:15:0x0059, B:17:0x005c, B:18:0x005f, B:20:0x006a, B:21:0x0085, B:24:0x00e1, B:26:0x00e4, B:27:0x00e7, B:29:0x00f0, B:31:0x0125, B:32:0x0149, B:42:0x01bb, B:43:0x01d6, B:45:0x01d8, B:47:0x01df, B:48:0x01e2, B:50:0x01fb, B:54:0x0201, B:56:0x020d, B:57:0x0212, B:58:0x021f, B:60:0x0221, B:40:0x01ab, B:30:0x0107, B:22:0x00b7, B:12:0x0037, B:8:0x0028), top: B:70:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01d8 A[Catch: all -> 0x0227, TryCatch #3 {, blocks: (B:5:0x0004, B:9:0x0029, B:13:0x0038, B:15:0x0059, B:17:0x005c, B:18:0x005f, B:20:0x006a, B:21:0x0085, B:24:0x00e1, B:26:0x00e4, B:27:0x00e7, B:29:0x00f0, B:31:0x0125, B:32:0x0149, B:42:0x01bb, B:43:0x01d6, B:45:0x01d8, B:47:0x01df, B:48:0x01e2, B:50:0x01fb, B:54:0x0201, B:56:0x020d, B:57:0x0212, B:58:0x021f, B:60:0x0221, B:40:0x01ab, B:30:0x0107, B:22:0x00b7, B:12:0x0037, B:8:0x0028), top: B:70:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int initWithStruct(com.ss.android.vesdk.clipparam.VECommonClipParam[] r19, com.ss.android.vesdk.clipparam.VECommonClipParam[] r20, java.lang.String[] r21, com.ss.android.vesdk.VEEditor.VIDEO_RATIO r22) {
        /*
            Method dump skipped, instructions count: 554
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.vesdk.VEEditor.initWithStruct(com.ss.android.vesdk.clipparam.VECommonClipParam[], com.ss.android.vesdk.clipparam.VECommonClipParam[], java.lang.String[], com.ss.android.vesdk.VEEditor$VIDEO_RATIO):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0478 A[Catch: all -> 0x04fc, TryCatch #1 {, blocks: (B:4:0x0005, B:6:0x0009, B:8:0x0016, B:10:0x001c, B:12:0x0051, B:14:0x005d, B:16:0x0063, B:18:0x006b, B:29:0x00f8, B:19:0x008d, B:21:0x0093, B:23:0x0099, B:24:0x009c, B:26:0x00d6, B:31:0x0101, B:32:0x0109, B:34:0x0115, B:36:0x011d, B:37:0x0146, B:38:0x0163, B:39:0x0166, B:40:0x016f, B:42:0x0226, B:44:0x022c, B:46:0x0234, B:47:0x0243, B:49:0x0250, B:51:0x0256, B:53:0x025e, B:54:0x026b, B:56:0x0280, B:57:0x028c, B:59:0x02a6, B:61:0x02ae, B:63:0x02b6, B:65:0x02be, B:66:0x02cf, B:68:0x02d5, B:69:0x02de, B:71:0x02e4, B:73:0x02e8, B:75:0x02f5, B:76:0x02f8, B:118:0x0480, B:120:0x0486, B:123:0x04ac, B:124:0x04ca, B:127:0x04ec, B:126:0x04de, B:121:0x0499, B:108:0x045d, B:110:0x0464, B:111:0x0470, B:113:0x0478, B:114:0x047b, B:122:0x04a7, B:78:0x02fb, B:79:0x030d, B:80:0x031f, B:81:0x032b, B:82:0x0338, B:83:0x0345, B:85:0x0349, B:87:0x034d, B:88:0x0355, B:90:0x0358, B:92:0x0365, B:93:0x036c, B:94:0x03aa, B:96:0x03ae, B:98:0x03b2, B:99:0x03ba, B:101:0x03bd, B:103:0x03c8, B:104:0x03cf, B:105:0x0446, B:106:0x0451, B:131:0x04f0, B:133:0x04f2, B:134:0x04fb), top: B:140:0x0005, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0486 A[Catch: all -> 0x04fc, TryCatch #1 {, blocks: (B:4:0x0005, B:6:0x0009, B:8:0x0016, B:10:0x001c, B:12:0x0051, B:14:0x005d, B:16:0x0063, B:18:0x006b, B:29:0x00f8, B:19:0x008d, B:21:0x0093, B:23:0x0099, B:24:0x009c, B:26:0x00d6, B:31:0x0101, B:32:0x0109, B:34:0x0115, B:36:0x011d, B:37:0x0146, B:38:0x0163, B:39:0x0166, B:40:0x016f, B:42:0x0226, B:44:0x022c, B:46:0x0234, B:47:0x0243, B:49:0x0250, B:51:0x0256, B:53:0x025e, B:54:0x026b, B:56:0x0280, B:57:0x028c, B:59:0x02a6, B:61:0x02ae, B:63:0x02b6, B:65:0x02be, B:66:0x02cf, B:68:0x02d5, B:69:0x02de, B:71:0x02e4, B:73:0x02e8, B:75:0x02f5, B:76:0x02f8, B:118:0x0480, B:120:0x0486, B:123:0x04ac, B:124:0x04ca, B:127:0x04ec, B:126:0x04de, B:121:0x0499, B:108:0x045d, B:110:0x0464, B:111:0x0470, B:113:0x0478, B:114:0x047b, B:122:0x04a7, B:78:0x02fb, B:79:0x030d, B:80:0x031f, B:81:0x032b, B:82:0x0338, B:83:0x0345, B:85:0x0349, B:87:0x034d, B:88:0x0355, B:90:0x0358, B:92:0x0365, B:93:0x036c, B:94:0x03aa, B:96:0x03ae, B:98:0x03b2, B:99:0x03ba, B:101:0x03bd, B:103:0x03c8, B:104:0x03cf, B:105:0x0446, B:106:0x0451, B:131:0x04f0, B:133:0x04f2, B:134:0x04fb), top: B:140:0x0005, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0499 A[Catch: all -> 0x04fc, TryCatch #1 {, blocks: (B:4:0x0005, B:6:0x0009, B:8:0x0016, B:10:0x001c, B:12:0x0051, B:14:0x005d, B:16:0x0063, B:18:0x006b, B:29:0x00f8, B:19:0x008d, B:21:0x0093, B:23:0x0099, B:24:0x009c, B:26:0x00d6, B:31:0x0101, B:32:0x0109, B:34:0x0115, B:36:0x011d, B:37:0x0146, B:38:0x0163, B:39:0x0166, B:40:0x016f, B:42:0x0226, B:44:0x022c, B:46:0x0234, B:47:0x0243, B:49:0x0250, B:51:0x0256, B:53:0x025e, B:54:0x026b, B:56:0x0280, B:57:0x028c, B:59:0x02a6, B:61:0x02ae, B:63:0x02b6, B:65:0x02be, B:66:0x02cf, B:68:0x02d5, B:69:0x02de, B:71:0x02e4, B:73:0x02e8, B:75:0x02f5, B:76:0x02f8, B:118:0x0480, B:120:0x0486, B:123:0x04ac, B:124:0x04ca, B:127:0x04ec, B:126:0x04de, B:121:0x0499, B:108:0x045d, B:110:0x0464, B:111:0x0470, B:113:0x0478, B:114:0x047b, B:122:0x04a7, B:78:0x02fb, B:79:0x030d, B:80:0x031f, B:81:0x032b, B:82:0x0338, B:83:0x0345, B:85:0x0349, B:87:0x034d, B:88:0x0355, B:90:0x0358, B:92:0x0365, B:93:0x036c, B:94:0x03aa, B:96:0x03ae, B:98:0x03b2, B:99:0x03ba, B:101:0x03bd, B:103:0x03c8, B:104:0x03cf, B:105:0x0446, B:106:0x0451, B:131:0x04f0, B:133:0x04f2, B:134:0x04fb), top: B:140:0x0005, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean _compile(java.lang.String r22, java.lang.String r23, com.ss.android.vesdk.VEVideoEncodeSettings r24, com.ss.android.vesdk.VEAudioEncodeSettings r25) {
        /*
            Method dump skipped, instructions count: 1296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.vesdk.VEEditor._compile(java.lang.String, java.lang.String, com.ss.android.vesdk.VEVideoEncodeSettings, com.ss.android.vesdk.VEAudioEncodeSettings):boolean");
    }

    public boolean compile(String str, String str2, VEVideoEncodeSettings vEVideoEncodeSettings, VEAudioEncodeSettings vEAudioEncodeSettings, VEListener.VEEditorCompileListener vEEditorCompileListener) {
        this.mCompileListener = vEEditorCompileListener;
        return _compile(str, str2, vEVideoEncodeSettings, vEAudioEncodeSettings);
    }

    public static VEEditor genReverseVideo(VEEditorResManager vEEditorResManager, VETimelineParams vETimelineParams, int i, int i2, InterfaceC1755670vgA interfaceC1755670vgA) {
        return genReverseVideo(vEEditorResManager, vETimelineParams, -1, -1, i, i2, interfaceC1755670vgA);
    }

    public int addTrackFilter(int i, int i2, VEBaseFilterParam vEBaseFilterParam, int i3, int i4) {
        return ((C1755330vfc) this.mWrapperFilter).LIZJ(i, i2, vEBaseFilterParam, i3, i4);
    }

    public int addWaterMarkForGifHigh(String str, double d, double d2, double d3, double d4) {
        this.waterMarkFile = str;
        this.waterMarkWidth = d;
        this.waterMarkHeight = d2;
        this.waterMarkOffsetX = d3;
        this.waterMarkOffsetY = d4;
        return 0;
    }

    public int enableFilterEffectWithTag(int i, String str, int i2, int i3, String str2) {
        return ((C1755330vfc) this.mWrapperFilter).LJ(i, str, i2, i3, str2);
    }

    public int faceCoverLoad(int i, String[] strArr, int i2, String str, boolean z) {
        return this.mVideoEditor.faceCoverLoad(i, strArr, i2, str, z);
    }

    public int faceCoverSet(int i, double d, double d2, String str, boolean z) {
        return this.mVideoEditor.faceCoverSet(i, d, d2, str, z);
    }

    public int getImages(int[] iArr, int i, int i2, GET_FRAMES_FLAGS get_frames_flags, InterfaceC730850Seu interfaceC730850Seu) {
        return getImages(iArr, i, i2, false, get_frames_flags, interfaceC730850Seu);
    }

    public void setDisplayState(float f, float f2, float f3, int i, int i2) throws JSONException {
        setDisplayState(f, f2, f3, i, i2, 0);
    }

    public int addImageSticker(String str, float f, float f2, float f3, float f4) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "addImageSticker STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJL();
    }

    public int addImageStickerWithRatio(String str, float f, float f2, float f3, float f4) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "addImageStickerWithRatio STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJ();
    }

    public int enableFilterEffect(int i, String str, boolean z, int i2, int i3) {
        return ((C1755330vfc) this.mWrapperFilter).LJ(i, str, i2, i3, "");
    }

    public int processPanEvent(float f, float f2, float f3, float f4, float f5) {
        if (this.mSurfaceWidth != 0 && this.mSurfaceHeight != 0) {
            return this.mVideoEditor.processPanEvent(f, f2, f3, f4, f5);
        }
        return -105;
    }

    public int setEffectInputText(int i, String str, int i2, int i3, String str2) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "setEffectInputText STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJL();
    }

    public int[] addAudioEffects(int i, int i2, int[] iArr, int[] iArr2, VEAudioEffectBean[] vEAudioEffectBeanArr) {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        c1755330vfc.getClass();
        C1765120vvP.LJIIIIZZ("VEEditor_VEFilterInvoker", "addAudioEffects...");
        int length = iArr.length;
        int[] iArr3 = new int[length];
        int[] iArr4 = new int[length];
        int[] iArr5 = new int[length];
        String[] strArr = new String[length];
        for (int i3 = 0; i3 < length; i3++) {
            iArr3[i3] = i;
            iArr4[i3] = i2;
            strArr[i3] = "audio effect";
            iArr5[i3] = 1;
        }
        int[] iArrAddFilters = c1755330vfc.LIZIZ.addFilters(iArr3, strArr, iArr, iArr2, iArr4, iArr5);
        for (int i4 = 0; i4 < length; i4++) {
            c1755330vfc.LJI(iArrAddFilters[i4], vEAudioEffectBeanArr[i4]);
        }
        return iArrAddFilters;
    }

    public int addWaterMark(String str, double d, double d2, double d3, double d4) {
        C1765120vvP.LJIIIIZZ("VEEditor", "addWaterMark...");
        TEInterface tEInterface = this.mVideoEditor;
        return tEInterface.addWaterMark(new String[]{str}, null, new int[]{0}, new int[]{tEInterface.getDuration()}, d3, d4, d, d2);
    }

    public int getCompileFirstFrame(Bitmap bitmap, int i, int i2, VEGetCompileFirstFrameType vEGetCompileFirstFrameType, InterfaceC1755740vgH interfaceC1755740vgH) {
        if (this.mIsDestroying.get()) {
            C1765120vvP.LJIIIIZZ("VEEditor", "no need to getCompileFirstFrame, is destroying, just return");
            return -1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCompileFirstFrame bitmap = ");
        sb.append(bitmap);
        sb.append(", listener = ");
        sb.append(interfaceC1755740vgH);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        return this.mVideoEditor.getCompileFirstFrame(bitmap, i, i2, vEGetCompileFirstFrameType.ordinal(), this.mGetCompileFirstFrameCallback);
    }

    public int addEqualizer(int i, int i2, int i3, int i4, int i5) {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        int[] iArrAddFilters = c1755330vfc.LIZIZ.addFilters(new int[]{i}, new String[]{"audio equalizer"}, new int[]{i4}, new int[]{i5}, new int[]{i2}, new int[]{1});
        TEInterface tEInterface = c1755330vfc.LIZIZ;
        int i6 = iArrAddFilters[0];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(i3);
        tEInterface.setFilterParam(i6, "preset_id", StringBuilderCache.release(sb));
        return iArrAddFilters[0];
    }

    public int addFFmpegPitchTempo(int i, float f, float f2, int i2, int i3) {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        int[] iArrAddFilters = c1755330vfc.LIZIZ.addFilters(new int[]{i}, new String[]{"audio ffmpeg pitch tempo"}, new int[]{i2}, new int[]{i3}, new int[]{1}, new int[]{1});
        TEInterface tEInterface = c1755330vfc.LIZIZ;
        int i4 = iArrAddFilters[0];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(f);
        tEInterface.setFilterParam(i4, "pitch_scale", StringBuilderCache.release(sb));
        TEInterface tEInterface2 = c1755330vfc.LIZIZ;
        int i5 = iArrAddFilters[0];
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("");
        sb2.append(f2);
        tEInterface2.setFilterParam(i5, "time_ratio", StringBuilderCache.release(sb2));
        return iArrAddFilters[0];
    }

    public int[] addSegmentVolume(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, float[] fArr) {
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        c1755560vfz.getClass();
        int length = iArr3.length;
        String[] strArr = new String[length];
        int[] iArr5 = new int[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = "audio volume filter";
            iArr5[i] = 1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addSegmentVolume ");
        sb.append(Arrays.toString(iArr));
        sb.append("  trackTypes ");
        sb.append(Arrays.toString(iArr2));
        sb.append(" volumes ");
        sb.append(Arrays.toString(fArr));
        C1765120vvP.LIZ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb));
        int[] iArrAddFilters = c1755560vfz.LIZIZ.addFilters(iArr, strArr, iArr3, iArr4, iArr2, iArr5);
        for (int i2 = 0; i2 < length; i2++) {
            TEInterface tEInterface = c1755560vfz.LIZIZ;
            int i3 = iArrAddFilters[i2];
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("");
            sb2.append(fArr[i2]);
            tEInterface.setFilterParam(i3, "audio volume", StringBuilderCache.release(sb2));
        }
        return iArrAddFilters;
    }

    public int initMV(String str, String[] strArr, String[] strArr2, int[] iArr, boolean z) {
        InterfaceC1755380vfh interfaceC1755380vfh = this.mWrapperMV;
        if (interfaceC1755380vfh == null) {
            C1765120vvP.LIZJ("VEEditor", "MV IS NOT SUPPORT !!!");
            return -900;
        }
        return interfaceC1755380vfh.LJIIZILJ();
    }

    public int replaceComposerNodesWithTag(String[] strArr, int i, String[] strArr2, int i2, String[] strArr3) {
        int effectParams;
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        synchronized (c1755330vfc.LIZ) {
            VEEffectParams vEEffectParams = new VEEffectParams();
            vEEffectParams.TYPE = VEEffectParams.EFFECT_TYPE_REPLACE_COMPOSER_WITH_TAG;
            vEEffectParams.intValueOne = i;
            vEEffectParams.intValueTwo = i2;
            vEEffectParams.stringArrayOne = new ArrayList<>(Arrays.asList(strArr));
            vEEffectParams.stringArrayTwo = new ArrayList<>(Arrays.asList(strArr2));
            vEEffectParams.stringArrayThree = new ArrayList<>(Arrays.asList(strArr3));
            C1765120vvP.LJIIIIZZ("VEEditor_VEFilterInvoker", "replaceComposerNodes...");
            effectParams = c1755330vfc.LIZIZ.setEffectParams(vEEffectParams);
        }
        return effectParams;
    }

    public int updateMVResources(String str, String[] strArr, String[] strArr2, int[] iArr, boolean z) {
        InterfaceC1755380vfh interfaceC1755380vfh = this.mWrapperMV;
        if (interfaceC1755380vfh == null) {
            C1765120vvP.LIZJ("VEEditor", "MV IS NOT SUPPORT !!!");
            return -900;
        }
        return interfaceC1755380vfh.LJIILJJIL();
    }

    public static VEEditor genReverseVideo2(VEEditorResManager vEEditorResManager, VERecordData vERecordData, int i, int i2, InterfaceC1755670vgA interfaceC1755670vgA) throws JSONException {
        VEVideoEncodeSettings vEVideoEncodeSettingsBuild;
        C1765120vvP.LJIIIIZZ("VEEditor", "genReverseVideo2 with recordData.");
        if (vERecordData.getSegmentData() != null && vERecordData.getSegmentData().size() > 1) {
            VEVideoEncodeSettings.Builder builder = new VEVideoEncodeSettings.Builder(2);
            builder.setVideoRes(i, i2);
            builder.setResizeMode(1);
            builder.setFps(30);
            builder.setSupportHwEnc(false);
            builder.setSWCRF(13);
            builder.setGopSize(1);
            builder.setWatermarkParam(null);
            builder.setEncodeProfile(VEVideoEncodeSettings.ENCODE_PROFILE.ENCODE_PROFILE_BASELINE);
            builder.setEncodePreset(VEVideoEncodeSettings.ENCODE_PRESET.ENCODE_LEVEL_ULTRAFAST);
            builder.setEnableRemuxVideo(false, false);
            vEVideoEncodeSettingsBuild = builder.build();
        } else {
            VEVideoEncodeSettings.Builder builder2 = new VEVideoEncodeSettings.Builder(2);
            builder2.setVideoRes(i, i2);
            builder2.setFps(30);
            builder2.setSupportHwEnc(false);
            builder2.setSWCRF(13);
            builder2.setGopSize(1);
            builder2.setWatermarkParam(null);
            builder2.setEncodeProfile(VEVideoEncodeSettings.ENCODE_PROFILE.ENCODE_PROFILE_BASELINE);
            builder2.setEncodePreset(VEVideoEncodeSettings.ENCODE_PRESET.ENCODE_LEVEL_ULTRAFAST);
            builder2.setEnableRemuxVideo(false, false);
            vEVideoEncodeSettingsBuild = builder2.build();
        }
        VEEditor vEEditor = new VEEditor(vEEditorResManager.getWorkspace());
        int iInit = vEEditor.init(vERecordData, false, false);
        if (iInit != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("genReverseVideo2 init error:");
            sb.append(iInit);
            C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb));
            return null;
        }
        genReverseVideoWithEditor(vEEditor, vEEditorResManager, vEVideoEncodeSettingsBuild, true, interfaceC1755670vgA);
        return vEEditor;
    }

    public int setColorFilter(String str, String str2, float f, float f2, boolean z) {
        return ((C1755330vfc) this.mWrapperFilter).LJIIIIZZ(str, str2, f, f2, z);
    }

    public static VEEditor genReverseVideoWithEditor(VEEditor vEEditor, VEEditorResManager vEEditorResManager, VEVideoEncodeSettings vEVideoEncodeSettings, boolean z, InterfaceC1755670vgA interfaceC1755670vgA) throws JSONException {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        VEVideoEncodeSettings vEVideoEncodeSettingsBuild = vEVideoEncodeSettings;
        System.currentTimeMillis();
        cancelCompileProbe();
        TEReverseCallback tEReverseCallback = new TEReverseCallback();
        tEReverseCallback.setListener(interfaceC1755670vgA);
        vEEditorResManager.mReverseDone = false;
        if (vEVideoEncodeSettingsBuild == null) {
            C1765120vvP.LJIIIIZZ("VEEditor", "using default video setting for genReverseVideo2");
            VEVideoEncodeSettings.Builder builder = new VEVideoEncodeSettings.Builder(2);
            builder.setVideoRes(-1, -1);
            builder.setResizeMode(1);
            builder.setFps(30);
            builder.setSupportHwEnc(false);
            builder.setSWCRF(13);
            builder.setGopSize(1);
            builder.setWatermarkParam(null);
            builder.setEncodeProfile(VEVideoEncodeSettings.ENCODE_PROFILE.ENCODE_PROFILE_BASELINE);
            builder.setEncodePreset(VEVideoEncodeSettings.ENCODE_PRESET.ENCODE_LEVEL_ULTRAFAST);
            vEVideoEncodeSettingsBuild = builder.build();
        }
        genReverseCount++;
        vEEditorResManager.clearReverseCacheFiles();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(genReverseCount);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(0);
        String strGenReverseVideoPath = vEEditorResManager.genReverseVideoPath(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(genReverseCount);
        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb2.append(1);
        String strGenReverseVideoPath2 = vEEditorResManager.genReverseVideoPath(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(genReverseCount);
        sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb3.append(0);
        String strGenSeqAudioPath = vEEditorResManager.genSeqAudioPath(StringBuilderCache.release(sb3));
        vEEditor.setOnInfoListener(new C1755430vfm(vEEditor, z, strGenReverseVideoPath, strGenReverseVideoPath2, tEReverseCallback, strGenSeqAudioPath, vEEditorResManager, interfaceC1755670vgA));
        vEEditor.setOnErrorListener(new C1755690vgC(vEEditor, interfaceC1755670vgA));
        if (!vEVideoEncodeSettingsBuild.isEnableHdr10BitEncode() && vEEditor.mVideoEditor.getNativeHandler() != 0) {
            vEEditor.mVideoEditor.setCompileColorTransferCharacteristic(1);
        }
        vEEditor.compile(strGenReverseVideoPath, strGenSeqAudioPath, vEVideoEncodeSettingsBuild);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("mWorkSpace", vEEditorResManager.getWorkspace());
            String[] strArr = vEEditorResManager.mVideoPaths;
            if (strArr != null) {
                string = Arrays.toString(strArr);
            } else {
                string = null;
            }
            jSONObject.put("mVideoPaths", string);
            String[] strArr2 = vEEditorResManager.mAudioPaths;
            if (strArr2 != null) {
                string2 = Arrays.toString(strArr2);
            } else {
                string2 = null;
            }
            jSONObject.put("mAudioPaths", string2);
            String[] strArr3 = vEEditorResManager.mTransitions;
            if (strArr3 != null) {
                string3 = Arrays.toString(strArr3);
            } else {
                string3 = null;
            }
            jSONObject.put("mTransitions", string3);
            String[] strArr4 = vEEditorResManager.mReverseVideoPath;
            if (strArr4 != null) {
                string4 = Arrays.toString(strArr4);
            } else {
                string4 = null;
            }
            jSONObject.put("mReverseVideoPath", string4);
            String[] strArr5 = vEEditorResManager.mReverseAudioPaths;
            if (strArr5 != null) {
                string5 = Arrays.toString(strArr5);
            } else {
                string5 = null;
            }
            jSONObject.put("mReverseAudioPaths", string5);
            jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, 0);
            C1765520vw3.onEvent("vesdk_event_editor_reverse_video", jSONObject, "business");
            return vEEditor;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VEEditor", "genReverseVideoWithEditor", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return vEEditor;
        }
    }

    public int addRepeatEffect(int i, int i2, int i3, int i4, int i5) {
        boolean z;
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        synchronized (c1755330vfc.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addRepeatEffect... ");
            sb.append(i);
            sb.append(" ");
            sb.append(i2);
            sb.append(" ");
            sb.append(i3);
            sb.append(" ");
            sb.append(i4);
            sb.append(" ");
            sb.append(i5);
            C1765120vvP.LJIIIIZZ("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
            cancelCompileProbe();
            if (c1755330vfc.LIZIZ.getCurState() != -20000) {
                z = true;
                int iStop = c1755330vfc.LIZIZ.stop();
                if (iStop != 0 && iStop != -101) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("pauseSync failed in addRepeatEffect, ret ");
                    sb2.append(iStop);
                    C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb2));
                    return -1;
                }
            } else {
                z = false;
            }
            int[] iArrAddFilters = c1755330vfc.LIZIZ.addFilters(new int[]{i}, new String[]{"timeEffect repeating"}, new int[]{i3}, new int[]{c1755330vfc.LIZIZ.getDuration()}, new int[]{i2}, new int[]{6});
            int i6 = iArrAddFilters[0];
            c1755330vfc.LJI = i6;
            TEInterface tEInterface = c1755330vfc.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("");
            sb3.append(i5);
            tEInterface.setFilterParam(i6, "timeEffect repeating duration", StringBuilderCache.release(sb3));
            TEInterface tEInterface2 = c1755330vfc.LIZIZ;
            int i7 = iArrAddFilters[0];
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("");
            sb4.append(i4);
            tEInterface2.setFilterParam(i7, "timeEffect repeating times", StringBuilderCache.release(sb4));
            if (z) {
                c1755330vfc.LIZIZ.createTimeline();
                c1755330vfc.LIZIZ.prepareEngine(0);
            }
            C1755910vgY c1755910vgY = new C1755910vgY();
            c1755910vgY.LIZJ("iesve_veeditor_time_effect_id", "repeat");
            C1763960vtX.LIZJ("iesve_veeditor_time_effect", 1, c1755910vgY);
            c1755330vfc.LIZ.getTEMonitorFilterMgr().getClass();
            return iArrAddFilters[0];
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0168  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int setColorFilterNew(java.lang.String r7, java.lang.String r8, float r9, float r10, float r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.vesdk.VEEditor.setColorFilterNew(java.lang.String, java.lang.String, float, float, float):int");
    }

    public int addAudioTrack(String str, int i, int i2, int i3, int i4, boolean z) {
        return addAudioTrack(str, i, i2, i3, i4, z, false);
    }

    public int addExternalVideoTrack(String str, int i, int i2, int i3, int i4, int i5) {
        return addExternalVideoTrackWithFileInfo(str, null, i, i2, i3, i4, i5);
    }

    public int[] addFilterEffectsWithTag(int[] iArr, int[] iArr2, String[] strArr, int[] iArr3, int[] iArr4, String[] strArr2) {
        return ((C1755330vfc) this.mWrapperFilter).LIZ(iArr, iArr2, strArr, iArr3, iArr4, strArr2);
    }

    public int faceCoverScale(int i, double d, double d2, double d3, String str, boolean z) {
        return this.mVideoEditor.faceCoverScale(i, d, d2, d3, str, z);
    }

    public int updateAudioTrack(int i, int i2, int i3, int i4, int i5, boolean z) {
        return updateAudioTrack(i, i2, i3, i4, i5, z, false);
    }

    public int[] addFilterEffects(int[] iArr, int[] iArr2, String[] strArr, boolean[] zArr, int[] iArr3, int[] iArr4) {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        c1755330vfc.getClass();
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i = 0; i < length; i++) {
            strArr2[i] = "";
        }
        return c1755330vfc.LIZ(iArr, iArr2, strArr, iArr3, iArr4, strArr2);
    }

    public int setSrtAudioInfo(int i, int i2, int i3, int i4, int i5, boolean z) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "setSrtAudioInfo STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJIJLIJ();
    }

    public int setStickerAnimation(int i, boolean z, String str, int i2, String str2, int i3) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "setStickerAnimation STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJIJIL();
    }

    public static VEEditor genReverseVideo2(VEEditorResManager vEEditorResManager, VETimelineParams vETimelineParams, VEVideoEncodeSettings vEVideoEncodeSettings, int i, int i2, InterfaceC1755670vgA interfaceC1755670vgA) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("genReverseVideo2 with param:startTime:");
        sb.append(i);
        sb.append("endTime:");
        sb.append(i2);
        C1765120vvP.LJIIIIZZ("VEEditor", StringBuilderCache.release(sb));
        float[] fArr = new float[vETimelineParams.speed.length];
        int i3 = 0;
        while (true) {
            double[] dArr = vETimelineParams.speed;
            if (i3 >= dArr.length) {
                break;
            }
            fArr[i3] = (float) dArr[i3];
            i3++;
        }
        VEEditor vEEditor = new VEEditor(vEEditorResManager.getWorkspace());
        int iInit2 = vEEditor.init2(vETimelineParams.videoFilePaths, vETimelineParams.vTrimIn, vETimelineParams.vTrimOut, null, vETimelineParams.audioFilePaths, vETimelineParams.aTrimIn, vETimelineParams.aTrimOut, fArr, fArr, vETimelineParams.rotate, VIDEO_RATIO.VIDEO_OUT_RATIO_ORIGINAL);
        if (iInit2 != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("genReverseVideo2 init2 error:");
            sb2.append(iInit2);
            C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb2));
            return null;
        }
        vEEditor.setTimeRange(i, i2, SET_RANGE_MODE.EDITOR_TIMERANGE_FLAG_AFTER_SPEED);
        genReverseVideoWithEditor(vEEditor, vEEditorResManager, vEVideoEncodeSettings, true, interfaceC1755670vgA);
        return vEEditor;
    }

    public int addFadeInFadeOut(int i, int i2, int i3, int i4, int i5, int i6) {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        int[] iArrAddFilters = c1755330vfc.LIZIZ.addFilters(new int[]{i}, new String[]{"audio fading"}, new int[]{i3}, new int[]{i4}, new int[]{i2}, new int[]{1});
        TEInterface tEInterface = c1755330vfc.LIZIZ;
        int i7 = iArrAddFilters[0];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(i5 * 1000);
        tEInterface.setFilterParam(i7, "fade_int_length", StringBuilderCache.release(sb));
        TEInterface tEInterface2 = c1755330vfc.LIZIZ;
        int i8 = iArrAddFilters[0];
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("");
        sb2.append(i6 * 1000);
        tEInterface2.setFilterParam(i8, "fade_out_length", StringBuilderCache.release(sb2));
        return iArrAddFilters[0];
    }

    public int addPitchTempo(int i, int i2, float f, float f2, int i3, int i4) {
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        int[] iArrAddFilters = c1755330vfc.LIZIZ.addFilters(new int[]{i}, new String[]{"audio pitch tempo"}, new int[]{i3}, new int[]{i4}, new int[]{i2}, new int[]{1});
        TEInterface tEInterface = c1755330vfc.LIZIZ;
        int i5 = iArrAddFilters[0];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(f);
        tEInterface.setFilterParam(i5, "pitch_scale", StringBuilderCache.release(sb));
        TEInterface tEInterface2 = c1755330vfc.LIZIZ;
        int i6 = iArrAddFilters[0];
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("");
        sb2.append(f2);
        tEInterface2.setFilterParam(i6, "time_ratio", StringBuilderCache.release(sb2));
        return iArrAddFilters[0];
    }

    public int getImages(int[] iArr, int i, int i2, boolean z, GET_FRAMES_FLAGS get_frames_flags, InterfaceC730850Seu interfaceC730850Seu) {
        int images;
        synchronized (this) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getImages... width:");
            sb.append(i);
            sb.append(", height:");
            sb.append(i2);
            sb.append(", flags:");
            sb.append(get_frames_flags);
            sb.append(", isRough: ");
            sb.append(z);
            C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
            if (i == 0 || i2 == 0) {
                C1765120vvP.LIZJ("VEEditor", "getImages error, size invalid");
                images = -100;
            } else {
                this.mGetImageListener = interfaceC730850Seu;
                this.mVideoEditor.setGetImageCallback(this.mGetImageCallback);
                images = this.mVideoEditor.getImages(iArr, i, i2, z, get_frames_flags.getValue());
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, images);
                jSONObject.put("has_effect", 1);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ve.VEEditor", "gima", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            C1765520vw3.onEvent("vesdk_editor_get_frame", jSONObject, "performance");
        }
        return images;
    }

    public int initMV(String str, String[] strArr, String[] strArr2, String str2, int i, int i2) {
        InterfaceC1755380vfh interfaceC1755380vfh = this.mWrapperMV;
        if (interfaceC1755380vfh == null) {
            C1765120vvP.LIZJ("VEEditor", "MV IS NOT SUPPORT !!!");
            return -900;
        }
        return interfaceC1755380vfh.LIZIZ();
    }

    public void setDisplayState(float f, float f2, float f3, int i, int i2, int i3) throws JSONException {
        C1755910vgY c1755910vgY = new C1755910vgY();
        c1755910vgY.LIZ(f, "iesve_veeditor_video_scale_width");
        c1755910vgY.LIZ(f2, "iesve_veeditor_video_scale_heigh");
        C1763960vtX.LIZJ("iesve_veeditor_video_scale", 1, c1755910vgY);
        this.rotate = f3;
        this.scaleW = f2;
        this.scaleH = f2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setDisplayState... ");
        sb.append(f);
        sb.append(" ");
        sb.append(f2);
        sb.append(" ");
        sb.append(f3);
        sb.append(" ");
        sb.append(i);
        sb.append(" ");
        sb.append(i2);
        sb.append(" ");
        sb.append(i3);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("scaleW", String.valueOf(f));
            jSONObject.put("scaleH", String.valueOf(f2));
            jSONObject.put("degree", String.valueOf(f3));
            jSONObject.put("transX", String.valueOf(i));
            jSONObject.put("transY", String.valueOf(i2));
            C1765520vw3.onEvent("vesdk_event_editor_scale_rotate_trans", jSONObject, "business");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VEEditor", "setDisplayState", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.mVideoEditor.setDisplayState(f, f2, f3, 0.0f, i, i2, i3);
    }

    public int addSlowMotionEffect(int i, int i2, int i3, int i4, float f, float f2) {
        boolean z;
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        synchronized (c1755330vfc.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addSlowMotionEffect... ");
            sb.append(i);
            sb.append(" ");
            sb.append(i2);
            sb.append(" ");
            sb.append(i3);
            sb.append(" ");
            sb.append(i4);
            sb.append(" ");
            sb.append(f);
            sb.append(" ");
            sb.append(f2);
            C1765120vvP.LJIIIIZZ("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
            cancelCompileProbe();
            if (c1755330vfc.LIZIZ.getCurState() != -20000) {
                z = true;
                int iStop = c1755330vfc.LIZIZ.stop();
                if (iStop != 0 && iStop != -101) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("pauseSync failed in addSlowMotionEffect, ret ");
                    sb2.append(iStop);
                    C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb2));
                    return -1;
                }
            } else {
                z = false;
            }
            int[] iArrAddFilters = c1755330vfc.LIZIZ.addFilters(new int[]{i}, new String[]{"timeEffect slow motion"}, new int[]{i3}, new int[]{c1755330vfc.LIZIZ.getDuration()}, new int[]{i2}, new int[]{6});
            int i5 = iArrAddFilters[0];
            c1755330vfc.LJI = i5;
            TEInterface tEInterface = c1755330vfc.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("");
            sb3.append(i4);
            tEInterface.setFilterParam(i5, "timeEffect slow motion duration", StringBuilderCache.release(sb3));
            TEInterface tEInterface2 = c1755330vfc.LIZIZ;
            int i6 = iArrAddFilters[0];
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("");
            sb4.append(f);
            tEInterface2.setFilterParam(i6, "timeEffect slow motion speed", StringBuilderCache.release(sb4));
            TEInterface tEInterface3 = c1755330vfc.LIZIZ;
            int i7 = iArrAddFilters[0];
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("");
            sb5.append(f2);
            tEInterface3.setFilterParam(i7, "timeEffect fast motion speed", StringBuilderCache.release(sb5));
            if (z) {
                c1755330vfc.LIZIZ.createTimeline();
                c1755330vfc.LIZIZ.prepareEngine(0);
            }
            C1755910vgY c1755910vgY = new C1755910vgY();
            c1755910vgY.LIZJ("iesve_veeditor_time_effect_id", "slow");
            C1763960vtX.LIZJ("iesve_veeditor_time_effect", 1, c1755910vgY);
            c1755330vfc.LIZ.getTEMonitorFilterMgr().getClass();
            return iArrAddFilters[0];
        }
    }

    public int enableAudioCommonFilter(int i, int i2, String str, byte[] bArr, int i3, InterfaceC1098760ead interfaceC1098760ead) {
        int i4;
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        c1755330vfc.getClass();
        C1765120vvP.LJI("VEEditor_VEFilterInvoker", "enableAudioCommonFilter...");
        cancelCompileProbe();
        int duration = c1755330vfc.LIZIZ.getDuration();
        TETrackIndexManager trackIndexManager = c1755330vfc.LIZ.getTrackIndexManager();
        if (i == 1) {
            i4 = 1;
        } else {
            i4 = 2;
        }
        int iLIZIZ = trackIndexManager.LIZIZ(i4, i2);
        if (str.equals("")) {
            int[] iArrAddFilters = c1755330vfc.LIZIZ.addFilters(new int[]{iLIZIZ}, new String[]{"audio original filter"}, new int[]{i3}, new int[]{duration}, new int[]{i}, new int[]{1});
            StringBuilder sb = StringBuilderCache.get();
            sb.append("audio original filter ");
            sb.append(iArrAddFilters[0]);
            sb.append(" seqIn: ");
            sb.append(i3);
            C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
            if (iArrAddFilters[0] < 0) {
                C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", "Add filter failed!");
                return -1;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("enableAudioOriginalFilter...filterIndex = ");
            sb2.append(iArrAddFilters[0]);
            sb2.append(", seqIn = ");
            sb2.append(i3);
            C1765120vvP.LJI("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb2));
            return iArrAddFilters[0];
        }
        int[] iArrAddFilters2 = c1755330vfc.LIZIZ.addFilters(new int[]{iLIZIZ}, new String[]{"audio common filter"}, new int[]{i3}, new int[]{duration}, new int[]{i}, new int[]{1});
        if (iArrAddFilters2[0] < 0) {
            C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", "Add filter failed!");
            return -1;
        }
        long[] jArr = new long[1];
        int iPreprocessAudioTrackForFilter = c1755330vfc.LIZIZ.preprocessAudioTrackForFilter(i, iLIZIZ, str, bArr, jArr);
        byte[] audioCommonFilterPreprocessResult = c1755330vfc.LIZIZ.getAudioCommonFilterPreprocessResult(jArr[0]);
        if (interfaceC1098760ead != null) {
            interfaceC1098760ead.LIZ(iPreprocessAudioTrackForFilter, str, audioCommonFilterPreprocessResult);
        }
        if (iPreprocessAudioTrackForFilter != 0) {
            C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", "Add filter preprocess failed!");
            return -1;
        }
        c1755330vfc.LIZIZ.setFilterParam(iArrAddFilters2[0], "audio_common_filter_params", str);
        c1755330vfc.LIZIZ.setFilterParam(iArrAddFilters2[0], "audio_common_filter_preresult", audioCommonFilterPreprocessResult);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("enableAudioCommonFilter...filterIndex ");
        sb3.append(iArrAddFilters2[0]);
        sb3.append(", seqIn = ");
        sb3.append(i3);
        C1765120vvP.LJI("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb3));
        return iArrAddFilters2[0];
    }

    public int addAudioTrack(String str, int i, int i2, int i3, int i4, boolean z, boolean z2) {
        return addAudioTrackWithInfo(str, null, i, i2, i3, i4, z, z2);
    }

    public int addSticker(String str, int i, int i2, float f, float f2, float f3, float f4) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "addSticker STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJJJLL();
    }

    public int beginAudioExtendToFile(String str, String str2, String str3, float f, float f2, float f3, InterfaceC1755980vgf interfaceC1755980vgf) {
        C1755580vg1 c1755580vg1 = (C1755580vg1) this.mWrapperAudioExtend;
        c1755580vg1.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("audioExtendToFile start from ");
        sb.append(f2);
        sb.append(" TO ");
        sb.append(f3);
        sb.append(". Target to(seconds):");
        sb.append(f);
        C1765120vvP.LJIIIIZZ("VEEditor_VESmartBGMInvoker", StringBuilderCache.release(sb));
        return c1755580vg1.LIZ.beginAudioExtendToFile(str, str2, str3, f, f2, f3, interfaceC1755980vgf);
    }

    public static VEEditor genReverseVideo(VEEditorResManager vEEditorResManager, VETimelineParams vETimelineParams, int i, int i2, int i3, int i4, InterfaceC1755670vgA interfaceC1755670vgA) {
        VEVideoEncodeSettings vEVideoEncodeSettingsBuild;
        String[] strArr = vETimelineParams.videoFilePaths;
        if (strArr != null && strArr.length > 1) {
            VEVideoEncodeSettings.Builder builder = new VEVideoEncodeSettings.Builder(2);
            builder.setVideoRes(i, i2);
            builder.setResizeMode(1);
            builder.setFps(30);
            builder.setSupportHwEnc(false);
            builder.setSWCRF(13);
            builder.setGopSize(1);
            builder.setWatermarkParam(null);
            builder.setEncodeProfile(VEVideoEncodeSettings.ENCODE_PROFILE.ENCODE_PROFILE_BASELINE);
            builder.setEncodePreset(VEVideoEncodeSettings.ENCODE_PRESET.ENCODE_LEVEL_ULTRAFAST);
            builder.setEnableRemuxVideo(false, false);
            vEVideoEncodeSettingsBuild = builder.build();
        } else {
            VEVideoEncodeSettings.Builder builder2 = new VEVideoEncodeSettings.Builder(2);
            builder2.setVideoRes(-1, -1);
            builder2.setFps(30);
            builder2.setSupportHwEnc(false);
            builder2.setSWCRF(13);
            builder2.setGopSize(1);
            builder2.setWatermarkParam(null);
            builder2.setEncodeProfile(VEVideoEncodeSettings.ENCODE_PROFILE.ENCODE_PROFILE_BASELINE);
            builder2.setEncodePreset(VEVideoEncodeSettings.ENCODE_PRESET.ENCODE_LEVEL_ULTRAFAST);
            builder2.setEnableRemuxVideo(false, false);
            vEVideoEncodeSettingsBuild = builder2.build();
        }
        return genReverseVideo2(vEEditorResManager, vETimelineParams, vEVideoEncodeSettingsBuild, i3, i4, interfaceC1755670vgA);
    }

    public int addAudioCommonFilter(int i, int i2, String str, byte[] bArr, int i3, int i4, InterfaceC1098760ead interfaceC1098760ead) {
        int i5;
        C1755330vfc c1755330vfc = (C1755330vfc) this.mWrapperFilter;
        c1755330vfc.getClass();
        if (TextUtils.isEmpty(str)) {
            C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", "addAudioCommonFilter failed path is null or path not exist");
            return -205;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addAudioCommonFilter... trackType = ");
        sb.append(i);
        sb.append(", trackIndex = ");
        sb.append(i2);
        C1765120vvP.LJI("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
        cancelCompileProbe();
        TETrackIndexManager trackIndexManager = c1755330vfc.LIZ.getTrackIndexManager();
        if (i == 1) {
            i5 = 1;
        } else {
            i5 = 2;
        }
        int iLIZIZ = trackIndexManager.LIZIZ(i5, i2);
        int[] iArrAddFilters = c1755330vfc.LIZIZ.addFilters(new int[]{iLIZIZ}, new String[]{"audio common filter"}, new int[]{i3}, new int[]{i4}, new int[]{i}, new int[]{1});
        if (iArrAddFilters[0] < 0) {
            C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", "Add filter failed!");
            return -1;
        }
        long[] jArr = new long[1];
        int iPreprocessAudioTrackForFilter = c1755330vfc.LIZIZ.preprocessAudioTrackForFilter(i, iLIZIZ, str, bArr, jArr);
        byte[] audioCommonFilterPreprocessResult = c1755330vfc.LIZIZ.getAudioCommonFilterPreprocessResult(jArr[0]);
        if (interfaceC1098760ead != null) {
            interfaceC1098760ead.LIZ(iPreprocessAudioTrackForFilter, str, audioCommonFilterPreprocessResult);
        }
        if (iPreprocessAudioTrackForFilter != 0) {
            C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", "Add filter preprocess failed!");
            return -1;
        }
        c1755330vfc.LIZIZ.setFilterParam(iArrAddFilters[0], "audio_common_filter_params", str);
        c1755330vfc.LIZIZ.setFilterParam(iArrAddFilters[0], "audio_common_filter_preresult", audioCommonFilterPreprocessResult);
        return iArrAddFilters[0];
    }

    public int addExternalVideoTrackWithFileInfo(String str, String str2, int i, int i2, int i3, int i4, int i5) throws Throwable {
        String[] strArr;
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        synchronized (c1755560vfz.LIZ) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addExternalVideoTrack... ");
                sb.append(str);
                sb.append(", ");
                sb.append(i);
                sb.append(", ");
                sb.append(i2);
                sb.append(", ");
                sb.append(i3);
                sb.append(", ");
                sb.append(i4);
                sb.append(", ");
                sb.append(i5);
                C1765120vvP.LJI("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb));
                c1755560vfz.LIZIZ.stop();
                if (str2 == null) {
                    strArr = null;
                } else {
                    strArr = new String[]{str2};
                }
                try {
                    int iLIZ = c1755560vfz.LIZ.getTrackIndexManager().LIZ(2, c1755560vfz.LIZIZ.addExternalVideoTrack(new String[]{str}, strArr, new int[]{i3}, new int[]{i4}, new int[]{i}, new int[]{i2}, i5));
                    TEInterface tEInterface = c1755560vfz.LIZIZ;
                    tEInterface.setTimeRange(0, tEInterface.getDuration(), 1);
                    int iPrepareWithCallback = c1755560vfz.LIZ.prepareWithCallback(0);
                    if (iPrepareWithCallback != 0) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("addExternalVideoTrack Prepare Engine failed, ret = ");
                        sb2.append(iPrepareWithCallback);
                        C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb2));
                        return iPrepareWithCallback;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("file", str);
                        jSONObject.put("fileInfo", str2);
                        jSONObject.put("trimIn", i);
                        jSONObject.put("trimOut", i2);
                        jSONObject.put("sequenceIn", i3);
                        jSONObject.put("sequenceOut", i4);
                        jSONObject.put("layer", i5);
                        C1765520vw3.onEvent("vesdk_event_editor_external_video_track", jSONObject, "business");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ve.VESequenceInvoker", "addExternalVideoTrackWithFileInfo", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("addExternalVideoTrack success index:");
                    sb3.append(iLIZ);
                    C1765120vvP.LJI("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb3));
                    return iLIZ;
                } catch (Throwable th) {
                    th = th;
                    while (true) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    public int updateAudioTrack(int i, int i2, int i3, int i4, int i5, boolean z, boolean z2) {
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        synchronized (c1755560vfz.LIZ) {
            C1765120vvP.LJI("VEEditor_VESequenceInvoker", "updateAudioTrack...");
            if (i < 0) {
                return -100;
            }
            if (i3 <= i2 || i2 < 0) {
                return -100;
            }
            if (i5 <= i4 || i4 < 0) {
                return -100;
            }
            if (z2) {
                c1755560vfz.LIZIZ.stop();
            }
            int iUpdateAudioTrack = c1755560vfz.LIZIZ.updateAudioTrack(c1755560vfz.LIZ.getTrackIndexManager().LIZIZ(1, i), i4, i5, i2, i3, z, z2);
            if (z2) {
                TEInterface tEInterface = c1755560vfz.LIZIZ;
                tEInterface.setTimeRange(0, tEInterface.getDuration(), 1);
                int iPrepareWithCallback = c1755560vfz.LIZ.prepareWithCallback(0);
                if (iPrepareWithCallback != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("updateAudioTrack Prepare Engine failed, ret = ");
                    sb.append(iPrepareWithCallback);
                    C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb));
                    return iPrepareWithCallback;
                }
            }
            return iUpdateAudioTrack;
        }
    }

    public int init2(String[] strArr, int[] iArr, int[] iArr2, String[] strArr2, String[] strArr3, int[] iArr3, int[] iArr4, VIDEO_RATIO video_ratio) {
        return init2(strArr, iArr, iArr2, strArr2, strArr3, iArr3, iArr4, null, null, null, video_ratio);
    }

    public static int compileProbe(String str, String str2, int i, int i2, long j, long j2, String str3, InterfaceC1755990vgg interfaceC1755990vgg) {
        synchronized (mCompileProbeLock) {
            if (mCompileProbeRunning) {
                return -2;
            }
            mCompileProbeRunning = true;
            int i_compileProbe = _compileProbe(str, str2, i, i2, j, j2, str3, 1, 0, interfaceC1755990vgg, null);
            mCompileProbeRunning = false;
            return i_compileProbe;
        }
    }

    public int changeRes(String[] strArr, int[] iArr, int[] iArr2, String[] strArr2, String[] strArr3, int[] iArr3, int[] iArr4, VIDEO_RATIO video_ratio) {
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        c1755560vfz.getClass();
        C1765120vvP.LJI("VEEditor_VESequenceInvoker", "changeRes reInit...");
        int iStop = c1755560vfz.LIZIZ.stop();
        int iPrepareEngine = -1;
        if (iStop != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stop in changeRes failed, ret = ");
            sb.append(iStop);
            C1765120vvP.LJI("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb));
        } else {
            int iInit2 = c1755560vfz.LIZ.init2(strArr, iArr, iArr2, strArr2, strArr3, iArr3, iArr4, video_ratio);
            if (iInit2 != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("init2 in changeRes failed, ret = ");
                sb2.append(iInit2);
                C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb2));
                return iInit2;
            }
            c1755560vfz.LIZIZ.createTimeline();
            iPrepareEngine = c1755560vfz.LIZIZ.prepareEngine(-1);
            if (iPrepareEngine == 0) {
                c1755560vfz.LIZ.getTrackIndexManager().LIZLLL();
                return iPrepareEngine;
            }
        }
        return iPrepareEngine;
    }

    public int updateAudioTrack(int i, int i2, int i3, int i4, int i5, boolean z, int i6, int i7) {
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        synchronized (c1755560vfz.LIZ) {
            C1765120vvP.LJI("VEEditor_VESequenceInvoker", "updateAudioTrack...");
            if (i < 0) {
                return -100;
            }
            if (i3 <= i2 || i2 < 0) {
                return -100;
            }
            if (i5 <= i4 || i4 < 0) {
                return -100;
            }
            if (i7 <= i6 || i6 < 0) {
                return -100;
            }
            return c1755560vfz.LIZIZ.updateAudioTrack(c1755560vfz.LIZ.getTrackIndexManager().LIZIZ(1, i), i4, i5, i2, i3, z, i6, i7);
        }
    }

    public int addAudioTrack(String str, int i, int i2, int i3, int i4, boolean z, int i5, int i6) throws Throwable {
        int i7;
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        synchronized (c1755560vfz.LIZ) {
            try {
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("addAudioTrack... ");
                    sb.append(str);
                    sb.append(" In ");
                    sb.append(i);
                    sb.append(" Out ");
                    sb.append(i2);
                    sb.append(" SeqIn ");
                    sb.append(i3);
                    sb.append(" seqOut ");
                    sb.append(i4);
                    sb.append(" ");
                    sb.append(z);
                    sb.append(" ");
                    sb.append(i5);
                    sb.append(" ");
                    sb.append(i6);
                    C1765120vvP.LJIIIIZZ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb));
                    if (TextUtils.isEmpty(str)) {
                        return -100;
                    }
                    if (i2 <= i || i < 0) {
                        return -100;
                    }
                    if (i4 <= i3 || i3 < 0) {
                        return -100;
                    }
                    int iLIZ = c1755560vfz.LIZ.getTrackIndexManager().LIZ(1, c1755560vfz.LIZIZ.addAudioTrack(str, i3, i4, i, i2, z, i5, i6));
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
                        jSONObject.put("sequenceIn", i3);
                        jSONObject.put("sequenceOut", i4);
                        jSONObject.put("trimIn", i);
                        jSONObject.put("trimOut", i2);
                        if (iLIZ >= 0) {
                            i7 = 0;
                        } else {
                            i7 = iLIZ;
                        }
                        jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, i7);
                        C1765520vw3.onEvent("vesdk_event_editor_audio_track", jSONObject, "business");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ve.VESequenceInvoker", "addAudioTrack", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("addAudioTrack... ");
                    sb2.append(iLIZ);
                    C1765120vvP.LJIIIIZZ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb2));
                    return iLIZ;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public int addAudioTrackWithInfo(String str, String str2, int i, int i2, int i3, int i4, boolean z, boolean z2) throws Throwable {
        int i5;
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        synchronized (c1755560vfz.LIZ) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addAudioTrack... ");
                sb.append(str);
                sb.append(" In ");
                sb.append(i);
                sb.append(" Out ");
                sb.append(i2);
                sb.append(" SeqIn ");
                sb.append(i3);
                sb.append(" seqOut ");
                sb.append(i4);
                sb.append(" ");
                sb.append(z);
                sb.append(" ");
                sb.append(z2);
                C1765120vvP.LJIIIIZZ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb));
                if (TextUtils.isEmpty(str)) {
                    return -100;
                }
                try {
                    if (i2 <= i || i < 0) {
                        return -100;
                    }
                    if (i4 <= i3 || i3 < 0) {
                        return -100;
                    }
                    if (z2) {
                        c1755560vfz.LIZIZ.stop();
                    }
                    int iLIZ = c1755560vfz.LIZ.getTrackIndexManager().LIZ(1, c1755560vfz.LIZIZ.addAudioTrack(str, str2, i3, i4, i, i2, z, z2));
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
                        jSONObject.put("sequenceIn", i3);
                        jSONObject.put("sequenceOut", i4);
                        jSONObject.put("trimIn", i);
                        jSONObject.put("trimOut", i2);
                        if (iLIZ >= 0) {
                            i5 = 0;
                        } else {
                            i5 = iLIZ;
                        }
                        jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, i5);
                        C1765520vw3.onEvent("vesdk_event_editor_audio_track", jSONObject, "business");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ve.VESequenceInvoker", "addAudioTrackWithInfo", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    if (z2) {
                        TEInterface tEInterface = c1755560vfz.LIZIZ;
                        tEInterface.setTimeRange(0, tEInterface.getDuration(), 1);
                        int iPrepareWithCallback = c1755560vfz.LIZ.prepareWithCallback(0);
                        if (iPrepareWithCallback != 0) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("addAudioTrack Prepare Engine failed, ret = ");
                            sb2.append(iPrepareWithCallback);
                            C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb2));
                            return iPrepareWithCallback;
                        }
                    }
                    C1765120vvP.LJIIIIZZ("VEEditor_VESequenceInvoker", "addAudioTrack... " + iLIZ);
                    return iLIZ;
                } catch (Throwable th) {
                    th = th;
                    while (true) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    public int addExtRes(String str, int i, int i2, int i3, int i4, float f, float f2, float f3, float f4) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "addExtRes STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJLL();
    }

    public int addSticker(String str, int i, int i2, int i3, int i4, float f, float f2, float f3, float f4) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "addSticker2 STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJIZ();
    }

    public int changeBitmapRes(Bitmap[] bitmapArr, int[] iArr, int[] iArr2, String[] strArr, String[] strArr2, int[] iArr3, int[] iArr4, float[] fArr, VIDEO_RATIO video_ratio) {
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        c1755560vfz.getClass();
        C1765120vvP.LJI("VEEditor_VESequenceInvoker", "changeBitmapRes reInit...");
        synchronized (c1755560vfz.LIZ) {
            c1755560vfz.LIZ.releaseEngine();
            int iInit2 = c1755560vfz.LIZ.init2(bitmapArr, iArr, iArr2, strArr, strArr2, iArr3, iArr4, fArr, video_ratio);
            if (iInit2 != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init2 in changeRes failed, ret = ");
                sb.append(iInit2);
                C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb));
                return iInit2;
            }
            int iPrepareEngine = c1755560vfz.LIZIZ.prepareEngine(0);
            if (iPrepareEngine == 0) {
                c1755560vfz.LIZ.getTrackIndexManager().LIZLLL();
            }
            C1765120vvP.LJI("VEEditor_VESequenceInvoker", "changeBitmapRes end");
            return iPrepareEngine;
        }
    }

    public int changeRes(String[] strArr, int[] iArr, int[] iArr2, String[] strArr2, String[] strArr3, int[] iArr3, int[] iArr4, float[] fArr, VIDEO_RATIO video_ratio) {
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        c1755560vfz.getClass();
        C1765120vvP.LJI("VEEditor_VESequenceInvoker", "changeRes2 reInit...");
        synchronized (c1755560vfz.LIZ) {
            c1755560vfz.LIZ.releaseEngine();
            int iInit2 = c1755560vfz.LIZ.init2(strArr, iArr, iArr2, strArr2, strArr3, iArr3, iArr4, fArr, fArr, null, video_ratio);
            if (iInit2 != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init2 in changeRes failed, ret = ");
                sb.append(iInit2);
                C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb));
                return iInit2;
            }
            int iPrepareEngine = c1755560vfz.LIZIZ.prepareEngine(0);
            if (iPrepareEngine == 0) {
                c1755560vfz.LIZ.getTrackIndexManager().LIZLLL();
            }
            C1765120vvP.LJI("VEEditor_VESequenceInvoker", "changeRes2 end");
            return iPrepareEngine;
        }
    }

    public int init2(Bitmap[] bitmapArr, int[] iArr, int[] iArr2, String[] strArr, String[] strArr2, int[] iArr3, int[] iArr4, float[] fArr, VIDEO_RATIO video_ratio) {
        boolean z;
        synchronized (this) {
            C1763970vtY.LIZ(1);
            C1763970vtY.LIZJ(1);
            this.mlLastTimeMS = System.currentTimeMillis();
            this.mlInitTimeMS = System.currentTimeMillis();
            C1765120vvP.LJI("VEEditor", "init2...");
            int iInitImageEditor = this.mVideoEditor.initImageEditor(bitmapArr, iArr, iArr2, strArr2, iArr3, iArr4, strArr, null, fArr, null, video_ratio.ordinal());
            if (iInitImageEditor != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Create Scene failed, ret = ");
                sb.append(iInitImageEditor);
                C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb));
                this.mInitSuccess = false;
                return iInitImageEditor;
            }
            this.mInitSuccess = true;
            VEEditorResManager vEEditorResManager = this.mResManager;
            vEEditorResManager.mReverseDone = false;
            this.mVideoOutRes = video_ratio;
            vEEditorResManager.mAudioPaths = strArr2;
            vEEditorResManager.mTransitions = strArr;
            ((C1755330vfc) this.mWrapperFilter).LJII = -1;
            if (strArr2 != null && strArr2.length != 0) {
                z = true;
            } else {
                z = false;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            this.mbSeparateAV = boolValueOf;
            if (boolValueOf.booleanValue()) {
                this.mResManager.mOriginalSoundTrackType = 1;
            } else {
                this.mResManager.mOriginalSoundTrackType = 0;
            }
            this.mResManager.mOriginalSoundTrackIndex = 0;
            this.mMasterTrackIndex = 0;
            ((C1755330vfc) this.mWrapperFilter).LJFF();
            return 0;
        }
    }

    public static int compileProbe(String str, String str2, int i, int i2, long j, long j2, String str3, int i3, int i4, InterfaceC1755930vga interfaceC1755930vga) {
        synchronized (mCompileProbeLock) {
            if (mCompileProbeRunning) {
                return -2;
            }
            mCompileProbeRunning = true;
            if (i3 == 0) {
                C1765120vvP.LJIIIIZZ("VEEditor", "compile use not hard encode, not soft encode");
                return -100;
            }
            int i_compileProbe = _compileProbe(str, str2, i, i2, j, j2, str3, i3, i4, null, interfaceC1755930vga);
            mCompileProbeRunning = false;
            return i_compileProbe;
        }
    }

    public int setStickerAnimation(int i, boolean z, String str, int i2, String str2, int i3, String str3, int i4, int i5, int i6) {
        InterfaceC1755340vfd interfaceC1755340vfd = this.mWrapperSticker;
        if (interfaceC1755340vfd == null) {
            C1765120vvP.LIZJ("VEEditor", "setStickerAnimation STICKER IS NOT SUPPORT !!!");
            return -901;
        }
        return interfaceC1755340vfd.LJJIJIL();
    }

    public int init2(String[] strArr, int[] iArr, int[] iArr2, String[] strArr2, String[] strArr3, int[] iArr3, int[] iArr4, float[] fArr, float[] fArr2, ROTATE_DEGREE[] rotate_degreeArr, VIDEO_RATIO video_ratio) {
        return init2(strArr, iArr, iArr2, strArr2, strArr3, iArr3, iArr4, fArr, fArr2, rotate_degreeArr, video_ratio, false);
    }

    public int changeResWithEffect(String[] strArr, String[] strArr2, int[] iArr, int[] iArr2, float[] fArr, String[] strArr3, String[] strArr4, int[] iArr3, int[] iArr4, float[] fArr2, ROTATE_DEGREE[] rotate_degreeArr) {
        if (strArr != null && strArr.length != 0) {
            boolean[] zArr = new boolean[strArr.length];
            Arrays.fill(zArr, true);
            return changeResWithEffect(zArr, strArr, strArr2, iArr, iArr2, fArr, strArr3, strArr4, iArr3, iArr4, fArr2, rotate_degreeArr);
        }
        return -100;
    }

    public int changeBitmapRes(Bitmap[] bitmapArr, int[] iArr, int[] iArr2, String[] strArr, String[] strArr2, int[] iArr3, int[] iArr4, float[] fArr, VIDEO_RATIO video_ratio, int i, int i2) {
        C1755560vfz c1755560vfz = (C1755560vfz) this.mWrapperSequence;
        c1755560vfz.getClass();
        C1765120vvP.LJI("VEEditor_VESequenceInvoker", "changeBitmapRes reInit...");
        int iStop = c1755560vfz.LIZIZ.stop();
        if (iStop != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stop in changeRes failed, ret = ");
            sb.append(iStop);
            C1765120vvP.LJI("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb));
            return -1;
        }
        int iInit2 = c1755560vfz.LIZ.init2(bitmapArr, iArr, iArr2, strArr, strArr2, iArr3, iArr4, fArr, video_ratio);
        if (iInit2 != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("init2 in changeRes failed, ret = ");
            sb2.append(iInit2);
            C1765120vvP.LIZJ("VEEditor_VESequenceInvoker", StringBuilderCache.release(sb2));
            return iInit2;
        }
        c1755560vfz.LIZIZ.createTimeline();
        c1755560vfz.LIZIZ.setWidthHeight(i, i2);
        return c1755560vfz.LIZIZ.prepareEngine(-1);
    }

    public static int _compileProbe(String str, String str2, int i, int i2, long j, long j2, String str3, int i3, int i4, InterfaceC1755990vgg interfaceC1755990vgg, final InterfaceC1755930vga interfaceC1755930vga) {
        final int i5;
        TEVideoUtils.CompileProbeListener compileProbeListener;
        TEVideoUtils.CompileProbeListener2 compileProbeListener2;
        int iIntValue;
        VEVideoEncodeSettings.Builder builder = new VEVideoEncodeSettings.Builder(2);
        builder.setExternalSettings(str3);
        final VEVideoEncodeSettings vEVideoEncodeSettingsBuild = builder.build();
        VEConfigCenter.ValuePkt value = VEConfigCenter.getInstance().getValue("use_byte264");
        VEConfigCenter.ValuePkt value2 = VEConfigCenter.getInstance().getValue("compile_probe_use_byte264");
        VEConfigCenter.ValuePkt value3 = VEConfigCenter.getInstance().getValue("compile_probe_crf");
        if (value3 != null && value3.getValue() != null && (value3.getValue() instanceof Integer) && (iIntValue = ((Integer) value3.getValue()).intValue()) > 0) {
            vEVideoEncodeSettingsBuild.getVideoCompileEncodeSetting().mSWEncodeSetting.mCrf = iIntValue;
        }
        if (value != null && value.getValue() != null && ((Boolean) value.getValue()).booleanValue()) {
            i5 = 1;
        } else {
            i5 = 0;
        }
        if (value2 != null && value2.getValue() != null && !((Boolean) value2.getValue()).booleanValue()) {
            i5 = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KEY_USE_BYTE264= ");
        sb.append(((Boolean) value.getValue()).booleanValue());
        sb.append("KEY_COMPILE_PROBE_USE_BYTE264= ");
        sb.append(((Boolean) value2.getValue()).booleanValue());
        sb.append("tempValue= ");
        sb.append(i5);
        C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
        if (interfaceC1755930vga != null) {
            compileProbeListener2 = new TEVideoUtils.CompileProbeListener2() { // from class: X.0vgZ
                /* JADX WARN: Removed duplicated region for block: B:19:0x007e  */
                @Override // com.ss.android.ttve.nativePort.TEVideoUtils.CompileProbeListener2
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onCompileProbeResult2(int r19, int r20, float r21, float r22, int r23, int r24, int r25, int r26, float r27) {
                    /*
                        r18 = this;
                        r7 = r22
                        r5 = r18
                        X.0vga r0 = r1
                        if (r0 == 0) goto L5f
                        r11 = r25
                        r12 = r26
                        int r1 = java.lang.Math.min(r11, r12)
                        r0 = 716(0x2cc, float:1.003E-42)
                        if (r1 <= r0) goto L7e
                        r0 = 724(0x2d4, float:1.015E-42)
                        if (r1 >= r0) goto L60
                        com.ss.android.vesdk.VEVideoEncodeSettings r0 = r2
                        com.ss.android.vesdk.settings.VEVideoCompileEncodeSettings r0 = r0.getVideoCompileEncodeSetting()
                        com.ss.android.vesdk.settings.VEVideoHWEncodeSettings r0 = r0.mHWEncodeSetting
                        long r0 = r0.mBitrate
                        float r7 = (float) r0
                    L23:
                        r0 = 0
                        int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
                        if (r0 <= 0) goto L2b
                        r0 = 1148846080(0x447a0000, float:1000.0)
                        float r7 = r7 / r0
                    L2b:
                        X.0vga r3 = r1
                        int r8 = r3
                        com.ss.android.vesdk.VEVideoEncodeSettings r0 = r2
                        com.ss.android.vesdk.settings.VEVideoCompileEncodeSettings r0 = r0.getVideoCompileEncodeSetting()
                        com.ss.android.vesdk.settings.VEVideoSWEncodeSettings r0 = r0.mSWEncodeSetting
                        int r14 = r0.mCrf
                        com.ss.android.vesdk.VEVideoEncodeSettings r0 = r2
                        com.ss.android.vesdk.settings.VEVideoCompileEncodeSettings r0 = r0.getVideoCompileEncodeSetting()
                        com.ss.android.vesdk.settings.VEVideoSWEncodeSettings r0 = r0.mSWEncodeSetting
                        int r2 = r0.mGop
                        com.ss.android.vesdk.VEVideoEncodeSettings r0 = r2
                        com.ss.android.vesdk.settings.VEVideoCompileEncodeSettings r0 = r0.getVideoCompileEncodeSetting()
                        com.ss.android.vesdk.settings.VEVideoSWEncodeSettings r0 = r0.mSWEncodeSetting
                        double r0 = r0.mQPOffset
                        r13 = r27
                        r10 = r24
                        r9 = r23
                        r6 = r21
                        r5 = r20
                        r4 = r19
                        r15 = r2
                        r16 = r0
                        r3.LIZ(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
                    L5f:
                        return
                    L60:
                        r0 = 1076(0x434, float:1.508E-42)
                        if (r1 <= r0) goto L7e
                        r0 = 1084(0x43c, float:1.519E-42)
                        if (r1 >= r0) goto L23
                        com.ss.android.vesdk.VEVideoEncodeSettings r0 = r2
                        com.ss.android.vesdk.settings.VEVideoCompileEncodeSettings r0 = r0.getVideoCompileEncodeSetting()
                        com.ss.android.vesdk.settings.VEVideoHWEncodeSettings r0 = r0.mHWEncodeSetting
                        long r3 = r0.mBitrate
                        double r1 = (double) r3
                        com.ss.android.vesdk.VEVideoEncodeSettings r0 = r2
                        com.ss.android.vesdk.settings.VEVideoCompileEncodeSettings r0 = r0.getVideoCompileEncodeSetting()
                        com.ss.android.vesdk.settings.VEVideoHWEncodeSettings r0 = r0.mHWEncodeSetting
                        double r3 = r0.mFullHd_bitrate_ratio
                        goto L9b
                    L7e:
                        r0 = 572(0x23c, float:8.02E-43)
                        if (r1 <= r0) goto L23
                        r0 = 580(0x244, float:8.13E-43)
                        if (r1 >= r0) goto L23
                        com.ss.android.vesdk.VEVideoEncodeSettings r0 = r2
                        com.ss.android.vesdk.settings.VEVideoCompileEncodeSettings r0 = r0.getVideoCompileEncodeSetting()
                        com.ss.android.vesdk.settings.VEVideoHWEncodeSettings r0 = r0.mHWEncodeSetting
                        long r3 = r0.mBitrate
                        double r1 = (double) r3
                        com.ss.android.vesdk.VEVideoEncodeSettings r0 = r2
                        com.ss.android.vesdk.settings.VEVideoCompileEncodeSettings r0 = r0.getVideoCompileEncodeSetting()
                        com.ss.android.vesdk.settings.VEVideoHWEncodeSettings r0 = r0.mHWEncodeSetting
                        double r3 = r0.mSd_bitrate_ratio
                    L9b:
                        double r1 = r1 * r3
                        float r7 = (float) r1
                        goto L23
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1755920vgZ.onCompileProbeResult2(int, int, float, float, int, int, int, int, float):void");
                }
            };
            compileProbeListener = null;
        } else {
            if (interfaceC1755990vgg != null) {
                compileProbeListener = new TEVideoUtils.CompileProbeListener(i5, vEVideoEncodeSettingsBuild) { // from class: X.0vg3
                    @Override // com.ss.android.ttve.nativePort.TEVideoUtils.CompileProbeListener
                    public final void onCompileProbeResult(int i6, int i7, float f, int i8, int i9, int i10, int i11, float f2) {
                    }
                };
                compileProbeListener2 = null;
            }
            return -100;
        }
        VEVideoCompileEncodeSettings videoCompileEncodeSetting = vEVideoEncodeSettingsBuild.getVideoCompileEncodeSetting();
        if (videoCompileEncodeSetting.useHWEncoder && i3 == 1) {
            C1765120vvP.LJIIIIZZ("VEEditor", "compile use hard encode, not soft encode");
            return -100;
        }
        if (str2 != null && !str2.isEmpty()) {
            File file = new File(str2);
            if (file.exists() && file.isDirectory()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str2);
                sb2.append("/probe/");
                String strRelease = StringBuilderCache.release(sb2);
                if (!new File(strRelease).exists() && !VEFileUtils.mkdir(strRelease)) {
                    C1765120vvP.LJIIIIZZ("VEEditor", "create probeDir failed");
                    return -1;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append("compile_probe");
                String strRelease2 = StringBuilderCache.release(sb3);
                VEVideoSWEncodeSettings vEVideoSWEncodeSettings = videoCompileEncodeSetting.mSWEncodeSetting;
                TEVideoUtils.nativeCompileProbe(str, strRelease2, i, i2, j, j2, vEVideoSWEncodeSettings.mPreset, vEVideoSWEncodeSettings.mCrf, vEVideoSWEncodeSettings.mGop, vEVideoSWEncodeSettings.mMaxRate, vEVideoSWEncodeSettings.mQPOffset, compileProbeListener, compileProbeListener2, i3);
                File file2 = new File(strRelease2);
                if (file2.exists()) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("delete file: ");
                    sb4.append(strRelease2);
                    C1765120vvP.LJIIIIZZ("VEEditor", StringBuilderCache.release(sb4));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                }
                return 0;
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("savepath is not exist, savepath: ");
            sb5.append(str2);
            C1765120vvP.LJIIIIZZ("VEEditor", StringBuilderCache.release(sb5));
            return -1;
        }
        C1765120vvP.LJIIIIZZ("VEEditor", "savepath is null or savepath is empty");
        return -100;
    }

    public int initWithCanvas(String[] strArr, int[] iArr, int[] iArr2, VETransitionFilterParam[] vETransitionFilterParamArr, String[] strArr2, int[] iArr3, int[] iArr4, float[] fArr, VECanvasFilterParam[] vECanvasFilterParamArr, VIDEO_RATIO video_ratio, VIDEO_GRAVITY video_gravity, VIDEO_SCALETYPE video_scaletype) {
        return initWithCanvasAndInfos(strArr, null, iArr, iArr2, vETransitionFilterParamArr, strArr2, null, iArr3, iArr4, fArr, vECanvasFilterParamArr, video_ratio, video_gravity, video_scaletype);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0173 A[Catch: all -> 0x01ce, TryCatch #2 {, blocks: (B:5:0x0006, B:8:0x0058, B:10:0x005f, B:12:0x0066, B:14:0x006d, B:16:0x0075, B:17:0x0079, B:19:0x0081, B:20:0x0085, B:22:0x008c, B:23:0x0090, B:25:0x0097, B:26:0x009b, B:28:0x00a3, B:29:0x00a7, B:31:0x00ae, B:32:0x00b2, B:34:0x00b9, B:35:0x00bd, B:51:0x0173, B:52:0x0189, B:54:0x018b, B:56:0x01a3, B:60:0x01a9, B:62:0x01b5, B:63:0x01b9, B:64:0x01c6, B:66:0x01c8, B:48:0x0162), top: B:75:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x018b A[Catch: all -> 0x01ce, TryCatch #2 {, blocks: (B:5:0x0006, B:8:0x0058, B:10:0x005f, B:12:0x0066, B:14:0x006d, B:16:0x0075, B:17:0x0079, B:19:0x0081, B:20:0x0085, B:22:0x008c, B:23:0x0090, B:25:0x0097, B:26:0x009b, B:28:0x00a3, B:29:0x00a7, B:31:0x00ae, B:32:0x00b2, B:34:0x00b9, B:35:0x00bd, B:51:0x0173, B:52:0x0189, B:54:0x018b, B:56:0x01a3, B:60:0x01a9, B:62:0x01b5, B:63:0x01b9, B:64:0x01c6, B:66:0x01c8, B:48:0x0162), top: B:75:0x0006 }] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int init2(java.lang.String[] r26, int[] r27, int[] r28, java.lang.String[] r29, java.lang.String[] r30, int[] r31, int[] r32, float[] r33, float[] r34, com.ss.android.vesdk.ROTATE_DEGREE[] r35, com.ss.android.vesdk.VEEditor.VIDEO_RATIO r36, boolean r37) {
        /*
            Method dump skipped, instructions count: 465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.vesdk.VEEditor.init2(java.lang.String[], int[], int[], java.lang.String[], java.lang.String[], int[], int[], float[], float[], com.ss.android.vesdk.ROTATE_DEGREE[], com.ss.android.vesdk.VEEditor$VIDEO_RATIO, boolean):int");
    }

    public int changeResWithEffect(boolean[] zArr, String[] strArr, String[] strArr2, int[] iArr, int[] iArr2, float[] fArr, String[] strArr3, String[] strArr4, int[] iArr3, int[] iArr4, float[] fArr2, ROTATE_DEGREE[] rotate_degreeArr) {
        float volume;
        boolean z;
        C1765120vvP.LJI("VEEditor", "changeResWithEffect in...");
        if (strArr.length != 0 && zArr.length == strArr.length) {
            int iStop = this.mVideoEditor.stop();
            if (iStop != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("stop in changeResWithEffect failed, ret = ");
                sb.append(iStop);
                C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
                return -1;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("changeResWithEffect clear reverse before, mOriginalSoundTrackType = ");
            sb2.append(this.mResManager.mOriginalSoundTrackType);
            C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb2));
            VEEditorResManager vEEditorResManager = this.mResManager;
            if (vEEditorResManager.mReverseDone && vEEditorResManager.mReverseAudioDone && vEEditorResManager.mReverseAudioPaths != null && vEEditorResManager.mOriginalSoundTrackType == 1) {
                volume = getVolume(vEEditorResManager.mOriginalSoundTrackIndex, 1, 0);
                deleteAudioTrack(this.mResManager.mOriginalSoundTrackIndex);
                this.mResManager.mOriginalSoundTrackIndex = 0;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("changeResWithEffect remove org audio track index ");
                sb3.append(this.mResManager.mOriginalSoundTrackIndex);
                C1765120vvP.LJIIIIZZ("VEEditor", StringBuilderCache.release(sb3));
            } else {
                volume = -1.0f;
            }
            VEEditorResManager vEEditorResManager2 = this.mResManager;
            vEEditorResManager2.mReverseAudioPaths = null;
            vEEditorResManager2.mReverseVideoPath = null;
            vEEditorResManager2.mReverseDone = false;
            vEEditorResManager2.mReverseAudioDone = false;
            if (strArr3 != null && strArr3.length != 0) {
                z = true;
            } else {
                z = false;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            this.mbSeparateAV = boolValueOf;
            if (boolValueOf.booleanValue()) {
                this.mResManager.mOriginalSoundTrackType = 1;
            } else {
                this.mResManager.mOriginalSoundTrackType = 0;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("changeResWithEffect clear reverse after, mOriginalSoundTrackType = ");
            sb4.append(this.mResManager.mOriginalSoundTrackType);
            C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb4));
            VEEditorResManager vEEditorResManager3 = this.mResManager;
            vEEditorResManager3.mVideoPaths = strArr;
            vEEditorResManager3.mAudioPaths = strArr3;
            int iChangeResWithEffect = this.mVideoEditor.changeResWithEffect(zArr, strArr, strArr2, iArr, iArr2, fArr, strArr3, strArr4, iArr3, iArr4, fArr2, ROTATE_DEGREE.toIntArray(rotate_degreeArr));
            if (iChangeResWithEffect != 0) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("updateRes in changeResWithEffect failed, ret = ");
                sb5.append(iChangeResWithEffect);
                C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb5));
                return iChangeResWithEffect;
            }
            this.mVideoEditor.createTimeline();
            int iPrepareEngine = this.mVideoEditor.prepareEngine(0);
            if (volume >= 0.0f) {
                VEEditorResManager vEEditorResManager4 = this.mResManager;
                setVolume(vEEditorResManager4.mOriginalSoundTrackIndex, vEEditorResManager4.mOriginalSoundTrackType, volume);
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("changeResWithEffect done，mInitSize.width = ");
            sb6.append(this.mInitSize.width);
            sb6.append(", mInitSize.height = ");
            sb6.append(this.mInitSize.height);
            sb6.append(", ret = ");
            sb6.append(iPrepareEngine);
            C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb6));
            return iPrepareEngine;
        }
        return -100;
    }

    public int initWithCanvas(String[] strArr, int[] iArr, int[] iArr2, VETransitionFilterParam[] vETransitionFilterParamArr, String[] strArr2, int[] iArr3, int[] iArr4, float[] fArr, VECanvasFilterParam[] vECanvasFilterParamArr, VIDEO_RATIO video_ratio, VIDEO_GRAVITY video_gravity, VIDEO_SCALETYPE video_scaletype, VESize[] vESizeArr) {
        return initWithCanvasAndInfos(strArr, null, iArr, iArr2, vETransitionFilterParamArr, strArr2, null, iArr3, iArr4, fArr, vECanvasFilterParamArr, video_ratio, video_gravity, video_scaletype, vESizeArr);
    }

    public int initPictureWithMaxSide(Context context, String[] strArr, int[] iArr, int[] iArr2, String[] strArr2, String[] strArr3, int[] iArr3, int[] iArr4, float[] fArr, ROTATE_DEGREE[] rotate_degreeArr, VIDEO_RATIO video_ratio, int i, VESize[] vESizeArr) {
        int i2;
        int i3;
        synchronized (this) {
            if (strArr.length != 1) {
                C1765120vvP.LIZJ("VEEditor", "pictureFilePaths.length is not 1");
                return -100;
            }
            Point pictureSize = BitmapLoader.getPictureSize(context.getContentResolver(), strArr[0]);
            VESize vESize = new VESize(pictureSize.x, pictureSize.y);
            if (Math.round((Math.max(vESize.width, vESize.height) * 1.0f) / i) <= 1) {
                return init2(strArr, iArr, iArr2, strArr2, strArr3, iArr3, iArr4, fArr, null, rotate_degreeArr, video_ratio);
            }
            int i4 = vESize.width;
            int i5 = vESize.height;
            if (i4 > i5) {
                int i6 = (int) (((i5 * i) * 1.0f) / i4);
                i3 = i6 + (i6 % 2);
                i2 = i;
            } else {
                int i7 = (int) (((i4 * i) * 1.0f) / i5);
                i2 = i7 + (i7 % 2);
                i3 = i;
            }
            BitmapLoader.isSampleSizeRound = true;
            Bitmap bitmapLoadBitmapCompat = BitmapLoader.loadBitmapCompat(context.getContentResolver(), strArr[0], i2, i3);
            if (bitmapLoadBitmapCompat == null) {
                C1765120vvP.LIZJ("VEEditor", "BitmapLoader.loadBitmapCompat failed!");
                return -105;
            }
            BitmapLoader.isSampleSizeRound = false;
            vESizeArr[0].width = bitmapLoadBitmapCompat.getWidth();
            vESizeArr[0].height = bitmapLoadBitmapCompat.getHeight();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initPictureWithMaxSidemaxSide: ");
            sb.append(i);
            sb.append("bitmap width: ");
            sb.append(bitmapLoadBitmapCompat.getWidth());
            sb.append("height: ");
            sb.append(bitmapLoadBitmapCompat.getHeight());
            C1765120vvP.LJI("VEEditor", StringBuilderCache.release(sb));
            int iInit2 = init2(new Bitmap[]{bitmapLoadBitmapCompat}, iArr, iArr2, strArr2, strArr3, iArr3, iArr4, fArr, video_ratio);
            if (!bitmapLoadBitmapCompat.isRecycled()) {
                bitmapLoadBitmapCompat.recycle();
            }
            return iInit2;
        }
    }

    public int initWithCanvasAndInfos(String[] strArr, String[] strArr2, int[] iArr, int[] iArr2, VETransitionFilterParam[] vETransitionFilterParamArr, String[] strArr3, String[] strArr4, int[] iArr3, int[] iArr4, float[] fArr, VECanvasFilterParam[] vECanvasFilterParamArr, VIDEO_RATIO video_ratio, VIDEO_GRAVITY video_gravity, VIDEO_SCALETYPE video_scaletype) {
        return initWithCanvasAndInfos(strArr, strArr2, iArr, iArr2, vETransitionFilterParamArr, strArr3, strArr4, iArr3, iArr4, fArr, vECanvasFilterParamArr, video_ratio, video_gravity, video_scaletype, null);
    }

    public int initWithCanvasAndInfos(String[] strArr, String[] strArr2, int[] iArr, int[] iArr2, VETransitionFilterParam[] vETransitionFilterParamArr, String[] strArr3, String[] strArr4, int[] iArr3, int[] iArr4, float[] fArr, VECanvasFilterParam[] vECanvasFilterParamArr, VIDEO_RATIO video_ratio, VIDEO_GRAVITY video_gravity, VIDEO_SCALETYPE video_scaletype, VESize[] vESizeArr) {
        String[] strArr5;
        int[] iArr5;
        int[] iArr6;
        boolean z;
        synchronized (this) {
            if (vECanvasFilterParamArr != null) {
                if (vECanvasFilterParamArr.length != 0) {
                    VECanvasFilterParam vECanvasFilterParam = vECanvasFilterParamArr[0];
                    if (vECanvasFilterParam.height > 0 && vECanvasFilterParam.width > 0) {
                        if (strArr.length == iArr.length && strArr.length == iArr2.length) {
                            if (vESizeArr != null && strArr.length != vESizeArr.length) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("initWithCanvas invalid param, videoFilePaths.length: ");
                                sb.append(strArr.length);
                                sb.append(", sizes.length: ");
                                sb.append(vESizeArr.length);
                                C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb));
                                return -100;
                            }
                            for (int i = 0; i < iArr.length; i++) {
                                int i2 = iArr2[i];
                                if (i2 >= 0 && i2 <= iArr[i]) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("initWithCanvas invalid param vTrimIn[");
                                    sb2.append(i);
                                    sb2.append("]=");
                                    sb2.append(iArr[i]);
                                    sb2.append(", vTrimOut[");
                                    sb2.append(i);
                                    sb2.append("]=");
                                    sb2.append(iArr2[i]);
                                    C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb2));
                                    return -100;
                                }
                            }
                            C1763970vtY.LIZ(1);
                            C1763970vtY.LIZJ(1);
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            this.mlInitTimeMS = jCurrentTimeMillis;
                            this.mlLastTimeMS = jCurrentTimeMillis;
                            C1765120vvP.LJI("VEEditor", "initWithCanvasAndInfos...");
                            if (vETransitionFilterParamArr != null && vETransitionFilterParamArr.length > 0) {
                                strArr5 = new String[vETransitionFilterParamArr.length];
                                iArr5 = new int[vETransitionFilterParamArr.length];
                                iArr6 = new int[vETransitionFilterParamArr.length];
                                for (int i3 = 0; i3 < vETransitionFilterParamArr.length; i3++) {
                                    strArr5[i3] = vETransitionFilterParamArr[i3].transName;
                                    VETransitionFilterParam vETransitionFilterParam = vETransitionFilterParamArr[i3];
                                    iArr5[i3] = vETransitionFilterParam.tranType;
                                    iArr6[i3] = vETransitionFilterParam.tranDuration;
                                }
                            } else {
                                strArr5 = null;
                                iArr5 = null;
                                iArr6 = null;
                            }
                            int iInitVideoEditorWithCanvas = this.mVideoEditor.initVideoEditorWithCanvas(strArr, null, strArr.length, strArr2, iArr, iArr2, strArr3, strArr4, iArr3, iArr4, strArr5, iArr5, iArr6, null, fArr, VIDEO_RATIO.VIDEO_OUT_RATIO_ORIGINAL.ordinal(), vESizeArr);
                            if (iInitVideoEditorWithCanvas != 0) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("initVideoEditorWithCanvas, ret = ");
                                sb3.append(iInitVideoEditorWithCanvas);
                                C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb3));
                                onMonitorError();
                                this.mInitSuccess = false;
                                return iInitVideoEditorWithCanvas;
                            }
                            this.mInitSuccess = true;
                            this.mReverseDone = false;
                            this.mVideoOutRes = video_ratio;
                            VEEditorResManager vEEditorResManager = this.mResManager;
                            vEEditorResManager.mAudioPaths = strArr3;
                            vEEditorResManager.mVideoPaths = strArr;
                            vEEditorResManager.mTransitions = strArr5;
                            ((C1755330vfc) this.mWrapperFilter).LJII = -1;
                            if (strArr3 != null && strArr3.length != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            this.mbSeparateAV = Boolean.valueOf(z);
                            this.mMasterTrackIndex = 0;
                            this.mVideoEditor.setTrackDurationType(0, 0, 1);
                            setScaleMode(SCALE_MODE.SCALE_MODE_CANVAS);
                            VECanvasFilterParam vECanvasFilterParam2 = vECanvasFilterParamArr[0];
                            setWidthHeight(vECanvasFilterParam2.width, vECanvasFilterParam2.height);
                            this.mBusinessManager.LIZ = 1;
                            try {
                                int i4 = this.mVideoEditor.addFilters(new int[]{0}, new String[]{"canvas wrap"}, new int[]{0}, new int[]{this.mOutPoint}, new int[]{0}, new int[]{15}, new int[]{1})[0];
                                this.mCanvasWrapFilterIndex = i4;
                                updateTrackClipFilter(-1, i4, vECanvasFilterParamArr[0]);
                                int length = strArr.length;
                                for (int i5 = 0; i5 < length; i5++) {
                                    updateTrackClipFilter(i5, this.mCanvasWrapFilterIndex, vECanvasFilterParamArr[i5]);
                                }
                                VEVideoTransformFilterParam vEVideoTransformFilterParam = new VEVideoTransformFilterParam();
                                for (int i6 = 0; i6 < length; i6++) {
                                    updateTrackClipFilter(i6, this.mCanvasWrapFilterIndex, vEVideoTransformFilterParam);
                                }
                                return iInitVideoEditorWithCanvas;
                            } catch (NullPointerException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.ve.VEEditor", "initWithCanvasAndInfos", "java/lang/NullPointerException", ProfileManager.VERSION);
                                throw new VEException(-1, "init failed: VESDK need to be init");
                            }
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("initWithCanvas invalid param, videoFilePaths.length: ");
                        sb4.append(strArr.length);
                        sb4.append(", vTrimIn.length: ");
                        sb4.append(iArr.length);
                        sb4.append(", vTrimOut.length: ");
                        sb4.append(iArr2.length);
                        C1765120vvP.LIZJ("VEEditor", StringBuilderCache.release(sb4));
                        return -100;
                    }
                }
            }
            C1765120vvP.LIZJ("VEEditor", "initWithCanvas invalid canvasFilterParam!");
            return -100;
        }
    }
}
