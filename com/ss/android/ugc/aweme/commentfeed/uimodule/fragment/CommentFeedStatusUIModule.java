package com.ss.android.ugc.aweme.commentfeed.uimodule.fragment;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentFeedStatusUIModule extends QUIModule {
    public final View a;
    public final CommentFeedFragment b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CommentFeedStatusUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        DmtStatusView dmtStatusView;
        View view = this.a;
        if (view instanceof DmtStatusView) {
            dmtStatusView = (DmtStatusView) view;
        } else {
            dmtStatusView = null;
        }
        return new CommentFeedStatusPresenter(dmtStatusView, this.b);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentFeedStatusUIModule(View statusView, CommentFeedFragment fragment) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(statusView, "statusView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = statusView;
        this.b = fragment;
    }
}
