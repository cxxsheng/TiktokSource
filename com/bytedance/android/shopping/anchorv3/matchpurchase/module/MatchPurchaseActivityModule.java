package com.bytedance.android.shopping.anchorv3.matchpurchase.module;

import X.C342960DPv;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class MatchPurchaseActivityModule extends QUIModule {
    public final ViewGroup a;
    public C342960DPv b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MatchPurchaseActivityModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        C342960DPv c342960DPv = new C342960DPv();
        this.b = c342960DPv;
        return c342960DPv;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
        Context context = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return CollectionsKt__CollectionsJVMKt.listOf(new ShopBrandModule(companion.get(context).getView(R.layout.__res_0x7f0d34d3, this.a, false)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MatchPurchaseActivityModule(ViewGroup rootView) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }
}
