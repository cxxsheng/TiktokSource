package com.bytedance.locallife.pdp.mob;

import X.C1907120zcR;
import Y.AObserverS267S0100000_37;
import com.bytedance.locallife.dito.core.AbsDitoPlugin;
import com.bytedance.locallife.dito.core.viewmodel.DitoDataCenter;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class GoodsDetailNoActionPlugin extends AbsDitoPlugin {
    public final Function0<HashMap<String, String>> d;
    public final Function1<String, Unit> e;
    public final Lazy f;
    public C1907120zcR g;

    @Override // com.bytedance.locallife.dito.core.AbsDitoPlugin
    public final void LJII() {
        super.LJII();
        DitoDataCenter ditoDataCenter = LJI().g;
        ditoDataCenter.LJJLIL().observeForever(new AObserverS267S0100000_37(this, 105));
        ditoDataCenter.LJJLIIIIJ().observeForever(new AObserverS267S0100000_37(this, 106));
        ditoDataCenter.LJJ().observeForever(new AObserverS267S0100000_37(this, 107));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GoodsDetailNoActionPlugin(Function0<? extends HashMap<String, String>> getMobData, Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(getMobData, "getMobData");
        this.d = getMobData;
        this.e = function1;
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(254));
    }
}
