package com.bytedance.minigame.merge.appbase.cpapi.impl.intercept;

import com.bytedance.bdp.appbase.cpapi.contextservice.config.IAsyncApiCallbackExecutor;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BaseBridgeShareContext;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BridgeShareResult;

/* loaded from: classes4.dex */
public interface IBridgeShareRuntimeProvider<DATA, T extends BaseBridgeShareContext<DATA>> {
    IAsyncApiCallbackExecutor createAsyncApiCallbackExecutor(BridgeShareResult<DATA> bridgeShareResult);

    ApiInvokeInfo createBridgeInvokeInfo(T t2, BridgeShareResult<DATA> bridgeShareResult);

    BaseBridgeShareRuntime<DATA, T> createBridgeShareRuntime();

    BridgeShareResult<DATA> interceptBridge(T t2);

    boolean shouldInterceptBridge(T t2);

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ApiInvokeInfo createBridgeInvokeInfo$default(IBridgeShareRuntimeProvider iBridgeShareRuntimeProvider, BaseBridgeShareContext baseBridgeShareContext, BridgeShareResult bridgeShareResult, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    bridgeShareResult = null;
                }
                return iBridgeShareRuntimeProvider.createBridgeInvokeInfo(baseBridgeShareContext, bridgeShareResult);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createBridgeInvokeInfo");
        }
    }
}
