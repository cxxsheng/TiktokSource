package com.ss.android.ugc.aweme.dislike.module;

import X.C817100Vuj;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.dislike.presenter.FeedDislikePresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedBasicModeModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedDislikeModule extends FeedBasicModeModule {
    public static final /* synthetic */ int c = 0;
    public final int a;
    public final FeedDislikePresenter b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedDislikeModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel == null) {
            return this.a;
        }
        return C817100Vuj.LIZIZ(qModel);
    }

    public FeedDislikeModule(int i, int i2) {
        super(i);
        this.a = i2;
        this.b = new FeedDislikePresenter();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C817100Vuj.LIZ(context);
    }
}
