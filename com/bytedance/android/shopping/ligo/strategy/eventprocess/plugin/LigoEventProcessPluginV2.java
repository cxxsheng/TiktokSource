package com.bytedance.android.shopping.ligo.strategy.eventprocess.plugin;

import com.bytedance.android.shopping.api.ligo.strategy.ILigoDecisionHandler;
import com.bytedance.android.shopping.api.ligo.strategy.decision.dsl.LigoDecisionDsl;
import com.bytedance.android.shopping.api.ligo.strategy.decision.dsl.LigoDecisionSchedulerDsl;
import com.bytedance.android.shopping.api.ligo.strategy.eventprocess.rule.EventDefineDsl;
import com.bytedance.expressecom.ExprRunner;
import com.bytedance.expressecom.IEnv;
import com.bytedance.ruler.baseecom.interfaces.Func;
import com.bytedance.ruler.baseecom.interfaces.IExprContext;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class LigoEventProcessPluginV2 extends AbsLigoEventProcessPlugin {
    public final EventDefineDsl LJI;
    public final LigoDecisionDsl LJII;
    public final LigoDecisionSchedulerDsl LJIIIIZZ;
    public final Lazy LJIIIZ;

    @Override // com.bytedance.android.shopping.ligo.strategy.eventprocess.plugin.AbsLigoEventProcessPlugin
    public final List<String> LIZIZ() {
        String eventName = this.LJI.getEventName();
        if (eventName == null) {
            eventName = "";
        }
        return CollectionsKt__CollectionsJVMKt.listOf(eventName);
    }

    @Override // com.bytedance.android.shopping.ligo.strategy.eventprocess.plugin.AbsLigoEventProcessPlugin
    public void onEvent(String eventName, final JSONObject params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        if (Intrinsics.areEqual(eventName, this.LJI.getEventName())) {
            String paramPattern = this.LJI.getParamPattern();
            if (paramPattern == null || paramPattern.length() == 0 || Intrinsics.areEqual(((ExprRunner) this.LJIIIZ.getValue()).execute(paramPattern, new IEnv() { // from class: X.1CdV
                @Override // com.bytedance.expressecom.IEnv
                public final Func getFunc(String key) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    return null;
                }

                @Override // com.bytedance.expressecom.IEnv
                public final IExprContext getExprContext() {
                    return IEnv.DefaultImpls.getExprContext(this);
                }

                @Override // com.bytedance.expressecom.IEnv
                public final Object getValue(String key) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    return params.optString(key);
                }
            }).getResult(), Boolean.TRUE)) {
                AbsLigoEventProcessPlugin.LIZ(this, this.LJII, this.LJIIIIZZ, null, null, 28);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LigoEventProcessPluginV2(String ruleName, EventDefineDsl triggerEvent, LigoDecisionDsl triggerAction, LigoDecisionSchedulerDsl ligoDecisionSchedulerDsl, ILigoDecisionHandler decisionHandler) {
        super(ruleName, decisionHandler, true);
        Intrinsics.checkNotNullParameter(ruleName, "ruleName");
        Intrinsics.checkNotNullParameter(triggerEvent, "triggerEvent");
        Intrinsics.checkNotNullParameter(triggerAction, "triggerAction");
        Intrinsics.checkNotNullParameter(decisionHandler, "decisionHandler");
        this.LJI = triggerEvent;
        this.LJII = triggerAction;
        this.LJIIIIZZ = ligoDecisionSchedulerDsl;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(6));
    }
}
