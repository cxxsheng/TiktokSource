package com.ss.android.ugc.aweme.lancet;

import android.util.Log;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.crash.Npth;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes21.dex */
public class RemoveViewLancet {
    public static volatile Boolean hookEnabled;
    public static final ArrayDeque<RemoveInfo> infos = new ArrayDeque<>(4);
    public static final AtomicBoolean needRegisterHook = new AtomicBoolean(true);

    @ABKey("open_remove_view_hook")
    /* loaded from: classes14.dex */
    public interface OpenRemoveViewHook {

        @Group(isDefault = true, value = "默认")
        public static final boolean DEFAULT = false;
    }

    public void removeAllViews() {
        addHookInfoIfEnabled(This.get());
        Origin.callVoid();
    }

    public void removeAllViewsInLayout() {
        addHookInfoIfEnabled(This.get());
        Origin.callVoid();
    }

    public static boolean isHookEnabled() {
        if (hookEnabled == null) {
            hookEnabled = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "open_remove_view_hook", 31744, false));
        }
        return hookEnabled.booleanValue();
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
            Npth.registerCrashCallback(new ICrashCallback() { // from class: com.ss.android.ugc.aweme.lancet.RemoveViewLancet.1
                @Override // com.bytedance.crash.ICrashCallback
                public void onCrash(CrashType crashType, String str, Thread thread) {
                    if (str != null && str.contains("Attempt to invoke virtual method 'int android.view.View.getVisibility()' on a null object reference")) {
                        Npth.addAttachLongUserData(new AttachUserData() { // from class: com.ss.android.ugc.aweme.lancet.RemoveViewLancet.1.1
                            @Override // com.bytedance.crash.AttachUserData
                            public Map<? extends String, ? extends String> getUserData(CrashType crashType2) {
                                HashMap map = new HashMap();
                                map.put("remove_view_info", RemoveViewLancet.getInfo());
                                return map;
                            }
                        }, CrashType.JAVA);
                    }
                }
            }, CrashType.JAVA);
            HashMap map = new HashMap();
            map.put("remove_view_hook_opened", ProfileManager.VERSION);
            Npth.addTags(map);
        }
    }

    public static void addHookInfoIfEnabled(Object obj) {
        addHookInfoIfEnabled(obj, null);
    }

    public void removeView(View view) {
        addHookInfoIfEnabled(This.get(), view);
        Origin.callVoid();
    }

    public void removeViewAt(int i) {
        addHookInfoIfEnabled(This.get());
        Origin.callVoid();
    }

    public void removeViewInLayout(View view) {
        addHookInfoIfEnabled(This.get(), view);
        Origin.callVoid();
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

    public void removeViews(int i, int i2) {
        addHookInfoIfEnabled(This.get());
        Origin.callVoid();
    }

    public void removeViewsInLayout(int i, int i2) {
        addHookInfoIfEnabled(This.get());
        Origin.callVoid();
    }

    public static void addHookInfoIfEnabled(Object obj, View view) {
        if (isHookEnabled()) {
            traceInfo(new RemoveInfo(formDesc(obj, view)));
        }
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
}
