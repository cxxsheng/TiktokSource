package com.bytedance.ies.bullet.core;

import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes26.dex */
public final class BulletLifeCycleManager {
    public static final BulletLifeCycleManager INSTANCE = new BulletLifeCycleManager();
    public static final CopyOnWriteArrayList<OnGlobalLifeCycleListener> LIZ = new CopyOnWriteArrayList<>();

    public final void addOnGlobalLifeCycleListener(OnGlobalLifeCycleListener onGlobalLifeCycleListener) {
        if (onGlobalLifeCycleListener != null) {
            CopyOnWriteArrayList<OnGlobalLifeCycleListener> copyOnWriteArrayList = LIZ;
            if (!copyOnWriteArrayList.contains(onGlobalLifeCycleListener)) {
                copyOnWriteArrayList.add(onGlobalLifeCycleListener);
            }
        }
    }

    public final void removeOnGlobalLifeCycleListener(OnGlobalLifeCycleListener onGlobalLifeCycleListener) {
        if (onGlobalLifeCycleListener == null) {
            return;
        }
        LIZ.remove(onGlobalLifeCycleListener);
    }
}
