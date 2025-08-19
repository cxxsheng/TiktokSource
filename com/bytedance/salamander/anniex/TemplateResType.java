package com.bytedance.salamander.anniex;

/* loaded from: classes49.dex */
public enum TemplateResType {
    Gecko(0),
    GeckoUpdate(1),
    CDN(2),
    CDNCache(3),
    BuiltIn(4),
    Offline(5),
    TemplateBundle(6),
    BinaryData(7),
    Unknown(8);

    public final long value;

    public final long getValue() {
        return this.value;
    }

    TemplateResType(long j) {
        this.value = j;
    }
}
