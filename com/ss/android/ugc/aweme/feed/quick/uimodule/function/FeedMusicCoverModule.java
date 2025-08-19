package com.ss.android.ugc.aweme.feed.quick.uimodule.function;

import X.C030J;
import X.C815040VrP;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.extend.FeedDecoupleScene;
import com.ss.android.ugc.aweme.feed.quick.QEntry;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedMusicCoverPresenterNew;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes13.dex */
public class FeedMusicCoverModule extends FeedBasicModeModule {
    public FeedMusicCoverPresenterNew a;
    public final QGroupPresenter2 b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedMusicCoverModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String groupId() {
        return QEntry.ENTRY_MUSIC_COVER.name();
    }

    public FeedMusicCoverModule() {
        super(R.id._4ld_res_0x7f0ac674);
        this.b = new QGroupPresenter2();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        if (this.a == null) {
            this.a = new FeedMusicCoverPresenterNew();
        }
        this.b.addAll(C030J.LIZ(FeedDecoupleScene.FEED_MUSIC_COVER, this.a));
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel == null) {
            return 0;
        }
        return C815040VrP.LIZIZ(qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        return C815040VrP.LIZJ(context, viewGroup);
    }
}
