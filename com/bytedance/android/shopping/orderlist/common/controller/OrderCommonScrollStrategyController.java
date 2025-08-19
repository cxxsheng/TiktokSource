package com.bytedance.android.shopping.orderlist.common.controller;

import X.C0E0F;
import X.C0E0G;
import X.C361890E0q;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderCommonScrollStrategyController {
    public final YaTaInstance LIZ;
    public final ConcurrentHashMap<String, C361890E0q> LIZIZ = new ConcurrentHashMap<>();
    public boolean LIZJ;

    public OrderCommonScrollStrategyController(YaTaInstance yaTaInstance) {
        this.LIZ = yaTaInstance;
    }

    public final void LIZIZ(final long j) {
        if (this.LIZJ) {
            Iterator<Map.Entry<String, C361890E0q>> it = this.LIZIZ.entrySet().iterator();
            boolean z = false;
            while (it.hasNext()) {
                final C361890E0q value = it.next().getValue();
                YaTaInstance yaTaInstance = this.LIZ;
                if (value.LIZLLL > 0 && j >= value.LIZ && value.LJ) {
                    value.LJ = false;
                    Lazy lazy = OrderCommonLog.LIZ;
                    OrderCommonLog.LIZ("OrderCommonScrollStrategyController", new Function0<String>() { // from class: com.bytedance.android.shopping.orderlist.common.controller.ScrollStrategy$handleStrategy$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ String invoke() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("还有剩余次数，可以执行  curTime:");
                            sb.append(value.LIZLLL);
                            sb.append("  triggerLen:");
                            sb.append(j);
                            sb.append("  len:");
                            sb.append(value.LIZ);
                            return StringBuilderCache.release(sb);
                        }
                    });
                    value.LIZLLL--;
                    C0E0F.LIZIZ(yaTaInstance, new C0E0G(value.LIZIZ, value.LIZJ, null), null, "handleScrollStrategy");
                } else {
                    Lazy lazy2 = OrderCommonLog.LIZ;
                    OrderCommonLog.LIZ("OrderCommonScrollStrategyController", AFLambdaS303S0000000_7.get$arr$(466));
                    if (j < value.LIZ) {
                        OrderCommonLog.LIZ("OrderCommonScrollStrategyController", AFLambdaS303S0000000_7.get$arr$(467));
                        value.LJ = true;
                    }
                }
                if (value.LIZLLL > 0) {
                    z = true;
                }
            }
            this.LIZJ = z;
        }
    }

    public final void LIZ(String key, C361890E0q strategy) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZ("OrderCommonScrollStrategyController", new ALambdaS105S1000000_7(key, 64));
        this.LIZJ = true;
        if (this.LIZIZ.contains(key)) {
            return;
        }
        this.LIZIZ.put(key, strategy);
    }
}
