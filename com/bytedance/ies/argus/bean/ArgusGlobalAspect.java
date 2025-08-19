package com.bytedance.ies.argus.bean;

import X.InterfaceC1524380pf7;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes26.dex */
public enum ArgusGlobalAspect implements InterfaceC1524380pf7 {
    ABOUT_TO_PREFETCH("about_to_prefetch", null, 2, null),
    LOAD_STATIC_RESOURCE("load_static_resource", null, 2, null),
    MOTION_ON_TOUCH("motion_on_touch", null, 2, null);

    public final String stringValue;
    public final AspectType type;

    ArgusGlobalAspect() {
        throw null;
    }

    @Override // X.InterfaceC1524280pex
    public String getStringValue() {
        return this.stringValue;
    }

    public AspectType getType() {
        return this.type;
    }

    ArgusGlobalAspect(String str, AspectType aspectType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        aspectType = (i & 2) != 0 ? AspectType.GLOBAL : aspectType;
        this.stringValue = str;
        this.type = aspectType;
    }
}
