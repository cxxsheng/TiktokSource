package com.bytedance.ies.ugc.aweme.dito.provider;

import X.C1906230zb0;
import X.C1908850zfE;
import X.InterfaceC1912070zkQ;
import com.bytedance.ies.ugc.aweme.dito.event.action.IDitoActionHandlerSpi;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS868S0100000_37;

/* loaded from: classes32.dex */
public final class DitoSpiComponentManager {
    public static final Lazy<DitoSpiComponentManager> LJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS335S0000000_37.get$arr$(129));
    public final C1908850zfE LIZ = new C1908850zfE(0);
    public final Map<String, List<IDitoActionHandlerSpi>> LIZIZ = new LinkedHashMap();
    public List<InterfaceC1912070zkQ> LIZJ;
    public List<? extends IDitoSpiComponentProvider> LIZLLL;

    public DitoSpiComponentManager() {
        C1906230zb0.LIZ("action_handler", new ALambdaS850S0100000_19(this, 69));
        C1906230zb0.LIZ("action_handler_interceptor", new ALambdaS868S0100000_37(this, 108));
        C1906230zb0.LIZ("dito_spi_component_provider", new ALambdaS868S0100000_37(this, 109));
    }
}
