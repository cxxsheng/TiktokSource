package com.bytedance.classroom.classroom_base.tools.utils;

import android.content.res.Configuration;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ActivityConfigChangeListener {
    public static final ActivityConfigChangeListener INSTANCE = new ActivityConfigChangeListener();
    public static final CopyOnWriteArrayList<OnConfigChangedListener> LIZ = new CopyOnWriteArrayList<>();

    public interface OnConfigChangedListener {

        public static final class DefaultImpls {
            public static void onConfigChange(OnConfigChangedListener onConfigChangedListener, Configuration configuration) {
            }
        }

        void onConfigChange(Configuration configuration);
    }

    public final void addListener(OnConfigChangedListener configChangedListener) {
        Intrinsics.checkNotNullParameter(configChangedListener, "configChangedListener");
        LIZ.add(configChangedListener);
    }

    public final void removeListener(OnConfigChangedListener configChangedListener) {
        Intrinsics.checkNotNullParameter(configChangedListener, "configChangedListener");
        LIZ.remove(configChangedListener);
    }
}
