package com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.delegate;

import X.C1000050c1Q;
import X.C1007090cCm;
import X.C507040Jnn;
import X.C981110bWs;
import X.C981840bY3;
import X.C981880bY7;
import X.C981950bYE;
import X.C982000bYJ;
import X.C982220bYf;
import X.C982930bZo;
import X.C982940bZp;
import X.C995490bu4;
import X.InterfaceC981920bYB;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.ug.Log;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.dispatcher.NearbyPinDispatcher;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.fe.LifeGrouponTabRemoveCardJsEventSubscriber;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.strategy.NearbyPinComponentStrategyViewModel;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.CommonResourceAbility;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class LifeGrouponPinTopDelegate {
    public final NearbyPageType LIZ;
    public final NearbyContainerViewModel LIZIZ;
    public final C981880bY7 LIZJ;
    public final C1000050c1Q LIZLLL;
    public final NearbyPinDispatcher LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final C981840bY3 LJIIJ;
    public final Set<InterfaceC981920bYB> LJIIJJI;
    public boolean LJIIL;

    public final void LIZLLL() {
        Log.d("LifeGrouponTabPinTop", "delegate onDestroy");
        for (InterfaceC981920bYB interfaceC981920bYB : this.LJIIJJI) {
            if (interfaceC981920bYB != null) {
                interfaceC981920bYB.stop();
            }
        }
        this.LIZJ.a.setValue(NearbyPinDelegateLifeCycle.DESTROY);
    }

    public final void LIZJ() {
        Log.d("LifeGrouponTabPinTop", "delegate onCreated");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("waitToPreconditionSatisfied :");
        sb.append(this.LIZIZ.getWaitToPreconditionSatisfied().getValue());
        CrashlyticsWrapper.log("LifeGrouponTabPinTop", StringBuilderCache.release(sb));
        this.LIZIZ.getPinTopStrategy().observe(this.LIZLLL, new C507040Jnn(new ALambdaS907S0100000_23(this, 56)));
        this.LIZIZ.getGuideCheckEnable().observe(this.LIZLLL, new C507040Jnn(new ALambdaS907S0100000_23(this, 57)));
        this.LIZJ.a.setValue(NearbyPinDelegateLifeCycle.CREATED);
        this.LJ.LIZJ();
    }

    public final void LIZ() {
        Log.d("LifeGrouponTabPinTop", "delegate pause");
        ((C982000bYJ) this.LJFF.getValue()).LIZLLL = false;
        this.LIZJ.a.setValue(NearbyPinDelegateLifeCycle.PAUSE);
        for (InterfaceC981920bYB interfaceC981920bYB : this.LJIIJJI) {
            if (interfaceC981920bYB != null) {
                interfaceC981920bYB.reset();
            }
        }
        C995490bu4.LJI("life_groupon_tab_frequency_record_event", (C981110bWs) this.LJI.getValue());
        C995490bu4.LJI("life_groupon_tab_forward_event", (C982940bZp) this.LJII.getValue());
        C995490bu4.LJI("life_groupon_tab_remove_guide_event", (LifeGrouponTabRemoveCardJsEventSubscriber) ((C982000bYJ) this.LJFF.getValue()).LIZJ.getValue());
        C995490bu4.LJI("life_groupon_tab_guide_card_show_event", (C981950bYE) this.LJIIIIZZ.getValue());
        C995490bu4.LJI("life_groupon_tab_remove_guide_event", (C982220bYf) this.LJIIIZ.getValue());
        C995490bu4.LJI("life_groupon_tab_guide_card_time_fire", (C982220bYf) this.LJIIIZ.getValue());
        this.LJIIL = false;
    }

    public final void LIZIZ() {
        Log.d("LifeGrouponTabPinTop", "delegate resume");
        ((C982000bYJ) this.LJFF.getValue()).LIZLLL = true;
        this.LIZJ.a.setValue(NearbyPinDelegateLifeCycle.RESUME);
        if (!this.LJIIL) {
            C995490bu4.LIZJ("life_groupon_tab_frequency_record_event", (C981110bWs) this.LJI.getValue(), this.LIZ);
            C995490bu4.LIZJ("life_groupon_tab_forward_event", (C982940bZp) this.LJII.getValue(), this.LIZ);
            C995490bu4.LIZJ("life_groupon_tab_remove_guide_event", (LifeGrouponTabRemoveCardJsEventSubscriber) ((C982000bYJ) this.LJFF.getValue()).LIZJ.getValue(), this.LIZ);
            C995490bu4.LIZJ("life_groupon_tab_guide_card_show_event", (C981950bYE) this.LJIIIIZZ.getValue(), this.LIZ);
            C995490bu4.LIZJ("life_groupon_tab_remove_guide_event", (C982220bYf) this.LJIIIZ.getValue(), this.LIZ);
            C995490bu4.LIZJ("life_groupon_tab_guide_card_time_fire", (C982220bYf) this.LJIIIZ.getValue(), this.LIZ);
            this.LJIIL = true;
        }
    }

    public LifeGrouponPinTopDelegate(NearbyPageType pageType, Fragment fragment, NearbyContainerViewModel containerVM, CommonResourceAbility commonResourceAbility) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(containerVM, "containerVM");
        this.LIZ = pageType;
        this.LIZIZ = containerVM;
        C981880bY7 c981880bY7 = (C981880bY7) ViewModelProviders.of(fragment, new C1007090cCm(pageType)).get(C981880bY7.class);
        this.LIZJ = c981880bY7;
        C1000050c1Q c1000050c1Q = new C1000050c1Q(fragment);
        this.LIZLLL = c1000050c1Q;
        NearbyPinComponentStrategyViewModel nearbyPinComponentStrategyViewModel = (NearbyPinComponentStrategyViewModel) ViewModelProviders.of(fragment, new C1007090cCm(pageType)).get(NearbyPinComponentStrategyViewModel.class);
        this.LJ = new NearbyPinDispatcher(pageType, containerVM, nearbyPinComponentStrategyViewModel, c981880bY7, c1000050c1Q);
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 62));
        this.LJFF = lazy;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 60));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 61));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 58));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 59));
        this.LJIIJ = new C981840bY3(pageType, c1000050c1Q, c981880bY7, containerVM, new C982930bZo(pageType, c1000050c1Q, containerVM, (C982000bYJ) lazy.getValue(), nearbyPinComponentStrategyViewModel, commonResourceAbility), nearbyPinComponentStrategyViewModel, fragment);
        this.LJIIJJI = new LinkedHashSet();
    }
}
