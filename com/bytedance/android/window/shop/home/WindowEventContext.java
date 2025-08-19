package com.bytedance.android.window.shop.home;

import X.C337620D5h;
import com.bytedance.android.ec.core.event.BaseEventContext;
import com.bytedance.android.ec.core.event.eventdumper.EventParamProvider;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowEventContext extends BaseEventContext {
    public final ECWindowViewModel viewModel;

    @EventParamProvider("follow_status")
    public final String getFollowStatus() {
        return String.valueOf(C337620D5h.LJFF(0, this.viewModel.i.getFollowStatus()));
    }

    public WindowEventContext(ECWindowViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
    }

    public final void init(Map<String, String> newParams) {
        Intrinsics.checkNotNullParameter(newParams, "newParams");
        for (Map.Entry<String, String> entry : newParams.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (value != null) {
                getExtraParams().put(key, value);
            }
        }
    }
}
