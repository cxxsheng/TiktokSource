package com.bytedance.ies.argus.bean;

import X.InterfaceC1524380pf7;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes26.dex */
public enum ArgusWebViewAspect implements InterfaceC1524380pf7 {
    LOAD_URL("web_load_url", null, null, 6, null),
    WEB_REDIRECT("web_redirect", null, null, 6, null),
    SHOULD_INTERCEPT_REQUEST("should_intercept_request", null, null, 6, null),
    SHOULD_INTERCEPT_RESPONSE("should_intercept_response", null, null, 6, null);

    public final ArgusContainerType containerType;
    public final String stringValue;
    public final AspectType type;

    ArgusWebViewAspect() {
        throw null;
    }

    public ArgusContainerType getContainerType() {
        return this.containerType;
    }

    @Override // X.InterfaceC1524280pex
    public String getStringValue() {
        return this.stringValue;
    }

    public AspectType getType() {
        return this.type;
    }

    ArgusWebViewAspect(String str, AspectType aspectType, ArgusContainerType argusContainerType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        aspectType = (i & 2) != 0 ? AspectType.VIEW : aspectType;
        argusContainerType = (i & 4) != 0 ? ArgusContainerType.WEB : argusContainerType;
        this.stringValue = str;
        this.type = aspectType;
        this.containerType = argusContainerType;
    }
}
