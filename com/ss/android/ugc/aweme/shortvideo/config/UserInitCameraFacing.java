package com.ss.android.ugc.aweme.shortvideo.config;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

@ABKey("studio_camera_auto_back")
/* loaded from: classes37.dex */
public final class UserInitCameraFacing {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(607));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(606));
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);

    public static Keva LIZIZ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    public static void LIZJ() {
        LIZJ.set(true);
        LIZIZ().storeBoolean("CAMERA_FACING_VERSION_UPDATED", false);
    }

    public static boolean LIZ() {
        int iIntValue;
        AtomicBoolean atomicBoolean = LIZJ;
        if (atomicBoolean.get() || (iIntValue = ((Number) LIZIZ.getValue()).intValue()) == 0) {
            return false;
        }
        if (iIntValue != 1) {
            if (iIntValue != 2 || !LIZIZ().getBoolean("CAMERA_FACING_VERSION_UPDATED", false) || atomicBoolean.get()) {
                return false;
            }
        } else if (atomicBoolean.get()) {
            return false;
        }
        return true;
    }
}
