package com.bytedance.android.window.shop.holder.factory;

import X.AnonymousClass0407;
import X.C0NM0;
import X.C606080Nj9;
import android.content.Context;
import androidx.fragment.app.Fragment;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowProductHolderFactory$windowHolderCreators$13 extends FunctionReferenceImpl implements Function2<Fragment, C606080Nj9, C0NM0> {
    public WindowProductHolderFactory$windowHolderCreators$13(Object obj) {
        super(2, obj, WindowProductHolderFactory.class, "createHotsaleTitleHolder", "createHotsaleTitleHolder(Landroidx/fragment/app/Fragment;Lcom/bytedance/android/ec/window/base/common/typeddata/WindowTypedDataCache;)Lcom/bytedance/android/window/shop/holder/WindowHotsaleTitleHolder;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final C0NM0 invoke(Fragment p0, C606080Nj9 p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.receiver.getClass();
        Context contextRequireContext = p0.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        AnonymousClass0407 anonymousClass0407 = new AnonymousClass0407(contextRequireContext);
        anonymousClass0407.setPadding(anonymousClass0407.getPaddingLeft(), 0, anonymousClass0407.getPaddingRight(), 0);
        return new C0NM0(anonymousClass0407);
    }
}
