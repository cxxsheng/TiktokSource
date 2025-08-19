package com.ss.android.ugc.aweme.live.controller;

import X.AbstractC2340261GcP;
import X.C010V;
import X.C06KZ;
import X.C12IT;
import X.C1GFV;
import X.C2322381Fof;
import X.C2340071Gc6;
import X.C2340821GdJ;
import X.C2341861Gez;
import X.C2342141GfR;
import X.C2343671Ghu;
import X.C302500zc;
import X.C857530Xdk;
import X.InterfaceC19703311wC;
import X.InterfaceC2344361Gj1;
import Y.ACallableS401S0100000_14;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import bolts.Task;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livehostapi.business.depend.locallife.ILiveLocalLifeService;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController;
import com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.live.anchor.LiveLocalLifeIconButton;
import com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.ss.android.ugc.aweme.live.message.LiveLocalLifeMessage;
import com.ss.android.ugc.aweme.live.model.LiveLocalLifeRoomInfo;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeRoomLifecycleOwner;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import com.ss.android.ugc.aweme.poi.event.GoodsDialogState;
import com.ss.android.ugc.aweme.poi.service.IPoiLiveDebugService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.ugc.live.sdk.message.data.IMessage;
import io.reactivex.ObservableEmitter;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.AFLambdaS411S0000000_51;
import kotlin.jvm.internal.ALambdaS100S1000000_51;
import kotlin.jvm.internal.ALambdaS523S0200000_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class LiveLocalLifeControllerManager extends C12IT implements C06KZ {
    public final String g;
    public final String h;
    public final List<AbstractC2340261GcP> i;
    public final Lazy j;
    public IBaseLiveRoomFunctionHandler k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public final Map<Integer, Long> f11021m;

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final String businessType() {
        return "LiveLocalLife";
    }

    public final LiveLocalLifeRoomLifecycleOwner LJIILIIL() {
        return (LiveLocalLifeRoomLifecycleOwner) this.j.getValue();
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onActivityCreated() {
        ILiveMergeRoomController.DefaultImpls.onActivityCreated(this);
        LJIILJJIL(AFLambdaS411S0000000_51.get$arr$(78));
    }

    @Override // X.AbstractC19830212bZ, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onEnterRoomPrepared() {
        ILiveMergeRoomController.DefaultImpls.onEnterRoomPrepared(this);
        LJIILJJIL(AFLambdaS411S0000000_51.get$arr$(81));
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onWidgetLoadFinished() {
        ILiveMergeRoomController.DefaultImpls.onWidgetLoadFinished(this);
        LJIILJJIL(AFLambdaS411S0000000_51.get$arr$(87));
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onCreate() {
        ILiveMergeRoomController.DefaultImpls.onCreate(this);
        LiveLocalLifeRoomLifecycleOwner liveLocalLifeRoomLifecycleOwnerLJIILIIL = LJIILIIL();
        liveLocalLifeRoomLifecycleOwnerLJIILIIL.getClass();
        try {
            liveLocalLifeRoomLifecycleOwnerLJIILIIL.LIZ().handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.vie1.liv68", "oc", "java/lang/Exception", ProfileManager.VERSION);
        }
        LJIILJJIL(AFLambdaS411S0000000_51.get$arr$(79));
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.h);
        if (liveLocalLifeViewModelLIZ != null) {
            liveLocalLifeViewModelLIZ.j = false;
        }
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController
    public final void onPause() {
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.h);
        if (liveLocalLifeViewModelLIZ != null) {
            liveLocalLifeViewModelLIZ.f11072m = false;
        }
        LiveLocalLifeRoomLifecycleOwner liveLocalLifeRoomLifecycleOwnerLJIILIIL = LJIILIIL();
        liveLocalLifeRoomLifecycleOwnerLJIILIIL.getClass();
        try {
            liveLocalLifeRoomLifecycleOwnerLJIILIIL.LIZ().handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.vie1.liv68", "opau", "java/lang/Exception", ProfileManager.VERSION);
        }
        LJIILJJIL(AFLambdaS411S0000000_51.get$arr$(83));
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController
    public final void onResume() {
        String str = this.h;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        LiveLocalLifeViewModel.f11070O = str;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.h);
        if (liveLocalLifeViewModelLIZ != null) {
            liveLocalLifeViewModelLIZ.f11072m = true;
        }
        LiveLocalLifeRoomLifecycleOwner liveLocalLifeRoomLifecycleOwnerLJIILIIL = LJIILIIL();
        liveLocalLifeRoomLifecycleOwnerLJIILIIL.getClass();
        try {
            liveLocalLifeRoomLifecycleOwnerLJIILIIL.LIZ().handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.vie1.liv68", "ores3", "java/lang/Exception", ProfileManager.VERSION);
        }
        LJIILJJIL(AFLambdaS411S0000000_51.get$arr$(84));
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onStart() {
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.h);
        if (liveLocalLifeViewModelLIZ != null) {
            liveLocalLifeViewModelLIZ.n = true;
        }
        ILiveMergeRoomController.DefaultImpls.onStart(this);
        LiveLocalLifeRoomLifecycleOwner liveLocalLifeRoomLifecycleOwnerLJIILIIL = LJIILIIL();
        liveLocalLifeRoomLifecycleOwnerLJIILIIL.getClass();
        try {
            liveLocalLifeRoomLifecycleOwnerLJIILIIL.LIZ().handleLifecycleEvent(Lifecycle.Event.ON_START);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.vie1.liv68", "ost", "java/lang/Exception", ProfileManager.VERSION);
        }
        LJIILJJIL(AFLambdaS411S0000000_51.get$arr$(85));
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onStop() {
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.h);
        if (liveLocalLifeViewModelLIZ != null) {
            liveLocalLifeViewModelLIZ.n = false;
        }
        ILiveMergeRoomController.DefaultImpls.onStop(this);
        LiveLocalLifeRoomLifecycleOwner liveLocalLifeRoomLifecycleOwnerLJIILIIL = LJIILIIL();
        liveLocalLifeRoomLifecycleOwnerLJIILIIL.getClass();
        try {
            liveLocalLifeRoomLifecycleOwnerLJIILIIL.LIZ().handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.vie1.liv68", "osto", "java/lang/Exception", ProfileManager.VERSION);
        }
        LJIILJJIL(AFLambdaS411S0000000_51.get$arr$(86));
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onDestroy() {
        ILiveMergeRoomController.DefaultImpls.onDestroy(this);
        LiveLocalLifeRoomLifecycleOwner liveLocalLifeRoomLifecycleOwnerLJIILIIL = LJIILIIL();
        liveLocalLifeRoomLifecycleOwnerLJIILIIL.getClass();
        try {
            liveLocalLifeRoomLifecycleOwnerLJIILIIL.LIZ().handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.vie1.liv68", "odes", "java/lang/Exception", ProfileManager.VERSION);
        }
        InterfaceC19703311wC interfaceC19703311wC = this.e;
        if (interfaceC19703311wC != null) {
            interfaceC19703311wC.LIZIZ(this);
        }
        LJIILJJIL(AFLambdaS411S0000000_51.get$arr$(80));
        String uniqueKey = this.h;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uniqueKey =");
        sb.append(uniqueKey);
        sb.append(" removeController}");
        ALogger.i("LiveLocalLifeControllerProvider", StringBuilderCache.release(sb));
        LiveLocalLifeControllerProvider.LIZIZ.remove((Object) uniqueKey);
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.h);
        if (liveLocalLifeViewModelLIZ != null) {
            liveLocalLifeViewModelLIZ.onExitRoom();
        }
        this.l = -1L;
        ((LinkedHashMap) this.f11021m).clear();
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onExitRoom() {
        ILiveMergeRoomController.DefaultImpls.onExitRoom(this);
        LiveLocalLifeRoomLifecycleOwner liveLocalLifeRoomLifecycleOwnerLJIILIIL = LJIILIIL();
        liveLocalLifeRoomLifecycleOwnerLJIILIIL.getClass();
        try {
            liveLocalLifeRoomLifecycleOwnerLJIILIIL.LIZ().handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.vie1.liv68", "odes", "java/lang/Exception", ProfileManager.VERSION);
        }
        InterfaceC19703311wC interfaceC19703311wC = this.e;
        if (interfaceC19703311wC != null) {
            interfaceC19703311wC.LIZIZ(this);
        }
        LJIILJJIL(AFLambdaS411S0000000_51.get$arr$(82));
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.h);
        if (liveLocalLifeViewModelLIZ != null) {
            liveLocalLifeViewModelLIZ.onExitRoom();
        }
        LiveLocalLifeUtil.LIZ.getClass();
        LiveLocalLifeUtil.LIZJ = false;
        ((IPoiLiveDebugService) ServiceManager.get().getService(IPoiLiveDebugService.class)).clearDebugData();
        Disposable disposable = C1GFV.d;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LIZIZ(InterfaceC2344361Gj1 handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        super.LIZIZ(handler);
        LJIILJJIL(new ALambdaS935S0100000_51(handler, 208));
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LIZJ(InterfaceC19703311wC messageHandler) {
        Intrinsics.checkNotNullParameter(messageHandler, "messageHandler");
        this.e = messageHandler;
        messageHandler.LIZ(3001, this);
        LJIILJJIL(new ALambdaS935S0100000_51(messageHandler, 206));
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LIZLLL(IBaseLiveRoomFunctionHandler functionHandler) {
        Intrinsics.checkNotNullParameter(functionHandler, "functionHandler");
        this.k = functionHandler;
        super.LIZLLL(functionHandler);
        LJIILJJIL(new ALambdaS935S0100000_51(functionHandler, 205));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIILJJIL(Function1<? super ILiveMergeRoomController, Unit> function1) {
        Iterator<T> it = this.i.iterator();
        while (it.hasNext()) {
            function1.invoke(it.next());
        }
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onContextAttached(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onContextAttached(context);
        LJIILJJIL(new ALambdaS935S0100000_51(context, 204));
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LJFF(IRoomState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        super.LJFF(state);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRoomStatusChanged: code=");
        sb.append(hashCode());
        ALogger.i("LiveLocalLifeControllerManager", StringBuilderCache.release(sb));
        LJIILJJIL(new ALambdaS935S0100000_51(state, 207));
    }

    @Override // X.AbstractC19830212bZ, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onSpecificWidgetLoadFinished(String widgetClassName) {
        Intrinsics.checkNotNullParameter(widgetClassName, "widgetClassName");
        ILiveMergeRoomController.DefaultImpls.onSpecificWidgetLoadFinished(this, widgetClassName);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSpecificWidgetLoadFinished: code=");
        sb.append(hashCode());
        ALogger.i("LiveLocalLifeControllerManager", StringBuilderCache.release(sb));
        LJIILJJIL(new ALambdaS100S1000000_51(widgetClassName, 4));
    }

    @Override // X.C06KZ
    public final void onMessage(IMessage message) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(message, "message");
        if (message instanceof LiveLocalLifeMessage) {
            LiveLocalLifeMessage liveLocalLifeMessage = (LiveLocalLifeMessage) message;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = this.l;
            if (j <= 0) {
                linkedHashMap.put("message_interval", "0");
                linkedHashMap.put("same_type_message_interval", "0");
            } else {
                linkedHashMap.put("message_interval", String.valueOf(jElapsedRealtime - j));
                Long l = (Long) ((LinkedHashMap) this.f11021m).get(Integer.valueOf(liveLocalLifeMessage.type));
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = jElapsedRealtime;
                }
                linkedHashMap.put("same_type_message_interval", String.valueOf(jElapsedRealtime - jLongValue));
            }
            this.l = jElapsedRealtime;
            this.f11021m.put(Integer.valueOf(liveLocalLifeMessage.type), Long.valueOf(jElapsedRealtime));
            C2341861Gez messageBody = liveLocalLifeMessage.getMessageBody();
            String str = "message_" + liveLocalLifeMessage.type;
            messageBody.getClass();
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            messageBody.LJIIJ = str;
            linkedHashMap.put("refresh_single_card", String.valueOf(liveLocalLifeMessage.isRefreshSingleCard()));
            C2340821GdJ.LJFF(this.g, liveLocalLifeMessage, linkedHashMap);
            Iterator<T> it = this.i.iterator();
            while (it.hasNext()) {
                ((AbstractC2340261GcP) it.next()).LJIILIIL(liveLocalLifeMessage);
            }
        }
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LJII(Context context, IRoomState iRoomState) {
        super.LJII(context, iRoomState);
        LJIILJJIL(new ALambdaS523S0200000_51(context, iRoomState, 30));
    }

    public LiveLocalLifeControllerManager(final String roomId, final String uniqueKey) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.g = roomId;
        this.h = uniqueKey;
        List<AbstractC2340261GcP> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C2342141GfR(roomId, uniqueKey), new AbstractC2340261GcP(roomId, uniqueKey) { // from class: X.1GcF
            @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void onDestroy() {
                InterfaceC2341271Ge2 interfaceC2341271Ge2;
                ILiveMergeRoomController.DefaultImpls.onDestroy(this);
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.h);
                if (liveLocalLifeViewModelLIZ != null && (interfaceC2341271Ge2 = liveLocalLifeViewModelLIZ.s) != null) {
                    interfaceC2341271Ge2.onDestroy();
                }
            }

            @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void onExitRoom() {
                InterfaceC2341271Ge2 interfaceC2341271Ge2;
                ILiveMergeRoomController.DefaultImpls.onExitRoom(this);
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.h);
                if (liveLocalLifeViewModelLIZ != null && (interfaceC2341271Ge2 = liveLocalLifeViewModelLIZ.s) != null) {
                    interfaceC2341271Ge2.onDestroy();
                }
            }

            @Override // X.AbstractC2340261GcP
            public final void LJIILIIL(LiveLocalLifeMessage message) {
                Intrinsics.checkNotNullParameter(message, "message");
                message.uniqueKey = this.h;
                EventBusWrapper.post(message);
            }

            @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void onContextAttached(Context context) {
                ILiveService liveService;
                ILiveLocalLifeService iLiveLocalLifeService;
                Intrinsics.checkNotNullParameter(context, "context");
                super.onContextAttached(context);
                if ((context instanceof FragmentActivity) && (liveService = TTLiveService.getLiveService()) != null && (iLiveLocalLifeService = (ILiveLocalLifeService) liveService.liveLocalLifeService(ILiveLocalLifeService.class)) != null) {
                    iLiveLocalLifeService.injectLiveLifeInfoHandler((FragmentActivity) context, new InterfaceC921080Zy3() { // from class: X.1GcE
                        @Override // X.InterfaceC921080Zy3
                        public final Map<String, String> LIZ() {
                            LiveLocalLifeRoomInfo liveLocalLifeRoomInfoLJFF = LiveLocalLifeUtil.LJFF(this.LIZ.h);
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            String lifeInitialInfoWithoutDefault = liveLocalLifeRoomInfoLJFF.getLifeInitialInfoWithoutDefault();
                            if (lifeInitialInfoWithoutDefault != null) {
                                linkedHashMap.put("life_initial_info", lifeInitialInfoWithoutDefault);
                            }
                            linkedHashMap.putAll(liveLocalLifeRoomInfoLJFF.getLiveSDKLogExtra());
                            return linkedHashMap;
                        }
                    });
                }
                try {
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ex.liv346", "gva", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (ABManager.getInstance().getIntValue(true, "live_life_gecko_load", 31744, 0) == 1) {
                    if (!GeckoUtils.checkExist(C1532150pre.LJ.LIZ(), "live_local_life_shelf_components")) {
                        OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
                        optionCheckUpdateParams.setChannelUpdatePriority(3);
                        Task.call(new ACallableS401S0100000_14(optionCheckUpdateParams, 13));
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(roomId, uniqueKey);
                Intrinsics.checkNotNullParameter(roomId, "roomId");
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            }
        }, new AbstractC2340261GcP(roomId, uniqueKey) { // from class: X.1Gc5
            @Override // X.AbstractC2340261GcP
            public final void LJIILIIL(LiveLocalLifeMessage message) throws JSONException {
                String secUid;
                C2341861Gez c2341861Gez;
                C968560bCd c968560bCdLIZJ;
                List<String> listLIZ;
                User curUser;
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(message, "message");
                int i = message.type;
                if (i != 7) {
                    if (i == 9) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        JSONObject jSONObject = new JSONObject();
                        C2341861Gez c2341861Gez2 = message.messageBody;
                        if (c2341861Gez2 != null) {
                            numValueOf = Integer.valueOf(c2341861Gez2.LJFF());
                        } else {
                            numValueOf = null;
                        }
                        jSONObject.put("updateType", numValueOf);
                        jSONObject.put("body", message.body);
                        EventCenter.enqueueEvent(new Event("POI_LIVE_LOTTERY_CONDITION_FINISH_NOTIFICATION", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
                        return;
                    }
                    return;
                }
                IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
                if (iAccountUserServiceUserService == null || (curUser = iAccountUserServiceUserService.getCurUser()) == null || (secUid = curUser.getSecUid()) == null) {
                    secUid = "";
                }
                boolean z = false;
                if (!TextUtils.isEmpty(secUid) && (c2341861Gez = message.messageBody) != null && (c968560bCdLIZJ = c2341861Gez.LIZJ()) != null && (listLIZ = c968560bCdLIZJ.LIZ()) != null && listLIZ.contains(secUid)) {
                    z = true;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("from", "native");
                jSONObject2.put("candidate_result", z);
                EventCenter.enqueueEvent(new Event("POI_LIVE_LOTTERY_RESULT_NOTIFICATION", jCurrentTimeMillis2, new DefaultXReadableMapImpl(jSONObject2)));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(roomId, uniqueKey);
                Intrinsics.checkNotNullParameter(roomId, "roomId");
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            }
        }, new AbstractC2340261GcP(roomId, uniqueKey) { // from class: X.1Ge9
            @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void onDestroy() {
                ILiveMergeRoomController.DefaultImpls.onDestroy(this);
                EventBusWrapper.unregister(this);
            }

            @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void onContextAttached(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                super.onContextAttached(context);
                EventBusWrapper.register(this);
            }

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void onGoodsDetailHalfContainerStateChanged(C980950bWc event) {
                Intrinsics.checkNotNullParameter(event, "event");
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.h);
                if (liveLocalLifeViewModelLIZ != null && C010K.LIZ()) {
                    if (event.LIZIZ == GoodsDialogState.OPEN) {
                        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelNl1 = liveLocalLifeViewModelLIZ.nl1(1);
                        if (liveGoodsShelvesViewModelNl1 != null) {
                            liveGoodsShelvesViewModelNl1.S++;
                            return;
                        }
                        return;
                    }
                    LiveGoodsShelvesViewModel liveGoodsShelvesViewModelNl12 = liveLocalLifeViewModelLIZ.nl1(1);
                    if (liveGoodsShelvesViewModelNl12 == null) {
                        return;
                    }
                    int i = liveGoodsShelvesViewModelNl12.S - 1;
                    liveGoodsShelvesViewModelNl12.S = i;
                    if (i > 0) {
                        return;
                    }
                    liveGoodsShelvesViewModelNl12.T = true;
                }
            }

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void onLiveLifeShelfDetailSchema(C0JYV event) {
                ObservableEmitter<Map<String, Object>> observableEmitter;
                Intrinsics.checkNotNullParameter(event, "event");
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.h);
                if (liveLocalLifeViewModelLIZ != null && liveLocalLifeViewModelLIZ.k && TextUtils.equals(this.g, C513001sT.LJFF(event.LIZ, "room_id"))) {
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(this.h);
                    if (liveLocalLifeViewModelLIZ2 != null && liveLocalLifeViewModelLIZ2.ll1()) {
                        return;
                    }
                    LiveLocalLifeUtil liveLocalLifeUtil = LiveLocalLifeUtil.LIZ;
                    Map<String, Object> params = event.LIZ;
                    liveLocalLifeUtil.getClass();
                    Intrinsics.checkNotNullParameter(params, "params");
                    if ((!params.isEmpty()) && (observableEmitter = LiveLocalLifeUtil.LJ) != null) {
                        observableEmitter.onNext(params);
                    }
                }
            }

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void onJsBroadCastEvent(C895903Vi event) {
                Map<Integer, Map<String, String>> map;
                Map<String, String> map2;
                String strOptString;
                Intrinsics.checkNotNullParameter(event, "event");
                try {
                    JSONObject jSONObject = event.LIZIZ;
                    if (Intrinsics.areEqual(jSONObject.optString("eventName"), "address_change_container")) {
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (jSONObjectOptJSONObject != null) {
                            String strOptString2 = jSONObjectOptJSONObject.optString("location_id");
                            if (strOptString2 != null) {
                            }
                            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("location_address");
                            if (jSONObjectOptJSONObject2 != null && (strOptString = jSONObjectOptJSONObject2.optString("location_name")) != null) {
                            }
                            String strOptString3 = jSONObjectOptJSONObject.optString("user_address_id");
                            if (strOptString3 != null) {
                                linkedHashMap.put("user_address_id", strOptString3);
                            }
                        }
                        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.h);
                        if (liveLocalLifeViewModelLIZ != null && (map = liveLocalLifeViewModelLIZ.z) != null && (map2 = map.get(1)) != null) {
                            map2.put("address_info", FormatExtensionKtKt.toJSONString(linkedHashMap));
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.con2.liv420", "ojsbrocase", "java/lang/Exception", ProfileManager.VERSION);
                    Pair[] pairArr = new Pair[1];
                    String localizedMessage = e.getLocalizedMessage();
                    if (localizedMessage == null) {
                        localizedMessage = "";
                    }
                    pairArr[0] = TuplesKt.to("msg", localizedMessage);
                    C2322381Fof.LIZ("address_change_parse_exception", MapsKt__MapsKt.mutableMapOf(pairArr));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(roomId, uniqueKey);
                Intrinsics.checkNotNullParameter(roomId, "roomId");
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            }
        });
        C2343671Ghu c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
        if (c2343671Ghu == null || c2343671Ghu.LJI() != 1) {
            listMutableListOf.add(new C2340071Gc6(roomId, uniqueKey));
        }
        if (C302500zc.LIZ()) {
            listMutableListOf.add(new AbstractC2340261GcP(roomId, uniqueKey) { // from class: X.1GcR
                @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
                public final void onExitRoom() {
                    ILiveMergeRoomController.DefaultImpls.onExitRoom(this);
                    C2322381Fof.LIZ("exit_room", null);
                    C2322381Fof.LIZ = null;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(roomId, uniqueKey);
                    Intrinsics.checkNotNullParameter(roomId, "roomId");
                    Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
                    C2322381Fof.LIZ = new C2322391Fog(roomId);
                }
            });
        }
        if (C010V.LIZ()) {
            C2322381Fof.LIZ("life_icon_opt", null);
            listMutableListOf.add(new AbstractC2340261GcP(roomId, uniqueKey) { // from class: X.1GdD
                public LiveLocalLifeIconButton i;

                @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
                public final void onDestroy() {
                    ILiveMergeRoomController.DefaultImpls.onDestroy(this);
                    LiveLocalLifeIconButton liveLocalLifeIconButton = this.i;
                    if (liveLocalLifeIconButton != null) {
                        liveLocalLifeIconButton.d = false;
                        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(liveLocalLifeIconButton.c);
                        if (liveLocalLifeViewModelLIZ != null) {
                            liveLocalLifeViewModelLIZ.k = false;
                        }
                    }
                }

                @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
                public final void onExitRoom() {
                    ILiveMergeRoomController.DefaultImpls.onExitRoom(this);
                    LiveLocalLifeIconButton liveLocalLifeIconButton = this.i;
                    if (liveLocalLifeIconButton != null) {
                        liveLocalLifeIconButton.d = false;
                        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(liveLocalLifeIconButton.c);
                        if (liveLocalLifeViewModelLIZ != null) {
                            liveLocalLifeViewModelLIZ.k = false;
                        }
                    }
                    EventCenter.enqueueEvent(new Event("local_life_live_end_room", System.currentTimeMillis(), null));
                }

                @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
                public final void onContextAttached(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    super.onContextAttached(context);
                    C2322381Fof.LIZ("life_icon_new_instance", null);
                    if (this.i == null) {
                        this.i = new LiveLocalLifeIconButton(context, this.g, this.h);
                    }
                }

                @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
                public final void LJFF(IRoomState state) {
                    final LiveLocalLifeIconButton liveLocalLifeIconButton;
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.LJFF(state);
                    if (!state.isAnchor()) {
                        LiveLocalLifeIconButton liveLocalLifeIconButton2 = this.i;
                        if (liveLocalLifeIconButton2 != null && !liveLocalLifeIconButton2.f11019m && LJIIL() && (liveLocalLifeIconButton = this.i) != null) {
                            InterfaceC2344361Gj1 handler = LJIIJ();
                            Intrinsics.checkNotNullParameter(handler, "handler");
                            liveLocalLifeIconButton.f11019m = true;
                            C2322381Fof.LIZ("life_icon_add_check", null);
                            handler.LJI(NewToolbarButtonConstants.LifeGroupon.LJ, new ToolbarComponentCheckInterface() { // from class: X.1Gd4
                                /* JADX WARN: Removed duplicated region for block: B:103:0x01c5 A[PHI: r12
                                  0x01c5: PHI (r12v2 long) = (r12v1 long), (r12v4 long), (r12v4 long) binds: [B:101:0x01c2, B:63:0x0159, B:65:0x015f] A[DONT_GENERATE, DONT_INLINE]] */
                                /* JADX WARN: Removed duplicated region for block: B:69:0x0169  */
                                @Override // com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final boolean LIZ(com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface r18, kotlin.jvm.functions.Function0<kotlin.Unit> r19, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r20) {
                                    /*
                                        Method dump skipped, instructions count: 563
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.C2340671Gd4.LIZ(com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1):boolean");
                                }
                            });
                            return;
                        }
                        return;
                    }
                    this.i = null;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(roomId, uniqueKey);
                    Intrinsics.checkNotNullParameter(roomId, "roomId");
                    Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
                }
            });
        }
        listMutableListOf.add(new LiveLocalLifeRefluxController(roomId, uniqueKey));
        this.i = listMutableListOf;
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(191));
        this.l = -1L;
        this.f11021m = new LinkedHashMap();
    }
}
