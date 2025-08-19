package com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.ab.FeedPauseModeAB;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.ab.FeedPauseModeEnablePageAB;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.ugc.aweme.PauseModalInfo;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedPauseModeBottomBarAnimationModule extends QUIModule {
    public final int a;
    public final FeedPauseModeBottomBarAnimationPresenter b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedPauseModeBottomBarAnimationModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.b;
    }

    public FeedPauseModeBottomBarAnimationModule() {
        super(-1, null);
        this.a = R.id.iir;
        this.b = new FeedPauseModeBottomBarAnimationPresenter();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        PauseModalInfo pauseModalInfo;
        if (qModel instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) qModel;
        } else {
            videoItemParams = null;
        }
        if (videoItemParams == null || !FeedPauseModeAB.LIZ() || (aweme = videoItemParams.getAweme()) == null || (pauseModalInfo = aweme.pauseModalInfo) == null || pauseModalInfo.status != 1) {
            return 8;
        }
        String[] strArr = FeedPauseModeEnablePageAB.LIZ;
        if (!ArraysKt___ArraysKt.contains((String[]) FeedPauseModeEnablePageAB.LIZIZ.getValue(), videoItemParams.getEventType())) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(context, "context");
        if (viewGroup == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, this.a)) == null) {
            return new View(context);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
