package com.bytedance.caijing.sdk.infra.base.api.trip.performance;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes12.dex */
public final class AMapPreRenderModel {
    public long cacheTime;
    public long leftCacheTimeShouldReRender;
    public final String preRenderSchema;

    public final long getCacheTime() {
        return this.cacheTime;
    }

    public final long getLeftCacheTimeShouldReRender() {
        return this.leftCacheTimeShouldReRender;
    }

    public final String getPreRenderSchema() {
        return this.preRenderSchema;
    }

    public final boolean isValid() {
        return !StringsKt__StringsKt.isBlank(this.preRenderSchema);
    }

    public final void setCacheTime(long j) {
        this.cacheTime = j;
    }

    public final void setLeftCacheTimeShouldReRender(long j) {
        this.leftCacheTimeShouldReRender = j;
    }

    public AMapPreRenderModel(String preRenderSchema) {
        Intrinsics.checkNotNullParameter(preRenderSchema, "preRenderSchema");
        this.preRenderSchema = preRenderSchema;
        this.cacheTime = 60000L;
    }
}
