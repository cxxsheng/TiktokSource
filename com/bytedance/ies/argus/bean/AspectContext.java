package com.bytedance.ies.argus.bean;

import X.AbstractC1522570pcC;
import X.AbstractC1523690pe0;
import X.C1523330pdQ;
import X.C1524000peV;
import X.C1524030peY;
import X.C1524070pec;
import X.C1524110peg;
import X.C1524190peo;
import X.InterfaceC1524380pf7;
import com.bytedance.ies.argus.api.params.BaseAspectParams;
import com.bytedance.ies.argus.strategy.a;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AspectContext<PARAMS extends BaseAspectParams<REWRITE_PAYLOAD>, REWRITE_PAYLOAD extends com.bytedance.ies.argus.strategy.a> {
    public final InterfaceC1524380pf7 LIZ;
    public final PARAMS LIZIZ;
    public C1524000peV LIZJ;
    public final Lazy LIZLLL;
    public boolean LJ;
    public final C1524030peY<REWRITE_PAYLOAD> LJFF;
    public AbstractC1522570pcC<?> LJI;
    public final ConcurrentHashMap<String, long[]> LJII;
    public final List<Pair<String, String>> LJIIIIZZ;
    public final List<Pair<String, String>> LJIIIZ;
    public final C1523330pdQ LJIIJ;

    public static final class Companion {

        public enum TraceStage {
            START,
            END
        }

        public enum TraceType {
            CALCULATE("cal"),
            PLUGIN_VERIFY("plugin"),
            INNER_ASPECT_VERIFY("inner_total"),
            ASPECT_VERIFY("total"),
            SERVICE_VERIFY("service");

            public final String metricPrefix;

            public final String getMetricPrefix() {
                return this.metricPrefix;
            }

            TraceType(String str) {
                this.metricPrefix = str;
            }
        }
    }

    public final String LIZ() {
        String str;
        String str2;
        AbstractC1522570pcC<?> abstractC1522570pcC = this.LJI;
        if (abstractC1522570pcC == null || (str2 = abstractC1522570pcC.LIZIZ) == null) {
            C1524000peV c1524000peV = this.LIZJ;
            if (c1524000peV == null || (str = c1524000peV.LIZIZ) == null) {
                return "host";
            }
            return str;
        }
        return str2;
    }

    public final C1524030peY<REWRITE_PAYLOAD> LIZIZ() {
        AspectConfigItem aspectConfigItem;
        Integer numValueOf;
        Integer numValueOf2;
        AspectConfigItem aspectConfigItem2;
        AspectConfigItem aspectConfigItem3;
        C1524110peg c1524110peg = (C1524110peg) this.LIZLLL.getValue();
        if (c1524110peg != null) {
            aspectConfigItem = c1524110peg.LIZIZ;
        } else {
            aspectConfigItem = null;
        }
        if (aspectConfigItem == null) {
            C1524030peY<REWRITE_PAYLOAD> c1524030peY = new C1524030peY<>(null, 3);
            C1524030peY.LJFF(c1524030peY, ArgusCommonVerifyReason.ASPECT_CONFIG_IS_NULL, null, 6);
            return c1524030peY;
        }
        C1524110peg c1524110peg2 = (C1524110peg) this.LIZLLL.getValue();
        if (c1524110peg2 != null && (aspectConfigItem3 = c1524110peg2.LIZIZ) != null) {
            numValueOf = Integer.valueOf(aspectConfigItem3.LIZJ());
        } else {
            numValueOf = null;
        }
        if (new C1524190peo(numValueOf).LIZIZ) {
            return this.LJFF;
        }
        C1524110peg c1524110peg3 = (C1524110peg) this.LIZLLL.getValue();
        if (c1524110peg3 != null && (aspectConfigItem2 = c1524110peg3.LIZIZ) != null) {
            numValueOf2 = Integer.valueOf(aspectConfigItem2.LIZJ());
        } else {
            numValueOf2 = null;
        }
        if (new C1524190peo(numValueOf2).LIZJ) {
            C1524030peY<REWRITE_PAYLOAD> c1524030peY2 = new C1524030peY<>(null, 3);
            C1524030peY.LJFF(c1524030peY2, ArgusCommonVerifyReason.ASPECT_IS_REPORT_ONLY, null, 6);
            return c1524030peY2;
        }
        C1524030peY<REWRITE_PAYLOAD> c1524030peY3 = new C1524030peY<>(null, 3);
        C1524030peY.LJFF(c1524030peY3, ArgusCommonVerifyReason.ASPECT_IS_OFF, null, 6);
        return c1524030peY3;
    }

    public final class a {
        public final C1524190peo LIZ;
        public final C1524030peY<REWRITE_PAYLOAD> LIZIZ;
        public final /* synthetic */ AspectContext<PARAMS, REWRITE_PAYLOAD> LIZJ;

        public a(AspectContext aspectContext, C1524190peo mode) {
            C1524030peY<REWRITE_PAYLOAD> c1524030peY;
            Intrinsics.checkNotNullParameter(mode, "mode");
            this.LIZJ = aspectContext;
            this.LIZ = mode;
            if (mode.LIZIZ) {
                c1524030peY = aspectContext.LJFF;
            } else {
                c1524030peY = new C1524030peY<>(aspectContext.LIZIZ.LJI(), 2);
            }
            this.LIZIZ = c1524030peY;
        }
    }

    public AspectContext(InterfaceC1524380pf7 callingAspect, PARAMS callerParams) {
        Intrinsics.checkNotNullParameter(callingAspect, "callingAspect");
        Intrinsics.checkNotNullParameter(callerParams, "callerParams");
        this.LIZ = callingAspect;
        this.LIZIZ = callerParams;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, (AspectContext<?, ?>) 171));
        this.LJFF = new C1524030peY<>((AbstractC1523690pe0) callerParams.LIZ.getValue(), 2);
        this.LJII = new ConcurrentHashMap<>();
        this.LJIIIIZZ = new ArrayList();
        this.LJIIIZ = new ArrayList();
        LIZJ(Companion.TraceType.ASPECT_VERIFY, Companion.TraceStage.START, null);
        this.LJIIJ = new C1523330pdQ(0);
    }

    public final void LIZLLL(String strategyKey, String result, C1524190peo mode) {
        List<Pair<String, String>> list;
        Intrinsics.checkNotNullParameter(strategyKey, "strategyKey");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (mode.LIZIZ) {
            list = this.LJIIIIZZ;
        } else {
            list = this.LJIIIZ;
        }
        Pair pair = (Pair) CollectionsKt___CollectionsKt.lastOrNull((List) list);
        if (pair == null || !Intrinsics.areEqual(pair.getSecond(), result)) {
            list.add(new Pair<>(strategyKey, result));
        }
    }

    public final void LIZJ(Companion.TraceType stage, Companion.TraceStage stageType, String str) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(stageType, "stageType");
        String metricPrefix = stage.getMetricPrefix();
        int i = C1524070pec.LIZ[stage.ordinal()];
        if (i != 1 && i != 2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(metricPrefix);
            sb.append('_');
            sb.append(str);
            metricPrefix = StringBuilderCache.release(sb);
        }
        if (this.LJII.get(metricPrefix) == null) {
            ConcurrentHashMap<String, long[]> concurrentHashMap = this.LJII;
            long[] jArr = new long[2];
            int i2 = 0;
            do {
                jArr[i2] = -1;
                i2++;
            } while (i2 < 2);
            concurrentHashMap.put(metricPrefix, jArr);
        }
        if (stageType == Companion.TraceStage.START) {
            long[] jArr2 = this.LJII.get(metricPrefix);
            if (jArr2 != null) {
                jArr2[0] = System.currentTimeMillis();
                return;
            }
            return;
        }
        long[] jArr3 = this.LJII.get(metricPrefix);
        if (jArr3 == null) {
            return;
        }
        jArr3[1] = System.currentTimeMillis();
    }
}
