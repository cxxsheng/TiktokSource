package com.bytedance.android.shopping.store.shopfeed;

import X.AbstractC602800Ndr;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.store.common.uiext.ExtensionsKt;
import com.bytedance.android.ec.store.status.LazyStatusView;
import com.bytedance.android.shopping.store.shopfeed.presenter.BaseShopFeedStatusPresenter;
import com.bytedance.android.shopping.store.shopfeed.presenter.ECShopMomentFlowGuidePresenter;
import com.bytedance.android.shopping.store.shopfeed.presenter.ECShopMomentFlowListPresenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopMomentFlowRootModule extends QUIModule {
    public final View a;
    public final Fragment b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECShopMomentFlowRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        final Fragment fragment = this.b;
        qGroupPresenter.add(new AbstractC602800Ndr(fragment) { // from class: X.0Ndu
            @Override // X.AbstractC602800Ndr
            public final Integer T() {
                return -1;
            }

            @Override // X.AbstractC602800Ndr
            public final int U() {
                return ExtensionsKt.LIZ(16);
            }

            @Override // X.AbstractC602800Ndr
            public final int V() {
                return ExtensionsKt.LIZ(54);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment);
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }
        });
        final Fragment fragment2 = this.b;
        qGroupPresenter.add(new BaseShopFeedStatusPresenter(fragment2) { // from class: X.0NML
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment2);
                Intrinsics.checkNotNullParameter(fragment2, "fragment");
            }

            @Override // com.bytedance.android.shopping.store.shopfeed.presenter.BaseShopFeedStatusPresenter
            public final View T(LazyStatusView root) {
                Intrinsics.checkNotNullParameter(root, "root");
                return PluginResourcesKt.inflate(getQContext().context(), R.layout.__res_0x7f0d0e90, root, false);
            }
        });
        qGroupPresenter.add(new ECShopMomentFlowGuidePresenter(this.b));
        qGroupPresenter.add(new ECShopMomentFlowListPresenter(this.b));
        return qGroupPresenter;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECShopMomentFlowRootModule(Fragment fragment, View rootView) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = rootView;
        this.b = fragment;
    }
}
