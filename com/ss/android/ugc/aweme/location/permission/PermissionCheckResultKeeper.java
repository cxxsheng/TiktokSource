package com.ss.android.ugc.aweme.location.permission;

import X.C14P5;
import Y.AConsumerS128S0100000_41;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.utils.permission.AwemePermissionUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes37.dex */
public final class PermissionCheckResultKeeper {
    public static volatile boolean LIZJ;
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static final AtomicReference<C14P5> LIZIZ = new AtomicReference<>(new C14P5(0));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS300S0000000_4.get$arr$(656));

    public static boolean LIZ(Context context, String[] permissions) {
        long jCoerceAtMost;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Lazy lazy = LIZLLL;
        if (((PermissionCheckConfig) lazy.getValue()).getEnable() != 1) {
            return AwemePermissionUtils.LIZ(context, permissions);
        }
        if (LIZ.compareAndSet(false, true)) {
            AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS128S0100000_41((Function1) AFLambdaS399S0000000_41.get$arr$(52), 41));
        }
        AtomicReference<C14P5> atomicReference = LIZIZ;
        C14P5 c14p5 = atomicReference.get();
        if (!LIZJ) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - c14p5.LIZ;
            if (((PermissionCheckConfig) lazy.getValue()).getCacheValidDurationInSeconds() <= 0) {
                jCoerceAtMost = 0;
            } else {
                jCoerceAtMost = RangesKt___RangesKt.coerceAtMost(r1, 30) * 1000;
            }
            if (jElapsedRealtime <= jCoerceAtMost) {
                return c14p5.LIZIZ;
            }
        }
        boolean zLIZ = AwemePermissionUtils.LIZ(context, permissions);
        atomicReference.set(new C14P5(SystemClock.elapsedRealtime(), zLIZ));
        return zLIZ;
    }
}
