package com.bytedance.locallife.live.dsl.shelf;

import X.AbstractC1511000pJX;
import X.AnonymousClass0290;
import X.C1FAI;
import X.C2321541FnJ;
import X.C2343031Ggs;
import X.InterfaceC1511430pKE;
import com.bytedance.locallife.live.dsl.LiveLifeEngineHelper;
import com.bytedance.locallife.live.dsl.LiveLocalLifeDSLEngine;
import com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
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
    public C2321541FnJ LIZIZ;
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
    public volatile CopyOnWriteArrayList<InterfaceC1511430pKE> LJIIL;
    public final Map<String, WeakReference<C2343031Ggs>> LJIILIIL;

    public final void LIZ(AbstractC1511000pJX jsb) {
        C2321541FnJ c2321541FnJ;
        Intrinsics.checkNotNullParameter(jsb, "jsb");
        if (AnonymousClass0290.LIZ() && this.LIZLLL && (c2321541FnJ = this.LIZIZ) != null) {
            c2321541FnJ.LIZJ(jsb);
        }
    }

    public LiveLocalLifeShelfDSLEngine(LiveGoodsShelvesViewModel shelfViewModel) {
        Intrinsics.checkNotNullParameter(shelfViewModel, "shelfViewModel");
        this.LIZ = shelfViewModel;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(189));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 247));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 245));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 244));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 249));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 246));
        this.LJIIIZ = C1FAI.LIZJ();
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 250));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 248));
        this.LJIIL = new CopyOnWriteArrayList<>();
        this.LJIILIIL = new LinkedHashMap();
    }

    public final boolean LIZIZ(String name, List<? extends Object> list) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (!AnonymousClass0290.LIZ()) {
            return false;
        }
        this.LIZJ.getValue().getClass();
        if (!LiveLifeEngineHelper.LIZIZ(-20)) {
            return false;
        }
        boolean z = LiveLocalLifeDSLEngine.LIZ;
        if (!LiveLocalLifeDSLEngine.LIZ) {
            LiveLifeSaaSUtil.LJ().e("LiveLocalLifeShelfDSLEngine", "尚未初始化DSL模块");
            if (!((Boolean) LiveLifeSaaSUtil.LIZJ.getValue()).booleanValue()) {
                return false;
            }
            throw new IllegalStateException("尚未初始化DSL模块");
        }
        if (!this.LIZLLL) {
            return false;
        }
        C2321541FnJ c2321541FnJ = this.LIZIZ;
        if (c2321541FnJ != null) {
            c2321541FnJ.onEvent(name, list);
            return true;
        }
        return true;
    }
}
