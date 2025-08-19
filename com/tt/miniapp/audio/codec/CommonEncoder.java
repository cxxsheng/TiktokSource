package com.tt.miniapp.audio.codec;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.service.protocol.media.entity.AudioRecorderConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.AudioUtils;
import com.tt.miniapp.audio.RecordError;
import com.tt.miniapp.audio.RecordErrorType;
import com.tt.miniapp.audio.RecordFormat;
import com.tt.miniapp.audio.RecordState;
import com.tt.miniapp.audio.base.AudioData;
import com.tt.miniapp.audio.base.AudioDataContainer;
import com.tt.miniapp.audio.base.IEncoder;
import com.tt.miniapp.audio.base.IEncoderListener;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class CommonEncoder implements IEncoder {
    public final List<String> SUPPORT_FORMAT;
    public final String TAG;
    public final AudioRecorderConfig config;
    public final AudioDataContainer dataContainer;
    public volatile boolean isPaused;
    public final boolean isSupportFormat;
    public final IEncoderListener listener;
    public final int mBufferLength;
    public int mCurPosition;
    public final byte[] mFrameBuffer;
    public String pcmPath;
    public RandomAccessFile pcmRandomAccessFile;
    public long recordSize;
    public volatile RecordState state;
    public final String targetPath;
    public Runnable toPcmFileRunnable;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RecordState.values().length];
            try {
                iArr[RecordState.START.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.au.cod1.CommonEncoder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[RecordState.STOP.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.au.cod1.CommonEncoder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[RecordState.IDLE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.m.au.cod1.CommonEncoder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[RecordState.PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.tt.m.au.cod1.CommonEncoder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final AudioRecorderConfig getConfig() {
        return this.config;
    }

    private final void pcmFile2PCM() {
        try {
            File file = new File(this.targetPath);
            if (file.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
            new File(this.pcmPath).renameTo(file);
            onCompletion();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.au.cod1.com76", "pcfil4pcm", "java/lang/Exception", ProfileManager.VERSION);
            this.listener.onFail(new RecordError(-1, "file not exist", RecordErrorType.THROWOUT));
        }
    }

    private final void pcmFile2WavFile() {
        try {
            PcmToWav.makePCMFileToWAVFile(this.pcmPath, this.targetPath, true, this.config);
            onCompletion();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.au.cod1.com76", "pcfil4wav1fi", "java/lang/Exception", ProfileManager.VERSION);
            this.listener.onFail(new RecordError(-1, "file not exist", RecordErrorType.THROWOUT));
        }
    }

    public final void processPcmFile() throws IOException {
        this.state = RecordState.STOP;
        String format = this.config.getFormat();
        if (Intrinsics.areEqual(format, RecordFormat.WAV.getFormat())) {
            pcmFile2WavFile();
        } else if (Intrinsics.areEqual(format, RecordFormat.PCM.getFormat())) {
            pcmFile2PCM();
        } else {
            this.listener.onFail(new RecordError(-1, "format is error", RecordErrorType.LOG));
            release();
        }
    }

    @Override // com.tt.miniapp.audio.base.IEncoder
    public void release() throws IOException {
        this.recordSize = 0L;
        this.mCurPosition = 0;
        this.isPaused = true;
        try {
            RandomAccessFile randomAccessFile = this.pcmRandomAccessFile;
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.au.cod1.com76", "rel", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(this.TAG, e);
        }
        this.state = RecordState.IDLE;
    }

    @Override // com.tt.miniapp.audio.base.IEncoder
    public void stop() throws InterruptedException, IOException {
        if (!this.isSupportFormat) {
            this.listener.onFail(new RecordError(-1, "format is error", RecordErrorType.LOG));
            return;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[this.state.ordinal()];
        if (i != 1) {
            if (i != 4) {
                return;
            }
            processPcmFile();
            return;
        }
        this.dataContainer.setEndData();
    }

    private final void onCompletion() throws IOException {
        long jCalculatePCMDuration = AudioUtils.calculatePCMDuration(this.recordSize, this.config.getSampleRate(), this.config.getNumberOfChannels(), 16);
        File file = new File(this.targetPath);
        if (!file.exists()) {
            this.listener.onFail(new RecordError(-1, "file not exist", RecordErrorType.THROWOUT));
            return;
        }
        this.listener.onSuccess(this.targetPath, file.length(), jCalculatePCMDuration);
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.targetPath);
        sb.append(", fileSize:");
        sb.append(file.length());
        sb.append(" byte, duration:");
        sb.append(jCalculatePCMDuration);
        sb.append(" ms");
        BdpLogger.i(str, StringBuilderCache.release(sb));
        release();
    }

    @Override // com.tt.miniapp.audio.base.IEncoder
    public void pause() {
        if (!this.isSupportFormat) {
            this.listener.onFail(new RecordError(-1, "format is error", RecordErrorType.LOG));
            return;
        }
        if (this.state != RecordState.START) {
            IEncoderListener iEncoderListener = this.listener;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("can't pause when state is ");
            sb.append(this.state.name());
            iEncoderListener.onFail(new RecordError(-1, StringBuilderCache.release(sb), RecordErrorType.LOG));
            return;
        }
        this.isPaused = true;
        this.state = RecordState.PAUSE;
    }

    @Override // com.tt.miniapp.audio.base.IEncoder
    public void resume() {
        if (!this.isSupportFormat) {
            this.listener.onFail(new RecordError(-1, "format is error", RecordErrorType.LOG));
            return;
        }
        if (this.state != RecordState.PAUSE) {
            IEncoderListener iEncoderListener = this.listener;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("can't resume when state is ");
            sb.append(this.state.name());
            iEncoderListener.onFail(new RecordError(-1, StringBuilderCache.release(sb), RecordErrorType.LOG));
            return;
        }
        BdpPool.cancelRunnable(this.toPcmFileRunnable);
        this.isPaused = false;
        this.state = RecordState.START;
        BdpPool.execute(BdpTask.TaskType.IO, this.toPcmFileRunnable);
    }

    @Override // com.tt.miniapp.audio.base.IEncoder
    public void start() throws IOException {
        if (!this.isSupportFormat) {
            this.listener.onFail(new RecordError(-1, "format is error", RecordErrorType.LOG));
            return;
        }
        RecordState recordState = this.state;
        RecordState recordState2 = RecordState.START;
        if (recordState != recordState2 && this.state != RecordState.PAUSE) {
            try {
                File file = new File(this.targetPath);
                if (file.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
                File file2 = new File(this.pcmPath);
                if (file2.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                }
                file2.createNewFile();
                this.state = recordState2;
                this.isPaused = false;
                BdpPool.execute(BdpTask.TaskType.IO, this.toPcmFileRunnable);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.au.cod1.com76", "st", "java/lang/Exception", ProfileManager.VERSION);
                this.listener.onFail(new RecordError(-1, "file not exist", RecordErrorType.LOG));
                return;
            }
        }
        this.listener.onFail(new RecordError(-1, "already start", RecordErrorType.LOG));
    }

    public final void processFrameCallback(AudioData audioData) {
        if (!Intrinsics.areEqual(this.config.getFormat(), RecordFormat.PCM.getFormat())) {
            return;
        }
        if (audioData.isEnd()) {
            this.listener.onFrameRecorded(ArraysKt___ArraysJvmKt.copyOfRange(this.mFrameBuffer, 0, this.mCurPosition), true);
            return;
        }
        int readSize = audioData.getReadSize();
        while (readSize > 0) {
            if (this.mCurPosition + readSize <= this.mBufferLength) {
                System.arraycopy(audioData.getBuffer(), audioData.getReadSize() - readSize, this.mFrameBuffer, this.mCurPosition, readSize);
                int i = this.mCurPosition + readSize;
                this.mCurPosition = i;
                if (i == this.mBufferLength) {
                    this.mCurPosition = 0;
                    this.listener.onFrameRecorded(this.mFrameBuffer, false);
                    Arrays.fill(this.mFrameBuffer, (byte) 0);
                    return;
                }
                return;
            }
            byte[] buffer = audioData.getBuffer();
            int readSize2 = audioData.getReadSize() - readSize;
            byte[] bArr = this.mFrameBuffer;
            int i2 = this.mCurPosition;
            System.arraycopy(buffer, readSize2, bArr, i2, this.mBufferLength - i2);
            this.listener.onFrameRecorded(this.mFrameBuffer, false);
            Arrays.fill(this.mFrameBuffer, (byte) 0);
            readSize -= this.mBufferLength - this.mCurPosition;
            this.mCurPosition = 0;
        }
    }

    public CommonEncoder(AudioRecorderConfig config, AudioDataContainer dataContainer, String targetPath, IEncoderListener listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(dataContainer, "dataContainer");
        Intrinsics.checkNotNullParameter(targetPath, "targetPath");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.config = config;
        this.dataContainer = dataContainer;
        this.targetPath = targetPath;
        this.listener = listener;
        this.TAG = "Recorder_CommonEncoder";
        List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{RecordFormat.WAV.getFormat(), RecordFormat.PCM.getFormat()});
        this.SUPPORT_FORMAT = listListOf;
        this.isSupportFormat = listListOf.contains(config.getFormat());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(targetPath);
        sb.append(".temp");
        this.pcmPath = StringBuilderCache.release(sb);
        this.state = RecordState.IDLE;
        this.isPaused = true;
        int frameSize = config.getFrameSize() * 1024;
        this.mBufferLength = frameSize;
        this.mFrameBuffer = new byte[frameSize];
        this.toPcmFileRunnable = new Runnable() { // from class: com.tt.miniapp.audio.codec.CommonEncoder$toPcmFileRunnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws IOException {
                try {
                    File file = new File(this.this$0.pcmPath);
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                    this.this$0.pcmRandomAccessFile = new RandomAccessFile(file, "rw");
                    while (!this.this$0.isPaused) {
                        AudioData audioData = this.this$0.dataContainer.getAudioData();
                        if (audioData != null) {
                            if (!audioData.isEnd()) {
                                RandomAccessFile randomAccessFile = this.this$0.pcmRandomAccessFile;
                                if (randomAccessFile != null) {
                                    randomAccessFile.write(audioData.getBuffer(), 0, audioData.getReadSize());
                                }
                                this.this$0.recordSize += audioData.getReadSize();
                            }
                            if (this.this$0.getConfig().getFrameSize() > 0) {
                                this.this$0.processFrameCallback(audioData);
                            }
                            if (audioData.isEnd()) {
                                this.this$0.processPcmFile();
                                return;
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.au.cod1.CommonEncoder$toPcmFileRunnable$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e(this.this$0.TAG, e);
                    try {
                        RandomAccessFile randomAccessFile2 = this.this$0.pcmRandomAccessFile;
                        if (randomAccessFile2 != null) {
                            randomAccessFile2.close();
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.tt.m.au.cod1.CommonEncoder$toPcmFileRunnable$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e(this.this$0.TAG, e2);
                    }
                    this.this$0.listener.onFail(new RecordError(-1, "file not exist", RecordErrorType.THROWOUT));
                }
            }
        };
    }
}
