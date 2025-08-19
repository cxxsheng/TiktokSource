package com.bytedance.ies.ugc.aweme.dito.settings;

import X.InterfaceC1912460zl3;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

/* loaded from: classes32.dex */
public final class DefaultDitoSettingsProvider implements InterfaceC1912460zl3 {
    public static final DefaultDitoSettingsProvider LIZ = new DefaultDitoSettingsProvider();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(131));

    @Override // X.InterfaceC1912460zl3
    public final DitoSettings LIZ() {
        return (DitoSettings) LIZIZ.getValue();
    }
}
