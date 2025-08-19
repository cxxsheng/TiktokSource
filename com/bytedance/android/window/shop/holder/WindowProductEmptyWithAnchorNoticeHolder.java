package com.bytedance.android.window.shop.holder;

import X.C0NOU;
import X.C607330NlA;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.bytedance.android.window.shop.holder.presenter.ECWindowHolderBaseFragmentPresenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowProductEmptyWithAnchorNoticeHolder extends C0NOU<C607330NlA> {
    @Override // X.C0NL6
    public final boolean o2() {
        return true;
    }

    public static final class AnchorPresenter extends ECWindowHolderBaseFragmentPresenter {
        public final Lazy d;

        @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
        public final void onBind(QModel qModel) {
            this.d.getValue();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnchorPresenter(Fragment fragment) {
            super(fragment);
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 572));
        }
    }

    @Override // X.C0NOU
    public final QIPresenter q2(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return new AnchorPresenter(fragment);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public WindowProductEmptyWithAnchorNoticeHolder(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
        Context contextRequireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        super(fragment, IAsyncInflater.DefaultImpls.getView$default(companion.get(contextRequireContext), R.layout.__res_0x7f0d0e87, null, false, 4, null));
    }
}
