package com.bytedance.pitaya.api.mutilinstance;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pitaya.jniwrapper.ReflectionCall;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class HostSetupWatcher implements ReflectionCall {
    public static final HostSetupWatcher INSTANCE = new HostSetupWatcher();
    public static final CopyOnWriteArrayList<HostSetupListener> listeners = new CopyOnWriteArrayList<>();
    public static final AtomicBoolean isHostSetup = new AtomicBoolean(false);

    public final boolean isHostSetup() {
        return isHostSetup.get();
    }

    public final void onHostSetup() {
        synchronized (listeners) {
            isHostSetup.set(true);
            INSTANCE.notifyAllListener();
        }
    }

    private final void notifyAllListener() {
        CopyOnWriteArrayList<HostSetupListener> copyOnWriteArrayList = listeners;
        synchronized (copyOnWriteArrayList) {
            Iterator<HostSetupListener> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                try {
                    it.next().onHostSetup(true);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pit.api.mutilinstance.HostSetupWatcher", "notifyAllListener", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
    }

    public final void unregisterHostSetupListener(HostSetupListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        CopyOnWriteArrayList<HostSetupListener> copyOnWriteArrayList = listeners;
        synchronized (copyOnWriteArrayList) {
            copyOnWriteArrayList.remove(listener);
        }
    }

    public final void registerHostSetupListener(HostSetupListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        CopyOnWriteArrayList<HostSetupListener> copyOnWriteArrayList = listeners;
        synchronized (copyOnWriteArrayList) {
            if (isHostSetup.get()) {
                listener.onHostSetup(true);
            } else {
                copyOnWriteArrayList.add(listener);
            }
        }
    }
}
