package com.bytedance.ies.ugc.aweme.learning.page.fullscreen;

import X.C0LNW;
import X.C112J;
import X.C112K;
import X.C1360010lO0;
import X.C1690660tzJ;
import X.InterfaceC1659530tB6;
import android.content.Context;
import android.os.BaseBundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.xtab.guidemanager.EnterLearnPageTrigger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class FeedLearningInterestSelectionComponent extends AbsFeedComponent {
    public final Lazy j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedLearningInterestSelectionComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedLearningInterestSelectionComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(37));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        Fragment fragmentP = this.a.getFragmentP();
        if (fragmentP == null || !fragmentP.getUserVisibleHint() || !Intrinsics.areEqual(this.a.getFeedParamP().getEventType(), "homepage_learn")) {
            return;
        }
        ((BaseBundle) this.j.getValue()).putBoolean("feed_learning_open_status", false);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        Fragment fragmentP = this.a.getFragmentP();
        if (fragmentP != null && fragmentP.getUserVisibleHint() && Intrinsics.areEqual(this.a.getFeedParamP().getEventType(), "homepage_learn") && C1360010lO0.LIZ() != 0) {
            ((BaseBundle) this.j.getValue()).putBoolean("feed_learning_open_status", true);
            ((BaseBundle) this.j.getValue()).putString("event_type", this.a.getFeedParamP().getEventType());
            Context context = getContext();
            if (context != null) {
                C112K c112k = C112J.LIZJ;
                Fragment fragmentP2 = this.a.getFragmentP();
                Intrinsics.checkNotNull(fragmentP2);
                C112J c112jLIZ = C112K.LIZ(c112k, context, fragmentP2);
                LifecycleOwner lifecycleOwner = c112jLIZ.LIZIZ;
                EnterLearnPageTrigger enterLearnPageTrigger = EnterLearnPageTrigger.LIZ;
                enterLearnPageTrigger.getClass();
                PopViewManager.LJIIIIZZ(lifecycleOwner, new String[]{C0LNW.LIZ(enterLearnPageTrigger)}, new ALambdaS873S0100000_42(this, 85));
                PopViewManager.LJIIJJI(c112jLIZ, enterLearnPageTrigger);
            }
        }
    }
}
