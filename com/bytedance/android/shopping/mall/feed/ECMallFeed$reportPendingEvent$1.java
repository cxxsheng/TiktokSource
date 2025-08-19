package com.bytedance.android.shopping.mall.feed;

import X.C0NBR;
import X.InterfaceC1632220sT3;
import Y.AConsumerS101S0100000_14;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS92S0400000_14;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* loaded from: classes7.dex */
public final class ECMallFeed$reportPendingEvent$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ boolean $isDelayAndDisperse;
    public final /* synthetic */ ECMallFeed this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECMallFeed$reportPendingEvent$1(ECMallFeed eCMallFeed, boolean z) {
        super(0);
        this.this$0 = eCMallFeed;
        this.$isDelayAndDisperse = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        final Map<String, Object> globalProps;
        IHybridHostABService hostAB;
        Object value;
        IHybridHostABService hostAB2;
        Object value2;
        if (((Boolean) this.this$0.LJIJJ.getValue()).booleanValue()) {
            globalProps = ECMallFeed.this.LIZIZ.getGlobalProps();
        } else {
            globalProps = null;
        }
        if (this.$isDelayAndDisperse) {
            Long l = 20L;
            ECHybrid eCHybrid = ECHybrid.INSTANCE;
            IHybridHostService iHybridHostServiceObtainECHostService = eCHybrid.obtainECHostService();
            if (iHybridHostServiceObtainECHostService != null && (hostAB2 = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value2 = hostAB2.getValue("mall_tab_opt_interval_time", l)) != 0) {
                l = value2;
            }
            Lazy lazy = ECMallLogUtil.LIZ;
            C0NBR c0nbr = C0NBR.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Key : ");
            sb.append("mall_tab_opt_interval_time");
            sb.append(", Value: ");
            sb.append(l);
            ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
            final long jLongValue = l.longValue();
            Long l2 = 1000L;
            IHybridHostService iHybridHostServiceObtainECHostService2 = eCHybrid.obtainECHostService();
            if (iHybridHostServiceObtainECHostService2 != null && (hostAB = iHybridHostServiceObtainECHostService2.getHostAB()) != null && (value = hostAB.getValue("mall_tab_opt_delay_time", l2)) != 0) {
                l2 = value;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Key : ");
            sb2.append("mall_tab_opt_delay_time");
            sb2.append(", Value: ");
            sb2.append(l2);
            ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb2));
            long jLongValue2 = l2.longValue();
            final List list = CollectionsKt___CollectionsKt.toList(this.this$0.LJJL);
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "ECMallFeed$reportPendingEvent$1_invoke");
            final ECMallFeed eCMallFeed = this.this$0;
            transmitHandler.postDelayed(new Runnable() { // from class: com.bytedance.android.shopping.mall.feed.ECMallFeed$reportPendingEvent$1.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final Ref.IntRef intRef = new Ref.IntRef();
                    Observable<Long> observableTimer = Observable.timer(jLongValue, TimeUnit.MILLISECONDS, AndroidSchedulers.mainThread());
                    final List<Map<String, Object>> list2 = list;
                    eCMallFeed.LLD.add(observableTimer.repeatUntil(new InterfaceC1632220sT3() { // from class: X.0Mus
                        @Override // X.InterfaceC1632220sT3
                        public final boolean getAsBoolean() {
                            if (intRef.element >= list2.size()) {
                                return true;
                            }
                            return false;
                        }
                    }).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS92S0400000_14(intRef, (Ref.IntRef) list, (List<? extends Map<String, ? extends Object>>) eCMallFeed, (ECMallFeed) globalProps, (Map<String, ? extends Object>) 10), 34)));
                }
            }, jLongValue2);
        } else {
            ECMallFeed eCMallFeed2 = this.this$0;
            Iterator it = ((CopyOnWriteArrayList) eCMallFeed2.LJJL).iterator();
            while (it.hasNext()) {
                eCMallFeed2.LJJLIIIJILLIZJL.LJ((Map) it.next(), false, globalProps);
            }
        }
        ((CopyOnWriteArrayList) this.this$0.LJJL).clear();
        return Unit.INSTANCE;
    }
}
