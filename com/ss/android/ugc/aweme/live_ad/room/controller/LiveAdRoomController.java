package com.ss.android.ugc.aweme.live_ad.room.controller;

import X.AbstractC945640abf;
import X.C06KZ;
import X.C11PI;
import X.C12IT;
import X.C1484910odS;
import X.C1513580pNh;
import X.C19FO;
import X.C19FU;
import X.C19GG;
import X.C19GK;
import X.C19GO;
import X.C19GS;
import X.C19GY;
import X.C19H0;
import X.C19H1;
import X.C19H3;
import X.C19H5;
import X.C21550819Fn;
import X.C21554619Gz;
import X.C936340aMf;
import X.C951570alE;
import X.InterfaceC1162304Zu;
import X.InterfaceC1702506eq;
import X.InterfaceC19703311wC;
import X.InterfaceC21554519Gy;
import X.InterfaceC2344361Gj1;
import Y.AObjectS286S0000000_44;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.ad.preload.session.AdPreloadSession;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveAdService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.commercialize.depend.LiveAdDependImpl;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live_ad.experiment.CardObserveDataOptAB;
import com.ss.android.ugc.aweme.live_ad.lottery.model.result.LotteryResultResp;
import com.ss.android.ugc.aweme.live_ad.model.LiveAdItem;
import com.ss.android.ugc.aweme.live_ad.room.LiveAdControllerProvider;
import com.ss.android.ugc.aweme.live_ad.room.bottom_right.BottomRightWidgetState;
import com.ss.android.ugc.aweme.live_ad.room.context.LiveAdContextContainer;
import com.ss.android.ugc.aweme.live_ad.room.message.model.CommerceMessage;
import com.ss.android.ugc.aweme.live_ad.room.widget.CommerceLotteryIconModel;
import com.ss.android.ugc.aweme.live_ad.store.LiveAdDataViewModel;
import com.ss.ugc.live.sdk.message.data.IMessage;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.ALambdaS4S1020000_44;
import kotlin.jvm.internal.ALambdaS517S0200000_44;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class LiveAdRoomController extends C12IT implements C06KZ {
    public final String g;
    public final String h;
    public final String i;
    public final LinkedList<ILiveRoomController> j;
    public final LinkedList<InterfaceC21554519Gy> k;
    public C19H1 l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11075m;
    public boolean n;
    public boolean o;
    public boolean p;
    public LiveAdDataViewModel q;
    public final List<C19H3> r;
    public final C21554619Gz s;

    /* renamed from: t, reason: collision with root package name */
    public final C19GO f11076t;
    public final C19GK u;

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final String businessType() {
        return "LiveAdRoomController";
    }

    @Override // X.AbstractC19830212bZ, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onEnterRoomPrepared() {
        ILiveMergeRoomController.DefaultImpls.onEnterRoomPrepared(this);
        LJIILL(AFLambdaS403S0000000_44.get$arr$(171));
    }

    public final void LJIILIIL() {
        Iterator<C19H3> it = this.r.iterator();
        while (it.hasNext()) {
            it.next().onLiveEnd();
        }
        ((ArrayList) this.r).clear();
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onActivityCreated() {
        ILiveMergeRoomController.DefaultImpls.onActivityCreated(this);
        this.o = true;
        LJIILL(AFLambdaS403S0000000_44.get$arr$(168));
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onWidgetLoadFinished() {
        ILiveMergeRoomController.DefaultImpls.onWidgetLoadFinished(this);
        if (this.n && this.o && this.p) {
            LJIILL(AFLambdaS403S0000000_44.get$arr$(175));
        }
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onStart() throws JSONException {
        ILiveMergeRoomController.DefaultImpls.onStart(this);
        C19H0 value = this.s.K2().bl1().getValue();
        value.getClass();
        try {
            value.a.handleLifecycleEvent(Lifecycle.Event.ON_START);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv9.r.con2.con32", "ost", "java/lang/Exception", ProfileManager.VERSION);
            C1513580pNh.LIZ(e);
        }
        LJIILL(AFLambdaS403S0000000_44.get$arr$(173));
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onStop() throws JSONException {
        ILiveMergeRoomController.DefaultImpls.onStop(this);
        C19H0 value = this.s.K2().bl1().getValue();
        value.getClass();
        try {
            value.a.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv9.r.con2.con32", "osto", "java/lang/Exception", ProfileManager.VERSION);
            C1513580pNh.LIZ(e);
        }
        LJIILL(AFLambdaS403S0000000_44.get$arr$(174));
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onDestroy() throws JSONException {
        ILiveMergeRoomController.DefaultImpls.onDestroy(this);
        InterfaceC19703311wC interfaceC19703311wC = this.e;
        if (interfaceC19703311wC != null) {
            interfaceC19703311wC.LIZIZ(this);
        }
        LiveAdDataViewModel liveAdDataViewModel = this.q;
        if (liveAdDataViewModel != null) {
            ((ArrayList) liveAdDataViewModel.d).clear();
        }
        C19H0 value = this.s.K2().bl1().getValue();
        value.getClass();
        try {
            value.a.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv9.r.con2.con32", "odes", "java/lang/Exception", ProfileManager.VERSION);
            C1513580pNh.LIZ(e);
        }
        this.n = false;
        this.o = false;
        LJIILL(AFLambdaS403S0000000_44.get$arr$(170));
        LiveAdControllerProvider.INSTANCE.removeController(this.h);
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onCreate() throws JSONException {
        C19H1 c19h1;
        ILiveMergeRoomController.DefaultImpls.onCreate(this);
        C19H1 c19h12 = this.l;
        if (c19h12 == null || c19h12.isCleared()) {
            this.l = new C19H1();
        }
        if (!this.p && (c19h1 = this.l) != null) {
            ((LiveAdContextContainer) this.f11075m.getValue()).LIZ(c19h1);
            this.p = true;
        }
        if (!C19H5.LIZ) {
            final Map<String, BaseStatefulMethod<?, ?>> mapLIZIZ = LiveAdDependImpl.LIZLLL().LIZIZ();
            LiveOuterService.LLLLLLIL().getLive().addExternalJsBridgeFactory("webcast", new AbstractC945640abf() { // from class: X.0abb
                @Override // X.AbstractC945640abf
                public final Map<String, BaseStatefulMethod.Provider> LIZ() {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (final Map.Entry<String, BaseStatefulMethod<?, ?>> entry : mapLIZIZ.entrySet()) {
                        linkedHashMap.put(entry.getKey(), new BaseStatefulMethod.Provider() { // from class: X.0O0i
                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                            public final BaseStatefulMethod provideMethod() {
                                return entry.getValue();
                            }
                        });
                    }
                    linkedHashMap.put("getMaterialPath", new BaseStatefulMethod.Provider() { // from class: X.0abc
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            return new C21552019Fz();
                        }
                    });
                    linkedHashMap.put("sendCloseLynxMsg", new BaseStatefulMethod.Provider() { // from class: X.0abd
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            return new C21551519Fu();
                        }
                    });
                    return linkedHashMap;
                }

                @Override // X.AbstractC945640abf
                public final Map<String, BaseStatelessMethod<?, ?>> LIZIZ() {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("commercialLotteryResultInfo", new BaseStatelessMethod<JSONObject, LotteryResultResp>() { // from class: X.0abe
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                        public final LotteryResultResp invoke(JSONObject params, CallContext context) {
                            Intrinsics.checkNotNullParameter(params, "params");
                            Intrinsics.checkNotNullParameter(context, "context");
                            LotteryResultResp lotteryResultResp = C945650abg.LIZIZ;
                            if (lotteryResultResp == null) {
                                return null;
                            }
                            return lotteryResultResp;
                        }
                    });
                    linkedHashMap.put("getCommerceLotteryEventParams", new BaseStatelessMethod<JSONObject, JSONObject>() { // from class: X.08Ce
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                        public final JSONObject invoke(JSONObject params, CallContext context) throws JSONException {
                            Map mapEmptyMap;
                            Intrinsics.checkNotNullParameter(params, "params");
                            Intrinsics.checkNotNullParameter(context, "context");
                            JSONObject jSONObject = new JSONObject();
                            Map mapLIZIZ2 = C21551419Ft.LIZIZ();
                            if (mapLIZIZ2 == null || (mapEmptyMap = MapsKt__MapsKt.toMap(mapLIZIZ2)) == null) {
                                mapEmptyMap = MapsKt__MapsKt.emptyMap();
                            }
                            for (Map.Entry entry : mapEmptyMap.entrySet()) {
                                jSONObject.put((String) entry.getKey(), entry.getValue());
                            }
                            return jSONObject;
                        }
                    });
                    linkedHashMap.put("getLiveRoomInfo", new BaseStatelessMethod<JSONObject, JSONObject>() { // from class: X.0aCt
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                        public final JSONObject invoke(JSONObject params, CallContext context) {
                            FragmentActivity fragmentActivity;
                            ILiveService liveService;
                            ILiveAdService iLiveAdService;
                            Intrinsics.checkNotNullParameter(params, "params");
                            Intrinsics.checkNotNullParameter(context, "context");
                            Context context2 = context.getContext();
                            if (!(context2 instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context2) == null || (liveService = TTLiveService.getLiveService()) == null || (iLiveAdService = (ILiveAdService) liveService.liveAdService(ILiveAdService.class)) == null) {
                                return null;
                            }
                            return iLiveAdService.getCurrentRoomInfo(fragmentActivity);
                        }
                    });
                    linkedHashMap.put("openAdLiveLandingPage", new BaseStatelessMethod<JSONObject, JSONObject>() { // from class: X.0aba
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                        public final JSONObject invoke(JSONObject jSONObject, CallContext context) {
                            JSONObject params = jSONObject;
                            Intrinsics.checkNotNullParameter(params, "params");
                            Intrinsics.checkNotNullParameter(context, "context");
                            JSONObject jSONObject2 = new JSONObject();
                            LiveAdDependImpl.LIZLLL().LIZ(params, jSONObject2);
                            return jSONObject2;
                        }
                    });
                    return linkedHashMap;
                }
            });
            C19H5.LIZ = true;
        }
        C19H0 value = this.s.K2().bl1().getValue();
        value.getClass();
        try {
            value.a.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv9.r.con2.con32", "oc", "java/lang/Exception", ProfileManager.VERSION);
            C1513580pNh.LIZ(e);
        }
        if (C11PI.LIZ == 0) {
            C11PI.LIZ = System.currentTimeMillis();
        }
        LJIILL(AFLambdaS403S0000000_44.get$arr$(169));
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onExitRoom() throws JSONException {
        String actionExtra;
        long creativeId;
        String logExtra;
        long groupId;
        C1484910odS clickTrackUrlList;
        Disposable second;
        Pair<C19H1, ? extends Disposable> pair;
        ILiveMergeRoomController.DefaultImpls.onExitRoom(this);
        InterfaceC19703311wC interfaceC19703311wC = this.e;
        if (interfaceC19703311wC != null) {
            interfaceC19703311wC.LIZIZ(this);
        }
        LiveAdContextContainer liveAdContextContainer = (LiveAdContextContainer) this.f11075m.getValue();
        Pair<C19H1, ? extends Disposable> pair2 = liveAdContextContainer.LIZ;
        if (pair2 != null && (second = pair2.getSecond()) != null && (pair = liveAdContextContainer.LIZ) != null && pair.getFirst() != null) {
            second.dispose();
        }
        this.p = false;
        C19FU c19fu = C19FO.LIZ;
        LiveAdItem liveAdItemLIZIZ = c19fu.LIZIZ(Long.parseLong(this.g));
        LiveAdItem liveAdItem = new LiveAdItem();
        if (liveAdItemLIZIZ != null) {
            actionExtra = liveAdItemLIZIZ.getActionExtra();
        } else {
            actionExtra = null;
        }
        liveAdItem.setActionExtra(actionExtra);
        if (liveAdItemLIZIZ != null) {
            creativeId = liveAdItemLIZIZ.getCreativeId();
        } else {
            creativeId = 0;
        }
        liveAdItem.setCreativeId(creativeId);
        if (liveAdItemLIZIZ != null) {
            logExtra = liveAdItemLIZIZ.getLogExtra();
        } else {
            logExtra = null;
        }
        liveAdItem.setLogExtra(logExtra);
        if (liveAdItemLIZIZ != null) {
            groupId = liveAdItemLIZIZ.getGroupId();
        } else {
            groupId = 0;
        }
        liveAdItem.setGroupId(groupId);
        if (liveAdItemLIZIZ != null) {
            clickTrackUrlList = liveAdItemLIZIZ.getClickTrackUrlList();
        } else {
            clickTrackUrlList = null;
        }
        liveAdItem.setClickTrackUrlList(clickTrackUrlList);
        c19fu.LIZJ(Long.parseLong(this.g), liveAdItem);
        LJIILIIL();
        C19H0 value = this.s.K2().bl1().getValue();
        value.getClass();
        try {
            value.a.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv9.r.con2.con32", "odes", "java/lang/Exception", ProfileManager.VERSION);
            C1513580pNh.LIZ(e);
        }
        LiveAdDataViewModel liveAdDataViewModel = this.q;
        if (liveAdDataViewModel != null) {
            ((ArrayList) liveAdDataViewModel.d).clear();
            AdPreloadSession adPreloadSession = C21550819Fn.LIZ;
            if (adPreloadSession != null) {
                adPreloadSession.release();
            }
            C21550819Fn.LIZ = null;
            liveAdDataViewModel.e = LiveAdDataViewModel.UpdateDataFrom.NONE;
            liveAdDataViewModel.a = null;
            liveAdDataViewModel.b = null;
            liveAdDataViewModel.c = null;
        }
        C11PI.LIZ = 0L;
        LJIILL(AFLambdaS403S0000000_44.get$arr$(172));
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LIZIZ(InterfaceC2344361Gj1 handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        super.LIZIZ(handler);
        LJIILL(new ALambdaS928S0100000_44(handler, 153));
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LIZJ(InterfaceC19703311wC messageHandler) {
        Intrinsics.checkNotNullParameter(messageHandler, "messageHandler");
        this.e = messageHandler;
        C936340aMf.LIZ(this.i, "add message listener now");
        messageHandler.LIZ(2001, this);
        LJIILL(new ALambdaS928S0100000_44(messageHandler, 151));
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LIZLLL(IBaseLiveRoomFunctionHandler functionHandler) {
        Intrinsics.checkNotNullParameter(functionHandler, "functionHandler");
        super.LIZLLL(functionHandler);
        LJIILL(new ALambdaS928S0100000_44(functionHandler, 150));
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LJFF(IRoomState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        super.LJFF(state);
        LJIILJJIL(state);
        LJIILL(new ALambdaS928S0100000_44(state, 152));
    }

    public final void LJIILL(Function1<? super ILiveRoomController, Unit> function1) {
        Iterator<ILiveRoomController> it = this.j.iterator();
        while (it.hasNext()) {
            function1.invoke(it.next());
        }
    }

    @Override // X.C06KZ
    public final void onMessage(IMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        C936340aMf.LIZ(this.i, "on receive messages");
        if (message instanceof CommerceMessage) {
            CommerceMessage commerceMessage = (CommerceMessage) message;
            C936340aMf.LIZ(this.i, "on receive CommerceMessage");
            Iterator<InterfaceC21554519Gy> it = this.k.iterator();
            while (it.hasNext()) {
                it.next().LJI(commerceMessage);
            }
        }
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onContextAttached(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onContextAttached(context);
        AdALogHelper.LIZIZ("LiveAdRoomController", String.valueOf(hashCode()));
        AdALogHelper.LIZIZ("LiveAdRoomController", "onContextAttached");
        this.n = true;
        if (C19GG.LIZ == null && (context.getApplicationContext() instanceof Application)) {
            C19GG.LIZ = Integer.valueOf(context.hashCode());
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.19Fe
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(outState, "outState");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity) {
                    Application application;
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    int iHashCode = activity.hashCode();
                    Integer num = C19GG.LIZ;
                    if (num != null && iHashCode == num.intValue() && activity.isFinishing()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("clear controller cache of ");
                        sb.append(activity);
                        C936340aMf.LIZ("Controllers", StringBuilderCache.release(sb));
                        LiveAdControllerProvider.INSTANCE.clearRoomControllerCache();
                        C19FO.LIZ.LIZ.clear();
                        C19FZ.LIZ.LIZ.clear();
                        C19GG.LIZ = null;
                        Context applicationContext2 = activity.getApplicationContext();
                        if ((applicationContext2 instanceof Application) && (application = (Application) applicationContext2) != null) {
                            application.unregisterActivityLifecycleCallbacks(this);
                        }
                    }
                }
            });
        }
        if (this.q == null) {
            FragmentActivity context2 = (FragmentActivity) context;
            Intrinsics.checkNotNullParameter(context2, "context");
            LiveAdDataViewModel liveAdDataViewModel = (LiveAdDataViewModel) ViewModelProviders.of(context2).get(LiveAdDataViewModel.class);
            String key = this.h;
            liveAdDataViewModel.getClass();
            Intrinsics.checkNotNullParameter(key, "key");
            liveAdDataViewModel.f = key;
            this.q = liveAdDataViewModel;
        }
        LJIILL(new ALambdaS928S0100000_44(context, 149));
    }

    public final void LJIILJJIL(IRoomState iRoomState) {
        C19H1 first;
        Intrinsics.checkNotNullParameter(iRoomState, "<set-?>");
        this.a = iRoomState;
        String roomId = iRoomState.getRoomId();
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        C19GG.LIZIZ = roomId;
        LiveAdContextContainer liveAdContextContainer = (LiveAdContextContainer) this.f11075m.getValue();
        liveAdContextContainer.getClass();
        Pair<C19H1, ? extends Disposable> pair = liveAdContextContainer.LIZ;
        if (pair != null && (first = pair.getFirst()) != null) {
            C951570alE c951570alE = first.b;
            KProperty<?>[] kPropertyArr = C19H1.r;
            ((InterfaceC1702506eq) c951570alE.LIZ(first, kPropertyArr[0])).LIZLLL(Boolean.valueOf(iRoomState.isAnchor()));
            ((InterfaceC1702506eq) first.c.LIZ(first, kPropertyArr[1])).LIZLLL(iRoomState.getRoomId());
            ((InterfaceC1162304Zu) first.d.LIZ(first, kPropertyArr[2])).setValue(Boolean.valueOf(iRoomState.isPortrait()));
            ((InterfaceC1702506eq) first.e.LIZ(first, kPropertyArr[3])).LIZLLL(iRoomState.getRoomAnchorId());
            ((InterfaceC1702506eq) first.f.LIZ(first, kPropertyArr[4])).LIZLLL(iRoomState.getRoomAnchorSecId());
            ((InterfaceC1162304Zu) first.g.LIZ(first, kPropertyArr[5])).setValue(Boolean.valueOf(iRoomState.isLogin()));
            ((InterfaceC1162304Zu) first.h.LIZ(first, kPropertyArr[6])).setValue(Integer.valueOf(iRoomState.getStreamType()));
            ((InterfaceC1162304Zu) first.i.LIZ(first, kPropertyArr[7])).setValue(iRoomState.getReportParams());
            ((InterfaceC1162304Zu) first.k.LIZ(first, kPropertyArr[9])).setValue(iRoomState.getEnterRoomParams());
            ((InterfaceC1702506eq) first.j.LIZ(first, kPropertyArr[8])).LIZLLL(Integer.valueOf(iRoomState.getLiveSdkVersion()));
            ((InterfaceC1162304Zu) first.l.LIZ(first, kPropertyArr[10])).setValue(iRoomState.getExtra());
        }
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LJII(Context context, IRoomState iRoomState) {
        super.LJII(context, iRoomState);
        if (iRoomState != null) {
            LJIILJJIL(iRoomState);
        }
        LJIILIIL();
        LJIILL(new ALambdaS517S0200000_44(context, iRoomState, 38));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.19GO, java.lang.Object] */
    public LiveAdRoomController(String roomId, String uniqueKey) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.g = roomId;
        this.h = uniqueKey;
        this.i = "RoomController";
        LinkedList<ILiveRoomController> linkedList = new LinkedList<>();
        this.j = linkedList;
        LinkedList<InterfaceC21554519Gy> linkedList2 = new LinkedList<>();
        this.k = linkedList2;
        this.f11075m = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(715));
        this.r = new ArrayList();
        final C21554619Gz c21554619Gz = new C21554619Gz(this);
        this.s = c21554619Gz;
        ?? r0 = new C19GY(c21554619Gz) { // from class: X.19GO
            @Override // X.InterfaceC21554519Gy
            public final void LJI(InterfaceC1427060n89 message) {
                Intrinsics.checkNotNullParameter(message, "message");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c21554619Gz);
                Intrinsics.checkNotNullParameter(c21554619Gz, "provider");
            }
        };
        linkedList.add(r0);
        linkedList2.add(r0);
        this.f11076t = r0;
        C19GS c19gs = new C19GS(c21554619Gz);
        linkedList.add(c19gs);
        linkedList2.add(c19gs);
        C19GY c19gy = new C19GY(c21554619Gz) { // from class: X.19GX
            public boolean c;
            public C19GZ d;
            public final AObjectS286S0000000_44 e;

            @Override // X.C19GY, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void onDestroy() {
                LJIJJ(true);
            }

            @Override // X.C19GY, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void onExitRoom() {
                LJIJJ(false);
            }

            @Override // X.C19GY, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void onP0WidgetLoadFinished() {
                ILiveRoomController.DefaultImpls.onP0WidgetLoadFinished(this);
                LJIJ();
            }

            public final void LJIJI() {
                MutableLiveData<LiveAdItem> mutableLiveDataZk1;
                LiveAdDataViewModel liveAdDataViewModelLJIIJ = LJIIJ();
                if (liveAdDataViewModelLJIIJ != null && (mutableLiveDataZk1 = liveAdDataViewModelLJIIJ.Zk1()) != null) {
                    mutableLiveDataZk1.observe(LJIILJJIL().bl1().getValue(), this.e);
                }
            }

            @Override // X.C19GY, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void onEnterRoomPrepared() {
                if (((Boolean) CardObserveDataOptAB.LIZ.getValue()).booleanValue()) {
                    LJIJ();
                    LJIJI();
                }
            }

            @Override // X.C19GY, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void onWidgetLoadFinished() {
                if (!((Boolean) CardObserveDataOptAB.LIZ.getValue()).booleanValue()) {
                    LJIJ();
                    LJIJI();
                }
            }

            public final void LJIJ() {
                C19FM liveAdCardWebViewHolder;
                IRoomState iRoomStateLJIIZILJ;
                if (LJIIIIZZ() && !LJIIL()) {
                    if ((LJIILIIL() && (iRoomStateLJIIZILJ = LJIIZILJ()) != null && (iRoomStateLJIIZILJ.getItemType() == 1 || iRoomStateLJIIZILJ.getItemType() == 3 || iRoomStateLJIIZILJ.getItemType() == 2)) || this.c) {
                        return;
                    }
                    C19FI c19fi = C928880aAd.LIZ.LIZ;
                    if (c19fi != null && (liveAdCardWebViewHolder = c19fi.getLiveAdCardWebViewHolder()) != null) {
                        Context contextLJIIIZ = LJIIIZ();
                        if (contextLJIIIZ != null) {
                            this.d = new C19GZ(contextLJIIIZ, this.a.LIZLLL(), this.a.LIZ(), liveAdCardWebViewHolder, this.b);
                        }
                        C19GZ c19gz = this.d;
                        if (c19gz == null) {
                            return;
                        }
                        List<InterfaceC21554019Gt> list = C21552919Gi.LIZ;
                        ((ArrayList) C21552919Gi.LIZ).add(c19gz);
                        c19gz.LJJIII();
                        this.c = true;
                        return;
                    }
                    AdALogHelper.LIZJ("ExplainCardController", "download card webViewHolder is null");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c21554619Gz);
                Intrinsics.checkNotNullParameter(c21554619Gz, "provider");
                this.e = new AObjectS286S0000000_44(0);
            }

            @Override // X.InterfaceC21554519Gy
            public final void LJI(InterfaceC1427060n89 message) {
                C19GZ c19gz;
                Intrinsics.checkNotNullParameter(message, "message");
                if (message.getMessageType() == 2 && (c19gz = this.d) != null) {
                    c19gz.LJII();
                    c19gz.LJIIZILJ(true);
                    c19gz.LJJIIJ();
                }
            }

            public final void LJIJJ(boolean z) {
                if (z) {
                    List<InterfaceC21554019Gt> list = C21552919Gi.LIZ;
                    ((ArrayList) C21552919Gi.LIZ).clear();
                } else {
                    List<InterfaceC21554019Gt> list2 = C21552919Gi.LIZ;
                    ((ArrayList) C21552919Gi.LIZ).clear();
                    C21552919Gi.LIZJ = BottomRightWidgetState.DISMISS;
                    C21552919Gi.LIZLLL = false;
                    C21552919Gi.LJ = false;
                    C21552919Gi.LIZIZ = null;
                }
                C19GZ c19gz = this.d;
                if (c19gz != null) {
                    c19gz.LJIJJ();
                }
                this.d = null;
                this.c = false;
            }

            @Override // X.C19GY, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void LJ(String behaviorClassName, boolean z, boolean z2) {
                Intrinsics.checkNotNullParameter(behaviorClassName, "behaviorClassName");
                if (Intrinsics.areEqual(behaviorClassName, "Transform_Toolbar_Audience")) {
                    LJIJ();
                }
            }

            @Override // X.C19GY, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void onSpecificBehaviorUnload(String behaviorClassName, boolean z, boolean z2) {
                C19GZ c19gz;
                Intrinsics.checkNotNullParameter(behaviorClassName, "behaviorClassName");
                if (Intrinsics.areEqual(behaviorClassName, "Transform_Toolbar_Audience") && (c19gz = this.d) != null) {
                    c19gz.LJII();
                    c19gz.LJIIZILJ(true);
                    c19gz.LJJIIJ();
                }
            }
        };
        linkedList.add(c19gy);
        linkedList2.add(c19gy);
        C19GY c19gy2 = new C19GY(c21554619Gz) { // from class: X.19GQ
            public boolean c;
            public CommerceLotteryIconModel d;
            public final AObjectS286S0000000_44 e;

            @Override // X.C19GY, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void onExitRoom() {
                this.d = null;
                this.c = false;
            }

            @Override // X.C19GY, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void onWidgetLoadFinished() {
                RoomContext roomContextLIZLLL;
                InterfaceC1702406ep<InterfaceC1627400sLH> interfaceC1702406epNm1;
                InterfaceC1627400sLH value;
                IRoomState iRoomStateLJIIZILJ;
                if (!LJIIL() && ((!LJIILIIL() || (iRoomStateLJIIZILJ = LJIIZILJ()) == null || (iRoomStateLJIIZILJ.getItemType() != 1 && iRoomStateLJIIZILJ.getItemType() != 3 && iRoomStateLJIIZILJ.getItemType() != 2)) && !this.c)) {
                    IRoomState state = LJIIZILJ();
                    Intrinsics.checkNotNullParameter(state, "state");
                    C21551419Ft.LIZIZ = state;
                    Context contextLJIIIZ = LJIIIZ();
                    if (contextLJIIIZ != null) {
                        this.d = new CommerceLotteryIconModel(contextLJIIIZ, this.b);
                    }
                    CommerceLotteryIconModel commerceLotteryIconModel = this.d;
                    if (commerceLotteryIconModel != null) {
                        ILiveService liveService = TTLiveService.getLiveService();
                        if (liveService != null && liveService.getSTIService() != null && (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) != null && (interfaceC1702406epNm1 = roomContextLIZLLL.Nm1()) != null && (value = interfaceC1702406epNm1.getValue()) != null) {
                            value.Ka(CommerceLotteryIconModel.class, new ALambdaS875S0100000_44(commerceLotteryIconModel, 425));
                        }
                        this.c = true;
                    }
                }
                LiveAdDataViewModel liveAdDataViewModelLJIIJ = LJIIJ();
                if (liveAdDataViewModelLJIIJ != null) {
                    if (liveAdDataViewModelLJIIJ.c == null) {
                        liveAdDataViewModelLJIIJ.c = new MutableLiveData<>();
                    }
                    MutableLiveData<C21551219Fr> mutableLiveData = liveAdDataViewModelLJIIJ.c;
                    if (mutableLiveData != null) {
                        mutableLiveData.observe(LJIILJJIL().bl1().getValue(), this.e);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c21554619Gz);
                Intrinsics.checkNotNullParameter(c21554619Gz, "provider");
                this.e = new AObjectS286S0000000_44(1);
            }

            @Override // X.InterfaceC21554519Gy
            public final void LJI(InterfaceC1427060n89 message) throws JSONException {
                LiveAdDataViewModel liveAdDataViewModelLJIIJ;
                Intrinsics.checkNotNullParameter(message, "message");
                long messageType = message.getMessageType();
                String messageContent = message.getMessageContent();
                if (messageType == 6 && StringUtilKt.isNotNullOrEmpty(messageContent) && (liveAdDataViewModelLJIIJ = LJIIJ()) != null) {
                    liveAdDataViewModelLJIIJ.al1(C1233110i5K.LIZ(LJIILLIIL()), messageContent, C21296618Ft.LIZLLL(LJIIZILJ()));
                }
            }
        };
        linkedList.add(c19gy2);
        linkedList2.add(c19gy2);
        C19GK c19gk = new C19GK(c21554619Gz);
        linkedList.add(c19gk);
        linkedList2.add(c19gk);
        this.u = c19gk;
    }

    @Override // X.AbstractC19830212bZ, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LJ(String behaviorClassName, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(behaviorClassName, "behaviorClassName");
        LJIILL(new ALambdaS4S1020000_44(behaviorClassName, z, z2, 0));
    }

    @Override // X.AbstractC19830212bZ, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onSpecificBehaviorUnload(String behaviorClassName, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(behaviorClassName, "behaviorClassName");
        LJIILL(new ALambdaS4S1020000_44(behaviorClassName, z, z2, 1));
    }
}
