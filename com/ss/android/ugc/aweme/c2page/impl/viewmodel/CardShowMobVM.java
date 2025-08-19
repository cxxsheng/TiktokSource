package com.ss.android.ugc.aweme.c2page.impl.viewmodel;

import X.C0ME3;
import X.C0ME7;
import X.C1231890i3M;
import X.C1B63;
import X.C1B8N;
import X.C1BBI;
import X.C1BBR;
import X.C1BCK;
import X.C2204461B9l;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.C2FeedBaseViewHolder;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.ClientShowV2Type;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt;
import com.ss.android.ugc.aweme.c2page.impl.ui.C2RecommendHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class CardShowMobVM extends ViewModel {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(145));

    public final void Yk1() {
        Zk1().clear();
    }

    public final Set<String> Zk1() {
        return (Set) this.a.getValue();
    }

    public static void bl1(C1B63 c1b63, final ClientShowV2Type showType) {
        List<C2ItemViewHolder> listLJI;
        C2FeedBaseViewHolder c2FeedBaseViewHolder;
        final float fLJI;
        OScrollStateHelper oScrollStateHelperLJIIJJI;
        Intrinsics.checkNotNullParameter(showType, "showType");
        if (c1b63 != null && (listLJI = c1b63.LJI()) != null) {
            for (C2ItemViewHolder c2ItemViewHolder : listLJI) {
                C2RecommendHolder c2RecommendHolder = null;
                if (c2ItemViewHolder instanceof C2RecommendHolder) {
                    c2RecommendHolder = (C2RecommendHolder) c2ItemViewHolder;
                }
                if (c2RecommendHolder != null && (oScrollStateHelperLJIIJJI = c1b63.LJIIJJI()) != null) {
                    float fLJI2 = oScrollStateHelperLJIIJJI.LJI(c2RecommendHolder);
                    if (fLJI2 > 0.0f && fLJI2 < 1.0f) {
                        C1BCK.LJIIL(c2RecommendHolder, showType, C0ME7.LIZIZ(fLJI2));
                    }
                }
                if ((c2ItemViewHolder instanceof C2FeedBaseViewHolder) && (c2FeedBaseViewHolder = (C2FeedBaseViewHolder) c2ItemViewHolder) != null) {
                    final C1BBI c1bbiLJFF = C1BBR.LJFF(c2FeedBaseViewHolder.h);
                    final C2204461B9l c2204461B9l = (C2204461B9l) c2FeedBaseViewHolder.h.LJIJ().LJII(C2204461B9l.class);
                    OScrollStateHelper oScrollStateHelperLJIIJJI2 = c1b63.LJIIJJI();
                    if (oScrollStateHelperLJIIJJI2 != null) {
                        fLJI = oScrollStateHelperLJIIJJI2.LJI(c2FeedBaseViewHolder);
                    } else {
                        fLJI = 0.0f;
                    }
                    C0ME3 c0me3LJIL = c2FeedBaseViewHolder.h.LJIL();
                    if (fLJI > 0.0f && fLJI < 1.0f) {
                        if (c0me3LJIL.getArguments().LIZJ.b) {
                            C1B8N.LIZ(c0me3LJIL, new Runnable() { // from class: X.1BCA
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    MobEventsKt.LJIIJ(c1bbiLJFF, showType, C0ME7.LIZIZ(fLJI), c2204461B9l);
                                }
                            });
                        } else {
                            MobEventsKt.LJIIJ(c1bbiLJFF, showType, C0ME7.LIZIZ(fLJI), c2204461B9l);
                        }
                    }
                }
            }
        }
    }

    public final void al1(C0ME3 archContext, final C1BBI cardMobInfo, final C2204461B9l c2204461B9l) {
        String strLIZJ;
        Intrinsics.checkNotNullParameter(archContext, "archContext");
        Intrinsics.checkNotNullParameter(cardMobInfo, "cardMobInfo");
        Aweme aweme = cardMobInfo.LIZ;
        if (aweme != null && (strLIZJ = C1231890i3M.LIZJ(aweme)) != null) {
            if (!Zk1().contains(strLIZJ)) {
                if (archContext.getArguments().LIZJ.b) {
                    C1B8N.LIZ(archContext, new Runnable() { // from class: X.1BCT
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            MobEventsKt.LJIIIZ(cardMobInfo, c2204461B9l, true);
                        }
                    });
                } else {
                    MobEventsKt.LJIIIZ(cardMobInfo, c2204461B9l, true);
                }
                Zk1().add(strLIZJ);
                return;
            }
            if (archContext.getArguments().LIZJ.b) {
                C1B8N.LIZ(archContext, new Runnable() { // from class: X.1BCX
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        MobEventsKt.LJIILJJIL(cardMobInfo);
                    }
                });
            } else {
                MobEventsKt.LJIILJJIL(cardMobInfo);
            }
        }
    }
}
