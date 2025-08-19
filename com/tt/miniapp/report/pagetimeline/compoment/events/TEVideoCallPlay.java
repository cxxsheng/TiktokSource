package com.tt.miniapp.report.pagetimeline.compoment.events;

import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class TEVideoCallPlay extends TEVideoBaseSingle {
    public final boolean usePreSurface;

    public final boolean getUsePreSurface() {
        return this.usePreSurface;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TEVideoCallPlay(String routeId, VideoModelWrap videoModelWrap, boolean z) {
        super("call_play", routeId, videoModelWrap);
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        this.usePreSurface = z;
    }
}
