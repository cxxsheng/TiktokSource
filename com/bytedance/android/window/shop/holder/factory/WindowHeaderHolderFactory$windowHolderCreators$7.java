package com.bytedance.android.window.shop.holder.factory;

import X.C0NOU;
import X.C595990NJa;
import X.C596070NJi;
import X.C606080Nj9;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.window.shop.holder.presenter.ECWindowHolderBaseFragmentPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowHeaderHolderFactory$windowHolderCreators$7 extends FunctionReferenceImpl implements Function2<Fragment, C606080Nj9, C596070NJi> {
    public WindowHeaderHolderFactory$windowHolderCreators$7(Object obj) {
        super(2, obj, WindowHeaderHolderFactory.class, "createHeaderLastEmptyHolder", "createHeaderLastEmptyHolder(Landroidx/fragment/app/Fragment;Lcom/bytedance/android/ec/window/base/common/typeddata/WindowTypedDataCache;)Lcom/bytedance/android/window/shop/holder/WindowHeaderLastEmptyHolder;", 0);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0NJi] */
    @Override // kotlin.jvm.functions.Function2
    public final C596070NJi invoke(final Fragment p0, C606080Nj9 p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.receiver.getClass();
        return new C0NOU<C595990NJa>(p0) { // from class: X.0NJi
            @Override // X.C0NOU
            public final QIPresenter q2(final Fragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return new ECWindowHolderBaseFragmentPresenter(fragment) { // from class: X.0NM3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(fragment);
                        Intrinsics.checkNotNullParameter(fragment, "fragment");
                    }

                    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
                    public final void onBind(QModel qModel) {
                        C609560Nol c609560NolLIZ = C609960NpP.LIZ(LLJJL().i.getLifecycleMonitorId());
                        if (c609560NolLIZ != null) {
                            c609560NolLIZ.LJIJJLI();
                        }
                    }
                };
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(p0, new View(p0.getContext()));
                Intrinsics.checkNotNullParameter(p0, "fragment");
            }
        };
    }
}
