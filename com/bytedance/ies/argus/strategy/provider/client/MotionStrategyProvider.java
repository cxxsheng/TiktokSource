package com.bytedance.ies.argus.strategy.provider.client;

import X.AbstractC1522550pcA;
import X.AbstractC1523690pe0;
import X.C1522560pcB;
import X.C1523320pdP;
import X.C1523330pdQ;
import X.C1523700pe1;
import X.C1524030peY;
import X.C1524080ped;
import X.InterfaceC1523310pdO;
import com.bytedance.ies.argus.api.params.BaseAspectParams;
import com.bytedance.ies.argus.base.ArgusReportPlatform;
import com.bytedance.ies.argus.bean.ArgusMotionVerifyReason;
import com.bytedance.ies.argus.bean.ArgusStrategyProviderType;
import com.bytedance.ies.argus.bean.AspectContext;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS82S1000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class MotionStrategyProvider extends AbstractC1522550pcA {
    public boolean LIZ;
    public String LIZIZ;
    public final Map<String, Integer> LIZJ = new LinkedHashMap();

    @Override // X.AbstractC1522550pcA
    public final ArgusStrategyProviderType LIZIZ() {
        return ArgusStrategyProviderType.MotionVerify;
    }

    @Override // X.AbstractC1522550pcA
    public final void LIZ(C1524080ped rule, C1523700pe1 c1523700pe1, AspectContext<? extends BaseAspectParams<?>, ? extends AbstractC1523690pe0>.a context) {
        C1522560pcB c1522560pcBLJI;
        Map<String, List<Long>> mapLIZ;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(rule, "rule");
        Intrinsics.checkNotNullParameter(context, "context");
        PARAMS params = context.LIZJ.LIZIZ;
        if (!(params instanceof C1523320pdP)) {
            return;
        }
        if (!this.LIZ) {
            if (c1523700pe1 != null && (c1522560pcBLJI = c1523700pe1.LJI()) != null && (mapLIZ = c1522560pcBLJI.LIZ()) != null) {
                Iterator<Map.Entry<String, List<Long>>> it = mapLIZ.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry<String, List<Long>> next = it.next();
                    String key = next.getKey();
                    List<Long> value = next.getValue();
                    InterfaceC1523310pdO interfaceC1523310pdO = ((C1523320pdP) params).LIZJ;
                    if (interfaceC1523310pdO != null && (lValueOf = Long.valueOf(interfaceC1523310pdO.LIZ())) != null && value.contains(lValueOf)) {
                        this.LIZIZ = key;
                        break;
                    }
                }
            }
            this.LIZ = true;
        }
        C1523320pdP c1523320pdP = (C1523320pdP) params;
        c1523320pdP.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c1523320pdP.LJ);
        sb.append('_');
        sb.append(c1523320pdP.LJFF);
        String strRelease = StringBuilderCache.release(sb);
        if (!this.LIZJ.containsKey(strRelease)) {
            this.LIZJ.put(strRelease, 1);
            String str = this.LIZIZ;
            if (str != null) {
                ArgusReportPlatform reportPlatform = ArgusReportPlatform.ONLY_TEA;
                Intrinsics.checkNotNullParameter(reportPlatform, "reportPlatform");
                C1523330pdQ c1523330pdQ = context.LIZJ.LJIIJ;
                c1523330pdQ.getClass();
                c1523330pdQ.LIZLLL = reportPlatform;
                C1524030peY.LJI(context.LIZIZ, ArgusMotionVerifyReason.MATCH_SCENE, null, new ALambdaS82S1000000_31(str, 3), 6);
            }
        }
    }
}
