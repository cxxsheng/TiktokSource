package com.bytedance.android.shopping.store.aggregate.module;

import X.C0NVE;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class StoreAggregatePageGroupModule extends QUIModule {
    public final View a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "StoreAggregatePageGroupModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C0NVE();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreAggregatePageGroupModule(View fragmentContainer) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(fragmentContainer, "fragmentContainer");
        this.a = fragmentContainer;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }
}
