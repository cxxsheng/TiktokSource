package com.bytedance.android.window.shop.holder.factory;

import X.C0NOU;
import X.C596060NJh;
import X.C606080Nj9;
import X.C610080Npb;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.bytedance.android.window.shop.holder.presenter.WindowHeaderBubbleItemPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowHeaderHolderFactory$windowHolderCreators$3 extends FunctionReferenceImpl implements Function2<Fragment, C606080Nj9, C596060NJh> {
    public WindowHeaderHolderFactory$windowHolderCreators$3(Object obj) {
        super(2, obj, WindowHeaderHolderFactory.class, "createHeaderBubbleHolder", "createHeaderBubbleHolder(Landroidx/fragment/app/Fragment;Lcom/bytedance/android/ec/window/base/common/typeddata/WindowTypedDataCache;)Lcom/bytedance/android/window/shop/holder/WindowHeaderBubbleHolder;", 0);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0NJh] */
    @Override // kotlin.jvm.functions.Function2
    public final C596060NJh invoke(final Fragment p0, C606080Nj9 p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.receiver.getClass();
        return new C0NOU<C610080Npb>(p0) { // from class: X.0NJh
            @Override // X.C0NOU
            public final QIPresenter q2(Fragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return new WindowHeaderBubbleItemPresenter(fragment);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(p0, new LinearLayout(p0.getContext()));
                Intrinsics.checkNotNullParameter(p0, "fragment");
            }
        };
    }
}
