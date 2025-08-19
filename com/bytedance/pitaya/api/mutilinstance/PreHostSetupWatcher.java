package com.bytedance.pitaya.api.mutilinstance;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pitaya.jniwrapper.ReflectionCall;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PreHostSetupWatcher implements ReflectionCall {
    public static final PreHostSetupWatcher INSTANCE = new PreHostSetupWatcher();
    public static final CopyOnWriteArrayList<PreHostSetupListener> listeners = new CopyOnWriteArrayList<>();
    public static final AtomicBoolean isPreHostSetup = new AtomicBoolean(false);

    public final boolean isPreHostSetup() {
        return isPreHostSetup.get();
    }

    public final void onPreHostSetup() {
        synchronized (listeners) {
            isPreHostSetup.set(true);
            INSTANCE.notifyAllListener();
        }
    }

    private final void notifyAllListener() {
        CopyOnWriteArrayList<PreHostSetupListener> copyOnWriteArrayList = listeners;
        synchronized (copyOnWriteArrayList) {
            Iterator<PreHostSetupListener> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                try {
                    it.next().onPreHostSetup(true);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pit.api.mutilinstance.PreHostSetupWatcher", "notifyAllListener", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
    }

    public final void unregisterListener(PreHostSetupListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        CopyOnWriteArrayList<PreHostSetupListener> copyOnWriteArrayList = listeners;
        synchronized (copyOnWriteArrayList) {
            copyOnWriteArrayList.remove(listener);
        }
    }

    public final void registerListener(PreHostSetupListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        CopyOnWriteArrayList<PreHostSetupListener> copyOnWriteArrayList = listeners;
        synchronized (copyOnWriteArrayList) {
            if (isPreHostSetup.get()) {
                listener.onPreHostSetup(true);
            } else {
                copyOnWriteArrayList.add(listener);
            }
        }
    }
}
