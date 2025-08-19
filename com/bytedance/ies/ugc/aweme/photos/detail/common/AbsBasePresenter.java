package com.bytedance.ies.ugc.aweme.photos.detail.common;

import X.AbstractC1078010e3A;
import X.C1068860doP;
import X.C1071310dsM;
import X.InterfaceC1067450dm8;
import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS855S0100000_24;

/* loaded from: classes18.dex */
public abstract class AbsBasePresenter<T extends C1071310dsM> extends AbstractC1078010e3A<T> {
    public final Lazy g = CommonUtilsKt.LJJIIZ(new ALambdaS855S0100000_24((AbsBasePresenter) this, 22));

    public final ChainLifecycleOwner LJJIJIIJIL() {
        return (ChainLifecycleOwner) this.g.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C1068860doP LJJIJIL() {
        return ((C1071310dsM) LJJI()).b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final SlidesDetailParams LJJIJL() {
        return ((C1071310dsM) LJJI()).b.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Aweme LJJIJLIJ() {
        return ((C1071310dsM) LJJI()).b.LIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final InterfaceC1067450dm8 LJJIL() {
        return ((C1071310dsM) LJJI()).c;
    }
}
