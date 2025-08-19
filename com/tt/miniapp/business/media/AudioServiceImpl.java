package com.tt.miniapp.business.media;

import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.media.AudioService;
import com.bytedance.bdp.appbase.service.protocol.media.entity.BdpAudioResult;
import com.bytedance.bdp.appbase.service.protocol.media.entity.BdpInnerAudioState;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.frontendapiinterface.ApiCallResultHelper;
import com.tt.miniapp.audio.audiocontext.AudioManager;
import com.tt.miniapp.audio.audiocontext.TTVideoAudio;
import com.tt.miniapp.audio.module.AudioStateModule;
import com.tt.miniapp.audio.module.NormalAudioStateModule;
import com.tt.miniapp.audio.report.AudioMonitor;
import com.tt.miniapp.base.path.PathUtil;
import com.tt.miniapp.media.base.MediaEditListener;
import com.tt.miniapp.media.base.MediaEditParams;
import com.tt.miniapp.media.utils.MediaEditUtil;
import com.tt.miniapp.service.audiocross.BdpAudioCrossConfig;
import java.io.File;
import java.text.DecimalFormat;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class AudioServiceImpl extends AudioService {
    public final AudioMonitor audioMonitor;
    public final ConcurrentHashMap<Integer, String> id2ShareMode;
    public final TTVideoAudio mAudioManager;
    public static final Companion Companion = new Companion();
    public static final AtomicInteger AUDIO_ID = new AtomicInteger(0);
    public static final String DEFAULT_OUTPUT_NAME = "audio_mix.mp4";

    public static final class Companion {
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        releaseAllPlayers();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.AudioService
    public void onEnterBackground() {
        this.mAudioManager.onEnterBackground();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.AudioService
    public void onEnterForeground() {
        this.mAudioManager.onEnterForeground();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.AudioService
    public void releaseAllPlayers() {
        this.mAudioManager.releaseAllPlayers();
    }

    public final int transformFloat2Int(float f) {
        DecimalFormat decimalFormat = new DecimalFormat();
        decimalFormat.setMaximumFractionDigits(2);
        return (int) (Float.valueOf(decimalFormat.format(f)).floatValue() * 100);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mAudioManager = new TTVideoAudio(context, "innerAudio");
        this.audioMonitor = new AudioMonitor("inner", context);
        this.id2ShareMode = new ConcurrentHashMap<>();
    }

    private final String changeSrcPath(String str) {
        File file = new File(str);
        String name = file.getName();
        if (!TextUtils.equals(name, DEFAULT_OUTPUT_NAME)) {
            return str;
        }
        File parentFile = file.getParentFile();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.currentTimeMillis());
        sb.append(name);
        File file2 = new File(parentFile, StringBuilderCache.release(sb));
        if (file2.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
        }
        if (file.renameTo(file2)) {
            String absolutePath = file2.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "{\n            newSrcFile.absolutePath\n        }");
            return absolutePath;
        }
        return str;
    }

    private final String createOutputPath(String str) {
        File file = new File(str);
        String name = file.getName();
        File parentFile = file.getParentFile();
        String str2 = DEFAULT_OUTPUT_NAME;
        if (!TextUtils.equals(name, str2)) {
            String absolutePath = new File(parentFile, str2).getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "dstFile.absolutePath");
            return absolutePath;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.currentTimeMillis());
        sb.append(".mp4");
        String absolutePath2 = new File(parentFile, StringBuilderCache.release(sb)).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath2, "dstFile.absolutePath");
        return absolutePath2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.bdp.appbase.service.protocol.media.AudioService
    public BdpAudioResult getAudioState(int i) {
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = AudioService.Companion.getCAUSE_INTERNAL_ERROR();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        AudioManager.AudioState audioState = this.mAudioManager.getAudioState(i, new AudioManager.TaskListener() { // from class: com.tt.miniapp.business.media.AudioServiceImpl$getAudioState$audioState$1
            @Override // com.tt.miniapp.audio.audiocontext.AudioManager.TaskListener
            public void onSuccess() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.tt.miniapp.audio.audiocontext.AudioManager.TaskListener
            public void onFail(int i2, String str, Throwable th) {
                int cause_internal_error;
                objectRef.element = str;
                Ref.IntRef intRef2 = intRef;
                if (i2 == 1001) {
                    cause_internal_error = 3;
                } else {
                    cause_internal_error = AudioService.Companion.getCAUSE_INTERNAL_ERROR();
                }
                intRef2.element = cause_internal_error;
            }
        });
        if (audioState != null) {
            return new BdpAudioResult(true, 0, null, new BdpInnerAudioState(audioState.paused, audioState.currentTime, audioState.duration, audioState.buffered));
        }
        return new BdpAudioResult(false, intRef.element, (String) objectRef.element, null);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.AudioService
    public void destroyAudioInstance(int i, final AudioService.ResultLessCallback resultLessCallback) {
        Intrinsics.checkNotNullParameter(resultLessCallback, "resultLessCallback");
        this.mAudioManager.releaseAudio(i, new AudioManager.TaskListener() { // from class: com.tt.miniapp.business.media.AudioServiceImpl.destroyAudioInstance.1
            @Override // com.tt.miniapp.audio.audiocontext.AudioManager.TaskListener
            public void onSuccess() {
                resultLessCallback.onSucceed();
            }

            @Override // com.tt.miniapp.audio.audiocontext.AudioManager.TaskListener
            public void onFail(int i2, String str, Throwable th) {
                if (i2 == 1001) {
                    AudioService.ResultLessCallback resultLessCallback2 = resultLessCallback;
                    if (str == null) {
                        str = "";
                    }
                    resultLessCallback2.onFailed(3, str);
                    return;
                }
                resultLessCallback.onFailed(AudioService.Companion.getCAUSE_INTERNAL_ERROR(), "Failed to destroy audio instance");
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.AudioService
    public void createAudioInstance(String str, AudioService.ResultCallback<Integer> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int andIncrement = AUDIO_ID.getAndIncrement();
        if (str != null) {
            this.id2ShareMode.put(Integer.valueOf(andIncrement), str);
        }
        callback.onSucceed(Integer.valueOf(andIncrement));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.AudioService
    public void setAudioState(String jsonParams, final AudioService.ResultLessCallback callback) {
        Intrinsics.checkNotNullParameter(jsonParams, "jsonParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        NormalAudioStateModule normalAudioStateModule = new NormalAudioStateModule(getAppContext(), jsonParams);
        normalAudioStateModule.shareMode = this.id2ShareMode.get(Integer.valueOf(normalAudioStateModule.audioId));
        this.mAudioManager.setAudioState((AudioStateModule) normalAudioStateModule, new AudioManager.TaskListener() { // from class: com.tt.miniapp.business.media.AudioServiceImpl.setAudioState.1
            @Override // com.tt.miniapp.audio.audiocontext.AudioManager.TaskListener
            public void onSuccess() {
                callback.onSucceed();
            }

            @Override // com.tt.miniapp.audio.audiocontext.AudioManager.TaskListener
            public void onFail(int i, String str, Throwable th) {
                switch (i) {
                    case 1001:
                        AudioService.ResultLessCallback resultLessCallback = callback;
                        if (str == null) {
                            str = "";
                        }
                        resultLessCallback.onFailed(3, str);
                        break;
                    case 1002:
                    default:
                        AudioService.ResultLessCallback resultLessCallback2 = callback;
                        int cause_internal_error = AudioService.Companion.getCAUSE_INTERNAL_ERROR();
                        if (str == null) {
                            str = "";
                        }
                        resultLessCallback2.onFailed(cause_internal_error, str);
                        break;
                    case 1003:
                        AudioService.ResultLessCallback resultLessCallback3 = callback;
                        if (str == null) {
                            str = "";
                        }
                        resultLessCallback3.onFailed(5, str);
                        break;
                    case 1004:
                        AudioService.ResultLessCallback resultLessCallback4 = callback;
                        if (str == null) {
                            str = "";
                        }
                        resultLessCallback4.onFailed(6, str);
                        break;
                    case 1005:
                        AudioService.ResultLessCallback resultLessCallback5 = callback;
                        if (str == null) {
                            str = "";
                        }
                        resultLessCallback5.onFailed(7, str);
                        break;
                }
            }
        });
        this.audioMonitor.monitorInnerAudioSetData(normalAudioStateModule);
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_RESUME) {
            onEnterForeground();
        } else {
            if (event != Lifecycle.Event.ON_STOP || !BdpAudioCrossConfig.INSTANCE.pagePauseComponentPause(getAppContext().getApplicationContext())) {
                return;
            }
            onEnterBackground();
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.AudioService
    public String addAudioTrack(String videoPath, JSONArray audioParams, final AudioService.MediaEditListener listener) {
        int i;
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(audioParams, "audioParams");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (TextUtils.isEmpty(videoPath)) {
            return ApiCallResultHelper.generateIllegalParamExtraInfo("videoPath");
        }
        if (audioParams.length() <= 0) {
            return ApiCallResultHelper.generateIllegalParamExtraInfo("audioParams");
        }
        int length = audioParams.length();
        MediaEditParams.AudioElement[] audioElementArr = new MediaEditParams.AudioElement[length];
        PathService pathService = (PathService) getAppContext().getService(PathService.class);
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            JSONObject jSONObjectOptJSONObject = audioParams.optJSONObject(i3);
            String audioPath = jSONObjectOptJSONObject.optString("audioPath");
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("audioRange");
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("videoRange");
            if (!TextUtils.isEmpty(audioPath) && jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() >= 2 && jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() >= 2) {
                if (PathUtil.isLocalTTFileSchemePath(audioPath)) {
                    Intrinsics.checkNotNullExpressionValue(audioPath, "audioPath");
                    audioPath = pathService.toRealPath(audioPath);
                } else {
                    AbsPkgSource absPkgSource = (AbsPkgSource) getAppContext().getService(AbsPkgSource.class);
                    Intrinsics.checkNotNullExpressionValue(audioPath, "audioPath");
                    String strSyncExtractFile = absPkgSource.syncExtractFile(audioPath);
                    if (strSyncExtractFile != null) {
                        audioPath = strSyncExtractFile;
                    }
                }
                int iOptInt = jSONArrayOptJSONArray.optInt(i2);
                int iOptInt2 = jSONArrayOptJSONArray.optInt(1);
                int iOptInt3 = jSONArrayOptJSONArray2.optInt(i2);
                int iOptInt4 = jSONArrayOptJSONArray2.optInt(1);
                if (iOptInt < 0) {
                    iOptInt = 0;
                }
                if (iOptInt2 == -1) {
                    iOptInt2 = MediaEditUtil.getMediaDuration(audioPath);
                }
                if (iOptInt2 != 0 && iOptInt < iOptInt2) {
                    if (iOptInt3 < 0) {
                        iOptInt3 = 0;
                    }
                    if (iOptInt4 == -1) {
                        iOptInt4 = MediaEditUtil.getMediaDuration(videoPath);
                    }
                    if (iOptInt4 != 0 && iOptInt3 < iOptInt4) {
                        int i5 = iOptInt2 - iOptInt;
                        int i6 = iOptInt4 - iOptInt3;
                        if (i5 < i6) {
                            i = i5 + iOptInt3;
                        } else if (i5 > i6) {
                            iOptInt2 = i6 + iOptInt;
                            i = iOptInt4;
                        } else {
                            i = iOptInt4;
                        }
                        audioElementArr[i3] = new MediaEditParams.AudioElement(audioPath, iOptInt, iOptInt2, iOptInt3, i);
                        i4++;
                    }
                }
            }
            i3++;
            i2 = 0;
        }
        if (i4 == 0) {
            return "the count of audio track is 0";
        }
        String strChangeSrcPath = changeSrcPath(pathService.toRealPath(videoPath));
        MediaEditUtil.addAudioTrack(strChangeSrcPath, createOutputPath(strChangeSrcPath), audioElementArr, new MediaEditListener() { // from class: com.tt.miniapp.business.media.AudioServiceImpl.addAudioTrack.1
            public int oldProgress;

            public final int getOldProgress() {
                return this.oldProgress;
            }

            public final void setOldProgress(int i7) {
                this.oldProgress = i7;
            }

            @Override // com.tt.miniapp.media.base.MediaEditListener
            public void onProgress(float f) {
                int iTransformFloat2Int = this.transformFloat2Int(f);
                if (iTransformFloat2Int > this.oldProgress) {
                    listener.onProgress(iTransformFloat2Int);
                    this.oldProgress = iTransformFloat2Int;
                }
            }

            @Override // com.tt.miniapp.media.base.MediaEditListener
            public void onFail(int i7, String msgRaw) {
                String str;
                Intrinsics.checkNotNullParameter(msgRaw, "msgRaw");
                if (DebugUtil.DEBUGLOG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onFail: ");
                    sb.append(msgRaw);
                    BdpLogger.d("AudioServiceImpl", StringBuilderCache.release(sb));
                }
                if (i7 != -1001) {
                    if (i7 != -1000) {
                        str = "editing fail";
                    } else {
                        str = "feature not support";
                    }
                } else {
                    str = "invalid params";
                }
                listener.onFail(str);
            }

            @Override // com.tt.miniapp.media.base.MediaEditListener
            public void onSuccess(String outputPath, long j) {
                Intrinsics.checkNotNullParameter(outputPath, "outputPath");
                if (DebugUtil.DEBUGLOG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onSuccess,time cost:");
                    sb.append(j / 1000);
                    sb.append("s,output path=");
                    sb.append(outputPath);
                    BdpLogger.d("AudioServiceImpl", StringBuilderCache.release(sb));
                }
                listener.onSuccess(outputPath, j);
            }
        });
        return null;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.AudioService
    public void operateAudio(int i, int i2, final AudioService.ResultLessCallback callback, Object... args) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(args, "args");
        AudioManager.TaskListener taskListener = new AudioManager.TaskListener() { // from class: com.tt.miniapp.business.media.AudioServiceImpl$operateAudio$taskListener$1
            @Override // com.tt.miniapp.audio.audiocontext.AudioManager.TaskListener
            public void onSuccess() {
                callback.onSucceed();
            }

            @Override // com.tt.miniapp.audio.audiocontext.AudioManager.TaskListener
            public void onFail(int i3, String str, Throwable th) {
                if (i3 != 1001) {
                    if (i3 != 1002) {
                        AudioService.ResultLessCallback resultLessCallback = callback;
                        int cause_internal_error = AudioService.Companion.getCAUSE_INTERNAL_ERROR();
                        if (str == null) {
                            str = "";
                        }
                        resultLessCallback.onFailed(cause_internal_error, str);
                        return;
                    }
                    AudioService.ResultLessCallback resultLessCallback2 = callback;
                    if (str == null) {
                        str = "";
                    }
                    resultLessCallback2.onFailed(4, str);
                    return;
                }
                AudioService.ResultLessCallback resultLessCallback3 = callback;
                if (str == null) {
                    str = "";
                }
                resultLessCallback3.onFailed(3, str);
            }
        };
        AudioService.Companion companion = AudioService.Companion;
        if (i2 == companion.getCOMMAND_PLAY()) {
            this.mAudioManager.play(i, taskListener);
            return;
        }
        if (i2 == companion.getCOMMAND_PAUSE()) {
            this.mAudioManager.pause(i, taskListener);
            return;
        }
        if (i2 == companion.getCOMMAND_STOP()) {
            this.mAudioManager.stop(i, taskListener);
            return;
        }
        if (i2 == companion.getCOMMAND_SEEK()) {
            try {
                TTVideoAudio tTVideoAudio = this.mAudioManager;
                Object obj = args[0];
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                tTVideoAudio.seek(i, ((Integer) obj).intValue(), taskListener);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.bu.med.aud51", "opeau", "java/lang/Exception", ProfileManager.VERSION);
                int cause_internal_error = AudioService.Companion.getCAUSE_INTERNAL_ERROR();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Can't seek audio, with args: ");
                sb.append(args);
                callback.onFailed(cause_internal_error, StringBuilderCache.release(sb));
                return;
            }
        }
        callback.onFailed(companion.getCAUSE_UNKNOWN_COMMAND(), "Unknown command");
    }
}
