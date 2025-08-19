package com.bytedance.android.monitorV2.event;

import com.bytedance.android.monitorV2.base.BaseNativeInfo;
import com.bytedance.android.monitorV2.entity.ContainerInfo;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class CommonEvent extends HybridEvent {
    public static final /* synthetic */ int LJIJ = 0;
    public BaseNativeInfo LJIILL;
    public ContainerInfo LJIILLIIL;
    public JSONObject LJIIZILJ;

    public final BaseNativeInfo getNativeInfo() {
        return this.LJIILL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonEvent(String eventType) {
        super(eventType);
        Intrinsics.checkNotNullParameter(eventType, "eventType");
    }
}
