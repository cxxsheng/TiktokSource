package com.ss.android.ugc.aweme.widget.genericbtn.push;

import X.C20613015eX;
import X.C8244033v;
import X.C8339037m;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes33.dex */
public final class FeedBottomPushGuideButtonModule extends FeedBottomActionClientModule {
    public final C20613015eX c = new C20613015eX();

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule, X.InterfaceC816750VuA
    public final int LJIILL() {
        return 45;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule
    public final int LJJIJIIJI() {
        return R.layout.__res_0x7f0d07ef;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomPushGuideButtonModule";
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        return 7600;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule
    public final QIPresenter LJJIIZI() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final int LJJ(QModel qModel) {
        VideoItemParams videoItemParams;
        if (C8244033v.LIZ() && (qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && C8339037m.LIZ(videoItemParams)) {
            return 8;
        }
        return super.LJJ(qModel);
    }
}
