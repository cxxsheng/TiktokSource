package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.im.platform.PlatformAbility;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@ABKey("im_file_disk_opt")
/* loaded from: classes33.dex */
public final class ABImDiskOptimize {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(372));
        LIZ = lazy;
        boolean z = true;
        if (((Number) lazy.getValue()).intValue() != 1 && !PlatformAbility.LIZIZ.getStorage().isDeepCleanDowngrade()) {
            z = false;
        }
        LIZIZ = z;
    }
}
