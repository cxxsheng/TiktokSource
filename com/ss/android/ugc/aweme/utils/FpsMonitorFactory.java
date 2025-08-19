package com.ss.android.ugc.aweme.utils;

import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class FpsMonitorFactory {
    public static final Companion Companion = new Companion();
    public static final HashMap<String, FpsMonitor> LIZ = new HashMap<>();

    @JvmStatic
    public static final FpsMonitor LIZ(String str) {
        return Companion.create(str);
    }

    public static final class Companion {
        @JvmStatic
        public static FpsMonitor LIZ(String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return FpsMonitorFactory.LIZ.get(type);
        }

        @JvmStatic
        public final FpsMonitor create(String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            HashMap<String, FpsMonitor> map = FpsMonitorFactory.LIZ;
            FpsMonitor fpsMonitor = map.get(type);
            if (fpsMonitor != null) {
                return fpsMonitor;
            }
            RealFpsMonitor realFpsMonitor = new RealFpsMonitor(type);
            map.put(type, realFpsMonitor);
            return realFpsMonitor;
        }
    }
}
