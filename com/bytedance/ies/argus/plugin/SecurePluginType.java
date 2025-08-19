package com.bytedance.ies.argus.plugin;

import X.InterfaceC1524280pex;

/* loaded from: classes26.dex */
public enum SecurePluginType implements InterfaceC1524280pex {
    SEC_LINK("sec_link", SecurePluginInstanceType.CONTAINER),
    TTMACHINE("ttmachine", SecurePluginInstanceType.GLOBAL);

    public final SecurePluginInstanceType instanceType;
    public final String stringValue;

    public final SecurePluginInstanceType getInstanceType() {
        return this.instanceType;
    }

    @Override // X.InterfaceC1524280pex
    public String getStringValue() {
        return this.stringValue;
    }

    SecurePluginType(String str, SecurePluginInstanceType securePluginInstanceType) {
        this.stringValue = str;
        this.instanceType = securePluginInstanceType;
    }
}
