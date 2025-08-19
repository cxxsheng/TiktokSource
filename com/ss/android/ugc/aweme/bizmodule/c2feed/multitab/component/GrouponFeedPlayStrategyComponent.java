package com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component;

import X.AbstractC982700bZR;
import X.C012Q;
import X.C507650Jom;
import X.C982310bYo;
import X.C982690bZQ;
import X.C983130ba8;
import X.InterfaceC1002100c4j;
import X.InterfaceC981650bXk;
import X.InterfaceC982730bZU;
import Y.ASListenerS14S0100000_23;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyC2DialogHelper;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedSlowMethodExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component.GrouponFeedPlayStrategyComponent;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class GrouponFeedPlayStrategyComponent extends AbstractC982700bZR {
    public final Function0<Unit> j;

    @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
    public final void onDestroy() {
        C982310bYo c982310bYoLJFF = this.e.LJFF();
        if (c982310bYoLJFF != null) {
            Function0<Unit> listener = this.j;
            Intrinsics.checkNotNullParameter(listener, "listener");
            ((ArrayList) c982310bYoLJFF.LIZLLL).remove(listener);
        }
    }

    @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
    public final void LJJJJLL() {
        NearbyC2DialogHelper nearbyC2DialogHelperLJIIIZ;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData mutableLiveData2;
        InterfaceC982730bZU interfaceC982730bZUDq = this.a.LJIILIIL.Dq();
        if (interfaceC982730bZUDq != null) {
            interfaceC982730bZUDq.LJLZ(new ASListenerS14S0100000_23(this, 14));
        }
        C983130ba8 c983130ba8 = this.a.LJIIIZ;
        if (c983130ba8 != null && (mutableLiveData2 = c983130ba8.b) != null) {
            mutableLiveData2.observe(this.d, new C507650Jom(new ALambdaS907S0100000_23(this, 241)));
        }
        InterfaceC981650bXk interfaceC981650bXkLIZ = this.f.LIZ();
        if (interfaceC981650bXkLIZ != null && (nearbyC2DialogHelperLJIIIZ = interfaceC981650bXkLIZ.LJIIIZ()) != null && (mutableLiveData = nearbyC2DialogHelperLJIIIZ.LJI) != null) {
            mutableLiveData.observe(this.d, new C507650Jom(new ALambdaS907S0100000_23(this, 242)));
        }
        C982310bYo c982310bYoLJFF = this.e.LJFF();
        if (c982310bYoLJFF != null) {
            Function0<Unit> listener = this.j;
            Intrinsics.checkNotNullParameter(listener, "listener");
            ((ArrayList) c982310bYoLJFF.LIZLLL).add(listener);
            if (c982310bYoLJFF.LIZJ) {
                listener.invoke();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrouponFeedPlayStrategyComponent(C982690bZQ feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = new ALambdaS854S0100000_23(this, 218);
    }

    @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
    public final void LIZLLL(NearbyC2FeedData<?> data) {
        C2Feed c2Feed;
        Intrinsics.checkNotNullParameter(data, "data");
        if (!data.isLoadMore() && (c2Feed = this.a.LJIILJJIL) != null) {
            c2Feed.LIZ(new InterfaceC1002100c4j() { // from class: X.0bYp
                @Override // X.InterfaceC1002100c4j
                public final void onComplete() {
                    RecyclerView recyclerView;
                    if (NearbyC2FeedSlowMethodExp.LIZ()) {
                        C2Feed c2Feed2 = this.LIZ.a.LJIILJJIL;
                        if (c2Feed2 != null && (recyclerView = c2Feed2.getRecyclerView()) != null) {
                            final GrouponFeedPlayStrategyComponent grouponFeedPlayStrategyComponent = this.LIZ;
                            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0bYq
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    RecyclerView recyclerView2;
                                    C2Feed c2Feed3 = grouponFeedPlayStrategyComponent.a.LJIILJJIL;
                                    if (c2Feed3 != null && (recyclerView2 = c2Feed3.getRecyclerView()) != null && recyclerView2.isAttachedToWindow()) {
                                        grouponFeedPlayStrategyComponent.e.LJII(false);
                                    }
                                }
                            });
                            return;
                        }
                        return;
                    }
                    this.LIZ.e.LJII(false);
                }
            });
        }
    }

    @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
    public final void LJJIJLIJ(boolean z) {
        C2Feed c2Feed;
        RecyclerView recyclerView;
        if (z && C012Q.LIZ && (c2Feed = this.a.LJIILJJIL) != null && (recyclerView = c2Feed.getRecyclerView()) != null) {
            TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.0bcG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    OScrollStateHelper oScrollStateHelper;
                    C2Feed c2Feed2 = this.a.a.LJIILJJIL;
                    if (c2Feed2 != null && (oScrollStateHelper = c2Feed2.o) != null) {
                        oScrollStateHelper.LJ(CardContextState.TriggerReason.SCROLL);
                    }
                    this.a.e.LJII(false);
                }
            }, 1000L);
        }
    }
}
