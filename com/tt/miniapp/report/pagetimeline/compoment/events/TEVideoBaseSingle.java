package com.tt.miniapp.report.pagetimeline.compoment.events;

import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class TEVideoBaseSingle extends TEVideoBase {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TEVideoBaseSingle(String eventName, String routeId, VideoModelWrap videoModelWrap) {
        super(eventName, routeId, videoModelWrap, "success", 0, "errorMsg");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(routeId, "routeId");
    }
}
