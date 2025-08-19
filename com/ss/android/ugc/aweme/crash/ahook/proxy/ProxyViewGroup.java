package com.ss.android.ugc.aweme.crash.ahook.proxy;

import X.C1277290jEa;
import android.util.Log;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.crash.Npth;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sysoptimizer.javahook.AHook;
import com.ss.android.ugc.aweme.crash.ahook.proxy.ProxyViewGroup;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes21.dex */
public class ProxyViewGroup {
    public static final ArrayDeque<C1277290jEa> infos = new ArrayDeque<>(4);
    public static final AtomicBoolean needRegisterHook = new AtomicBoolean(true);

    public void removeAllViews() throws Throwable {
        addHookInfoIfEnabled(this);
        AHook.callOrigin("android.view.ViewGroup.removeAllViews()V", this, new Object[0]);
    }

    public void removeAllViewsInLayout() throws Throwable {
        addHookInfoIfEnabled(this);
        AHook.callOrigin("android.view.ViewGroup.removeAllViewsInLayout()V", this, new Object[0]);
    }

    public static String getInfo() {
        StringBuilder sb = new StringBuilder();
        synchronized (infos) {
            while (true) {
                C1277290jEa c1277290jEaPollLast = infos.pollLast();
                if (c1277290jEaPollLast != null) {
                    sb.append(c1277290jEaPollLast);
                    sb.append("\n\n");
                }
            }
        }
        return sb.toString();
    }

    public static void initHook() {
        if (needRegisterHook.getAndSet(false)) {
            ICrashCallback iCrashCallback = new ICrashCallback() { // from class: X.0jEe
                @Override // com.bytedance.crash.ICrashCallback
                public final void onCrash(CrashType crashType, String str, Thread thread) {
                    if (str != null && str.contains("Attempt to invoke virtual method 'int android.view.View.getVisibility()' on a null object reference")) {
                        AttachUserData attachUserData = new AttachUserData() { // from class: X.0jEd
                            @Override // com.bytedance.crash.AttachUserData
                            public final Map<? extends String, ? extends String> getUserData(CrashType crashType2) {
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

    public static void traceInfo(C1277290jEa c1277290jEa) {
        ArrayDeque<C1277290jEa> arrayDeque = infos;
        synchronized (arrayDeque) {
            if (arrayDeque.size() >= 4) {
                arrayDeque.pollFirst();
            }
            arrayDeque.addLast(c1277290jEa);
        }
        initHook();
    }

    public void removeViewAt(int i) throws Throwable {
        addHookInfoIfEnabled(this);
        AHook.callOrigin("android.view.ViewGroup.removeViewAt(I)V", this, Integer.valueOf(i));
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0jEa] */
    public static void addHookInfoIfEnabled(Object obj, View view) {
        final String strFormDesc = formDesc(obj, view);
        traceInfo(new Object(strFormDesc) { // from class: X.0jEa
            public final String LIZJ;
            public final long LIZ = System.currentTimeMillis();
            public final String LIZIZ = ThreadMethodProxy.currentThread().getName();
            public final Throwable LIZLLL = new Throwable();

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("time: ");
                sb.append(this.LIZ);
                sb.append(", thread: ");
                sb.append(this.LIZIZ);
                sb.append("\ndesc: ");
                sb.append(this.LIZJ);
                sb.append("\nstack: ");
                sb.append(Log.getStackTraceString(this.LIZLLL));
                return StringBuilderCache.release(sb);
            }

            {
                this.LIZJ = strFormDesc;
            }
        });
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
