package com.bytedance.apm6.consumer.slardar;

import X.C1284320jPv;
import com.bytedance.apm6.foundation.context.ApmContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;

/* loaded from: classes21.dex */
public class SeqNumGenerator {
    public MappedByteBuffer byteBuffer;
    public long seqNum;

    public static class InnerHolder {
        public static final SeqNumGenerator instance = new SeqNumGenerator();
    }

    public static SeqNumGenerator getInstance() {
        return InnerHolder.instance;
    }

    public long next() {
        if (this.byteBuffer == null) {
            try {
                String currentProcessName = ApmContext.getCurrentProcessName();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(currentProcessName.replace(".", "_").replace(com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR, com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER));
                sb.append("_seq_num.txt");
                File file = new File(DiskEnvironmentHelper.getWorkingDirectory(), StringBuilderCache.release(sb));
                boolean zExists = file.exists();
                if (!zExists) {
                    file.createNewFile();
                }
                MappedByteBuffer map = new RandomAccessFile(file, "rw").getChannel().map(FileChannel.MapMode.READ_WRITE, 0L, 8L);
                this.byteBuffer = map;
                if (!zExists) {
                    map.putLong(0, 0L);
                    return 0L;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.apm6.con37.slardar.SeqNumGenerator", "nex", "java/lang/Throwable", ProfileManager.VERSION);
                C1284320jPv.LIZJ(Constants.TAG, "prepare seq_number fail.", th);
            }
        }
        MappedByteBuffer mappedByteBuffer = this.byteBuffer;
        if (mappedByteBuffer != null) {
            long j = mappedByteBuffer.getLong(0) + 1;
            this.seqNum = j;
            this.byteBuffer.putLong(0, j);
            return this.seqNum;
        }
        long j2 = this.seqNum;
        this.seqNum = 1 + j2;
        return j2;
    }
}
