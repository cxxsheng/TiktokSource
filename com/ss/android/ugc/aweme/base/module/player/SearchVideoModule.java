package com.ss.android.ugc.aweme.base.module.player;

import X.C01AP;
import X.C861040XjP;
import X.C861130XjY;
import X.C861700XkT;
import X.C861960Xkt;
import X.C863490XnM;
import X.C864720XpL;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.base.module.ScrollStatePresenter;
import com.ss.android.ugc.aweme.base.module.anchor.AnchorPointModule;
import com.ss.android.ugc.aweme.base.module.photoalbum.SearchPhotoAlbumModule;
import com.ss.android.ugc.aweme.base.module.player.controller.ProgressBarModule;
import com.ss.android.ugc.aweme.base.module.player.cover.CoverModule;
import com.ss.android.ugc.aweme.base.module.player.filings.SeriesFilingsModule;
import com.ss.android.ugc.aweme.base.module.player.interactive.InteractiveModule;
import com.ss.android.ugc.aweme.base.module.player.mob.SearchVideoMobPresenter;
import com.ss.android.ugc.aweme.base.module.player.mob.SearchVideoPlayMobPresenter;
import com.ss.android.ugc.aweme.base.module.player.recall.SearchRecallModule;
import com.ss.android.ugc.aweme.base.module.player.speedplay.SearchDoubleSpeedPlayBackPresenter;
import com.ss.android.ugc.aweme.base.module.player.widget.SearchVideoWidgetModule;
import com.ss.android.ugc.aweme.base.module.player.widget.bottombar.SearchVideoBottomBarModule;
import com.ss.android.ugc.aweme.base.module.player.widget.tag.SearchVideoTagModule;
import com.ss.android.ugc.aweme.base.module.player.widget.tag.module.SearchVideoBottomBarTagModule;
import com.ss.android.ugc.aweme.base.module.press.VideoPressTapPresenter;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumAnchorAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumStyleV2MobBugfix;
import com.ss.android.ugc.aweme.discover.absettings.SearchUiQualityNativeCardExperiment;
import com.ss.android.ugc.aweme.discover.series.SeriesFilingsExperiment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBottomBarStyleAB;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class SearchVideoModule extends SearchBaseUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchVideoModule";
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        SearchVideoLayoutUIPresenter searchVideoLayoutUIPresenter = new SearchVideoLayoutUIPresenter();
        LJJ(searchVideoLayoutUIPresenter);
        qGroupPresenter2.add(searchVideoLayoutUIPresenter);
        if (!SearchAlbumStyleV2MobBugfix.LIZ()) {
            ScrollStatePresenter scrollStatePresenter = new ScrollStatePresenter();
            LJJ(scrollStatePresenter);
            qGroupPresenter2.add(scrollStatePresenter);
        }
        qGroupPresenter2.add(new VideoPressTapPresenter());
        QGroupPresenter2 qGroupPresenter22 = new QGroupPresenter2();
        SearchVideoPlayerPresenter searchVideoPlayerPresenter = new SearchVideoPlayerPresenter();
        LJJ(searchVideoPlayerPresenter);
        qGroupPresenter22.add(searchVideoPlayerPresenter);
        qGroupPresenter22.add(new SearchVideoMobPresenter());
        if (!(!SearchIterationCodeSettings.LIZIZ("fix_search_mob_video_show"))) {
            qGroupPresenter22.add(new C861960Xkt());
        }
        qGroupPresenter22.add(new SearchVideoPlayMobPresenter());
        qGroupPresenter22.add(new C861700XkT());
        qGroupPresenter2.add(qGroupPresenter22);
        qGroupPresenter2.add(new C861130XjY());
        qGroupPresenter2.add(new SearchDoubleSpeedPlayBackPresenter());
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new SearchVideoTagModule());
        arrayList.add(new InteractiveModule());
        arrayList.add(new ProgressBarModule());
        arrayList.add(new SearchVideoWidgetModule());
        arrayList.add(new CoverModule());
        arrayList.add(new SearchRecallModule());
        if (C01AP.LIZ) {
            arrayList.add(new SearchPhotoAlbumModule());
        }
        if (SearchUiQualityNativeCardExperiment.LIZ()) {
            arrayList.add(new AnchorPointModule(null, R.id.xde, 1));
        }
        if (SearchBottomBarStyleAB.LIZLLL() || SearchBottomBarStyleAB.LJ()) {
            arrayList.add(new SearchVideoBottomBarTagModule());
        }
        if (SearchBottomBarStyleAB.LIZJ()) {
            arrayList.add(new SearchVideoBottomBarModule(R.id.w43, null));
        }
        if (SeriesFilingsExperiment.LIZ()) {
            arrayList.add(new SeriesFilingsModule());
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBaseUIModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        C864720XpL c864720XpL;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
        SearchCardParams searchCardParams = this.b;
        if (searchCardParams != null && (c864720XpL = searchCardParams.f8615J) != null) {
            c864720XpL.LJIIJ(view);
        }
        SearchCardParams searchCardParams2 = this.b;
        if (searchCardParams2 != null) {
            searchCardParams2.K = new C863490XnM(view);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (qModel instanceof SearchCardParams) {
            View view = getView();
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lk0);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            if (C861040XjP.LIZ(((SearchCardParams) qModel).f8617m)) {
                if (!SearchAlbumAnchorAB.LIZ() && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
                return 8;
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            return super.visibility(qModel);
        }
        return super.visibility(qModel);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchVideoModule(View rootView, SearchCardParams searchCardParams) {
        super(rootView, 0, null, searchCardParams, 6);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        if (SearchUiQualityNativeCardExperiment.LIZ()) {
            i = R.layout.__res_0x7f0d320c;
        } else {
            i = R.layout.__res_0x7f0d320b;
        }
        return LJIIZILJ(context, viewGroup, i);
    }
}
