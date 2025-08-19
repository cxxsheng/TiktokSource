package com.bytedance.android.shopping.ligo.strategy;

import X.C2239041CdX;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.api.ligo.strategy.ILigoDecisionHandler;
import com.bytedance.android.shopping.api.ligo.strategy.ILigoEventSource;
import com.bytedance.android.shopping.api.ligo.strategy.ILigoStrategyService;
import com.bytedance.android.shopping.api.ligo.strategy.LigoEventProcessPluginInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class LigoStrategyService implements ILigoStrategyService {
    public final ConcurrentHashMap<String, ILigoDecisionHandler> LIZ = new ConcurrentHashMap<>();
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(4));

    @Override // com.bytedance.android.shopping.api.ligo.strategy.ILigoStrategyService
    public final List<LigoEventProcessPluginInfo> getEventProcessRuleInfo() {
        if (!ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
            return null;
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) ((C2239041CdX) this.LIZIZ.getValue()).LIZ);
    }

    @Override // com.bytedance.android.shopping.api.ligo.strategy.ILigoStrategyService
    public final ILigoEventSource withCustomEventSource(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("custom_event_");
        if (str == null) {
            str = "";
        }
        sb.append(str);
        String sourceName = StringBuilderCache.release(sb);
        C2239041CdX c2239041CdX = (C2239041CdX) this.LIZIZ.getValue();
        c2239041CdX.getClass();
        Intrinsics.checkNotNullParameter(sourceName, "sourceName");
        c2239041CdX.LIZIZ = sourceName;
        return c2239041CdX;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0052  */
    @Override // com.bytedance.android.shopping.api.ligo.strategy.ILigoStrategyService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean registerEventProcessRule(com.bytedance.android.shopping.api.ligo.strategy.eventprocess.rule.EventProcessRuleDsl r18) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.ligo.strategy.LigoStrategyService.registerEventProcessRule(com.bytedance.android.shopping.api.ligo.strategy.eventprocess.rule.EventProcessRuleDsl):boolean");
    }

    @Override // com.bytedance.android.shopping.api.ligo.strategy.ILigoStrategyService
    public final void registerEventProcessDecisionHandler(String str, ILigoDecisionHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (str == null) {
            str = "";
        }
        this.LIZ.put(str, handler);
    }

    @Override // com.bytedance.android.shopping.api.ligo.strategy.ILigoStrategyService
    public final boolean setEventProcessRuleEnable(String ruleName, boolean z) {
        LigoEventProcessPluginInfo next;
        Intrinsics.checkNotNullParameter(ruleName, "ruleName");
        C2239041CdX c2239041CdX = (C2239041CdX) this.LIZIZ.getValue();
        c2239041CdX.getClass();
        synchronized (c2239041CdX.LIZ) {
            Iterator<LigoEventProcessPluginInfo> it = c2239041CdX.LIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next.getListener().getRuleName(), ruleName)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            LigoEventProcessPluginInfo ligoEventProcessPluginInfo = next;
            if (ligoEventProcessPluginInfo != null) {
                ligoEventProcessPluginInfo.setEnable(z);
                return true;
            }
            return false;
        }
    }
}
