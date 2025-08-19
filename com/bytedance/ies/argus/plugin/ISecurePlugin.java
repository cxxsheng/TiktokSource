package com.bytedance.ies.argus.plugin;

import X.AbstractC1524220per;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;

/* loaded from: classes26.dex */
public abstract class ISecurePlugin<INSTANCE extends AbstractC1524220per> {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 172));

    public abstract SecLinkPluginHandler LIZ(String str);

    public abstract Class<INSTANCE> LIZIZ();

    public abstract boolean LIZJ();

    public abstract SecurePluginType LIZLLL();
}
