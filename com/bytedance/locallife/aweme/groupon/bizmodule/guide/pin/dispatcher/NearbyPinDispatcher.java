package com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.dispatcher;

import X.C1000050c1Q;
import X.C868403Kt;
import X.C981880bY7;
import X.HandlerC276380Ald;
import X.InterfaceC981920bYB;
import X.InterfaceC983030bZy;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.strategy.NearbyPinComponentStrategyViewModel;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyPinDispatcher {
    public final NearbyContainerViewModel LIZ;
    public final NearbyPinComponentStrategyViewModel LIZIZ;
    public final C981880bY7 LIZJ;
    public final LifecycleOwner LIZLLL;

    public final void LIZ() {
        InterfaceC983030bZy guideConfig = this.LIZ.getGuideConfig();
        InterfaceC983030bZy guideCardConfig = this.LIZ.getGuideCardConfig();
        LIZIZ(guideConfig);
        LIZIZ(guideCardConfig);
        NearbyPinComponentStrategyViewModel nearbyPinComponentStrategyViewModel = this.LIZIZ;
        nearbyPinComponentStrategyViewModel.a.setValue(null);
        nearbyPinComponentStrategyViewModel.b.clear();
    }

    public final void LIZJ() {
        this.LIZJ.a.observe(this.LIZLLL, new C868403Kt(new ALambdaS907S0100000_23(this, 58)));
        this.LIZIZ.c.observe(this.LIZLLL, new C868403Kt(new ALambdaS907S0100000_23(this, 59)));
    }

    public final void LIZIZ(InterfaceC983030bZy interfaceC983030bZy) {
        if (interfaceC983030bZy != null) {
            Iterator<InterfaceC981920bYB> it = this.LIZIZ.b.iterator();
            while (it.hasNext()) {
                InterfaceC981920bYB next = it.next();
                Set<String> set = this.LIZ.getStrategyRelationMap().get(interfaceC983030bZy.getComponentId());
                if (set != null && set.contains(next.getName())) {
                    this.LIZ.setBanSnackbar(true);
                    next.LJJIJ();
                    return;
                }
            }
        }
    }

    public NearbyPinDispatcher(NearbyPageType pageType, NearbyContainerViewModel containerVM, NearbyPinComponentStrategyViewModel strategyVm, C981880bY7 delegateLifeCycleVM, C1000050c1Q lifecycleOwner) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(containerVM, "containerVM");
        Intrinsics.checkNotNullParameter(strategyVm, "strategyVm");
        Intrinsics.checkNotNullParameter(delegateLifeCycleVM, "delegateLifeCycleVM");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = containerVM;
        this.LIZIZ = strategyVm;
        this.LIZJ = delegateLifeCycleVM;
        this.LIZLLL = lifecycleOwner;
        QmiHandler.setName2(new HandlerC276380Ald(lifecycleOwner), "NearbyPinDispatcher_<init>_handler");
    }
}
