package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode;

import X.AnonymousClass0904;
import X.AnonymousClass0905;
import X.C1690660tzJ;
import X.C978530bSi;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS12S0000100_4;
import kotlin.jvm.internal.ALambdaS15S1201000_4;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedScrollCleanModeMobComponent extends AbsFeedComponent {
    public int j;
    public int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public long f9942m;
    public final Lazy n;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedScrollCleanModeMobComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        LJL(getCurrentAweme());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedScrollCleanModeMobComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.f9942m = -1L;
        this.n = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS864S0100000_33(this, 358));
    }

    public final void LJL(Aweme aweme) {
        C978530bSi c978530bSi = C978530bSi.LIZ;
        Runnable runnable = (Runnable) this.n.getValue();
        c978530bSi.getClass();
        C978530bSi.LIZ(runnable);
        if (!this.l) {
            return;
        }
        LJJZ(aweme, "quit_clear_screen", null);
        this.l = false;
        if (this.f9942m == -1) {
            return;
        }
        LJJZ(aweme, "clear_screen_play_time", new ALambdaS12S0000100_4(System.currentTimeMillis() - this.f9942m, 1));
        this.f9942m = -1L;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrollStateChanged(int i) {
        if (i != 0) {
            if (i == 1) {
                int iLJIIIIZZ = this.a.feedViewPagerContext().LJIIIIZZ();
                this.j = iLJIIIIZZ;
                if (this.a.feedViewPagerContext().a.getCurViewHolderByPosition(iLJIIIIZZ) instanceof VideoViewHolder) {
                    C978530bSi c978530bSi = C978530bSi.LIZ;
                    Runnable runnable = (Runnable) this.n.getValue();
                    c978530bSi.getClass();
                    C978530bSi.LIZ(runnable);
                    C978530bSi.LIZIZ((Runnable) this.n.getValue(), 2000L);
                    return;
                }
                return;
            }
            return;
        }
        if (this.j != LJJLIL()) {
            return;
        }
        if (!(this.a.feedViewPagerContext().a.getCurViewHolderByPosition(this.j) instanceof VideoViewHolder)) {
            return;
        }
        LJL(getCurrentAweme());
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        this.k = LJJLIL();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final void Hq(IFeedViewHolder feedViewHolder, int i) {
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        if (this.a.feedViewPagerContext().a.getCurViewHolderByPosition(this.k) instanceof VideoViewHolder) {
            LJL(this.a.feedDataContext().getItem(this.k));
        }
        this.k = i;
    }

    public final void LJJZ(Aweme aweme, String str, Function1 function1) {
        AnonymousClass0904.LIZIZ(str, new ALambdaS15S1201000_4(getEventType(), (String) aweme, (Aweme) this.a.getFeedParamP().getPageType(), (int) function1, (Function1<? super AnonymousClass0905, Unit>) 0));
    }
}
