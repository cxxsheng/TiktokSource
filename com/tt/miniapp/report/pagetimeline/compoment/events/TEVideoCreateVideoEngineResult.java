package com.tt.miniapp.report.pagetimeline.compoment.events;

import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class TEVideoCreateVideoEngineResult extends TEVideoBaseSingleResultType {
    public final boolean isPreCreated;

    public final boolean isPreCreated() {
        return this.isPreCreated;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TEVideoCreateVideoEngineResult(String routeId, VideoModelWrap videoModelWrap, boolean z, String resultType) {
        super("create_tt_video_engine_result", routeId, videoModelWrap, resultType);
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        this.isPreCreated = z;
    }
}
