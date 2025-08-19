package com.tt.miniapp.audio.module;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttm.player.IMediaDataSource;
import com.tt.miniapp.audio.audiocontext.AudioManager;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class StreamMediaDataSource implements IMediaDataSource {
    public final int audioId;
    public final double bitDepth;
    public final Lazy bufferQueue$delegate;
    public final double channels;
    public BufferToRead currentBuffer;
    public int currentHeadPos;
    public final byte[] header;
    public final Function6<Integer, Boolean, Integer, Integer, Integer, Integer, Unit> onDataAdd;
    public final Function0<Unit> onDataEmpty;
    public final double sampleRate;
    public int totalBufferLength;
    public final AtomicBoolean waitForData;
    public static final Companion Companion = new Companion();
    public static final Lazy<JSONObject> streamConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(261));
    public static final Lazy<Boolean> enableSizeLimit$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(260));
    public static final Lazy<Integer> addDataLimit$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(258));
    public static final Lazy<Integer> audioDataLimit$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(259));

    @Override // com.ss.ttm.player.IMediaDataSource, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // com.ss.ttm.player.IMediaDataSource
    public int getMDSVersion() {
        return 1;
    }

    @Override // com.ss.ttm.player.IMediaDataSource
    public long getSize() {
        return 0L;
    }

    @Override // com.ss.ttm.player.IMediaDataSource
    public long getSize(int i) {
        return 44L;
    }

    @Override // com.ss.ttm.player.IMediaDataSource
    public int readAt(long j, byte[] bArr, int i, int i2) {
        return -1;
    }

    public static final class BufferToRead {
        public final byte[] buffer;
        public int position;
        public int remaining;
        public final int size;

        public final byte[] getBuffer() {
            return this.buffer;
        }

        public final int getPosition() {
            return this.position;
        }

        public final int getRemaining() {
            return this.remaining;
        }

        public final int getSize() {
            return this.size;
        }

        public final void setPosition(int i) {
            this.position = i;
        }

        public final void setRemaining(int i) {
            this.remaining = i;
        }

        public BufferToRead(byte[] buffer, int i) {
            Intrinsics.checkNotNullParameter(buffer, "buffer");
            this.buffer = buffer;
            this.size = i;
            this.remaining = i;
        }
    }

    public final int getAudioId() {
        return this.audioId;
    }

    public final double getBitDepth() {
        return this.bitDepth;
    }

    public final double getChannels() {
        return this.channels;
    }

    public final double getSampleRate() {
        return this.sampleRate;
    }

    public static final class Companion {
        public final int getAddDataLimit() {
            return StreamMediaDataSource.addDataLimit$delegate.getValue().intValue();
        }

        public final int getAudioDataLimit() {
            return StreamMediaDataSource.audioDataLimit$delegate.getValue().intValue();
        }

        public final boolean getEnableSizeLimit() {
            return StreamMediaDataSource.enableSizeLimit$delegate.getValue().booleanValue();
        }

        public final JSONObject getStreamConfig() {
            return StreamMediaDataSource.streamConfig$delegate.getValue();
        }
    }

    private final StreamMediaDataSource$bufferQueue$2$1 getBufferQueue() {
        return (StreamMediaDataSource$bufferQueue$2$1) this.bufferQueue$delegate.getValue();
    }

    @Override // com.ss.ttm.player.IMediaDataSource
    public String getFilePath() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('/');
        sb.append(this.audioId);
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.ttm.player.IMediaDataSource
    public int close(int i) {
        getBufferQueue().clear();
        BdpLogger.i("StreamMediaDataSource", "close");
        return 0;
    }

    @Override // com.ss.ttm.player.IMediaDataSource
    public int open(String str) {
        writeWaveFileHeader(0L, (int) this.sampleRate, (int) this.channels, (int) this.bitDepth);
        return this.audioId;
    }

    public final void addAudioData(byte[] data, AudioManager.TaskListener taskListener, Function4<? super Integer, ? super String, ? super Integer, ? super String, Unit> onError) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(taskListener, "taskListener");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Function6<Integer, Boolean, Integer, Integer, Integer, Integer, Unit> function6 = this.onDataAdd;
        Integer numValueOf = Integer.valueOf(this.audioId);
        Companion companion = Companion;
        function6.invoke(numValueOf, Boolean.valueOf(companion.getEnableSizeLimit()), Integer.valueOf(data.length), Integer.valueOf(this.totalBufferLength + data.length), Integer.valueOf(companion.getAddDataLimit()), Integer.valueOf(companion.getAudioDataLimit()));
        if (companion.getEnableSizeLimit()) {
            if (data.length > companion.getAddDataLimit()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("audio data size limit exceeded ");
                sb.append(companion.getAddDataLimit());
                onError.invoke(21102, StringBuilderCache.release(sb), 3, "D");
                taskListener.onFail(1007, String.valueOf(companion.getAddDataLimit()), null);
                return;
            }
            if (data.length + this.totalBufferLength > companion.getAudioDataLimit()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("total audio data buffer limit exceeded ");
                sb2.append(companion.getAudioDataLimit());
                onError.invoke(21103, StringBuilderCache.release(sb2), 4, "D");
                taskListener.onFail(1008, String.valueOf(companion.getAudioDataLimit()), null);
                return;
            }
        }
        this.totalBufferLength += data.length;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(data.length);
        byteBufferAllocate.put(data);
        byteBufferAllocate.position(0);
        try {
            getBufferQueue().put(new BufferToRead(data, data.length));
            taskListener.onSuccess();
            if (this.waitForData.get()) {
                this.waitForData.set(false);
            }
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.au.mod.str33", "aaud", "java/lang/InterruptedException", ProfileManager.VERSION);
            onError.invoke(10401, "internal error: add audio data fail", 91, "F");
            taskListener.onFail(1002, "add audio fail", e);
            BdpLogger.e("StreamMediaDataSource", e);
        }
    }

    private final void writeWaveFileHeader(long j, int i, int i2, int i3) {
        byte[] bArr = this.header;
        if (bArr.length < 44) {
            return;
        }
        long j2 = 36 + j;
        bArr[0] = 82;
        bArr[1] = 73;
        bArr[2] = 70;
        bArr[3] = 70;
        bArr[4] = (byte) (j2 & 255);
        bArr[5] = (byte) ((j2 >> 8) & 255);
        bArr[6] = (byte) ((j2 >> 16) & 255);
        bArr[7] = (byte) ((j2 >> 24) & 255);
        bArr[8] = 87;
        bArr[9] = 65;
        bArr[10] = 86;
        bArr[11] = 69;
        bArr[12] = 102;
        bArr[13] = 109;
        bArr[14] = 116;
        bArr[15] = 32;
        bArr[16] = 16;
        bArr[17] = 0;
        bArr[18] = 0;
        bArr[19] = 0;
        bArr[20] = 1;
        bArr[21] = 0;
        bArr[22] = (byte) i2;
        bArr[23] = 0;
        bArr[24] = (byte) (i & 255);
        bArr[25] = (byte) ((i >> 8) & 255);
        bArr[26] = (byte) ((i >> 16) & 255);
        bArr[27] = (byte) ((i >> 24) & 255);
        long j3 = i * i2 * i3;
        bArr[28] = (byte) (j3 & 255);
        bArr[29] = (byte) ((j3 >> 8) & 255);
        bArr[30] = (byte) ((j3 >> 16) & 255);
        bArr[31] = (byte) ((j3 >> 24) & 255);
        bArr[32] = (byte) ((i2 * 16) / 8);
        bArr[33] = 0;
        bArr[34] = (byte) i3;
        bArr[35] = 0;
        bArr[36] = 100;
        bArr[37] = 97;
        bArr[38] = 116;
        bArr[39] = 97;
        bArr[40] = (byte) (j & 255);
        bArr[41] = (byte) ((j >> 8) & 255);
        bArr[42] = (byte) ((j >> 16) & 255);
        bArr[43] = (byte) ((j >> 24) & 255);
    }

    @Override // com.ss.ttm.player.IMediaDataSource
    public int readAt(int i, long j, ByteBuffer buffer, int i2, int i3) {
        int iCoerceAtMost;
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        if (i3 == 0) {
            if (DebugUtil.DEBUG) {
                BdpLogger.d("StreamMediaDataSource", "readAt, size = 0");
            }
            return 0;
        }
        int i4 = this.currentHeadPos;
        if (i4 < 44) {
            iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(44 - i4, i3);
            for (int i5 = 0; i5 < iCoerceAtMost; i5++) {
                buffer.put(i2 + i5, this.header[this.currentHeadPos + i5]);
            }
            this.currentHeadPos += iCoerceAtMost;
        } else {
            BufferToRead bufferToReadPoll = this.currentBuffer;
            if (bufferToReadPoll == null) {
                bufferToReadPoll = getBufferQueue().poll();
            }
            this.currentBuffer = bufferToReadPoll;
            if (bufferToReadPoll == null) {
                if (!this.waitForData.get()) {
                    this.onDataEmpty.invoke();
                    this.waitForData.set(true);
                }
                iCoerceAtMost = 0;
            } else {
                iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(bufferToReadPoll.getRemaining(), i3);
                buffer.put(bufferToReadPoll.getBuffer(), bufferToReadPoll.getPosition(), iCoerceAtMost);
                bufferToReadPoll.setPosition(bufferToReadPoll.getPosition() + iCoerceAtMost);
                bufferToReadPoll.setRemaining(bufferToReadPoll.getRemaining() - iCoerceAtMost);
                if (bufferToReadPoll.getRemaining() == 0) {
                    this.currentBuffer = getBufferQueue().poll();
                }
            }
        }
        if (DebugUtil.DEBUG) {
            BdpLogger.d("StreamMediaDataSource", "readAt, size = " + iCoerceAtMost);
        }
        return iCoerceAtMost;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StreamMediaDataSource(int i, double d, double d2, double d3, Function0<Unit> onDataEmpty, Function6<? super Integer, ? super Boolean, ? super Integer, ? super Integer, ? super Integer, ? super Integer, Unit> onDataAdd) {
        Intrinsics.checkNotNullParameter(onDataEmpty, "onDataEmpty");
        Intrinsics.checkNotNullParameter(onDataAdd, "onDataAdd");
        this.audioId = i;
        this.sampleRate = d;
        this.channels = d2;
        this.bitDepth = d3;
        this.onDataEmpty = onDataEmpty;
        this.onDataAdd = onDataAdd;
        this.bufferQueue$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 401));
        this.waitForData = new AtomicBoolean(false);
        this.header = new byte[44];
    }
}
