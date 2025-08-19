package com.bytedance.sysoptimizer.javahook;

import android.os.Process;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.crash.Npth;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sysoptimizer.javahook.AHook;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes21.dex */
public class ProxyMessageQueue {
    public static int MAX_COUNT = 8;
    public static final ArrayDeque<Record> records = new ArrayDeque<>(MAX_COUNT);
    public static final AtomicBoolean sRegisterCrashCallback = new AtomicBoolean(false);

    private Record addLast() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Throwable th = new Throwable();
        Record record = new Record();
        record.timestamp = jCurrentTimeMillis;
        record.thread = ThreadMethodProxy.currentThread();
        record.tid = Process.myTid();
        record.f8118t = th;
        ArrayDeque<Record> arrayDeque = records;
        synchronized (arrayDeque) {
            if (arrayDeque.size() >= MAX_COUNT) {
                arrayDeque.pollFirst();
            }
            arrayDeque.addLast(record);
        }
        return record;
    }

    public static void registerCrashCallback() {
        if (!sRegisterCrashCallback.getAndSet(true)) {
            Npth.registerCrashCallback(new ICrashCallback() { // from class: com.bytedance.sysoptimizer.javahook.ProxyMessageQueue.1
                @Override // com.bytedance.crash.ICrashCallback
                public void onCrash(CrashType crashType, String str, Thread thread) {
                    AHook.ICallback callback = AHook.getCallback();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onCrash() called with: type = [");
                    sb.append(crashType);
                    sb.append("], crash = [");
                    sb.append(str);
                    sb.append("], thread = [");
                    sb.append(thread);
                    sb.append("]");
                    callback.d("ProxyMessageQueue", StringBuilderCache.release(sb));
                    if (str != null && str.contains("The specified message queue synchronization  barrier token has not been posted or has already been removed.")) {
                        Npth.addAttachLongUserData(new AttachUserData() { // from class: com.bytedance.sysoptimizer.javahook.ProxyMessageQueue.1.1
                            @Override // com.bytedance.crash.AttachUserData
                            public Map<? extends String, ? extends String> getUserData(CrashType crashType2) {
                                HashMap map = new HashMap();
                                StringWriter stringWriter = new StringWriter();
                                PrintWriter printWriter = new PrintWriter((Writer) stringWriter, true);
                                ProxyMessageQueue.dump(printWriter);
                                printWriter.flush();
                                printWriter.close();
                                String string = stringWriter.toString();
                                AHook.getCallback().e("ProxyMessageQueue", string);
                                map.put("removeSyncBarrier_Data", string);
                                return map;
                            }
                        }, CrashType.JAVA);
                    }
                }
            }, CrashType.JAVA);
            HashMap map = new HashMap();
            map.put("removeSyncBarrier", ProfileManager.VERSION);
            Npth.addTags(map);
            AHook.getCallback().d("ProxyMessageQueue", "registerCrashCallback() called");
        }
    }

    public int postSyncBarrier() throws Throwable {
        int iIntValue = 0;
        Object objCallOrigin = AHook.callOrigin("android.os.MessageQueue.postSyncBarrier()I", this, new Object[0]);
        if (objCallOrigin != null) {
            iIntValue = ((Integer) objCallOrigin).intValue();
        }
        AHook.ICallback callback = AHook.getCallback();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("postSyncBarrier ret=[");
        sb.append(iIntValue);
        sb.append("]");
        callback.d("ProxyMessageQueue", StringBuilderCache.release(sb));
        return iIntValue;
    }

    public static class Record {
        public String others;

        /* renamed from: t, reason: collision with root package name */
        public Throwable f8118t;
        public Thread thread;
        public int tid;
        public long timestamp;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Record{time=");
            sb.append(format(this.timestamp));
            sb.append(", tid=");
            sb.append(this.tid);
            sb.append(", thread=");
            sb.append(this.thread.getName());
            sb.append(", t=\n");
            sb.append(Log.getStackTraceString(this.f8118t));
            sb.append(", others='");
            sb.append(this.others);
            sb.append('\'');
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public static String format(long j) {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(Long.valueOf(j));
        }
    }

    public static void dump(PrintWriter printWriter) {
        synchronized (records) {
            while (true) {
                Record recordPollLast = records.pollLast();
                if (recordPollLast != null) {
                    printWriter.println(recordPollLast.toString());
                } else {
                    printWriter.flush();
                }
            }
        }
    }

    public void removeSyncBarrier(int i) throws Throwable {
        registerCrashCallback();
        Record recordAddLast = addLast();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("android.os.MessageQueue.removeSyncBarrier(I)V, this=[");
        sb.append(this);
        sb.append("], token=[");
        sb.append(i);
        sb.append("]");
        recordAddLast.others = StringBuilderCache.release(sb);
        AHook.callOrigin("android.os.MessageQueue.removeSyncBarrier(I)V", this, Integer.valueOf(i));
    }

    private int postSyncBarrier(long j) throws Throwable {
        registerCrashCallback();
        Record recordAddLast = addLast();
        int iIntValue = 0;
        Object objCallOrigin = AHook.callOrigin("android.os.MessageQueue.postSyncBarrier(J)I", this, Long.valueOf(j));
        if (objCallOrigin != null) {
            iIntValue = ((Integer) objCallOrigin).intValue();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("android.os.MessageQueue.postSyncBarrier(J)I, this=[");
        sb.append(this);
        sb.append("], when=[");
        sb.append(j);
        sb.append("], token=[");
        sb.append(iIntValue);
        sb.append("]");
        recordAddLast.others = StringBuilderCache.release(sb);
        return iIntValue;
    }
}
