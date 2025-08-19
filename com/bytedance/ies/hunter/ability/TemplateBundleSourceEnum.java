package com.bytedance.ies.hunter.ability;

/* loaded from: classes40.dex */
public enum TemplateBundleSourceEnum {
    DEFAULT(""),
    FROM_GECKO("from_gecko"),
    FROM_CDN("from_cdn"),
    FROM_CACHE("from_cache");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    TemplateBundleSourceEnum(String str) {
        this.value = str;
    }
}
