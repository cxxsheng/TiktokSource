package com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher;

import X.C1894720zIR;
import android.net.Uri;

/* loaded from: classes32.dex */
public abstract class DispatchStrategy {
    public static final /* synthetic */ int LIZIZ = 0;
    public final DispatchStrategyType LIZ;

    public enum DispatchStrategyType {
        UNKNOWN_DISPATCH_STRATEGY,
        STATIC_DISPATCH_STRATEGY,
        WRR_DISPATCH_STRATEGY,
        CONSERVATIVE_DISPATCH_STRATEGY,
        OPTIMIZED_DISPATCH_STRATEGY,
        ROUTE_SELECTION_DISPATCH_STRATEGY,
        REQUEST_HEADER_DISPATCH_STRATEGY,
        DISPATCH_STRATEGY_SUPPORTED_LAST
    }

    public abstract void LIZ(C1894720zIR c1894720zIR);

    public abstract String LIZIZ(Uri uri);

    public abstract void LIZJ();

    public DispatchStrategy(DispatchStrategyType dispatchStrategyType) {
        this.LIZ = dispatchStrategyType;
    }
}
