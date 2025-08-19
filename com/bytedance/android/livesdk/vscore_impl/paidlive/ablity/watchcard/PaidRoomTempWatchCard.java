package com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.watchcard;

import X.C04YG;
import X.C07NN;
import X.C07OB;
import X.C07U5;
import X.C07V8;
import X.C1695840u7f;
import X.C1704906fE;
import X.C18470075d;
import X.C18485075s;
import X.C1915807Vp;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C929640aBr;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1893807Nd;
import Y.AConsumerS91S0100000_3;
import android.net.Uri;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.utils.LiveRoomEventParamUtils;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidSceneScope;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData;
import com.bytedance.android.livesdkapi.paidlive.IPaidLiveTraceMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes34.dex */
public class PaidRoomTempWatchCard implements C07V8 {
    public final IPaidSceneScope a;
    public Disposable b;
    public final String c;
    public String d;
    public final String e;
    public final String f;
    public boolean g;
    public CompositeDisposable h;
    public final Lazy i;

    public String LIZ() {
        return this.c;
    }

    public final InterfaceC1893807Nd LIZIZ() {
        return (InterfaceC1893807Nd) C07NN.LIZIZ(this.a).Kg(InterfaceC1893807Nd.class);
    }

    @Override // X.C07VH
    public final void onStop() {
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b = null;
    }

    @Override // X.C07V8
    public final void reset() {
        this.g = false;
        CompositeDisposable compositeDisposable = this.h;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
    }

    @Override // X.C07VH
    public final void onStart() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStart: ");
        sb.append(LIZ());
        LIZLLL(StringBuilderCache.release(sb));
    }

    @Override // X.C07V8
    public final String vq0() {
        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
        Room value;
        PaidLiveData paidLiveData;
        IMainPaidLiveData iMainPaidLiveData;
        TicketData ticketSession;
        String str;
        IPaidLiveTraceMonitor.DefaultImpls.trace$default(C929640aBr.LIZIZ, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_AUDIENCE_TRY_WATCH_CARD_SHOW, null, null, this.a.getPaidSceneViewEntry().name(), this.a.getSceneEnum().name(), 6, null);
        if (this.d.length() > 0) {
            str = this.d;
        } else {
            C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
            if (roomContext != null && (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext)) != null && (value = interfaceC1162204ZtLIZIZ.getValue()) != null && (paidLiveData = value.paidLiveData) != null && (iMainPaidLiveData = (IMainPaidLiveData) paidLiveData.castToOrNull(IMainPaidLiveData.class)) != null && (ticketSession = iMainPaidLiveData.getTicketSession()) != null) {
                str = ticketSession.paidConversionJumpUrl;
            }
            LIZLLL("paid conversion card url is empty");
            return "";
        }
        if (str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load paid conversion card paidRoomConversionJumpUrl = ");
            sb.append(str);
            LIZLLL(StringBuilderCache.release(sb));
            Map<String, String> mapLIZJ = LIZJ();
            Uri uriLJFF = Uri.parse(str);
            String queryParameter = uriLJFF.getQueryParameter("url");
            if (queryParameter != null && queryParameter.length() != 0) {
                String strLIZ = C1915807Vp.LIZ(uriLJFF.getQueryParameter("url"), mapLIZJ);
                if (strLIZ != null) {
                    uriLJFF = C1915807Vp.LJFF(uriLJFF, strLIZ);
                }
            } else {
                String strLIZ2 = C1915807Vp.LIZ(str, mapLIZJ);
                if (strLIZ2 != null) {
                    uriLJFF = Uri.parse(strLIZ2);
                }
            }
            String string = uriLJFF.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        LIZLLL("paid conversion card url is empty");
        return "";
    }

    public Map<String, String> LIZJ() {
        Object obj;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDm0;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDm02;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJI;
        Object obj2;
        InterfaceC1162204Zt<Room> room;
        Room value;
        String ticketCategoryLogStr;
        Long lMo328getMaxViewDuration;
        HashMap map = new HashMap();
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        String str = filter.getMap().get("enter_method");
        String str2 = "";
        if (str == null) {
            str = "";
        }
        map.put("enter_method", str);
        String str3 = filter.getMap().get("action_type");
        if (str3 == null) {
            str3 = "";
        }
        map.put("action_type", str3);
        String str4 = filter.getMap().get("live_reason");
        if (str4 == null) {
            str4 = "";
        }
        map.put("live_reason", str4);
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, this.a.getPaidScopeDataProvider().getDataCenter(), 0L, 2);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            map.put("room_id", String.valueOf(value.getRoomId()));
            map.put("anchor_id", value.getOwnerUserIdString());
            TicketData ticketInfo = value.getTicketInfo();
            if (ticketInfo == null || (ticketCategoryLogStr = ticketInfo.getTicketCategoryLogStr()) == null) {
                ticketCategoryLogStr = "";
            }
            map.put("ticket_type", ticketCategoryLogStr);
            PaidLiveData paidLiveData = value.paidLiveData;
            if (paidLiveData != null) {
                lMo328getMaxViewDuration = paidLiveData.mo328getMaxViewDuration();
            } else {
                lMo328getMaxViewDuration = null;
            }
            map.put("try_duration", String.valueOf(lMo328getMaxViewDuration));
            map.put("from_content_id", String.valueOf(value.getRoomId()));
            map.put("from_author_id", value.getOwnerUserIdString());
            map.putAll(LiveRoomEventParamUtils.getSearchParams(value.getRoomId()));
        }
        map.put("from_content_type", "live");
        String str5 = "0";
        if (this.a.getSceneContext().al1().getValue().isTempWatching()) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_finished", obj);
        if (C1704906fE.LJI().LJIILLIIL(this.a.getPaidScopeDataProvider().getDataCenter()) != null) {
            VSCameraInfo vSCameraInfoLJIILLIIL = C1704906fE.LJI().LJIILLIIL(this.a.getPaidScopeDataProvider().getDataCenter());
            if (vSCameraInfoLJIILLIIL == null || C18470075d.LIZ(vSCameraInfoLJIILLIIL) != 2) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            map.put("vs_is_portraid_content", obj2);
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (interfaceC1162204ZtLJI = roomContextLIZLLL2.LJI()) != null && interfaceC1162204ZtLJI.getValue().booleanValue()) {
            str5 = ProfileManager.VERSION;
        }
        map.put("if_clear_mode", str5);
        C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
        if (roomContext != null && (interfaceC1162204ZtDm0 = roomContext.Dm0()) != null && interfaceC1162204ZtDm0.getValue().booleanValue()) {
            map.put("auto_open_panel", ProfileManager.VERSION);
            C07OB roomContext2 = this.a.getPaidScopeDataProvider().getRoomContext();
            if (roomContext2 != null && (interfaceC1162204ZtDm02 = roomContext2.Dm0()) != null) {
                interfaceC1162204ZtDm02.setValue(Boolean.FALSE);
            }
        }
        String isOtherChannel = LiveRoomEventParamUtils.getIsOtherChannel();
        if (isOtherChannel != null) {
            str2 = isOtherChannel;
        }
        map.put("is_other_channel", str2);
        C1704906fE.LJI().LJJ(this.a.getPaidScopeDataProvider().getDataCenter(), map);
        map.putAll(this.a.getSceneContext().f1259t);
        map.put("ticket_entrance", "paidlive_live_tryend_card");
        map.put("enable_opt_live_bill_fmp", String.valueOf(((C1695840u7f) this.i.getValue()).LIZ()));
        return map;
    }

    public final void LIZLLL(String str) {
        String strLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append(str);
        ALogger.d(strLIZ, StringBuilderCache.release(sb));
    }

    @Override // X.C07V8
    public final void mf(long j) {
        InterfaceC1893807Nd interfaceC1893807NdLIZIZ;
        if (this.g && (interfaceC1893807NdLIZIZ = LIZIZ()) != null) {
            interfaceC1893807NdLIZIZ.b5(this.a.getSceneEnum(), j);
        }
    }

    public PaidRoomTempWatchCard(IPaidSceneScope attachScene) {
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<? extends Boolean> interfaceC1162204ZtLJJJJZI;
        Observable<? extends Boolean> observableOnValueChanged;
        Intrinsics.checkNotNullParameter(attachScene, "attachScene");
        this.a = attachScene;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidRoomTempWatchCard[");
        sb.append(hashCode());
        sb.append("][");
        sb.append(attachScene.getSceneEnum());
        sb.append("][");
        sb.append(attachScene.getPaidSceneViewEntry());
        sb.append(']');
        this.c = StringBuilderCache.release(sb);
        this.d = "";
        this.e = "ticket_grab_done";
        this.f = "ticket_open_panel_portrait";
        this.h = new CompositeDisposable();
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(383));
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        C07OB roomContext = attachScene.getPaidScopeDataProvider().getRoomContext();
        if (roomContext != null && (interfaceC1162204ZtLJJJJZI = roomContext.LJJJJZI()) != null && (observableOnValueChanged = interfaceC1162204ZtLJJJJZI.onValueChanged()) != null) {
            disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 928), 608));
        } else {
            disposableSubscribe = null;
        }
        this.b = disposableSubscribe;
    }

    @Override // X.C07V8
    public final void FJ0(boolean z) {
        InterfaceC1893807Nd interfaceC1893807NdLIZIZ;
        Observable<C18485075s> observableObserveOn;
        Disposable disposableSubscribe;
        InterfaceC1893807Nd interfaceC1893807NdLIZIZ2;
        long jLongValue;
        C07U5 sceneContext = this.a.getSceneContext();
        C951570alE c951570alE = sceneContext.o;
        KProperty<?>[] kPropertyArr = C07U5.y;
        if (!((Boolean) ((InterfaceC1162304Zu) c951570alE.LIZ(sceneContext, kPropertyArr[13])).getValue()).booleanValue()) {
            if (z) {
                Triple<Long, Long, Long> value = this.a.getSceneContext().hl1().getValue();
                if (value != null) {
                    jLongValue = value.getThird().longValue();
                } else {
                    jLongValue = 0;
                }
                if (!this.a.getSceneContext().al1().getValue().isTempWatching() || jLongValue <= 2) {
                    return;
                }
            }
        } else if (!z) {
            return;
        }
        C07U5 sceneContext2 = this.a.getSceneContext();
        if (((Boolean) ((InterfaceC1162304Zu) sceneContext2.o.LIZ(sceneContext2, kPropertyArr[13])).getValue()).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("forceVisible true , param visible:");
            sb.append(z);
            LIZLLL(StringBuilderCache.release(sb));
            z = true;
        }
        InterfaceC1893807Nd interfaceC1893807NdLIZIZ3 = LIZIZ();
        if (interfaceC1893807NdLIZIZ3 != null && z == interfaceC1893807NdLIZIZ3.ug(this.a.getSceneEnum()) && this.g) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateCardVisiblity same visiblity:");
            sb2.append(z);
            sb2.append(", skip");
            LIZLLL(StringBuilderCache.release(sb2));
            return;
        }
        if (z && ((!this.g || ((interfaceC1893807NdLIZIZ2 = LIZIZ()) != null && !interfaceC1893807NdLIZIZ2.ug(this.a.getSceneEnum()))) && (interfaceC1893807NdLIZIZ = LIZIZ()) != null)) {
            interfaceC1893807NdLIZIZ.M8(this.a.getSceneEnum(), this);
            this.h = new CompositeDisposable();
            DisposableKt.bind(((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).registerJsEventSubscriber(this.e).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3(this, 609)), this.h);
            DisposableKt.bind(((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).registerJsEventSubscriber(this.f).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3(this, 610)), this.h);
            Observable<C18485075s> observableRegisterJsEventSubscriber = ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).registerJsEventSubscriber("ticket_open_live_bill_panel");
            if (observableRegisterJsEventSubscriber != null && (observableObserveOn = observableRegisterJsEventSubscriber.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS91S0100000_3(this, 611))) != null) {
                DisposableKt.bind(disposableSubscribe, this.h);
            }
            this.g = true;
        }
        InterfaceC1893807Nd interfaceC1893807NdLIZIZ4 = LIZIZ();
        if (interfaceC1893807NdLIZIZ4 != null) {
            interfaceC1893807NdLIZIZ4.d3(this.a.getSceneEnum(), z);
        }
    }
}
