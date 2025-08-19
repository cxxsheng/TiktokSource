package com.ss.cast.discovery.ssdp;

import com.byted.cast.common.ContextManager;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* loaded from: classes43.dex */
public class CastSSDPSearchResponse extends CastSSDPResponse {
    public CastSSDPSearchResponse(ContextManager.CastContext castContext) {
        super(castContext);
        setStatusCode(CameraPositionSearchWaitTime.DEFAULT);
    }
}
