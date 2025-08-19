package com.ss.android.ugc.aweme.playlet.pocket;

import X.AbstractC2276421Dwj;
import X.AbstractC554310Lhq;
import X.C1251120iYN;
import X.C1254970iea;
import X.C1289000jXT;
import X.C1298800jnH;
import X.C1695890u7k;
import X.C1695900u7l;
import X.C1696080u83;
import X.C1696230u8I;
import X.C1696470u8g;
import X.C1696790u9C;
import X.C1696920u9P;
import X.C1994307ko;
import X.C510660Jtd;
import X.C554340Lht;
import X.C554890Lim;
import X.C562730LvQ;
import X.InterfaceC1255000ied;
import X.InterfaceC1351250l9s;
import X.InterfaceC1351320l9z;
import X.InterfaceC2264641Ddj;
import X.InterfaceC2276441Dwl;
import android.os.Looper;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.playlet.performance.PreloadSeriesDataMode;
import com.ss.android.ugc.aweme.playlet.performance.RouterPreloadType;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesDetailOperator;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SeriesDetailOperator implements InterfaceC1351250l9s, InterfaceC1351320l9z {
    public static final /* synthetic */ int g = 0;
    public final SeriesViewModel a;
    public FragmentActivity b;
    public final TransmitHandler c;
    public InterfaceC2264641Ddj d;
    public boolean e;
    public String f;

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean deleteItemByUid(String str) {
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final int getPageType(int i) {
        return 0;
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean inOriginState() {
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean isDataEmpty() {
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean isHasMore() {
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean isLoadMoreWhileDelete() {
        return false;
    }

    @Override // X.InterfaceC1351320l9z
    public final /* synthetic */ boolean shouldSetRefreshListener() {
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final void unInit() {
    }

    @Override // X.InterfaceC1351250l9s
    public final Object getViewModel() {
        return this.a;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean cannotLoadLatest() {
        return !this.a.F.LIZIZ;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean cannotLoadMore() {
        return !this.a.F.LIZ;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean isLoading() {
        Boolean value = getValue();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(value, bool) && !Intrinsics.areEqual(getValue(), bool) && !Intrinsics.areEqual(getValue(), bool)) {
            return false;
        }
        return true;
    }

    public SeriesDetailOperator(SeriesViewModel seriesViewModel) {
        Intrinsics.checkNotNullParameter(seriesViewModel, "seriesViewModel");
        this.a = seriesViewModel;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SeriesDetailOperator_<init>_mainHandler");
        this.c = transmitHandler;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean init(Fragment owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        FragmentActivity activity = owner.getActivity();
        this.b = activity;
        if (activity != null) {
            C554890Lim.LIZ(activity).a.setValue(Boolean.valueOf(BaseDataFlowViewModel.this.r));
            return true;
        }
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean deleteItem(String aid) {
        int iIntValue;
        BaseDataFlowViewModel baseDataFlowViewModelTl1;
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (this.a.Vl1()) {
            baseDataFlowViewModelTl1 = this.a;
        } else {
            SeriesViewModel seriesViewModel = this.a;
            String strPl1 = seriesViewModel.Pl1();
            Integer value = this.a.G.getValue();
            if (value != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = 1008611;
            }
            baseDataFlowViewModelTl1 = seriesViewModel.Tl1(iIntValue, strPl1);
        }
        if (!baseDataFlowViewModelTl1.a.LIZLLL) {
            return false;
        }
        Iterator it = ((ArrayList) baseDataFlowViewModelTl1.nl1()).iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (Intrinsics.areEqual(((Aweme) next).getAid(), aid)) {
                BaseDataFlowViewModel.El1(baseDataFlowViewModelTl1, new C554340Lht(i));
                baseDataFlowViewModelTl1.tl1();
                return true;
            }
            i = i2;
        }
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final void bindView(final InterfaceC2264641Ddj detailFragmentPanel) {
        PlayletVideoParam playletVideoParam;
        final PlayletVideoParam playletVideoParam2;
        Object objLIZJ;
        String preloadTicket;
        C1696920u9P c1696920u9P;
        RouterPreloadType routerPreloadType;
        Intrinsics.checkNotNullParameter(detailFragmentPanel, "detailFragmentPanel");
        this.d = detailFragmentPanel;
        FragmentActivity fragmentActivity = this.b;
        if (fragmentActivity != null) {
            C1994307ko.b.getClass();
            final FeedParam feedParamLIZ = C562730LvQ.LIZ(fragmentActivity);
            C1696230u8I c1696230u8ILIZIZ = C1298800jnH.LIZIZ(feedParamLIZ.getSeriesId(), "series_play_page");
            c1696230u8ILIZIZ.getClass();
            C1696230u8I c1696230u8I = C1298800jnH.LIZIZ;
            if (!Intrinsics.areEqual(c1696230u8ILIZIZ, c1696230u8I) && c1696230u8ILIZIZ.LJIILL() && c1696230u8ILIZIZ.LJJI == 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                c1696230u8ILIZIZ.LJJI = jCurrentTimeMillis;
                c1696230u8ILIZIZ.LJIILJJIL(jCurrentTimeMillis, "bind_view_op", null, true);
            }
            if (!TextUtils.equals(feedParamLIZ.getPreviousPage(), "playlet_detail")) {
                C1695900u7l c1695900u7lLIZ = C1695890u7k.LIZ(fragmentActivity);
                if (c1695900u7lLIZ != null) {
                    playletVideoParam2 = c1695900u7lLIZ.a;
                } else {
                    playletVideoParam2 = null;
                }
                Aweme awemeLIZ = C1696080u83.LIZ(feedParamLIZ, playletVideoParam2, this.a);
                if (playletVideoParam2 == null || (preloadTicket = playletVideoParam2.getPreloadTicket()) == null || preloadTicket.length() == 0) {
                    C1251120iYN c1251120iYNLJJIJIL = RouteMonitor.LJJJJLL().LJJIJIL();
                    if (c1251120iYNLJJIJIL != null) {
                        objLIZJ = c1251120iYNLJJIJIL.LIZJ("__route_preload_task_tickets__");
                    } else {
                        objLIZJ = null;
                    }
                    if (objLIZJ instanceof String) {
                        preloadTicket = (String) objLIZJ;
                    } else {
                        preloadTicket = null;
                    }
                    if (c1251120iYNLJJIJIL != null) {
                        c1251120iYNLJJIJIL.LJIIJ.remove("__route_preload_task_tickets__");
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("router preloadTickets = ");
                sb.append(preloadTicket);
                C1289000jXT.LIZ(StringBuilderCache.release(sb));
                if (awemeLIZ == null && !TextUtils.isEmpty(preloadTicket)) {
                    List<InterfaceC1255000ied> list = C1254970iea.LIZ;
                    if (preloadTicket == null) {
                        preloadTicket = "";
                    }
                    AbstractC2276421Dwj abstractC2276421DwjLIZIZ = C1254970iea.LIZIZ(preloadTicket);
                    if ((abstractC2276421DwjLIZIZ instanceof C1696920u9P) && (c1696920u9P = (C1696920u9P) abstractC2276421DwjLIZIZ) != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("router preload task exist status = ");
                        sb2.append(c1696920u9P.LIZIZ);
                        C1289000jXT.LIZ(StringBuilderCache.release(sb2));
                        boolean z = c1696920u9P.LJFF.get();
                        C1696230u8I c1696230u8ILIZIZ2 = C1298800jnH.LIZIZ(feedParamLIZ.getSeriesId(), "series_play_page");
                        if (z) {
                            routerPreloadType = RouterPreloadType.REQUEST_DONE_WHEN_OPERATE;
                        } else {
                            routerPreloadType = RouterPreloadType.REQUEST_WAITING_WHEN_OPERATE;
                        }
                        int value = routerPreloadType.getValue();
                        c1696230u8ILIZIZ2.getClass();
                        if (!Intrinsics.areEqual(c1696230u8ILIZIZ2, c1696230u8I) && c1696230u8ILIZIZ2.LJIILL() && c1696230u8ILIZIZ2.LJII == -1) {
                            c1696230u8ILIZIZ2.LJII = value;
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("task done = ");
                        sb3.append(c1696920u9P.LJFF.get());
                        C1289000jXT.LIZ(StringBuilderCache.release(sb3));
                        c1696920u9P.LIZ(new InterfaceC2276441Dwl<C1696790u9C>() { // from class: X.0u8O
                            @Override // X.InterfaceC2276441Dwl
                            public final boolean LIZIZ(AbstractC2276421Dwj<C1696790u9C> preloadTask, C1696790u9C c1696790u9C) {
                                final C1696790u9C c1696790u9C2 = c1696790u9C;
                                Intrinsics.checkNotNullParameter(preloadTask, "preloadTask");
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("task finish result = ");
                                sb4.append(c1696790u9C2);
                                C1289000jXT.LIZ(StringBuilderCache.release(sb4));
                                final SeriesDetailOperator seriesDetailOperator = this.LIZ;
                                final FeedParam feedParam = feedParamLIZ;
                                final InterfaceC2264641Ddj interfaceC2264641Ddj = detailFragmentPanel;
                                final PlayletVideoParam playletVideoParam3 = playletVideoParam2;
                                Runnable runnable = new Runnable() { // from class: X.0u8M
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Boolean boolValueOf;
                                        List<Aweme> listOl1;
                                        Aweme aweme;
                                        Aweme aweme2;
                                        boolean zIsEmpty = seriesDetailOperator.a.Ol1().isEmpty();
                                        Boolean value2 = getValue();
                                        Boolean bool = Boolean.TRUE;
                                        boolean zAreEqual = Intrinsics.areEqual(value2, bool);
                                        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                                        Integer numValueOf = null;
                                        aid = null;
                                        String aid = null;
                                        numValueOf = null;
                                        if (iAwemeServiceLJIJI != null) {
                                            C1696790u9C c1696790u9C3 = c1696790u9C2;
                                            if (c1696790u9C3 != null) {
                                                aweme2 = c1696790u9C3.LIZ;
                                            } else {
                                                aweme2 = null;
                                            }
                                            boolValueOf = Boolean.valueOf(iAwemeServiceLJIJI.LJ(aweme2));
                                        } else {
                                            boolValueOf = null;
                                        }
                                        C1696790u9C c1696790u9C4 = c1696790u9C2;
                                        if (c1696790u9C4 != null && c1696790u9C4.LIZJ && zIsEmpty && zAreEqual && !Intrinsics.areEqual(boolValueOf, bool)) {
                                            C1289000jXT.LIZ("use router preload result");
                                            C1696230u8I c1696230u8ILIZIZ3 = C1298800jnH.LIZIZ(feedParam.getSeriesId(), "series_play_page");
                                            long j = c1696790u9C2.LIZLLL;
                                            c1696230u8ILIZIZ3.getClass();
                                            if (!Intrinsics.areEqual(c1696230u8ILIZIZ3, C1298800jnH.LIZIZ) && c1696230u8ILIZIZ3.LJIILL() && c1696230u8ILIZIZ3.LJIIJ == -1) {
                                                c1696230u8ILIZIZ3.LJIIJ = j;
                                            }
                                            Aweme aweme3 = c1696790u9C2.LIZ;
                                            if (aweme3 != null) {
                                                C1697810uAq.LIZJ(aweme3, true, false, 0, Boolean.FALSE);
                                            }
                                            FeedParam feedParam2 = feedParam;
                                            C1696790u9C c1696790u9C5 = c1696790u9C2;
                                            if (c1696790u9C5 != null && (aweme = c1696790u9C5.LIZ) != null) {
                                                aid = aweme.getAid();
                                            }
                                            feedParam2.setAid(aid);
                                            seriesDetailOperator.LIZ(feedParam, c1696790u9C2.LIZ, interfaceC2264641Ddj, playletVideoParam3, true);
                                            return;
                                        }
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append("PlayletPreloadTask ignore result =  ");
                                        sb5.append(c1696790u9C2);
                                        sb5.append("  feedData size = ");
                                        SeriesViewModel seriesViewModel = seriesDetailOperator.a;
                                        if (seriesViewModel != null && (listOl1 = seriesViewModel.Ol1()) != null) {
                                            numValueOf = Integer.valueOf(listOl1.size());
                                        }
                                        sb5.append(numValueOf);
                                        sb5.append("  isRefreshing = ");
                                        sb5.append(zAreEqual);
                                        sb5.append(" isModifiedChargeAweme = ");
                                        sb5.append(boolValueOf);
                                        C1289000jXT.LIZ(StringBuilderCache.release(sb5));
                                    }
                                };
                                if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                                    C1289000jXT.LIZ("task finish in main ");
                                    runnable.run();
                                    return true;
                                }
                                C1289000jXT.LIZ("task finish in worker ");
                                AsyncStackHandler.postAtFrontOfQueue(this.LIZ.c, runnable);
                                return true;
                            }
                        });
                    } else {
                        LIZ(feedParamLIZ, awemeLIZ, detailFragmentPanel, playletVideoParam2, false);
                    }
                } else {
                    LIZ(feedParamLIZ, awemeLIZ, detailFragmentPanel, playletVideoParam2, false);
                }
                C554890Lim.LIZ(fragmentActivity).a.setValue(Boolean.valueOf(BaseDataFlowViewModel.this.r));
            } else {
                C1696230u8I c1696230u8ILIZIZ3 = C1298800jnH.LIZIZ(feedParamLIZ.getSeriesId(), "series_play_page");
                int value2 = PreloadSeriesDataMode.DETAIL_PAGE.getValue();
                C1695900u7l c1695900u7lLIZ2 = C1695890u7k.LIZ(fragmentActivity);
                if (c1695900u7lLIZ2 != null && (playletVideoParam = c1695900u7lLIZ2.a) != null) {
                    playletVideoParam.setPreloadDataMode(value2);
                }
                c1696230u8ILIZIZ3.LJIIIZ(value2);
                c1696230u8ILIZIZ3.LJIIL();
            }
        }
        C1696470u8g c1696470u8g = this.a.D;
        LifecycleOwner lifecycleOwner = detailFragmentPanel.getLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(lifecycleOwner, "getLifecycleOwner(...)");
        c1696470u8g.observe(lifecycleOwner, new C510660Jtd(new ALambdaS486S0200000_13(this, detailFragmentPanel, 117)));
    }

    @Override // X.InterfaceC1351250l9s
    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
        int iIntValue;
        final AbstractC554310Lhq abstractC554310LhqTl1;
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        HashMap<String, Object> mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("feedParam", feedParam), TuplesKt.to("poiType", Integer.valueOf(i2)), TuplesKt.to("isHashTag", Boolean.valueOf(z)));
        if (this.a.Vl1()) {
            abstractC554310LhqTl1 = this.a;
        } else {
            SeriesViewModel seriesViewModel = this.a;
            String strPl1 = seriesViewModel.Pl1();
            Integer value = this.a.G.getValue();
            if (value != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = 1008611;
            }
            abstractC554310LhqTl1 = seriesViewModel.Tl1(iIntValue, strPl1);
        }
        if (i != 1) {
            if (i != 2) {
                if (i == 4) {
                    if (abstractC554310LhqTl1.Yk1()) {
                        abstractC554310LhqTl1.rl1(mapHashMapOf);
                        return;
                    } else {
                        this.c.post(new Runnable() { // from class: X.0u8Q
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                InterfaceC2264641Ddj interfaceC2264641Ddj = this.a.d;
                                if (interfaceC2264641Ddj != null) {
                                    interfaceC2264641Ddj.onLoadMoreResult(abstractC554310LhqTl1.nl1(), Intrinsics.areEqual(BaseDataFlowViewModel.this.e.getValue(), Boolean.TRUE));
                                }
                            }
                        });
                        return;
                    }
                }
                return;
            }
            if (abstractC554310LhqTl1.Zk1()) {
                abstractC554310LhqTl1.sl1(mapHashMapOf);
                return;
            } else {
                this.c.post(new Runnable() { // from class: X.0u8S
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC2264641Ddj interfaceC2264641Ddj = this.a.d;
                        if (interfaceC2264641Ddj != null) {
                            interfaceC2264641Ddj.onLoadLatestResult(abstractC554310LhqTl1.nl1(), Intrinsics.areEqual(BaseDataFlowViewModel.this.f.getValue(), Boolean.TRUE));
                        }
                    }
                });
                return;
            }
        }
        abstractC554310LhqTl1.qU(mapHashMapOf);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.feed.param.FeedParam r8, com.ss.android.ugc.aweme.feed.model.Aweme r9, X.InterfaceC2264641Ddj r10, com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.pocket.SeriesDetailOperator.LIZ(com.ss.android.ugc.aweme.feed.param.FeedParam, com.ss.android.ugc.aweme.feed.model.Aweme, X.1Ddj, com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam, boolean):void");
    }
}
