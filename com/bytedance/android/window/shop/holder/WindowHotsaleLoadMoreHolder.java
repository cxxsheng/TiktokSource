package com.bytedance.android.window.shop.holder;

import X.C0NOU;
import X.C0NP0;
import X.C0NP2;
import X.C0NP3;
import android.content.Context;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.bytedance.android.window.shop.holder.WindowHotsaleLoadMoreHolder;
import com.bytedance.android.window.shop.holder.presenter.ECWindowHolderBaseFragmentPresenter;
import com.bytedance.android.window.shop.home.ECWindowParam;
import com.bytedance.android.window.shop.home.tab.WindowTabEventReporter;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowHotsaleLoadMoreHolder extends C0NOU<C0NP3> {
    public C0NP0 w;

    @Override // X.C0NL6
    public final boolean o2() {
        return true;
    }

    public static final class ShopWindowLoadMorePresenter extends ECWindowHolderBaseFragmentPresenter {
        public final Lazy d;
        public C0NP2 e;
        public final Lazy f;
        public C0NP3 g;
        public boolean h;
        public final Lazy i;

        public final void LLJLILLLLZIIL(C0NP3 c0np3) {
            if (c0np3 == null) {
                return;
            }
            ((TextView) this.f.getValue()).setText(String.valueOf(c0np3.j.size()));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShopWindowLoadMorePresenter(Fragment fragment) {
            super(fragment);
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 562));
            this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 563));
            this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 45));
        }

        @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
        public final void onBind(QModel qModel) {
            this.d.getValue();
            Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.bytedance.android.window.shop.repository.tab.entity.hotsale.WindowLiveHotLoadMoreProductVO");
            C0NP3 c0np3 = (C0NP3) qModel;
            this.g = c0np3;
            if (!this.h) {
                this.h = true;
                ECWindowViewModel reporter = LLJJL();
                ECWindowParam shopParam = LLJJL().i;
                int i = c0np3.k;
                Intrinsics.checkNotNullParameter(reporter, "reporter");
                Intrinsics.checkNotNullParameter(shopParam, "shopParam");
                WindowTabEventReporter.LJFF(reporter, shopParam, Integer.valueOf(i), "live_top_list_more_show");
            }
            LLJLILLLLZIIL(c0np3);
        }
    }

    @Override // X.C0NOU
    public final QIPresenter q2(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ShopWindowLoadMorePresenter shopWindowLoadMorePresenter = new ShopWindowLoadMorePresenter(fragment);
        shopWindowLoadMorePresenter.e = new C0NP2() { // from class: X.0NP1
            @Override // X.C0NP2
            public final void LIZ(List<? extends C607030Nkg> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                WindowHotsaleLoadMoreHolder windowHotsaleLoadMoreHolder = this.LIZ;
                C0NP0 c0np0 = windowHotsaleLoadMoreHolder.w;
                if (c0np0 != null) {
                    c0np0.LIZIZ(windowHotsaleLoadMoreHolder.getLayoutPosition(), list);
                }
            }

            @Override // X.C0NP2
            public final void LIZIZ(C0NP3 loadMoreVO, List<? extends C607030Nkg> list) {
                Intrinsics.checkNotNullParameter(loadMoreVO, "loadMoreVO");
                Intrinsics.checkNotNullParameter(list, "list");
                WindowHotsaleLoadMoreHolder windowHotsaleLoadMoreHolder = this.LIZ;
                C0NP0 c0np0 = windowHotsaleLoadMoreHolder.w;
                if (c0np0 != null) {
                    c0np0.LIZ(windowHotsaleLoadMoreHolder.getLayoutPosition(), loadMoreVO, list);
                }
            }
        };
        return shopWindowLoadMorePresenter;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public WindowHotsaleLoadMoreHolder(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
        Context contextRequireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        super(fragment, IAsyncInflater.DefaultImpls.getView$default(companion.get(contextRequireContext), R.layout.__res_0x7f0d0e5a, null, false, 4, null));
    }
}
