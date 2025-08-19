package com.ss.android.ugc.aweme.detail.extensions.ui;

import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public abstract class DetailFeedQPresenter<PARAM extends FeedParam> extends QPresenter {
    public final IDetailFeedContext<PARAM> detailFeedContext;
    public final Lazy feedContext$delegate;
    public final Lazy feedParam$delegate;

    public void onFirstBind(QModel qModel) {
    }

    public final IDetailFeedContext<PARAM> getDetailFeedContext() {
        return this.detailFeedContext;
    }

    public final InterfaceC1659530tB6 getFeedContext() {
        return (InterfaceC1659530tB6) this.feedContext$delegate.getValue();
    }

    public final PARAM getFeedParam() {
        return (PARAM) this.feedParam$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onBind(QModel qModel) {
        if (!hasBind()) {
            onFirstBind(qModel);
        }
    }

    public DetailFeedQPresenter(IDetailFeedContext<PARAM> detailFeedContext) {
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.detailFeedContext = detailFeedContext;
        this.feedContext$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 177));
        this.feedParam$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 178));
    }
}
