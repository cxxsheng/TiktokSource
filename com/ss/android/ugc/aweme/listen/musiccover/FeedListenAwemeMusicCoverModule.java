package com.ss.android.ugc.aweme.listen.musiccover;

import X.C791430UuQ;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedBasicModeModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedListenAwemeMusicCoverModule extends FeedBasicModeModule {
    public static final /* synthetic */ int b = 0;
    public final FeedListenAwemeMusicCoverPresenter a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedListenAwemeMusicCoverModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.a;
    }

    public FeedListenAwemeMusicCoverModule() {
        super(R.id._4ld_res_0x7f0ac674);
        this.a = new FeedListenAwemeMusicCoverPresenter();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return C791430UuQ.LIZIZ(qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C791430UuQ.LIZ(context, viewGroup);
    }
}
