package com.bytedance.android.livesdk.utils;

import com.bytedance.common.utility.concurrent.TTExecutors;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

/* loaded from: classes16.dex */
public final class LiveLoggerUtil {
    public static final LiveLoggerUtil LIZ = new LiveLoggerUtil();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(61));

    public static void LIZ(final String str) {
        if (((Boolean) LIZIZ.getValue()).booleanValue() && str != null) {
            TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: X.04Qu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C04O2 c04o2LIZLLL = C936980aNh.LIZLLL();
                    if (c04o2LIZLLL != null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("toast_message", str);
                        c04o2LIZLLL.logV3("livesdk_live_toast_observe", linkedHashMap);
                    }
                }
            });
        }
    }
}
