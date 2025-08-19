package com.bytedance.android.page_params.base;

import X.InterfaceC1673010tWq;
import X.InterfaceC1678950tgQ;
import android.os.Bundle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class BasePageData implements InterfaceC1673010tWq {
    public final Lazy _proxy$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 42));
    public Bundle originBundle;

    @Override // X.InterfaceC1673010tWq
    public InterfaceC1678950tgQ get_proxy() {
        return (InterfaceC1678950tgQ) this._proxy$delegate.getValue();
    }

    @Override // X.InterfaceC1673010tWq, X.InterfaceC1678950tgQ
    public void clearSingleton() {
        get_proxy().clearSingleton();
    }

    @Override // X.InterfaceC1678950tgQ
    public void update() {
        get_proxy().update();
    }

    @Override // X.InterfaceC1673010tWq
    public Bundle getOriginBundle() {
        Bundle bundle = this.originBundle;
        if (bundle == null) {
            Intrinsics.throwUninitializedPropertyAccessException("originBundle");
        }
        return bundle;
    }

    @Override // X.InterfaceC1678950tgQ
    public void bindData(Bundle bundle) {
        get_proxy().bindData(bundle);
    }

    public void setOriginBundle(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<set-?>");
        this.originBundle = bundle;
    }

    @Override // X.InterfaceC1678950tgQ
    public void updateToBundle(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        get_proxy().updateToBundle(bundle);
    }
}
