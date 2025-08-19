package com.bytedance.ies.ugc.aweme.dito.config;

import X.InterfaceC1912460zl3;
import com.bytedance.ies.ugc.aweme.dito.settings.DitoSettings;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

/* loaded from: classes32.dex */
public final class AwemeDitoSettingsProvider implements InterfaceC1912460zl3 {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(124));

    @Override // X.InterfaceC1912460zl3
    public final DitoSettings LIZ() {
        return (DitoSettings) this.LIZ.getValue();
    }
}
