package com.tt.miniapp.trade;

import X.C0J68;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes4.dex */
public final class TradeEvaluationContextService extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();
    public final Lazy request$delegate;
    public MicroAppCommentOverviewModel tradeDataCache;
    public Flow tradeDataFlow;
    public final List<DataListener<MicroAppCommentOverviewModel>> tradeDataListeners;

    public static final class Companion {
    }

    public interface DataListener<T> {
        void onFailure(Throwable th);

        void onSuccess(T t2);
    }

    private final TradeEvaluationRequest getRequest() {
        return (TradeEvaluationRequest) this.request$delegate.getValue();
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        super.onDestroy();
        Flow flow = this.tradeDataFlow;
        if (flow != null) {
            flow.cancel();
        }
    }

    public final Chain<C0J68> requestCanComment() {
        return getRequest().requestMicroAppCanComment().map(AFLambdaS424S0000000_11.get$arr$(220));
    }

    private final void startRequestTradeData() {
        Flow flow = this.tradeDataFlow;
        if (flow != null) {
            flow.cancel();
        }
        Chain<MicroAppCommentOverviewModel> chainDoRequestMicroAppCommentOverview = getRequest().doRequestMicroAppCommentOverview();
        chainDoRequestMicroAppCommentOverview.runOnMain();
        Chain chainCatchCancel = chainDoRequestMicroAppCommentOverview.map(new ALambdaS948S0100000_11(this, 624)).catchCancel(new ALambdaS948S0100000_11(this, 625));
        final ALambdaS948S0100000_11 aLambdaS948S0100000_11 = new ALambdaS948S0100000_11(this, 626);
        this.tradeDataFlow = chainCatchCancel.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.trade.TradeEvaluationContextService$startRequestTradeData$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Throwable param, Flow flow2) {
                Function2 function2 = aLambdaS948S0100000_11;
                Intrinsics.checkNotNullExpressionValue(flow2, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow2, param);
            }
        }).start();
    }

    public final void unregisterTradeDataListener(DataListener<? super MicroAppCommentOverviewModel> dataListener) {
        TypeIntrinsics.asMutableCollection(this.tradeDataListeners).remove(dataListener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TradeEvaluationContextService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.request$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS842S0100000_11(context, 667));
        this.tradeDataListeners = new ArrayList();
    }

    public final void dispatchTradeData(MicroAppCommentOverviewModel microAppCommentOverviewModel) {
        Iterator<T> it = this.tradeDataListeners.iterator();
        while (it.hasNext()) {
            ((DataListener) it.next()).onSuccess(microAppCommentOverviewModel);
        }
    }

    public final void registerTradeDataListener(DataListener<? super MicroAppCommentOverviewModel> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.tradeDataListeners.contains(listener)) {
            this.tradeDataListeners.add(listener);
        }
        if (this.tradeDataCache != null) {
            BdpLogger.i("TradeEvaluationContextService", "trade data cache is not null");
            MicroAppCommentOverviewModel microAppCommentOverviewModel = this.tradeDataCache;
            Intrinsics.checkNotNull(microAppCommentOverviewModel);
            listener.onSuccess(microAppCommentOverviewModel);
        }
        startRequestTradeData();
    }

    public final void dispatchError(List<? extends DataListener<?>> list, Throwable th) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((DataListener) it.next()).onFailure(th);
        }
    }
}
