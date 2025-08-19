package com.bytedance.sysoptimizer.javahook;

import android.os.Process;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.crash.Npth;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sysoptimizer.javahook.ProxyArrayList;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes21.dex */
public class ProxyArrayList {
    public static final ArrayDeque<RemoveInfo> infos = new ArrayDeque<>(8);
    public static final AtomicBoolean needRegisterHook = new AtomicBoolean(true);

    public static String getInfo() {
        StringBuilder sb = new StringBuilder();
        synchronized (infos) {
            int i = 0;
            while (true) {
                RemoveInfo removeInfoPollLast = infos.pollLast();
                if (removeInfoPollLast != null) {
                    sb.append("#");
                    sb.append(i);
                    sb.append(Constants.COLON_SEPARATOR);
                    sb.append(removeInfoPollLast);
                    sb.append("\n\n");
                    i++;
                }
            }
        }
        return sb.toString();
    }

    public static void initHook() {
        if (needRegisterHook.getAndSet(false)) {
            ICrashCallback iCrashCallback = new ICrashCallback() { // from class: X.0jEb
                @Override // com.bytedance.crash.ICrashCallback
                public final void onCrash(CrashType crashType, String str, Thread thread) {
                    ProxyArrayList.lambda$initHook$1(crashType, str, thread);
                }
            };
            Npth.registerCrashCallback(iCrashCallback, CrashType.JAVA);
            Npth.registerCrashCallback(iCrashCallback, CrashType.LAUNCH);
            HashMap map = new HashMap();
            map.put("ProxyArrayListRemove", ProfileManager.VERSION);
            Npth.addTags(map);
            AHook.getCallback().e("ProxyArrayList", "initHook");
        }
    }

    public static class RemoveInfo {
        public String desc;
        public final long time = System.currentTimeMillis();
        public final int tid = Process.myTid();
        public final String threadName = ThreadMethodProxy.currentThread().getName();
        public final Throwable stack = new Throwable();

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("time: ");
            sb.append(format(this.time));
            sb.append(", tid: ");
            sb.append(this.tid);
            sb.append(", thread: ");
            sb.append(this.threadName);
            sb.append("\ndesc: ");
            sb.append(this.desc);
            sb.append("\nstack: ");
            sb.append(Log.getStackTraceString(this.stack));
            return StringBuilderCache.release(sb);
        }

        public static String format(long j) {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(Long.valueOf(j));
        }
    }

    public static /* synthetic */ Map lambda$null$0(CrashType crashType) {
        HashMap map = new HashMap();
        String info = getInfo();
        AHook.getCallback().e("ProxyArrayList", info);
        map.put("ProxyArrayListRemove", info);
        return map;
    }

    public static void traceInfo(RemoveInfo removeInfo) {
        ArrayDeque<RemoveInfo> arrayDeque = infos;
        synchronized (arrayDeque) {
            if (arrayDeque.size() >= 8) {
                arrayDeque.pollFirst();
            }
            arrayDeque.addLast(removeInfo);
        }
        initHook();
    }

    public static String toString1(Object obj) {
        if (obj instanceof ArrayList) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(obj.hashCode()));
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public Object remove(int i) {
        RemoveInfo removeInfo = new RemoveInfo();
        traceInfo(removeInfo);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(toString1(this));
        sb.append(" remove : index = [");
        sb.append(i);
        sb.append("]");
        removeInfo.desc = StringBuilderCache.release(sb);
        return AHook.callOrigin("java.util.ArrayList.remove(I)Ljava/lang/Object;", this, Integer.valueOf(i));
    }

    public boolean remove(Object obj) throws Throwable {
        RemoveInfo removeInfo = new RemoveInfo();
        traceInfo(removeInfo);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(toString1(this));
        sb.append(" remove : o = [");
        sb.append(obj);
        sb.append("]");
        removeInfo.desc = StringBuilderCache.release(sb);
        Object objCallOrigin = AHook.callOrigin("java.util.ArrayList.remove(Ljava/lang/Object;)Z", this, obj);
        if (objCallOrigin != null && ((Boolean) objCallOrigin).booleanValue()) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ void lambda$initHook$1(CrashType crashType, String str, Thread thread) {
        if (str != null && str.contains("java.util.ConcurrentModificationException") && str.contains("java.util.ArrayList$Itr.next")) {
            AttachUserData attachUserData = new AttachUserData() { // from class: X.0jEc
                @Override // com.bytedance.crash.AttachUserData
                public final Map getUserData(CrashType crashType2) {
                    return ProxyArrayList.lambda$null$0(crashType2);
                }
            };
            Npth.addAttachLongUserData(attachUserData, CrashType.JAVA);
            Npth.addAttachLongUserData(attachUserData, CrashType.LAUNCH);
        }
    }
}
