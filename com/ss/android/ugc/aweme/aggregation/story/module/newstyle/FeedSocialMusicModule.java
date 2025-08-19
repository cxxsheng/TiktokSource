package com.ss.android.ugc.aweme.aggregation.story.module.newstyle;

import X.C14L0;
import X.C21629519e6;
import X.C2265751DfW;
import X.C807040VeV;
import X.C807250Veq;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.helper.uisize.FeedRightMenu;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedMusicCoverPresenterNew;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedBasicModeModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.story.NewStoryNewStyleHideMusicExp;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedSocialMusicModule extends FeedBasicModeModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedSocialMusicModule";
    }

    public FeedSocialMusicModule() {
        super(R.id.ikg);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new FeedMusicCoverPresenterNew() { // from class: X.0UuZ
            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedMusicCoverPresenterNew, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedMusicCoverPresenterNew, com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter
            public final boolean LJJJJJL(QModel qModel) {
                return C21621719cq.LJIJ(qModel);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (NewStoryNewStyleHideMusicExp.LIZ()) {
            return 8;
        }
        if ((qModel instanceof VideoItemParams) && C21629519e6.LJJIL(((VideoItemParams) qModel).getAweme())) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLIZ = C14L0.LIZ(context, R.layout.__res_0x7f0d08fa);
        C807040VeV c807040VeV = C807040VeV.LIZ;
        FeedRightMenu feedRightMenu = FeedRightMenu.MUSIC;
        C807250Veq c807250VeqLIZLLL = C2265751DfW.LIZIZ.LIZLLL((FragmentActivity) context);
        c807040VeV.getClass();
        C807040VeV.LIZ(feedRightMenu, viewLIZ, viewGroup, c807250VeqLIZLLL);
        ViewGroup.LayoutParams layoutParams = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.rqr).getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.bottomMargin = 0;
        }
        return viewLIZ;
    }
}
