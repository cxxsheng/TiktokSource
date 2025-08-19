package com.bytedance.minigame.merge.app.minigame.business.social.share.record;

import X.C0JON;
import X.C486640Ivz;
import X.C490490J5g;
import android.app.Activity;
import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.RectF;
import android.media.MediaCodec;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.text.TextUtils;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.MarkArrowHelper;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.MarkHelper;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.RecordStateCallback;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.StartCallback;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.StopCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class GameRecordImpl implements Runnable {
    public static final String[] ENCODER_BLACK_LIST = {"c2.android.avc.encoder"};
    public CallbackRunnable _d_p;
    public IRecord iGameStopRecordCallback;
    public MediaCodec.BufferInfo mAudioBufferInfo;
    public MediaCodec mAudioEncoder;
    public long mAudioRecordHandle;
    public int mAudioTrackIndex;
    public boolean mAudioWrite;
    public final BdpAppContext mContext;
    public int mFrameRate;
    public IMglGameEngineAbility mGameEngine;
    public long mLastRecordDuration;
    public MarkArrowHelper mMarkArrowHelper;
    public final MarkHelper mMarkHelper;
    public MediaMuxer mMediaMuxer;
    public boolean mMuxerStarted;
    public int mRecordState;
    public RecordStateCallback mStateCallback;
    public int mTrackCount;
    public MediaCodec.BufferInfo mVideoBufferInfo;
    public MediaCodec mVideoEncoder;
    public String mVideoFilePath;
    public int mVideoHeight;
    public Surface mVideoInputSurface;
    public long mVideoRecordHandle;
    public int mVideoTrackIndex;
    public int mVideoWidth;
    public boolean mVideoWrite;
    public boolean mWaitStop;
    public long mLastVideoTimeUs = -1;
    public final AtomicBoolean mIsRecordPaused = new AtomicBoolean(false);

    public interface IRecord {
        void startResult(StartCallback.CallbackType callbackType, String str);

        void stopResult(StopCallback.CallbackType callbackType, String str);

        void throwException(Throwable th);
    }

    public boolean isRecordStop() {
        if (this.mRecordState == 0) {
            return true;
        }
        return false;
    }

    public boolean isRecordStarted() {
        if (this.mRecordState == 3) {
            return true;
        }
        return false;
    }

    public boolean isRecording() {
        if (this.mRecordState == 3 && !this.mIsRecordPaused.get()) {
            return true;
        }
        return false;
    }

    public void pauseRecord() {
        synchronized (this.mIsRecordPaused) {
            this.mIsRecordPaused.set(true);
        }
        if (this.mRecordState != 0) {
            updateRecordState("pause", null);
        }
    }

    public void resumeRecord() {
        synchronized (this.mIsRecordPaused) {
            this.mIsRecordPaused.set(false);
            this.mIsRecordPaused.notify();
        }
        if (this.mRecordState != 0) {
            updateRecordState("resume", null);
        }
    }

    private void initMediaMuxer() throws IOException {
        File file = new File(this.mVideoFilePath);
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        file.createNewFile();
        this.mMediaMuxer = new MediaMuxer(this.mVideoFilePath, 0);
        this.mMuxerStarted = false;
        this.mVideoTrackIndex = -1;
        this.mAudioTrackIndex = -1;
    }

    private void prepareAudioEncoder() {
        this.mAudioBufferInfo = new MediaCodec.BufferInfo();
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", 44100, 2);
        mediaFormatCreateAudioFormat.setInteger("aac-profile", 2);
        mediaFormatCreateAudioFormat.setInteger("bitrate", 131072);
        mediaFormatCreateAudioFormat.setInteger("max-input-size", 32768);
        MediaCodec mediaCodecFindEncoderForFormat = findEncoderForFormat(mediaFormatCreateAudioFormat);
        this.mAudioEncoder = mediaCodecFindEncoderForFormat;
        mediaCodecFindEncoderForFormat.configure(mediaFormatCreateAudioFormat, (Surface) null, (MediaCrypto) null, 1);
        this.mAudioEncoder.start();
        this.mGameEngine.setupAudioSampler(this.mAudioEncoder);
    }

    private void releaseAudioRecord() {
        MediaCodec mediaCodec = this.mAudioEncoder;
        if (mediaCodec != null) {
            mediaCodec.stop();
            this.mAudioEncoder.release();
            this.mAudioEncoder = null;
        }
        this.mLastRecordDuration = getRecordDuration();
        this.mGameEngine.releaseRecord();
        long j = this.mAudioRecordHandle;
        if (j != 0) {
            this.mGameEngine.stopAudioCapture(j);
            this.mAudioRecordHandle = 0L;
        }
        this.mAudioWrite = false;
    }

    private void releaseEncoderAndMuxer() {
        AppBrandLogger.d("GameRecordImpl", "releasing encoder objects");
        releaseVideoEncoder();
        releaseAudioRecord();
        if (this.mMediaMuxer != null && this.mMuxerStarted) {
            AppBrandLogger.d("GameRecordImpl", "really stop Muxer");
            this.mMediaMuxer.stop();
            this.mMediaMuxer.release();
            this.mMediaMuxer = null;
        }
    }

    private void releaseEncoderWhenInitFail() {
        try {
            releaseEncoderAndMuxer();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.bu.so.sha.rec.gam16", "relenc2whinfa", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("GameRecordImpl", "releaseEncoderWhenInitFail", e);
        }
    }

    private void releaseVideoEncoder() {
        MediaCodec mediaCodec = this.mVideoEncoder;
        if (mediaCodec != null) {
            mediaCodec.stop();
            this.mVideoEncoder.release();
            this.mVideoEncoder = null;
        }
        long j = this.mVideoRecordHandle;
        if (j != 0) {
            this.mGameEngine.stopVideoRecord(j);
            this.mVideoRecordHandle = 0L;
        }
        Surface surface = this.mVideoInputSurface;
        if (surface != null && surface.isValid()) {
            this.mVideoInputSurface.release();
        }
        this.mVideoWrite = false;
    }

    public long getRecordDuration() {
        if (this.mGameEngine.getPresentationTime() == 0) {
            AppBrandLogger.e("GameRecordImpl", "getRecordDuration fail, audioSampler is null");
            return this.mLastRecordDuration;
        }
        AppBrandLogger.d("GameRecordImpl", "[getRecordDuration]:", Long.valueOf(this.mGameEngine.getPresentationTime() / 1000));
        return this.mGameEngine.getPresentationTime() / 1000;
    }

    private void drainAudioEncoder() throws JSONException {
        while (true) {
            int iDequeueOutputBuffer = this.mAudioEncoder.dequeueOutputBuffer(this.mAudioBufferInfo, 0L);
            if (iDequeueOutputBuffer != -1) {
                if (iDequeueOutputBuffer == -2) {
                    resetAudioOutputFormat();
                } else if (iDequeueOutputBuffer < 0) {
                    AppBrandLogger.i("GameRecordImpl", "unexpected result from encoder.dequeueOutputBuffer: ", Integer.valueOf(iDequeueOutputBuffer));
                } else {
                    try {
                        writeAudioData(this.mAudioEncoder.getOutputBuffer(iDequeueOutputBuffer), iDequeueOutputBuffer);
                        if ((this.mAudioBufferInfo.flags & 4) != 0) {
                            return;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.bu.so.sha.rec.gam16", "dra4auenc2", "java/lang/Exception", ProfileManager.VERSION);
                        AppBrandLogger.e("GameRecordImpl", "write audio frame fail ", e);
                        updateRecordState("error", "write audio frame fail");
                        stop(null);
                        return;
                    }
                }
            } else {
                return;
            }
        }
    }

    private void initVideoWidthAndHeight() {
        Activity currentActivity = this.mContext.getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        int screenWidthWithNavBar = UIUtils.getScreenWidthWithNavBar(currentActivity);
        int screenHeightWithNavBar = UIUtils.getScreenHeightWithNavBar(currentActivity);
        if (UIUtils.isScreenOriatationPortrait(currentActivity)) {
            this.mVideoWidth = OpenOptimizeTakePhotoMaxW.OPTION_W;
            this.mVideoHeight = (int) ((screenHeightWithNavBar * OpenOptimizeTakePhotoMaxW.OPTION_W) / screenWidthWithNavBar);
        } else {
            this.mVideoHeight = OpenOptimizeTakePhotoMaxW.OPTION_W;
            this.mVideoWidth = (int) ((screenWidthWithNavBar * OpenOptimizeTakePhotoMaxW.OPTION_W) / screenHeightWithNavBar);
        }
        int i = this.mVideoWidth;
        if (i % 2 == 1) {
            this.mVideoWidth = i + 1;
        }
        int i2 = this.mVideoHeight;
        if (i2 % 2 == 1) {
            this.mVideoHeight = i2 + 1;
        }
    }

    private void prepareVideoEncoder() {
        this.mVideoBufferInfo = new MediaCodec.BufferInfo();
        initVideoWidthAndHeight();
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", this.mVideoWidth, this.mVideoHeight);
        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
        mediaFormatCreateVideoFormat.setInteger("bitrate", (this.mVideoWidth * this.mVideoHeight) << 2);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", 29);
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 1);
        MediaCodec mediaCodecFindEncoderForFormat = findEncoderForFormat(mediaFormatCreateVideoFormat);
        this.mVideoEncoder = mediaCodecFindEncoderForFormat;
        mediaCodecFindEncoderForFormat.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
        this.mVideoInputSurface = this.mVideoEncoder.createInputSurface();
        this.mVideoEncoder.start();
    }

    private void resetAudioOutputFormat() throws JSONException {
        if (!this.mMuxerStarted) {
            MediaFormat outputFormat = this.mAudioEncoder.getOutputFormat();
            AppBrandLogger.i("GameRecordImpl", "output format changed.\n new format: ", outputFormat.toString());
            this.mAudioTrackIndex = this.mMediaMuxer.addTrack(outputFormat);
            int i = this.mTrackCount + 1;
            this.mTrackCount = i;
            if (i == 2) {
                this.mMediaMuxer.start();
                this.mMuxerStarted = true;
                AppBrandLogger.d("GameRecordImpl", "started media muxer");
            }
            AppBrandLogger.d("GameRecordImpl", "audioIndex = ", Integer.valueOf(this.mAudioTrackIndex));
            return;
        }
        updateRecordState("error", "audio output format already changed!");
        throw new RuntimeException("format changed twice");
    }

    private void resetVideoOutputFormat() throws JSONException {
        if (!this.mMuxerStarted) {
            MediaFormat outputFormat = this.mVideoEncoder.getOutputFormat();
            AppBrandLogger.i("GameRecordImpl", "output format changed.\n new format: ", outputFormat.toString());
            this.mVideoTrackIndex = this.mMediaMuxer.addTrack(outputFormat);
            int i = this.mTrackCount + 1;
            this.mTrackCount = i;
            if (i == 2) {
                this.mMediaMuxer.start();
                this.mMuxerStarted = true;
                AppBrandLogger.d("GameRecordImpl", "started media muxer");
            }
            AppBrandLogger.d("GameRecordImpl", "videoIndex=", Integer.valueOf(this.mVideoTrackIndex));
            return;
        }
        updateRecordState("error", "video output format already changed!");
        throw new IllegalStateException("output format already changed!");
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        while (this.mRecordState == 3) {
            try {
                if (this.mIsRecordPaused.get()) {
                    synchronized (this.mIsRecordPaused) {
                        if (this.mIsRecordPaused.get()) {
                            try {
                                AppBrandLogger.d("GameRecordImpl", "isPaused...");
                                this.mIsRecordPaused.wait();
                            } catch (InterruptedException e) {
                                CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.bu.so.sha.rec.gam16", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                                AppBrandLogger.e("GameRecordImpl", "isRecordPaused.wait exception", e);
                            }
                        }
                    }
                }
                this.mGameEngine.flushRecord(this.mVideoRecordHandle, this.mAudioRecordHandle);
                drainVideoEncoder(false);
                drainAudioEncoder();
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.me.ap.mi.bu.so.sha.rec.gam16", "ru", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.e("GameRecordImpl", "Game Record stop fail ", e2.getMessage(), e2);
                String strLIZIZ = C0JON.LIZIZ(e2);
                throwRecordException(this.iGameStopRecordCallback, e2);
                this.iGameStopRecordCallback = null;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("stop record fail, ");
                sb.append(strLIZIZ);
                updateRecordState("error", StringBuilderCache.release(sb));
            }
        }
        this.mRecordState = 1;
        this.mVideoEncoder.signalEndOfInputStream();
        drainVideoEncoder(true);
        drainAudioEncoder();
        releaseEncoderAndMuxer();
        if (!((AuthorizationService) this.mContext.getService(AuthorizationService.class)).getAuthorizeManager().isGranted(MiniGamePermissions.SCREEN_RECORD, true)) {
            stopRecordResult(this.iGameStopRecordCallback, StopCallback.CallbackType.NO_RECORD_PERMISSION, null);
            updateRecordState("error", "no permission to record screen");
            IOUtils.deleteFile(this.mVideoFilePath);
        } else {
            stopRecordResult(this.iGameStopRecordCallback, StopCallback.CallbackType.SUCCESS, this.mVideoFilePath);
            updateRecordState("stop", null);
        }
        this.iGameStopRecordCallback = null;
        this.mRecordState = 0;
    }

    public void setVideoFilePath(String str) {
        this.mVideoFilePath = str;
    }

    private boolean isInefficientEncoder(String str) {
        for (String str2 : ENCODER_BLACK_LIST) {
            if (TextUtils.equals(str2, str)) {
                return true;
            }
        }
        return false;
    }

    private MediaCodec findEncoderForFormat(MediaFormat mediaFormat) {
        String strFindEncoderForFormat = new MediaCodecList(0).findEncoderForFormat(mediaFormat);
        if (!TextUtils.isEmpty(strFindEncoderForFormat) && !isInefficientEncoder(strFindEncoderForFormat)) {
            return MediaCodec.createByCodecName(strFindEncoderForFormat);
        }
        return MediaCodec.createEncoderByType(mediaFormat.getString("mime"));
    }

    private void drainVideoEncoder(boolean z) throws JSONException {
        while (true) {
            int iDequeueOutputBuffer = this.mVideoEncoder.dequeueOutputBuffer(this.mVideoBufferInfo, 0L);
            if (iDequeueOutputBuffer == -1) {
                if (!z) {
                    return;
                }
            } else if (iDequeueOutputBuffer == -2) {
                resetVideoOutputFormat();
            } else if (iDequeueOutputBuffer < 0) {
                AppBrandLogger.i("GameRecordImpl", "unexpected result from encoder.dequeueOutputBuffer: ", Integer.valueOf(iDequeueOutputBuffer));
            } else {
                try {
                    writeVideoData(this.mVideoEncoder.getOutputBuffer(iDequeueOutputBuffer), iDequeueOutputBuffer);
                    if ((this.mVideoBufferInfo.flags & 4) != 0) {
                        if (!z) {
                            AppBrandLogger.e("GameRecordImpl", "reached end of stream unexpectedly");
                            return;
                        } else {
                            AppBrandLogger.d("GameRecordImpl", "end of stream reached");
                            return;
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.bu.so.sha.rec.gam16", "dra4vienc2", "java/lang/Exception", ProfileManager.VERSION);
                    AppBrandLogger.e("GameRecordImpl", "write video frame fail", e);
                    updateRecordState("error", "write video frame fail");
                    stop(null);
                    return;
                }
            }
        }
    }

    public void stop(IRecord iRecord) {
        if (this.mRecordState != 3) {
            stopRecordResult(iRecord, StopCallback.CallbackType.NOT_START_RECORD, null);
            return;
        }
        this.iGameStopRecordCallback = iRecord;
        if (this.mAudioWrite && this.mVideoWrite) {
            this.mRecordState = 1;
            AppBrandLogger.d("GameRecordImpl", "stop immediately");
        } else {
            this.mWaitStop = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("wait stop, audioWrite = ");
            sb.append(this.mAudioWrite);
            sb.append(" videoWrite = ");
            sb.append(this.mVideoWrite);
            AppBrandLogger.i("GameRecordImpl", StringBuilderCache.release(sb));
        }
        synchronized (this.mIsRecordPaused) {
            this.mIsRecordPaused.set(false);
            this.mIsRecordPaused.notify();
        }
    }

    private void throwRecordException(IRecord iRecord, Throwable th) {
        if (iRecord != null) {
            iRecord.throwException(th);
        }
    }

    private void writeAudioData(ByteBuffer byteBuffer, int i) throws JSONException {
        if (byteBuffer != null) {
            if ((this.mAudioBufferInfo.flags & 2) != 0) {
                AppBrandLogger.d("GameRecordImpl", "ignoring BUFFER_FLAG_CODEC_CONFIG");
                this.mAudioBufferInfo.size = 0;
            }
            MediaCodec.BufferInfo bufferInfo = this.mAudioBufferInfo;
            if (bufferInfo.size != 0 && this.mMuxerStarted) {
                byteBuffer.position(bufferInfo.offset);
                MediaCodec.BufferInfo bufferInfo2 = this.mAudioBufferInfo;
                byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
                this.mMediaMuxer.writeSampleData(this.mAudioTrackIndex, byteBuffer, this.mAudioBufferInfo);
                this.mAudioWrite = true;
                if (this.mVideoWrite && this.mWaitStop) {
                    AppBrandLogger.i("GameRecordImpl", "ready to stop");
                    this.mWaitStop = false;
                    this.mRecordState = 1;
                }
            }
            this.mAudioEncoder.releaseOutputBuffer(i, false);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("audio encoderOutputBuffer ");
        sb.append(i);
        sb.append(" was null");
        updateRecordState("error", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("encoderOutputBuffer ");
        sb2.append(i);
        sb2.append(" was null");
        throw new RuntimeException(StringBuilderCache.release(sb2));
    }

    private void writeVideoData(ByteBuffer byteBuffer, int i) throws JSONException {
        if (byteBuffer != null) {
            if ((this.mVideoBufferInfo.flags & 2) != 0) {
                AppBrandLogger.d("GameRecordImpl", "ignoring BUFFER_FLAG_CODEC_CONFIG");
                this.mVideoBufferInfo.size = 0;
            }
            MediaCodec.BufferInfo bufferInfo = this.mVideoBufferInfo;
            if (bufferInfo.size != 0 && this.mMuxerStarted) {
                byteBuffer.position(bufferInfo.offset);
                MediaCodec.BufferInfo bufferInfo2 = this.mVideoBufferInfo;
                byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
                this.mVideoBufferInfo.presentationTimeUs = this.mGameEngine.getPresentationTime();
                MediaCodec.BufferInfo bufferInfo3 = this.mVideoBufferInfo;
                long j = bufferInfo3.presentationTimeUs;
                long j2 = this.mLastVideoTimeUs;
                if (j <= j2) {
                    bufferInfo3.presentationTimeUs = j2 + ImSdkSlowDbOpCostLimitSettings.DEFAULT;
                }
                this.mLastVideoTimeUs = bufferInfo3.presentationTimeUs;
                this.mMediaMuxer.writeSampleData(this.mVideoTrackIndex, byteBuffer, bufferInfo3);
                this.mVideoWrite = true;
                if (this.mAudioWrite && this.mWaitStop) {
                    AppBrandLogger.i("GameRecordImpl", "ready to stop");
                    this.mWaitStop = false;
                    this.mRecordState = 1;
                }
            }
            this.mVideoEncoder.releaseOutputBuffer(i, false);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("video encoderOutputBuffer ");
        sb.append(i);
        sb.append(" was null");
        updateRecordState("error", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("encoderOutputBuffer ");
        sb2.append(i);
        sb2.append(" was null");
        throw new RuntimeException(StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public void updateRecordState(String str, String str2) throws JSONException {
        String schemePath;
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.mStateCallback != null) {
                if (!TextUtils.equals(str, "stop") && !TextUtils.equals(str, "interrupted")) {
                    schemePath = null;
                } else {
                    schemePath = ((PathService) this.mContext.getService(PathService.class)).toSchemePath(this.mVideoFilePath);
                }
                switch (str.hashCode()) {
                    case -1947652542:
                        if (str.equals("interrupted")) {
                            this.mStateCallback.onGameRecordStateInterrupted(str, schemePath);
                            break;
                        }
                        break;
                    case -934426579:
                        if (str.equals("resume")) {
                            this.mStateCallback.onGameRecordStateResume(str);
                            break;
                        }
                        break;
                    case 3540994:
                        if (str.equals("stop")) {
                            this.mStateCallback.onGameRecordStateStop(str, schemePath);
                            break;
                        }
                        break;
                    case 96784904:
                        if (str.equals("error")) {
                            this.mStateCallback.onGameRecordStateError(str, str2);
                            break;
                        }
                        break;
                    case 106440182:
                        if (str.equals("pause")) {
                            this.mStateCallback.onGameRecordStatePause(str);
                            break;
                        }
                        break;
                    case 109757538:
                        if (str.equals("start")) {
                            this.mStateCallback.onGameRecordStateStart(str);
                            break;
                        }
                        break;
                }
                jSONObject.put("state", str);
                jSONObject.put(MiPushCommandMessage.KEY_REASON, str2);
                jSONObject.put("videoPath", schemePath);
                C486640Ivz.LIZJ(this.mContext, null, null, "mg_game_record", Arrays.asList("start", "stop", "interrupted", "error", "pause", "resume").indexOf(str), jSONObject);
                if (TextUtils.equals(str, "error")) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str2);
                    C486640Ivz.LIZ(this.mContext, null, "mg_game_record_error", null, null, jSONObject2);
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.bu.so.sha.rec.gam16", "urecsta1", "org/json/JSONException", ProfileManager.VERSION);
            AppBrandLogger.e("GameRecordImpl", e);
        }
    }

    private void stopRecordResult(IRecord iRecord, StopCallback.CallbackType callbackType, String str) {
        if (iRecord != null) {
            iRecord.stopResult(callbackType, str);
        }
    }

    public void startRecordResult(IRecord iRecord, StartCallback.CallbackType callbackType, String str) {
        if (iRecord != null) {
            iRecord.startResult(callbackType, str);
        }
    }

    public GameRecordImpl(BdpAppContext bdpAppContext, IMglGameEngineAbility iMglGameEngineAbility, RecordStateCallback recordStateCallback) {
        this.mStateCallback = recordStateCallback;
        this.mContext = bdpAppContext;
        this.mGameEngine = iMglGameEngineAbility;
        this.mMarkHelper = (MarkHelper) bdpAppContext.getService(MarkHelper.class);
        this.mMarkArrowHelper = new MarkArrowHelper(bdpAppContext);
    }

    public void realStartRecord(final IRecord iRecord, final long j, final Bitmap bitmap, final RectF rectF) {
        this.mGameEngine.post(new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.business.social.share.record.GameRecordImpl.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                GameRecordImpl gameRecordImpl = GameRecordImpl.this;
                if (gameRecordImpl.mRecordState != 2) {
                    gameRecordImpl.startRecordResult(iRecord, StartCallback.CallbackType.NOT_READY_RECORD, null);
                    return;
                }
                AppBrandLogger.d("GameRecordImpl", "record-mark:", rectF, bitmap);
                GameRecordImpl gameRecordImpl2 = GameRecordImpl.this;
                gameRecordImpl2.mVideoRecordHandle = gameRecordImpl2.mGameEngine.startVideoRecord(j, gameRecordImpl2.mVideoInputSurface, gameRecordImpl2.mFrameRate, bitmap, rectF);
                GameRecordImpl gameRecordImpl3 = GameRecordImpl.this;
                gameRecordImpl3.mAudioRecordHandle = gameRecordImpl3.mGameEngine.startAudioCapture();
                GameRecordImpl gameRecordImpl4 = GameRecordImpl.this;
                gameRecordImpl4.mRecordState = 3;
                gameRecordImpl4.updateRecordState("start", null);
                GameRecordImpl.this.startRecordResult(iRecord, StartCallback.CallbackType.SUCCESS, null);
                ThreadMethodProxy.start(new TransmitThread(GameRecordImpl.this, "GameRecord"));
            }
        });
    }

    public void start(final IRecord iRecord, final long j, int i, final MarkArgEntity markArgEntity) throws JSONException {
        RectF markRect;
        if (!((AuthorizationService) this.mContext.getService(AuthorizationService.class)).getAuthorizeManager().isGranted(MiniGamePermissions.SCREEN_RECORD, true)) {
            startRecordResult(iRecord, StartCallback.CallbackType.NO_RECORD_PERMISSION, "no permission to record screen");
            updateRecordState("error", "no permission to record screen");
            return;
        }
        if (this.mRecordState != 0) {
            startRecordResult(iRecord, StartCallback.CallbackType.HAS_START_RECORD, null);
            return;
        }
        if (TextUtils.isEmpty(this.mVideoFilePath)) {
            startRecordResult(iRecord, StartCallback.CallbackType.ILLEGAL_VIDEO_PATH, null);
            updateRecordState("error", "video file path illegal");
            return;
        }
        this.mFrameRate = i;
        this.mWaitStop = false;
        this.mVideoWrite = false;
        this.mAudioWrite = false;
        this.mRecordState = 2;
        this.mTrackCount = 0;
        this.mLastVideoTimeUs = -1L;
        try {
            prepareVideoEncoder();
            prepareAudioEncoder();
            initMediaMuxer();
            if (this.mMarkArrowHelper.isMarkOpen() && markArgEntity.isMarkOpen) {
                this.mMarkArrowHelper.fetchMarkBitMap(new MarkArrowHelper.MarkCallback() { // from class: com.bytedance.minigame.merge.app.minigame.business.social.share.record.GameRecordImpl.1
                    @Override // com.bytedance.minigame.merge.app.minigame.business.social.share.record.MarkArrowHelper.MarkCallback
                    public void onFinished(Bitmap bitmap, RectF rectF) {
                        PointF pointF = markArgEntity.point;
                        if (pointF.x > 0.0f && pointF.y > 0.0f) {
                            Application applicationContext = GameRecordImpl.this.mContext.getApplicationContext();
                            float fDip2Px = UIUtils.dip2Px(applicationContext, markArgEntity.point.x);
                            float fDip2Px2 = UIUtils.dip2Px(applicationContext, markArgEntity.point.y);
                            rectF.set(fDip2Px, fDip2Px2, rectF.width() + fDip2Px, rectF.height() + fDip2Px2);
                        }
                        RectF rectF2 = new RectF();
                        int[] iArrLIZIZ = C490490J5g.LIZIZ(GameRecordImpl.this.mContext);
                        rectF2.set((float) Math.floor((rectF.left / iArrLIZIZ[0]) * GameRecordImpl.this.mVideoWidth), (float) Math.floor((rectF.top / iArrLIZIZ[1]) * GameRecordImpl.this.mVideoHeight), (float) Math.floor((rectF.right / iArrLIZIZ[0]) * GameRecordImpl.this.mVideoWidth), (float) Math.floor((rectF.bottom / iArrLIZIZ[1]) * GameRecordImpl.this.mVideoHeight));
                        GameRecordImpl.this.realStartRecord(iRecord, j, bitmap, rectF2);
                    }
                });
                return;
            }
            if (this.mMarkHelper.isMarkOpen() && markArgEntity.isMarkOpen) {
                PointF pointF = markArgEntity.point;
                if (pointF.x >= 0.0f && pointF.y >= 0.0f) {
                    markRect = this.mMarkHelper.getMarkRect(pointF);
                } else {
                    markRect = this.mMarkHelper.getMarkRect(null);
                }
                markRect.set((float) Math.floor(markRect.left * this.mVideoWidth), (float) Math.floor(markRect.top * this.mVideoHeight), (float) Math.floor(markRect.right * this.mVideoWidth), (float) Math.floor(markRect.bottom * this.mVideoHeight));
                final RectF rectF = markRect;
                this.mMarkHelper.fetchMarkBitmap(new MarkHelper.MarkCallback() { // from class: com.bytedance.minigame.merge.app.minigame.business.social.share.record.GameRecordImpl.2
                    @Override // com.bytedance.minigame.merge.app.minigame.business.social.share.record.MarkHelper.MarkCallback
                    public void onFinished(Bitmap bitmap) {
                        GameRecordImpl.this.realStartRecord(iRecord, j, bitmap, rectF);
                    }
                });
                return;
            }
            realStartRecord(iRecord, j, null, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.bu.so.sha.rec.gam16", "st", "java/lang/Exception", ProfileManager.VERSION);
            String strLIZIZ = C0JON.LIZIZ(e);
            throwRecordException(iRecord, e);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start record fail, ");
            sb.append(strLIZIZ);
            updateRecordState("error", StringBuilderCache.release(sb));
            AppBrandLogger.e("GameRecordImpl", "start Record fail", e);
            releaseEncoderWhenInitFail();
        }
    }
}
