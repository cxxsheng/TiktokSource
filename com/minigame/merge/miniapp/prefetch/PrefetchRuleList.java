package com.minigame.merge.miniapp.prefetch;

import X.C0JT5;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class PrefetchRuleList {
    public static final /* synthetic */ int LIZJ = 0;
    public final List<C0JT5> LIZ;
    public final Lazy LIZIZ;

    public final void LIZ() {
        synchronized (this.LIZ) {
            Iterator<C0JT5> it = this.LIZ.iterator();
            while (it.hasNext()) {
                if (it.next().LJFF == null) {
                    it.remove();
                }
            }
        }
    }

    public PrefetchRuleList(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        List<C0JT5> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(ArrayList<PrefetchRule>())");
        this.LIZ = listSynchronizedList;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(354));
    }
}
