package com.bytedance.locallife.aweme.groupon.guesslike.perf.exp;

import X.C967650bBA;
import X.C969100bDV;
import X.C986290bfE;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;

/* loaded from: classes17.dex */
public final class LifeMallPreRenderExp {
    public static final C969100bDV<LifeMallPreRenderExp> LJIILIIL = new C969100bDV<>(AFLambdaS381S0000000_23.get$arr$(93));
    public final String LIZ;
    public final Lazy LIZIZ;
    public final Map<C986290bfE, Integer> LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public List<C986290bfE> LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Strategy {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Strategy[] $VALUES;
        public static final Strategy IDLE_HIT;
        public static final Strategy SCROLL_HIT;

        public static EnumEntries<Strategy> getEntries() {
            return $ENTRIES;
        }

        public static Strategy[] values() {
            return (Strategy[]) $VALUES.clone();
        }

        static {
            Strategy strategy = new Strategy("IDLE_HIT", 0);
            IDLE_HIT = strategy;
            Strategy strategy2 = new Strategy("SCROLL_HIT", 1);
            SCROLL_HIT = strategy2;
            Strategy[] strategyArr = {strategy, strategy2};
            $VALUES = strategyArr;
            $ENTRIES = EnumEntriesKt.enumEntries(strategyArr);
        }

        public static Strategy valueOf(String str) {
            return (Strategy) Enum.valueOf(Strategy.class, str);
        }

        public Strategy(String str, int i) {
        }
    }

    public final C967650bBA LIZ() {
        return (C967650bBA) this.LIZIZ.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x012f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LifeMallPreRenderExp(java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.guesslike.perf.exp.LifeMallPreRenderExp.<init>(java.lang.String):void");
    }
}
