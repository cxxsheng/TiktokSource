package com.ss.android.ugc.aweme.trade.goods.mob;

import X.C1882530yym;
import X.C1907110zcQ;
import com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoDataCenter;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class GoodsDetailNoActionPlugin extends AbsDitoPlugin {
    public final Function0<HashMap<String, String>> d;
    public final Function1<String, Unit> e;
    public final Lazy f;
    public C1907110zcQ g;

    @Override // com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin
    public final void LJFF() {
        super.LJFF();
        DitoDataCenter ditoDataCenter = LJ().g;
        ditoDataCenter.LJJLIIJ().observeForever(new C1882530yym(new ALambdaS921S0100000_37(this, 590)));
        ditoDataCenter.LJJLI().observeForever(new C1882530yym(new ALambdaS921S0100000_37(this, 591)));
        ditoDataCenter.LJJ().observeForever(new C1882530yym(new ALambdaS921S0100000_37(this, 592)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GoodsDetailNoActionPlugin(Function0<? extends HashMap<String, String>> getMobData, Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(getMobData, "getMobData");
        this.d = getMobData;
        this.e = function1;
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(727));
    }
}
