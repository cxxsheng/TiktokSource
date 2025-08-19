package com.tt.miniapp.audio;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.appbase.service.protocol.media.BackgroundAudioService;
import com.bytedance.bdp.appbase.service.protocol.media.entity.AudioRecorderConfig;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.audio.RecordFormat;
import com.tt.miniapp.audio.base.AudioDataContainer;
import com.tt.miniapp.audio.base.IEncoder;
import com.tt.miniapp.audio.base.IEncoderListener;
import com.tt.miniapp.audio.base.IRecorder;
import com.tt.miniapp.audio.base.IRecorderListener;
import com.tt.miniapp.secrecy.MiniAppSecrecyService;
import com.tt.miniapp.util.CountDownHelper;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class RecorderManager {
    public final String TAG;
    public final BdpAppContext bdpAppContext;
    public final Lazy mAppSecrecyService$delegate;
    public final CountDownHelper mCountDownHelper;
    public AudioRecorderConfig mCurrentConfig;
    public IEncoder mEncoder;
    public final Lazy mForeBackgroundService$delegate;
    public volatile boolean mIsRecord;
    public IRecorder mRecorder;
    public IRecorderCallback mRecorderCallback;
    public RecordState mState;
    public String mTargetPath;

    private final MiniAppSecrecyService getMAppSecrecyService() {
        return (MiniAppSecrecyService) this.mAppSecrecyService$delegate.getValue();
    }

    private final ForeBackgroundService getMForeBackgroundService() {
        return (ForeBackgroundService) this.mForeBackgroundService$delegate.getValue();
    }

    public final synchronized void pause() {
        if (!this.mIsRecord) {
            if (getMForeBackgroundService().isBackground()) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d(this.TAG, "PauseRecordWhenBackground");
                }
                return;
            } else {
                onError("can't pause when state is pause/stop");
                return;
            }
        }
        this.mState = RecordState.PAUSE;
        this.mIsRecord = false;
        IRecorder iRecorder = this.mRecorder;
        if (iRecorder != null) {
            iRecorder.pause();
        }
        IEncoder iEncoder = this.mEncoder;
        if (iEncoder != null) {
            iEncoder.pause();
        }
        this.mCountDownHelper.pause();
        onStateChange("pause", null);
        getMAppSecrecyService().notifyStateStop(MiniAppPermissions.RECORD_AUDIO.getPermissionId());
    }

    public final synchronized void resume() {
        if (getMForeBackgroundService().isBackground()) {
            onError("app in background");
            return;
        }
        if (this.mIsRecord) {
            onError("can't resume when state is start/stop");
            return;
        }
        if (this.mState != RecordState.PAUSE) {
            onError("can't resume when state is start/stop");
            return;
        }
        this.mState = RecordState.START;
        this.mIsRecord = true;
        ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).pauseFeedPlayerAndCancelPlayTiming();
        IRecorder iRecorder = this.mRecorder;
        if (iRecorder != null) {
            iRecorder.resume();
        }
        IEncoder iEncoder = this.mEncoder;
        if (iEncoder != null) {
            iEncoder.resume();
        }
        onStateChange("resume", null);
        this.mCountDownHelper.resume();
        getMAppSecrecyService().notifyStateStart(MiniAppPermissions.RECORD_AUDIO.getPermissionId());
    }

    public final synchronized void stop() {
        if (getMForeBackgroundService().isBackground()) {
            onError("app in background");
            return;
        }
        this.mIsRecord = false;
        RecordState recordState = this.mState;
        if (recordState != RecordState.STOP && recordState != RecordState.IDLE) {
            try {
                IRecorder iRecorder = this.mRecorder;
                if (iRecorder != null) {
                    iRecorder.stop();
                }
                IEncoder iEncoder = this.mEncoder;
                if (iEncoder != null) {
                    iEncoder.stop();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.au.rec64", "sto", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e(this.TAG, "stop audio record", e);
            }
            this.mState = RecordState.STOP;
            this.mRecorder = null;
            this.mEncoder = null;
            this.mCountDownHelper.stop();
            if (this.mCurrentConfig != null && getMAppSecrecyService().isSecrecyDenied(MiniAppPermissions.RECORD_AUDIO.getPermissionId())) {
                onError("operateRecorder:fail auth deny");
            }
            this.mTargetPath = null;
            this.mCurrentConfig = null;
            getMAppSecrecyService().notifyStateStop(MiniAppPermissions.RECORD_AUDIO.getPermissionId());
            this.mState = RecordState.IDLE;
            return;
        }
        onError("can't stop when state is stop");
    }

    public final void registerRecorderCallback(IRecorderCallback iRecorderCallback) {
        if (iRecorderCallback != null) {
            this.mRecorderCallback = iRecorderCallback;
        }
    }

    public final void onError(String str) {
        BdpLogger.e(this.TAG, "onError:", str);
        IRecorderCallback iRecorderCallback = this.mRecorderCallback;
        if (iRecorderCallback != null) {
            iRecorderCallback.onRecorderStateChange("error", str);
        }
    }

    public RecorderManager(BdpAppContext bdpAppContext) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        this.bdpAppContext = bdpAppContext;
        this.TAG = "Recorder_RecorderManager";
        this.mAppSecrecyService$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 398));
        CountDownHelper countDownHelper = new CountDownHelper();
        this.mCountDownHelper = countDownHelper;
        this.mForeBackgroundService$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 399));
        this.mState = RecordState.IDLE;
        countDownHelper.setListener(new CountDownHelper.ICountDownListener() { // from class: com.tt.miniapp.audio.RecorderManager.1
            @Override // com.tt.miniapp.util.CountDownHelper.ICountDownListener
            public void onTick(long j) {
            }

            @Override // com.tt.miniapp.util.CountDownHelper.ICountDownListener
            public void onFinish() {
                RecorderManager.this.stop();
            }
        });
    }

    private final String createTmpFile(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()));
        sb.append('.');
        sb.append(str);
        File file = new File(((PathService) this.bdpAppContext.getService(PathService.class)).getCurrentContextTempDir(), StringBuilderCache.release(sb));
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(this.TAG, "destFile.getAbsolutePath() ", file.getAbsolutePath());
        }
        return file.getAbsolutePath();
    }

    private final AudioRecorderConfig fillConfig(AudioRecorderConfig audioRecorderConfig) {
        long duration;
        int sampleRate;
        int encodeBitRate;
        short numberOfChannels;
        String format;
        int frameSize;
        if (audioRecorderConfig == null) {
            return RecorderConstant.INSTANCE.getDEFAULT_CONFIG();
        }
        if (audioRecorderConfig.getDuration() > 0) {
            duration = audioRecorderConfig.getDuration();
        } else {
            duration = RecorderConstant.INSTANCE.getDEFAULT_CONFIG().getDuration();
        }
        audioRecorderConfig.setDuration(duration);
        if (audioRecorderConfig.getSampleRate() > 0) {
            sampleRate = audioRecorderConfig.getSampleRate();
        } else {
            sampleRate = RecorderConstant.INSTANCE.getDEFAULT_CONFIG().getSampleRate();
        }
        audioRecorderConfig.setSampleRate(sampleRate);
        if (audioRecorderConfig.getEncodeBitRate() > 0) {
            encodeBitRate = audioRecorderConfig.getEncodeBitRate();
        } else {
            encodeBitRate = RecorderConstant.INSTANCE.getDEFAULT_CONFIG().getEncodeBitRate();
        }
        audioRecorderConfig.setEncodeBitRate(encodeBitRate);
        if (audioRecorderConfig.getNumberOfChannels() > 0) {
            numberOfChannels = audioRecorderConfig.getNumberOfChannels();
        } else {
            numberOfChannels = RecorderConstant.INSTANCE.getDEFAULT_CONFIG().getNumberOfChannels();
        }
        audioRecorderConfig.setNumberOfChannels(numberOfChannels);
        if (!TextUtils.isEmpty(audioRecorderConfig.getFormat())) {
            format = audioRecorderConfig.getFormat();
        } else {
            format = RecorderConstant.INSTANCE.getDEFAULT_CONFIG().getFormat();
        }
        audioRecorderConfig.setFormat(format);
        if (audioRecorderConfig.getFrameSize() > 0) {
            frameSize = audioRecorderConfig.getFrameSize();
        } else {
            frameSize = RecorderConstant.INSTANCE.getDEFAULT_CONFIG().getFrameSize();
        }
        audioRecorderConfig.setFrameSize(frameSize);
        return audioRecorderConfig;
    }

    public final synchronized void start(AudioRecorderConfig config) {
        String suffix;
        Intrinsics.checkNotNullParameter(config, "config");
        if (getMForeBackgroundService().isBackground()) {
            onError("app in background");
            return;
        }
        if (!this.mIsRecord && this.mState != RecordState.PAUSE) {
            AudioRecorderConfig audioRecorderConfigFillConfig = fillConfig(config);
            RecordFormat.Companion companion = RecordFormat.Companion;
            if (!companion.getValidFormat().contains(audioRecorderConfigFillConfig.getFormat())) {
                onError("format is error");
                return;
            }
            if (!RecorderConstant.INSTANCE.getValidSampleRateList().contains(Integer.valueOf(audioRecorderConfigFillConfig.getSampleRate()))) {
                onError("sampleRate not match rule");
                return;
            }
            RecordFormat recordFormatCreate = companion.create(audioRecorderConfigFillConfig.getFormat());
            if (recordFormatCreate != null && (suffix = recordFormatCreate.getSuffix()) != null) {
                this.mTargetPath = createTmpFile(suffix);
            }
            if (TextUtils.isEmpty(this.mTargetPath)) {
                BdpLogger.e(this.TAG, "mTargetPath is empty");
                onError("init error");
                return;
            }
            try {
                IRecorder iRecorder = this.mRecorder;
                if (iRecorder != null) {
                    iRecorder.release();
                }
                IEncoder iEncoder = this.mEncoder;
                if (iEncoder != null) {
                    iEncoder.release();
                }
                this.mRecorder = null;
                this.mEncoder = null;
                this.mCountDownHelper.stop();
                File file = new File(this.mTargetPath);
                if (file.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.au.rec64", "st", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e(this.TAG, e);
            }
            AudioDataContainer audioDataContainer = new AudioDataContainer();
            AudioFactory audioFactory = AudioFactory.INSTANCE;
            this.mRecorder = audioFactory.createRecorder(audioRecorderConfigFillConfig, audioDataContainer, new IRecorderListener() { // from class: com.tt.miniapp.audio.RecorderManager.start.2

                /* renamed from: com.tt.miniapp.audio.RecorderManager$start$2$WhenMappings */
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[RecordErrorType.values().length];
                        try {
                            iArr[RecordErrorType.THROWOUT.ordinal()] = 1;
                        } catch (NoSuchFieldError e) {
                            CatcherTrace.reportThrowable(e, "c.tt.m.au.RecorderManager$start$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // com.tt.miniapp.audio.base.IRecorderListener
                public void onError(RecordError err) {
                    Intrinsics.checkNotNullParameter(err, "err");
                    if (WhenMappings.$EnumSwitchMapping$0[err.getErrType().ordinal()] == 1) {
                        RecorderManager.this.onError(err.getErrMsg());
                    } else {
                        BdpLogger.e(RecorderManager.this.TAG, err.getErrMsg());
                    }
                }
            });
            String str = this.mTargetPath;
            Intrinsics.checkNotNull(str);
            IEncoder iEncoderCreateEncoder = audioFactory.createEncoder(audioRecorderConfigFillConfig, audioDataContainer, str, new IEncoderListener() { // from class: com.tt.miniapp.audio.RecorderManager.start.3

                /* renamed from: com.tt.miniapp.audio.RecorderManager$start$3$WhenMappings */
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[RecordErrorType.values().length];
                        try {
                            iArr[RecordErrorType.THROWOUT.ordinal()] = 1;
                        } catch (NoSuchFieldError e) {
                            CatcherTrace.reportThrowable(e, "c.tt.m.au.RecorderManager$start$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // com.tt.miniapp.audio.base.IEncoderListener
                public void onFail(RecordError err) {
                    Intrinsics.checkNotNullParameter(err, "err");
                    if (WhenMappings.$EnumSwitchMapping$0[err.getErrType().ordinal()] == 1) {
                        RecorderManager.this.onError(err.getErrMsg());
                    } else {
                        BdpLogger.e(RecorderManager.this.TAG, err.getErrMsg());
                    }
                }

                @Override // com.tt.miniapp.audio.base.IEncoderListener
                public void onFrameRecorded(byte[] bArr, boolean z) {
                    if (DebugUtil.DEBUGLOG) {
                        String str2 = RecorderManager.this.TAG;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("frame callback, isLastFrame:");
                        sb.append(z);
                        BdpLogger.d(str2, StringBuilderCache.release(sb));
                    }
                    IRecorderCallback iRecorderCallback = RecorderManager.this.mRecorderCallback;
                    if (iRecorderCallback != null) {
                        iRecorderCallback.onFrameRecorded(bArr, z);
                    }
                }

                @Override // com.tt.miniapp.audio.base.IEncoderListener
                public void onSuccess(String successFile, long j, long j2) throws JSONException {
                    Intrinsics.checkNotNullParameter(successFile, "successFile");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("successFile", successFile);
                    jSONObject.put("duration", j2);
                    jSONObject.put("fileSize", j);
                    RecorderManager.this.onStateChange("stop", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    RecorderManager.this.mRecorderCallback = null;
                }
            });
            this.mEncoder = iEncoderCreateEncoder;
            if (this.mRecorder != null && iEncoderCreateEncoder != null) {
                this.mState = RecordState.START;
                this.mIsRecord = true;
                this.mCurrentConfig = audioRecorderConfigFillConfig;
                ((BackgroundAudioService) this.bdpAppContext.getService(BackgroundAudioService.class)).pauseBgAudio();
                this.mCountDownHelper.start(audioRecorderConfigFillConfig.getDuration());
                ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).pauseFeedPlayerAndCancelPlayTiming();
                IRecorder iRecorder2 = this.mRecorder;
                Intrinsics.checkNotNull(iRecorder2);
                iRecorder2.start();
                IEncoder iEncoder2 = this.mEncoder;
                Intrinsics.checkNotNull(iEncoder2);
                iEncoder2.start();
                onStateChange("start", null);
                getMAppSecrecyService().notifyStateStart(MiniAppPermissions.RECORD_AUDIO.getPermissionId());
                return;
            }
            onError("init error");
            return;
        }
        onError("can't start when state is start/pause");
    }

    public final void onStateChange(String str, String str2) {
        String str3 = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("State:");
        sb.append(str);
        sb.append(" msg:");
        sb.append(str2);
        BdpLogger.i(str3, StringBuilderCache.release(sb));
        IRecorderCallback iRecorderCallback = this.mRecorderCallback;
        if (iRecorderCallback != null) {
            iRecorderCallback.onRecorderStateChange(str, str2);
        }
    }
}
