package com.bytedance.android.shopping.store.search.module;

import X.C363010E4y;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ShopSearchGroupModule extends QUIModule {
    public final ViewGroup a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ShopSearchGroupModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C363010E4y();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return CollectionsKt__CollectionsKt.mutableListOf(new ShopSearchTitleModule(this.a), new ShopSearchMiddlePageModule(this.a), new ShopSearchSugListModule(this.a));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShopSearchGroupModule(ViewGroup rootView) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }
}
