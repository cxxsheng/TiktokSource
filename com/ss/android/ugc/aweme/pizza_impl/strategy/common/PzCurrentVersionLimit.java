package com.ss.android.ugc.aweme.pizza_impl.strategy.common;

import X.C1790200wZr;
import X.C1790480waJ;
import X.C8334037h;
import X.InterfaceC1790640waZ;
import X.InterfaceC1790820war;
import X.InterfaceC1790950wb4;
import com.ss.android.ugc.aweme.pizza_impl.keva.PzKevaManager;
import com.ss.android.ugc.aweme.pizza_impl.setting.PizzaStrategyVerifyOptimizeAB;
import com.ss.ttm.player.MediaPlayer;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes30.dex */
public final class PzCurrentVersionLimit implements InterfaceC1790640waZ {
    public String LIZ;
    public String LIZIZ;
    public int LIZJ = 2;
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS318S0000000_20.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
    public final PzCurrentVersionLimit$componentLifeCycleObserver$1 LJ = new InterfaceC1790820war() { // from class: com.ss.android.ugc.aweme.pizza_impl.strategy.common.PzCurrentVersionLimit$componentLifeCycleObserver$1
        @Override // X.InterfaceC1790820war
        public final void LIZ(InterfaceC1790950wb4 component, String curState, String beforeState) {
            Intrinsics.checkNotNullParameter(component, "component");
            Intrinsics.checkNotNullParameter(curState, "curState");
            Intrinsics.checkNotNullParameter(beforeState, "beforeState");
            if (!Intrinsics.areEqual(curState, beforeState) && Intrinsics.areEqual(curState, "show")) {
                C8334037h c8334037h = PizzaStrategyVerifyOptimizeAB.LIZ;
                if (PizzaStrategyVerifyOptimizeAB.LIZIZ(this.LIZ.LIZIZ)) {
                    List<String> listLIZJ = component.LIZJ();
                    if (listLIZJ != null && CollectionsKt___CollectionsKt.contains(listLIZJ, this.LIZ.LIZ)) {
                        Lazy lazy = PzKevaManager.LIZ;
                        PzKevaManager.LIZIZ(component.id());
                        return;
                    }
                    return;
                }
                if (!((Map) this.LIZ.LIZLLL.getValue()).containsKey(component)) {
                    return;
                }
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new PzCurrentVersionLimit$componentLifeCycleObserver$1$onChanged$1(this.LIZ, component, null), 3, null);
            }
        }
    };

    @Override // X.InterfaceC1790810waq
    public final boolean LJI() {
        return false;
    }

    @Override // X.InterfaceC1790810waq
    public final void LIZJ(C1790480waJ model) {
        Object obj;
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model.LIZJ();
        this.LIZIZ = model.LJ();
        Map<Object, Object> mapLIZ = model.LIZ();
        if (mapLIZ != null) {
            obj = mapLIZ.get("count_limit");
        } else {
            obj = null;
        }
        this.LIZJ = C1790200wZr.LIZ(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ab  */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object] */
    @Override // X.InterfaceC1790640waZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(X.InterfaceC1791130wbM r8, X.InterfaceC1790950wb4 r9) {
        /*
            r7 = this;
            java.lang.String r0 = "pzEngine"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "component"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            int r0 = r7.LIZJ
            r6 = 1
            if (r0 > 0) goto L10
            return r6
        L10:
            com.ss.android.ugc.aweme.pizza_impl.strategy.common.PzCurrentVersionLimit$componentLifeCycleObserver$1 r0 = r7.LJ
            r8.LJIIIZ(r0)
            X.037h r0 = com.ss.android.ugc.aweme.pizza_impl.setting.PizzaStrategyVerifyOptimizeAB.LIZ
            java.lang.String r0 = r7.LIZIZ
            boolean r0 = com.ss.android.ugc.aweme.pizza_impl.setting.PizzaStrategyVerifyOptimizeAB.LIZIZ(r0)
            if (r0 == 0) goto L51
            java.lang.String r0 = r7.LIZ
            r9.LJI(r0)
        L24:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.pizza_impl.keva.PzKevaManager.LIZ
            java.lang.String r2 = r9.id()
            java.lang.String r0 = "componentId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "key_pz_current_version_show_times_"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.keva.Keva r1 = com.ss.android.ugc.aweme.pizza_impl.keva.PzKevaManager.LIZ()
            java.lang.String r0 = "<get-keva>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = ""
            java.lang.String r5 = r1.getString(r2, r0)
            if (r5 == 0) goto Lab
            goto L66
        L51:
            kotlin.Lazy r0 = r7.LIZLLL
            java.lang.Object r1 = r0.getValue()
            java.util.Map r1 = (java.util.Map) r1
            java.lang.String r0 = "<get-needRecordMap>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = r9.id()
            r1.put(r9, r0)
            goto L24
        L66:
            boolean r0 = kotlin.text.StringsKt.isBlank(r5)     // Catch: java.lang.Exception -> L7e
            if (r0 != 0) goto Lab
            X.0wbD r0 = new X.0wbD     // Catch: java.lang.Exception -> L7e
            r0.<init>()     // Catch: java.lang.Exception -> L7e
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Exception -> L7e
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Exception -> L7e
            java.lang.Object r5 = r1.fromJson(r5, r0)     // Catch: java.lang.Exception -> L7e
            goto Lac
        L7e:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.piz.kev.pzk"
            java.lang.String r0 = "gcuveudistim1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "can not read or parse data to "
            r1.<init>(r0)
            java.lang.Class<X.0IQy> r0 = X.C470650IQy.class
            java.lang.String r0 = r0.getSimpleName()
            r1.append(r0)
            java.lang.String r0 = ", content="
            r1.append(r0)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = "CommonKevaUtils"
            com.ss.android.agilelogger.ALog.w(r0, r1, r4)
        Lab:
            r5 = 0
        Lac:
            X.0IQy r5 = (X.C470650IQy) r5
            if (r5 == 0) goto Lc4
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            long r3 = r0.getUpdateVersionCode()
            long r1 = r5.LIZ
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto Lc4
            int r1 = r5.LIZIZ
        Lbe:
            int r0 = r7.LIZJ
            if (r1 < r0) goto Lc3
            r6 = 0
        Lc3:
            return r6
        Lc4:
            r1 = 0
            goto Lbe
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pizza_impl.strategy.common.PzCurrentVersionLimit.LIZIZ(X.0wbM, X.0wb4):boolean");
    }
}
