package com.bytedance.locallife.live.controller;

import X.AbstractC2340251GcO;
import X.C06KZ;
import X.C12IT;
import X.C1511300pK1;
import X.C1GFQ;
import X.C2322351Foc;
import X.C2340081Gc7;
import X.C2340481Gcl;
import X.C2340811GdI;
import X.C2341351GeA;
import X.C2341851Gey;
import X.C2342131GfQ;
import X.C2342301Gfh;
import X.C2343681Ghv;
import X.C5821028q;
import X.C5823028s;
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
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.live.anchor.LiveLocalLifeIconButton;
import com.bytedance.locallife.live.message.LiveLocalLifeMessage;
import com.bytedance.locallife.live.model.LiveLocalLifeRoomInfo;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeRoomLifecycleOwner;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.message.data.IMessage;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.AFLambdaS411S0000000_51;
import kotlin.jvm.internal.ALambdaS100S1000000_51;
import kotlin.jvm.internal.ALambdaS523S0200000_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class LiveLocalLifeControllerManager extends C12IT implements C06KZ {
    public final String g;
    public final String h;
    public final List<AbstractC2340251GcO> i;
    public final Lazy j;
    public IBaseLiveRoomFunctionHandler k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public final Map<Integer, Long> f8002m;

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
        LJIILJJIL(AFLambdaS411S0000000_51.get$arr$(55));
    }

    @Override // X.AbstractC19830212bZ, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onEnterRoomPrepared() {
        ILiveMergeRoomController.DefaultImpls.onEnterRoomPrepared(this);
        LJIILJJIL(AFLambdaS411S0000000_51.get$arr$(58));
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onWidgetLoadFinished() {
        ILiveMergeRoomController.DefaultImpls.onWidgetLoadFinished(this);
        LJIILJJIL(AFLambdaS411S0000000_51.get$arr$(64));
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onCreate() {
        ILiveMergeRoomController.DefaultImpls.onCreate(this);
        LiveLocalLifeRoomLifecycleOwner liveLocalLifeRoomLifecycleOwnerLJIILIIL = LJIILIIL();
        liveLocalLifeRoomLifecycleOwnerLJIILIIL.getClass();
        try {
            liveLocalLifeRoomLifecycleOwnerLJIILIIL.LIZ().handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.vie1.liv68", "oc", "java/lang/Exception", ProfileManager.VERSION);
        }
        LJIILJJIL(AFLambdaS411S0000000_51.get$arr$(56));
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.h);
        if (liveLocalLifeViewModelLIZ != null) {
            liveLocalLifeViewModelLIZ.j = false;
        }
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController
    public final void onPause() {
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.h);
        if (liveLocalLifeViewModelLIZ != null) {
            liveLocalLifeViewModelLIZ.f8020m = false;
        }
        LiveLocalLifeRoomLifecycleOwner liveLocalLifeRoomLifecycleOwnerLJIILIIL = LJIILIIL();
        liveLocalLifeRoomLifecycleOwnerLJIILIIL.getClass();
        try {
            liveLocalLifeRoomLifecycleOwnerLJIILIIL.LIZ().handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.vie1.liv68", "opau", "java/lang/Exception", ProfileManager.VERSION);
        }
        LJIILJJIL(AFLambdaS411S0000000_51.get$arr$(60));
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController
    public final void onResume() {
        String str = this.h;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        LiveLocalLifeViewModel.f8018O = str;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.h);
        if (liveLocalLifeViewModelLIZ != null) {
            liveLocalLifeViewModelLIZ.f8020m = true;
        }
        LiveLocalLifeRoomLifecycleOwner liveLocalLifeRoomLifecycleOwnerLJIILIIL = LJIILIIL();
        liveLocalLifeRoomLifecycleOwnerLJIILIIL.getClass();
        try {
            liveLocalLifeRoomLifecycleOwnerLJIILIIL.LIZ().handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.vie1.liv68", "ores3", "java/lang/Exception", ProfileManager.VERSION);
        }
        LJIILJJIL(AFLambdaS411S0000000_51.get$arr$(61));
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onStart() {
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.h);
        if (liveLocalLifeViewModelLIZ != null) {
            liveLocalLifeViewModelLIZ.n = true;
        }
        ILiveMergeRoomController.DefaultImpls.onStart(this);
        LiveLocalLifeRoomLifecycleOwner liveLocalLifeRoomLifecycleOwnerLJIILIIL = LJIILIIL();
        liveLocalLifeRoomLifecycleOwnerLJIILIIL.getClass();
        try {
            liveLocalLifeRoomLifecycleOwnerLJIILIIL.LIZ().handleLifecycleEvent(Lifecycle.Event.ON_START);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.vie1.liv68", "ost", "java/lang/Exception", ProfileManager.VERSION);
        }
        LJIILJJIL(AFLambdaS411S0000000_51.get$arr$(62));
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onStop() {
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.h);
        if (liveLocalLifeViewModelLIZ != null) {
            liveLocalLifeViewModelLIZ.n = false;
        }
        ILiveMergeRoomController.DefaultImpls.onStop(this);
        LiveLocalLifeRoomLifecycleOwner liveLocalLifeRoomLifecycleOwnerLJIILIIL = LJIILIIL();
        liveLocalLifeRoomLifecycleOwnerLJIILIIL.getClass();
        try {
            liveLocalLifeRoomLifecycleOwnerLJIILIIL.LIZ().handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.vie1.liv68", "osto", "java/lang/Exception", ProfileManager.VERSION);
        }
        LJIILJJIL(AFLambdaS411S0000000_51.get$arr$(63));
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onDestroy() {
        ILiveMergeRoomController.DefaultImpls.onDestroy(this);
        LiveLocalLifeRoomLifecycleOwner liveLocalLifeRoomLifecycleOwnerLJIILIIL = LJIILIIL();
        liveLocalLifeRoomLifecycleOwnerLJIILIIL.getClass();
        try {
            liveLocalLifeRoomLifecycleOwnerLJIILIIL.LIZ().handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.vie1.liv68", "odes", "java/lang/Exception", ProfileManager.VERSION);
        }
        InterfaceC19703311wC interfaceC19703311wC = this.e;
        if (interfaceC19703311wC != null) {
            interfaceC19703311wC.LIZIZ(this);
        }
        LJIILJJIL(AFLambdaS411S0000000_51.get$arr$(57));
        String uniqueKey = this.h;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uniqueKey =");
        sb.append(uniqueKey);
        sb.append(" removeController}");
        ALogger.i("LiveLocalLifeControllerProvider", StringBuilderCache.release(sb));
        LiveLocalLifeControllerProvider.LIZIZ.remove((Object) uniqueKey);
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.h);
        if (liveLocalLifeViewModelLIZ != null) {
            liveLocalLifeViewModelLIZ.onExitRoom();
        }
        this.l = -1L;
        ((LinkedHashMap) this.f8002m).clear();
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onExitRoom() {
        ILiveMergeRoomController.DefaultImpls.onExitRoom(this);
        LiveLocalLifeRoomLifecycleOwner liveLocalLifeRoomLifecycleOwnerLJIILIIL = LJIILIIL();
        liveLocalLifeRoomLifecycleOwnerLJIILIIL.getClass();
        try {
            liveLocalLifeRoomLifecycleOwnerLJIILIIL.LIZ().handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.vie1.liv68", "odes", "java/lang/Exception", ProfileManager.VERSION);
        }
        InterfaceC19703311wC interfaceC19703311wC = this.e;
        if (interfaceC19703311wC != null) {
            interfaceC19703311wC.LIZIZ(this);
        }
        LJIILJJIL(AFLambdaS411S0000000_51.get$arr$(59));
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.h);
        if (liveLocalLifeViewModelLIZ != null) {
            liveLocalLifeViewModelLIZ.onExitRoom();
        }
        C2340481Gcl.LIZ.getClass();
        C2340481Gcl.LIZJ = false;
        HostServiceUtilsKt.LJJIIZ().clearDebugData();
        Disposable disposable = C1GFQ.d;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LIZIZ(InterfaceC2344361Gj1 handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        super.LIZIZ(handler);
        LJIILJJIL(new ALambdaS935S0100000_51(handler, 168));
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LIZJ(InterfaceC19703311wC messageHandler) {
        Intrinsics.checkNotNullParameter(messageHandler, "messageHandler");
        this.e = messageHandler;
        messageHandler.LIZ(3001, this);
        LJIILJJIL(new ALambdaS935S0100000_51(messageHandler, 166));
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LIZLLL(IBaseLiveRoomFunctionHandler functionHandler) {
        Intrinsics.checkNotNullParameter(functionHandler, "functionHandler");
        this.k = functionHandler;
        super.LIZLLL(functionHandler);
        LJIILJJIL(new ALambdaS935S0100000_51(functionHandler, 165));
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
        LJIILJJIL(new ALambdaS935S0100000_51(context, 164));
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LJFF(IRoomState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        super.LJFF(state);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRoomStatusChanged: code=");
        sb.append(hashCode());
        ALogger.i("LiveLocalLifeControllerManager", StringBuilderCache.release(sb));
        LJIILJJIL(new ALambdaS935S0100000_51(state, 167));
    }

    @Override // X.AbstractC19830212bZ, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onSpecificWidgetLoadFinished(String widgetClassName) {
        Intrinsics.checkNotNullParameter(widgetClassName, "widgetClassName");
        ILiveMergeRoomController.DefaultImpls.onSpecificWidgetLoadFinished(this, widgetClassName);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSpecificWidgetLoadFinished: code=");
        sb.append(hashCode());
        ALogger.i("LiveLocalLifeControllerManager", StringBuilderCache.release(sb));
        LJIILJJIL(new ALambdaS100S1000000_51(widgetClassName, 3));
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
                Long l = (Long) ((LinkedHashMap) this.f8002m).get(Integer.valueOf(liveLocalLifeMessage.type));
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = jElapsedRealtime;
                }
                linkedHashMap.put("same_type_message_interval", String.valueOf(jElapsedRealtime - jLongValue));
            }
            this.l = jElapsedRealtime;
            this.f8002m.put(Integer.valueOf(liveLocalLifeMessage.type), Long.valueOf(jElapsedRealtime));
            C2341851Gey messageBody = liveLocalLifeMessage.getMessageBody();
            String str = "message_" + liveLocalLifeMessage.type;
            messageBody.getClass();
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            messageBody.LJIIJ = str;
            linkedHashMap.put("refresh_single_card", String.valueOf(liveLocalLifeMessage.isRefreshSingleCard()));
            C2340811GdI.LJFF(this.g, liveLocalLifeMessage, linkedHashMap);
            Iterator<T> it = this.i.iterator();
            while (it.hasNext()) {
                ((AbstractC2340251GcO) it.next()).LJIILIIL(liveLocalLifeMessage);
            }
        }
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LJII(Context context, IRoomState iRoomState) {
        super.LJII(context, iRoomState);
        LJIILJJIL(new ALambdaS523S0200000_51(context, iRoomState, 20));
    }

    public LiveLocalLifeControllerManager(final String roomId, final String uniqueKey) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.g = roomId;
        this.h = uniqueKey;
        List<AbstractC2340251GcO> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C2342131GfQ(roomId, uniqueKey), new AbstractC2340251GcO(roomId, uniqueKey) { // from class: X.1GcG
            @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void onDestroy() {
                InterfaceC2341261Ge1 interfaceC2341261Ge1;
                ILiveMergeRoomController.DefaultImpls.onDestroy(this);
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.h);
                if (liveLocalLifeViewModelLIZ != null && (interfaceC2341261Ge1 = liveLocalLifeViewModelLIZ.s) != null) {
                    interfaceC2341261Ge1.onDestroy();
                }
            }

            @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void onExitRoom() {
                InterfaceC2341261Ge1 interfaceC2341261Ge1;
                ILiveMergeRoomController.DefaultImpls.onExitRoom(this);
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.h);
                if (liveLocalLifeViewModelLIZ != null && (interfaceC2341261Ge1 = liveLocalLifeViewModelLIZ.s) != null) {
                    interfaceC2341261Ge1.onDestroy();
                }
            }

            @Override // X.AbstractC2340251GcO
            public final void LJIILIIL(LiveLocalLifeMessage message) {
                Intrinsics.checkNotNullParameter(message, "message");
                message.uniqueKey = this.h;
                C207611165u.LIZ(message);
            }

            @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void onContextAttached(Context context) {
                Integer num;
                ILiveService liveService;
                ILiveLocalLifeService iLiveLocalLifeService;
                Intrinsics.checkNotNullParameter(context, "context");
                super.onContextAttached(context);
                if ((context instanceof FragmentActivity) && (liveService = TTLiveService.getLiveService()) != null && (iLiveLocalLifeService = (ILiveLocalLifeService) liveService.liveLocalLifeService(ILiveLocalLifeService.class)) != null) {
                    iLiveLocalLifeService.injectLiveLifeInfoHandler((FragmentActivity) context, new InterfaceC921080Zy3() { // from class: X.1GcD
                        @Override // X.InterfaceC921080Zy3
                        public final Map<String, String> LIZ() {
                            LiveLocalLifeRoomInfo liveLocalLifeRoomInfoLIZLLL = C2340481Gcl.LIZLLL(this.LIZ.h);
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            String lifeInitialInfoWithoutDefault = liveLocalLifeRoomInfoLIZLLL.getLifeInitialInfoWithoutDefault();
                            if (lifeInitialInfoWithoutDefault != null) {
                                linkedHashMap.put("life_initial_info", lifeInitialInfoWithoutDefault);
                            }
                            linkedHashMap.putAll(liveLocalLifeRoomInfoLIZLLL.getLiveSDKLogExtra());
                            return linkedHashMap;
                        }
                    });
                }
                try {
                    num = (Integer) LiveLifeSaaSUtil.LJII(Integer.TYPE, 0, "live_life_gecko_load");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.l.ex.liv346", "gva", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (num != null) {
                    if (num.intValue() == 1) {
                        if (!((InterfaceC1533830puM) LiveLifeSaaSUtil.LJIIIZ.getValue()).LJI()) {
                            OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
                            optionCheckUpdateParams.setChannelUpdatePriority(3);
                            Task.call(new ACallableS401S0100000_14(optionCheckUpdateParams, 8));
                        }
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(roomId, uniqueKey);
                Intrinsics.checkNotNullParameter(roomId, "roomId");
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            }
        }, new AbstractC2340251GcO(roomId, uniqueKey) { // from class: X.1Gc4
            @Override // X.AbstractC2340251GcO
            public final void LJIILIIL(LiveLocalLifeMessage message) throws JSONException {
                C2341851Gey c2341851Gey;
                C968550bCc c968550bCcLIZJ;
                List<String> listLIZ;
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(message, "message");
                int i = message.type;
                if (i != 7) {
                    if (i == 9) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        JSONObject jSONObject = new JSONObject();
                        C2341851Gey c2341851Gey2 = message.messageBody;
                        if (c2341851Gey2 != null) {
                            numValueOf = Integer.valueOf(c2341851Gey2.LJFF());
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
                String secUid = HostServiceUtilsKt.LJI().getSecUid();
                boolean z = false;
                if (!TextUtils.isEmpty(secUid) && (c2341851Gey = message.messageBody) != null && (c968550bCcLIZJ = c2341851Gey.LIZJ()) != null && (listLIZ = c968550bCcLIZJ.LIZ()) != null && listLIZ.contains(secUid)) {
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
        }, new C2341351GeA(roomId, uniqueKey));
        C2343681Ghv c2343681GhvLJFF = C2342301Gfh.LJFF();
        if (c2343681GhvLJFF == null || c2343681GhvLJFF.LJI() != 1) {
            listMutableListOf.add(new C2340081Gc7(roomId, uniqueKey));
        }
        if (C5821028q.LIZ()) {
            listMutableListOf.add(new AbstractC2340251GcO(roomId, uniqueKey) { // from class: X.1GcQ
                @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
                public final void onExitRoom() {
                    ILiveMergeRoomController.DefaultImpls.onExitRoom(this);
                    C2322351Foc.LIZ("exit_room", null);
                    C2322351Foc.LIZ = null;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(roomId, uniqueKey);
                    Intrinsics.checkNotNullParameter(roomId, "roomId");
                    Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
                    C2322351Foc.LIZ = new C2322361Fod(roomId);
                }
            });
        }
        if (C5823028s.LIZ()) {
            C2322351Foc.LIZ("life_icon_opt", null);
            listMutableListOf.add(new AbstractC2340251GcO(roomId, uniqueKey) { // from class: X.1GdC
                public LiveLocalLifeIconButton i;

                @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
                public final void onDestroy() {
                    ILiveMergeRoomController.DefaultImpls.onDestroy(this);
                    LiveLocalLifeIconButton liveLocalLifeIconButton = this.i;
                    if (liveLocalLifeIconButton != null) {
                        liveLocalLifeIconButton.d = false;
                        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(liveLocalLifeIconButton.c);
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
                        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(liveLocalLifeIconButton.c);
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
                    C2322351Foc.LIZ("life_icon_new_instance", null);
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
                        if (liveLocalLifeIconButton2 != null && !liveLocalLifeIconButton2.f8001m && LJIIL() && (liveLocalLifeIconButton = this.i) != null) {
                            InterfaceC2344361Gj1 handler = LJIIJ();
                            Intrinsics.checkNotNullParameter(handler, "handler");
                            liveLocalLifeIconButton.f8001m = true;
                            C2322351Foc.LIZ("life_icon_add_check", null);
                            handler.LJI(NewToolbarButtonConstants.LifeGroupon.LJ, new ToolbarComponentCheckInterface() { // from class: X.1Gd5
                                /* JADX WARN: Removed duplicated region for block: B:103:0x01d1 A[PHI: r12
                                  0x01d1: PHI (r12v2 long) = (r12v1 long), (r12v4 long), (r12v4 long) binds: [B:101:0x01ce, B:63:0x0165, B:65:0x016b] A[DONT_GENERATE, DONT_INLINE]] */
                                /* JADX WARN: Removed duplicated region for block: B:69:0x0175  */
                                @Override // com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final boolean LIZ(com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface r18, kotlin.jvm.functions.Function0<kotlin.Unit> r19, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r20) {
                                    /*
                                        Method dump skipped, instructions count: 575
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.C2340681Gd5.LIZ(com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1):boolean");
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
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(141));
        this.l = -1L;
        this.f8002m = new LinkedHashMap();
    }
}
