package com.bytedance.minigame.nativegame.decompress.decoder;

import O.O;
import X.C491680J9v;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.nativegame.decompress.NotReachHereException;
import com.bytedance.minigame.nativegame.decompress.writer.MultiFileSplitWriter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Callable;

/* loaded from: classes4.dex */
public class MultiDecodeFilesTask implements Callable<DecodeResult> {
    public final String compressedName;
    public final IDecoder decoder;
    public int retryCount;
    public final String savedDir;
    public final MultiFileSplitWriter writer;

    public static class DecodeResult {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public DecodeResult call() throws Exception {
        decode();
        return new DecodeResult();
    }

    private void decode() throws Exception {
        try {
            decodeInternal();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.nat.dec2.dec.mul89", "dec", "java/lang/Throwable", ProfileManager.VERSION);
            if (this.retryCount < 2) {
                this.retryCount++;
                decode();
                return;
            }
            throw new Exception(O.C("decode", this.compressedName, " fail after retry!"), th);
        }
    }

    private void decodeInternal() throws IOException {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            InputStream streamFromCompressedFile = getStreamFromCompressedFile(this.compressedName);
            MultiFileSplitWriter multiFileSplitWriter = this.writer;
            if (multiFileSplitWriter != null && streamFromCompressedFile != null) {
                int beginPoint = multiFileSplitWriter.getBeginPoint();
                streamFromCompressedFile.skip(beginPoint);
                byte[] bArr = new byte[32768];
                while (true) {
                    int i = streamFromCompressedFile.read(bArr);
                    if (i != -1) {
                        this.writer.write(bArr, 0, i, beginPoint);
                        beginPoint += i;
                    } else {
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Decode ");
                        sb.append(this.compressedName);
                        sb.append(" duration ");
                        sb.append(jCurrentTimeMillis2);
                        BdpLogger.d("MultiDecodeFilesTask", StringBuilderCache.release(sb));
                        C491680J9v.LIZ(streamFromCompressedFile);
                        return;
                    }
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("writer and dataStream must be not null, writer:");
                sb2.append(this.writer);
                sb2.append(", dataStream:");
                sb2.append(streamFromCompressedFile);
                throw new NotReachHereException(StringBuilderCache.release(sb2));
            }
        } catch (Throwable th) {
            C491680J9v.LIZ(null);
            throw th;
        }
    }

    private InputStream getStreamFromCompressedFile(String str) {
        return this.decoder.getCompressedStream(new FileInputStream(new File(this.savedDir, str)));
    }

    public MultiDecodeFilesTask(String str, String str2, IDecoder iDecoder, MultiFileSplitWriter multiFileSplitWriter) {
        this.compressedName = str;
        this.savedDir = str2;
        this.decoder = iDecoder;
        this.writer = multiFileSplitWriter;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("decode task file: ");
        sb.append(str2);
        BdpLogger.i("MultiDecodeFilesTask", StringBuilderCache.release(sb));
    }
}
