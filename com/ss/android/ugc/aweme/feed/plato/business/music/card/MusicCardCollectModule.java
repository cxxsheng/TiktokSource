package com.ss.android.ugc.aweme.feed.plato.business.music.card;

import X.C19512111Fk;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedCollectModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes13.dex */
public final class MusicCardCollectModule extends FeedCollectModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MusicCardCollectModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedCollectModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return C19512111Fk.LIZIZ.getMusicCardCollectPresenter();
    }

    public MusicCardCollectModule(int i) {
        super(i);
    }
}
