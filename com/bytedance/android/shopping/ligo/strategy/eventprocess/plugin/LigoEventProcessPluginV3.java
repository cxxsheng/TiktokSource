package com.bytedance.android.shopping.ligo.strategy.eventprocess.plugin;

import X.C1880990ywI;
import X.C2239001CdT;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.shopping.api.ligo.strategy.ILigoDecisionHandler;
import com.bytedance.android.shopping.api.ligo.strategy.decision.dsl.LigoDecisionDsl;
import com.bytedance.android.shopping.api.ligo.strategy.decision.dsl.LigoDecisionSchedulerDsl;
import com.bytedance.android.shopping.api.ligo.strategy.eventprocess.rule.DecisionParamsPatternDsl;
import com.bytedance.android.shopping.api.ligo.strategy.eventprocess.rule.EventDefineDsl;
import com.bytedance.android.shopping.api.ligo.strategy.eventprocess.rule.EventPatternDsl;
import com.bytedance.android.shopping.api.ligo.strategy.eventprocess.rule.EventProcessRangeDsl;
import com.bytedance.android.shopping.api.ligo.strategy.eventprocess.rule.EventProcessRuleDsl;
import com.bytedance.android.shopping.api.ligo.strategy.eventprocess.rule.EventRangeDsl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.expressecom.ExprRunner;
import com.bytedance.expressecom.IEnv;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ruler.baseecom.interfaces.ConstFunc;
import com.bytedance.ruler.baseecom.interfaces.Func;
import com.bytedance.ruler.baseecom.interfaces.IExprContext;
import com.bytedance.ruler.baseecom.models.ExprException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS135S1200000_4;
import kotlin.jvm.internal.ALambdaS222S1100000_48;
import kotlin.jvm.internal.ALambdaS321S0300000_48;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class LigoEventProcessPluginV3 extends AbsLigoEventProcessPlugin {
    public final List<EventDefineDsl> LJI;
    public final EventProcessRangeDsl LJII;
    public final LigoDecisionDsl LJIIIIZZ;
    public final LigoDecisionSchedulerDsl LJIIIZ;
    public final List<DecisionParamsPatternDsl> LJIIJ;
    public final List<EventPatternDsl> LJIIJJI;
    public final boolean LJIIL;
    public final CopyOnWriteArrayList<C2239001CdT> LJIILIIL;
    public final ConcurrentHashMap<String, Integer> LJIILJJIL;
    public final Lazy LJIILL;

    public final synchronized void LJI() {
        this.LJIILIIL.clear();
        this.LJIILJJIL.clear();
    }

    public final synchronized boolean LIZLLL() {
        List<EventPatternDsl> list = this.LJIIJJI;
        if (list == null || list.isEmpty()) {
            return false;
        }
        if (this.LJIILIIL.isEmpty()) {
            return false;
        }
        Iterator<T> it = this.LJIIJJI.iterator();
        while (it.hasNext()) {
            if (LJ(((EventPatternDsl) it.next()).getNodes())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.shopping.ligo.strategy.eventprocess.plugin.AbsLigoEventProcessPlugin
    public final List<String> LIZIZ() {
        ArrayList arrayList = new ArrayList();
        List<EventDefineDsl> list = this.LJI;
        if (list != null) {
            for (EventDefineDsl eventDefineDsl : list) {
                String eventName = eventDefineDsl.getEventName();
                if (eventName != null && eventName.length() != 0) {
                    arrayList.add(eventName);
                } else {
                    List<String> eventNameList = eventDefineDsl.getEventNameList();
                    if (eventNameList != null) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : eventNameList) {
                            if (((String) obj).length() > 0) {
                                arrayList2.add(obj);
                            }
                        }
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(it.next());
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public final synchronized void LJII() {
        boolean z;
        List<String> start;
        EventProcessRangeDsl eventProcessRangeDsl = this.LJII;
        if (eventProcessRangeDsl == null || eventProcessRangeDsl.getType() != 3) {
            z = false;
        } else {
            z = true;
        }
        C2239001CdT c2239001CdT = null;
        if (z) {
            CopyOnWriteArrayList<C2239001CdT> copyOnWriteArrayList = this.LJIILIIL;
            ListIterator<C2239001CdT> listIterator = copyOnWriteArrayList.listIterator(copyOnWriteArrayList.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    break;
                }
                C2239001CdT c2239001CdTPrevious = listIterator.previous();
                C2239001CdT c2239001CdT2 = c2239001CdTPrevious;
                EventRangeDsl eventRange = this.LJII.getEventRange();
                if (eventRange != null && (start = eventRange.getStart()) != null && start.contains(c2239001CdT2.LIZ)) {
                    c2239001CdT = c2239001CdTPrevious;
                    break;
                }
            }
            c2239001CdT = c2239001CdT;
        }
        LJI();
        if (c2239001CdT != null) {
            LIZJ(c2239001CdT);
        }
    }

    public final synchronized void LIZJ(C2239001CdT c2239001CdT) {
        int iIntValue;
        this.LJIILIIL.add(c2239001CdT);
        Integer num = this.LJIILJJIL.get(c2239001CdT.LIZ);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        this.LJIILJJIL.put(c2239001CdT.LIZ, Integer.valueOf(iIntValue + 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00aa, code lost:
    
        r4 = r4 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ac, code lost:
    
        if (r4 < 0) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ae, code lost:
    
        r3 = r3 - 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJ(java.util.List<com.bytedance.android.shopping.api.ligo.strategy.eventprocess.rule.EventNodePatternDsl> r10) {
        /*
            r9 = this;
            r8 = 0
            r5 = 1
            if (r10 == 0) goto Lb7
            boolean r0 = r10.isEmpty()
            if (r0 != 0) goto Lb7
            java.util.concurrent.CopyOnWriteArrayList<X.1CdT> r0 = r9.LJIILIIL
            int r4 = r0.size()
            int r4 = r4 - r5
            int r3 = r10.size()
            int r3 = r3 - r5
        L16:
            r2 = -1
            if (r2 >= r3) goto Lb6
            java.lang.Object r6 = r10.get(r3)
            com.bytedance.android.shopping.api.ligo.strategy.eventprocess.rule.EventNodePatternDsl r6 = (com.bytedance.android.shopping.api.ligo.strategy.eventprocess.rule.EventNodePatternDsl) r6
            if (r4 < 0) goto Lb5
            java.util.concurrent.CopyOnWriteArrayList<X.1CdT> r0 = r9.LJIILIIL
            int r0 = r0.size()
            if (r4 >= r0) goto Lb5
            java.util.concurrent.CopyOnWriteArrayList<X.1CdT> r0 = r9.LJIILIIL
            java.lang.Object r7 = r0.get(r4)
            X.1CdT r7 = (X.C2239001CdT) r7
            java.lang.String r0 = r6.getToken()
            java.lang.String r1 = com.bytedance.android.ec.core.utils.StringUtilsKt.takeIfNotEmpty(r0)
            if (r1 == 0) goto Lb5
            java.lang.String r0 = r7.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lb5
            java.lang.String r6 = r6.getRestrict()
            if (r6 == 0) goto L6f
            int r0 = r6.length()
            if (r0 == 0) goto L6f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            kotlin.Lazy r0 = r9.LJIILL
            java.lang.Object r1 = r0.getValue()
            com.bytedance.expressecom.ExprRunner r1 = (com.bytedance.expressecom.ExprRunner) r1
            X.1CdU r0 = new X.1CdU
            r0.<init>()
            com.bytedance.ruler.baseecom.models.ExprResponse r0 = r1.execute(r6, r0)
            java.lang.Object r1 = r0.getResult()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lb5
        L6f:
            java.lang.Object r0 = r10.get(r3)
            com.bytedance.android.shopping.api.ligo.strategy.eventprocess.rule.EventNodePatternDsl r0 = (com.bytedance.android.shopping.api.ligo.strategy.eventprocess.rule.EventNodePatternDsl) r0
            java.lang.String r1 = r0.getToken()
            if (r1 == 0) goto L8b
            int r0 = r1.length()
            if (r0 == 0) goto L8b
            if (r4 < 0) goto L8b
            java.util.concurrent.CopyOnWriteArrayList<X.1CdT> r0 = r9.LJIILIIL
            int r0 = r0.size()
            if (r4 < r0) goto L8e
        L8b:
            return r8
        L8c:
            if (r2 >= r4) goto L8b
        L8e:
            java.util.concurrent.CopyOnWriteArrayList<X.1CdT> r0 = r9.LJIILIIL
            java.lang.Object r0 = r0.get(r4)
            X.1CdT r0 = (X.C2239001CdT) r0
            java.lang.String r0 = r0.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto Lb2
            java.util.concurrent.CopyOnWriteArrayList<X.1CdT> r0 = r9.LJIILIIL
            java.lang.Object r0 = r0.get(r4)
            X.1CdT r0 = (X.C2239001CdT) r0
            int r0 = r0.LIZJ
            if (r0 != r5) goto Lb2
            int r4 = r4 + (-1)
            if (r4 < 0) goto L8b
            int r3 = r3 + (-1)
            goto L16
        Lb2:
            int r4 = r4 + (-1)
            goto L8c
        Lb5:
            return r8
        Lb6:
            return r5
        Lb7:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.ligo.strategy.eventprocess.plugin.LigoEventProcessPluginV3.LJ(java.util.List):boolean");
    }

    public final boolean LJFF(C2239001CdT c2239001CdT) {
        EventRangeDsl eventRange;
        List<String> start;
        EventRangeDsl eventRange2;
        List<String> end;
        EventProcessRangeDsl eventProcessRangeDsl = this.LJII;
        if (eventProcessRangeDsl == null) {
            return false;
        }
        int type = eventProcessRangeDsl.getType();
        if (type != 1) {
            if (type != 2) {
                if (type != 3 || (eventRange = this.LJII.getEventRange()) == null || (start = eventRange.getStart()) == null || (eventRange2 = this.LJII.getEventRange()) == null || (end = eventRange2.getEnd()) == null) {
                    return false;
                }
                if (start.contains(c2239001CdT.LIZ)) {
                    return true;
                }
                if (end.contains(c2239001CdT.LIZ)) {
                    return false;
                }
                return !this.LJIILIIL.isEmpty();
            }
            if (this.LJIILIIL.isEmpty()) {
                return true;
            }
            if (c2239001CdT.LIZIZ - this.LJIILIIL.get(0).LIZIZ > this.LJII.getTimeRange() * 1000) {
                return false;
            }
            return true;
        }
        if (this.LJIILIIL.size() + 1 > this.LJII.getSampleRange()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.shopping.ligo.strategy.eventprocess.plugin.AbsLigoEventProcessPlugin
    public void onEvent(final String eventName, final JSONObject params) throws JSONException {
        int i;
        LigoDecisionDsl ligoDecisionDsl;
        String strTakeIfNotEmpty;
        String strTakeIfNotEmpty2;
        List<String> eventNameList;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.LJIIIIZZ == null) {
            return;
        }
        List<EventDefineDsl> list = this.LJI;
        String str = null;
        if (list != null) {
            for (EventDefineDsl eventDefineDsl : list) {
                if (Intrinsics.areEqual(eventDefineDsl.getEventName(), eventName) || ((eventNameList = eventDefineDsl.getEventNameList()) != null && eventNameList.contains(eventName))) {
                    String paramPattern = eventDefineDsl.getParamPattern();
                    if (paramPattern == null || paramPattern.length() == 0 || Intrinsics.areEqual(((ExprRunner) this.LJIILL.getValue()).execute(paramPattern, new IEnv() { // from class: X.1CdW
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
                        final String eventToken = eventDefineDsl.getEventToken();
                        if (eventToken != null) {
                            synchronized (this) {
                                C2239001CdT c2239001CdT = (C2239001CdT) CollectionsKt___CollectionsKt.lastOrNull((List) this.LJIILIIL);
                                if (c2239001CdT != null) {
                                    str = c2239001CdT.LIZ;
                                }
                                if (Intrinsics.areEqual(str, eventToken)) {
                                    i = c2239001CdT.LIZJ + 1;
                                } else {
                                    i = 1;
                                }
                                C2239001CdT c2239001CdT2 = new C2239001CdT(eventToken, System.currentTimeMillis(), i);
                                if (LJFF(c2239001CdT2)) {
                                    LIZJ(c2239001CdT2);
                                    C1880990ywI.LIZ(new ALambdaS222S1100000_48(eventToken, this, 1));
                                } else {
                                    LJI();
                                    C1880990ywI.LIZ(new ALambdaS222S1100000_48(eventToken, this, 2));
                                }
                            }
                            if (LIZLLL()) {
                                List<DecisionParamsPatternDsl> list2 = this.LJIIJ;
                                if (list2 != null && !list2.isEmpty()) {
                                    List<DecisionParamsPatternDsl> list3 = this.LJIIJ;
                                    JSONObject jSONObject = new JSONObject();
                                    for (DecisionParamsPatternDsl decisionParamsPatternDsl : list3) {
                                        if (decisionParamsPatternDsl != null && (strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(decisionParamsPatternDsl.getKey())) != null && (strTakeIfNotEmpty2 = StringUtilsKt.takeIfNotEmpty(decisionParamsPatternDsl.getValuePattern())) != null) {
                                            Object result = ((ExprRunner) this.LJIILL.getValue()).execute(strTakeIfNotEmpty2, new IEnv(eventToken, eventName, params) { // from class: X.1ISl
                                                public final C2387741ISj LIZ;

                                                @Override // com.bytedance.expressecom.IEnv
                                                public final Object getValue(String key) {
                                                    Intrinsics.checkNotNullParameter(key, "key");
                                                    return null;
                                                }

                                                @Override // com.bytedance.expressecom.IEnv
                                                public final IExprContext getExprContext() {
                                                    return this.LIZ;
                                                }

                                                @Override // com.bytedance.expressecom.IEnv
                                                public final Func getFunc(String key) {
                                                    Intrinsics.checkNotNullParameter(key, "key");
                                                    int iHashCode = key.hashCode();
                                                    if (iHashCode != -1454297149) {
                                                        if (iHashCode != 1892557697) {
                                                            if (iHashCode == 2034187516 && key.equals("matchedEventParams")) {
                                                                return new ConstFunc() { // from class: X.1ISk
                                                                    @Override // com.bytedance.ruler.baseecom.interfaces.Func
                                                                    public final Object execute(IExprContext iExprContext, List<? extends Object> list4) throws ExprException {
                                                                        C2387741ISj c2387741ISj;
                                                                        JSONObject jSONObject2;
                                                                        String str2;
                                                                        if (list4 != null && list4.size() == 1) {
                                                                            if ((iExprContext instanceof C2387741ISj) && (c2387741ISj = (C2387741ISj) iExprContext) != null && (jSONObject2 = c2387741ISj.LIZJ) != null) {
                                                                                Object obj = list4.get(0);
                                                                                if (obj instanceof String) {
                                                                                    str2 = (String) obj;
                                                                                } else {
                                                                                    str2 = null;
                                                                                }
                                                                                String strTakeIfNotEmpty3 = StringUtilsKt.takeIfNotEmpty(str2);
                                                                                if (strTakeIfNotEmpty3 != null) {
                                                                                    return jSONObject2.get(strTakeIfNotEmpty3);
                                                                                }
                                                                            }
                                                                            return null;
                                                                        }
                                                                        throw new ExprException(105, "params error");
                                                                    }
                                                                };
                                                            }
                                                            return null;
                                                        }
                                                        if (key.equals("matchedEventName")) {
                                                            return new ConstFunc() { // from class: X.1ISm
                                                                @Override // com.bytedance.ruler.baseecom.interfaces.Func
                                                                public final Object execute(IExprContext iExprContext, List<? extends Object> list4) {
                                                                    C2387741ISj c2387741ISj;
                                                                    if (!(iExprContext instanceof C2387741ISj) || (c2387741ISj = (C2387741ISj) iExprContext) == null) {
                                                                        return null;
                                                                    }
                                                                    return c2387741ISj.LIZIZ;
                                                                }
                                                            };
                                                        }
                                                        return null;
                                                    }
                                                    if (key.equals("matchedEventToken")) {
                                                        return new ConstFunc() { // from class: X.1ISn
                                                            @Override // com.bytedance.ruler.baseecom.interfaces.Func
                                                            public final Object execute(IExprContext iExprContext, List<? extends Object> list4) {
                                                                C2387741ISj c2387741ISj;
                                                                if (!(iExprContext instanceof C2387741ISj) || (c2387741ISj = (C2387741ISj) iExprContext) == null) {
                                                                    return null;
                                                                }
                                                                return c2387741ISj.LIZ;
                                                            }
                                                        };
                                                    }
                                                    return null;
                                                }

                                                {
                                                    this.LIZ = new C2387741ISj(eventToken, eventName, params);
                                                }
                                            }).getResult();
                                            jSONObject.put(strTakeIfNotEmpty, result);
                                            C1880990ywI.LIZ(new ALambdaS135S1200000_4(strTakeIfNotEmpty, result, decisionParamsPatternDsl, 2));
                                        }
                                    }
                                    C1880990ywI.LIZ(new ALambdaS321S0300000_48(jSONObject, (JSONObject) this, (LigoEventProcessPluginV3) list3, (List<DecisionParamsPatternDsl>) 1));
                                    String params2 = this.LJIIIIZZ.getParams();
                                    JSONObject jSONObject2 = new JSONObject();
                                    StringExtensionsKt.LIZIZ(jSONObject2, jSONObject);
                                    if (params2 != null) {
                                        try {
                                            StringExtensionsKt.LIZIZ(jSONObject2, new JSONObject(params2));
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.b.a.sh.lig.str.eve7.plu.lig25", "merp", "java/lang/Exception", ProfileManager.VERSION);
                                            ECExceptionMonitor.ensureNotReachHere(e);
                                        }
                                    }
                                    C1880990ywI.LIZ(new ALambdaS832S0100000_1(jSONObject2, 26));
                                    ligoDecisionDsl = new LigoDecisionDsl(this.LJIIIIZZ.getService(), this.LJIIIIZZ.getAction(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                                } else {
                                    ligoDecisionDsl = this.LJIIIIZZ;
                                }
                                if (this.LJIIL) {
                                    AbsLigoEventProcessPlugin.LIZ(this, ligoDecisionDsl, this.LJIIIZ, null, null, 28);
                                    LJII();
                                    return;
                                } else {
                                    AbsLigoEventProcessPlugin.LIZ(this, ligoDecisionDsl, this.LJIIIZ, new ALambdaS879S0100000_48(this, 9), new ALambdaS879S0100000_48(this, 10), 16);
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LigoEventProcessPluginV3(String ruleName, EventProcessRuleDsl.RuleV3 rule, ILigoDecisionHandler decisionHandler) {
        super(ruleName, decisionHandler, true);
        Intrinsics.checkNotNullParameter(ruleName, "ruleName");
        Intrinsics.checkNotNullParameter(rule, "rule");
        Intrinsics.checkNotNullParameter(decisionHandler, "decisionHandler");
        this.LJI = rule.getEventDefine();
        this.LJII = rule.getWithin();
        this.LJIIIIZZ = rule.getDecision();
        this.LJIIIZ = rule.getScheduler();
        this.LJIIJ = rule.getDecisionParamsPattern();
        this.LJIIJJI = rule.getEventPatternList();
        this.LJIIL = rule.getInstantMatch();
        this.LJIILIIL = new CopyOnWriteArrayList<>();
        this.LJIILJJIL = new ConcurrentHashMap<>();
        this.LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(7));
    }
}
