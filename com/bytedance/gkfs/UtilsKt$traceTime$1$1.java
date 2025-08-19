package com.bytedance.gkfs;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes43.dex */
public final class UtilsKt$traceTime$1$1 extends Lambda implements Function0<Long> {
    public final /* synthetic */ long $startTime;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UtilsKt$traceTime$1$1(long j) {
        super(0);
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Long invoke() {
        return Long.valueOf(System.currentTimeMillis() - this.$startTime);
    }
}
