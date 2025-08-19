package com.bytedance.minigame.merge.appbase.cpapi.impl.intercept;

import X.C0JTV;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.GroupConfig;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.IAsyncApiCallbackExecutor;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.IAsyncApiHandleScheduler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.AbsBridgeShareCallback;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BaseBridgeShareContext;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BridgeShareResult;
import com.tt.miniapp.monitor.thread.ThreadMonitor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class BaseBridgeShareRuntimeProvider<DATA, T extends BaseBridgeShareContext<DATA>> implements IBridgeShareRuntimeProvider<DATA, T> {
    public static final Companion Companion = new Companion();
    public static final String TAG = "BaseBridgeShareRuntimeProvider";
    public final Lazy apiRuntime$delegate;
    public final BdpAppContext appContext;
    public final IAsyncApiHandleScheduler asyncApiHandleExecutor;
    public final BdpTask mMsgTask;
    public final Lazy mglRuntime$delegate;

    public static final class Companion {
        public final String getTAG() {
            return BaseBridgeShareRuntimeProvider.TAG;
        }
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public final IAsyncApiHandleScheduler getAsyncApiHandleExecutor() {
        return this.asyncApiHandleExecutor;
    }

    public final BaseBridgeShareRuntime<DATA, T> getApiRuntime() {
        return (BaseBridgeShareRuntime) this.apiRuntime$delegate.getValue();
    }

    public final IApiRuntime getMglRuntime() {
        return (IApiRuntime) this.mglRuntime$delegate.getValue();
    }

    public static final class BridgeShareAsyncApiCallbackExecutor<DATA> implements IAsyncApiCallbackExecutor {
        public final BridgeShareResult<DATA> result;

        public BridgeShareAsyncApiCallbackExecutor(BridgeShareResult<DATA> bridgeShareResult) {
            this.result = bridgeShareResult;
        }

        @Override // com.bytedance.bdp.appbase.cpapi.contextservice.config.IAsyncApiCallbackExecutor
        public void executeCallback(ApiCallbackData apiCallbackData) {
            BaseBridgeShareContext<DATA> context;
            AbsBridgeShareCallback<DATA> callback;
            Intrinsics.checkNotNullParameter(apiCallbackData, "apiCallbackData");
            if (C0JTV.LIZIZ()) {
                BdpLogger.d(BaseBridgeShareRuntimeProvider.Companion.getTAG(), "ApiService async callback:", apiCallbackData.toString());
            }
            BridgeShareResult<DATA> bridgeShareResult = this.result;
            if (bridgeShareResult != null && (context = bridgeShareResult.getContext()) != null && (callback = context.getCallback()) != null) {
                callback.callback(new BridgeShareResult<>(this.result.getContext(), false, apiCallbackData.toString()));
            }
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.cpapi.impl.intercept.IBridgeShareRuntimeProvider
    public IAsyncApiCallbackExecutor createAsyncApiCallbackExecutor(BridgeShareResult<DATA> bridgeShareResult) {
        return new BridgeShareAsyncApiCallbackExecutor(bridgeShareResult);
    }

    @Override // com.bytedance.minigame.merge.appbase.cpapi.impl.intercept.IBridgeShareRuntimeProvider
    public boolean shouldInterceptBridge(T context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getApiRuntime().shouldIntercept(context);
    }

    public BaseBridgeShareRuntimeProvider(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        this.apiRuntime$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11((BaseBridgeShareRuntimeProvider) this, 335));
        this.mglRuntime$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11((BaseBridgeShareRuntimeProvider) this, 336));
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onOWN();
        builder.group(new GroupConfig(1));
        this.mMsgTask = builder.build();
        this.asyncApiHandleExecutor = new IAsyncApiHandleScheduler(this) { // from class: com.bytedance.minigame.merge.appbase.cpapi.impl.intercept.BaseBridgeShareRuntimeProvider$asyncApiHandleExecutor$1
            public final /* synthetic */ BaseBridgeShareRuntimeProvider<DATA, T> this$0;

            {
                this.this$0 = this;
            }

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.config.IAsyncApiHandleScheduler
            public void scheduleHandle(ApiInfoEntity apiInfoEntity, Runnable asyncApiHandleRunnable) {
                Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
                Intrinsics.checkNotNullParameter(asyncApiHandleRunnable, "asyncApiHandleRunnable");
                if (Intrinsics.areEqual(ThreadMonitor.getSettingConfig().apiDispatchType, "SINGLE")) {
                    BdpTask.Builder builderNewBuilder = this.this$0.mMsgTask.newBuilder();
                    builderNewBuilder.runnable(asyncApiHandleRunnable);
                    builderNewBuilder.start();
                    return;
                }
                BdpPool.execute(BdpTask.TaskType.OWN, asyncApiHandleRunnable);
            }
        };
    }

    @Override // com.bytedance.minigame.merge.appbase.cpapi.impl.intercept.IBridgeShareRuntimeProvider
    public BridgeShareResult<DATA> interceptBridge(T context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handle sc event  ");
        sb.append(context.getEvent());
        sb.append(" param  ");
        sb.append(context.getParams());
        BdpLogger.d(str, StringBuilderCache.release(sb));
        BridgeShareResult<DATA> bridgeShareResult = new BridgeShareResult<>(context, false, "");
        ApiInvokeInfo apiInvokeInfoCreateBridgeInvokeInfo = createBridgeInvokeInfo(context, bridgeShareResult);
        apiInvokeInfoCreateBridgeInvokeInfo.getJsonParams().put("__bridge_type__", context.getType().getType());
        ApiInvokeResult apiInvokeResultHandleApiInvoke = getMglRuntime().handleApiInvoke(apiInvokeInfoCreateBridgeInvokeInfo);
        if (apiInvokeResultHandleApiInvoke.isHandle()) {
            ApiCallbackData syncApiCallbackData = apiInvokeResultHandleApiInvoke.getSyncApiCallbackData();
            if (syncApiCallbackData == null) {
                BdpLogger.d(str, "ApiService handle asyncEvent:", context.getEvent());
                return bridgeShareResult;
            }
            bridgeShareResult.setResult(syncApiCallbackData.toString());
            bridgeShareResult.setSync(true);
            BdpLogger.d(str, "ApiService handle syncEvent:", context.getEvent(), "result:", bridgeShareResult);
            return bridgeShareResult;
        }
        bridgeShareResult.setResult(ApiCallbackData.Builder.Companion.createFail(context.getEvent(), "api is not exist", 0).build().toString());
        bridgeShareResult.setSync(true);
        return bridgeShareResult;
    }
}
