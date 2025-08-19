package com.ss.avframework.livestreamv2.core.audiorecord;

import android.os.Handler;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.audiorecord.AudioRecordProcessor;
import com.ss.avframework.capture.audio.AudioCapturer;
import com.ss.avframework.effect.IVideoEffectProcessor;
import com.ss.avframework.effect.VideoEffectUtilsWrapper;
import com.ss.avframework.engine.AudioTrack;
import com.ss.avframework.engine.MediaEngineFactory;
import com.ss.avframework.livestreamv2.AudioOriginFrameSink;
import com.ss.avframework.livestreamv2.ILiveStream;
import com.ss.avframework.livestreamv2.core.audiorecord.IAudioRecordManager;
import com.ss.avframework.livestreamv2.utils.TimerTaskUtils;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.SafeHandlerThread;
import com.ss.avframework.utils.SafeHandlerThreadPoolExecutor;
import java.io.File;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class AudioRecordManager implements IAudioRecordManager, ILiveStream.IAudioFrameAvailableListener, IVideoEffectProcessor.EffectMsgListener {
    public static final String TAG = "AudioRecordManager";
    public final AudioCapturer audioCapture;
    public AudioRecordProcessor audioRecordProcessor;
    public IAudioRecordManager.RecordStateCallback cb;
    public CircularByteBuffer circularByteBuffer;
    public Handler copyHandler;
    public SafeHandlerThread copyThread;
    public int effectId;
    public boolean isRecord;
    public final MediaEngineFactory mediaEngineFactory;
    public AudioTrack originAudioTrack;
    public AudioOriginFrameSink originFrameSink;
    public final IVideoEffectProcessor videoEffectProcessor;
    public String wavFilePath;
    public int maxDuration = 15;
    public String recordPath = "";
    public HashMap<Integer, String> wavFiles = new HashMap<>();
    public Runnable copyRunnable = new Runnable() { // from class: com.ss.avframework.livestreamv2.core.audiorecord.AudioRecordManager.1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            int iAvailable;
            CircularByteBuffer circularByteBuffer = AudioRecordManager.this.circularByteBuffer;
            if (circularByteBuffer == null || (iAvailable = circularByteBuffer.available()) == 0) {
                return;
            }
            byte[] bArr = new byte[iAvailable];
            AudioRecordManager.this.circularByteBuffer.get(bArr);
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(iAvailable);
            byteBufferAllocateDirect.put(bArr);
            AudioRecordProcessor audioRecordProcessor = AudioRecordManager.this.audioRecordProcessor;
            if (audioRecordProcessor != null) {
                audioRecordProcessor.writePcm(byteBufferAllocateDirect);
            }
        }
    };

    public int getEffectId() {
        return this.effectId;
    }

    public String getWavFilePath() {
        return this.wavFilePath;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onMessageReceived$0() {
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("timer up====");
        sb.append(this.maxDuration);
        AVLog.ioi(str, StringBuilderCache.release(sb));
        stopAudioRecord(-1);
    }

    @Override // com.ss.avframework.livestreamv2.core.audiorecord.IAudioRecordManager
    public void release() {
        VideoEffectUtilsWrapper.removeMessageCenterListener(this);
        AudioTrack audioTrack = this.originAudioTrack;
        if (audioTrack != null) {
            audioTrack.release();
            this.originAudioTrack = null;
        }
        Handler handler = this.copyHandler;
        if (handler != null) {
            QmiHandler.removeCallbacksAndMessages2(handler, null);
            this.copyHandler = null;
        }
        SafeHandlerThreadPoolExecutor.unlockThread(this.copyThread);
        this.copyThread = null;
        HashMap<Integer, String> map = this.wavFiles;
        if (map != null) {
            map.clear();
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.audiorecord.IAudioRecordManager
    public void startAudioRecord() {
        if (TextUtils.isEmpty(this.recordPath)) {
            AVLog.ioe(TAG, "record path is null , why=======");
            return;
        }
        String str = new SimpleDateFormat("yyyy-MM-dd_HH:mm:ss").format(new Date(System.currentTimeMillis()));
        File file = new File(this.recordPath);
        if (!file.exists()) {
            String str2 = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create dir:");
            sb.append(this.recordPath);
            AVLog.ioi(str2, StringBuilderCache.release(sb));
            file.mkdirs();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.recordPath);
        sb2.append("/");
        sb2.append(str);
        sb2.append(".wav");
        this.wavFilePath = StringBuilderCache.release(sb2);
        this.isRecord = true;
        if (this.originFrameSink == null) {
            this.originFrameSink = new AudioOriginFrameSink();
        }
        this.originFrameSink.setListener(this);
        if (this.originAudioTrack == null) {
            this.originAudioTrack = this.mediaEngineFactory.createAudioTrack(this.audioCapture);
        }
        this.originAudioTrack.addAudioSink(this.originFrameSink);
    }

    public void setEffectId(int i) {
        this.effectId = i;
    }

    @Override // com.ss.avframework.livestreamv2.core.audiorecord.IAudioRecordManager
    public void setRecordPath(String str) {
        this.recordPath = str;
    }

    private void sendWavFileToEffect(int i) {
        if (this.videoEffectProcessor != null && i > 0) {
            if (this.wavFiles.get(Integer.valueOf(i)) == null) {
                AVLog.ioe(TAG, "something wrong!!!!");
                return;
            }
            String str = String.format("{\"record_filename\":\"%s\"}", this.wavFiles.get(Integer.valueOf(i)));
            String str2 = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("send effect msg:");
            sb.append(str);
            AVLog.ioi(str2, StringBuilderCache.release(sb));
            this.videoEffectProcessor.sendEffectMsg(43, 2, i, str);
        }
    }

    private void stopAudioRecord(int i) {
        if (!this.isRecord) {
            AVLog.ioi(TAG, "already call stopAudioRecord somewhere else");
            sendWavFileToEffect(i);
            return;
        }
        this.isRecord = false;
        this.maxDuration = 15;
        AudioOriginFrameSink audioOriginFrameSink = this.originFrameSink;
        if (audioOriginFrameSink != null) {
            audioOriginFrameSink.setListener(null);
            AudioRecordProcessor audioRecordProcessor = this.audioRecordProcessor;
            if (audioRecordProcessor != null) {
                audioRecordProcessor.stopRecord();
            }
            AudioTrack audioTrack = this.originAudioTrack;
            if (audioTrack != null) {
                audioTrack.removeAudioSink(this.originFrameSink);
            }
            sendWavFileToEffect(i);
        }
        TimerTaskUtils.removeTask("effect audio record");
        Handler handler = this.copyHandler;
        if (handler != null) {
            QmiHandler.removeCallbacksAndMessages2(handler, null);
        }
        CircularByteBuffer circularByteBuffer = this.circularByteBuffer;
        if (circularByteBuffer != null) {
            circularByteBuffer.clear();
        }
        this.audioRecordProcessor = null;
    }

    public AudioRecordManager(MediaEngineFactory mediaEngineFactory, AudioCapturer audioCapturer, IVideoEffectProcessor iVideoEffectProcessor) {
        this.mediaEngineFactory = mediaEngineFactory;
        this.videoEffectProcessor = iVideoEffectProcessor;
        this.audioCapture = audioCapturer;
        VideoEffectUtilsWrapper.addMessageCenterListener(this);
        String str = TAG;
        AVLog.ioi(str, "new AudioRecordManager");
        SafeHandlerThread safeHandlerThreadLockThread = SafeHandlerThreadPoolExecutor.lockThread("LSAudioRecordThread");
        this.copyThread = safeHandlerThreadLockThread;
        ThreadMethodProxy.start(safeHandlerThreadLockThread);
        AVLog.ioi(str, "new copy thread");
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor.EffectMsgListener
    public void onMessageReceived(int i, int i2, int i3, String str) {
        if (i == 43) {
            AVLog.ioi(TAG, String.format("effect message receive[type:%d, arg1:%d, arg2:%d, arg3:%s]", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), str));
            setEffectId(i3);
            if (i2 == 0) {
                if (str != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        if (!jSONObject.isNull("max_recording_time")) {
                            this.maxDuration = (int) JSONObjectProtectorUtils.getDouble(jSONObject, "max_recording_time");
                            TimerTaskUtils.removeTask("effect audio record");
                            TimerTaskUtils.addTask(new Runnable() { // from class: X.0Obb
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.a.lambda$onMessageReceived$0();
                                }
                            }, this.maxDuration * 1000, "effect audio record");
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.audiorecord.aud", "omerec3", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                setEffectId(i3);
                startAudioRecord();
                return;
            }
            if (i2 == 1) {
                stopAudioRecord(i3);
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream.IAudioFrameAvailableListener
    public void onAudioFrameAvailable(Buffer buffer, int i, int i2, int i3, long j) {
        if ((buffer instanceof ByteBuffer) && buffer.isDirect()) {
            if (this.isRecord) {
                if (this.audioRecordProcessor == null) {
                    AudioRecordProcessor audioRecordProcessor = new AudioRecordProcessor();
                    this.audioRecordProcessor = audioRecordProcessor;
                    if (audioRecordProcessor.init(this.wavFilePath, i3, i2, this.maxDuration) < 0) {
                        IAudioRecordManager.RecordStateCallback recordStateCallback = this.cb;
                        if (recordStateCallback != null) {
                            recordStateCallback.onError(-1, "init fail");
                            AVLog.ioe(TAG, "init fail");
                        }
                        this.isRecord = false;
                        this.audioRecordProcessor = null;
                    } else {
                        this.wavFiles.put(Integer.valueOf(this.effectId), this.wavFilePath);
                    }
                }
                if (this.copyHandler == null) {
                    TransmitHandler transmitHandler = new TransmitHandler(this.copyThread.getLooper());
                    QmiHandler.setName2(transmitHandler, "AudioRecordManager_onAudioFrameAvailable_copyHandler");
                    this.copyHandler = transmitHandler;
                }
                if (this.circularByteBuffer == null) {
                    int i4 = i2 * i3 * 2;
                    this.circularByteBuffer = new CircularByteBuffer(i4);
                    String str = TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("circularByteBuffer size:");
                    sb.append(i4);
                    AVLog.ioi(str, StringBuilderCache.release(sb));
                }
                buffer.rewind();
                byte[] bArr = new byte[buffer.remaining()];
                ((ByteBuffer) buffer).get(bArr);
                if (this.circularByteBuffer.put(bArr) == 0) {
                    AVLog.ioi(TAG, "write full");
                }
                Handler handler = this.copyHandler;
                if (handler != null) {
                    handler.post(this.copyRunnable);
                }
                buffer.rewind();
                return;
            }
            return;
        }
        throw new AndroidRuntimeException("Audio buffer should be a direct byte buffer!");
    }
}
