package com.bytedance.android.window.shop.search.presenter;

import X.C0NT8;
import X.C0NTH;
import X.C0NTK;
import X.C0NTL;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.window.base.shop.ECWindowSortBarBasePresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowSearchResultOrderTypePresenter extends ECWindowSortBarBasePresenter {
    public final Lazy d;
    public boolean e;
    public final C0NTK f;
    public final C0NTL g;
    public final C0NTH h;

    public final C0NT8 LLJL() {
        return (C0NT8) this.d.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowSearchResultOrderTypePresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 836));
        this.f = new C0NTK(this);
        this.g = new C0NTL(this);
        this.h = new C0NTH(this);
    }
}
