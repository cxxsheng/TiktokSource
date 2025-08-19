package com.bytedance.xbridge.cn.gen;

import X.AbstractC21307018Jt;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class _Creator_x_setCalendarEvent {
    public static final _Creator_x_setCalendarEvent INSTANCE = new _Creator_x_setCalendarEvent();

    @JvmStatic
    public static final XBridgeMethod create() {
        return new AbstractC21307018Jt() { // from class: X.18K4
            @Override // X.AbstractC21307018Jt
            public final void LIZ(C21307118Ju params, C18K1 eventCallbackSet, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(eventCallbackSet, "eventCallbackSet");
                Intrinsics.checkNotNullParameter(type, "type");
                new C21307418Jx().LIZ(params, eventCallbackSet, type);
            }
        };
    }
}
