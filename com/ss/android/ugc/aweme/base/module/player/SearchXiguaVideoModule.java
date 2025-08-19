package com.ss.android.ugc.aweme.base.module.player;

import X.C861130XjY;
import X.C861700XkT;
import X.C861960Xkt;
import X.C863490XnM;
import X.C864720XpL;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.base.module.ScrollStatePresenter;
import com.ss.android.ugc.aweme.base.module.player.controller.ProgressBarModule;
import com.ss.android.ugc.aweme.base.module.player.cover.CoverModule;
import com.ss.android.ugc.aweme.base.module.player.interactive.InteractiveModule;
import com.ss.android.ugc.aweme.base.module.player.mob.SearchVideoMobPresenter;
import com.ss.android.ugc.aweme.base.module.player.mob.SearchVideoPlayMobPresenter;
import com.ss.android.ugc.aweme.base.module.player.recall.SearchRecallModule;
import com.ss.android.ugc.aweme.base.module.player.speedplay.SearchDoubleSpeedPlayBackPresenter;
import com.ss.android.ugc.aweme.base.module.player.widget.SearchVideoWidgetModule;
import com.ss.android.ugc.aweme.base.module.player.widget.tag.SearchVideoTagModule;
import com.ss.android.ugc.aweme.base.module.press.VideoPressTapPresenter;
import com.ss.android.ugc.aweme.discover.absettings.SearchUiQualityNativeCardExperiment;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchXiguaVideoModule extends SearchBaseUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchXiguaVideoModule";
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
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        SearchVideoLayoutUIPresenter searchVideoLayoutUIPresenter = new SearchVideoLayoutUIPresenter();
        LJJ(searchVideoLayoutUIPresenter);
        qGroupPresenter2.add(searchVideoLayoutUIPresenter);
        ScrollStatePresenter scrollStatePresenter = new ScrollStatePresenter();
        LJJ(scrollStatePresenter);
        qGroupPresenter2.add(scrollStatePresenter);
        qGroupPresenter2.add(new VideoPressTapPresenter());
        QGroupPresenter2 qGroupPresenter22 = new QGroupPresenter2();
        SearchVideoPlayerPresenter searchVideoPlayerPresenter = new SearchVideoPlayerPresenter();
        LJJ(searchVideoPlayerPresenter);
        qGroupPresenter22.add(searchVideoPlayerPresenter);
        qGroupPresenter22.add(new SearchVideoMobPresenter());
        qGroupPresenter22.add(new C861960Xkt());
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchXiguaVideoModule(View rootView, SearchCardParams searchCardParams) {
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
