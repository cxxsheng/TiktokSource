package com.bytedance.android.shopping.store.home.event;

import com.bytedance.android.ec.core.event.BaseEventContext;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class StoreEventContext extends BaseEventContext {
    public final ECStoreViewModel viewModel;

    public final ECStoreViewModel getViewModel() {
        return this.viewModel;
    }

    public StoreEventContext(ECStoreViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
    }
}
