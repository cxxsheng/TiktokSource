package com.bytedance.android.livesdk.livecommerce.promotionlist.opt.repo;

import X.AbstractC2346201Glz;
import X.C0OP6;
import X.C0OP7;
import X.C0OQ3;
import X.C2211111BZa;
import X.C2211131BZc;
import X.C2335311GMs;
import X.C2339611GbM;
import X.C2345421Gkj;
import X.C2345431Gkk;
import X.C2345441Gkl;
import X.C2345451Gkm;
import X.C2345511Gks;
import X.C2345571Gky;
import X.C2575209wJ;
import X.C980220bVR;
import X.InterfaceC2345481Gkp;
import X.InterfaceC2345491Gkq;
import X.InterfaceC2345501Gkr;
import X.InterfaceC2345531Gku;
import X.InterfaceC2346081Gln;
import X.InterfaceC2346091Glo;
import X.InterfaceC2347081GnP;
import Y.AConsumerS138S0100000_51;
import android.os.SystemClock;
import com.bytedance.android.ec.adapter.api.messagev2.model.TraceTimeMetricV2;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.model.live.ECPromotionInterationData;
import com.bytedance.android.ec.model.live.ECPromotionListTopData;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.actionrecord.node.Action;
import com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory;
import com.bytedance.android.livesdk.livecommerce.promotionlist.opt.repo.base.LivePromotionListBaseSubRepo;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListCacheCenter;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource.LivePromotionListLocalDataSource;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource.LivePromotionListRemoteDataSource;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS135S0201000_51;
import kotlin.jvm.internal.ALambdaS576S0200000_51;
import kotlin.jvm.internal.ALambdaS81S0301000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes48.dex */
public final class LivePromotionListRefreshRepository extends LivePromotionListBaseSubRepo implements InterfaceC2346091Glo {
    public final InterfaceC2345531Gku LIZJ;
    public final IDisposableScope LIZLLL;
    public final InterfaceC2345491Gkq LJ;
    public final InterfaceC2345481Gkp LJFF;
    public final C980220bVR LJI;
    public final Function0<InterfaceC2345501Gkr> LJII;
    public final Function0<InterfaceC2347081GnP> LJIIIIZZ;
    public final List<InterfaceC2346081Gln> LJIIIZ;

    @Override // X.InterfaceC2346091Glo
    public final void LIZJ(C2575209wJ message) {
        String str;
        long opTimestamp;
        TraceTimeMetricV2 traceTimeMetricV2;
        Intrinsics.checkNotNullParameter(message, "message");
        int i = C2339611GbM.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[repo] recv list refresh message, enableHandle=");
        sb.append(this.LIZJ.LJIIIIZZ());
        ECLogService.INSTANCE.tag("StreamOpt").i(StringBuilderCache.release(sb));
        if (!this.LIZJ.LJIIIIZZ()) {
            return;
        }
        C2335311GMs c2335311GMs = message.a;
        if (c2335311GMs != null) {
            str = c2335311GMs.LIZ;
        } else {
            str = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C2335311GMs c2335311GMs2 = message.a;
        if (c2335311GMs2 != null && (traceTimeMetricV2 = c2335311GMs2.LIZLLL) != null) {
            opTimestamp = traceTimeMetricV2.getOpTimestamp();
        } else {
            opTimestamp = 0;
        }
        LJIIJJI(new C2211111BZa("list_refresh_msg", str, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("server_to_local", String.valueOf(jCurrentTimeMillis - opTimestamp)))));
        ALambdaS576S0200000_51 aLambdaS576S0200000_51 = new ALambdaS576S0200000_51(this, message, 24);
        ECSPService eCSPService = ECSPService.INSTANCE;
        if (message.b >= eCSPService.getLong("ec_product_list_refresh_timestamp", 0L)) {
            aLambdaS576S0200000_51.invoke();
            eCSPService.setLong("ec_product_list_refresh_timestamp", message.b);
        }
    }

    public final void LJIILIIL(int i, Function0<Unit> function0) {
        C2345431Gkk c2345431GkkLIZLLL = this.LIZJ.LIZLLL();
        if (c2345431GkkLIZLLL != null) {
            C2345431Gkk c2345431GkkLIZ = C2345431Gkk.LIZ(c2345431GkkLIZLLL);
            c2345431GkkLIZ.LJIJI = "";
            c2345431GkkLIZ.LJIJ = 1;
            this.LJFF.LIZLLL(c2345431GkkLIZ, c2345431GkkLIZLLL.LJIILL, 2, true, this.LIZLLL, new ALambdaS81S0301000_51(this, (LivePromotionListRefreshRepository) c2345431GkkLIZ, (C2345431Gkk) i, (int) function0, (Function0<Unit>) 0), new ALambdaS882S0100000_51(this, 87));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePromotionListRefreshRepository(InterfaceC2345531Gku repoContext, IDisposableScope disposableScope, LivePromotionListLocalDataSource localDataSource, LivePromotionListRemoteDataSource remoteDataSource, C980220bVR scatterManager, Function0 fragmentCallback, Function0 listStateProvider, List refreshDataHandlers) {
        super(repoContext);
        Intrinsics.checkNotNullParameter(repoContext, "repoContext");
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        Intrinsics.checkNotNullParameter(localDataSource, "localDataSource");
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        Intrinsics.checkNotNullParameter(scatterManager, "scatterManager");
        Intrinsics.checkNotNullParameter(fragmentCallback, "fragmentCallback");
        Intrinsics.checkNotNullParameter(listStateProvider, "listStateProvider");
        Intrinsics.checkNotNullParameter(refreshDataHandlers, "refreshDataHandlers");
        this.LIZJ = repoContext;
        this.LIZLLL = disposableScope;
        this.LJ = localDataSource;
        this.LJFF = remoteDataSource;
        this.LJI = scatterManager;
        this.LJII = fragmentCallback;
        this.LJIIIIZZ = listStateProvider;
        this.LJIIIZ = refreshDataHandlers;
    }

    public final void LJIIL(boolean z, int i, C2345431Gkk c2345431Gkk, C2345421Gkj c2345421Gkj, String str, int i2, int i3, boolean z2, boolean z3) {
        LivePromotionListCacheCenter livePromotionListCacheCenterLJJJI;
        InterfaceC2345501Gkr interfaceC2345501GkrInvoke;
        List<ECPromotionInterationData> interactionData;
        Pair<List<C0OP6>, List<C0OQ3>> pairLJIIL = this.LJ.LJIIL(str, c2345431Gkk.LIZJ, c2345421Gkj, i2);
        List<C0OP6> first = pairLJIIL.getFirst();
        List<C0OQ3> second = pairLJIIL.getSecond();
        Iterator<T> it = this.LJIIIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC2346081Gln) it.next()).LIZIZ(first, second);
        }
        this.LJ.LJIIIIZZ(str, first, i2, (i2 + i3) - 1, c2345421Gkj.LJII, second);
        if (z) {
            c2345431Gkk.LJIJJLI = z2;
            LJIIIZ(i, Integer.valueOf(i2));
        }
        InterfaceC2345501Gkr interfaceC2345501GkrInvoke2 = this.LJII.invoke();
        if (interfaceC2345501GkrInvoke2 != null) {
            interfaceC2345501GkrInvoke2.aX(c2345421Gkj.LJI);
        }
        PromotionCategory.Companion.getClass();
        if (C2345571Gky.LIZIZ(str) || z3) {
            ECLiveABUtils eCLiveABUtils = ECLiveABUtils.INSTANCE;
            if (!eCLiveABUtils.getENABLE_REQUEST_INTERACTION() && (interfaceC2345501GkrInvoke = this.LJII.invoke()) != null) {
                ECPromotionListTopData eCPromotionListTopData = c2345421Gkj.LJIIJ;
                if (eCPromotionListTopData != null) {
                    interactionData = eCPromotionListTopData.getInteractionData(eCLiveABUtils.getEC_LIVE_LIST_USE_PROMOTION_V2());
                } else {
                    interactionData = null;
                }
                interfaceC2345501GkrInvoke.kN0(interactionData, true, false);
            }
            if ((i2 == 0 || z3) && (livePromotionListCacheCenterLJJJI = LJIIIIZZ().LJJJI()) != null) {
                TransmitHandler transmitHandler = C0OP7.LIZ;
                livePromotionListCacheCenterLJJJI.LJIIZILJ(c2345431Gkk, c2345421Gkj, SystemClock.elapsedRealtime());
            }
        }
    }

    @Override // X.InterfaceC2346091Glo
    public final void LIZIZ(final int i, final Integer num, String str, boolean z, final int i2, final boolean z2, boolean z3, final boolean z4, final C2575209wJ c2575209wJ, final Function0<Unit> function0) {
        String uniqueIndex;
        int i3;
        final boolean z5;
        String str2;
        boolean z6;
        C2335311GMs c2335311GMs;
        List<String> listEmptyList;
        List<String> listEmptyList2;
        LivePromotionListCacheCenter livePromotionListCacheCenterLJJJI;
        final String str3 = str;
        this.LIZJ.LJII().LJFF(str3, z3);
        PromotionCategory.Companion.getClass();
        if (C2345571Gky.LIZIZ(str3) && i == 1 && (livePromotionListCacheCenterLJJJI = LJIIIIZZ().LJJJI()) != null) {
            livePromotionListCacheCenterLJJJI.LJIILIIL();
        }
        PromotionCategory promotionCategoryLJII = this.LJ.LJII();
        if (promotionCategoryLJII != null) {
            uniqueIndex = promotionCategoryLJII.getUniqueIndex();
        } else {
            uniqueIndex = null;
        }
        if (uniqueIndex == null) {
            uniqueIndex = "";
        }
        if (C2345571Gky.LIZJ(uniqueIndex)) {
            if (C2345571Gky.LIZIZ(str3)) {
                InterfaceC2345531Gku interfaceC2345531Gku = this.LIZJ;
                PromotionCategory promotionCategoryLJII2 = this.LJ.LJII();
                if (promotionCategoryLJII2 == null || (listEmptyList2 = promotionCategoryLJII2.getPromotionIds()) == null) {
                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                interfaceC2345531Gku.LJ(i, listEmptyList2, new ALambdaS135S0201000_51(this, (LivePromotionListRefreshRepository) i, (int) function0, (Function0<Unit>) 0));
            }
            if (Intrinsics.areEqual(uniqueIndex, str3)) {
                InterfaceC2345531Gku interfaceC2345531Gku2 = this.LIZJ;
                PromotionCategory promotionCategoryLJII3 = this.LJ.LJII();
                if (promotionCategoryLJII3 == null || (listEmptyList = promotionCategoryLJII3.getPromotionIds()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                interfaceC2345531Gku2.LJ(i, listEmptyList, new ALambdaS135S0201000_51(this, (LivePromotionListRefreshRepository) i, (int) function0, (Function0<Unit>) 1));
            }
        }
        final C2345431Gkk c2345431GkkLIZLLL = this.LIZJ.LIZLLL();
        if (c2345431GkkLIZLLL == null) {
            return;
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = c2345431GkkLIZLLL.LJIILL;
        if (!z) {
            InterfaceC2345491Gkq interfaceC2345491Gkq = this.LJ;
            if (str3 == null) {
                str3 = "";
            }
            interfaceC2345491Gkq.LJIIIIZZ(str3, CollectionsKt__CollectionsKt.emptyList(), 0, intRef.element, -1, CollectionsKt__CollectionsKt.emptyList());
            LJIIIZ(1, null);
            return;
        }
        if (Intrinsics.areEqual(uniqueIndex, str3)) {
            final C2345431Gkk c2345431GkkLIZ = C2345431Gkk.LIZ(c2345431GkkLIZLLL);
            c2345431GkkLIZ.LJIJI = str3;
            c2345431GkkLIZ.LJIJ = i;
            int i4 = intRef.element;
            if (i4 != 0) {
                i3 = (i2 / i4) * i4;
            } else {
                i3 = 0;
            }
            final int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(i3, 0);
            int i5 = intRef.element;
            if (((iCoerceAtLeast + i5) - 1) - i2 < 10) {
                intRef.element = i5 + 10;
            }
            if (z4 || (C2345571Gky.LIZIZ(c2345431GkkLIZ.LJIJI) && iCoerceAtLeast == 0)) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (c2575209wJ != null && (c2335311GMs = c2575209wJ.a) != null) {
                str2 = c2335311GMs.LIZ;
            } else {
                str2 = null;
            }
            LJIIJJI(new C2211131BZc("page_req", str2, MapsKt__MapsKt.mapOf(TuplesKt.to("cur_tab_index", uniqueIndex), TuplesKt.to("all_panel_data", String.valueOf(z5)))));
            C980220bVR c980220bVR = this.LJI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update_product_list_");
            sb.append(str3);
            String strRelease = StringBuilderCache.release(sb);
            if (i != 10) {
                z6 = true;
            } else {
                z6 = false;
            }
            final String str4 = uniqueIndex;
            c980220bVR.LIZJ(strRelease, z6, 0, new Function0<Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.promotionlist.opt.repo.LivePromotionListRefreshRepository$refreshCategoryProductList$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    int iIntValue;
                    InterfaceC2345481Gkp interfaceC2345481Gkp = this.this$0.LJFF;
                    C2345431Gkk c2345431Gkk = c2345431GkkLIZ;
                    int i6 = iCoerceAtLeast;
                    int i7 = intRef.element;
                    Integer num2 = num;
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = 2;
                    }
                    Observable<C2345451Gkm> observableObserveOn = interfaceC2345481Gkp.LIZ(c2345431Gkk, i6, i7, iIntValue, false, z5).observeOn(Schedulers.io());
                    final LivePromotionListRefreshRepository livePromotionListRefreshRepository = this.this$0;
                    final C2575209wJ c2575209wJ2 = c2575209wJ;
                    final String str5 = str4;
                    final int i8 = i;
                    final C2345431Gkk c2345431Gkk2 = c2345431GkkLIZLLL;
                    final String str6 = str3;
                    final int i9 = iCoerceAtLeast;
                    final Ref.IntRef intRef2 = intRef;
                    final boolean z7 = z2;
                    final boolean z8 = z4;
                    final Function0<Unit> function02 = function0;
                    final Integer num3 = num;
                    final int i10 = i2;
                    Disposable disposableSubscribe = observableObserveOn.subscribe(new AConsumerS138S0100000_51((Function1) new Function1<C2345451Gkm, Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.promotionlist.opt.repo.LivePromotionListRefreshRepository$refreshCategoryProductList$3.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(C2345451Gkm c2345451Gkm) {
                            String str7;
                            String uniqueIndex2;
                            String string;
                            C2335311GMs c2335311GMs2;
                            C2345451Gkm c2345451Gkm2 = c2345451Gkm;
                            int i11 = c2345451Gkm2.statusCode;
                            if (i11 != 0) {
                                livePromotionListRefreshRepository.LJIIJ(new AbstractC2346201Glz() { // from class: X.1Gml
                                }, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("status_code", String.valueOf(i11))));
                            } else {
                                LivePromotionListRefreshRepository livePromotionListRefreshRepository2 = livePromotionListRefreshRepository;
                                C2575209wJ c2575209wJ3 = c2575209wJ2;
                                if (c2575209wJ3 != null && (c2335311GMs2 = c2575209wJ3.a) != null) {
                                    str7 = c2335311GMs2.LIZ;
                                } else {
                                    str7 = null;
                                }
                                livePromotionListRefreshRepository2.LJIIJJI(new C2211131BZc(str7));
                                if (!c2345451Gkm2.LJJI()) {
                                    Intrinsics.checkNotNull(c2345451Gkm2);
                                    C2345421Gkj c2345421GkjLIZIZ = C2345441Gkl.LIZIZ(c2345451Gkm2);
                                    LivePromotionListRefreshRepository livePromotionListRefreshRepository3 = livePromotionListRefreshRepository;
                                    String str8 = str5;
                                    PromotionCategory promotionCategoryLJII4 = livePromotionListRefreshRepository3.LJ.LJII();
                                    if (promotionCategoryLJII4 != null) {
                                        uniqueIndex2 = promotionCategoryLJII4.getUniqueIndex();
                                    } else {
                                        uniqueIndex2 = null;
                                    }
                                    if (uniqueIndex2 == null) {
                                        uniqueIndex2 = "";
                                    }
                                    livePromotionListRefreshRepository3.LJIIL(Intrinsics.areEqual(str8, uniqueIndex2), i8, c2345431Gkk2, c2345421GkjLIZIZ, str6, i9, intRef2.element, z7, z8);
                                    if (z8) {
                                        livePromotionListRefreshRepository.getClass();
                                        if (c2345421GkjLIZIZ.LJIIJJI == null && c2345421GkjLIZIZ.LJIILJJIL == null) {
                                            livePromotionListRefreshRepository.LJIIJ(new AbstractC2346201Glz() { // from class: X.1Gmj
                                            }, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("tab_id", str6)));
                                            livePromotionListRefreshRepository.LJIILIIL(i8, function02);
                                        } else {
                                            livePromotionListRefreshRepository.LIZJ.LIZJ(c2345431Gkk2, c2345421GkjLIZIZ, i8, null);
                                            Function0<Unit> function03 = function02;
                                            if (function03 != null) {
                                                function03.invoke();
                                            }
                                        }
                                    } else {
                                        Function0<Unit> function04 = function02;
                                        if (function04 != null) {
                                            function04.invoke();
                                        }
                                    }
                                    String str9 = c2345431Gkk2.LIZJ;
                                    String strLJJIIZI = livePromotionListRefreshRepository.LIZJ.LIZIZ().invoke().LJJIIZI();
                                    Action action = Action.SHOP_LIST_DATA_FROM;
                                    Pair[] pairArr = new Pair[1];
                                    Integer num4 = num3;
                                    if (num4 == null || (string = num4.toString()) == null) {
                                        string = "";
                                    }
                                    pairArr[0] = TuplesKt.to("data_from", string);
                                    C2345511Gks.LIZ(str9, strLJJIIZI, action, MapsKt__MapsKt.mutableMapOf(pairArr));
                                } else if (c2345451Gkm2.LJIIIIZZ() < 0 && i9 > 0 && i10 > 0) {
                                    livePromotionListRefreshRepository.LJIIJ(new AbstractC2346201Glz() { // from class: X.1Gmg
                                    }, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("tab_id", str6)));
                                    livePromotionListRefreshRepository.LIZIZ(i8, num3, str6, true, 0, true, false, false, c2575209wJ2, function02);
                                } else {
                                    livePromotionListRefreshRepository.LJIIJ(new AbstractC2346201Glz() { // from class: X.1Gmh
                                    }, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("tab_id", str6)));
                                    c2345431Gkk2.LJIJJLI = true;
                                    livePromotionListRefreshRepository.LJIIIZ(i8, null);
                                    InterfaceC2345501Gkr interfaceC2345501GkrInvoke = livePromotionListRefreshRepository.LJII.invoke();
                                    if (interfaceC2345501GkrInvoke != null) {
                                        interfaceC2345501GkrInvoke.aX(c2345451Gkm2.LJIL());
                                    }
                                    if (z8) {
                                        livePromotionListRefreshRepository.LJIILIIL(i8, function02);
                                    } else {
                                        Function0<Unit> function05 = function02;
                                        if (function05 != null) {
                                            function05.invoke();
                                        }
                                    }
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }, 16), new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(this.this$0, 68), 16));
                    Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                    DisposableScopeKt.addTo(disposableSubscribe, this.this$0.LIZLLL);
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        if (!C2345571Gky.LIZIZ(str3)) {
            return;
        }
        C980220bVR c980220bVR2 = this.LJI;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("update_product_list_");
        sb2.append(str3);
        final String str5 = uniqueIndex;
        c980220bVR2.LIZJ(StringBuilderCache.release(sb2), true, 0, new Function0<Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.promotionlist.opt.repo.LivePromotionListRefreshRepository$refreshCategoryProductList$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                String str6;
                C2335311GMs c2335311GMs2;
                final C2345431Gkk c2345431GkkLIZ2 = C2345431Gkk.LIZ(c2345431GkkLIZLLL);
                String str7 = str3;
                int i6 = i;
                c2345431GkkLIZ2.LJIJI = str7;
                c2345431GkkLIZ2.LJIJ = i6;
                LivePromotionListRefreshRepository livePromotionListRefreshRepository = this;
                C2575209wJ c2575209wJ2 = c2575209wJ;
                if (c2575209wJ2 != null && (c2335311GMs2 = c2575209wJ2.a) != null) {
                    str6 = c2335311GMs2.LIZ;
                } else {
                    str6 = null;
                }
                livePromotionListRefreshRepository.LJIIJJI(new C2211131BZc("page_req", str6, MapsKt__MapsKt.mapOf(TuplesKt.to("cur_tab_index", str5), TuplesKt.to("all_panel_data", "true"))));
                Observable<C2345451Gkm> observableObserveOn = this.LJFF.LIZ(c2345431GkkLIZ2, 0, intRef.element, 2, false, true).observeOn(Schedulers.io());
                final LivePromotionListRefreshRepository livePromotionListRefreshRepository2 = this;
                final int i7 = i;
                final C2345431Gkk c2345431Gkk = c2345431GkkLIZLLL;
                final String str8 = str3;
                final Ref.IntRef intRef2 = intRef;
                final boolean z7 = z2;
                final boolean z8 = z4;
                final Function0<Unit> function02 = function0;
                final Integer num2 = num;
                final C2575209wJ c2575209wJ3 = c2575209wJ;
                Disposable disposableSubscribe = observableObserveOn.subscribe(new AConsumerS138S0100000_51((Function1) new Function1<C2345451Gkm, Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.promotionlist.opt.repo.LivePromotionListRefreshRepository$refreshCategoryProductList$4.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C2345451Gkm c2345451Gkm) {
                        C2335311GMs c2335311GMs3;
                        String string;
                        C2345451Gkm c2345451Gkm2 = c2345451Gkm;
                        if (c2345451Gkm2.statusCode == 0 && !c2345451Gkm2.LJJI()) {
                            Intrinsics.checkNotNull(c2345451Gkm2);
                            C2345421Gkj c2345421GkjLIZIZ = C2345441Gkl.LIZIZ(c2345451Gkm2);
                            LivePromotionListRefreshRepository livePromotionListRefreshRepository3 = livePromotionListRefreshRepository2;
                            int i8 = i7;
                            C2345431Gkk c2345431Gkk2 = c2345431Gkk;
                            String str9 = str8;
                            String str10 = "";
                            if (str9 == null) {
                                str9 = "";
                            }
                            livePromotionListRefreshRepository3.LJIIL(false, i8, c2345431Gkk2, c2345421GkjLIZIZ, str9, 0, intRef2.element, z7, z8);
                            String str11 = null;
                            livePromotionListRefreshRepository2.LIZJ.LIZJ(c2345431GkkLIZ2, c2345421GkjLIZIZ, i7, null);
                            Function0<Unit> function03 = function02;
                            if (function03 != null) {
                                function03.invoke();
                            }
                            String str12 = c2345431Gkk.LIZJ;
                            String strLJJIIZI = livePromotionListRefreshRepository2.LIZJ.LIZIZ().invoke().LJJIIZI();
                            Action action = Action.SHOP_LIST_DATA_FROM;
                            Pair[] pairArr = new Pair[1];
                            Integer num3 = num2;
                            if (num3 != null && (string = num3.toString()) != null) {
                                str10 = string;
                            }
                            pairArr[0] = TuplesKt.to("data_from", str10);
                            C2345511Gks.LIZ(str12, strLJJIIZI, action, MapsKt__MapsKt.mutableMapOf(pairArr));
                            LivePromotionListRefreshRepository livePromotionListRefreshRepository4 = livePromotionListRefreshRepository2;
                            C2575209wJ c2575209wJ4 = c2575209wJ3;
                            if (c2575209wJ4 != null && (c2335311GMs3 = c2575209wJ4.a) != null) {
                                str11 = c2335311GMs3.LIZ;
                            }
                            livePromotionListRefreshRepository4.LJIIJJI(new C2211131BZc(str11));
                        }
                        return Unit.INSTANCE;
                    }
                }, 16), new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(this, 69), 16));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                DisposableScopeKt.addTo(disposableSubscribe, this.LIZLLL);
                return Unit.INSTANCE;
            }
        });
    }
}
