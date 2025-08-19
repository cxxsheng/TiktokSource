package com.bytedance.salamander.anniex;

/* loaded from: classes49.dex */
public enum SLEventType {
    PV(0),
    FETCH_ERROR(1),
    JSB_ERROR(2),
    JSB_PERF(3),
    JS_EXCEPTION(4),
    END_TO_END(5),
    PERFORMANCE(6),
    CUSTOM(7),
    BLANK(8),
    JSB_PAGE_VISIT(9),
    NATIVE_ERROR(10),
    CONTAINER_ERROR(11),
    RESOURCE_PERFORMANCE(12),
    RES_LOADER_PERF(13),
    RES_LOADER_PERF_TEMPLATE(14),
    RES_LOADER_ERROR(15),
    RES_LOADER_ERROR_TEMPLATE(16),
    AJAX(17),
    STATIC(18),
    STATIC_SRI(19);

    public final long value;

    public final long getValue() {
        return this.value;
    }

    SLEventType(long j) {
        this.value = j;
    }
}
