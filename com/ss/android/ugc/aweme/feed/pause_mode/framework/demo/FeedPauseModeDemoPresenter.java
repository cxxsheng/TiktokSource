package com.ss.android.ugc.aweme.feed.pause_mode.framework.demo;

import X.C0ODC;
import X.InterfaceC1659530tB6;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.service.AbsFeedPauseModePresenter;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedPauseModeDemoPresenter extends AbsFeedPauseModePresenter {
    @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.AbsFeedPauseModePresenter, X.C03XX
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.AbsFeedPauseModePresenter, X.C03XX
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.AbsFeedPauseModePresenter, X.C03XX
    public final void onUnBind() {
    }

    @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.AbsFeedPauseModePresenter, X.C03XX
    public final void onShow() {
        View view = this.LIZ;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.AbsFeedPauseModePresenter, X.C03XX
    public final void LIZIZ(String str) {
    }

    @Override // com.ss.android.ugc.aweme.feed.pause_mode.framework.service.AbsFeedPauseModePresenter, X.C03XX
    public final void LIZLLL(View view, VideoItemParams params) {
        FeedPlayerContext feedPlayerContext;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(params, "params");
        super.LIZLLL(view, params);
        InterfaceC1659530tB6 interfaceC1659530tB6LJFF = LJFF();
        if (interfaceC1659530tB6LJFF != null && (feedPlayerContext = interfaceC1659530tB6LJFF.feedPlayerContext()) != null) {
            C0ODC.LIZIZ(feedPlayerContext.LIZIZ.feedPlayerViewProxy().LIZ(params.getAweme()), new ALambdaS885S0100000_1(view, 161));
        }
    }
}
