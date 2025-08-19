package com.bytedance.android.shopping.collect.repo;

import X.C356980DsL;
import X.C357050DsS;
import X.C357170Dse;
import X.C357290Dsq;
import X.C357320Dst;
import X.C363210E5s;
import Y.AConsumerS95S0100000_7;
import Y.AFunctionS441S0100000_7;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.shopping.collect.container.CollectYataQueryFrom;
import com.bytedance.android.shopping.collect.container.CollectYataSkeletonLoadingStatus;
import com.bytedance.android.shopping.collect.container.CollectYataViewModel;
import com.bytedance.android.shopping.collect.monitor.duration.CollectYataFirstScreenDurationMonitor;
import com.bytedance.android.shopping.collect.monitor.duration.CollectYataFirstScreenPoint;
import com.bytedance.android.shopping.collect.repo.model.CollectParams;
import com.bytedance.android.shopping.collect.util.CollectCommonLog;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS230S0300000_7;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CollectYataQueryFetcher {
    public final CollectParams LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public Function1<? super C357290Dsq, Unit> LIZLLL;
    public Disposable LJ;
    public Function0<YaTaInstance> LJFF;
    public boolean LJI;
    public volatile C357290Dsq LJII;

    public final C357050DsS LIZ() {
        return (C357050DsS) this.LIZJ.getValue();
    }

    public CollectYataQueryFetcher(CollectParams collectParams) {
        Intrinsics.checkNotNullParameter(collectParams, "collectParams");
        this.LIZ = collectParams;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(357));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 534));
    }

    public final void LIZIZ(CollectYataQueryFrom queryFrom, CollectYataViewModel viewModel) {
        String strLJIILL;
        CollectYataFirstScreenDurationMonitor collectYataFirstScreenDurationMonitor;
        YaTaInstance yaTaInstanceInvoke;
        YaTaInstance yaTaInstanceInvoke2;
        CollectYataFirstScreenDurationMonitor collectYataFirstScreenDurationMonitor2;
        Intrinsics.checkNotNullParameter(queryFrom, "queryFrom");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (this.LJI) {
            CollectCommonLog.LIZJ("CollectYataQueryFetcher", "hasStartQuery so return");
            return;
        }
        this.LJI = true;
        String strLIZ = null;
        C357290Dsq c357290Dsq = new C357290Dsq(queryFrom, null, new C357320Dst(queryFrom, CollectYataSkeletonLoadingStatus.LOADING, 0));
        this.LJII = c357290Dsq;
        Function1<? super C357290Dsq, Unit> function1 = this.LIZLLL;
        if (function1 != null) {
            function1.invoke(c357290Dsq);
        }
        Lazy lazy = CollectCommonLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(queryFrom.getValue());
        sb.append(":开始请求接口");
        CollectCommonLog.LIZJ("CollectYataQueryFetcher", StringBuilderCache.release(sb));
        C357050DsS c357050DsSLIZ = LIZ();
        if (c357050DsSLIZ != null && (collectYataFirstScreenDurationMonitor2 = c357050DsSLIZ.LIZJ) != null) {
            CollectYataFirstScreenDurationMonitor.LIZ(collectYataFirstScreenDurationMonitor2, CollectYataFirstScreenPoint.REQUEST_START);
        }
        Map<String, Object> mapLIZ = new C357170Dse(queryFrom.getValue(), this.LIZ).LIZ();
        Function0<YaTaInstance> function0 = this.LJFF;
        if (function0 == null || (yaTaInstanceInvoke2 = function0.invoke()) == null || (strLJIILL = yaTaInstanceInvoke2.LJIILL()) == null) {
            strLJIILL = "";
        }
        Function0<YaTaInstance> function02 = this.LJFF;
        if (function02 != null && (yaTaInstanceInvoke = function02.invoke()) != null) {
            strLIZ = C363210E5s.LIZ(C363210E5s.LIZIZ(yaTaInstanceInvoke, null), yaTaInstanceInvoke, null, null);
        }
        C356980DsL c356980DsL = new C356980DsL(mapLIZ, strLJIILL, "1.21.0", strLIZ);
        C357050DsS c357050DsSLIZ2 = LIZ();
        if (c357050DsSLIZ2 != null && (collectYataFirstScreenDurationMonitor = c357050DsSLIZ2.LIZJ) != null) {
            CollectYataFirstScreenDurationMonitor.LIZ(collectYataFirstScreenDurationMonitor, CollectYataFirstScreenPoint.QUERY_NET_START);
        }
        Disposable disposable = this.LJ;
        if (disposable != null) {
            disposable.dispose();
        }
        Object value = this.LIZIZ.getValue();
        ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(this, 535);
        ALambdaS838S0100000_7 aLambdaS838S0100000_72 = new ALambdaS838S0100000_7(this, 536);
        value.getClass();
        CollectYataApi.LIZ.getClass();
        Observable<R> map = ((CollectYataApi) ECNetworkService.INSTANCE.create("https://ecom.snssdk.com/", CollectYataApi.class)).getQuery(c356980DsL).map(new AFunctionS441S0100000_7((Function1) new ALambdaS480S0200000_7(aLambdaS838S0100000_7, (Function0<Unit>) aLambdaS838S0100000_72, (Function0<Unit>) 88), 15));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        this.LJ = map.subscribeOn(Schedulers.computation()).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS230S0300000_7(this, queryFrom, viewModel, 11), 56), new AConsumerS95S0100000_7((Function1) new ALambdaS230S0300000_7(this, queryFrom, viewModel, 12), 56));
    }
}
