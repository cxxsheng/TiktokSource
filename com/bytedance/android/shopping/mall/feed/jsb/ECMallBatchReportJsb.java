package com.bytedance.android.shopping.mall.feed.jsb;

import X.C0N07;
import X.C0NBR;
import X.C584940Mq9;
import X.C587710Muc;
import X.InterfaceC1632220sT3;
import Y.AConsumerS101S0100000_14;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS92S0400000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes7.dex */
public final class ECMallBatchReportJsb extends C0N07 {
    public final Lazy d;
    public final String e;
    public final CompositeDisposable f;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final String getName() {
        return this.e;
    }

    @Override // X.C0N07, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        this.f.dispose();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECMallBatchReportJsb(C584940Mq9 mallJsbContext) {
        super(mallJsbContext);
        Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(246));
        this.e = "ec.mallBatchReport";
        this.f = new CompositeDisposable();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v45, types: [T, java.util.Map] */
    @Override // X.C0N07
    public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
        final List listEmptyList;
        IHybridHostABService hostAB;
        Object value;
        IHybridHostABService hostAB2;
        Object value2;
        Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(result, "result");
        if (mallJsbContext.LIZIZ.LIZIZ.isAttached() && !params.isEmpty() && params.get("list") != null) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (((Boolean) this.d.getValue()).booleanValue() && params.get("list") != null) {
                objectRef.element = ECMallFeed.this.LIZIZ.getGlobalProps();
            }
            Object obj = params.get("list");
            if (!(obj instanceof List) || (listEmptyList = (List) obj) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            Integer num = 0;
            ECHybrid eCHybrid = ECHybrid.INSTANCE;
            IHybridHostService iHybridHostServiceObtainECHostService = eCHybrid.obtainECHostService();
            if (iHybridHostServiceObtainECHostService != null && (hostAB2 = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value2 = hostAB2.getValue("mall_tab_opt_async_or_disperse", num)) != 0) {
                num = value2;
            }
            Lazy lazy = ECMallLogUtil.LIZ;
            C0NBR c0nbr = C0NBR.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Key : ");
            sb.append("mall_tab_opt_async_or_disperse");
            sb.append(", Value: ");
            sb.append(num);
            ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
            if (num.intValue() == 1) {
                Long l = 20L;
                IHybridHostService iHybridHostServiceObtainECHostService2 = eCHybrid.obtainECHostService();
                if (iHybridHostServiceObtainECHostService2 != null && (hostAB = iHybridHostServiceObtainECHostService2.getHostAB()) != null && (value = hostAB.getValue("mall_tab_opt_interval_time", l)) != 0) {
                    l = value;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Key : ");
                sb2.append("mall_tab_opt_interval_time");
                sb2.append(", Value: ");
                sb2.append(l);
                ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb2));
                long jLongValue = l.longValue();
                final Ref.IntRef intRef = new Ref.IntRef();
                this.f.add(Observable.timer(jLongValue, TimeUnit.MILLISECONDS, AndroidSchedulers.mainThread()).repeatUntil(new InterfaceC1632220sT3() { // from class: X.0Mut
                    @Override // X.InterfaceC1632220sT3
                    public final boolean getAsBoolean() {
                        if (intRef.element >= listEmptyList.size()) {
                            return true;
                        }
                        return false;
                    }
                }).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS92S0400000_14(intRef, (Ref.IntRef) listEmptyList, (List<? extends Map<String, ? extends Object>>) mallJsbContext, (C584940Mq9) objectRef, (Ref.ObjectRef<Map<String, Object>>) 11), 36)));
            } else {
                Iterator it = listEmptyList.iterator();
                while (it.hasNext()) {
                    Map<String, ? extends Object> mutableMap = MapsKt__MapsKt.toMutableMap((Map) it.next());
                    C587710Muc.LIZ(mutableMap, mallJsbContext);
                    mallJsbContext.LIZIZ.LJJLIIIJILLIZJL.LIZ(mutableMap, (Map) objectRef.element, null, false);
                }
            }
            return C0N07.LJFF(this);
        }
        return C0N07.LIZLLL("container is not attached or params is empty or list is null");
    }
}
