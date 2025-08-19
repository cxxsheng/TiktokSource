package com.bytedance.ies.argus.bean;

import X.InterfaceC1524380pf7;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes26.dex */
public enum ArgusLynxViewAspect implements InterfaceC1524380pf7 {
    ABOUT_TO_LOAD_TEMPLATE("about_to_load_template", null, null, 6, null),
    LOAD_TEMPLATE("load_template", null, null, 6, null),
    EXIT("exit", null, null, 6, null),
    ABOUT_TO_REQUEST_LYNX_SSR_URL("about_to_request_lynx_ssr_url", null, null, 6, null);

    public final ArgusContainerType containerType;
    public final String stringValue;
    public final AspectType type;

    ArgusLynxViewAspect() {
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

    ArgusLynxViewAspect(String str, AspectType aspectType, ArgusContainerType argusContainerType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        aspectType = (i & 2) != 0 ? AspectType.VIEW : aspectType;
        argusContainerType = (i & 4) != 0 ? ArgusContainerType.LYNX : argusContainerType;
        this.stringValue = str;
        this.type = aspectType;
        this.containerType = argusContainerType;
    }
}
