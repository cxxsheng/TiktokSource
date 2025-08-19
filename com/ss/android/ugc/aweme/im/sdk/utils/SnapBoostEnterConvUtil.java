package com.ss.android.ugc.aweme.im.sdk.utils;

import X.C503630JiI;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS127S1000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SnapBoostEnterConvUtil {
    public static final ConcurrentHashMap<String, Boolean> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Long> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Long> LIZJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Boolean> LIZLLL = new ConcurrentHashMap<>();

    public static long LIZ() {
        Long l = LIZIZ.get("snap_boost_im_enter_conv");
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public static boolean LIZIZ() {
        Boolean bool = LIZLLL.get("snap_boost_im_enter_conv");
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static long LIZJ() {
        Long l = LIZIZ.get("snap_boost_im_enter_conv");
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public static void LIZLLL(String classListFileName) {
        Intrinsics.checkNotNullParameter(classListFileName, "classListFileName");
        if (LIZ.containsKey(classListFileName)) {
            return;
        }
        C503630JiI.LIZIZ(classListFileName, new ALambdaS127S1000000_34(classListFileName, 3));
    }
}
