package com.ss.android.ugc.aweme.story.reply;

import X.C1348700l5l;
import X.C1667410tNo;
import Y.ACListenerS61S0100000_24;
import Y.ATListenerS630S0100000_24;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.pad.exp.FeedLargeScreenAdaption;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.managers.genre.ReplyPadUISizeManager;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.zoominsizemanager.ReplyUISizeManager;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedReplyModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class FeedStoryReplyModule extends FeedReplyModule {
    public final int e;
    public ViewGroup f;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedStoryReplyModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedReplyModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C1348700l5l() { // from class: X.0VrF
            @Override // X.C1348700l5l
            public final void LJJIL(final View view, VideoItemParams videoItemParams) {
                int iLIZ;
                View viewLJJIJIL = getQuery().LJIIJ(R.id.v2w).LJJIJIL();
                if (viewLJJIJIL != null) {
                    viewLJJIJIL.setFocusableInTouchMode(false);
                }
                getQuery().LJIIJ(R.id.v2w).LJFF(new ACListenerS61S0100000_24(this, 142));
                AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.v1q);
                ATListenerS630S0100000_24 aTListenerS630S0100000_24LJIIIIZZ = ViewUtils.LJIIIIZZ();
                Intrinsics.checkNotNullExpressionValue(aTListenerS630S0100000_24LJIIIIZZ, "newClickScaleTouchListener(...)");
                asyncQueryLJIIJ.LJJIJIIJI(aTListenerS630S0100000_24LJIIIIZZ);
                if (view != null) {
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0VrG
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1012950cME.LIZJ(view);
                        }
                    });
                }
                getQuery().LJIIJ(R.id.v1x).LJJII(R.string.__res_0x7f1181b7);
                if (!C2265751DfW.LIZIZ.LIZJ() && !FeedLargeScreenAdaption.LIZJ()) {
                    iLIZ = ReplyUISizeManager.Companion.LIZ();
                } else {
                    iLIZ = ReplyPadUISizeManager.Companion.LIZ();
                }
                if (LargeFontModeService.LIZ().isLargeFontMode()) {
                    getQuery().LJIIJ(R.id.v1x).LJJIJ(iLIZ * LargeFontModeService.LIZ().getCurrentFontScale(), 1);
                } else {
                    getQuery().LJIIJ(R.id.v1x).LJJIJ(iLIZ, 1);
                }
            }
        };
    }

    public FeedStoryReplyModule() {
        super(R.id.v2e);
        this.e = R.id.v2e;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        View view;
        ViewGroup viewGroup;
        View view2 = getView();
        if ((view2 == null || view2.getVisibility() != i) && (view = getView()) != null) {
            view.setVisibility(i);
        }
        ViewGroup viewGroup2 = this.f;
        if ((viewGroup2 != null && viewGroup2.getVisibility() == i) || (viewGroup = this.f) == null) {
            return true;
        }
        viewGroup.setVisibility(i);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedReplyModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        if (qModel == null) {
            return this.a;
        }
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
            if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJ(videoItemParams.getAweme(), videoItemParams.getEventType()) && (aweme = videoItemParams.getAweme()) != null && !C1667410tNo.LJFF(aweme)) {
                return 0;
            }
            return 8;
        }
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedReplyModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (viewGroup != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, this.e);
        } else {
            viewGroup2 = null;
        }
        this.f = viewGroup2;
        return super.onCreateView(context, viewGroup);
    }
}
