package com.bytedance.im.core.utils;

import com.bytedance.im.core.mi.IMSdkContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ThreadPoolUtil {
    public static final ThreadPoolUtil LIZ = new ThreadPoolUtil();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(129));

    public static void LIZ(final IMSdkContext context, final String taskName, final Function0 block) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(block, "block");
        ((ScheduledThreadPoolExecutor) LIZIZ.getValue()).submit(new Runnable() { // from class: com.bytedance.im.core.utils.ThreadPoolUtil$runOnWorkThread$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                context.getBridge().getHostUtils().monitorTask(taskName, block);
            }
        });
    }
}
