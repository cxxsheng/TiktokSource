package com.ss.android.ugc.aweme.feed.detail_page_panel.pause.quick;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.quick.presenter.DPPPauseRootPresenter;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.quick.presenter.DPPPauseStayPresenter;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.quick.presenter.RootLayoutPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class DPPPauseRootModule extends QUIModule {
    public final View a;
    public final DetailPagePanelParams b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DPPPauseRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new DPPPauseRootPresenter());
        DetailPagePanelParams detailPagePanelParams = this.b;
        if (detailPagePanelParams != null && detailPagePanelParams.f9845m) {
            return qGroupPresenter2;
        }
        qGroupPresenter2.add(new RootLayoutPresenter());
        qGroupPresenter2.add(new DPPPauseStayPresenter());
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        DetailPagePanelParams detailPagePanelParams = this.b;
        if (detailPagePanelParams != null && detailPagePanelParams.f9845m) {
            arrayList.add(new DPPPauseTitleBarModule());
        } else {
            arrayList.add(new DPPPanelHeaderModule());
        }
        arrayList.add(new DPPC2FeedBuildModule());
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DPPPauseRootModule(View rootView, DetailPagePanelParams detailPagePanelParams) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
        this.b = detailPagePanelParams;
    }
}
