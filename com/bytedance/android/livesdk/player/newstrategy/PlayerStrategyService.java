package com.bytedance.android.livesdk.player.newstrategy;

import X.C04SF;
import X.C04YG;
import X.C080R;
import X.C0ZLD;
import X.C0ZP4;
import X.C0ZW9;
import X.C0ZWD;
import X.C0ZWH;
import X.C0ZWO;
import X.C0ZWP;
import X.C0ZWR;
import X.C0ZWT;
import X.C0ZWX;
import X.C0ZWY;
import X.C0ZWZ;
import X.C0ZX6;
import X.C1631590sS2;
import X.C442650HHg;
import X.C905130ZWa;
import X.C905210ZWi;
import X.C905340ZWv;
import X.C906820Zb3;
import X.C907760ZcZ;
import X.C907770Zca;
import X.C940140aSn;
import X.InterfaceC1162204Zt;
import X.InterfaceC905240ZWl;
import X.InterfaceC912590ZkM;
import X.InterfaceC948620agT;
import Y.AConsumerS109S0100000_22;
import Y.AConsumerS90S0100000_2;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.State;
import com.bytedance.android.livesdk.player.effect.LivePlayerEffectModelProvider;
import com.bytedance.android.livesdkapi.GlobalRoomCache;
import com.bytedance.android.livesdkapi.IPlayerStrategyService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveRoomMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.model.LiveUnifyBoxConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.memoryx.StringBuilderCache;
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
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class PlayerStrategyService implements IPlayerStrategyService {
    public volatile boolean haveInit;
    public final Lazy playerEventCallback$delegate;
    public final Map<String, InterfaceC905240ZWl> pullStreamNodePool;
    public final Lazy unifyBoxConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(561));
    public final Lazy enableVqscoreLog$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(557));
    public final Lazy enableAudioMetricsLog$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(556));

    @Override // com.bytedance.android.livesdkapi.IPlayerStrategyService
    public boolean haveInit() {
        return this.haveInit;
    }

    private final C0ZWP getPlayerEventCallback() {
        return (C0ZWP) this.playerEventCallback$delegate.getValue();
    }

    private final LiveUnifyBoxConfig getUnifyBoxConfig() {
        return (LiveUnifyBoxConfig) this.unifyBoxConfig$delegate.getValue();
    }

    public final boolean getEnableAudioMetricsLog() {
        return ((Boolean) this.enableAudioMetricsLog$delegate.getValue()).booleanValue();
    }

    public final boolean getEnableVqscoreLog() {
        return ((Boolean) this.enableVqscoreLog$delegate.getValue()).booleanValue();
    }

    private final void init() {
        InterfaceC905240ZWl interfaceC905240ZWl;
        List<String> pullStreamNodes = getUnifyBoxConfig().getPullStreamNodes();
        if (pullStreamNodes != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : pullStreamNodes) {
                Map<String, InterfaceC905240ZWl> map = this.pullStreamNodePool;
                if (map != null && (interfaceC905240ZWl = map.get(obj)) != null) {
                    arrayList.add(interfaceC905240ZWl);
                }
            }
            ((ArrayList) C0ZWR.LIZ).add(new C0ZWO() { // from class: X.0ZWC
                @Override // X.C0ZWO
                public final void LIZ(C0ZWK params, C0ZWQ result) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(result, "result");
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    GlobalRoomCache globalRoomCache = GlobalRoomCache.INSTANCE;
                    long j = params.LJ;
                    globalRoomCache.getClass();
                    IRoom iRoomLIZ = GlobalRoomCache.LIZ(j);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getRoomById ");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    ALogger.i("StartUpInterceptor", StringBuilderCache.release(sb));
                    IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                    if (iFeatureService != null) {
                        if (iRoomLIZ != null) {
                            iFeatureService.unifyHandleRoom(iRoomLIZ);
                            iFeatureService.getFeatureManager().LJIILL("no_room", Boolean.FALSE, FeatureType.MONITOR);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("handle success ");
                            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                            ALogger.i("StartUpInterceptor", StringBuilderCache.release(sb2));
                        } else {
                            iFeatureService.getFeatureManager().LJIILL("no_room", Boolean.TRUE, FeatureType.MONITOR);
                            ALogger.i("StartUpInterceptor", "no room");
                        }
                        InterfaceC912590ZkM featureManager = iFeatureService.getFeatureManager();
                        String str = params.LIZJ;
                        FeatureType featureType = FeatureType.MONITOR;
                        featureManager.LJIILL("create_scene", str, featureType);
                        iFeatureService.getFeatureManager().LJIILL("use_scene", params.LIZLLL, featureType);
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("cost time:");
                    sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    ALogger.i("StartUpInterceptor", StringBuilderCache.release(sb3));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("params: roomId:");
                    sb4.append(params.LJ);
                    sb4.append(",createScene:");
                    sb4.append(params.LIZJ);
                    sb4.append(",useScene:");
                    sb4.append(params.LIZLLL);
                    ALogger.i("StartUpInterceptor", StringBuilderCache.release(sb4));
                }
            });
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((ArrayList) C0ZWR.LIZ).add(((InterfaceC905240ZWl) it.next()).create());
            }
            ((ArrayList) C0ZWR.LIZ).add(new C0ZWO() { // from class: X.0ZWc
                @Override // X.C0ZWO
                public final void LIZ(C0ZWK params, C0ZWQ result) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(result, "result");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("result: ");
                    sb.append(result);
                    ALogger.i("FinishInterceptor", StringBuilderCache.release(sb));
                }
            });
        }
    }

    @Override // com.bytedance.android.livesdkapi.IPlayerStrategyService
    public void start() {
        if (this.haveInit) {
            return;
        }
        this.haveInit = true;
        if (getUnifyBoxConfig().getEnable()) {
            init();
            LivePlayer.playerService().registerPlayerEventObserver(getPlayerEventCallback());
            LiveUnifyBoxConfig.Companion.setUnifyServiceInit(true);
        }
        LivePlayer.playerService().registerLivePlayerFeature(new C0ZX6() { // from class: X.0ZWb
            @Override // X.C0ZX6
            public final <T> Object getFeature(String key, T t2) {
                InterfaceC912590ZkM featureManager;
                Intrinsics.checkNotNullParameter(key, "key");
                IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
                    return featureManager.getFeature(key, t2);
                }
                return null;
            }
        });
        LivePlayer.playerService().registerPlayerEventObserver(new ILivePlayerEventObserver() { // from class: com.bytedance.android.livesdk.player.newstrategy.PlayerStrategyService.start.2
            public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(560));
            public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(559));

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void LIZJ(ILivePlayerClient player) {
                Intrinsics.checkNotNullParameter(player, "player");
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void onStallEnd() {
                ILivePlayerEventObserver.DefaultImpls.onStallEnd(this);
                if (C080R.LIZ.getValue().booleanValue()) {
                    C04SF.LIZJ = Observable.timer(100L, TimeUnit.MILLISECONDS).observeOn(Schedulers.computation()).subscribe(new AConsumerS90S0100000_2((Function1) AFLambdaS354S0000000_2.get$arr$(86), 75));
                }
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void onRelease() {
                InterfaceC912590ZkM featureManager;
                if (C080R.LIZ.getValue().booleanValue()) {
                    C04SF.LIZ(true);
                    ((ArrayList) C04SF.LIZ).clear();
                    C04SF.LIZLLL = 0L;
                    Disposable disposable = C04SF.LIZIZ;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                    if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
                        featureManager.LJIILL("player_stall_duration", 0, FeatureType.MONITOR);
                    }
                }
                Disposable disposable2 = C907760ZcZ.LIZ;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                Disposable disposable3 = C907760ZcZ.LIZIZ;
                if (disposable3 != null) {
                    disposable3.dispose();
                }
                C907760ZcZ.LIZJ = false;
                C907760ZcZ.LIZLLL = "";
                C907760ZcZ.LJ = false;
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void onStallStart() {
                InterfaceC912590ZkM featureManager;
                ILivePlayerEventObserver.DefaultImpls.onStallStart(this);
                if (C080R.LIZ.getValue().booleanValue()) {
                    Disposable disposable = C04SF.LIZJ;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    List<Long> list = C04SF.LIZ;
                    ((ArrayList) list).add(Long.valueOf(jCurrentTimeMillis));
                    if (C04SF.LIZLLL == 0) {
                        C04SF.LIZLLL = System.currentTimeMillis();
                    }
                    C04SF.LIZIZ = C1631590sS2.LIZLLL(1L, TimeUnit.SECONDS).observeOn(Schedulers.computation()).subscribe(new AConsumerS90S0100000_2((Function1) AFLambdaS354S0000000_2.get$arr$(87), 75));
                    IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                    if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
                        featureManager.LJIILL("stall_counter", list, FeatureType.DYNAMIC);
                    }
                }
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void onStreamTrafficOverUsed(ILivePlayerClient iLivePlayerClient) {
                ILivePlayerEventObserver.DefaultImpls.onStreamTrafficOverUsed(this, iLivePlayerClient);
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void LIZLLL(LivePlayerClient player) {
                Intrinsics.checkNotNullParameter(player, "player");
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void LIZIZ(State curState) {
                Intrinsics.checkNotNullParameter(curState, "curState");
                C907760ZcZ.LIZ();
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void onStreamPreparePlay(ILivePlayerClient iLivePlayerClient, LiveRequest liveRequest) {
                ILivePlayerEventObserver.DefaultImpls.onStreamPreparePlay(this, iLivePlayerClient, liveRequest);
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x007a  */
            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJ(final com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r8, final org.json.JSONObject r9) {
                /*
                    r7 = this;
                    java.lang.String r0 = "player"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    java.lang.String r0 = "message"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    com.bytedance.android.livesdk.player.newstrategy.PlayerStrategyService r0 = com.bytedance.android.livesdk.player.newstrategy.PlayerStrategyService.this
                    boolean r0 = r0.getEnableVqscoreLog()
                    if (r0 != 0) goto L1a
                    com.bytedance.android.livesdk.player.newstrategy.PlayerStrategyService r0 = com.bytedance.android.livesdk.player.newstrategy.PlayerStrategyService.this
                    boolean r0 = r0.getEnableAudioMetricsLog()
                    if (r0 == 0) goto L66
                L1a:
                    java.lang.String r0 = "event_key"
                    java.lang.Object r6 = r9.opt(r0)
                    com.bytedance.android.livesdk.player.newstrategy.PlayerStrategyService r0 = com.bytedance.android.livesdk.player.newstrategy.PlayerStrategyService.this
                    boolean r0 = r0.getEnableVqscoreLog()
                    r5 = 1
                    if (r0 == 0) goto L7a
                    java.lang.String r0 = "vqscore_report"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
                    if (r0 == 0) goto L7a
                    kotlin.Lazy r0 = r7.LIZ
                    java.lang.Object r2 = r0.getValue()
                    X.0Zcb r2 = (X.C907780Zcb) r2
                    r2.getClass()
                    long r3 = android.os.SystemClock.uptimeMillis()
                    long r0 = r2.LIZIZ
                    long r3 = r3 - r0
                    long r1 = r2.LIZ
                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    if (r0 <= 0) goto L7a
                    java.util.concurrent.ExecutorService r1 = com.bytedance.common.utility.concurrent.TTExecutors.getNormalExecutor()
                    X.0ZWM r0 = new X.0ZWM
                    r0.<init>()
                    r1.submit(r0)
                    kotlin.Lazy r0 = r7.LIZ
                    java.lang.Object r2 = r0.getValue()
                    X.0Zcb r2 = (X.C907780Zcb) r2
                    r2.getClass()
                    long r0 = android.os.SystemClock.uptimeMillis()
                    r2.LIZIZ = r0
                L66:
                    X.080M r0 = new com.bytedance.android.live.core.setting.SettingKey<java.lang.Boolean>() { // from class: X.080M
                        static {
                            /*
                                X.080M r0 = new X.080M
                                r0.<init>()
                                
                                // error: 0x0005: SPUT (r0 I:X.080M) X.080M.LIZ X.080M
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C080M.<clinit>():void");
                        }

                        {
                            /*
                                r3 = this;
                                java.lang.String r2 = "monitor feature 开关"
                                java.lang.Boolean r1 = java.lang.Boolean.FALSE
                                java.lang.String r0 = "live_player_monitor_feature"
                                r3.<init>(r0, r2, r1, r1)
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C080M.<init>():void");
                        }
                    }
                    java.lang.Object r0 = r0.getValue()
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 == 0) goto L79
                    com.bytedance.android.livesdk.player.newstrategy.PlayerStrategyService r0 = com.bytedance.android.livesdk.player.newstrategy.PlayerStrategyService.this
                    r0.handleMonitorLogForFeature(r8, r9)
                L79:
                    return
                L7a:
                    com.bytedance.android.livesdk.player.newstrategy.PlayerStrategyService r0 = com.bytedance.android.livesdk.player.newstrategy.PlayerStrategyService.this
                    boolean r0 = r0.getEnableAudioMetricsLog()
                    if (r0 == 0) goto L66
                    java.lang.String r0 = "playing"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
                    if (r0 == 0) goto L66
                    kotlin.Lazy r0 = r7.LIZIZ
                    java.lang.Object r2 = r0.getValue()
                    X.0Zcb r2 = (X.C907780Zcb) r2
                    r2.getClass()
                    long r3 = android.os.SystemClock.uptimeMillis()
                    long r0 = r2.LIZIZ
                    long r3 = r3 - r0
                    long r1 = r2.LIZ
                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    if (r0 <= 0) goto L66
                    java.lang.String r0 = "audiometric_info_before"
                    java.lang.Object r1 = r9.opt(r0)
                    boolean r0 = r1 instanceof org.json.JSONObject
                    if (r0 != 0) goto Lba
                    boolean r0 = r1 instanceof java.lang.String
                    if (r0 == 0) goto L66
                    java.lang.String r1 = (java.lang.String) r1
                    if (r1 == 0) goto L66
                    boolean r0 = X.C274870AjC.LIZJ(r1)
                    if (r0 != r5) goto L66
                Lba:
                    java.util.concurrent.ExecutorService r1 = com.bytedance.common.utility.concurrent.TTExecutors.getNormalExecutor()
                    X.0ZWN r0 = new X.0ZWN
                    r0.<init>()
                    r1.submit(r0)
                    kotlin.Lazy r0 = r7.LIZIZ
                    java.lang.Object r2 = r0.getValue()
                    X.0Zcb r2 = (X.C907780Zcb) r2
                    r2.getClass()
                    long r0 = android.os.SystemClock.uptimeMillis()
                    r2.LIZIZ = r0
                    goto L66
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.newstrategy.PlayerStrategyService.AnonymousClass2.LJ(com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient, org.json.JSONObject):void");
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v32, types: [T] */
            /* JADX WARN: Type inference failed for: r0v77 */
            /* JADX WARN: Type inference failed for: r0v80, types: [java.util.Map] */
            /* JADX WARN: Type inference failed for: r0v82 */
            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void LIZ(State curState, String currentResolution, C0ZP4 scene) throws NumberFormatException {
                String ownerUserIdString;
                int i;
                InterfaceC1162204Zt<Room> room;
                Room value;
                StreamUrl streamUrl;
                List<LiveCoreSDKData.Quality> qualityList;
                String string;
                InterfaceC1162204Zt<Room> room2;
                Room value2;
                LiveData factor$default;
                ?? r0;
                Intrinsics.checkNotNullParameter(curState, "curState");
                Intrinsics.checkNotNullParameter(currentResolution, "currentResolution");
                Intrinsics.checkNotNullParameter(scene, "scene");
                ILivePlayerEventObserver.DefaultImpls.LIZ(curState, currentResolution, scene);
                if (C907770Zca.LIZ.getValue().booleanValue() && !Intrinsics.areEqual(scene.LIZ(), "in_app_in_room_float_window") && currentResolution.length() != 0 && !Intrinsics.areEqual(currentResolution, "ao") && (curState instanceof State.Background)) {
                    ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
                    if (((currentClient != null && currentClient.isPlaying()) || !C0ZLD.LIZ.getValue().booleanValue()) && !C907760ZcZ.LIZJ) {
                        C907760ZcZ.LIZJ = true;
                        Room currentRoom = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
                        if (currentRoom == null || (ownerUserIdString = currentRoom.getOwnerUserIdString()) == null) {
                            ownerUserIdString = "0";
                        }
                        if (!UserIdCompat.Companion.compareEqual(ownerUserIdString, ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr()) && LiveFlavorUtils.isDouyin) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
                            if (iStrategyService != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "background_resolution_data", linkedHashMap, false, false, 12, null)) != null && (r0 = (Map) factor$default.getValue()) != 0) {
                                linkedHashMap = r0;
                            }
                            Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            Object obj = linkedHashMap.get("sdkkey");
                            ?? r02 = obj;
                            if (obj == null) {
                                r02 = "default";
                            }
                            objectRef.element = r02;
                            String str = (String) linkedHashMap.get("delay");
                            if (str == null) {
                                str = "30";
                            }
                            Object obj2 = linkedHashMap.get("minienable");
                            if (obj2 == null) {
                                obj2 = "0";
                            }
                            String strRelease = (String) linkedHashMap.get("livemodes");
                            if (strRelease == null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(LiveRoomMode.Normal.getValue());
                                sb.append(',');
                                sb.append(LiveRoomMode.ThirdParty.getValue());
                                strRelease = StringBuilderCache.release(sb);
                            }
                            if (StringsKt__StringNumberConversionsKt.toIntOrNull(str) != null) {
                                i = Integer.parseInt(str);
                            } else {
                                i = 30;
                            }
                            String currentResolution2 = null;
                            if (strRelease != null) {
                                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                                if (roomContextLIZLLL == null || (room2 = roomContextLIZLLL.getRoom()) == null || (value2 = room2.getValue()) == null || (string = Long.valueOf(value2.getLiveRoomMode()).toString()) == null) {
                                    string = "";
                                }
                                if (!StringsKt__StringsKt.contains$default((CharSequence) strRelease, (CharSequence) string, false, 2, (Object) null)) {
                                    return;
                                }
                            }
                            if (Intrinsics.areEqual("default", objectRef.element)) {
                                return;
                            }
                            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                            if (roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null && (value = room.getValue()) != null && (streamUrl = value.getStreamUrl()) != null && (qualityList = streamUrl.getQualityList()) != null) {
                                Iterator it = qualityList.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    Object next = it.next();
                                    if (Intrinsics.areEqual(((LiveCoreSDKData.Quality) next).sdkKey, objectRef.element)) {
                                        if (next == null) {
                                            break;
                                        }
                                    }
                                }
                                if (!Intrinsics.areEqual(objectRef.element, "md")) {
                                    return;
                                }
                            } else if (!Intrinsics.areEqual(objectRef.element, "md") && !Intrinsics.areEqual(objectRef.element, "ao")) {
                                return;
                            }
                            if (Intrinsics.areEqual(objectRef.element, C907760ZcZ.LIZLLL)) {
                                return;
                            }
                            if (Intrinsics.areEqual(obj2, "0")) {
                                boolean z = C940140aSn.LIZ;
                                if (C940140aSn.LIZJ(C442650HHg.LIZ())) {
                                    return;
                                }
                            }
                            Disposable disposable = C907760ZcZ.LIZ;
                            if (disposable != null) {
                                disposable.dispose();
                            }
                            if (!C907760ZcZ.LIZJ) {
                                return;
                            }
                            Disposable disposable2 = C907760ZcZ.LIZIZ;
                            if (disposable2 != null) {
                                disposable2.dispose();
                            }
                            ILivePlayerClient currentClient2 = LivePlatformPlayerManager.getCurrentClient();
                            if (currentClient2 != null) {
                                currentResolution2 = currentClient2.getCurrentResolution();
                            }
                            C907760ZcZ.LIZLLL = String.valueOf(currentResolution2);
                            if (i == 0) {
                                if (!C907760ZcZ.LIZJ) {
                                    return;
                                }
                                ILivePlayerClient currentClient3 = LivePlatformPlayerManager.getCurrentClient();
                                if (currentClient3 != null) {
                                    currentClient3.switchResolution((String) objectRef.element);
                                }
                                C907760ZcZ.LJ = true;
                                return;
                            }
                            C907760ZcZ.LIZ = Observable.timer(i, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(objectRef, (Ref.ObjectRef<InterfaceC948620agT>) 253), 115));
                        }
                    }
                }
            }
        });
        LivePlayer.playerService().registerPlayerEventObserver(new ILivePlayerEventObserver() { // from class: X.0ZWW
            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void LIZJ(ILivePlayerClient player) {
                Intrinsics.checkNotNullParameter(player, "player");
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void onRelease() {
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void onStallEnd() {
                ILivePlayerEventObserver.DefaultImpls.onStallEnd(this);
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void onStallStart() {
                ILivePlayerEventObserver.DefaultImpls.onStallStart(this);
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void LIZIZ(State curState) {
                Intrinsics.checkNotNullParameter(curState, "curState");
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void LIZLLL(LivePlayerClient player) {
                Intrinsics.checkNotNullParameter(player, "player");
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void onStreamTrafficOverUsed(ILivePlayerClient iLivePlayerClient) {
                String strIdentifier;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStreamTrafficOverUsed,id:");
                if (iLivePlayerClient != null) {
                    strIdentifier = iLivePlayerClient.identifier();
                } else {
                    strIdentifier = null;
                }
                sb.append(strIdentifier);
                ALogger.i("LiveTrafficUtil", StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void LJ(ILivePlayerClient iLivePlayerClient, JSONObject jSONObject) {
                ILivePlayerEventObserver.DefaultImpls.LIZIZ(iLivePlayerClient, jSONObject);
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void onStreamPreparePlay(ILivePlayerClient iLivePlayerClient, LiveRequest liveRequest) {
                ILivePlayerEventObserver.DefaultImpls.onStreamPreparePlay(this, iLivePlayerClient, liveRequest);
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void LIZ(State state, String str, C0ZP4 c0zp4) {
                ILivePlayerEventObserver.DefaultImpls.LIZ(state, str, c0zp4);
            }
        });
        ILivePlatformPlayerService iLivePlatformPlayerService = (ILivePlatformPlayerService) ServiceManager.getService(ILivePlatformPlayerService.class);
        if (iLivePlatformPlayerService != null) {
            iLivePlatformPlayerService.LJJZZI();
            LivePlayerEffectModelProvider.LIZ.LIZIZ();
        }
    }

    public PlayerStrategyService() {
        if (!ServiceManager.LJFF(IPlayerStrategyService.class)) {
            ServiceManager.registerService(IPlayerStrategyService.class, this);
        }
        this.playerEventCallback$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(558));
        this.pullStreamNodePool = MapsKt__MapsKt.mapOf(TuplesKt.to("resolution", C0ZW9.LIZIZ), TuplesKt.to("qos_constraint", C0ZWZ.LIZ), TuplesKt.to("volume_balance", C906820Zb3.LIZJ), TuplesKt.to("resolution_new", C0ZWH.LIZ), TuplesKt.to("sr_config", C0ZWD.LIZ), TuplesKt.to("sp_state", C0ZWT.LIZ), TuplesKt.to("svc_stream", C0ZWX.LIZIZ), TuplesKt.to("p2p_suggest", C905130ZWa.LIZ), TuplesKt.to("player_speed_range", C0ZWY.LIZIZ), TuplesKt.to("audio_stereo", C905210ZWi.LIZLLL), TuplesKt.to("player_pre_processor", C905340ZWv.LIZIZ));
    }

    public final void handleMonitorLogForFeature(ILivePlayerClient iLivePlayerClient, JSONObject jSONObject) {
        InterfaceC912590ZkM featureManager;
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            featureManager.LJIILL("player_monitor_features", jSONObject, FeatureType.DYNAMIC);
        }
    }
}
