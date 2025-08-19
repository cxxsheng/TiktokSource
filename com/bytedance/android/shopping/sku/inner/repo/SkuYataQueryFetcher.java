package com.bytedance.android.shopping.sku.inner.repo;

import X.C349920Dgx;
import X.C350140DhJ;
import X.C351410DjM;
import X.C351520DjX;
import Y.AConsumerS95S0100000_7;
import Y.AFunctionS441S0100000_7;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.sku.SkuPerformanceOpt;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.android.shopping.sku.common.monitor.chain.SkuYataAptChain;
import com.bytedance.android.shopping.sku.common.monitor.duration.SkuYataFirstScreenDurationMonitor;
import com.bytedance.android.shopping.sku.common.monitor.duration.SkuYataFirstScreenPoint;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonLog;
import com.bytedance.android.shopping.sku.inner.container.SkuYataQueryFrom;
import com.bytedance.android.shopping.sku.inner.container.SkuYataSkeletonLoadingStatus;
import com.bytedance.android.shopping.sku.inner.repo.composer.SkuYataExParamsComposer;
import com.bytedance.android.shopping.sku.inner.tracker.SkuYataTracker;
import com.bytedance.android.shopping.sku.params.schema.SkuSchemaParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS230S0300000_7;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuYataQueryFetcher {
    public final String LIZ;
    public final SkuParams LIZIZ;
    public final PageFinder LIZJ;
    public final SkuSchemaParams LIZLLL;
    public final Lazy LJ;
    public final SkuYataTracker LJFF;
    public final Lazy LJI;
    public Function1<? super C351410DjM, Unit> LJII;
    public Disposable LJIIIIZZ;
    public volatile boolean LJIIIZ;
    public WeakReference<Object> LJIIJ;
    public volatile C351410DjM LJIIJJI;

    public final C349920Dgx LIZ() {
        return (C349920Dgx) this.LJI.getValue();
    }

    public final void LIZIZ(SkuYataQueryFrom queryFrom) {
        SkuYataFirstScreenDurationMonitor skuYataFirstScreenDurationMonitor;
        SkuYataAptChain skuYataAptChain;
        SkuYataFirstScreenDurationMonitor skuYataFirstScreenDurationMonitor2;
        Intrinsics.checkNotNullParameter(queryFrom, "queryFrom");
        if (queryFrom == SkuYataQueryFrom.FIRST_SCREEN && this.LJIIIZ) {
            SkuCommonLog.LIZJ("SkuYataQueryFetcher", "hasStartFirstQuery so return");
            return;
        }
        this.LJIIIZ = true;
        if (queryFrom == SkuYataQueryFrom.ERROR_RETRY) {
            ECProcessMonitor.LIZ.getClass();
            ECProcessMonitor.LJIILJJIL().LJIIIZ.invoke();
            ECProcessMonitor.LJIILJJIL().LJIIIIZZ = "retry_page";
            ECProcessMonitor.LJIILJJIL().LJIIIZ();
        }
        Lazy lazy = SkuCommonLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(queryFrom.getValue());
        sb.append(":开始请求接口");
        SkuCommonLog.LIZJ("SkuYataQueryFetcher", StringBuilderCache.release(sb));
        C349920Dgx c349920DgxLIZ = LIZ();
        if (c349920DgxLIZ != null && (skuYataFirstScreenDurationMonitor2 = c349920DgxLIZ.LIZIZ) != null) {
            SkuYataFirstScreenDurationMonitor.LIZ(skuYataFirstScreenDurationMonitor2, SkuYataFirstScreenPoint.REQUEST_START);
        }
        C350140DhJ c350140DhJ = new C350140DhJ(new SkuYataExParamsComposer(this.LIZIZ, this.LIZ, this.LIZLLL, this.LJIIJ).LIZJ(), null, "1.21.0");
        C349920Dgx c349920DgxLIZ2 = LIZ();
        if (c349920DgxLIZ2 != null && (skuYataAptChain = c349920DgxLIZ2.LJI) != null) {
            skuYataAptChain.LIZLLL(c350140DhJ);
        }
        C349920Dgx c349920DgxLIZ3 = LIZ();
        if (c349920DgxLIZ3 != null && (skuYataFirstScreenDurationMonitor = c349920DgxLIZ3.LIZIZ) != null) {
            SkuYataFirstScreenDurationMonitor.LIZ(skuYataFirstScreenDurationMonitor, SkuYataFirstScreenPoint.QUERY_NET_START);
        }
        Disposable disposable = this.LJIIIIZZ;
        if (disposable != null) {
            disposable.dispose();
        }
        Object value = this.LJ.getValue();
        ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(this, 979);
        ALambdaS838S0100000_7 aLambdaS838S0100000_72 = new ALambdaS838S0100000_7(this, 980);
        value.getClass();
        SkuYataApi.LIZ.getClass();
        Observable<R> map = ((SkuYataApi) ECNetworkService.INSTANCE.create("https://ecom.snssdk.com/", SkuYataApi.class)).getQuery(c350140DhJ).map(new AFunctionS441S0100000_7((Function1) new ALambdaS480S0200000_7(aLambdaS838S0100000_7, (Function0<Unit>) aLambdaS838S0100000_72, (Function0<Unit>) BalanceExecutionNormalLow.ID), 20));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        this.LJIIIIZZ = map.subscribeOn(Schedulers.computation()).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS230S0300000_7(this, queryFrom, c350140DhJ, 34), 93), new AConsumerS95S0100000_7((Function1) new ALambdaS230S0300000_7(queryFrom, this, c350140DhJ, 35), 93));
    }

    public SkuYataQueryFetcher(String sessionId, SkuParams skuParams, PageFinder pageFinder, SkuSchemaParams skuSchemaParams) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        this.LIZ = sessionId;
        this.LIZIZ = skuParams;
        this.LIZJ = pageFinder;
        this.LIZLLL = skuSchemaParams;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(691));
        this.LJFF = new SkuYataTracker(skuParams);
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 978));
        this.LJIIJJI = new C351410DjM(null, new C351520DjX(SkuYataSkeletonLoadingStatus.LOADING, 0, 0));
        SkuYataQueryFetcherHolder.INSTANCE.put(sessionId, this);
        skuParams.setEntranceInfo(EcomBcmTracker.appendEntranceInfo(pageFinder, skuParams.getEntranceInfo()));
        if (SkuPerformanceOpt.LIZ()) {
            SkuCommonLog.LIZJ("SkuYataQueryFetcher", "enableClientSkuOpt so not append");
            return;
        }
        Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(skuParams.getEventParams());
        String strAppendEntranceInfo = EcomBcmTracker.appendEntranceInfo(pageFinder, skuParams.getEventParams().get("entrance_info"));
        if (strAppendEntranceInfo != null) {
            mutableMap.put("entrance_info", strAppendEntranceInfo);
            skuParams.setEventParams(mutableMap);
        }
        skuParams.setAddCartEntranceInfo(EcomBcmTracker.appendEntranceInfo(pageFinder, skuParams.getAddCartEntranceInfo()));
    }
}
