package com.ss.android.ugc.aweme.closefriends.feed.ui;

import X.AbstractC795450V2e;
import X.C19QG;
import X.C21629519e6;
import X.C791270UuA;
import X.C8244033v;
import X.C8339037m;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.quick.FamiliarFeedModule;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.QAvoidModuleType;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes13.dex */
public final class FeedCloseFriendsMomentTagModule extends FamiliarFeedModule implements C19QG {
    public final FeedCloseFriendsMomentTagPresenter a;
    public final C791270UuA b;
    public final QAvoidModuleType c;

    @Override // X.C19QG
    public final void LJIILJJIL(VideoItemParams videoItemParams) {
    }

    @Override // com.ss.android.ugc.aweme.familiar.quick.FamiliarFeedModule
    public final int LJIIZILJ() {
        return R.layout.__res_0x7f0d104a;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedCloseFriendsMomentTagModule";
    }

    @Override // X.C19QG
    public final AbstractC795450V2e LIZJ() {
        return this.b;
    }

    @Override // X.C19QG
    public final QAvoidModuleType LJI() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.familiar.quick.FamiliarFeedModule
    public final QIPresenter LJIJ() {
        return this.a;
    }

    public FeedCloseFriendsMomentTagModule() {
        super(R.id.u6z);
        this.a = new FeedCloseFriendsMomentTagPresenter();
        this.b = C791270UuA.LIZIZ;
        this.c = QAvoidModuleType.Component;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        VideoItemParams videoItemParams;
        if (qModel == null || !(qModel instanceof VideoItemParams) || ((C8244033v.LIZ() && (videoItemParams = (VideoItemParams) qModel) != null && C8339037m.LIZ(videoItemParams)) || !C21629519e6.LJIJI(((VideoItemParams) qModel).LJJJJI()))) {
            return 8;
        }
        return 0;
    }
}
