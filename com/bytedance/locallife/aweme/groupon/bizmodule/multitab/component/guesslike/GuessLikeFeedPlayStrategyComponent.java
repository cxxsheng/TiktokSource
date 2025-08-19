package com.bytedance.locallife.aweme.groupon.bizmodule.multitab.component.guesslike;

import X.AbstractC982660bZN;
import X.C012Q;
import X.C1017960cUJ;
import X.C507080Jnr;
import X.C979810bUm;
import X.C982670bZO;
import X.C983130ba8;
import X.C990520bm3;
import X.InterfaceC972570bJ6;
import X.InterfaceC979830bUo;
import X.InterfaceC981650bXk;
import X.InterfaceC982810bZc;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.play.controller.NearbyC2RefreshPlayController;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyC2DialogHelper;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfDialogManager;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeRecyclerView;
import com.bytedance.locallife.aweme.groupon.struct.HalfShowedAction;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class GuessLikeFeedPlayStrategyComponent extends AbstractC982660bZN {
    public final C979810bUm h;

    public final NearbyC2DialogHelper LIZIZ() {
        InterfaceC981650bXk interfaceC981650bXkLIZ = this.d.LIZ();
        if (interfaceC981650bXkLIZ != null) {
            return interfaceC981650bXkLIZ.LJIIIZ();
        }
        return null;
    }

    @Override // X.AbstractC982660bZN, X.InterfaceC984800bcp
    public final void LJJJJLL() {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData mutableLiveData2;
        InterfaceC979830bUo feedPlayStrategy;
        InterfaceC979830bUo feedPlayStrategy2;
        Iterator it = CollectionsKt__CollectionsKt.arrayListOf(NearbyC2RefreshPlayController.LIZ, C1017960cUJ.LIZ, new C990520bm3(this.d)).iterator();
        while (it.hasNext()) {
            InterfaceC972570bJ6 interfaceC972570bJ6 = (InterfaceC972570bJ6) it.next();
            InterfaceC982810bZc interfaceC982810bZc = this.a.LJIIL;
            if (interfaceC982810bZc != null && (feedPlayStrategy2 = interfaceC982810bZc.getFeedPlayStrategy()) != null) {
                feedPlayStrategy2.LIZ(interfaceC972570bJ6);
            }
        }
        InterfaceC982810bZc interfaceC982810bZc2 = this.a.LJIIL;
        if (interfaceC982810bZc2 != null && (feedPlayStrategy = interfaceC982810bZc2.getFeedPlayStrategy()) != null) {
            feedPlayStrategy.LIZ(this.h);
        }
        C983130ba8 c983130ba8 = this.a.LJII;
        if (c983130ba8 != null && (mutableLiveData2 = c983130ba8.b) != null) {
            mutableLiveData2.observe(this.c, new C507080Jnr(new ALambdaS907S0100000_23(this, 76)));
        }
        NearbyC2DialogHelper nearbyC2DialogHelperLIZIZ = LIZIZ();
        if (nearbyC2DialogHelperLIZIZ != null && (mutableLiveData = nearbyC2DialogHelperLIZIZ.LJI) != null) {
            mutableLiveData.observe(this.c, new C507080Jnr(new ALambdaS907S0100000_23(this, 77)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0bUm] */
    public GuessLikeFeedPlayStrategyComponent(C982670bZO feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.h = new InterfaceC972570bJ6() { // from class: X.0bUm
            @Override // X.InterfaceC972570bJ6
            public final void LIZ() {
            }

            @Override // X.InterfaceC972570bJ6
            public final boolean LIZIZ() {
                boolean z;
                NearbyHalfDialogManager nearbyHalfDialogManager;
                NearbyHalfDialogManager nearbyHalfDialogManager2;
                NearbyBottomDialogStruct nearbyBottomDialogStructLIZLLL;
                NearbyHalfScreenStruct halfScreen;
                HalfShowedAction halfShowedAction;
                Integer stayFeedPlay;
                NearbyC2DialogHelper nearbyC2DialogHelperLIZIZ = this.LIZ.LIZIZ();
                if (nearbyC2DialogHelperLIZIZ != null && (nearbyHalfDialogManager2 = nearbyC2DialogHelperLIZIZ.LIZIZ) != null && (nearbyBottomDialogStructLIZLLL = nearbyHalfDialogManager2.LIZLLL()) != null && (halfScreen = nearbyBottomDialogStructLIZLLL.getHalfScreen()) != null && (halfShowedAction = halfScreen.getHalfShowedAction()) != null && (stayFeedPlay = halfShowedAction.getStayFeedPlay()) != null && stayFeedPlay.intValue() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                NearbyC2DialogHelper nearbyC2DialogHelperLIZIZ2 = this.LIZ.LIZIZ();
                if (nearbyC2DialogHelperLIZIZ2 == null || (nearbyHalfDialogManager = nearbyC2DialogHelperLIZIZ2.LIZIZ) == null || !nearbyHalfDialogManager.LJFF() || z) {
                    return true;
                }
                return false;
            }
        };
    }

    @Override // X.AbstractC982660bZN, X.InterfaceC984800bcp
    public final void LJJIJLIJ(boolean z) {
        InterfaceC982810bZc interfaceC982810bZc;
        GuessLikeRecyclerView recyclerView;
        if (z && C012Q.LIZ && (interfaceC982810bZc = this.a.LJIIL) != null && (recyclerView = interfaceC982810bZc.getRecyclerView()) != null) {
            TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.0bUn
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC979830bUo feedPlayStrategy;
                    InterfaceC982810bZc interfaceC982810bZc2 = this.a.a.LJIIL;
                    if (interfaceC982810bZc2 != null && (feedPlayStrategy = interfaceC982810bZc2.getFeedPlayStrategy()) != null) {
                        feedPlayStrategy.LIZLLL(false);
                    }
                }
            }, 1000L);
        }
    }
}
