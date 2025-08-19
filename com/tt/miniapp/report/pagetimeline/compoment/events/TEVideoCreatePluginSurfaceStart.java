package com.tt.miniapp.report.pagetimeline.compoment.events;

import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class TEVideoCreatePluginSurfaceStart extends TEVideoBaseSingle {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TEVideoCreatePluginSurfaceStart(String routeId, VideoModelWrap videoModelWrap) {
        super("pre_create_plugin_surface", routeId, videoModelWrap);
        Intrinsics.checkNotNullParameter(routeId, "routeId");
    }
}
