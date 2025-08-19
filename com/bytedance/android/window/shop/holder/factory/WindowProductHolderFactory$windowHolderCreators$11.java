package com.bytedance.android.window.shop.holder.factory;

import X.C0NOU;
import X.C596710NLu;
import X.C606080Nj9;
import X.C608260Nmf;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.window.shop.holder.presenter.WindowProductStoreEntryPresenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowProductHolderFactory$windowHolderCreators$11 extends FunctionReferenceImpl implements Function2<Fragment, C606080Nj9, C596710NLu> {
    public WindowProductHolderFactory$windowHolderCreators$11(Object obj) {
        super(2, obj, WindowProductHolderFactory.class, "createStoreEntryHolder", "createStoreEntryHolder(Landroidx/fragment/app/Fragment;Lcom/bytedance/android/ec/window/base/common/typeddata/WindowTypedDataCache;)Lcom/bytedance/android/window/shop/holder/WindowStoreEntranceHolder;", 0);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0NLu] */
    @Override // kotlin.jvm.functions.Function2
    public final C596710NLu invoke(final Fragment p0, C606080Nj9 p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.receiver.getClass();
        return new C0NOU<C608260Nmf>(p0) { // from class: X.0NLu
            @Override // X.C0NL6
            public final boolean o2() {
                return true;
            }

            @Override // X.C0NOU
            public final QIPresenter q2(Fragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return new WindowProductStoreEntryPresenter();
            }

            /* JADX WARN: Illegal instructions before constructor call */
            {
                Intrinsics.checkNotNullParameter(p0, "fragment");
                View viewInflate = LayoutInflater.from(p0.requireContext()).inflate(R.layout.__res_0x7f0d0e5b, (ViewGroup) null);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, new RecyclerView.LayoutParams(-1, -2));
                Intrinsics.checkNotNullExpressionValue(viewInflate, "apply(...)");
                super(p0, viewInflate);
            }
        };
    }
}
