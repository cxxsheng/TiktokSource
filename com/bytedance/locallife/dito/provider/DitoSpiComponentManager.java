package com.bytedance.locallife.dito.provider;

import X.C1906240zb1;
import X.C1908830zfC;
import X.InterfaceC1911410zjM;
import X.InterfaceC1912080zkR;
import com.bytedance.locallife.dito.event.action.IDitoActionHandlerSpi;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;

/* loaded from: classes32.dex */
public final class DitoSpiComponentManager {
    public static final Lazy<DitoSpiComponentManager> LJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS335S0000000_37.get$arr$(244));
    public final C1908830zfC LIZ = new C1908830zfC(0);
    public final Map<String, List<IDitoActionHandlerSpi>> LIZIZ = new LinkedHashMap();
    public List<InterfaceC1912080zkR> LIZJ;
    public List<? extends InterfaceC1911410zjM> LIZLLL;

    public DitoSpiComponentManager() {
        C1906240zb1.LIZ("action_handler", new ALambdaS868S0100000_37(this, 180));
        C1906240zb1.LIZ("action_handler_interceptor", new ALambdaS868S0100000_37(this, 181));
        C1906240zb1.LIZ("dito_spi_component_provider", new ALambdaS868S0100000_37(this, 182));
    }
}
