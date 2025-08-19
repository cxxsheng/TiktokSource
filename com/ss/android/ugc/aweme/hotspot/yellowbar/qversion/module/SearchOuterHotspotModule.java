package com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.module;

import android.content.Context;
import com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.SearchOuterYellowBarPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SearchOuterHotspotModule extends FeedBottomHotListV2Module {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchOuterHotspotModule";
    }

    public SearchOuterHotspotModule() {
        super(null);
    }

    @Override // com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.module.FeedBottomHotListV2Module, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new SearchOuterYellowBarPresenter());
        return qGroupPresenter;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
    }
}
