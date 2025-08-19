package com.tt.miniapp.report.pagetimeline.compoment.events;

import X.C1CCE;
import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class TEVideoOnSurfaceTextured extends TEVideoBaseSingle {
    public final boolean interceptResetVideoEngineSurface;
    public final C1CCE pluginInfo;

    public final boolean getInterceptResetVideoEngineSurface() {
        return this.interceptResetVideoEngineSurface;
    }

    public final C1CCE getPluginInfo() {
        return this.pluginInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TEVideoOnSurfaceTextured(String routeId, VideoModelWrap videoModelWrap, C1CCE c1cce, boolean z) {
        super("onSurfaceTextured", routeId, videoModelWrap);
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        this.pluginInfo = c1cce;
        this.interceptResetVideoEngineSurface = z;
    }
}
