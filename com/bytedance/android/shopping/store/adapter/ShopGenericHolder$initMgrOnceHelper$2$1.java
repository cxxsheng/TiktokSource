package com.bytedance.android.shopping.store.adapter;

import X.C0NOW;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class ShopGenericHolder$initMgrOnceHelper$2$1 extends FunctionReferenceImpl implements Function1<Fragment, QIPresenter> {
    public ShopGenericHolder$initMgrOnceHelper$2$1(Object obj) {
        super(1, obj, C0NOW.class, "generatePresenter", "generatePresenter(Landroidx/fragment/app/Fragment;)Lcom/ss/android/ugc/aweme/kiwi/presenter/QIPresenter;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final QIPresenter invoke(Fragment p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((C0NOW) this.receiver).j2(p0);
    }
}
