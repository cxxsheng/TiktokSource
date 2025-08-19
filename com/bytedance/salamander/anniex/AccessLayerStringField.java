package com.bytedance.salamander.anniex;

/* loaded from: classes26.dex */
public enum AccessLayerStringField {
    CoreViewType(0),
    Biz(1),
    ClientComponent(2),
    Schema(3),
    TemplateResType(4),
    ViewType(5),
    ContainerType(6),
    SdkVersion(7),
    NativePage(8),
    LynxVersion(9),
    WebViewType(10),
    WebEngineVersion(11),
    Url(12),
    GeckoId(13);

    public final long value;

    public final long getValue() {
        return this.value;
    }

    AccessLayerStringField(long j) {
        this.value = j;
    }
}
