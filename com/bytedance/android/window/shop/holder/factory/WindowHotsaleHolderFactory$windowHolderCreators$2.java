package com.bytedance.android.window.shop.holder.factory;

import X.AnonymousClass0407;
import X.C0NM0;
import X.C357840Dtj;
import X.C606080Nj9;
import android.content.Context;
import androidx.fragment.app.Fragment;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowHotsaleHolderFactory$windowHolderCreators$2 extends FunctionReferenceImpl implements Function2<Fragment, C606080Nj9, C0NM0> {
    public WindowHotsaleHolderFactory$windowHolderCreators$2(Object obj) {
        super(2, obj, WindowHotsaleHolderFactory.class, "createShopWindowHybridHotsaleTitleHolder", "createShopWindowHybridHotsaleTitleHolder(Landroidx/fragment/app/Fragment;Lcom/bytedance/android/ec/window/base/common/typeddata/WindowTypedDataCache;)Lcom/bytedance/android/window/shop/holder/WindowHotsaleTitleHolder;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final C0NM0 invoke(Fragment p0, C606080Nj9 p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.receiver.getClass();
        Context contextRequireContext = p0.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        AnonymousClass0407 anonymousClass0407 = new AnonymousClass0407(contextRequireContext);
        anonymousClass0407.setPadding(anonymousClass0407.getPaddingLeft(), C357840Dtj.LIZIZ(16), anonymousClass0407.getPaddingRight(), C357840Dtj.LIZIZ(4));
        return new C0NM0(anonymousClass0407);
    }
}
