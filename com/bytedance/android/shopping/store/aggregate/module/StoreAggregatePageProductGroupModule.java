package com.bytedance.android.shopping.store.aggregate.module;

import X.C596920NMp;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.shopping.store.aggregate.AggregatePageTypes;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class StoreAggregatePageProductGroupModule extends QUIModule {
    public final ViewGroup a;
    public final String b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "StoreAggregatePageProductGroupModule";
    }

    public final View LJIIZILJ() {
        Context context = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return PluginResourcesKt.inflate(PluginResourcesKt.pluginContext(context, true), R.layout.__res_0x7f0d33f5, this.a, false);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            return new C596920NMp(fragment);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        if (Intrinsics.areEqual(this.b, AggregatePageTypes.FULL_DISCOUNT.getType())) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.g_s_res_0x7f0a32c1);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            return CollectionsKt__CollectionsKt.listOf((Object[]) new QUIModule[]{new ShopAggregateFilterBarModule(LJIIZILJ()), new StoreAggregatePageProductListModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById)});
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.g_s_res_0x7f0a32c1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        return CollectionsKt__CollectionsKt.listOf((Object[]) new QUIModule[]{new StoreAggregatePageSortbarModule(LJIIZILJ()), new StoreAggregatePageProductListModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2)});
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreAggregatePageProductGroupModule(ViewGroup rootView, String str) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
        this.b = str;
    }
}
