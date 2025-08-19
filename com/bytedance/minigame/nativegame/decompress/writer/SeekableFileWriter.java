package com.bytedance.minigame.nativegame.decompress.writer;

import X.C491680J9v;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.nativegame.decompress.DecompressHandler;
import com.bytedance.minigame.nativegame.decompress.OnFlushCompleteListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;

/* loaded from: classes4.dex */
public class SeekableFileWriter implements Closeable {
    public final File mData;
    public FileChannel mFileChannel;
    public MappedByteBuffer mMappedByteBuffer;
    public OnFlushCompleteListener mOnFlushCompleteListener;
    public RandomAccessFile mRandomAccessFile;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.mFileChannel.close();
        this.mRandomAccessFile.close();
        DecompressHandler.flush(this.mMappedByteBuffer, this.mData.getAbsolutePath(), this.mOnFlushCompleteListener);
    }

    public void setOnFlushCompleteListener(OnFlushCompleteListener onFlushCompleteListener) {
        this.mOnFlushCompleteListener = onFlushCompleteListener;
    }

    public void write(byte[] bArr, int i, int i2) {
        this.mMappedByteBuffer.put(bArr, i, i2);
    }

    private void init(long j, long j2, long j3) throws IOException {
        try {
            C491680J9v.LIZJ(this.mData);
            RandomAccessFile randomAccessFile = new RandomAccessFile(this.mData, "rw");
            this.mRandomAccessFile = randomAccessFile;
            if (randomAccessFile.length() != j2) {
                this.mRandomAccessFile.setLength(j2);
            }
            FileChannel channel = this.mRandomAccessFile.getChannel();
            this.mFileChannel = channel;
            this.mMappedByteBuffer = channel.map(FileChannel.MapMode.READ_WRITE, j, j3);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.nat.dec2.wri.see1", "in", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            RandomAccessFile randomAccessFile2 = this.mRandomAccessFile;
            if (randomAccessFile2 != null) {
                try {
                    randomAccessFile2.close();
                } catch (IOException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.mi.nat.dec2.wri.see1", "in", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }
        }
    }

    public SeekableFileWriter(File file, long j, long j2, long j3) throws IOException {
        this.mData = file;
        init(j, j2, j3);
    }
}
