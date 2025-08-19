package com.bytedance.ies.argus.bean;

import X.InterfaceC1524380pf7;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes26.dex */
public enum ArgusContainerAspect implements InterfaceC1524380pf7 {
    CONTAINER_CREATED("container_created", null, 2, null),
    JSB_CALL("jsb_call", null, 2, null);

    public final String stringValue;
    public final AspectType type;

    ArgusContainerAspect() {
        throw null;
    }

    @Override // X.InterfaceC1524280pex
    public String getStringValue() {
        return this.stringValue;
    }

    public AspectType getType() {
        return this.type;
    }

    ArgusContainerAspect(String str, AspectType aspectType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        aspectType = (i & 2) != 0 ? AspectType.CONTAINER : aspectType;
        this.stringValue = str;
        this.type = aspectType;
    }
}
