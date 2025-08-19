package com.bytedance.android.livesdk.utils;

import android.os.Bundle;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.EnableEnterConfig;
import com.bytedance.android.livesdk.config.GameLiveEnterOptimizeConfig;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class EnterOptimizeUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(307));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(306));

    @JvmStatic
    public static final boolean LIZIZ() {
        return ((GameLiveEnterOptimizeConfig) LIZIZ.getValue()).getEnable();
    }

    @JvmStatic
    public static final boolean LIZ(Bundle args, String enterMerge, String enterType) {
        boolean z;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(enterMerge, "enterMerge");
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        boolean z2 = args.getBoolean("live.intent.extra.is_game_live");
        Iterator<T> it = ((GameLiveEnterOptimizeConfig) LIZIZ.getValue()).getBackendConfigs().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            EnableEnterConfig enableEnterConfig = (EnableEnterConfig) next;
            if (enableEnterConfig.getEnable() && Intrinsics.areEqual(enableEnterConfig.getEnterMerge(), enterMerge) && Intrinsics.areEqual(enableEnterConfig.getEnterType(), enterType)) {
                if (next != null) {
                    z = true;
                }
            }
        }
        z = false;
        if (!LIZIZ() || !z2 || !z) {
            return true;
        }
        ALogger.d("EnterOptimizeUtil", "disable local life backend");
        return false;
    }
}
