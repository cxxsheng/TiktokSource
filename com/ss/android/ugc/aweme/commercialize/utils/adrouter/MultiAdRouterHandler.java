package com.ss.android.ugc.aweme.commercialize.utils.adrouter;

import com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;

/* loaded from: classes26.dex */
public abstract class MultiAdRouterHandler extends AbsAdRouterHandler {
    public final Lazy LJJLIIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 345));

    @Override // X.InterfaceC1557670qWo
    public final boolean LIZ() {
        for (AbsAdRouterHandler absAdRouterHandler : (List) this.LJJLIIIJJI.getValue()) {
            if (absAdRouterHandler.canHandle() && absAdRouterHandler.LIZ()) {
                absAdRouterHandler.LJIIJ(true, this.LIZIZ);
                return true;
            }
        }
        return false;
    }
}
