package com.bytedance.apm6.consumer.slardar.persistent;

import X.C1283930jPI;
import X.C1284320jPv;
import X.C1284350jPy;
import X.C444010HMm;
import X.InterfaceC1283950jPK;
import com.GlobalProxyLancet;
import com.bytedance.apm.doctor.DoctorManager;
import com.bytedance.apm6.consumer.slardar.Constants;
import com.bytedance.apm6.consumer.slardar.DiskEnvironmentHelper;
import com.bytedance.apm6.consumer.slardar.LogReporter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileFilter;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class PersistentBuffer {
    public ByteBuffer byteBuffer;
    public final File flushDir;
    public final long headerId;
    public FileLock lock;

    private InterfaceC1283950jPK createLargeEvent() {
        return new InterfaceC1283950jPK() { // from class: com.bytedance.apm6.consumer.slardar.persistent.PersistentBuffer.2
            @Override // X.InterfaceC1283950jPK
            public String getLogType() {
                return "service_monitor";
            }

            @Override // X.InterfaceC1283950jPK
            public boolean isValid() {
                return true;
            }

            @Override // X.InterfaceC1283950jPK
            public JSONObject toJsonObject() throws JSONException {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("log_type", "service_monitor");
                    jSONObject.put("service", "apm_error");
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("type", "large_data");
                    jSONObject.put("category", jSONObject2);
                    return jSONObject;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.apm6.con37.slardar.persistent.PersistentBuffer$2", "tjob", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            }
        };
    }

    private long getHeaderId() {
        return this.byteBuffer.getLong(2);
    }

    private short getMagicNumber() {
        return this.byteBuffer.getShort(0);
    }

    private int getTotalBytes() {
        return this.byteBuffer.getInt(14);
    }

    private int getTotalCount() {
        return this.byteBuffer.getInt(10);
    }

    private void reset() {
        this.byteBuffer.clear();
        this.byteBuffer.putShort((short) 2082);
        this.byteBuffer.putLong(this.headerId);
        this.byteBuffer.putInt(0);
        this.byteBuffer.putInt(0);
    }

    private void flushToMemory() {
        this.byteBuffer.position(getTotalBytes() + 18);
        this.byteBuffer.flip();
        LogFile logFileFromMemory = LogFile.fromMemory(this.byteBuffer);
        if (C1284350jPy.LIZ()) {
            String str = Constants.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("flush to memory success. logFile=");
            sb.append(logFileFromMemory);
            C1284320jPv.LIZ(str, StringBuilderCache.release(sb));
        }
        LogReporter.getInstance().saveLogFileInMemory(logFileFromMemory);
    }

    public synchronized String[] list() {
        File[] fileArrListFiles = DiskEnvironmentHelper.getFlushDirectory().listFiles(new FileFilter() { // from class: com.bytedance.apm6.consumer.slardar.persistent.PersistentBuffer.1
            @Override // java.io.FileFilter
            public boolean accept(File file) {
                String name = file.getName();
                if (name.endsWith(".log")) {
                    return true;
                }
                if (name.endsWith(".txt")) {
                    return false;
                }
                C444010HMm.LIZ(file);
                return false;
            }
        });
        if (fileArrListFiles == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            arrayList.add(file.getName());
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x017d A[Catch: all -> 0x01b8, TryCatch #3 {, blocks: (B:4:0x0003, B:8:0x001b, B:10:0x0021, B:11:0x0046, B:36:0x0178, B:38:0x017d, B:39:0x0180, B:41:0x0189, B:45:0x01a2, B:46:0x01a5, B:47:0x01a6, B:49:0x01ac, B:50:0x01b3, B:32:0x0145, B:35:0x016d, B:33:0x0150, B:12:0x004c, B:21:0x009b, B:23:0x00b9, B:24:0x00d2, B:28:0x0124, B:30:0x012a, B:27:0x010b, B:20:0x0089, B:13:0x006b, B:15:0x0073, B:17:0x007f, B:18:0x0082), top: B:63:0x0003, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0189 A[Catch: all -> 0x01b8, TRY_LEAVE, TryCatch #3 {, blocks: (B:4:0x0003, B:8:0x001b, B:10:0x0021, B:11:0x0046, B:36:0x0178, B:38:0x017d, B:39:0x0180, B:41:0x0189, B:45:0x01a2, B:46:0x01a5, B:47:0x01a6, B:49:0x01ac, B:50:0x01b3, B:32:0x0145, B:35:0x016d, B:33:0x0150, B:12:0x004c, B:21:0x009b, B:23:0x00b9, B:24:0x00d2, B:28:0x0124, B:30:0x012a, B:27:0x010b, B:20:0x0089, B:13:0x006b, B:15:0x0073, B:17:0x007f, B:18:0x0082), top: B:63:0x0003, inners: #0, #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void flush() {
        /*
            Method dump skipped, instructions count: 443
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.apm6.consumer.slardar.persistent.PersistentBuffer.flush():void");
    }

    private void setTotalBytes(int i) {
        this.byteBuffer.putInt(14, i);
    }

    private void setTotalCount(int i) {
        this.byteBuffer.putInt(10, i);
    }

    public synchronized void push(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        if (C1284350jPy.LIZ()) {
            try {
                DoctorManager.getInstance().onDataEvent("DATA_SAVE_TO_DB", new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.doctor.DoctorDataUtil", "saveToFileEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes();
        int length = bytes.length + 4;
        if (length > 262144) {
            C1283930jPI.LIZ(createLargeEvent());
            return;
        }
        if (length > this.byteBuffer.remaining()) {
            flush();
        }
        this.byteBuffer.putInt(bytes.length);
        this.byteBuffer.put(bytes);
        setTotalCount(getTotalCount() + 1);
        setTotalBytes(getTotalBytes() + length);
        if (C1284350jPy.LIZ()) {
            C1284320jPv.LIZ(Constants.TAG, String.format("push success: totalCount=%s, totalBytes=%s, logItem=%s", Integer.valueOf(getTotalCount()), Integer.valueOf(getTotalBytes()), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
        }
        if (this.byteBuffer.position() >= 262134 || getTotalCount() >= 256) {
            flush();
        }
    }

    public PersistentBuffer(long j, File file, File file2) {
        this.flushDir = file2;
        this.headerId = j;
        try {
            FileChannel channel = new RandomAccessFile(file, "rw").getChannel();
            this.lock = channel.tryLock();
            this.byteBuffer = channel.map(FileChannel.MapMode.READ_WRITE, 0L, 262162L);
            flush();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm6.con37.slardar.persistent.PersistentBuffer", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            C1284320jPv.LIZJ(Constants.TAG, "create MappedByteBuffer failed. will fallback into HeapByteBuffer", th);
        }
        if (this.byteBuffer == null) {
            this.byteBuffer = ByteBuffer.allocate(262162);
        }
        reset();
    }
}
