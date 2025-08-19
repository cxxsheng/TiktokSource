package com.bytedance.android.xr.utils;

import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;

/* loaded from: classes24.dex */
public final class XrDeviceUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(BuildConfig.VERSION_CODE));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(120));

    public static boolean LIZ() {
        if (PadCommonServiceImpl.LIZJ().isInPadLandscapeMode() && ((Boolean) LIZIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
