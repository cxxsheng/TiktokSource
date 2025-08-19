package com.tt.miniapp.audio.codec;

import android.media.AudioRecord;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.media.entity.AudioRecorderConfig;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaAudioService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.RecordError;
import com.tt.miniapp.audio.RecordErrorType;
import com.tt.miniapp.audio.RecordState;
import com.tt.miniapp.audio.base.AudioData;
import com.tt.miniapp.audio.base.AudioDataContainer;
import com.tt.miniapp.audio.base.IRecorder;
import com.tt.miniapp.audio.base.IRecorderListener;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class AudioRecorder implements IRecorder {
    public final String TAG;
    public final AudioRecorderConfig config;
    public final AudioDataContainer dataContainer;
    public final IRecorderListener listener;
    public AudioRecord mAudioRecord;
    public int mBufferSize;
    public volatile boolean mIsRecord;
    public RecordState mState;
    public final Runnable recordRunnable;

    private final int getChannelType(int i) {
        return i == 1 ? 16 : 12;
    }

    public final AudioRecorderConfig getConfig() {
        return this.config;
    }

    @Override // com.tt.miniapp.audio.base.IRecorder
    public void pause() {
        if (!this.mIsRecord) {
            return;
        }
        this.mIsRecord = false;
        this.mState = RecordState.PAUSE;
    }

    @Override // com.tt.miniapp.audio.base.IRecorder
    public void start() {
        if (!initAudioRecord(this.config)) {
            return;
        }
        this.dataContainer.resetData();
        this.mIsRecord = true;
        this.mState = RecordState.START;
        BdpPool.execute(this.recordRunnable);
    }

    @Override // com.tt.miniapp.audio.base.IRecorder
    public void stop() {
        RecordState recordState = this.mState;
        RecordState recordState2 = RecordState.STOP;
        if (recordState != recordState2 && recordState != RecordState.IDLE) {
            this.mIsRecord = false;
            this.mState = recordState2;
            release();
        }
    }

    @Override // com.tt.miniapp.audio.base.IRecorder
    public void resume() {
        if (this.mIsRecord) {
            return;
        }
        if (this.mState != RecordState.PAUSE) {
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("can't from ");
            sb.append(this.mState.name());
            sb.append(" to resume");
            BdpLogger.e(str, StringBuilderCache.release(sb));
            return;
        }
        this.mState = RecordState.START;
        this.mIsRecord = true;
        BdpPool.execute(this.recordRunnable);
    }

    @Override // com.tt.miniapp.audio.base.IRecorder
    public void release() {
        this.mIsRecord = false;
        try {
            BdpBpeaAudioService bdpBpeaAudioService = (BdpBpeaAudioService) BdpManager.getInst().getService(BdpBpeaAudioService.class);
            bdpBpeaAudioService.stopRecording(this.mAudioRecord, "bpea-miniapp_release_audio_recorder_stop");
            bdpBpeaAudioService.releaseRecorder(this.mAudioRecord, "bpea-miniapp_release_audio_recorder");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.au.cod1.aud6", "rel", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(this.TAG, "release audio record", e);
        }
        this.mAudioRecord = null;
        this.mState = RecordState.IDLE;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(this.TAG, "release success");
        }
    }

    private final boolean initAudioRecord(AudioRecorderConfig audioRecorderConfig) {
        try {
            int minBufferSize = AudioRecord.getMinBufferSize(audioRecorderConfig.getSampleRate(), getChannelType(audioRecorderConfig.getNumberOfChannels()), 2);
            if (audioRecorderConfig.getFrameSize() != 0) {
                int frameSize = audioRecorderConfig.getFrameSize() * 1024;
                if (frameSize < minBufferSize) {
                    BdpLogger.e(this.TAG, "frame size is small than min buffer size");
                    this.listener.onError(new RecordError(-1, "init error", RecordErrorType.THROWOUT));
                    return false;
                }
                this.mBufferSize = getBufferSize(frameSize, minBufferSize);
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d(this.TAG, "frameSize_byte = ", Integer.valueOf(frameSize), "mBufferSize = ", Integer.valueOf(this.mBufferSize));
                }
            } else {
                this.mBufferSize = minBufferSize;
            }
            this.mAudioRecord = new AudioRecord(1, audioRecorderConfig.getSampleRate(), getChannelType(audioRecorderConfig.getNumberOfChannels()), 2, this.mBufferSize);
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.au.cod1.aud6", "inaurec", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(this.TAG, e);
            return false;
        }
    }

    private final int getBufferSize(int i, int i2) {
        while (i % i2 != 0) {
            i2++;
        }
        return i2;
    }

    public AudioRecorder(AudioRecorderConfig config, AudioDataContainer dataContainer, IRecorderListener listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(dataContainer, "dataContainer");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.config = config;
        this.dataContainer = dataContainer;
        this.listener = listener;
        this.TAG = "Recorder_AudioRecorder";
        this.mState = RecordState.IDLE;
        this.recordRunnable = new Runnable() { // from class: com.tt.miniapp.audio.codec.AudioRecorder$recordRunnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AudioRecord audioRecord;
                int i;
                AudioRecorder audioRecorder = this.this$0;
                if (audioRecorder.mAudioRecord == null) {
                    return;
                }
                try {
                    int i2 = audioRecorder.mBufferSize;
                    byte[] bArr = new byte[i2];
                    BdpBpeaAudioService bdpBpeaAudioService = (BdpBpeaAudioService) BdpManager.getInst().getService(BdpBpeaAudioService.class);
                    bdpBpeaAudioService.startRecording(this.this$0.mAudioRecord, "bpea-miniapp_audio_recorder_start");
                    while (this.this$0.mIsRecord && (audioRecord = this.this$0.mAudioRecord) != null && (i = audioRecord.read(bArr, 0, i2)) >= 0) {
                        this.this$0.dataContainer.setAudioData(new AudioData(bArr, i, false));
                    }
                    bdpBpeaAudioService.stopRecording(this.this$0.mAudioRecord, "bpea-miniapp_audio_recorder_stop");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.au.cod1.AudioRecorder$recordRunnable$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e(this.this$0.TAG, "stop audio record", e);
                }
            }
        };
    }
}
