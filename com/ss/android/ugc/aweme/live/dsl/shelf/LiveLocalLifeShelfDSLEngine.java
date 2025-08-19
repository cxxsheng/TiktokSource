package com.ss.android.ugc.aweme.live.dsl.shelf;

import X.AbstractC1510460pIf;
import X.C01JR;
import X.C2321491FnE;
import X.C2343021Ggr;
import X.InterfaceC1511440pKF;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.live.dsl.LiveLifeEngineHelper;
import com.ss.android.ugc.aweme.live.dsl.LiveLocalLifeDSLEngine;
import com.ss.android.ugc.aweme.live.dsl.LiveLocalLiveDSLSourceProvider;
import com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LiveLocalLifeShelfDSLEngine {
    public final LiveGoodsShelvesViewModel LIZ;
    public C2321491FnE LIZIZ;
    public final Lazy LIZJ;
    public boolean LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final String LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public volatile CopyOnWriteArrayList<InterfaceC1511440pKF> LJIIL;
    public final Map<String, WeakReference<C2343021Ggr>> LJIILIIL;

    public final void LIZ(AbstractC1510460pIf jsb) {
        C2321491FnE c2321491FnE;
        Intrinsics.checkNotNullParameter(jsb, "jsb");
        if (C01JR.LIZ() && this.LIZLLL && (c2321491FnE = this.LIZIZ) != null) {
            c2321491FnE.LIZJ(jsb);
        }
    }

    public LiveLocalLifeShelfDSLEngine(LiveGoodsShelvesViewModel shelfViewModel) {
        Intrinsics.checkNotNullParameter(shelfViewModel, "shelfViewModel");
        this.LIZ = shelfViewModel;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(330));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 390));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 388));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 387));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 392));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 389));
        this.LJIIIZ = LiveLocalLiveDSLSourceProvider.LIZJ();
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 393));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 391));
        this.LJIIL = new CopyOnWriteArrayList<>();
        this.LJIILIIL = new LinkedHashMap();
    }

    public final boolean LIZIZ(String name, List<? extends Object> list) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (!C01JR.LIZ()) {
            return false;
        }
        this.LIZJ.getValue().getClass();
        if (!LiveLifeEngineHelper.LIZIZ(-20)) {
            return false;
        }
        boolean z = LiveLocalLifeDSLEngine.LIZ;
        if (!LiveLocalLifeDSLEngine.LIZ) {
            ALog.e("LiveLocalLifeShelfDSLEngine", "尚未初始化DSL模块");
            return false;
        }
        if (!this.LIZLLL) {
            return false;
        }
        C2321491FnE c2321491FnE = this.LIZIZ;
        if (c2321491FnE != null) {
            c2321491FnE.onEvent(name, list);
            return true;
        }
        return true;
    }
}
