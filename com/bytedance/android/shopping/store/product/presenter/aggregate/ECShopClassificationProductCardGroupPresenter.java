package com.bytedance.android.shopping.store.product.presenter.aggregate;

import X.AbstractC605080NhX;
import X.C604640Ngp;
import X.C604650Ngq;
import X.InterfaceC605120Nhb;
import X.InterfaceC605310Nhu;
import androidx.fragment.app.Fragment;
import com.bytedance.android.shopping.store.aggregate.viewmodel.ShopAggregatePageProductViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS159S0101000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopClassificationProductCardGroupPresenter extends AbstractC605080NhX {
    public final Lazy j;
    public final C604650Ngq k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7275m;
    public final C604640Ngp n;

    @Override // X.AbstractC605080NhX
    public final InterfaceC605310Nhu LLJLIL() {
        return this.n;
    }

    @Override // X.AbstractC605080NhX
    public final InterfaceC605120Nhb LLJLILLLLZIIL() {
        return this.k;
    }

    public final ShopAggregatePageProductViewModel LLJZ() {
        return (ShopAggregatePageProductViewModel) this.j.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECShopClassificationProductCardGroupPresenter(Fragment fragment, int i) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 499));
        this.k = new C604650Ngq(this);
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 498));
        this.f7275m = LazyKt__LazyJVMKt.lazy(new ALambdaS159S0101000_14(this, i, 5));
        this.n = new C604640Ngp(this, fragment);
    }
}
