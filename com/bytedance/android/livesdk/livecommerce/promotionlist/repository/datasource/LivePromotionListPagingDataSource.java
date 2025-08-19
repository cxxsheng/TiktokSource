package com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource;

import X.C0OP6;
import X.C0OQ3;
import X.C0OV6;
import X.C1E86;
import X.C2344681GjX;
import X.C2344691GjY;
import X.C2345421Gkj;
import X.C2345431Gkk;
import X.C2345441Gkl;
import X.C2345451Gkm;
import X.C2345511Gks;
import X.C2345571Gky;
import X.C2346331GmC;
import X.C2346411GmK;
import X.C2346421GmL;
import X.C2346521GmV;
import X.C2346531GmW;
import X.C2347091GnQ;
import X.C622230OLy;
import X.C623230OPu;
import X.InterfaceC1702306eo;
import X.InterfaceC2180871AGs;
import X.InterfaceC2345481Gkp;
import X.InterfaceC2345491Gkq;
import X.InterfaceC2345611Gl2;
import X.InterfaceC2346111Glq;
import Y.AConsumerS138S0100000_51;
import androidx.paging.PositionalDataSource;
import com.bytedance.android.ec.common.api.jump.model.BaseParams;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.core.monitor.CommerceMonitorManager;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.MetricNames;
import com.bytedance.android.ec.model.live.ECPromotionInterationData;
import com.bytedance.android.ec.model.live.ECPromotionListTopData;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.actionrecord.node.Action;
import com.bytedance.android.livesdk.livecommerce.actionrecord.node.ErrorType;
import com.bytedance.android.livesdk.livecommerce.base.paging.PageListLoadStatus;
import com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory;
import com.bytedance.android.livesdk.livecommerce.opt.ECLivePerformanceMonitor;
import com.bytedance.android.livesdk.livecommerce.promotionlist.model.LivePromotionPageCategoryData;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListCacheCenter;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource.LivePromotionListPagingDataSource;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.PromotionListController;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS20S0410000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class LivePromotionListPagingDataSource extends PositionalDataSource<C2344691GjY> implements InterfaceC2346111Glq {
    public static final /* synthetic */ int LJIJ = 0;
    public final C2345431Gkk LIZJ;
    public final InterfaceC2345491Gkq LIZLLL;
    public final InterfaceC2345481Gkp LJ;
    public final Function0<Integer> LJFF;
    public final Function0<List<C0OP6>> LJI;
    public final Function0<InterfaceC2345611Gl2> LJII;
    public final IDisposableScope LJIIIIZZ;
    public final C0OV6 LJIIIZ;
    public final DisposableScope LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public List<C0OQ3> LJIILJJIL;
    public Lambda LJIILL;
    public Lambda LJIILLIIL;
    public final Lazy LJIIZILJ;

    @Override // X.InterfaceC2346111Glq
    public final int LIZIZ() {
        return this.LJIIL;
    }

    @Override // X.InterfaceC2346111Glq
    public final int LIZJ() {
        return this.LJIILIIL;
    }

    @Override // X.InterfaceC2346111Glq
    public final List<C0OQ3> LIZLLL() {
        return this.LJIILJJIL;
    }

    @Override // X.InterfaceC2346111Glq
    public final int getStartPosition() {
        return this.LJIIJJI;
    }

    @Override // X.InterfaceC2346111Glq
    public final void refresh() {
        this.LJIILLIIL = null;
        this.LJIILL = null;
        LJFF();
    }

    public final PromotionListController LJIIL() {
        C2345431Gkk c2345431Gkk = this.LIZJ;
        PromotionListController promotionListControllerLJIIIIZZ = ControllerCenter.LJIIIIZZ(c2345431Gkk.LIZJ, c2345431Gkk.LJ);
        if (promotionListControllerLJIIIIZZ.LJJI()) {
            return promotionListControllerLJIIIIZZ;
        }
        return null;
    }

    public final void LJIILL(int i) {
        LJIL(false, false, i, this.LJIIJJI, this.LJIIL, false, this.LJIILIIL);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    @Override // X.InterfaceC2346111Glq
    public final void LIZ(boolean z) {
        if (z) {
            ?? r0 = this.LJIILLIIL;
            if (r0 != 0) {
                r0.invoke();
            }
            this.LJIILLIIL = null;
            return;
        }
        ?? r02 = this.LJIILL;
        if (r02 != 0) {
            r02.invoke();
        }
        this.LJIILL = null;
    }

    @Override // androidx.paging.PositionalDataSource
    public final void LJIIJJI(PositionalDataSource.LoadRangeParams params, PositionalDataSource.LoadRangeCallback<C2344691GjY> callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LJIIZILJ(params, callback, 0);
    }

    public static void LJIJ(PositionalDataSource.LoadRangeCallback loadRangeCallback, List list) {
        try {
            ECLogService.INSTANCE.tag("live_promotion_list_paging_data_source").d("loadRangeOnResult promotions = " + list.size());
            loadRangeCallback.LIZ(list);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.pro23.rep.dat3.liv244", "loranores", "java/lang/Throwable", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(th, "LoadRangeCallback.onResult error occurs");
            ECLogService.INSTANCE.tag("live_promotion_list_paging_data_source").e("LoadRangeCallback.onResult error occurs", th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02e1  */
    @Override // androidx.paging.PositionalDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(androidx.paging.PositionalDataSource.LoadInitialParams r23, androidx.paging.PositionalDataSource.LoadInitialCallback<X.C2344691GjY> r24) {
        /*
            Method dump skipped, instructions count: 807
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource.LivePromotionListPagingDataSource.LJIIJ(androidx.paging.PositionalDataSource$LoadInitialParams, androidx.paging.PositionalDataSource$LoadInitialCallback):void");
    }

    public static void LJIILLIIL(PositionalDataSource.LoadInitialCallback loadInitialCallback, List list, int i) {
        try {
            ECLogService.INSTANCE.tag("live_promotion_list_paging_data_source").d("loadInitialOnResult promotions = " + ((ArrayList) list).size() + " position = " + i);
            loadInitialCallback.LIZ(i, list);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.pro23.rep.dat3.liv244", "loini1ores", "java/lang/Throwable", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(th, "LoadInitialCallback.onResult error occurs");
            ECLogService.INSTANCE.tag("live_promotion_list_paging_data_source").e("LoadInitialCallback.onResult error occurs", th);
        }
    }

    public final void LJIIZILJ(final PositionalDataSource.LoadRangeParams loadRangeParams, final PositionalDataSource.LoadRangeCallback<C2344691GjY> loadRangeCallback, final int i) {
        final boolean z;
        if (loadRangeParams.startPosition >= this.LJFF.invoke().intValue()) {
            z = true;
        } else {
            z = false;
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.IntRef intRef2 = new Ref.IntRef();
        if (z) {
            if (this.LJIILIIL < 0) {
                LJIJ(loadRangeCallback, CollectionsKt__CollectionsKt.emptyList());
                return;
            }
            InterfaceC2345611Gl2 interfaceC2345611Gl2Invoke = this.LJII.invoke();
            if (interfaceC2345611Gl2Invoke != null) {
                interfaceC2345611Gl2Invoke.P7(PageListLoadStatus.LoadMoreIn, true);
            }
            intRef.element = this.LJIILIIL;
            intRef2.element = loadRangeParams.loadSize;
        } else {
            if (this.LJIIJJI <= 0) {
                LJIJ(loadRangeCallback, CollectionsKt__CollectionsKt.emptyList());
                return;
            }
            InterfaceC2345611Gl2 interfaceC2345611Gl2Invoke2 = this.LJII.invoke();
            if (interfaceC2345611Gl2Invoke2 != null) {
                interfaceC2345611Gl2Invoke2.P7(PageListLoadStatus.LoadMoreIn, false);
            }
            intRef.element = RangesKt___RangesKt.coerceAtLeast(this.LJIIJJI - this.LIZJ.LJIILL, 0);
            intRef2.element = RangesKt___RangesKt.coerceAtMost(this.LIZJ.LJIILL, this.LJIIJJI);
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Disposable disposableSubscribe = this.LJ.LIZ(this.LIZJ, intRef.element, intRef2.element, 1, false, false).observeOn(Schedulers.io()).subscribe(new AConsumerS138S0100000_51((Function1) new Function1<C2345451Gkm, Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource.LivePromotionListPagingDataSource$loadRange$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x0051, code lost:
            
                r22 = true;
             */
            /* JADX WARN: Code restructure failed: missing block: B:47:0x00e3, code lost:
            
                r22 = false;
             */
            /* JADX WARN: Removed duplicated region for block: B:49:0x00f8 A[PHI: r22
              0x00f8: PHI (r22v3 boolean) = (r22v1 boolean), (r22v1 boolean), (r22v1 boolean), (r22v5 boolean), (r22v5 boolean), (r22v5 boolean) binds: [B:37:0x00b3, B:38:0x00b5, B:40:0x00ba, B:15:0x0057, B:16:0x0059, B:18:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:52:0x0165 A[LOOP:0: B:50:0x015f->B:52:0x0165, LOOP_END] */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(X.C2345451Gkm r24) {
                /*
                    Method dump skipped, instructions count: 483
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource.LivePromotionListPagingDataSource$loadRange$1.invoke(java.lang.Object):java.lang.Object");
            }
        }, 19), new AConsumerS138S0100000_51((Function1) new ALambdaS20S0410000_51(booleanRef, (Ref.BooleanRef) z, (boolean) this, (LivePromotionListPagingDataSource) loadRangeParams, (PositionalDataSource.LoadRangeParams) loadRangeCallback, (PositionalDataSource.LoadRangeCallback<C2344691GjY>) 0), 19));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.addTo(disposableSubscribe, this.LJIIJ);
    }

    public final void LJIJJLI(Integer num, String str, String str2) {
        InterfaceC1702306eo<C2346421GmL> interfaceC1702306eoDl1;
        C2346421GmL value;
        int iIntValue;
        InterfaceC1702306eo<C2346421GmL> interfaceC1702306eoDl12;
        C2346421GmL value2;
        if (!EComABUtils.isArsEnable()) {
            return;
        }
        C2345431Gkk c2345431Gkk = this.LIZJ;
        C2346411GmK c2346411GmKLJIILLIIL = ControllerCenter.LIZLLL(c2345431Gkk.LIZJ, c2345431Gkk.LJ).LJIILLIIL();
        if (c2346411GmKLJIILLIIL != null && (interfaceC1702306eoDl12 = c2346411GmKLJIILLIIL.dl1()) != null && (value2 = interfaceC1702306eoDl12.getValue()) != null) {
            value2.LIZLLL(new C2346531GmW(Action.SHOP_LIST_OPEN, MapsKt__MapsKt.mapOf(TuplesKt.to("server_log_id", str), TuplesKt.to("use_cache", "0"))));
        }
        C2345431Gkk c2345431Gkk2 = this.LIZJ;
        C2346411GmK c2346411GmKLJIILLIIL2 = ControllerCenter.LIZLLL(c2345431Gkk2.LIZJ, c2345431Gkk2.LJ).LJIILLIIL();
        if (c2346411GmKLJIILLIIL2 != null && (interfaceC1702306eoDl1 = c2346411GmKLJIILLIIL2.dl1()) != null && (value = interfaceC1702306eoDl1.getValue()) != null) {
            Action action = Action.SHOP_LIST_OPEN;
            ErrorType errorType = ErrorType.NETWORK;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1000;
            }
            if (str2 == null) {
                str2 = "ReportFailureInfoActionEvent onError";
            }
            value.LIZLLL(new C2346521GmV(action, errorType, iIntValue, str2));
        }
    }

    public final void LJIJJ(PositionalDataSource.LoadInitialCallback<C2344691GjY> loadInitialCallback, C623230OPu c623230OPu, int i, int i2) {
        boolean z;
        if (c623230OPu.LIZIZ == 0) {
            List<C0OQ3> list = c623230OPu.LJ;
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.LJIILJJIL = list;
        }
        this.LIZLLL.LJIILIIL(true, false, c623230OPu.LIZIZ, i, this.LIZJ.LJIJI, false, c623230OPu.LIZ, this.LJI);
        List<? extends C0OP6> list2 = c623230OPu.LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new C2344691GjY((C0OP6) it.next()));
        }
        LJIILLIIL(loadInitialCallback, arrayList, c623230OPu.LIZIZ);
        boolean z2 = !c623230OPu.LIZ.isEmpty();
        List<? extends C0OP6> list3 = c623230OPu.LIZ;
        if ((list3 instanceof Collection) && list3.isEmpty()) {
            z = false;
        } else {
            Iterator<T> it2 = list3.iterator();
            while (it2.hasNext()) {
                if (((C0OP6) it2.next()).isOnTopExplaining()) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        LJIL(true, z2, i2, c623230OPu.LIZIZ, c623230OPu.LIZJ, z, c623230OPu.LIZLLL);
    }

    public final void LJIJI(final C2345451Gkm c2345451Gkm, final int i, final int i2, int i3, final PositionalDataSource.LoadInitialCallback<C2344691GjY> loadInitialCallback) {
        String logId;
        Integer numValueOf;
        if (c2345451Gkm != null && c2345451Gkm.statusCode == 0) {
            if (EComABUtils.getAdaptProductBlockSwitch() && c2345451Gkm.LJJI() && c2345451Gkm.LJIIIIZZ() > 0) {
                this.LJ.LJ(this.LIZJ, c2345451Gkm.LJIIIIZZ(), i3, 1, this.LJIIJ, new Function3<Boolean, Integer, C2345451Gkm, Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource.LivePromotionListPagingDataSource$onPageDataResponse$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Integer num, C2345451Gkm c2345451Gkm2) {
                        String logId2;
                        Integer numValueOf2;
                        boolean zBooleanValue = bool.booleanValue();
                        int iIntValue = num.intValue();
                        C2345451Gkm c2345451Gkm3 = c2345451Gkm2;
                        if (zBooleanValue) {
                            c2345451Gkm.LJJIFFI(c2345451Gkm3);
                            this.LJIILIIL(C2345441Gkl.LIZIZ(c2345451Gkm), i, i2, iIntValue, loadInitialCallback);
                        } else {
                            if (EComABUtils.isArsEnable()) {
                                LivePromotionListPagingDataSource livePromotionListPagingDataSource = this;
                                String str = null;
                                if (c2345451Gkm3 != null) {
                                    logId2 = c2345451Gkm3.getLogId();
                                    numValueOf2 = Integer.valueOf(c2345451Gkm3.statusCode);
                                } else {
                                    logId2 = null;
                                    numValueOf2 = null;
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("RequestPageDataAdaptedForProductBlocking onError, ");
                                if (c2345451Gkm3 != null) {
                                    str = c2345451Gkm3.statusMessage;
                                }
                                sb.append(str);
                                sb.append('}');
                                livePromotionListPagingDataSource.LJIJJLI(numValueOf2, logId2, StringBuilderCache.release(sb));
                            }
                            this.LJIILL(i2);
                        }
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            LJIILIIL(C2345441Gkl.LIZIZ(c2345451Gkm), i, i2, i3, loadInitialCallback);
            C2345431Gkk c2345431Gkk = this.LIZJ;
            C2345511Gks.LIZ(c2345431Gkk.LIZJ, c2345431Gkk.LJ, Action.SHOP_LIST_DATA_FROM, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("data_from", ProfileManager.VERSION)));
            return;
        }
        if (EComABUtils.isArsEnable()) {
            String str = null;
            if (c2345451Gkm != null) {
                logId = c2345451Gkm.getLogId();
                numValueOf = Integer.valueOf(c2345451Gkm.statusCode);
            } else {
                logId = null;
                numValueOf = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RequestPageData status onError, ");
            if (c2345451Gkm != null) {
                str = c2345451Gkm.statusMessage;
            }
            sb.append(str);
            LJIJJLI(numValueOf, logId, StringBuilderCache.release(sb));
        }
        LJIILL(i2);
    }

    public final void LJIILIIL(final C2345421Gkj c2345421Gkj, final int i, final int i2, final int i3, final PositionalDataSource.LoadInitialCallback<C2344691GjY> loadInitialCallback) {
        int size;
        String str;
        String str2;
        String str3;
        C2346331GmC c2346331GmC;
        C2346411GmK c2346411GmKLJIILLIIL;
        InterfaceC1702306eo<ECLivePerformanceMonitor> interfaceC1702306eoEl1;
        ECLivePerformanceMonitor value;
        List<PromotionCategory> categories = null;
        if (i2 == 0) {
            C2345431Gkk c2345431Gkk = this.LIZJ;
            if (c2345431Gkk.LJI && (c2346411GmKLJIILLIIL = ControllerCenter.LIZLLL(c2345431Gkk.LIZJ, c2345431Gkk.LJ).LJIILLIIL()) != null && (interfaceC1702306eoEl1 = c2346411GmKLJIILLIIL.el1()) != null && (value = interfaceC1702306eoEl1.getValue()) != null) {
                if (!c2345421Gkj.LJIJ) {
                    value.LJIJ(null, "ec_perf_duration_promotion_list", "request_end");
                    String str4 = value.LJIILL;
                    if (str4 != null) {
                        CommerceMonitorManager.INSTANCE.stopMetricDurationMonitor(str4, MetricNames.LIVE_PROMOTIONS_API_DURATION);
                    }
                }
                C2345431Gkk c2345431Gkk2 = this.LIZJ;
                ControllerCenter.LJIIIIZZ(c2345431Gkk2.LIZJ, c2345431Gkk2.LJ).LJJLIIIJ().put("on_list_api_response", Long.valueOf(System.currentTimeMillis()));
                value.LJIJ(null, "ec_perf_duration_promotion_list", "render_start");
                String str5 = value.LJIILL;
                if (str5 != null) {
                    CommerceMonitorManager.INSTANCE.startMetricDurationMonitor(str5, MetricNames.RENDER_DURATION, null);
                }
            }
        }
        int iLIZ = C1E86.LIZ();
        if (!c2345421Gkj.LJIJ && C2347091GnQ.LIZ(i2) && iLIZ > 0) {
            c2345421Gkj.LJIJJLI = new C2346331GmC();
            C2345431Gkk c2345431Gkk3 = this.LIZJ;
            JSONArray jSONArrayLJLI = ControllerCenter.LJIIIIZZ(c2345431Gkk3.LIZJ, c2345431Gkk3.LJ).LJLI();
            if (jSONArrayLJLI != null && jSONArrayLJLI.length() > 0) {
                C2346331GmC c2346331GmC2 = c2345421Gkj.LJIJJLI;
                if (c2346331GmC2 != null) {
                    c2346331GmC2.LIZJ = ProfileManager.VERSION;
                }
                C0OP6 c0op6 = c2345421Gkj.LIZLLL;
                if (c0op6 != null && c0op6.containsIconTag("smart_product")) {
                    C2346331GmC c2346331GmC3 = c2345421Gkj.LJIJJLI;
                    if (c2346331GmC3 != null) {
                        c2346331GmC3.LIZ = ProfileManager.VERSION;
                    }
                    int length = jSONArrayLJLI.length();
                    for (int i4 = 0; i4 < length; i4++) {
                        JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayLJLI, i4);
                        if (Intrinsics.areEqual(jSONObject.optString("product_id"), c0op6.getProductId()) && (c2346331GmC = c2345421Gkj.LJIJJLI) != null) {
                            String strValueOf = String.valueOf(jSONObject.optInt("grass_type", 0));
                            Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
                            c2346331GmC.LIZIZ = strValueOf;
                        }
                    }
                }
            }
            C622230OLy c622230OLy = new C622230OLy("livesdk_live_list_show_smart", BaseParams.INSTANCE);
            C2346331GmC c2346331GmC4 = c2345421Gkj.LJIJJLI;
            if (c2346331GmC4 != null) {
                str = c2346331GmC4.LIZ;
            } else {
                str = null;
            }
            c622230OLy.LIZJ("smart_product_exist", str);
            C2346331GmC c2346331GmC5 = c2345421Gkj.LJIJJLI;
            if (c2346331GmC5 != null) {
                str2 = c2346331GmC5.LIZJ;
            } else {
                str2 = null;
            }
            c622230OLy.LIZJ("have_smart_like_product", str2);
            C2346331GmC c2346331GmC6 = c2345421Gkj.LJIJJLI;
            if (c2346331GmC6 != null) {
                str3 = c2346331GmC6.LIZIZ;
            } else {
                str3 = null;
            }
            c622230OLy.LIZJ("smart_grass_type", str3);
            c622230OLy.LJII(null);
        }
        InterfaceC2345611Gl2 interfaceC2345611Gl2Invoke = this.LJII.invoke();
        if (interfaceC2345611Gl2Invoke != null) {
            String str6 = this.LIZJ.LJIJI;
            List<? extends C0OP6> list = c2345421Gkj.LIZ;
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
            interfaceC2345611Gl2Invoke.Ba(size, str6);
        }
        LivePromotionPageCategoryData livePromotionPageCategoryData = c2345421Gkj.LJIILJJIL;
        if (livePromotionPageCategoryData != null) {
            categories = livePromotionPageCategoryData.getCategories();
        }
        final String str7 = this.LIZJ.LJIIZILJ;
        if (str7 != null && str7.length() > 0 && categories != null && (!(categories instanceof Collection) || !categories.isEmpty())) {
            Iterator<T> it = categories.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((PromotionCategory) it.next()).getUniqueIndex(), str7)) {
                    C2345431Gkk c2345431Gkk4 = this.LIZJ;
                    c2345431Gkk4.LJIJI = str7;
                    c2345431Gkk4.LJIJ = 7;
                    C2345431Gkk c2345431Gkk5 = this.LIZJ;
                    c2345431Gkk5.LJIJJ = 0;
                    this.LJ.LIZLLL(c2345431Gkk5, c2345431Gkk5.LJIILL, 1, false, this.LJIIIIZZ, new Function2<Integer, C2345451Gkm, Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource.LivePromotionListPagingDataSource$handleFirstPageData$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Integer num, C2345451Gkm c2345451Gkm) {
                            List<PromotionCategory> categories2;
                            num.intValue();
                            C2345451Gkm tabResp = c2345451Gkm;
                            Intrinsics.checkNotNullParameter(tabResp, "tabResp");
                            C2345421Gkj c2345421GkjLIZIZ = C2345441Gkl.LIZIZ(tabResp);
                            C2345421Gkj c2345421Gkj2 = c2345421Gkj;
                            String str8 = str7;
                            LivePromotionListPagingDataSource livePromotionListPagingDataSource = this.this$0;
                            int i5 = i;
                            int i6 = i2;
                            int i7 = i3;
                            PositionalDataSource.LoadInitialCallback<C2344691GjY> loadInitialCallback2 = loadInitialCallback;
                            c2345421Gkj2.LIZ = c2345421GkjLIZIZ.LIZ;
                            LivePromotionPageCategoryData livePromotionPageCategoryData2 = c2345421Gkj2.LJIILJJIL;
                            if (livePromotionPageCategoryData2 != null && (categories2 = livePromotionPageCategoryData2.getCategories()) != null) {
                                for (PromotionCategory promotionCategory : categories2) {
                                    if (Intrinsics.areEqual(promotionCategory.getUniqueIndex(), str8)) {
                                        promotionCategory.setSelected(true);
                                        livePromotionListPagingDataSource.LIZLLL.LIZIZ(promotionCategory);
                                    } else {
                                        promotionCategory.setSelected(false);
                                    }
                                }
                            }
                            LivePromotionListPagingDataSource.LJIILJJIL(livePromotionListPagingDataSource, c2345421Gkj2, i5, i6, i7, loadInitialCallback2, "", str8, c2345421GkjLIZIZ.LJII);
                            this.this$0.LIZJ.LJIIZILJ = null;
                            return Unit.INSTANCE;
                        }
                    }, new Function0<Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource.LivePromotionListPagingDataSource$handleFirstPageData$6$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            C2345431Gkk c2345431Gkk6 = this.this$0.LIZJ;
                            c2345431Gkk6.LJIIZILJ = null;
                            c2345431Gkk6.LJIJI = "";
                            c2345431Gkk6.LJIJJ = i;
                            c2345431Gkk6.LJIJ = i2;
                            LivePromotionListPagingDataSource livePromotionListPagingDataSource = this.this$0;
                            C2345421Gkj c2345421Gkj2 = c2345421Gkj;
                            LivePromotionListPagingDataSource.LJIILJJIL(livePromotionListPagingDataSource, c2345421Gkj2, i, i2, i3, loadInitialCallback, livePromotionListPagingDataSource.LIZJ.LJIJI, null, c2345421Gkj2.LJII);
                            return Unit.INSTANCE;
                        }
                    });
                    return;
                }
            }
        }
        LJIILJJIL(this, c2345421Gkj, i, i2, i3, loadInitialCallback, this.LIZJ.LJIJI, null, c2345421Gkj.LJII);
    }

    public final void LJJ(int i, int i2, int i3, boolean z, boolean z2, boolean z3) {
        if (z2) {
            this.LJIIJJI = i;
            this.LJIIL = i2;
            if (z) {
                this.LJIILIIL = i3;
            }
            if (z3) {
                InterfaceC2345611Gl2 interfaceC2345611Gl2Invoke = this.LJII.invoke();
                if (interfaceC2345611Gl2Invoke != null) {
                    interfaceC2345611Gl2Invoke.P7(PageListLoadStatus.LoadMoreEnd, z);
                    return;
                }
                return;
            }
            InterfaceC2345611Gl2 interfaceC2345611Gl2Invoke2 = this.LJII.invoke();
            if (interfaceC2345611Gl2Invoke2 == null) {
                return;
            }
            interfaceC2345611Gl2Invoke2.P7(PageListLoadStatus.LoadMoreSuccess, z);
            return;
        }
        InterfaceC2345611Gl2 interfaceC2345611Gl2Invoke3 = this.LJII.invoke();
        if (interfaceC2345611Gl2Invoke3 == null) {
            return;
        }
        interfaceC2345611Gl2Invoke3.P7(PageListLoadStatus.LoadMoreError, z);
    }

    public final void LJJI(boolean z, String str, String str2, int i, int i2, C2345421Gkj c2345421Gkj) {
        InterfaceC2345611Gl2 interfaceC2345611Gl2Invoke;
        List<ECPromotionInterationData> interactionData;
        int size;
        boolean z2;
        boolean z3;
        PromotionListController promotionListControllerLJIIL;
        LivePromotionListCacheCenter livePromotionListCacheCenterLJJJI;
        List<? extends C0OP6> list;
        PromotionCategory.Companion.getClass();
        if (C2345571Gky.LIZIZ(str) && i2 == 0 && C2347091GnQ.LIZ(i)) {
            List<? extends C0OP6> list2 = c2345421Gkj.LIZ;
            if (list2 != null) {
                size = list2.size();
            } else {
                size = 0;
            }
            if (size > 0 || c2345421Gkj.LIZJ != null || ((list = c2345421Gkj.LIZIZ) != null && (!list.isEmpty()))) {
                z2 = true;
            } else {
                z2 = false;
            }
            c2345421Gkj.LJIJI = z2;
            if (i == 9) {
                z3 = true;
            } else {
                z3 = false;
            }
            InterfaceC2345611Gl2 interfaceC2345611Gl2Invoke2 = this.LJII.invoke();
            if (interfaceC2345611Gl2Invoke2 != null) {
                interfaceC2345611Gl2Invoke2.LJIIIIZZ(this.LIZJ, c2345421Gkj, i, z3, str2);
            }
            if (!ECLiveABUtils.INSTANCE.getLIST_FPS_OPT_CONFIG().getEnableOpt() && (promotionListControllerLJIIL = LJIIL()) != null && (livePromotionListCacheCenterLJJJI = promotionListControllerLJIIL.LJJJI()) != null) {
                LivePromotionListCacheCenter.LJII(livePromotionListCacheCenterLJJJI);
                return;
            }
            return;
        }
        if (!C2345571Gky.LIZIZ(str)) {
            return;
        }
        ECLiveABUtils eCLiveABUtils = ECLiveABUtils.INSTANCE;
        if (eCLiveABUtils.getENABLE_REQUEST_INTERACTION() || (interfaceC2345611Gl2Invoke = this.LJII.invoke()) == null) {
            return;
        }
        ECPromotionListTopData eCPromotionListTopData = c2345421Gkj.LJIIJ;
        if (eCPromotionListTopData != null) {
            interactionData = eCPromotionListTopData.getInteractionData(eCLiveABUtils.getEC_LIVE_LIST_USE_PROMOTION_V2());
        } else {
            interactionData = null;
        }
        interfaceC2345611Gl2Invoke.LJII(interactionData, z);
    }

    public final void LJIL(boolean z, boolean z2, int i, int i2, int i3, boolean z3, int i4) {
        if (z) {
            this.LJIIJJI = i2;
            this.LJIIL = i3;
            this.LJIILIIL = i4;
            if (z2) {
                InterfaceC2345611Gl2 interfaceC2345611Gl2Invoke = this.LJII.invoke();
                if (interfaceC2345611Gl2Invoke != null) {
                    interfaceC2345611Gl2Invoke.N6(new C2344681GjX<>(i, PageListLoadStatus.InitializeSuccess, z3));
                }
                if (i4 > 0) {
                    InterfaceC2345611Gl2 interfaceC2345611Gl2Invoke2 = this.LJII.invoke();
                    if (interfaceC2345611Gl2Invoke2 != null) {
                        interfaceC2345611Gl2Invoke2.P7(PageListLoadStatus.LoadMoreSuccess, true);
                    }
                } else {
                    InterfaceC2345611Gl2 interfaceC2345611Gl2Invoke3 = this.LJII.invoke();
                    if (interfaceC2345611Gl2Invoke3 != null) {
                        interfaceC2345611Gl2Invoke3.P7(PageListLoadStatus.LoadMoreEnd, true);
                    }
                }
                if (i2 > 0) {
                    InterfaceC2345611Gl2 interfaceC2345611Gl2Invoke4 = this.LJII.invoke();
                    if (interfaceC2345611Gl2Invoke4 != null) {
                        interfaceC2345611Gl2Invoke4.P7(PageListLoadStatus.LoadMoreSuccess, false);
                        return;
                    }
                    return;
                }
                InterfaceC2345611Gl2 interfaceC2345611Gl2Invoke5 = this.LJII.invoke();
                if (interfaceC2345611Gl2Invoke5 == null) {
                    return;
                }
                interfaceC2345611Gl2Invoke5.P7(PageListLoadStatus.LoadMoreEnd, false);
                return;
            }
            InterfaceC2345611Gl2 interfaceC2345611Gl2Invoke6 = this.LJII.invoke();
            if (interfaceC2345611Gl2Invoke6 != null) {
                interfaceC2345611Gl2Invoke6.N6(new C2344681GjX<>(i, PageListLoadStatus.InitializeEmpty, false));
            }
            InterfaceC2345611Gl2 interfaceC2345611Gl2Invoke7 = this.LJII.invoke();
            if (interfaceC2345611Gl2Invoke7 != null) {
                interfaceC2345611Gl2Invoke7.P7(PageListLoadStatus.LoadMoreEnd, true);
            }
            InterfaceC2345611Gl2 interfaceC2345611Gl2Invoke8 = this.LJII.invoke();
            if (interfaceC2345611Gl2Invoke8 == null) {
                return;
            }
            interfaceC2345611Gl2Invoke8.P7(PageListLoadStatus.LoadMoreEnd, false);
            return;
        }
        InterfaceC2345611Gl2 interfaceC2345611Gl2Invoke9 = this.LJII.invoke();
        if (interfaceC2345611Gl2Invoke9 != null) {
            interfaceC2345611Gl2Invoke9.N6(new C2344681GjX<>(i, PageListLoadStatus.InitializeError, false));
        }
        InterfaceC2345611Gl2 interfaceC2345611Gl2Invoke10 = this.LJII.invoke();
        if (interfaceC2345611Gl2Invoke10 != null) {
            interfaceC2345611Gl2Invoke10.P7(PageListLoadStatus.LoadMoreEnd, true);
        }
        InterfaceC2345611Gl2 interfaceC2345611Gl2Invoke11 = this.LJII.invoke();
        if (interfaceC2345611Gl2Invoke11 == null) {
            return;
        }
        interfaceC2345611Gl2Invoke11.P7(PageListLoadStatus.LoadMoreEnd, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LivePromotionListPagingDataSource(C2345431Gkk requestParams, InterfaceC2345491Gkq localDataSource, InterfaceC2345481Gkp remoteDataSource, Function0<Integer> getPositionOffset, Function0<? extends List<? extends C0OP6>> getCurrentPromotions, Function0<? extends InterfaceC2345611Gl2> repositoryCallback, IDisposableScope disposableScope, C0OV6 roomContextController) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        Intrinsics.checkNotNullParameter(localDataSource, "localDataSource");
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        Intrinsics.checkNotNullParameter(getPositionOffset, "getPositionOffset");
        Intrinsics.checkNotNullParameter(getCurrentPromotions, "getCurrentPromotions");
        Intrinsics.checkNotNullParameter(repositoryCallback, "repositoryCallback");
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        Intrinsics.checkNotNullParameter(roomContextController, "roomContextController");
        this.LIZJ = requestParams;
        this.LIZLLL = localDataSource;
        this.LJ = remoteDataSource;
        this.LJFF = getPositionOffset;
        this.LJI = getCurrentPromotions;
        this.LJII = repositoryCallback;
        this.LJIIIIZZ = disposableScope;
        this.LJIIIZ = roomContextController;
        DisposableScope disposableScope2 = new DisposableScope();
        this.LJIIJ = disposableScope2;
        this.LJIILJJIL = CollectionsKt__CollectionsKt.emptyList();
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(113));
        disposableScope.add(disposableScope2.compositeDisposable());
        LJ(new InterfaceC2180871AGs() { // from class: X.1Glv
            @Override // X.InterfaceC2180871AGs
            public final void z2() {
                LivePromotionListPagingDataSource livePromotionListPagingDataSource = this.LIZ;
                livePromotionListPagingDataSource.LJIILL = null;
                livePromotionListPagingDataSource.LJIILLIIL = null;
                livePromotionListPagingDataSource.LJIIJ.clearDisposable();
            }
        });
    }

    public static final void LJIILJJIL(LivePromotionListPagingDataSource livePromotionListPagingDataSource, C2345421Gkj c2345421Gkj, int i, int i2, int i3, PositionalDataSource.LoadInitialCallback<C2344691GjY> loadInitialCallback, String str, String str2, int i4) {
        boolean z;
        InterfaceC2345611Gl2 interfaceC2345611Gl2Invoke;
        InterfaceC2345491Gkq interfaceC2345491Gkq = livePromotionListPagingDataSource.LIZLLL;
        C2345431Gkk c2345431Gkk = livePromotionListPagingDataSource.LIZJ;
        Pair<List<C0OP6>, List<C0OQ3>> pairLJIIL = interfaceC2345491Gkq.LJIIL(c2345431Gkk.LJIJI, c2345431Gkk.LIZJ, c2345421Gkj, i);
        List<C0OP6> first = pairLJIIL.getFirst();
        if (livePromotionListPagingDataSource.LJIIJJI == 0) {
            List<C0OQ3> second = pairLJIIL.getSecond();
            Intrinsics.checkNotNullParameter(second, "<set-?>");
            livePromotionListPagingDataSource.LJIILJJIL = second;
        }
        boolean z2 = !first.isEmpty();
        if ((first instanceof Collection) && first.isEmpty()) {
            z = false;
        } else {
            Iterator<T> it = first.iterator();
            while (it.hasNext()) {
                if (((C0OP6) it.next()).isOnTopExplaining()) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        livePromotionListPagingDataSource.LJIL(true, z2, i2, i, (i + i3) - 1, z, i4);
        livePromotionListPagingDataSource.LJJI(true, str, str2, i2, i, c2345421Gkj);
        livePromotionListPagingDataSource.LIZLLL.LJIILIIL(true, false, i, i, livePromotionListPagingDataSource.LIZJ.LJIJI, c2345421Gkj.LJIJ, first, livePromotionListPagingDataSource.LJI);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(first, 10));
        Iterator<T> it2 = first.iterator();
        while (it2.hasNext()) {
            arrayList.add(new C2344691GjY((C0OP6) it2.next()));
        }
        LJIILLIIL(loadInitialCallback, arrayList, i);
        if (!c2345421Gkj.LJIJ) {
            String str3 = livePromotionListPagingDataSource.LIZJ.LJIJI;
            if ((str3 == null || str3.length() == 0) && CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 4, 6}).contains(Integer.valueOf(i2)) && (interfaceC2345611Gl2Invoke = livePromotionListPagingDataSource.LJII.invoke()) != null) {
                interfaceC2345611Gl2Invoke.ye(first);
            }
        }
    }
}
