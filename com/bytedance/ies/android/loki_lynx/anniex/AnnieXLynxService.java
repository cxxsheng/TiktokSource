package com.bytedance.ies.android.loki_lynx.anniex;

import X.C1573920qx1;
import X.InterfaceC1573960qx5;
import X.InterfaceC1574110qxK;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class AnnieXLynxService implements InterfaceC1574110qxK {
    @Override // X.InterfaceC1574110qxK
    public InterfaceC1573960qx5 createLynxView(Context context, C1573920qx1 params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        return new LokiAnnieXLynxView(context, params);
    }
}
