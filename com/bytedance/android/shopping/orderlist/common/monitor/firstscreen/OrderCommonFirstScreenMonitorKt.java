package com.bytedance.android.shopping.orderlist.common.monitor.firstscreen;

import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderCommonFirstScreenMonitorKt {
    public static final void LIZ(final String tag, Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(task, "task");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        task.invoke();
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZ("OrderCommonFirstScreenMonitor", new Function0<String>() { // from class: com.bytedance.android.shopping.orderlist.common.monitor.firstscreen.OrderCommonFirstScreenMonitorKt$logDuration$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tag:");
                sb.append(tag);
                sb.append("  duration:");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                return StringBuilderCache.release(sb);
            }
        });
    }
}
