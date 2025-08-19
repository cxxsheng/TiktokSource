package com.bytedance.apm6.consumer.slardar.persistent;

import X.C1284320jPv;
import X.C444010HMm;
import com.bytedance.apm6.consumer.slardar.Constants;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes21.dex */
public class LogFile {
    public List<LogItem> logList;
    public File source;
    public long startID;
    public int totalBytes;
    public int totalCount;

    public List<LogItem> getLogList() {
        return this.logList;
    }

    public File getSource() {
        return this.source;
    }

    public long getStartID() {
        return this.startID;
    }

    public int getTotalBytes() {
        return this.totalBytes;
    }

    public int getTotalCount() {
        return this.totalCount;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LogFile{startID=");
        sb.append(this.startID);
        sb.append(", totalCount=");
        sb.append(this.totalCount);
        sb.append(", totalBytes=");
        sb.append(this.totalBytes);
        sb.append(", source=");
        sb.append(this.source);
        sb.append(", logList=");
        sb.append(this.logList);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static LogFile fromFile(File file) {
        try {
            byte[] bArrLIZJ = C444010HMm.LIZJ(file);
            if (bArrLIZJ != null) {
                LogFile logFileFromMemory = fromMemory(ByteBuffer.wrap(bArrLIZJ));
                if (logFileFromMemory != null) {
                    logFileFromMemory.source = file;
                    return logFileFromMemory;
                }
                C1284320jPv.LIZIZ(Constants.TAG, "fromMemory bytes is null");
                return logFileFromMemory;
            }
            C1284320jPv.LIZIZ(Constants.TAG, "fromFile bytes is null");
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm6.con37.slardar.persistent.LogFile", "fromFile", "java/lang/Throwable", ProfileManager.VERSION);
            C1284320jPv.LIZJ(Constants.TAG, "fromFile", th);
            return null;
        }
    }

    public static LogFile fromMemory(ByteBuffer byteBuffer) {
        try {
            if (byteBuffer.getShort() != 2082) {
                return null;
            }
            long j = byteBuffer.getLong();
            int i = byteBuffer.getInt();
            int i2 = byteBuffer.getInt();
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            for (int i4 = 0; i4 < i; i4++) {
                int i5 = byteBuffer.getInt();
                i3 += i5;
                if (i3 > i2) {
                    return null;
                }
                byte[] bArr = new byte[i5];
                byteBuffer.get(bArr);
                arrayList.add(new LogItem(bArr));
            }
            return new LogFile(j, i, i2, arrayList);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm6.con37.slardar.persistent.LogFile", "fromMemory", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public LogFile(long j, int i, int i2, List<LogItem> list) {
        this.startID = j;
        this.totalCount = i;
        this.totalBytes = i2;
        this.logList = list;
    }
}
