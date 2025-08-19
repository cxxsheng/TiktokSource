package com.ss.android.ugc.aweme.feed.plato.business.music.card;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedDiggModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes13.dex */
public final class MusicCardFeedDiggModule extends FeedDiggModule {
    public final MusicCardFeedDiggPresenter e;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MusicCardFeedDiggModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedDiggModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.e;
    }

    public MusicCardFeedDiggModule(int i) {
        super(R.id.f6p, i);
        this.e = new MusicCardFeedDiggPresenter();
    }
}
