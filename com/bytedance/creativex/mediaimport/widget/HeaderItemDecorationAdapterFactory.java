package com.bytedance.creativex.mediaimport.widget;

import X.C1FVW;
import X.C212567180k;
import X.InterfaceC212568180l;
import X.InterfaceC212570180n;
import X.InterfaceC2312021FVd;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class HeaderItemDecorationAdapterFactory implements InterfaceC2312021FVd {
    public final C1FVW<?> LIZ;

    public HeaderItemDecorationAdapterFactory(C1FVW<?> viewConfigure) {
        Intrinsics.checkNotNullParameter(viewConfigure, "viewConfigure");
        this.LIZ = viewConfigure;
    }

    @Override // X.InterfaceC2312021FVd
    public final InterfaceC212568180l LIZ(InterfaceC212568180l delegate) {
        InterfaceC212570180n interfaceC212570180n;
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        if (!(delegate instanceof InterfaceC212570180n) || (interfaceC212570180n = (InterfaceC212570180n) delegate) == null) {
            return delegate;
        }
        return new C212567180k(interfaceC212570180n, new ALambdaS881S0100000_50(this, 87), new ALambdaS881S0100000_50(this, 88), new ALambdaS881S0100000_50(this, 89), new ALambdaS881S0100000_50(this, 90));
    }
}
