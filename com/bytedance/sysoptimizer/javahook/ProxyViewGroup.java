package com.bytedance.sysoptimizer.javahook;

import android.util.Log;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.crash.Npth;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes21.dex */
public class ProxyViewGroup {
    public static final ArrayDeque<RemoveInfo> infos = new ArrayDeque<>(4);
    public static final AtomicBoolean needRegisterHook = new AtomicBoolean(true);

    public void removeAllViews() throws Throwable {
        addHookInfoIfEnabled(this);
        AHook.callOrigin("android.view.ViewGroup.removeAllViews()V", this, new Object[0]);
    }

    public void removeAllViewsInLayout() throws Throwable {
        addHookInfoIfEnabled(this);
        AHook.callOrigin("android.view.ViewGroup.removeAllViewsInLayout()V", this, new Object[0]);
    }

    public static class RemoveInfo {
        public final String desc;
        public final long time = System.currentTimeMillis();
        public final String threadName = ThreadMethodProxy.currentThread().getName();
        public final Throwable stack = new Throwable();

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("time: ");
            sb.append(this.time);
            sb.append(", thread: ");
            sb.append(this.threadName);
            sb.append("\ndesc: ");
            sb.append(this.desc);
            sb.append("\nstack: ");
            sb.append(Log.getStackTraceString(this.stack));
            return StringBuilderCache.release(sb);
        }

        public RemoveInfo(String str) {
            this.desc = str;
        }
    }

    public static String getInfo() {
        StringBuilder sb = new StringBuilder();
        synchronized (infos) {
            while (true) {
                RemoveInfo removeInfoPollLast = infos.pollLast();
                if (removeInfoPollLast != null) {
                    sb.append(removeInfoPollLast);
                    sb.append("\n\n");
                }
            }
        }
        return sb.toString();
    }

    public static void initHook() {
        if (needRegisterHook.getAndSet(false)) {
            ICrashCallback iCrashCallback = new ICrashCallback() { // from class: com.bytedance.sysoptimizer.javahook.ProxyViewGroup.1
                @Override // com.bytedance.crash.ICrashCallback
                public void onCrash(CrashType crashType, String str, Thread thread) {
                    if (str != null && str.contains("Attempt to invoke virtual method 'int android.view.View.getVisibility()' on a null object reference")) {
                        AttachUserData attachUserData = new AttachUserData() { // from class: com.bytedance.sysoptimizer.javahook.ProxyViewGroup.1.1
                            @Override // com.bytedance.crash.AttachUserData
                            public Map<? extends String, ? extends String> getUserData(CrashType crashType2) {
                                HashMap map = new HashMap();
                                String info = ProxyViewGroup.getInfo();
                                AHook.getCallback().e("ProxyViewGroup", info);
                                map.put("ProxyViewGroupRemoveView", info);
                                return map;
                            }
                        };
                        Npth.addAttachLongUserData(attachUserData, CrashType.JAVA);
                        Npth.addAttachLongUserData(attachUserData, CrashType.LAUNCH);
                    }
                }
            };
            Npth.registerCrashCallback(iCrashCallback, CrashType.JAVA);
            Npth.registerCrashCallback(iCrashCallback, CrashType.LAUNCH);
            HashMap map = new HashMap();
            map.put("ProxyViewGroupRemoveView", ProfileManager.VERSION);
            Npth.addTags(map);
            AHook.getCallback().e("ProxyViewGroup", "initHook");
        }
    }

    public static void addHookInfoIfEnabled(Object obj) {
        addHookInfoIfEnabled(obj, null);
    }

    public void removeView(View view) throws Throwable {
        addHookInfoIfEnabled(this, view);
        AHook.callOrigin("android.view.ViewGroup.removeView(Landroid/view/View;)V", this, view);
    }

    public void removeViewInLayout(View view) throws Throwable {
        addHookInfoIfEnabled(this, view);
        AHook.callOrigin("android.view.ViewGroup.removeViewInLayout(Landroid/view/View;)V", this, view);
    }

    public static void traceInfo(RemoveInfo removeInfo) {
        ArrayDeque<RemoveInfo> arrayDeque = infos;
        synchronized (arrayDeque) {
            if (arrayDeque.size() >= 4) {
                arrayDeque.pollFirst();
            }
            arrayDeque.addLast(removeInfo);
        }
        initHook();
    }

    public void removeViewAt(int i) throws Throwable {
        addHookInfoIfEnabled(this);
        AHook.callOrigin("android.view.ViewGroup.removeViewAt(I)V", this, Integer.valueOf(i));
    }

    public static void addHookInfoIfEnabled(Object obj, View view) {
        traceInfo(new RemoveInfo(formDesc(obj, view)));
    }

    public static String formDesc(Object obj, View view) {
        if (obj == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder("container: ");
        sb.append(obj);
        if (view != null) {
            sb.append(", child: ");
            sb.append(view);
        }
        return sb.toString();
    }

    public void removeViews(int i, int i2) throws Throwable {
        addHookInfoIfEnabled(this);
        AHook.callOrigin("android.view.ViewGroup.removeViews(II)V", this, Integer.valueOf(i), Integer.valueOf(i2));
    }

    public void removeViewsInLayout(int i, int i2) throws Throwable {
        addHookInfoIfEnabled(this);
        AHook.callOrigin("android.view.ViewGroup.removeViewsInLayout(II)V", this, Integer.valueOf(i), Integer.valueOf(i2));
    }
}
