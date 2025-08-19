package com.bytedance.xbridge.cn.gen;

import X.AbstractC1502900p6T;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class _Creator_x_removeCalendarEvent {
    public static final _Creator_x_removeCalendarEvent INSTANCE = new _Creator_x_removeCalendarEvent();

    @JvmStatic
    public static final XBridgeMethod create() {
        return new AbstractC1502900p6T() { // from class: X.0p6W
            @Override // X.AbstractC1502900p6T
            public final void LIZ(C1502910p6U params, C1502890p6S eventCallbackSet, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(eventCallbackSet, "eventCallbackSet");
                Intrinsics.checkNotNullParameter(type, "type");
                new C1503140p6r().LIZ(params, eventCallbackSet, type);
            }
        };
    }
}
