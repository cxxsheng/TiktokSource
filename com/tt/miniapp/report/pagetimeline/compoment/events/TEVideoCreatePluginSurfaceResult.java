package com.tt.miniapp.report.pagetimeline.compoment.events;

import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class TEVideoCreatePluginSurfaceResult extends TEVideoBaseSingleResultType {
    public final String requestId;

    public final String getRequestId() {
        return this.requestId;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TEVideoCreatePluginSurfaceResult(String routeId, VideoModelWrap videoModelWrap, String requestId, String resultType) {
        super("pre_create_plugin_surface_result", routeId, videoModelWrap, resultType);
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        this.requestId = requestId;
    }
}
