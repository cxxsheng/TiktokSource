package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business;

import X.C1B8J;
import X.C1BN0;
import X.InterfaceC1234520i7b;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import bolts.Task;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2TabChangeRefreshExp;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class TabChangeRefreshComponent extends C1B8J {
    public long b;

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.yV(new InterfaceC1234520i7b() { // from class: X.0MDq
                @Override // X.InterfaceC1234520i7b
                public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                    C1B2O c1b2o;
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                    Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                    if (Intrinsics.areEqual(tabId, "homepage_hot") && Intrinsics.areEqual(otherTabChangeInfo.LIZJ, "homepage_square")) {
                        this.a.b = System.currentTimeMillis();
                        return;
                    }
                    if (!Intrinsics.areEqual(tabId, "homepage_square") || !Intrinsics.areEqual(otherTabChangeInfo.LIZJ, "homepage_hot") || this.a.b == 0) {
                        return;
                    }
                    if (System.currentTimeMillis() - this.a.b > ((Number) C2TabChangeRefreshExp.LIZLLL.getValue()).doubleValue()) {
                        Fragment fragment = this.a.LJIILIIL().getFragment();
                        if ((fragment instanceof C1B2O) && (c1b2o = (C1B2O) fragment) != null) {
                            c1b2o.nf(true);
                        }
                        Task.call(new Callable() { // from class: X.0MEU
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_square");
                                eventMapBuilderNewBuilder.appendParam("refresh_method", "auto");
                                eventMapBuilderNewBuilder.appendParam("from_scene", 1);
                                eventMapBuilderNewBuilder.appendParam("process_id", C2VariableStore.INSTANCE.getProcessId("homepage_square"));
                                eventMapBuilderNewBuilder.appendParam("dual_scene_enter_method", C2VariableStore.LJIIJJI("homepage_square"));
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("refresh_homepage_hot", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.TabChangeRefreshComponent", "com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.TabChangeRefreshComponent$mobRefresh$1", "call", "()V", "0");
                                return Unit.INSTANCE;
                            }
                        }, Task.BACKGROUND_EXECUTOR);
                    }
                    this.a.b = 0L;
                }
            }, "homepage_hot_container");
        }
        LJIILIIL().getFragment();
        LJIILIIL().y31().LJIIIZ(AFLambdaS367S0000000_13.get$arr$(49));
    }
}
