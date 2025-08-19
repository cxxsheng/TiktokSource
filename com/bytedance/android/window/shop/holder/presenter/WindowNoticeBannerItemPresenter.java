package com.bytedance.android.window.shop.holder.presenter;

import X.AnonymousClass0407;
import X.C607190Nkw;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowNoticeBannerItemPresenter extends ECWindowHolderBaseFragmentPresenter {
    public final Lazy d;
    public C607190Nkw e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowNoticeBannerItemPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 611));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.bytedance.android.window.shop.repository.tab.entity.WindowSyncNoticeBannerVO");
        C607190Nkw c607190Nkw = (C607190Nkw) qModel;
        this.e = c607190Nkw;
        this.d.getValue();
        View view = getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.ec.window.base.recommend.widget.WindowRecommendBannerNoticeView");
        ((AnonymousClass0407) view).getTextView().setText(c607190Nkw.j);
    }
}
