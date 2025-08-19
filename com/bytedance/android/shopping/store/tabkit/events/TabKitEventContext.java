package com.bytedance.android.shopping.store.tabkit.events;

import X.C603250Nea;
import com.bytedance.android.ec.core.event.BaseEventContext;
import com.bytedance.android.ec.core.event.eventdumper.EventParamProvider;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class TabKitEventContext extends BaseEventContext {
    public final C603250Nea tabKitViewModel;

    public final C603250Nea getTabKitViewModel() {
        return this.tabKitViewModel;
    }

    @EventParamProvider("page_type")
    public final String getPageType() {
        Integer value = this.tabKitViewModel.a.getValue();
        if (value != null && value.intValue() == 0) {
            return "brand_channel_all";
        }
        return "brand_channel_half";
    }

    public TabKitEventContext(C603250Nea tabKitViewModel) {
        Intrinsics.checkNotNullParameter(tabKitViewModel, "tabKitViewModel");
        this.tabKitViewModel = tabKitViewModel;
    }
}
