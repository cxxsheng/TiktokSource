package com.ss.android.ugc.aweme.base.module.anchor;

import X.C2295391EmE;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.alibaba.android.vlayout.graduallyrender.LinearGraduallyRenderLayout;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.module.anchor.submodule.AnchorLynxModule;
import com.ss.android.ugc.aweme.base.module.anchor.submodule.AnchorNativeModule;
import com.ss.android.ugc.aweme.base.module.anchor.submodule.AnchorNormalModule;
import com.ss.android.ugc.aweme.base.module.anchor.submodule.AnchorPoiModule;
import com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule;
import com.ss.android.ugc.aweme.base.module.priority.SearchPriorityName;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumAnchorAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.model.search.SearchViewControlStruct;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class AnchorPointModule extends SearchPriorityModule {
    public final View i;
    public final C2295391EmE j;

    @Override // com.ss.android.ugc.aweme.base.card.SearchBaseUIModule
    public final void LJIJ() {
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBaseUIModule
    public final void LJIJJLI() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "AnchorPointModule";
    }

    @Override // com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule
    public final SearchPriorityModule.SearchEntry LJJII() {
        return SearchPriorityModule.SearchEntry.ANCHOR_POINT;
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBaseUIModule, X.InterfaceC862060Xl3
    public final C2295391EmE getHelper() {
        return this.j;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new SearchBasePresenter() { // from class: X.0XnN
            @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
            public final void Y(SearchCardParams model) {
                Intrinsics.checkNotNullParameter(model, "model");
            }
        };
    }

    @Override // X.C0Y2U
    public final int priority() {
        return SearchPriorityName.DEFAULT.getPriority();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new SearchPriorityModule[]{new AnchorNormalModule(), new AnchorNativeModule(), new AnchorLynxModule(), new AnchorPoiModule()});
    }

    @Override // com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule
    public final int LJJIFFI(QModel qModel) {
        SearchCardParams searchCardParams;
        Aweme aweme;
        boolean z;
        SearchExtraStruct searchExtraStruct;
        SearchViewControlStruct searchViewControlStruct;
        if (qModel instanceof SearchCardParams) {
            searchCardParams = (SearchCardParams) qModel;
        } else {
            searchCardParams = null;
        }
        if (searchCardParams == null || (aweme = searchCardParams.f8617m) == null) {
            return 0;
        }
        SearchExtraStruct searchExtraStruct2 = aweme.getSearchExtraStruct();
        if (searchExtraStruct2 != null && (searchViewControlStruct = searchExtraStruct2.getSearchViewControlStruct()) != null && searchViewControlStruct.getHideAllAnchor()) {
            z = true;
        } else {
            z = false;
        }
        if (!z && (((searchExtraStruct = aweme.getSearchExtraStruct()) == null || !searchExtraStruct.getDisableSearchOuterAnchorShow()) && !SearchAlbumAnchorAB.LIZIZ(aweme))) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        return frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorPointModule(View view, int i, int i2) {
        super((i2 & 2) != 0 ? -1 : i, 2);
        view = (i2 & 1) != 0 ? null : view;
        this.i = view;
        this.j = view instanceof LinearGraduallyRenderLayout ? new C2295391EmE(this, (LinearGraduallyRenderLayout) view) : null;
    }
}
