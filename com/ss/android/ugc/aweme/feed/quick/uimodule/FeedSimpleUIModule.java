package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C815100VrV;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.quick.presenter.adaptation.ViewHolderAdaptationPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class FeedSimpleUIModule extends QUIModule {
    public final View a;
    public final QGroupPresenter b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedSimpleUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedSimpleUIModule(View quickRoot) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(quickRoot, "quickRoot");
        this.a = quickRoot;
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new ViewHolderAdaptationPresenter(quickRoot));
        QGroupPresenter videoPinchPresenter = FeedPinchService.INSTANCE.getVideoPinchPresenter(quickRoot);
        if (videoPinchPresenter != null) {
            qGroupPresenter.add(videoPinchPresenter);
        }
        qGroupPresenter.add(new C815100VrV());
        this.b = qGroupPresenter;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }
}
