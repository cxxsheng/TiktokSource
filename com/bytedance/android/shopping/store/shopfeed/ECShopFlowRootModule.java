package com.bytedance.android.shopping.store.shopfeed;

import X.AbstractC602800Ndr;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.store.common.uiext.ExtensionsKt;
import com.bytedance.android.shopping.store.shopfeed.presenter.BaseShopFeedStatusPresenter;
import com.bytedance.android.shopping.store.shopfeed.presenter.ECShopFlowShopListPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopFlowRootModule extends QUIModule {
    public final View a;
    public final Fragment b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECShopFlowRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        final Fragment fragment = this.b;
        qGroupPresenter.add(new AbstractC602800Ndr(fragment) { // from class: X.0Nds
            @Override // X.AbstractC602800Ndr
            public final int U() {
                return ExtensionsKt.LIZ(11);
            }

            @Override // X.AbstractC602800Ndr
            public final int V() {
                return ExtensionsKt.LIZ(53);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment);
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }
        });
        qGroupPresenter.add(new ECShopFlowShopListPresenter(this.b));
        final Fragment fragment2 = this.b;
        qGroupPresenter.add(new BaseShopFeedStatusPresenter(fragment2) { // from class: X.0NMM
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment2);
                Intrinsics.checkNotNullParameter(fragment2, "fragment");
            }
        });
        return qGroupPresenter;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECShopFlowRootModule(Fragment fragment, View rootView) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = rootView;
        this.b = fragment;
    }
}
