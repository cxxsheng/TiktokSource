package com.bytedance.locallife.aweme.groupon.bizmodule.multitab.component.guesslike;

import X.AbstractC982660bZN;
import X.C982670bZO;
import X.C983210baG;
import X.InterfaceC984800bcp;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.multitab.component.guesslike.root.IGuessLikeFeedComponentFactory;
import com.bytedance.locallife.aweme.groupon.bizmodule.search.NearbyC2Search;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GuessLikeFeedSearchComponentFactory implements IGuessLikeFeedComponentFactory {
    public static GuessLikeFeedSearchComponentFactory LIZJ() {
        return new GuessLikeFeedSearchComponentFactory();
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.multitab.component.guesslike.root.IGuessLikeFeedComponentFactory
    public final String getId() {
        return "GrouponFeedSearchComponent";
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.multitab.component.guesslike.root.IGuessLikeFeedComponentFactory
    public final int priority() {
        return C983210baG.LIZ();
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.multitab.component.guesslike.root.IGuessLikeFeedComponentFactory
    public final void LIZ(C982670bZO feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.multitab.component.guesslike.root.IGuessLikeFeedComponentFactory
    public final InterfaceC984800bcp LIZIZ(final C982670bZO feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        return new AbstractC982660bZN(feedContext) { // from class: X.0ba5
            public final C983170baC h;

            @Override // X.AbstractC982660bZN, X.InterfaceC984800bcp
            public final void LJJJJLL() {
                InterfaceC982810bZc interfaceC982810bZc = this.a.LJIIL;
                if (interfaceC982810bZc != null) {
                    interfaceC982810bZc.LIZLLL(this.h);
                }
            }

            @Override // X.AbstractC982660bZN, X.InterfaceC984800bcp
            public final void onDestroy() {
                InterfaceC982810bZc interfaceC982810bZc = this.a.LJIIL;
                if (interfaceC982810bZc != null) {
                    interfaceC982810bZc.LJIILLIIL(this.h);
                }
            }

            @Override // X.AbstractC982660bZN, X.InterfaceC984800bcp
            public final void LJJIJLIJ(boolean z) {
                NearbyC2Search.z = 1;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Type inference failed for: r0v1, types: [X.0baC] */
            {
                super(feedContext);
                Intrinsics.checkNotNullParameter(feedContext, "feedContext");
                this.h = new InterfaceC991700bnx() { // from class: X.0baC
                    public boolean LIZ = true;

                    @Override // X.InterfaceC991700bnx
                    public final void LIZJ() {
                    }

                    @Override // X.InterfaceC991700bnx
                    public final void LIZLLL(int i) {
                    }

                    @Override // X.InterfaceC991700bnx
                    public final void LIZ(RecyclerView recyclerView, int i) {
                        boolean z;
                        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                        if (i > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        this.LIZ = z;
                    }

                    @Override // X.InterfaceC991700bnx
                    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
                        StaggeredGridLayoutManager staggeredGridLayoutManager;
                        int iIntValue;
                        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                        if ((layoutManager instanceof StaggeredGridLayoutManager) && (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager) != null) {
                            C983100ba5 c983100ba5 = this.LIZIZ;
                            int[] iArrFindFirstVisibleItemPositions = staggeredGridLayoutManager.findFirstVisibleItemPositions(null);
                            int[] iArrFindLastVisibleItemPositions = staggeredGridLayoutManager.findLastVisibleItemPositions(null);
                            Intrinsics.checkNotNull(iArrFindFirstVisibleItemPositions);
                            Integer numMinOrNull = ArraysKt___ArraysKt.minOrNull(iArrFindFirstVisibleItemPositions);
                            int iIntValue2 = 0;
                            if (numMinOrNull != null) {
                                iIntValue = numMinOrNull.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            Intrinsics.checkNotNull(iArrFindLastVisibleItemPositions);
                            Integer numMaxOrNull = ArraysKt___ArraysKt.maxOrNull(iArrFindLastVisibleItemPositions);
                            if (numMaxOrNull != null) {
                                iIntValue2 = numMaxOrNull.intValue();
                            }
                            if (i == 0 && this.LIZ) {
                                C983160baB.LIZ(iIntValue2, c983100ba5.d.getPageType());
                            }
                            if (C013P.LIZ && iIntValue2 < NearbyC2Search.z && iIntValue <= 1) {
                                NearbyC2Search.z = 1;
                            }
                        }
                    }
                };
            }
        };
    }
}
