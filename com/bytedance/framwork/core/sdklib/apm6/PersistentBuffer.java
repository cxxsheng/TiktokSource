package com.bytedance.framwork.core.sdklib.apm6;

import X.C444010HMm;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdklib.apm6.safety.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class PersistentBuffer {
    public static final int VERSION = 1;
    public ByteBuffer byteBuffer;
    public final File flushDir;

    private int getMagicNumber() {
        return this.byteBuffer.getInt(0);
    }

    private int getVersion() {
        return this.byteBuffer.getInt(4);
    }

    private int getTotalBytes() {
        return this.byteBuffer.getInt(12);
    }

    private int getTotalCount() {
        return this.byteBuffer.getInt(8);
    }

    private void reset() {
        this.byteBuffer.clear();
        this.byteBuffer.putInt(1095781686);
        this.byteBuffer.putInt(1);
        this.byteBuffer.putInt(0);
        this.byteBuffer.putInt(0);
    }

    private void flushToMemory() {
        this.byteBuffer.position(getTotalBytes() + 16);
        this.byteBuffer.flip();
        LogFile logFileFromMemory = LogFile.fromMemory(this.byteBuffer);
        if (SDKContext.isDebugMode()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("flush to memory success. logFile=");
            sb.append(logFileFromMemory);
            Logger.d("APM-SDK", StringBuilderCache.release(sb));
        }
        LogReporter.getInstance().saveLogFileInMemory(logFileFromMemory);
    }

    public synchronized List<File> listReportFiles() {
        File file = this.flushDir;
        if (file == null) {
            return null;
        }
        File[] fileArrListFiles = file.listFiles(new FileFilter() { // from class: com.bytedance.framwork.core.sdklib.apm6.PersistentBuffer.1
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                String name = file2.getName();
                if (PersistentBuffer.this.isCanDelete(file2)) {
                    C444010HMm.LIZ(file2);
                    return false;
                }
                if (name.endsWith(".log")) {
                    return true;
                }
                name.endsWith(".tmp");
                return false;
            }
        });
        if (fileArrListFiles == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (File file2 : fileArrListFiles) {
            arrayList.add(file2.getName());
        }
        Collections.sort(arrayList, new Comparator<String>() { // from class: com.bytedance.framwork.core.sdklib.apm6.PersistentBuffer.2
            @Override // java.util.Comparator
            public int compare(String str, String str2) {
                return String.CASE_INSENSITIVE_ORDER.compare(str, str2);
            }
        });
        if (SDKContext.isDebugMode()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportFile: parsing ");
            sb.append(arrayList.size());
            sb.append(" files. fileNameList");
            sb.append(arrayList);
            Logger.d("APM-SDK", StringBuilderCache.release(sb));
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList2.add(new File(this.flushDir, (String) arrayList.get(i)));
        }
        return arrayList2;
    }

    public synchronized void flush() {
        int magicNumber = getMagicNumber();
        int version = getVersion();
        int totalCount = getTotalCount();
        int totalBytes = getTotalBytes();
        if (magicNumber == 1095781686 && totalBytes > 0 && totalCount > 0) {
            if (SDKContext.isDebugMode()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("flushing: magicNumber=");
                sb.append(magicNumber);
                sb.append(" version=");
                sb.append(version);
                sb.append(" totalCount=");
                sb.append(totalCount);
                sb.append(" totalBytes=");
                sb.append(totalBytes);
                Logger.d("APM-SDK", StringBuilderCache.release(sb));
            }
            long jNanoTime = System.nanoTime();
            boolean z = false;
            FileChannel fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = null;
            try {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(System.currentTimeMillis());
                sb2.append("_");
                sb2.append(UUID.randomUUID().toString());
                String strRelease = StringBuilderCache.release(sb2);
                try {
                    if (!this.flushDir.exists()) {
                        File parentFile = this.flushDir.getParentFile();
                        if (!parentFile.exists()) {
                            parentFile.mkdirs();
                        }
                        this.flushDir.mkdirs();
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.framwork.co.sdklib.apm6.PersistentBuffer", "flu", "java/lang/Throwable", ProfileManager.VERSION);
                    Logger.e("APM-SDK", "flushDir create error.", th);
                }
                File file = new File(this.flushDir, strRelease + ".tmp");
                if (file.exists()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("file is exist:");
                    sb3.append(file.getName());
                    Logger.e("APM-SDK", StringBuilderCache.release(sb3));
                }
                fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(new FileOutputStream(file, false));
                this.byteBuffer.position(totalBytes + 16);
                this.byteBuffer.flip();
                fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.write(this.byteBuffer);
                File file2 = this.flushDir;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(strRelease);
                sb4.append(".log");
                File file3 = new File(file2, StringBuilderCache.release(sb4));
                if (file.renameTo(file3)) {
                    z = true;
                } else {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("rename error");
                    sb5.append(file.getAbsolutePath());
                    Logger.e("APM-SDK", StringBuilderCache.release(sb5));
                }
                if (SDKContext.isDebugMode()) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("flush to file success. flushFile=");
                    sb6.append(file3.getAbsolutePath());
                    Logger.d("APM-SDK", StringBuilderCache.release(sb6));
                }
            } finally {
                try {
                } finally {
                }
            }
            if (!z) {
                flushToMemory();
            }
            reset();
            if (SDKContext.isDebugMode()) {
                Logger.d("APM-SDK", "flush cost=" + (System.nanoTime() - jNanoTime));
            }
            return;
        }
        if (SDKContext.isDebugMode()) {
            Logger.d("APM-SDK", "flushing: Skipped. no data to flush. reset buffer now.");
        }
        reset();
    }

    private void setTotalBytes(int i) {
        this.byteBuffer.putInt(12, i);
    }

    private void setTotalCount(int i) {
        this.byteBuffer.putInt(8, i);
    }

    public boolean isCanDelete(File file) {
        String name = file.getName();
        boolean z = false;
        try {
            int iIndexOf = name.indexOf("_");
            if (iIndexOf != -1 && System.currentTimeMillis() - Long.parseLong(name.substring(0, iIndexOf)) >= 604800000) {
                z = true;
            }
            if (SDKContext.isDebugMode()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fileName:");
                sb.append(name);
                sb.append(" ");
                sb.append(z);
                Logger.d("APM-SDK", StringBuilderCache.release(sb));
                return z;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.framwork.co.sdklib.apm6.PersistentBuffer", "isCanDelete", "java/lang/Exception", ProfileManager.VERSION);
        }
        return z;
    }

    public PersistentBuffer(File file, File file2) {
        this.flushDir = file2;
        try {
            this.byteBuffer = new RandomAccessFile(file, "rw").getChannel().map(FileChannel.MapMode.READ_WRITE, 0L, 262160L);
            flush();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.framwork.co.sdklib.apm6.PersistentBuffer", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.e("APM-SDK", "create MappedByteBuffer failed. will fallback into HeapByteBuffer", th);
        }
        if (this.byteBuffer == null) {
            this.byteBuffer = ByteBuffer.allocate(262160);
        }
        reset();
    }

    public synchronized void push(long j, long j2, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes();
        int length = bytes.length + 4 + 16;
        if (length > 262144) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LogItem ");
            sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            sb.append(" is too large. please check it.");
            Logger.w("APM-SDK", StringBuilderCache.release(sb));
            if (!SDKContext.isDebugMode()) {
                return;
            } else {
                throw new RuntimeException("LogItem is too large. please check it.");
            }
        }
        if (length > this.byteBuffer.remaining()) {
            flush();
        }
        this.byteBuffer.putInt(bytes.length);
        this.byteBuffer.putLong(j);
        this.byteBuffer.putLong(j2);
        this.byteBuffer.put(bytes);
        setTotalCount(getTotalCount() + 1);
        setTotalBytes(getTotalBytes() + length);
        if (SDKContext.isDebugMode()) {
            Logger.d("APM-SDK", String.format("push success: totalCount=%s, totalBytes=%s, logItem=%s,", Integer.valueOf(getTotalCount()), Integer.valueOf(getTotalBytes()), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
        }
        if (this.byteBuffer.position() >= 131072 || getTotalCount() >= 100) {
            flush();
        }
    }
}
