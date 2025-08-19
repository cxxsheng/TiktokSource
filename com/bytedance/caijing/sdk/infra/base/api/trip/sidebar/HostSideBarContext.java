package com.bytedance.caijing.sdk.infra.base.api.trip.sidebar;

import android.content.Context;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class HostSideBarContext {
    public final ComponentUiType componentUiType;
    public final Context context;
    public final Map<String, Object> data;

    public final ComponentUiType getComponentUiType() {
        return this.componentUiType;
    }

    public final Context getContext() {
        return this.context;
    }

    public final Map<String, Object> getData() {
        return this.data;
    }

    public HostSideBarContext(Context context, ComponentUiType componentUiType, Map<String, Object> data) {
        Intrinsics.checkNotNullParameter(componentUiType, "componentUiType");
        Intrinsics.checkNotNullParameter(data, "data");
        this.context = context;
        this.componentUiType = componentUiType;
        this.data = data;
    }
}
