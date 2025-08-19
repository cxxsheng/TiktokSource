package com.ss.android.ugc.aweme.teen.recommendfeed.ui;

import X.AbstractC1304120jvr;
import X.InterfaceC1306000jyt;
import Y.ACallableS16S1200000_4;
import android.text.TextUtils;
import bolts.Task;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.mob.TeenVideoMobPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenRecommendFeedPanel extends TeenBaseFeedPanel {
    public final Lazy u;

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel
    public final AbstractC1304120jvr LLILL(TeenAmeBaseFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new TeenVideoMobPresenter(it, false);
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel
    public final void handlePageResume(boolean z) {
        TeenBaseFeedViewHolder teenBaseFeedViewHolder;
        InterfaceC1306000jyt interfaceC1306000jytLLIIIL = LLIIIL();
        if ((interfaceC1306000jytLLIIIL instanceof TeenBaseFeedViewHolder) && (teenBaseFeedViewHolder = (TeenBaseFeedViewHolder) interfaceC1306000jytLLIIIL) != null) {
            teenBaseFeedViewHolder.handlePageResume();
        } else {
            super.handlePageResume(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenRecommendFeedPanel(MobParams mobParams, int i) {
        super(mobParams, i);
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.u = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS859S0100000_28(this, 884));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x007e  */
    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r6, android.os.Bundle r7) {
        /*
            r5 = this;
            super.onViewCreated(r6, r7)
            int r0 = r5.b
            r3 = 3
            r2 = 0
            if (r0 != r3) goto L6d
            androidx.fragment.app.Fragment r0 = r5.getFragment()
            if (r0 == 0) goto L7e
            androidx.fragment.app.Fragment r4 = r0.getParentFragment()
        L13:
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.teen.homepage.api.IRefreshAction
            if (r0 == 0) goto L6b
            com.ss.android.ugc.aweme.teen.homepage.api.IRefreshAction r4 = (com.ss.android.ugc.aweme.teen.homepage.api.IRefreshAction) r4
        L19:
            com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout r1 = r5.h
            if (r1 != 0) goto L23
            java.lang.String r0 = "refreshLayout"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r1 = r2
        L23:
            X.0jwh r0 = new X.0jwh
            r0.<init>()
            r1.setOnSwipeChangeListener(r0)
            int r0 = r5.b
            if (r0 != 0) goto L32
            com.ss.android.ugc.aweme.teen.commonfeed.utils.SubscribeGuideHelper.LIZIZ()
        L32:
            java.lang.String r1 = X.C1307700k1d.LIZJ
            java.lang.String r0 = X.C1307700k1d.LIZLLL
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L5e
            androidx.fragment.app.Fragment r0 = r5.getFragment()
            androidx.fragment.app.FragmentActivity r1 = r0.getActivity()
            if (r1 == 0) goto L4c
            com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.MainPageDataViewModel$Companion r0 = com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.MainPageDataViewModel.Companion
            com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.MainPageDataViewModel r2 = r0.get(r1)
        L4c:
            int r0 = r5.b
            if (r0 != r3) goto L5e
            if (r2 == 0) goto L5e
            com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.VerticalViewPager r1 = r5.LLIIZ()
            X.0jwg r0 = new X.0jwg
            r0.<init>()
            r1.LJFF(r0)
        L5e:
            com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.VerticalViewPager r1 = r5.LLIIZ()
            X.0jwf r0 = new X.0jwf
            r0.<init>()
            r1.LJFF(r0)
            return
        L6b:
            r4 = r2
            goto L19
        L6d:
            androidx.fragment.app.Fragment r0 = r5.getFragment()
            if (r0 == 0) goto L7e
            androidx.fragment.app.Fragment r0 = r0.getParentFragment()
            if (r0 == 0) goto L7e
            androidx.fragment.app.Fragment r4 = r0.getParentFragment()
            goto L13
        L7e:
            r4 = r2
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.recommendfeed.ui.TeenRecommendFeedPanel.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel
    public final void LLILLIZIL(boolean z, Aweme aweme, Aweme aweme2) {
        String str;
        if (aweme == null || aweme2 == null || TextUtils.equals(aweme.getAid(), aweme2.getAid())) {
            return;
        }
        if (z) {
            str = "homepage_hot_slide_up";
        } else {
            str = "homepage_hot_slide_down";
        }
        Task.call(new ACallableS16S1200000_4(aweme, aweme2, str, 2), MobClickHelper.getExecutorService());
    }
}
