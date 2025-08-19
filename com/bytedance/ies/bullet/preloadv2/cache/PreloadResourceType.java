package com.bytedance.ies.bullet.preloadv2.cache;

import com.bytedance.ugc.glue.monitor.UGCMonitor;

/* loaded from: classes26.dex */
public enum PreloadResourceType {
    Template("template"),
    Image("image"),
    Video(UGCMonitor.TYPE_VIDEO),
    Lottie("lottie"),
    Font("font"),
    ExternalJs("externalJs"),
    DynamicComponent("dynamicComponent"),
    Redirect("redirect"),
    Any("any");

    public final String tag;

    public final String getTag() {
        return this.tag;
    }

    PreloadResourceType(String str) {
        this.tag = str;
    }
}
