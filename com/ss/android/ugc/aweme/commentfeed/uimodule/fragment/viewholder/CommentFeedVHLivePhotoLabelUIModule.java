package com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.viewholder;

import X.C1035940cxJ;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentFeedVHLivePhotoLabelUIModule extends QUIModule {
    public final View a;
    public final CommentFeedFragment b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CommentFeedVHLivePhotoLabelUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new CommentFeedVHLivePhotoLabelPresenter(this.b);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (C1035940cxJ.LIZ(qModel)) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentFeedVHLivePhotoLabelUIModule(View livePhotoLabelContainer, CommentFeedFragment fragment) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(livePhotoLabelContainer, "livePhotoLabelContainer");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = livePhotoLabelContainer;
        this.b = fragment;
    }
}
