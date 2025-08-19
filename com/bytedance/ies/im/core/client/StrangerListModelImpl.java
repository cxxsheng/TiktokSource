package com.bytedance.ies.im.core.client;

import X.AbstractC20455714uG;
import X.InterfaceC1860300yOv;
import com.bytedance.im.core.client.mi.StrangerQueryType;
import com.bytedance.im.core.model.IStrangerListModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class StrangerListModelImpl implements InterfaceC1860300yOv {
    public final int a;
    public final Lazy b;

    public final IStrangerListModel LIZIZ() {
        return (IStrangerListModel) this.b.getValue();
    }

    public final void LIZ(AbstractC20455714uG observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        LIZIZ().Kh(observer);
    }

    public StrangerListModelImpl(int i, StrangerQueryType strangerQueryType) {
        this.a = i;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS566S0200000_41(this, strangerQueryType, 23));
    }
}
