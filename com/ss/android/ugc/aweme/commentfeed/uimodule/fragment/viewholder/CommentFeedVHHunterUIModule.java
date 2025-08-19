package com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.viewholder;

import X.C1036750cyc;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentFeedVHHunterUIModule extends QUIModule {
    public final HunterContainerView a;
    public final CommentFeedFragment b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CommentFeedVHHunterUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C1036750cyc(this.a, this.b);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentFeedVHHunterUIModule(HunterContainerView hunterContainer, CommentFeedFragment fragment) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(hunterContainer, "hunterContainer");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = hunterContainer;
        this.b = fragment;
    }
}
