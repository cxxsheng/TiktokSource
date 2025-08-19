package com.ss.cast.discovery.ssdp;

import com.byted.cast.common.ContextManager;
import com.byted.cast.linkcommon.cybergarage.http.HTTP;
import com.byted.cast.linkcommon.cybergarage.http.HTTPRequest;

/* loaded from: classes43.dex */
public class CastSSDPRequest extends HTTPRequest {
    public CastSSDPRequest(ContextManager.CastContext castContext) {
        super(castContext);
        setVersion(HTTP.VERSION);
    }
}
