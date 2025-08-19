package com.ss.android.ugc.aweme.opt;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;

@ABKey("detail_activity_oom_access_stack_upload")
/* loaded from: classes24.dex */
public final class DetailActivityOOMAccessStackUpload {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS327S0000000_29.get$arr$(435));
        LIZ = lazy;
        if (((Number) lazy.getValue()).intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
    }
}
