package com.ss.android.ugc.aweme.live.feedpage;

import X.AbstractC938810aQe;
import X.C0AGR;
import X.C1293420jeb;
import X.C1DG2;
import X.C2257221DGj;
import X.C2487609iB;
import X.C275710AkY;
import X.C938420aQ1;
import X.C938550aQE;
import X.C938560aQF;
import X.C938620aQL;
import X.C938630aQM;
import X.C938640aQN;
import X.C938660aQP;
import X.C938670aQQ;
import X.C938750aQY;
import X.C938820aQf;
import X.InterfaceC202425142i;
import X.InterfaceC2257751DIk;
import X.InterfaceC912590ZkM;
import X.InterfaceC938570aQG;
import X.InterfaceC938610aQK;
import X.InterfaceC938700aQT;
import X.InterfaceC938730aQW;
import X.InterfaceC938760aQZ;
import X.InterfaceC944980aab;
import Y.AConsumerS109S0100000_22;
import Y.AFunctionS455S0100000_22;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.ICheckLiveCallBack;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.message.LiveStatusPushEvent;
import com.bytedance.android.livesdkapi.depend.message.RoomFeatureMessage;
import com.bytedance.android.livesdkapi.depend.message.SubscribeRequest;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.ws.LiveWsConnectState;
import com.bytedance.android.livesdkapi.ws.LiveWsMessage;
import com.bytedance.android.livesdkapi.ws.host.LiveHostWsMessageBridge;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.experiment.LiveMultiDeviceExperiment;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.api.LivePartialRefreshApi;
import com.ss.android.ugc.aweme.live.base.ICheckLiveStateService;
import com.ss.android.ugc.aweme.live.feedpage.CheckLiveStateService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.ugc.live.sdk.platform.MessagePlatform;
import com.ss.ugc.live.sdk.platform.bytelink.data.idl.TenantPublishers;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS21S2200000_22;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class CheckLiveStateService implements ICheckLiveStateService, InterfaceC938760aQZ {
    public static final String E = CheckLiveStateService.class.getSimpleName();
    public static final C938750aQY F = new AbstractC938810aQe<CheckLiveStateService>() { // from class: X.0aQY
        @Override // X.AbstractC938810aQe
        public final CheckLiveStateService LIZ() {
            return new CheckLiveStateService();
        }
    };
    public final C938620aQL A;
    public final C938640aQN B;
    public final C938630aQM C;
    public final C938670aQQ D;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public volatile boolean h;
    public volatile boolean i;
    public Map<String, ICheckLiveCallBack> l;

    /* renamed from: m, reason: collision with root package name */
    public Map<String, InterfaceC938610aQK> f11023m;
    public Map<String, InterfaceC938700aQT> n;
    public Map<String, InterfaceC938570aQG> o;
    public Map<String, InterfaceC938730aQW> p;
    public Disposable q;
    public final LiveStateApi z;
    public final int a = 33554526;
    public final int b = 33554540;
    public final int c = 33554797;
    public String j = "";
    public String k = "";
    public final int r = 9;
    public final Lazy s = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(920));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11024t = LazyKt__LazyJVMKt.lazy((CheckLiveStateService$userId$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.live.feedpage.CheckLiveStateService$userId$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            long jLongValue;
            User curUser;
            String uid;
            Long longOrNull;
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            if (iAccountUserServiceUserService != null && (curUser = iAccountUserServiceUserService.getCurUser()) != null && (uid = curUser.getUid()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uid)) != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            return Long.valueOf(jLongValue);
        }
    });
    public final Lazy u = LazyKt__LazyJVMKt.lazy((CheckLiveStateService$deviceId$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.live.feedpage.CheckLiveStateService$deviceId$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            long jLongValue;
            Long longOrNull;
            String deviceId = DeviceRegisterManager.getDeviceId();
            if (deviceId != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(deviceId)) != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            return Long.valueOf(jLongValue);
        }
    });
    public final String v = "live_status_subscribe";
    public final String w = "json";
    public final Lazy x = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(228));
    public final Lazy y = LazyKt__LazyJVMKt.lazy((CheckLiveStateService$extend$2) new Function0<Map<String, String>>() { // from class: com.ss.android.ugc.aweme.live.feedpage.CheckLiveStateService$extend$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, String> invoke() {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("platform", "android");
            linkedHashMap.put("version", String.valueOf(AppContextManager.INSTANCE.getVersionCode()));
            return linkedHashMap;
        }
    });

    @Override // com.ss.android.ugc.aweme.live.base.ICheckLiveStateService
    public final String getScene() {
        return this.k;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostCheckLive
    public final void LLLLILI() {
        C2257221DGj.LIZIZ();
        InterfaceC202425142i interfaceC202425142iLIZ = MessagePlatform.LIZ();
        if (interfaceC202425142iLIZ != null) {
            interfaceC202425142iLIZ.LJFF("live_status");
        }
    }

    public static String LJ() {
        String str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.live.feedpage.CheckLiveStateService$requestTag$requestTag$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }).second;
        Intrinsics.checkNotNull(str);
        return str;
    }

    /* JADX WARN: Type inference failed for: r0v32, types: [X.0aQL] */
    /* JADX WARN: Type inference failed for: r0v33, types: [X.0aQN] */
    /* JADX WARN: Type inference failed for: r0v34, types: [X.0aQM] */
    /* JADX WARN: Type inference failed for: r0v35, types: [X.0aQQ] */
    public CheckLiveStateService() {
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(Live.getLiveDomain());
        this.z = (LiveStateApi) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(StringBuilderCache.release(sb)).build().create(LiveStateApi.class);
        this.A = new C1DG2() { // from class: X.0aQL
            @Override // X.C1DG2
            public final void LIZ(LiveWsMessage liveWsMessage) {
                ICheckLiveCallBack iCheckLiveCallBack;
                ICheckLiveCallBack iCheckLiveCallBack2;
                LiveStatusPushEvent liveStatusPushEvent;
                Map<String, ICheckLiveCallBack> map;
                ICheckLiveCallBack iCheckLiveCallBack3;
                InterfaceC938610aQK interfaceC938610aQK;
                ICheckLiveCallBack iCheckLiveCallBack4;
                Intrinsics.checkNotNullParameter(liveWsMessage, "liveWsMessage");
                int i = liveWsMessage.c;
                CheckLiveStateService checkLiveStateService = this.a;
                if (i == checkLiveStateService.a) {
                    ILiveService liveService = TTLiveService.getLiveService();
                    if (liveService != null && (liveStatusPushEvent = (LiveStatusPushEvent) liveService.parseLiveStatusPushEvent(liveWsMessage.LIZ(), LiveStatusPushEvent.class)) != null) {
                        CheckLiveStateService checkLiveStateService2 = this.a;
                        Map<String, ICheckLiveCallBack> map2 = checkLiveStateService2.l;
                        if (map2 != null && (iCheckLiveCallBack4 = (ICheckLiveCallBack) ((LinkedHashMap) map2).get(checkLiveStateService2.j)) != null) {
                            iCheckLiveCallBack4.LIZ(2, liveStatusPushEvent);
                        }
                        Map<String, InterfaceC938610aQK> map3 = checkLiveStateService2.f11023m;
                        if (map3 != null && (interfaceC938610aQK = (InterfaceC938610aQK) ((LinkedHashMap) map3).get(checkLiveStateService2.j)) != null) {
                            interfaceC938610aQK.LIZ(liveStatusPushEvent);
                        }
                        if (Intrinsics.areEqual(checkLiveStateService2.j, "homepage_follow") && (map = checkLiveStateService2.l) != null && (iCheckLiveCallBack3 = (ICheckLiveCallBack) ((LinkedHashMap) map).get("sky_light")) != null) {
                            iCheckLiveCallBack3.LIZ(2, liveStatusPushEvent);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i == checkLiveStateService.b) {
                    LiveStatusPushEvent liveStatusPushEvent2 = new LiveStatusPushEvent();
                    liveStatusPushEvent2.b = ICheckLiveStateService.LiveState.SERVICE_PUSH.getValue();
                    CheckLiveStateService checkLiveStateService3 = this.a;
                    Map<String, ICheckLiveCallBack> map4 = checkLiveStateService3.l;
                    if (map4 == null || (iCheckLiveCallBack2 = (ICheckLiveCallBack) ((LinkedHashMap) map4).get(checkLiveStateService3.j)) == null) {
                        return;
                    }
                    iCheckLiveCallBack2.LIZ(2, liveStatusPushEvent2);
                    return;
                }
                if (i != checkLiveStateService.c) {
                    return;
                }
                LiveStatusPushEvent liveStatusPushEvent3 = new LiveStatusPushEvent();
                if (Intrinsics.areEqual(liveWsMessage.g, "live_preview_info_update")) {
                    liveStatusPushEvent3.b = ICheckLiveStateService.LiveState.NOTRENDER.getValue();
                    byte[] bArrLIZ = liveWsMessage.LIZ();
                    Intrinsics.checkNotNullExpressionValue(bArrLIZ, "getPayload(...)");
                    liveStatusPushEvent3.d = MapsKt__MapsKt.mapOf(TuplesKt.to("event_name", "live_preview_info_update"), TuplesKt.to("event_payload", new String(bArrLIZ, Charsets.UTF_8)));
                }
                Map<String, ICheckLiveCallBack> map5 = this.a.l;
                if (map5 == null || (iCheckLiveCallBack = (ICheckLiveCallBack) ((LinkedHashMap) map5).get("homepage_hot")) == null) {
                    return;
                }
                iCheckLiveCallBack.LIZ(2, liveStatusPushEvent3);
            }

            @Override // X.C1DG2
            public void onReceiveConnectEvent(LiveWsConnectState liveWsConnectState, JSONObject jSONObject) {
                boolean z;
                CheckLiveStateService checkLiveStateService = this.a;
                if (liveWsConnectState == LiveWsConnectState.CONNECTED) {
                    z = true;
                } else {
                    z = false;
                }
                checkLiveStateService.e = z;
            }
        };
        this.B = new InterfaceC944980aab() { // from class: X.0aQN
            @Override // X.InterfaceC944980aab
            public final void LIZ(C938680aQR payload) {
                C0AG6 c0ag6;
                Map<String, InterfaceC938700aQT> map;
                InterfaceC938700aQT interfaceC938700aQT;
                Intrinsics.checkNotNullParameter(payload, "payload");
                Object obj = payload.LIZ;
                if ((obj instanceof C0AG6) && (c0ag6 = (C0AG6) obj) != null) {
                    if (c0ag6.c == null) {
                        c0ag6.c = 0;
                    }
                    Map<String, String> map2 = c0ag6.g;
                    if (map2 != null) {
                        map2.putAll(payload.LIZIZ);
                    }
                    CheckLiveStateService checkLiveStateService = this.LIZ;
                    Map<String, InterfaceC938700aQT> map3 = checkLiveStateService.n;
                    if (map3 != null) {
                        InterfaceC938700aQT interfaceC938700aQT2 = (InterfaceC938700aQT) ((LinkedHashMap) map3).get(checkLiveStateService.j);
                        if (interfaceC938700aQT2 != null) {
                            interfaceC938700aQT2.LIZ(c0ag6);
                        }
                    }
                    CheckLiveStateService checkLiveStateService2 = this.LIZ;
                    Map<String, InterfaceC938570aQG> map4 = checkLiveStateService2.o;
                    if (map4 != null) {
                        InterfaceC938570aQG interfaceC938570aQG = (InterfaceC938570aQG) ((LinkedHashMap) map4).get(checkLiveStateService2.j);
                        if (interfaceC938570aQG != null) {
                            interfaceC938570aQG.LIZ(c0ag6);
                        }
                    }
                    if (Intrinsics.areEqual(this.LIZ.j, "homepage_follow") && (map = this.LIZ.n) != null && (interfaceC938700aQT = (InterfaceC938700aQT) ((LinkedHashMap) map).get("sky_light")) != null) {
                        interfaceC938700aQT.LIZ(c0ag6);
                    }
                }
            }
        };
        this.C = new InterfaceC944980aab() { // from class: X.0aQM
            @Override // X.InterfaceC944980aab
            public final void LIZ(C938680aQR payload) {
                C2487609iB c2487609iB;
                long longOrNull;
                InterfaceC938700aQT interfaceC938700aQT;
                Intrinsics.checkNotNullParameter(payload, "payload");
                Object obj = payload.LIZ;
                if ((obj instanceof C2487609iB) && (c2487609iB = (C2487609iB) obj) != null) {
                    CheckLiveStateService checkLiveStateService = this.LIZ;
                    Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("event_name", "live_preview_info_update"), TuplesKt.to("event_payload", MapsKt__MapsKt.mapOf(TuplesKt.to("push_id", c2487609iB.b), TuplesKt.to("anchor_id", c2487609iB.c), TuplesKt.to("action", c2487609iB.d)).toString()));
                    C0AG6 c0ag6 = new C0AG6();
                    c0ag6.c = Integer.valueOf(ICheckLiveStateService.DistributionStatus.MULTI_DEVICE.getValue());
                    String str = c2487609iB.c;
                    if (str == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) == null) {
                        longOrNull = 0L;
                    }
                    c0ag6.a = longOrNull;
                    c0ag6.g = mapMutableMapOf;
                    Map<String, InterfaceC938700aQT> map = checkLiveStateService.n;
                    if (map != null && (interfaceC938700aQT = (InterfaceC938700aQT) ((LinkedHashMap) map).get("homepage_hot")) != null) {
                        interfaceC938700aQT.LIZ(c0ag6);
                    }
                }
            }
        };
        this.D = new InterfaceC944980aab() { // from class: X.0aQQ
            @Override // X.InterfaceC944980aab
            public final void LIZ(C938680aQR payload) {
                RoomFeatureMessage roomFeatureMessage;
                IFeatureService iFeatureService;
                InterfaceC912590ZkM featureManager;
                Intrinsics.checkNotNullParameter(payload, "payload");
                Object obj = payload.LIZ;
                if ((obj instanceof RoomFeatureMessage) && (roomFeatureMessage = (RoomFeatureMessage) obj) != null && (iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class)) != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
                    featureManager.LJIIIIZZ(String.valueOf(roomFeatureMessage.b), roomFeatureMessage.e);
                }
            }
        };
    }

    public final void LJFF(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.k = scene;
    }

    @Override // com.ss.android.ugc.aweme.live.base.ICheckLiveStateService
    public final void LLIIIL(String sceneType) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        Map<String, InterfaceC938730aQW> map = this.p;
        if (map != null) {
            map.remove(sceneType);
        }
    }

    @Override // X.InterfaceC938760aQZ
    public final void LIZIZ(C938560aQF callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (this.f11023m == null) {
            this.f11023m = new LinkedHashMap();
        }
        Map<String, InterfaceC938610aQK> map = this.f11023m;
        if (map != null) {
            map.put("personal_homepage", callBack);
        }
    }

    @Override // X.InterfaceC938760aQZ
    public final void LIZJ(C938550aQE listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.o == null) {
            this.o = new LinkedHashMap();
        }
        Map<String, InterfaceC938570aQG> map = this.o;
        if (map != null) {
            map.put("personal_homepage", listener);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostCheckLive, X.InterfaceC938760aQZ
    public final void LJJII(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Map<String, InterfaceC938700aQT> map = this.n;
        if (map != null) {
            map.remove(scene);
        }
        Map<String, InterfaceC938570aQG> map2 = this.o;
        if (map2 != null) {
            map2.remove(scene);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostCheckLive, X.InterfaceC938760aQZ
    public final void unRegisterCallback(String sceneType) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        Map<String, ICheckLiveCallBack> map = this.l;
        if (map != null) {
            map.remove(sceneType);
        }
        Map<String, InterfaceC938610aQK> map2 = this.f11023m;
        if (map2 != null) {
            map2.remove(sceneType);
        }
    }

    @Override // com.ss.android.ugc.aweme.live.base.ICheckLiveStateService
    public final void LJLJJL(final String requestRoomIds) {
        final String str = "tab_live";
        Intrinsics.checkNotNullParameter(requestRoomIds, "requestRoomIds");
        final int i = 4;
        this.z.xTabFeed(requestRoomIds, System.currentTimeMillis(), 0, "homepage_tablive-live_cell", 1, "homepage_tablive_live_cell", "loadmore", 1, false, 1, MapsKt__MapsKt.emptyMap(), "tablive").map(new AFunctionS455S0100000_22(AFLambdaS380S0000000_22.get$arr$(224), 16)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new Function1<FeedItemList, Unit>() { // from class: com.ss.android.ugc.aweme.live.feedpage.CheckLiveStateService$hotUpdateTabLive$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FeedItemList feedItemList) {
                InterfaceC938730aQW interfaceC938730aQW;
                FeedItemList feedItemList2 = feedItemList;
                Map<String, InterfaceC938730aQW> map = this.this$0.p;
                if (map != null && (interfaceC938730aQW = (InterfaceC938730aQW) ((LinkedHashMap) map).get("homepage_tablive_1_精选")) != null) {
                    interfaceC938730aQW.LIZ(str, i, requestRoomIds, feedItemList2);
                }
                return Unit.INSTANCE;
            }
        }, 225), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(225), 225));
    }

    @Override // com.ss.android.ugc.aweme.live.base.ICheckLiveStateService
    public final void LJIIJ(int i, long j) {
        LiveStateManagerV2 liveStateManagerV2LLLIILIL = LiveOuterService.LLLLLLIL().LLLIILIL();
        Intrinsics.checkNotNullExpressionValue(liveStateManagerV2LLLIILIL, "getLiveStateManagerV2(...)");
        liveStateManagerV2LLLIILIL.LJIIJ(i, j);
    }

    @Override // com.ss.android.ugc.aweme.live.base.ICheckLiveStateService
    public final void LLIIIJ(String sceneType, InterfaceC938730aQW callBack) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (this.p == null) {
            this.p = new LinkedHashMap();
        }
        Map<String, InterfaceC938730aQW> map = this.p;
        if (map != null) {
            map.put(sceneType, callBack);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostCheckLive
    public final void l0(String scene, InterfaceC938700aQT listener) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.n == null) {
            this.n = new LinkedHashMap();
        }
        Map<String, InterfaceC938700aQT> map = this.n;
        if (map != null) {
            map.put(scene, listener);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostCheckLive
    public final void registerCallback(String sceneType, ICheckLiveCallBack callBack) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (this.l == null) {
            this.l = new LinkedHashMap();
        }
        Map<String, ICheckLiveCallBack> map = this.l;
        if (map != null) {
            map.put(sceneType, callBack);
        }
    }

    @Override // com.ss.android.ugc.aweme.live.base.ICheckLiveStateService
    public final void LJLZ(String str, String str2) {
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            this.z.collectUnreadRequest(str, str2, LJ()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(221), 225), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(222), 225));
        }
    }

    @Override // com.ss.android.ugc.aweme.live.base.ICheckLiveStateService, X.InterfaceC938760aQZ
    public final void LJJIJIL(UserLiveStatus newStatus, User user) throws JSONException {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(newStatus, "newStatus");
        String strValueOf = String.valueOf(newStatus.LIZJ());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(strValueOf, newStatus.LIZ());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.fee9.che11", "refrobfeti", "org/json/JSONException", ProfileManager.VERSION);
        }
        this.z.getMultipleRoomByScene(strValueOf, "feed_new_struct", String.valueOf(newStatus.getLiveStatus()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), LJ()).map(new AFunctionS455S0100000_22(AFLambdaS377S0000000_19.get$arr$(392), 16)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS492S0200000_19(newStatus, user, 91), 225), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(227), 225));
    }

    @Override // com.bytedance.android.livehostapi.business.IHostCheckLive
    public final void V0(String sceneType, C938660aQP request) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        Intrinsics.checkNotNullParameter(request, "request");
        ((Map) this.y.getValue()).put(Scene.SCENE_SERVICE, sceneType);
        request.LIZ(((Number) this.s.getValue()).intValue());
        request.LJI(((Number) this.f11024t.getValue()).longValue());
        request.LIZIZ(((Number) this.u.getValue()).longValue());
        request.LJFF();
        request.LJ(System.currentTimeMillis());
        request.LIZLLL((Map) this.y.getValue());
        this.z.reportMultiDeviceInfo(LJ(), request).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 597), 225), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(226), 225));
    }

    @Override // com.ss.android.ugc.aweme.live.base.ICheckLiveStateService
    public final void Z(long j, final String sceneType, final String awemeId) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        LivePartialRefreshApi livePartialRefreshApi = C1293420jeb.LIZ;
        C1293420jeb.LIZIZ(null, null, 1, "update_room", String.valueOf(j)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new Function1<FeedItemList, Unit>() { // from class: com.ss.android.ugc.aweme.live.feedpage.CheckLiveStateService$updateLiveCellRoomInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FeedItemList feedItemList) {
                FeedItemList feedItemList2 = feedItemList;
                Map<String, InterfaceC938730aQW> map = this.this$0.p;
                if (map != null) {
                    InterfaceC938730aQW interfaceC938730aQW = (InterfaceC938730aQW) ((LinkedHashMap) map).get(sceneType);
                    if (interfaceC938730aQW != null) {
                        interfaceC938730aQW.LIZ("update_refresh", 1, awemeId, feedItemList2);
                    }
                }
                return Unit.INSTANCE;
            }
        }, 225), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(228), 225));
    }

    @Override // com.bytedance.android.livehostapi.business.IHostCheckLive, X.InterfaceC938760aQZ
    public final void LIZLLL(String scene, TenantPublishers publishers, InterfaceC2257751DIk interfaceC2257751DIk) {
        IFeatureService iFeatureService;
        InterfaceC912590ZkM featureManager;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(publishers, "publishers");
        if (this.i) {
            return;
        }
        this.i = true;
        this.j = scene;
        C275710AkY c275710AkY = C275710AkY.LIZ;
        if (c275710AkY.getValue().LIZIZ() && (iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class)) != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            featureManager.LIZLLL();
        }
        if (!this.g) {
            this.g = true;
            C2257221DGj.LIZIZ();
            InterfaceC202425142i interfaceC202425142iLIZ = MessagePlatform.LIZ();
            if (interfaceC202425142iLIZ != null) {
                interfaceC202425142iLIZ.LJII("WebcastDistributionStatusMessage", this.B);
            }
            if (((C938420aQ1) LiveMultiDeviceExperiment.LIZIZ.getValue()).LIZIZ()) {
                C938820aQf.LIZ("WebcastExperiencePreviewInfoActionMessage", C2487609iB.class);
                C2257221DGj.LIZIZ();
                InterfaceC202425142i interfaceC202425142iLIZ2 = MessagePlatform.LIZ();
                if (interfaceC202425142iLIZ2 != null) {
                    interfaceC202425142iLIZ2.LJII("WebcastExperiencePreviewInfoActionMessage", this.C);
                }
            }
            if (c275710AkY.getValue().LIZIZ()) {
                C938820aQf.LIZ("WebcastRoomFeatureMessage", RoomFeatureMessage.class);
                C2257221DGj.LIZIZ();
                InterfaceC202425142i interfaceC202425142iLIZ3 = MessagePlatform.LIZ();
                if (interfaceC202425142iLIZ3 != null) {
                    interfaceC202425142iLIZ3.LJII("WebcastRoomFeatureMessage", this.D);
                }
            }
        }
        C2257221DGj.LIZIZ();
        InterfaceC202425142i interfaceC202425142iLIZ4 = MessagePlatform.LIZ();
        if (interfaceC202425142iLIZ4 != null) {
            interfaceC202425142iLIZ4.LIZLLL("live_status", publishers, interfaceC2257751DIk);
        }
        this.i = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0aQO] */
    @Override // com.bytedance.android.livehostapi.business.IHostCheckLive, X.InterfaceC938760aQZ
    public final void LJIILL(String sceneType, SubscribeRequest request, String source) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(source, "source");
        this.j = sceneType;
        if (!this.d) {
            this.d = true;
            LiveHostWsMessageBridge liveHostWsMessageBridgeLIZ = LiveHostWsMessageBridge.LIZ();
            C938620aQL c938620aQL = this.A;
            if (c938620aQL == null) {
                liveHostWsMessageBridgeLIZ.getClass();
            } else {
                liveHostWsMessageBridgeLIZ.LJFF.add(c938620aQL);
            }
        }
        if (this.h) {
            return;
        }
        this.h = true;
        List<C0AGR> list = request.a;
        if (list != null && !list.isEmpty()) {
            ?? r2 = new Object() { // from class: X.0aQO

                @SerializedName("product_id")
                public Integer LIZ;

                @SerializedName(Constants.APP_ID)
                public Integer LIZIZ;

                @SerializedName("user_id")
                public Long LIZJ;

                @SerializedName("device_id")
                public Long LIZLLL;

                @SerializedName("payload_type")
                public String LJ;

                @SerializedName("payload_encoding")
                public String LJFF;

                @SerializedName("payload")
                public String LJI;

                @SerializedName("extended")
                public Map<String, String> LJII;

                public final void LIZ(Integer num) {
                    this.LIZIZ = num;
                }

                public final void LIZIZ(Long l) {
                    this.LIZLLL = l;
                }

                public final void LIZJ(Map<String, String> map) {
                    this.LJII = map;
                }

                public final void LIZLLL(String str) {
                    this.LJI = str;
                }

                public final void LJ(String str) {
                    this.LJFF = str;
                }

                public final void LJFF(String str) {
                    this.LJ = str;
                }

                public final void LJI(Integer num) {
                    this.LIZ = num;
                }

                public final void LJII(Long l) {
                    this.LIZJ = l;
                }
            };
            String json = GsonProtectorUtils.toJson(GsonHelper.get(), request);
            json.toString();
            r2.LIZLLL(json);
            if (!TextUtils.equals(source, "force_http") && this.f) {
                ((Map) this.x.getValue()).put("no_subscribe", "true");
            } else {
                ((Map) this.x.getValue()).put("no_subscribe", "false");
            }
            ((Map) this.x.getValue()).put("http_downgrade_src", source);
            r2.LJI(Integer.valueOf(this.r));
            r2.LIZ(Integer.valueOf(((Number) this.s.getValue()).intValue()));
            r2.LJII(Long.valueOf(((Number) this.f11024t.getValue()).longValue()));
            r2.LIZIZ(Long.valueOf(((Number) this.u.getValue()).longValue()));
            r2.LJFF(this.v);
            r2.LJ(this.w);
            r2.LIZJ((Map) this.x.getValue());
            this.z.reportSubscribeInfo(LJ(), r2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS21S2200000_22(this, source, sceneType, request, 0), 225), new AConsumerS109S0100000_22((Function1) new ALambdaS21S2200000_22(this, source, sceneType, request, 1), 225));
        }
    }

    @Override // com.ss.android.ugc.aweme.live.base.ICheckLiveStateService
    public final void LJJJJZ(final int i, final String triggerReason, final String requestRoomIds, final String scene) {
        Intrinsics.checkNotNullParameter(triggerReason, "triggerReason");
        Intrinsics.checkNotNullParameter(requestRoomIds, "requestRoomIds");
        Intrinsics.checkNotNullParameter(scene, "scene");
        C1293420jeb.LIZIZ(null, requestRoomIds, 0, triggerReason, null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new Function1<FeedItemList, Unit>() { // from class: com.ss.android.ugc.aweme.live.feedpage.CheckLiveStateService$hotUpdate$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FeedItemList feedItemList) {
                FeedItemList feedItemList2 = feedItemList;
                Map<String, InterfaceC938730aQW> map = this.this$0.p;
                if (map != null) {
                    InterfaceC938730aQW interfaceC938730aQW = (InterfaceC938730aQW) ((LinkedHashMap) map).get(scene);
                    if (interfaceC938730aQW != null) {
                        interfaceC938730aQW.LIZ(triggerReason, i, requestRoomIds, feedItemList2);
                    }
                }
                return Unit.INSTANCE;
            }
        }, 225), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(223), 225));
    }

    @Override // com.ss.android.ugc.aweme.live.base.ICheckLiveStateService, X.InterfaceC938760aQZ
    public final Disposable LJJIIZI(String uid, int i, String adType, String isWhiteAd, String str, String str2, Function1 onSuccess, Function1 onError) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(adType, "adType");
        Intrinsics.checkNotNullParameter(isWhiteAd, "isWhiteAd");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        String strLJ = LJ();
        LiveStateManagerV2 liveStateManagerV2LLLIILIL = LiveOuterService.LLLLLLIL().LLLIILIL();
        Intrinsics.checkNotNullExpressionValue(liveStateManagerV2LLLIILIL, "getLiveStateManagerV2(...)");
        return liveStateManagerV2LLLIILIL.LJIIJJI(uid, i, adType, isWhiteAd, str, strLJ, str2, onSuccess, onError);
    }
}
