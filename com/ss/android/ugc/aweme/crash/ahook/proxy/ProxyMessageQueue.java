package com.ss.android.ugc.aweme.crash.ahook.proxy;

import X.C1277740jFJ;
import android.os.Process;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.crash.Npth;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sysoptimizer.javahook.AHook;
import com.ss.android.ugc.aweme.crash.ahook.proxy.ProxyMessageQueue;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes21.dex */
public class ProxyMessageQueue {
    public static int MAX_COUNT = 8;
    public static final ArrayDeque<C1277740jFJ> records = new ArrayDeque<>(MAX_COUNT);
    public static final AtomicBoolean sRegisterCrashCallback = new AtomicBoolean(false);

    private C1277740jFJ addLast() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Throwable th = new Throwable();
        C1277740jFJ c1277740jFJ = new C1277740jFJ();
        c1277740jFJ.LIZ = jCurrentTimeMillis;
        c1277740jFJ.LIZJ = ThreadMethodProxy.currentThread();
        c1277740jFJ.LIZIZ = Process.myTid();
        c1277740jFJ.LIZLLL = th;
        ArrayDeque<C1277740jFJ> arrayDeque = records;
        synchronized (arrayDeque) {
            if (arrayDeque.size() >= MAX_COUNT) {
                arrayDeque.pollFirst();
            }
            arrayDeque.addLast(c1277740jFJ);
        }
        return c1277740jFJ;
    }

    public static void registerCrashCallback() {
        if (!sRegisterCrashCallback.getAndSet(true)) {
            ICrashCallback iCrashCallback = new ICrashCallback() { // from class: X.0jFI
                @Override // com.bytedance.crash.ICrashCallback
                public final void onCrash(CrashType crashType, String str, Thread thread) {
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
                        final HashMap map = new HashMap();
                        StringWriter stringWriter = new StringWriter();
                        PrintWriter printWriter = new PrintWriter((Writer) stringWriter, true);
                        ProxyMessageQueue.dump(printWriter);
                        printWriter.flush();
                        printWriter.close();
                        String string = stringWriter.toString();
                        AHook.getCallback().e("ProxyMessageQueue", string);
                        map.put("removeSyncBarrier_Data", string);
                        AttachUserData attachUserData = new AttachUserData() { // from class: X.0LyQ
                            @Override // com.bytedance.crash.AttachUserData
                            public final Map<? extends String, ? extends String> getUserData(CrashType crashType2) {
                                return map;
                            }
                        };
                        Npth.addAttachLongUserData(attachUserData, CrashType.LAUNCH);
                        Npth.addAttachLongUserData(attachUserData, CrashType.JAVA);
                    }
                }
            };
            Npth.registerCrashCallback(iCrashCallback, CrashType.LAUNCH);
            Npth.registerCrashCallback(iCrashCallback, CrashType.JAVA);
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

    public static void dump(PrintWriter printWriter) {
        synchronized (records) {
            while (true) {
                C1277740jFJ c1277740jFJPollLast = records.pollLast();
                if (c1277740jFJPollLast != null) {
                    printWriter.println(c1277740jFJPollLast.toString());
                } else {
                    printWriter.flush();
                }
            }
        }
    }

    public void removeSyncBarrier(int i) throws Throwable {
        registerCrashCallback();
        C1277740jFJ c1277740jFJAddLast = addLast();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("android.os.MessageQueue.removeSyncBarrier(I)V, this=[");
        sb.append(this);
        sb.append("], token=[");
        sb.append(i);
        sb.append("]");
        c1277740jFJAddLast.LJ = StringBuilderCache.release(sb);
        AHook.callOrigin("android.os.MessageQueue.removeSyncBarrier(I)V", this, Integer.valueOf(i));
    }

    private int postSyncBarrier(long j) throws Throwable {
        registerCrashCallback();
        C1277740jFJ c1277740jFJAddLast = addLast();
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
        c1277740jFJAddLast.LJ = StringBuilderCache.release(sb);
        return iIntValue;
    }
}
