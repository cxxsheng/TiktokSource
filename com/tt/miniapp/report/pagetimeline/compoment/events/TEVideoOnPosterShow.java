package com.tt.miniapp.report.pagetimeline.compoment.events;

import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class TEVideoOnPosterShow extends TEVideoBaseSingleResultType {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TEVideoOnPosterShow(String routeId, VideoModelWrap videoModelWrap, String resultType) {
        super("onPosterShow", routeId, videoModelWrap, resultType);
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
    }
}
