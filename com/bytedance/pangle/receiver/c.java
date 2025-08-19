package com.bytedance.pangle.receiver;

import O.O;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes3.dex */
public final class c {
    public static c d;
    public final Map<String, a> a = new ConcurrentHashMap();
    public final Map<PluginBroadcastReceiver, BroadcastReceiver> b = new ConcurrentHashMap();
    public final Set<Integer> c = new CopyOnWriteArraySet();

    public static c a() {
        if (d == null) {
            synchronized (com.bytedance.pangle.service.a.a.class) {
                if (d == null) {
                    d = new c();
                }
            }
        }
        return d;
    }

    public static class a {
        public String a;
        public final Set<PluginBroadcastReceiver> b = new CopyOnWriteArraySet();

        public final void a(PluginBroadcastReceiver pluginBroadcastReceiver) {
            if (pluginBroadcastReceiver != null) {
                this.b.add(pluginBroadcastReceiver);
            }
        }

        public final void a(Context context, Intent intent) {
            String action;
            Set<PluginBroadcastReceiver> set = this.b;
            if (set != null && set.size() > 0) {
                for (PluginBroadcastReceiver pluginBroadcastReceiver : this.b) {
                    if (pluginBroadcastReceiver != null) {
                        try {
                            pluginBroadcastReceiver.onReceive(context, intent);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.pan24.rec3.c$a", "a", "java/lang/Throwable", ProfileManager.VERSION);
                            if (intent != null) {
                                action = intent.getAction();
                            } else {
                                action = "";
                            }
                            ZeusLogger.w("Zeus/receiver_pangle", O.C("plugin-receiver->action:", action, "[exception]:"), th);
                        }
                    }
                }
            }
        }
    }

    public final void a(IntentFilter intentFilter, PluginBroadcastReceiver pluginBroadcastReceiver) {
        if (intentFilter != null && intentFilter.actionsIterator() != null) {
            Iterator<String> itActionsIterator = intentFilter.actionsIterator();
            while (itActionsIterator.hasNext()) {
                String next = itActionsIterator.next();
                if (next != null) {
                    a aVar = this.a.get(next);
                    if (aVar != null) {
                        aVar.a(pluginBroadcastReceiver);
                    } else {
                        a aVar2 = new a();
                        aVar2.a = next;
                        aVar2.a(pluginBroadcastReceiver);
                        this.a.put(next, aVar2);
                    }
                }
            }
        }
    }

    public final void a(Context context, Intent intent) {
        a value;
        if (intent != null && intent.getAction() != null) {
            String action = intent.getAction();
            Map<String, a> map = this.a;
            if (map != null && map.size() > 0) {
                for (Map.Entry<String, a> entry : this.a.entrySet()) {
                    if (action.equals(entry.getKey()) && (value = entry.getValue()) != null) {
                        value.a(context, intent);
                    }
                }
            }
        }
    }
}
