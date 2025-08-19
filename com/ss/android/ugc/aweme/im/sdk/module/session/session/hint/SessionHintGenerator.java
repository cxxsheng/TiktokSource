package com.ss.android.ugc.aweme.im.sdk.module.session.session.hint;

import X.AbstractC1859420yNV;
import X.C1859170yN6;
import Y.AObjectS326S0100000_36;
import com.im.platform.PlatformAbility;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS113S0400000_36;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SessionHintGenerator {
    public static final List<Integer> LIZLLL = CollectionsKt__CollectionsKt.mutableListOf(23, 19, 20, 31, 32, 47, 8, 16, 0, 25, 21, 30, 46, 30, 49, 55);
    public static final Lazy<Integer> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(596));
    public final LinkedHashMap<Integer, AbstractC1859420yNV> LIZ = new LinkedHashMap<>();
    public AbstractC1859420yNV LIZIZ;
    public int LIZJ;

    public final AbstractC1859420yNV LIZLLL() {
        AbstractC1859420yNV value;
        LinkedHashMap<Integer, AbstractC1859420yNV> linkedHashMap = this.LIZ;
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator<Map.Entry<Integer, AbstractC1859420yNV>> it = linkedHashMap.entrySet().iterator();
        while (true) {
            if (it.hasNext()) {
                Map.Entry<Integer, AbstractC1859420yNV> next = it.next();
                if (!next.getValue().LIZJ()) {
                    PlatformAbility.LIZIZ.getHostEnv().LJIIJ(next.getValue());
                    value = next.getValue();
                    break;
                }
                arrayList.add(Unit.INSTANCE);
            } else {
                value = null;
                break;
            }
        }
        AbstractC1859420yNV abstractC1859420yNV = value;
        this.LIZIZ = abstractC1859420yNV;
        return abstractC1859420yNV;
    }

    public final void LIZJ(AbstractC1859420yNV abstractC1859420yNV) {
        this.LIZ.put(Integer.valueOf(abstractC1859420yNV.LJ()), abstractC1859420yNV);
    }

    public final void LIZ(AObjectS326S0100000_36 hintGetCallBack) {
        Intrinsics.checkNotNullParameter(hintGetCallBack, "hintGetCallBack");
        this.LIZJ = 0;
        this.LIZIZ = null;
        Iterator<Map.Entry<Integer, AbstractC1859420yNV>> it = this.LIZ.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().LJFF();
        }
        LIZIZ(LIZLLL(), new ALambdaS509S0200000_36(this, (SessionHintGenerator) hintGetCallBack, (Function1<? super C1859170yN6, Unit>) 57));
    }

    public final void LIZIZ(AbstractC1859420yNV abstractC1859420yNV, Function1<? super C1859170yN6, Unit> function1) {
        C1859170yN6 c1859170yN6 = new C1859170yN6();
        if (abstractC1859420yNV == null) {
            function1.invoke(c1859170yN6);
        } else {
            abstractC1859420yNV.LIZIZ(LJ.getValue().intValue(), new ALambdaS113S0400000_36(abstractC1859420yNV, (AbstractC1859420yNV) this, (SessionHintGenerator) function1, (Function1<? super C1859170yN6, Unit>) c1859170yN6, (C1859170yN6) 3));
        }
    }
}
