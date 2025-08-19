package com.bytedance.android.monitorV2.event;

import com.bytedance.android.monitorV2.entity.CustomInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public class CustomEvent extends HybridEvent {
    public final CustomInfo LJIILL;

    public final CustomInfo getCustomInfo() {
        return this.LJIILL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomEvent(CustomInfo customInfo) {
        super("custom");
        Intrinsics.checkNotNullParameter(customInfo, "customInfo");
        this.LJIILL = customInfo;
        LIZIZ();
    }
}
