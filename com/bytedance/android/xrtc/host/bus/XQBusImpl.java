package com.bytedance.android.xrtc.host.bus;

import X.C1818650xJk;
import com.bytedance.android.xrsdk.api.host.bus.IXQBus;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XQBusImpl implements IXQBus {
    public static volatile XQBusImpl LIZIZ;
    public final /* synthetic */ C1818650xJk LIZ = C1818650xJk.LIZ;

    public static XQBusImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (XQBusImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new XQBusImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.android.xrsdk.api.host.bus.IXQBus
    public final void LIZ(Object any) {
        Intrinsics.checkNotNullParameter(any, "any");
        this.LIZ.LIZ(any);
    }
}
