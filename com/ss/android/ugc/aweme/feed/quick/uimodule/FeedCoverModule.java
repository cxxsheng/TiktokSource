package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C1093580eSH;
import X.C14L0;
import X.C21621719cq;
import X.C21629519e6;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedCoverPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedCoverModule extends QUIModule {
    public final FeedCoverPresenter a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedCoverModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(this.a);
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel instanceof VideoItemParams) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            if (!C21629519e6.LJIJI(videoItemParams.getAweme()) && !C21629519e6.LJJLIIIIJ(videoItemParams.getAweme())) {
                Aweme aweme = videoItemParams.getAweme();
                if ((aweme != null && aweme.getAwemeType() == 68) || C21629519e6.LJJIJL(videoItemParams.getAweme()) || videoItemParams.LJJJJJL() || C21621719cq.LJIL(videoItemParams.LJJJIL()) || C21621719cq.LJIIL(videoItemParams.LJJJIL()) || C1093580eSH.LIZIZ.LIZIZ().LJIIIIZZ(videoItemParams.getAweme(), videoItemParams.getEventType())) {
                    return 8;
                }
            } else {
                return 8;
            }
        }
        return super.visibility(qModel);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedCoverModule(View rootView, int i) {
        super(i);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = new FeedCoverPresenter(rootView);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C14L0.LIZ(context, R.layout.__res_0x7f0d0883);
    }
}
