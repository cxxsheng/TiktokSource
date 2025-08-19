package com.ss.android.ugc.aweme.closefriends.feed.ui;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.quick.FamiliarFeedModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class CloseFriendsMomentPhotosModule extends FamiliarFeedModule {
    public final CloseFriendsMomentPhotosPresenter a;

    @Override // com.ss.android.ugc.aweme.familiar.quick.FamiliarFeedModule
    public final int LJIIZILJ() {
        return R.layout.__res_0x7f0d1016;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CloseFriendsMomentPhotosModule";
    }

    @Override // com.ss.android.ugc.aweme.familiar.quick.FamiliarFeedModule
    public final QIPresenter LJIJ() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloseFriendsMomentPhotosModule(View holderRootView) {
        super(R.id.dyb);
        Intrinsics.checkNotNullParameter(holderRootView, "holderRootView");
        this.a = new CloseFriendsMomentPhotosPresenter(holderRootView);
    }
}
