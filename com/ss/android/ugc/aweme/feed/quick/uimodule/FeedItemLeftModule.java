package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C19452010wl;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.pad.exp.FeedLargeScreenAdaption;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedBasicModeModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedItemLeftModule extends FeedBasicModeModule {
    public final View a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedItemLeftModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new QPresenter() { // from class: X.0Vr3
            public boolean a;

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                if ((qModel instanceof VideoItemParams) && !this.a) {
                    Object parent = getView().getParent();
                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                    C814870Vr8.LIZ(new BreakPointConfig((View) parent), new ALambdaS903S0100000_19(this, 462));
                    this.a = true;
                }
            }
        };
    }

    public FeedItemLeftModule(View feedItemLeftView) {
        Intrinsics.checkNotNullParameter(feedItemLeftView, "feedItemLeftView");
        this.a = feedItemLeftView;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (((qModel instanceof VideoItemParams) && C19452010wl.LIZIZ.LJFF().LJ(((VideoItemParams) qModel).getAweme())) || !FeedLargeScreenAdaption.LIZIZ()) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }
}
