package com.bytedance.salamander.anniex;

/* loaded from: classes26.dex */
public enum SLContainerTiming {
    OpenTime(0),
    ContainerInitStart(1),
    ContainerInitEnd(2),
    PrepareTemplateStart(3),
    PrepareTemplateEnd(4),
    PrepareGlobalPropsStart(5),
    PrepareGlobalPropsEnd(6),
    PrepareEngineStart(7),
    PrepareEngineEnd(8),
    EngineViewLoadStart(9),
    EngineViewLoadEnd(10),
    RequestSSRUrlStart(11),
    RequestSSRUrlEnd(12),
    RequestHydrateUrlStart(13),
    RequestHydrateUrlEnd(14),
    RenderSSRStart(15),
    RenderSSREnd(16),
    SSRHydrateStart(17),
    SSRHydrateEnd(18);

    public final long value;

    public final long getValue() {
        return this.value;
    }

    SLContainerTiming(long j) {
        this.value = j;
    }
}
