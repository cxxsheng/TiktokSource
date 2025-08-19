package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.bottombar;

import X.AnonymousClass1454;
import X.C2276008p9;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.common.LandscapeVisibilityQUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.longvideoplus.settings.MLVideoMidAdsSetting;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeMLVideoMidAdsGroupModule extends LandscapeVisibilityQUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeMLVideoMidAdsGroupModule";
    }

    public LandscapeMLVideoMidAdsGroupModule() {
        super(0, 3);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            return new C2276008p9(fragment);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        if (!MLVideoMidAdsSetting.LIZ().LIZLLL()) {
            arrayList.add(new LandscapeMLVideoMidAdsTipModule());
        }
        if (!MLVideoMidAdsSetting.LIZ().LIZJ()) {
            arrayList.add(new LandscapeMLVideoMidAdsCardModule());
        }
        return CollectionsKt___CollectionsKt.filterNotNull(arrayList);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        LandscapeActivityVM landscapeActivityVM;
        FragmentActivity activity;
        String str = null;
        if (qModel instanceof LandscapeFeedItem) {
            landscapeFeedItem = (LandscapeFeedItem) qModel;
        } else {
            landscapeFeedItem = null;
        }
        if (landscapeFeedItem == null) {
            return 8;
        }
        Fragment fragment = getUiManager().getFragment();
        if (fragment != null && (activity = fragment.getActivity()) != null) {
            landscapeActivityVM = (LandscapeActivityVM) ViewModelProviders.of(activity).get(LandscapeActivityVM.class);
        } else {
            landscapeActivityVM = null;
        }
        AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
        if (landscapeActivityVM != null) {
            str = landscapeActivityVM.y1;
        }
        if (!anonymousClass1454.LJIIJJI(landscapeFeedItem.getAweme(), str)) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2318, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
