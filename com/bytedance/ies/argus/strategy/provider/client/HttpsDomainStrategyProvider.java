package com.bytedance.ies.argus.strategy.provider.client;

import X.AbstractC1522550pcA;
import X.AbstractC1523690pe0;
import X.C1523700pe1;
import X.C1523870peI;
import X.C1524030peY;
import X.C1524050pea;
import X.C1524080ped;
import com.bytedance.ies.argus.api.params.BaseAspectParams;
import com.bytedance.ies.argus.bean.ArgusStrategyProviderType;
import com.bytedance.ies.argus.bean.ArgusWebLoadVerifyReason;
import com.bytedance.ies.argus.bean.AspectContext;
import com.bytedance.ies.argus.util.CommonUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes26.dex */
public final class HttpsDomainStrategyProvider extends AbstractC1522550pcA {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(149));

    @Override // X.AbstractC1522550pcA
    public final ArgusStrategyProviderType LIZIZ() {
        return ArgusStrategyProviderType.HttpsDomain;
    }

    @Override // X.AbstractC1522550pcA
    public final void LIZ(C1524080ped rule, C1523700pe1 c1523700pe1, AspectContext<? extends BaseAspectParams<?>, ? extends AbstractC1523690pe0>.a context) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(rule, "rule");
        Intrinsics.checkNotNullParameter(context, "context");
        Map map = (Map) this.LIZ.getValue();
        if (map != null) {
            PARAMS params = context.LIZJ.LIZIZ;
            REWRITE_PAYLOAD rewrite_payload = context.LIZIZ.LIZIZ;
            if ((params instanceof C1523870peI) && (rewrite_payload instanceof C1524050pea)) {
                C1523870peI c1523870peI = (C1523870peI) params;
                if (StringsKt__StringsJVMKt.startsWith$default(c1523870peI.LIZIZ(), "http://", false, 2, null)) {
                    if (Intrinsics.areEqual(c1523870peI.LIZIZ(), c1523870peI.LIZJ)) {
                        strLIZIZ = c1523870peI.LJ;
                    } else {
                        CommonUtils commonUtils = CommonUtils.LIZ;
                        String strLIZIZ2 = c1523870peI.LIZIZ();
                        commonUtils.getClass();
                        strLIZIZ = CommonUtils.LIZIZ(strLIZIZ2);
                    }
                    if (strLIZIZ == null || !map.containsKey(strLIZIZ)) {
                        String strLJII = c1523870peI.LJII();
                        if (strLJII == null) {
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append('.');
                        sb.append(strLJII);
                        if (!map.containsKey(StringBuilderCache.release(sb)) && !map.containsKey(strLJII)) {
                            return;
                        }
                    }
                    C1524030peY.LJI(context.LIZIZ, ArgusWebLoadVerifyReason.FORCE_TO_HTTPS, null, new ALambdaS504S0200000_31((AbstractC1523690pe0) rewrite_payload, (AbstractC1523690pe0) params, (BaseAspectParams<?>) 28), 6);
                }
            }
        }
    }
}
