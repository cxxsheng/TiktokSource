package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C1654000t2B;
import X.InterfaceC1653570t1U;
import X.InterfaceC1653790t1q;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
import com.ss.android.ugc.aweme.feed.long_press.module.FeedLongPressLayoutModule;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeMustBindModule;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModePresenter;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.feed.quick.common.SimpleFeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.presenter.adaptation.ViewHolderAdaptationPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class SimpleFeedRootModule extends QUIModule implements InterfaceC1653570t1U {
    public final View a;
    public final LegacyParams b;
    public final BaseFeedPageParams c;
    public final SimpleFeedRootModuleConfig d;
    public final FeedRootModuleConfig e;
    public final QGroupPresenter f;
    public final ArrayList<InterfaceC1653790t1q> g;
    public final CleanModePresenter h;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SimpleFeedRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.f;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        IFeedRootModuleWrapper iFeedRootModuleWrapperLIZJ;
        IFeedRootModuleWrapper iFeedRootModuleWrapperLIZJ2;
        ArrayList arrayList = new ArrayList();
        if (this.d.LIZIZ) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedRootModuleWrapper.class, false);
            if (serviceFromMap != null) {
                iFeedRootModuleWrapperLIZJ2 = (IFeedRootModuleWrapper) serviceFromMap;
            } else {
                iFeedRootModuleWrapperLIZJ2 = DefaultFeedRootModuleWrapper.LIZJ();
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.ig__res_0x7f0a3aac);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            int iLIZ = this.c.LIZ();
            String strLIZIZ = this.c.LIZIZ();
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getEventType(...)");
            arrayList.add(iFeedRootModuleWrapperLIZJ2.LIZIZ(iLIZ, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this.c, this.e, strLIZIZ));
        }
        if (this.d.LIZ) {
            Object serviceFromMap2 = MonsterSingleTon.getServiceFromMap(IFeedRootModuleWrapper.class, false);
            if (serviceFromMap2 != null) {
                iFeedRootModuleWrapperLIZJ = (IFeedRootModuleWrapper) serviceFromMap2;
            } else {
                iFeedRootModuleWrapperLIZJ = DefaultFeedRootModuleWrapper.LIZJ();
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.ihc);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            FeedRootModuleConfig feedRootModuleConfig = this.e;
            BaseFeedPageParams baseFeedPageParams = this.c;
            String strLIZIZ2 = baseFeedPageParams.LIZIZ();
            Intrinsics.checkNotNullExpressionValue(strLIZIZ2, "getEventType(...)");
            arrayList.add(iFeedRootModuleWrapperLIZJ.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, baseFeedPageParams, feedRootModuleConfig, strLIZIZ2));
        }
        arrayList.addAll(this.d.LJ);
        ArrayList arrayList2 = new ArrayList();
        if (!AggregatedPlayerRefactorExperiment.LJFF()) {
            arrayList2.add(new FeedCoverModule(this.a, R.id.if4));
        } else {
            C1654000t2B.LIZ(this, arrayList2, this.g);
        }
        if (this.d.LIZJ) {
            arrayList2.add(new FeedLongPressLayoutModule(this.b));
        }
        arrayList.addAll(arrayList2);
        arrayList.add(new CleanModeMustBindModule(this.h, this.a));
        return arrayList;
    }

    @Override // X.InterfaceC1653570t1U
    public final void LJIILIIL(InterfaceC1653790t1q buildSubModuleListener) {
        Intrinsics.checkNotNullParameter(buildSubModuleListener, "buildSubModuleListener");
        this.g.add(buildSubModuleListener);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleFeedRootModule(View rootView, VideoItemParams videoItemParams, LegacyParams legacyParams, BaseFeedPageParams baseFeedPageParams, SimpleFeedRootModuleConfig simpleRootModuleConfig, FeedRootModuleConfig feedRootModuleConfig) {
        QGroupPresenter videoPinchPresenter;
        super(-1, null);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(legacyParams, "legacyParams");
        Intrinsics.checkNotNullParameter(baseFeedPageParams, "baseFeedPageParams");
        Intrinsics.checkNotNullParameter(simpleRootModuleConfig, "simpleRootModuleConfig");
        Intrinsics.checkNotNullParameter(feedRootModuleConfig, "feedRootModuleConfig");
        this.a = rootView;
        this.b = legacyParams;
        this.c = baseFeedPageParams;
        this.d = simpleRootModuleConfig;
        this.e = feedRootModuleConfig;
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        this.f = qGroupPresenter;
        this.g = new ArrayList<>();
        qGroupPresenter.add(new ViewHolderAdaptationPresenter(rootView));
        Intrinsics.checkNotNull(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
        CleanModePresenter cleanModePresenter = new CleanModePresenter((ViewGroup) rootView);
        this.h = cleanModePresenter;
        qGroupPresenter.add(cleanModePresenter);
        if (!feedRootModuleConfig.LJI && !feedRootModuleConfig.LIZLLL && !feedRootModuleConfig.LJFF && !feedRootModuleConfig.LJIILIIL && simpleRootModuleConfig.LIZLLL && (videoPinchPresenter = FeedPinchService.INSTANCE.getVideoPinchPresenter(rootView)) != null) {
            qGroupPresenter.add(videoPinchPresenter);
        }
        QIPresenter qIPresenter = simpleRootModuleConfig.LJFF;
        if (qIPresenter != null) {
            qGroupPresenter.add(qIPresenter);
        }
    }
}
