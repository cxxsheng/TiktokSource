package com.ss.android.ugc.aweme.feed.uimodule;

import X.C8244033v;
import X.C8339037m;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowActionPresenterV2;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.BottomActionViewPriority;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RecommendUserFollowActionModule extends FeedBottomActionClientModule {
    public final FamiliarFollowActionPresenterV2 c = new FamiliarFollowActionPresenterV2();

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule, X.InterfaceC816750VuA
    public final int LJIILL() {
        return 9;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule
    public final int LJJIJIIJI() {
        return R.layout.__res_0x7f0d109c;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "RecommendUserFollowActionModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule
    public final QIPresenter LJJIIZI() {
        return this.c;
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        int i = BottomActionViewPriority.LIZ;
        return BottomActionViewPriority.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final int LJJ(QModel qModel) {
        VideoItemParams videoItemParams;
        if (C8244033v.LIZ() && (qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && C8339037m.LIZ(videoItemParams)) {
            return 8;
        }
        return super.LJJ(qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.che);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f081d12);
        }
    }
}
