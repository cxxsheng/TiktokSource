package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.rs;

import X.C1201420hGD;
import X.C897670Z3i;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.search.ai.commonbiz.ui.LimitedHeightLinearLayout;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.FeedPauseFeedInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.rs.RSRootPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiTrendingShowEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class RSRootPresenter extends QPresenter {
    public final int a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 394));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 393));
    public final List<AnimatorSet> d = new ArrayList();

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        Iterator<AnimatorSet> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
        ((ArrayList) this.d).clear();
    }

    public RSRootPresenter(int i) {
        this.a = i;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        String str;
        String str2;
        C1201420hGD c1201420hGD;
        FeedPauseFeedInfo feedPauseFeedInfo;
        C1201420hGD c1201420hGD2;
        C1201420hGD c1201420hGD3;
        final LimitedHeightLinearLayout limitedHeightLinearLayout = (LimitedHeightLinearLayout) this.c.getValue();
        if (limitedHeightLinearLayout != null) {
            TimonTransmit.android_view_View_post(limitedHeightLinearLayout, new Runnable() { // from class: X.03pm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int childCount = limitedHeightLinearLayout.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(limitedHeightLinearLayout, i);
                        RSRootPresenter rSRootPresenter = this;
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                        long childCount2 = ((limitedHeightLinearLayout.getChildCount() - i) - 1) * 50;
                        rSRootPresenter.getClass();
                        AnimatorSet animatorSet = new AnimatorSet();
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setPivotX(0.0f);
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setPivotY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight());
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "alpha", 0.0f, 1.0f);
                        objectAnimatorOfFloat.setDuration(200L);
                        animatorSet.playTogether(objectAnimatorOfFloat, ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "scaleX", 0.0f, 1.0f), ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "scaleY", 0.0f, 1.0f), ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "translationY", (r10.getHeight() - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom()) + 10.0f, 0.0f));
                        animatorSet.setStartDelay(childCount2);
                        animatorSet.setDuration(300L);
                        animatorSet.start();
                        ((ArrayList) rSRootPresenter.d).add(animatorSet);
                    }
                }
            });
        }
        SearchAiTrendingShowEvent searchAiTrendingShowEvent = new SearchAiTrendingShowEvent();
        AiRSViewModel aiRSViewModel = (AiRSViewModel) this.b.getValue();
        String strLIZ = null;
        if (aiRSViewModel != null && (c1201420hGD3 = aiRSViewModel.b) != null) {
            str = c1201420hGD3.LIZIZ;
        } else {
            str = null;
        }
        searchAiTrendingShowEvent.LJJIJIIJI(str);
        AiRSViewModel aiRSViewModel2 = (AiRSViewModel) this.b.getValue();
        if (aiRSViewModel2 != null && (c1201420hGD2 = aiRSViewModel2.b) != null) {
            str2 = c1201420hGD2.LIZJ;
        } else {
            str2 = null;
        }
        searchAiTrendingShowEvent.LJJJLL(str2);
        AiRSViewModel aiRSViewModel3 = (AiRSViewModel) this.b.getValue();
        if (aiRSViewModel3 != null && (c1201420hGD = aiRSViewModel3.b) != null && (feedPauseFeedInfo = c1201420hGD.LJ) != null) {
            strLIZ = feedPauseFeedInfo.LIZ();
        }
        searchAiTrendingShowEvent.LJJIJIIJIL(strLIZ);
        searchAiTrendingShowEvent.LJJI("search_position", "feed_pause_middle_page");
        Intrinsics.checkNotNull(searchAiTrendingShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiTrendingEvent");
        searchAiTrendingShowEvent.LJJI("words_num", String.valueOf(this.a));
        searchAiTrendingShowEvent.LJJI("words_source", "ai_video_recom");
        Intrinsics.checkNotNull(searchAiTrendingShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiTrendingEvent");
        searchAiTrendingShowEvent.LJJIIZ(C897670Z3i.LIZ(getQContext().getUiManager().getFragment(), "a1128.b076101.c941629"));
        searchAiTrendingShowEvent.post();
    }
}
