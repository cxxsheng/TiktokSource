package com.tt.miniapp.report.pagetimeline.compoment.events;

import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class TEVideoCreateComponentResult extends TEVideoBaseSingle {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TEVideoCreateComponentResult(String routeId, VideoModelWrap videoModelWrap) {
        super("create_component_result", routeId, videoModelWrap);
        Intrinsics.checkNotNullParameter(routeId, "routeId");
    }
}
