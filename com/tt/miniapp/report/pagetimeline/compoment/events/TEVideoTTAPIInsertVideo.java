package com.tt.miniapp.report.pagetimeline.compoment.events;

import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class TEVideoTTAPIInsertVideo extends TEVideoBaseSingle {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TEVideoTTAPIInsertVideo(String routeId, VideoModelWrap videoModelWrap) {
        super("ttapi_insert_video", routeId, videoModelWrap);
        Intrinsics.checkNotNullParameter(routeId, "routeId");
    }
}
