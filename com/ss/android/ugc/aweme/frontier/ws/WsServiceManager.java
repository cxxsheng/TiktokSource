package com.ss.android.ugc.aweme.frontier.ws;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class WsServiceManager {
    public static final WsServiceManager INSTANCE = new WsServiceManager();
    public static final Lazy wsChannelBridgeService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(567));
    public static final Lazy wsReportService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(570));
    public static final Lazy wsExperimentService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(568));
    public static final Lazy wsMessageService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(569));
    public static final Lazy wsActivityListenerService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(924));

    public final WsActivityListenerService getWsActivityListenerService() {
        Object value = wsActivityListenerService$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (WsActivityListenerService) value;
    }

    public final WsChannelBridgeService getWsChannelBridgeService() {
        Object value = wsChannelBridgeService$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (WsChannelBridgeService) value;
    }

    public final WsExperimentService getWsExperimentService() {
        Object value = wsExperimentService$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (WsExperimentService) value;
    }

    public final WsMessageService getWsMessageService() {
        Object value = wsMessageService$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (WsMessageService) value;
    }

    public final WsReportService getWsReportService() {
        Object value = wsReportService$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (WsReportService) value;
    }
}
