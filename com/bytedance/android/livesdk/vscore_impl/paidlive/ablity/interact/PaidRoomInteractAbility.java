package com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact;

import X.C07NN;
import X.C07NZ;
import X.C07O1;
import X.C07OB;
import X.C07W3;
import X.C07W6;
import X.C1139804Rd;
import X.C1634230sWI;
import X.C1695840u7f;
import X.C1704906fE;
import X.C1894507Nk;
import X.C1894607Nl;
import X.C1895107Nq;
import X.C1895507Nu;
import X.C1915807Vp;
import X.C929640aBr;
import X.InterfaceC1162204Zt;
import X.InterfaceC1485280oe3;
import X.InterfaceC1910507To;
import X.InterfaceC1910607Tp;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import android.net.Uri;
import android.util.LruCache;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.ToolbarClearScreenEvent;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.VSSettingKeys;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.utils.LiveRoomEventParamUtils;
import com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry;
import com.bytedance.android.livesdk.vscore_api.paidlive.ability.common.PaidPreloadDataType;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidSceneScope;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData;
import com.bytedance.android.livesdkapi.paidlive.IPaidLiveTraceMonitor;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes34.dex */
public class PaidRoomInteractAbility implements InterfaceC1910607Tp {
    public final IPaidSceneScope a;
    public final String b;
    public final LruCache<Integer, Long> c;
    public final Lazy d;

    @Override // X.InterfaceC1910607Tp
    public void aP0() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public String LIZJ() {
        return this.b;
    }

    public final DataCenter getDataCenter() {
        return this.a.getPaidScopeDataProvider().getDataCenter();
    }

    public final Room LIZLLL() {
        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
        C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
        if (roomContext != null && (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext)) != null) {
            return interfaceC1162204ZtLIZIZ.getValue();
        }
        return null;
    }

    public final boolean LJII() {
        return this.a.getSceneContext().il1().getValue().LIZIZ().isTempWatchEnd();
    }

    public boolean LJIIIIZZ() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtAE0;
        C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
        if (roomContext != null && (interfaceC1162204ZtAE0 = roomContext.AE0()) != null) {
            return interfaceC1162204ZtAE0.getValue().booleanValue();
        }
        return false;
    }

    @Override // X.C07VH
    public final void onStart() {
        IBaseBrowserService iBaseBrowserService;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStart : ");
        sb.append(LIZJ());
        LJIIIZ(StringBuilderCache.release(sb));
        if (C1894507Nk.LIZ.getValue().booleanValue() && (iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class)) != null) {
            ((InterfaceC918970Zue) iBaseBrowserService.registerJsEventSubscriber("ent_bill_pay_status_change").observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this.a.getPaidScopeDataProvider().LIZ()))).LIZ(new AConsumerS91S0100000_3(this, 599));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x016e  */
    @Override // X.InterfaceC1910607Tp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.Map<java.lang.String, java.lang.String> r21() {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility.r21():java.util.Map");
    }

    public void LJIIJJI(String str) {
        ToastUtil.centerToast(R.string.__res_0x7f11a982);
    }

    public void LJIILIIL(String str) {
        ToastUtil.centerToast(R.string.__res_0x7f11a98a);
    }

    public void LJIIIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        String strLIZJ = LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append(msg);
        ALogger.i(strLIZJ, StringBuilderCache.release(sb));
    }

    public final void LJIILJJIL(boolean z) {
        C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
        if (roomContext != null) {
            roomContext.AE0().setValue(Boolean.valueOf(z));
        }
    }

    public PaidRoomInteractAbility(IPaidSceneScope attachScene) {
        Intrinsics.checkNotNullParameter(attachScene, "attachScene");
        this.a = attachScene;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidRoomInteractAbility[");
        sb.append(hashCode());
        sb.append("][");
        sb.append(attachScene.getSceneEnum());
        sb.append("][");
        sb.append(attachScene.getPaidSceneViewEntry());
        sb.append(']');
        this.b = StringBuilderCache.release(sb);
        this.c = new LruCache<>(5);
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(381));
    }

    public String LJFF(Map<String, String> extra) {
        PaidLiveData paidLiveData;
        IMainPaidLiveData iMainPaidLiveData;
        TicketData ticketSession;
        PaidLiveData paidLiveData2;
        IMainPaidLiveData iMainPaidLiveData2;
        TicketData ticketSession2;
        Intrinsics.checkNotNullParameter(extra, "extra");
        extra.get("ticket_entrance");
        C07W3 value = this.a.getSceneContext().jl1().getValue();
        boolean z = false;
        if (value != null && value.LIZ()) {
            z = true;
        }
        if (!z) {
            Room roomLIZLLL = LIZLLL();
            if (roomLIZLLL == null || (paidLiveData2 = roomLIZLLL.paidLiveData) == null || (iMainPaidLiveData2 = (IMainPaidLiveData) paidLiveData2.castToOrNull(IMainPaidLiveData.class)) == null || (ticketSession2 = iMainPaidLiveData2.getTicketSession()) == null) {
                return null;
            }
            return ticketSession2.prepayCashierJumpUrl;
        }
        Room roomLIZLLL2 = LIZLLL();
        if (roomLIZLLL2 == null || (paidLiveData = roomLIZLLL2.paidLiveData) == null || (iMainPaidLiveData = (IMainPaidLiveData) paidLiveData.castToOrNull(IMainPaidLiveData.class)) == null || (ticketSession = iMainPaidLiveData.getTicketSession()) == null) {
            return null;
        }
        return ticketSession.ticketPanelJumpUrlV2;
    }

    @Override // X.InterfaceC1910607Tp
    public Boolean hg(PaidInteractEntry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        if (!C1704906fE.LJI().LJFF(getDataCenter()) || !VSSettingKeys.LIVE_VS_INTERACT_MAIN_CAMERA_CHECK_ENABLE.getValue().booleanValue()) {
            switch (C1895107Nq.LIZ[entry.ordinal()]) {
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1910607Tp
    public void rk0(final Map<String, String> extra, final String ticketEntrance, final boolean z, Episode episode) {
        C07OB roomContext;
        InterfaceC1162204Zt<Integer> cleanMode;
        DataCenter dataCenter;
        InterfaceC1162204Zt<? extends Boolean> interfaceC1162204ZtLJJJJZI;
        Observable<? extends Boolean> observableOnValueChanged;
        Observable<? extends Boolean> observableTake;
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(ticketEntrance, "ticketEntrance");
        if (C1894507Nk.LIZ.getValue().booleanValue() && Intrinsics.areEqual(ticketEntrance, "auto_open") && C1894607Nl.LIZ.getValue().booleanValue() && LJIIIIZZ()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openPanel start, from ticketEntrance:");
        sb.append(ticketEntrance);
        sb.append(", needTeaLogIn:");
        sb.append(z);
        LJIIIZ(StringBuilderCache.release(sb));
        T tLJII = 0;
        tLJII = 0;
        tLJII = 0;
        tLJII = 0;
        tLJII = 0;
        if (!PadConfigUtils.LIZJ() && (dataCenter = getDataCenter()) != null && !DataCenterExtensionsKt.isPortrait(dataCenter, true)) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            C07OB roomContext2 = this.a.getPaidScopeDataProvider().getRoomContext();
            if (roomContext2 != null && (interfaceC1162204ZtLJJJJZI = roomContext2.LJJJJZI()) != null && (observableOnValueChanged = interfaceC1162204ZtLJJJJZI.onValueChanged()) != null) {
                final AFLambdaS355S0000000_3 aFLambdaS355S0000000_3 = AFLambdaS355S0000000_3.get$arr$(544);
                Observable<? extends Boolean> observableFilter = observableOnValueChanged.filter(new Predicate(aFLambdaS355S0000000_3) { // from class: X.07Ny
                    public final /* synthetic */ Function1 a;

                    {
                        Intrinsics.checkNotNullParameter(aFLambdaS355S0000000_3, "function");
                        this.a = aFLambdaS355S0000000_3;
                    }

                    @Override // io.reactivex.functions.Predicate
                    public final /* synthetic */ boolean test(Object obj) {
                        return ((Boolean) this.a.invoke(obj)).booleanValue();
                    }
                });
                if (observableFilter != null && (observableTake = observableFilter.take(1L)) != null) {
                    tLJII = RxUtilKt.LJII(observableTake, new Function1() { // from class: com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility$openPanel$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            PaidRoomInteractAbility.LJIIJ(this, extra, ticketEntrance, z);
                            Disposable disposable = objectRef.element;
                            if (disposable != null) {
                                disposable.dispose();
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
            objectRef.element = tLJII;
            C1139804Rd c1139804Rd = new C1139804Rd(1, "source_for_live_open_paid_panel");
            c1139804Rd.LJ = 1;
            RxBus.LIZJ().LIZ(c1139804Rd);
            LJIIIZ("jumpToTicketPanel force switch to Portrait");
            return;
        }
        DataCenter dataCenter2 = getDataCenter();
        if (dataCenter2 != null && DataCenterExtensionsKt.isPortrait(dataCenter2, true) && ((roomContext = this.a.getPaidScopeDataProvider().getRoomContext()) == null || (cleanMode = roomContext.getCleanMode()) == null || cleanMode.getValue().intValue() != 0)) {
            RxBus.LIZJ().LIZ(new ToolbarClearScreenEvent(false, false));
        }
        LJIIJ(this, extra, ticketEntrance, z);
    }

    public static final void LJIIJ(PaidRoomInteractAbility paidRoomInteractAbility, Map<String, String> map, String str, boolean z) {
        int iHashCode;
        long jLongValue;
        Integer numValueOf;
        int iHashCode2;
        int iHashCode3;
        boolean z2;
        InterfaceC1910507To interfaceC1910507ToLJI;
        Map<String, String> mapR21 = paidRoomInteractAbility.r21();
        long jCurrentTimeMillis = System.currentTimeMillis();
        LruCache<Integer, Long> lruCache = paidRoomInteractAbility.c;
        DataCenter dataCenter = paidRoomInteractAbility.getDataCenter();
        if (dataCenter != null) {
            iHashCode = dataCenter.hashCode();
        } else {
            iHashCode = 0;
        }
        Long l = lruCache.get(Integer.valueOf(iHashCode));
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        long j = jCurrentTimeMillis - jLongValue;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check click buy ticket button time in paid utils ");
        DataCenter dataCenter2 = paidRoomInteractAbility.getDataCenter();
        InterfaceC1485280oe3 interfaceC1485280oe3User = null;
        if (dataCenter2 != null) {
            numValueOf = Integer.valueOf(dataCenter2.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", ");
        sb.append(jCurrentTimeMillis);
        sb.append(", ");
        LruCache<Integer, Long> lruCache2 = paidRoomInteractAbility.c;
        DataCenter dataCenter3 = paidRoomInteractAbility.getDataCenter();
        if (dataCenter3 != null) {
            iHashCode2 = dataCenter3.hashCode();
        } else {
            iHashCode2 = 0;
        }
        sb.append(lruCache2.get(Integer.valueOf(iHashCode2)));
        sb.append(", ");
        sb.append(j);
        paidRoomInteractAbility.LJIIIZ(StringBuilderCache.release(sb));
        if (j < C07NZ.LIZ.getValue().longValue()) {
            return;
        }
        LruCache<Integer, Long> lruCache3 = paidRoomInteractAbility.c;
        DataCenter dataCenter4 = paidRoomInteractAbility.getDataCenter();
        if (dataCenter4 != null) {
            iHashCode3 = dataCenter4.hashCode();
        } else {
            iHashCode3 = 0;
        }
        lruCache3.put(Integer.valueOf(iHashCode3), Long.valueOf(jCurrentTimeMillis));
        mapR21.put("click_buyticket_time", String.valueOf(jCurrentTimeMillis));
        mapR21.put("click_interval", String.valueOf(j));
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null) {
            interfaceC1485280oe3User = iUserService.user();
        }
        if (interfaceC1485280oe3User != null && !interfaceC1485280oe3User.isLogin()) {
            ALogger.d(paidRoomInteractAbility.LIZJ(), "user not login, open login page");
            ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().login(paidRoomInteractAbility.a.getPaidScopeDataProvider().getActivityContext(), MiddlewareLoginParams.builder().build()).subscribe(new LiveEmptyObserver());
            return;
        }
        String strLJFF = paidRoomInteractAbility.LJFF(map);
        if (strLJFF == null) {
            ALogger.e(paidRoomInteractAbility.LIZJ(), "null originalSchema, skip real open");
            return;
        }
        Uri uriLJFF = Uri.parse(strLJFF);
        Room roomLIZLLL = paidRoomInteractAbility.LIZLLL();
        if (roomLIZLLL != null) {
            Map<String, String> searchParams = LiveRoomEventParamUtils.getSearchParams(roomLIZLLL.getRoomId());
            Intrinsics.checkNotNullExpressionValue(searchParams, "getSearchParams(...)");
            mapR21.putAll(searchParams);
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry.getValue().length() > 0) {
                mapR21.put(entry.getKey(), entry.getValue());
            }
        }
        String str2 = mapR21.get("action_type");
        if (str2 == null || str2.length() == 0) {
            mapR21.put("action_type", "click");
        }
        if (str.length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            mapR21.put("ticket_entrance", str);
        }
        mapR21.putAll(paidRoomInteractAbility.a.getSceneContext().f1259t);
        mapR21.put("container_id", String.valueOf(paidRoomInteractAbility.hashCode()));
        String queryParameter = uriLJFF.getQueryParameter("url");
        if (queryParameter != null && queryParameter.length() != 0) {
            String strLIZ = C1915807Vp.LIZ(uriLJFF.getQueryParameter("url"), mapR21);
            if (strLIZ != null) {
                uriLJFF = C1915807Vp.LJFF(uriLJFF, strLIZ);
            }
        } else {
            String strLIZ2 = C1915807Vp.LIZ(strLJFF, mapR21);
            if (strLIZ2 != null) {
                uriLJFF = Uri.parse(strLIZ2);
            }
        }
        String string = uriLJFF.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("jump to buy ticket panel ");
        sb2.append(string);
        paidRoomInteractAbility.LJIIIZ(StringBuilderCache.release(sb2));
        if (z && (interfaceC1910507ToLJI = C1915807Vp.LJI(paidRoomInteractAbility.a)) != null) {
            interfaceC1910507ToLJI.ke1(str, map);
        }
        IPaidLiveTraceMonitor.DefaultImpls.trace$default(C929640aBr.LIZIZ, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_AUDIENCE_DO_OPEN_TICKET_PANEL, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ticket_entrance", str)), null, paidRoomInteractAbility.a.getPaidSceneViewEntry().name(), paidRoomInteractAbility.a.getSceneEnum().name(), 4, null);
        if ((!(paidRoomInteractAbility instanceof C1895507Nu)) && ((C1695840u7f) paidRoomInteractAbility.d.getValue()).LIZ()) {
            C07W6 c07w6 = new C07W6(string, paidRoomInteractAbility.a.getSceneEnum(), PaidPreloadDataType.BUY_PANEL, str);
            C07O1 c07o1 = (C07O1) C07NN.LIZIZ(paidRoomInteractAbility.a).Kg(C07O1.class);
            if (c07o1 != null) {
                c07o1.Cd(c07w6);
            }
        } else {
            IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
            if (iBaseLiveActionHandler != null) {
                iBaseLiveActionHandler.handle(paidRoomInteractAbility.a.getPaidScopeDataProvider().getActivityContext(), string);
            }
        }
        paidRoomInteractAbility.LJIILJJIL(true);
    }

    public Boolean LIZ(String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        if (!this.a.getSceneContext().il1().getValue().LIZIZ().isActive()) {
            return null;
        }
        if (!this.a.getSceneContext().il1().getValue().LIZIZ().hasBuyTicket()) {
            if (LJII() && !z2) {
                if (z5) {
                    rk0(MapsKt__MapsKt.emptyMap(), "paidlive_tryend_interact_block", true, null);
                }
                if (z4) {
                    LJIIJJI(str);
                }
                return Boolean.FALSE;
            }
            if (!z) {
                if (z5) {
                    rk0(MapsKt__MapsKt.emptyMap(), "paidlive_try_interact_block", true, null);
                }
                if (z4) {
                    LJIIJJI(str);
                }
                return Boolean.FALSE;
            }
        } else if (!this.a.getSceneContext().il1().getValue().LIZIZ().hasFullRight() && !z3) {
            if (z5) {
                rk0(MapsKt__MapsKt.emptyMap(), "paidlive_tryend_interact_block", true, null);
            }
            if (z4) {
                LJIILIIL(str);
            }
            return Boolean.FALSE;
        }
        return null;
    }
}
