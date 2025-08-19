package com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.activity;

import X.C09F8;
import X.C2293908s2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.entrance.LandscapeAutoRotateExitPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeAccessibilitySettings;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeFullScreenExperiment;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapePreloadVideoExperiment;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.presenter.LandscapeFitScreenMobPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapeAccessibilityPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapeActivityEventPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapeBatteryInfoPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapeCountTimePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.MobPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.SeriesMobPresenter;
import com.ss.android.ugc.aweme.longervideo.service.LongerVideoProxyService;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeActivityRootModule extends QUIModule {
    public final View a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeActivityRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return CollectionsKt__CollectionsKt.mutableListOf(new LandscapeActivityPagerModule(), new LandscapeActivityErrorModule(), new LandscapeActivityTouchModule(), new LandscapeActivityTransitionModule());
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        C2293908s2 c2293908s2 = new C2293908s2();
        c2293908s2.add(new MobPresenter());
        c2293908s2.add(new LandscapeCountTimePresenter());
        if (((Boolean) LandscapeAccessibilitySettings.LIZ.getValue()).booleanValue()) {
            c2293908s2.add(new LandscapeAccessibilityPresenter());
        }
        c2293908s2.add(new LandscapeBatteryInfoPresenter());
        c2293908s2.add(new LandscapeActivityEventPresenter());
        if (LandscapeFullScreenExperiment.LIZ()) {
            c2293908s2.add(new LandscapeFitScreenMobPresenter());
        }
        if (LongerVideoProxyService.landscapeService().LJFF().LJIILLIIL()) {
            c2293908s2.add(new LandscapeAutoRotateExitPresenter());
        }
        if (((Boolean) LandscapePreloadVideoExperiment.LIZ.getValue()).booleanValue()) {
            c2293908s2.add(new C09F8());
        }
        c2293908s2.add(new SeriesMobPresenter());
        return c2293908s2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeActivityRootModule(View rootView) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }
}
