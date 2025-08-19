package com.ss.android.ugc.aweme.payment.ability;

import X.C13J7;
import X.C13S7;
import X.C1692510u2I;
import X.C1692790u2k;
import X.C1692840u2p;
import X.C1692850u2q;
import X.C1692860u2r;
import X.C1693090u3E;
import X.C1695430u70;
import X.C1697490uAK;
import X.C2124608Dx;
import X.C2318408vz;
import X.InterfaceC1685090tqK;
import X.InterfaceC1692830u2o;
import X.InterfaceC20053613Rr;
import X.InterfaceC2236701CZl;
import Y.AConsumerS92S0100000_4;
import android.util.LruCache;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.exp.PaymentVideoRefreshOptimize;
import com.ss.android.ugc.aweme.exp.PaymentVideoRefreshOptimizeII;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.api.PaymentApi;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.VideoType;
import com.ss.android.ugc.aweme.playlet.service.IPlayletPreloadUtilService;
import com.ss.android.ugc.aweme.playlet.service.PlayletPreloadUtilService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class PaymentDataRefreshAbility implements InterfaceC2236701CZl {
    public Disposable LIZIZ;
    public Disposable LIZJ;
    public Disposable LIZLLL;
    public Disposable LJ;
    public Disposable LJFF;
    public C1697490uAK LJIIIIZZ;
    public final List<InterfaceC1692830u2o> LIZ = new ArrayList();
    public final LruCache<String, Aweme> LJI = new LruCache<>(50);
    public final String LJII = "PaymentDataRefreshAbility";

    @Override // X.C1A9D
    public final void LIZLLL(Map<String, InterfaceC1685090tqK> managers) {
        Intrinsics.checkNotNullParameter(managers, "managers");
    }

    @Override // X.InterfaceC2236701CZl
    public final void LJ(C1692790u2k c1692790u2k) {
        if (c1692790u2k != null) {
            ((ArrayList) this.LIZ).add(c1692790u2k);
        }
    }

    @Override // X.InterfaceC2236701CZl
    public final void LJFF(C1692790u2k c1692790u2k) {
        Disposable disposable;
        TypeIntrinsics.asMutableCollection(this.LIZ).remove(c1692790u2k);
        if (((ArrayList) this.LIZ).isEmpty() && (disposable = this.LIZIZ) != null) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC2236701CZl
    public final void LIZ(Aweme aweme) {
        int type;
        List<Integer> listLIZ;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.isSeriesAweme()) {
            type = VideoType.SERIES.getType();
        } else if (aweme.isMixAweme()) {
            type = VideoType.MIX.getType();
        } else if (aweme.isCopyRightLongVideo()) {
            type = VideoType.LONG_VIDEO.getType();
        } else {
            type = VideoType.AWEME.getType();
        }
        C1692840u2p c1692840u2pLIZ = PaymentVideoRefreshOptimize.LIZ();
        if (c1692840u2pLIZ != null && (listLIZ = c1692840u2pLIZ.LIZ()) != null && listLIZ.contains(Integer.valueOf(type))) {
            Iterator it = ((ArrayList) this.LIZ).iterator();
            while (it.hasNext()) {
                ((InterfaceC1692830u2o) it.next()).LIZ(CollectionsKt__CollectionsJVMKt.listOf(aweme));
            }
        }
    }

    @Override // X.InterfaceC2236701CZl
    public final void LIZIZ(C1692860u2r refreshParam) {
        List<Integer> listLIZ;
        long jLIZIZ;
        Intrinsics.checkNotNullParameter(refreshParam, "refreshParam");
        C1692840u2p c1692840u2pLIZ = PaymentVideoRefreshOptimize.LIZ();
        if (c1692840u2pLIZ != null && (listLIZ = c1692840u2pLIZ.LIZ()) != null && listLIZ.contains(Integer.valueOf(refreshParam.LIZ))) {
            C1692840u2p c1692840u2pLIZ2 = PaymentVideoRefreshOptimize.LIZ();
            if (c1692840u2pLIZ2 != null) {
                jLIZIZ = c1692840u2pLIZ2.LIZIZ();
            } else {
                jLIZIZ = 3;
            }
            this.LIZJ = Observable.timer(jLIZIZ, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS92S0100000_4((Function1) new ALambdaS506S0200000_33(this, refreshParam, 72), 32));
        }
    }

    @Override // X.InterfaceC2236701CZl
    public final void LIZJ(Aweme aweme) {
        C1692850u2q c1692850u2qLIZ;
        long jLIZLLL;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Disposable disposable = this.LJ;
        if (disposable != null) {
            disposable.dispose();
        }
        if (!aweme.isSeriesAweme() || (c1692850u2qLIZ = PaymentVideoRefreshOptimizeII.LIZ()) == null || !c1692850u2qLIZ.LIZIZ() || C1693090u3E.LJIIL(aweme) || C1692510u2I.LIZ(aweme)) {
            return;
        }
        LruCache<String, Aweme> lruCache = this.LJI;
        String aid = aweme.getAid();
        String str = "";
        if (aid == null) {
            aid = "";
        }
        if (lruCache.get(aid) != null) {
            LruCache<String, Aweme> lruCache2 = this.LJI;
            String aid2 = aweme.getAid();
            if (aid2 != null) {
                str = aid2;
            }
            Aweme aweme2 = lruCache2.get(str);
            Intrinsics.checkNotNullExpressionValue(aweme2, "get(...)");
            LJIIIZ(aweme2);
            return;
        }
        C1692850u2q c1692850u2qLIZ2 = PaymentVideoRefreshOptimizeII.LIZ();
        if (c1692850u2qLIZ2 != null) {
            jLIZLLL = c1692850u2qLIZ2.LIZLLL();
        } else {
            jLIZLLL = 3;
        }
        this.LJ = Observable.timer(jLIZLLL, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS92S0100000_4((Function1) new ALambdaS477S0200000_4(this, aweme, 102), 32));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0uAK, X.13Rr] */
    public final void LJIIIZ(final Aweme aweme) {
        Long lValueOf;
        long jLJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme: ");
        sb.append(aweme.getAid());
        sb.append(", current episode: ");
        sb.append(aweme.getSeriesCurrentEpisode());
        sb.append(", start preload ");
        C1692850u2q c1692850u2qLIZ = PaymentVideoRefreshOptimizeII.LIZ();
        if (c1692850u2qLIZ != null) {
            lValueOf = Long.valueOf(c1692850u2qLIZ.LJ());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append("，video=");
        sb.append(aweme.getVideo());
        ALog.i("PaymentDataRefreshAbility_tryPreload", StringBuilderCache.release(sb));
        IPlayletPreloadUtilService iPlayletPreloadUtilServiceLIZLLL = PlayletPreloadUtilService.LIZLLL();
        if (iPlayletPreloadUtilServiceLIZLLL != null) {
            C1692850u2q c1692850u2qLIZ2 = PaymentVideoRefreshOptimizeII.LIZ();
            if (c1692850u2qLIZ2 != null) {
                jLJ = c1692850u2qLIZ2.LJ();
            } else {
                jLJ = 800;
            }
            iPlayletPreloadUtilServiceLIZLLL.LIZJ(aweme, jLJ * 1024, Boolean.TRUE);
        }
        final SimVideoUrlModel simVideoUrlModelLIZJ = C13S7.LIZJ(null, aweme);
        C1697490uAK c1697490uAK = this.LJIIIIZZ;
        if (c1697490uAK != null) {
            C13J7.LIZ().LJFF(c1697490uAK);
        }
        ?? r1 = new InterfaceC20053613Rr() { // from class: X.0uAK
            @Override // X.InterfaceC20053613Rr
            public final /* synthetic */ void onAllUrlInvalid(String str, boolean z) {
            }

            @Override // X.InterfaceC20053613Rr
            public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
                C1024360ced.LIZ(this, j, j2, str);
            }

            @Override // X.InterfaceC20053613Rr
            public /* bridge */ /* synthetic */ void onMdlInternalEvent(int i, JSONObject jSONObject) {
                C1024360ced.LIZIZ(this, i, jSONObject);
            }

            @Override // X.InterfaceC20053613Rr
            public /* bridge */ /* synthetic */ void onStrategyEvent(String str, int i, int i2, String str2) {
                C1024360ced.LIZJ(this, str, i, i2, str2);
            }

            /* JADX WARN: Removed duplicated region for block: B:26:0x009e  */
            @Override // X.InterfaceC20053613Rr
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onDownloadProgress(java.lang.String r6, long r7, long r9) {
                /*
                    r5 = this;
                    com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel r0 = r1
                    if (r0 == 0) goto L9e
                    boolean r1 = r0.hasValidDash()
                    r0 = 1
                    if (r1 != r0) goto L9e
                Lb:
                    java.lang.String r4 = "download bytes "
                    java.lang.String r3 = "PaymentDataRefreshAbility_tryPreload"
                    r1 = 0
                    if (r0 == 0) goto L5a
                    java.lang.String r2 = X.C13QI.LIZIZ(r6)
                    com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel r0 = r1
                    if (r0 == 0) goto L1e
                    java.lang.String r1 = r0.getDashVideoId()
                L1e:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
                    if (r0 == 0) goto L59
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    r1.append(r4)
                    r1.append(r9)
                    java.lang.String r0 = ", vid="
                    r1.append(r0)
                    r1.append(r2)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    com.ss.android.agilelogger.ALog.i(r3, r0)
                    com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager r0 = X.C13J7.LIZ()
                    r0.LJFF(r5)
                    io.reactivex.disposables.Disposable r0 = com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor.LIZ
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2
                    java.lang.String r2 = r0.getAid()
                    boolean r0 = android.text.TextUtils.isEmpty(r2)
                    if (r0 != 0) goto L59
                    android.util.LruCache<java.lang.String, java.lang.Boolean> r1 = com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor.LIZJ
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    r1.put(r2, r0)
                L59:
                    return
                L5a:
                    com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel r0 = r1
                    if (r0 == 0) goto L62
                    java.lang.String r1 = r0.getBitRatedRatioUri()
                L62:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r1)
                    if (r0 == 0) goto L59
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    r1.append(r4)
                    r1.append(r9)
                    java.lang.String r0 = ", key="
                    r1.append(r0)
                    r1.append(r6)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    com.ss.android.agilelogger.ALog.i(r3, r0)
                    com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager r0 = X.C13J7.LIZ()
                    r0.LJFF(r5)
                    io.reactivex.disposables.Disposable r0 = com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor.LIZ
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2
                    java.lang.String r2 = r0.getAid()
                    boolean r0 = android.text.TextUtils.isEmpty(r2)
                    if (r0 != 0) goto L59
                    android.util.LruCache<java.lang.String, java.lang.Boolean> r1 = com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor.LIZJ
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    r1.put(r2, r0)
                    return
                L9e:
                    r0 = 0
                    goto Lb
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1697490uAK.onDownloadProgress(java.lang.String, long, long):void");
            }
        };
        this.LJIIIIZZ = r1;
        C13J7.LIZ().LJJIJLIJ(r1);
        C1695430u70.LJI(aweme, "payment_pre_preload_unpaid_video", "preRequestPaidData", new LinkedHashMap(), new LinkedHashMap());
    }

    @Override // X.InterfaceC2236701CZl
    public final boolean LJI(Aweme aweme, final Function2 requestCallback) {
        Disposable disposableSubscribe;
        Observable<C2124608Dx> observableSubscribeOn;
        Intrinsics.checkNotNullParameter(requestCallback, "requestCallback");
        C1692850u2q c1692850u2qLIZ = PaymentVideoRefreshOptimizeII.LIZ();
        if (c1692850u2qLIZ == null || !c1692850u2qLIZ.LJI() || aweme == null || !aweme.isSeriesAweme() || !C1693090u3E.LJII(aweme) || C1693090u3E.LJIIL(aweme)) {
            return false;
        }
        PaymentApi.LIZ.getClass();
        PaymentApi paymentApiLIZ = C2318408vz.LIZ();
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        Observable<C2124608Dx> observableObserveOn = paymentApiLIZ.queryPaymentAwemeData(aid, 1).observeOn(AndroidSchedulers.mainThread());
        if (observableObserveOn != null && (observableSubscribeOn = observableObserveOn.subscribeOn(Schedulers.io())) != null) {
            disposableSubscribe = observableSubscribeOn.subscribe(new AConsumerS92S0100000_4((Function1) new ALambdaS888S0100000_4(requestCallback, (Function2<? super Aweme, ? super Map<String, String>, Unit>) 621), 32), new AConsumerS92S0100000_4((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.payment.ability.PaymentDataRefreshAbility$requestSimplePaidData$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Function2<Aweme, Map<String, String>, Unit> function2 = requestCallback;
                    Pair[] pairArr = new Pair[2];
                    pairArr[0] = TuplesKt.to("error_code", GeckoXAdapter.INVALID_BUCKET_ID);
                    String message = th.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    pairArr[1] = TuplesKt.to("error_msg", message);
                    function2.invoke(null, MapsKt__MapsKt.mutableMapOf(pairArr));
                    return Unit.INSTANCE;
                }
            }, 32));
        } else {
            disposableSubscribe = null;
        }
        this.LJFF = disposableSubscribe;
        return true;
    }

    public final void LJIIIIZZ(int i, final List list) {
        Disposable disposableSubscribe;
        Observable<BatchDetailList> observableSubscribeOn;
        final int size = list.size();
        if (size <= 0) {
            return;
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = size;
        int i2 = i + 10;
        if (i2 < size) {
            intRef.element = i2;
        }
        String str = this.LJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doRequestPaidData: startIndex=");
        sb.append(i);
        sb.append(", endIndex=");
        sb.append(intRef.element);
        sb.append(", requestAids=");
        sb.append(list.subList(i, intRef.element));
        ALog.i(str, StringBuilderCache.release(sb));
        final List listSubList = list.subList(i, intRef.element);
        PaymentApi.LIZ.getClass();
        Observable<BatchDetailList> observableObserveOn = C2318408vz.LIZ().queryMultiAweme(listSubList.toString()).observeOn(AndroidSchedulers.mainThread());
        if (observableObserveOn != null && (observableSubscribeOn = observableObserveOn.subscribeOn(Schedulers.io())) != null) {
            disposableSubscribe = observableSubscribeOn.subscribe(new AConsumerS92S0100000_4((Function1) new Function1<BatchDetailList, Unit>() { // from class: com.ss.android.ugc.aweme.payment.ability.PaymentDataRefreshAbility$doRequestPaidData$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(BatchDetailList batchDetailList) {
                    BatchDetailList batchDetailList2 = batchDetailList;
                    if (batchDetailList2.getItems() != null && (!r0.isEmpty())) {
                        Iterator it = ((ArrayList) this.this$0.LIZ).iterator();
                        while (it.hasNext()) {
                            InterfaceC1692830u2o interfaceC1692830u2o = (InterfaceC1692830u2o) it.next();
                            List<Aweme> items = batchDetailList2.getItems();
                            if (items == null) {
                                items = new ArrayList<>();
                            }
                            interfaceC1692830u2o.LIZ(items);
                        }
                        List<Aweme> items2 = batchDetailList2.getItems();
                        if (items2 != null) {
                            for (Aweme aweme : items2) {
                                AwemeService.LJIJI().LJIILJJIL(aweme, aweme.getAid());
                            }
                        }
                        ISearchService.Companion.LIZ(ISearchService.LIZ).LLJL(listSubList);
                    }
                    int i3 = intRef.element;
                    if (i3 < size - 1) {
                        this.this$0.LJIIIIZZ(i3, list);
                    }
                    return Unit.INSTANCE;
                }
            }, 32));
        } else {
            disposableSubscribe = null;
        }
        this.LIZIZ = disposableSubscribe;
    }
}
