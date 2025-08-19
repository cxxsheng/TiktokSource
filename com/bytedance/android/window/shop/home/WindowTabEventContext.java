package com.bytedance.android.window.shop.home;

import com.bytedance.android.ec.core.event.BaseEventContext;
import com.bytedance.android.ec.core.event.eventdumper.EventParamProvider;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowTabEventContext extends BaseEventContext {
    public final BaseWindowTabViewModel viewModel;

    @EventParamProvider("classification_sub_tab_id")
    public final String getSubTabId() {
        return this.viewModel.g;
    }

    @EventParamProvider("classification_tab_id")
    public final String getTabId() {
        return this.viewModel.f;
    }

    @EventParamProvider("classification_tab")
    public final String getTabName() {
        String str = this.viewModel.e;
        if (str == null) {
            return "";
        }
        return str;
    }

    public WindowTabEventContext(BaseWindowTabViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
    }
}
