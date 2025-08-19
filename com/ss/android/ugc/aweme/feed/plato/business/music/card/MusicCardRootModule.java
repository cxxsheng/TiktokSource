package com.ss.android.ugc.aweme.feed.plato.business.music.card;

import X.InterfaceC1653570t1U;
import X.InterfaceC1653790t1q;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.nunki.utils.NunkiKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.long_press.module.FeedLongPressLayoutModule;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeMustBindModule;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModePresenter;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.adaptation.ViewHolderAdaptationPresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomShareCompleteModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class MusicCardRootModule extends QUIModule implements InterfaceC1653570t1U {
    public final View a;
    public final LegacyParams b;
    public final FeedRootModuleConfig c;
    public final BaseFeedPageParams d;
    public final QGroupPresenter2 e;
    public final ArrayList<InterfaceC1653790t1q> f;
    public final FeedMusicCardPlayPresenter g;
    public final CleanModePresenter h;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MusicCardRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.e;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIILIIL(R.id.teh, false));
        arrayList.add(FeedPinchService.INSTANCE.getSpeedService().LJIJ(this.a));
        arrayList.add(NunkiKt.LJ(new FeedBottomShareCompleteModule(), "FeedBottomShareCompleteModule"));
        arrayList.add(new MusicCardBgModule(0));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.ig__res_0x7f0a3aac);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        arrayList.add(new MusicCardLeftModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this.d, this.c));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.ihc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        arrayList.add(new MusicCardRightModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2));
        arrayList.add(new FeedLongPressLayoutModule(this.b));
        arrayList.add(new CleanModeMustBindModule(this.h, this.a));
        return arrayList;
    }

    @Override // X.InterfaceC1653570t1U
    public final void LJIILIIL(InterfaceC1653790t1q buildSubModuleListener) {
        Intrinsics.checkNotNullParameter(buildSubModuleListener, "buildSubModuleListener");
        this.f.add(buildSubModuleListener);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicCardRootModule(View rootView, LegacyParams legacyParams, FeedRootModuleConfig feedRootConfig, BaseFeedPageParams baseFeedPageParams, Fragment fragment) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(legacyParams, "legacyParams");
        Intrinsics.checkNotNullParameter(feedRootConfig, "feedRootConfig");
        Intrinsics.checkNotNullParameter(baseFeedPageParams, "baseFeedPageParams");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = rootView;
        this.b = legacyParams;
        this.c = feedRootConfig;
        this.d = baseFeedPageParams;
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        this.e = qGroupPresenter2;
        this.f = new ArrayList<>();
        FeedMusicCardPlayPresenter feedMusicCardPlayPresenter = new FeedMusicCardPlayPresenter(fragment);
        this.g = feedMusicCardPlayPresenter;
        qGroupPresenter2.add(new ViewHolderAdaptationPresenter(rootView));
        Intrinsics.checkNotNull(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
        CleanModePresenter cleanModePresenter = new CleanModePresenter((ViewGroup) rootView);
        this.h = cleanModePresenter;
        qGroupPresenter2.add(cleanModePresenter);
        qGroupPresenter2.add(feedMusicCardPlayPresenter);
        FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
        QGroupPresenter videoPinchPresenter = feedPinchService.getVideoPinchPresenter(rootView);
        if (videoPinchPresenter != null) {
            qGroupPresenter2.add(videoPinchPresenter);
        }
        qGroupPresenter2.add(feedPinchService.getStoryProgressCleanModePresenter(rootView));
    }
}
