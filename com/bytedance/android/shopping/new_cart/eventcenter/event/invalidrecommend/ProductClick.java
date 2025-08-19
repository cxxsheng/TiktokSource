package com.bytedance.android.shopping.new_cart.eventcenter.event.invalidrecommend;

import X.C0E62;
import X.C0E64;
import X.C0E66;
import X.C0E67;
import X.C360930Dyi;
import com.bytedance.android.shopping.new_cart.utils.CartSettingUtils;
import com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes53.dex */
public final class ProductClick extends C0E64 {
    public final C360930Dyi LIZ;
    public final CartViewModel LIZIZ;

    public ProductClick(C360930Dyi c360930Dyi) {
        CartViewModel cartVM = c360930Dyi.LIZ;
        Intrinsics.checkNotNullParameter(cartVM, "cartVM");
        this.LIZ = c360930Dyi;
        this.LIZIZ = cartVM;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, X.0E66] */
    @Override // X.C0E64
    public final C0E66 LIZJ(C0E62 input) {
        Intrinsics.checkNotNullParameter(input, "input");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = C0E67.LIZJ(false, null, null, 7);
        Lazy lazy = CartSettingUtils.LIZ;
        CartSettingUtils.LIZ(new ALambdaS281S0300000_7(input, (C0E62) this, (ProductClick) objectRef, (Ref.ObjectRef<C0E66>) 46));
        return (C0E66) objectRef.element;
    }
}
