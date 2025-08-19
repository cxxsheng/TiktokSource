package com.ss.android.ugc.aweme.commentfeed.uimodule.fragment;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentFeedImageBottomUIModule extends QUIModule {
    public final ViewGroup a;
    public final CommentFeedFragment b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CommentFeedImageBottomUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new CommentFeedImageBottomPresenter(this.a, this.b);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentFeedImageBottomUIModule(ViewGroup bottomImageView, CommentFeedFragment fragment) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(bottomImageView, "bottomImageView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = bottomImageView;
        this.b = fragment;
    }
}
