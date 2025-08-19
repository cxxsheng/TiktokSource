package com.tt.miniapp.report.pagetimeline.compoment.events;

import X.C1CCE;
import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class TEVideoUsePreCreatePluginSurface extends TEVideoBase {
    public final String embedId;
    public final C1CCE pluginInfo;

    public final String getEmbedId() {
        return this.embedId;
    }

    public final C1CCE getPluginInfo() {
        return this.pluginInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TEVideoUsePreCreatePluginSurface(String routeId, VideoModelWrap videoModelWrap, String embedId, C1CCE c1cce, String resultType) {
        super("use_pre_create_plugin", routeId, videoModelWrap, resultType, 0, "errorMsg");
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(embedId, "embedId");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        this.embedId = embedId;
        this.pluginInfo = c1cce;
    }
}
