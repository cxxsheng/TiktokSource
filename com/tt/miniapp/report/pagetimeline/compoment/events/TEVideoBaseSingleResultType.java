package com.tt.miniapp.report.pagetimeline.compoment.events;

import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class TEVideoBaseSingleResultType extends TEVideoBase {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TEVideoBaseSingleResultType(String eventName, String routeId, VideoModelWrap videoModelWrap, String resultType) {
        super(eventName, routeId, videoModelWrap, resultType, 0, "errorMsg");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
    }
}
