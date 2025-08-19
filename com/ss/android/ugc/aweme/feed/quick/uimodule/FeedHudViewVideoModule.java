package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C1HPI;
import X.C20058113Tk;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedHudViewVideoModule extends QUIModule {
    public final View a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedHudViewVideoModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C1HPI();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedHudViewVideoModule(View selfView) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(selfView, "selfView");
        this.a = selfView;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (C20058113Tk.LIZ()) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }
}
