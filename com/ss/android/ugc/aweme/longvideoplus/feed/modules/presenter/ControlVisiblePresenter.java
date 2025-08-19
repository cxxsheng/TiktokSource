package com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter;

import X.C1025120cfr;
import X.C1690980tzp;
import X.C2300908tA;
import X.C840603Ab;
import X.InterfaceC1659530tB6;
import Y.ACListenerS2S1300000_4;
import Y.AObserverS238S0100000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;

/* loaded from: classes45.dex */
public final class ControlVisiblePresenter extends C2300908tA {
    public final void T() {
        Aweme aweme;
        String previousPage;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedParam feedParamP;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams == null || (aweme = videoItemParams.getAweme()) == null) {
            return;
        }
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 != null && (interfaceC1659530tB6 = videoItemParams2.mFeedContext) != null && (feedParamP = interfaceC1659530tB6.getFeedParamP()) != null) {
            previousPage = feedParamP.getPreviousPage();
        } else {
            previousPage = null;
        }
        String eventType = this.videoItemParams.getEventType();
        QContext qContext = getQContext();
        if (qContext != null) {
            qContext.activity();
        }
        C1690980tzp.LIZJ(aweme, eventType, previousPage, true, false);
        View viewViewNullable = getQuery().viewNullable();
        if (viewViewNullable != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewViewNullable, new ACListenerS2S1300000_4(viewViewNullable, aweme, this, previousPage, 0));
        }
    }

    @Override // X.C2300908tA, X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        super.onBindSafe(qModel);
        LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 468));
        C1025120cfr c1025120cfr = this.videoItemParams.feedItemFragment;
        if (c1025120cfr == null) {
            return;
        }
        C840603Ab.LIZ(c1025120cfr).e = true;
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        if (this.videoItemParams == null || fragment == null) {
            return;
        }
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        feedItemFragmentVM.K4.observe(fragment, new AObserverS238S0100000_4(this, 66));
        feedItemFragmentVM.b.observe(fragment, new AObserverS238S0100000_4(this, 67));
    }
}
