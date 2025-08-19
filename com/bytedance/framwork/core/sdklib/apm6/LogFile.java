package com.bytedance.framwork.core.sdklib.apm6;

import X.C444010HMm;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdklib.apm6.safety.Logger;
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
    public int totalBytes;
    public int totalCount;

    public List<LogItem> getLogList() {
        return this.logList;
    }

    public File getSource() {
        return this.source;
    }

    public int getTotalBytes() {
        return this.totalBytes;
    }

    public int getTotalCount() {
        return this.totalCount;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LogFile{totalCount=");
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
                Logger.e("APM-SDK", "fromMemory bytes is null");
                return logFileFromMemory;
            }
            Logger.e("APM-SDK", "fromFile bytes is null");
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.framwork.co.sdklib.apm6.LogFile", "fromFile", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.e("APM-SDK", "fromFile", th);
            return null;
        }
    }

    public static LogFile fromMemory(ByteBuffer byteBuffer) {
        try {
            if (byteBuffer.getInt() != 1095781686) {
                return null;
            }
            byteBuffer.getInt();
            int i = byteBuffer.getInt();
            int i2 = byteBuffer.getInt();
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            for (int i4 = 0; i4 < i; i4++) {
                int i5 = byteBuffer.getInt();
                i3 += i5;
                if (i3 > i2) {
                    Logger.e("APM-SDK", "construct LogFile failed.");
                    return null;
                }
                long j = byteBuffer.getLong();
                long j2 = byteBuffer.getLong();
                byte[] bArr = new byte[i5];
                byteBuffer.get(bArr);
                arrayList.add(new LogItem(bArr, j, j2));
            }
            return new LogFile(i, i2, arrayList);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.framwork.co.sdklib.apm6.LogFile", "fromMemory", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.e("APM-SDK", "construct LogFile failed.", th);
            return null;
        }
    }

    public LogFile(int i, int i2, List<LogItem> list) {
        this.totalCount = i;
        this.totalBytes = i2;
        this.logList = list;
    }
}
