package com.ss.android.ugc.aweme.aigc.exper;

import X.C0GTX;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("enable_aigc_task_failed_retry")
/* loaded from: classes2.dex */
public final class AIGCRetryConfig {

    @Group(isDefault = true, value = "默认")
    public static final C0GTX LIZ = new C0GTX(0, TimeUnit.DAYS.toSeconds(30));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(98));

    public static boolean LIZ() {
        if (((C0GTX) LIZIZ.getValue()).LIZ() == 1) {
            return true;
        }
        return false;
    }
}
