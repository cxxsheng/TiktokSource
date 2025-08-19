package com.bytedance.ies.ugc.aweme.horizon.feed.uimodule;

import android.view.ViewGroup;
import com.bytedance.ies.ugc.aweme.horizon.feed.presenter.SlidesProgressPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;

/* loaded from: classes28.dex */
public class SlidesProgressModule extends PhotosProgressModule {
    public final SlidesProgressPresenter b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SlidesProgressModule";
    }

    @Override // com.bytedance.ies.ugc.aweme.horizon.feed.uimodule.PhotosProgressModule, com.bytedance.ies.ugc.aweme.slides.uimodule.FamiliarFeedModule
    public final QIPresenter LJIJ() {
        return this.b;
    }

    @Override // com.bytedance.ies.ugc.aweme.horizon.feed.uimodule.PhotosProgressModule
    /* renamed from: LJIJJLI */
    public final QPresenter LJIJ() {
        return this.b;
    }

    public SlidesProgressModule(int i, ViewGroup.LayoutParams layoutParams) {
        super(i, layoutParams);
        this.b = new SlidesProgressPresenter();
    }
}
