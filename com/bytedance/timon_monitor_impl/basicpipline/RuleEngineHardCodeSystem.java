package com.bytedance.timon_monitor_impl.basicpipline;

import O.O;
import X.C0ITF;
import X.C1246130iQK;
import X.C1246420iQn;
import X.C1246450iQq;
import X.C719402kf;
import X.C722102l6;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import com.bytedance.timon.ruler.adapter.impl.IRulerBusinessService;
import com.bytedance.timonbase.TMInjection;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class RuleEngineHardCodeSystem implements TimonSystem {
    public static final RuleEngineHardCodeSystem LIZLLL = new RuleEngineHardCodeSystem();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(348));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(349));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(350));

    public static IRulerBusinessService LIZ() {
        return (IRulerBusinessService) LIZJ.getValue();
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final String name() {
        return "RuleEngineHardCodeSystem";
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean postInvoke(TimonEntity timonEntity) {
        C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C1246130iQK.class);
        C0ITF c0itf = null;
        if (!(c0itfLIZIZ instanceof C1246130iQK)) {
            c0itfLIZIZ = null;
        }
        C1246130iQK c1246130iQK = (C1246130iQK) c0itfLIZIZ;
        if (c1246130iQK != null) {
            c1246130iQK.LIZ();
        }
        if (LIZ() == null) {
            return false;
        }
        C0ITF c0itfLIZIZ2 = timonEntity.LIZIZ(C1246130iQK.class);
        if (!(c0itfLIZIZ2 instanceof C1246130iQK)) {
            c0itfLIZIZ2 = null;
        }
        C1246130iQK c1246130iQK2 = (C1246130iQK) c0itfLIZIZ2;
        if (c1246130iQK2 != null) {
            c1246130iQK2.LIZ();
        }
        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C1246420iQn.class);
        if (c0itfLIZLLL != null) {
            C1246420iQn c1246420iQn = (C1246420iQn) c0itfLIZLLL;
            C722102l6 c722102l6LIZLLL = LIZ().LIZLLL(c1246420iQn.LIZ());
            C719402kf c719402kfLIZIZ = LIZIZ(timonEntity, c1246420iQn.b, false, c722102l6LIZLLL, c1246420iQn.i);
            if (c719402kfLIZIZ == null) {
                return false;
            }
            C0ITF c0itfLIZIZ3 = timonEntity.LIZIZ(C1246450iQq.class);
            if (c0itfLIZIZ3 instanceof C1246450iQq) {
                c0itf = c0itfLIZIZ3;
            }
            C1246450iQq c1246450iQq = (C1246450iQq) c0itf;
            if (c1246450iQq != null) {
                c1246450iQq.h = "SensitiveApiException";
                Set<String> set = c1246450iQq.i;
                if (set != null) {
                    String json = GsonProtectorUtils.toJson(TMInjection.LIZ(), c719402kfLIZIZ);
                    Intrinsics.checkExpressionValueIsNotNull(json, "TMInjection.gson.toJson(ruleModel)");
                    set.add(json);
                }
                List<String> list = c1246450iQq.j;
                if (list != null) {
                    list.addAll(c722102l6LIZLLL.LJFF);
                }
            }
            return true;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.timon_monitor_api.pipeline.RuleValidateParams");
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean preInvoke(TimonEntity timonEntity) {
        C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C1246130iQK.class);
        String strC = null;
        if (!(c0itfLIZIZ instanceof C1246130iQK)) {
            c0itfLIZIZ = null;
        }
        C1246130iQK c1246130iQK = (C1246130iQK) c0itfLIZIZ;
        if (c1246130iQK != null) {
            c1246130iQK.LIZ();
        }
        if (LIZ() == null) {
            return false;
        }
        C0ITF c0itfLIZIZ2 = timonEntity.LIZIZ(C1246130iQK.class);
        if (!(c0itfLIZIZ2 instanceof C1246130iQK)) {
            c0itfLIZIZ2 = null;
        }
        C1246130iQK c1246130iQK2 = (C1246130iQK) c0itfLIZIZ2;
        if (c1246130iQK2 != null) {
            c1246130iQK2.LIZ();
        }
        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C1246420iQn.class);
        if (c0itfLIZLLL != null) {
            C1246420iQn c1246420iQn = (C1246420iQn) c0itfLIZLLL;
            C722102l6 c722102l6LIZLLL = LIZ().LIZLLL(c1246420iQn.LIZ());
            C719402kf c719402kfLIZIZ = LIZIZ(timonEntity, c1246420iQn.b, true, c722102l6LIZLLL, c1246420iQn.i);
            if (c719402kfLIZIZ == null) {
                return false;
            }
            Throwable th = new Throwable("SensitiveApiInterceptException");
            C0ITF c0itfLIZLLL2 = timonEntity.LIZLLL(C1246130iQK.class);
            if (c0itfLIZLLL2 != null) {
                C1246130iQK c1246130iQK3 = (C1246130iQK) c0itfLIZLLL2;
                String str = c1246130iQK3.c;
                if (str != null) {
                    new StringBuilder();
                    String strSubstring = str.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, '/', 0, false, 6, (Object) null) + 1, str.length());
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    strC = O.C(strSubstring, "_", c1246130iQK3.d, "_Detected");
                }
                String strC2 = O.C("PnS-", c1246420iQn.c);
                Thread threadCurrentThread = ThreadMethodProxy.currentThread();
                Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
                String name = threadCurrentThread.getName();
                Intrinsics.checkExpressionValueIsNotNull(name, "Thread.currentThread().name");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                String json = GsonProtectorUtils.toJson(TMInjection.LIZ(), c719402kfLIZIZ);
                Intrinsics.checkExpressionValueIsNotNull(json, "TMInjection.gson.toJson(ruleModel)");
                Set setMutableSetOf = SetsKt__SetsKt.mutableSetOf(json);
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) c722102l6LIZLLL.LJFF);
                if (strC == null) {
                    strC = "";
                }
                timonEntity.LIZ(C1246450iQq.class, new C1246450iQq(th, strC2, name, linkedHashMap, linkedHashMap2, strC, "SensitiveApiInterceptException", setMutableSetOf, mutableList, 32));
                return true;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiCallInfo");
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.timon_monitor_api.pipeline.RuleValidateParams");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C719402kf LIZIZ(com.bytedance.timon.pipeline.TimonEntity r11, int r12, boolean r13, X.C722102l6 r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon_monitor_impl.basicpipline.RuleEngineHardCodeSystem.LIZIZ(com.bytedance.timon.pipeline.TimonEntity, int, boolean, X.02l6, java.lang.String):X.02kf");
    }
}
