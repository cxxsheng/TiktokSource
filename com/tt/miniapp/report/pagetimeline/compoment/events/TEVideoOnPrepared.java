package com.tt.miniapp.report.pagetimeline.compoment.events;

import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class TEVideoOnPrepared extends TEVideoBaseSingle {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TEVideoOnPrepared(String routeId, VideoModelWrap videoModelWrap) {
        super("onPrepared", routeId, videoModelWrap);
        Intrinsics.checkNotNullParameter(routeId, "routeId");
    }
}
