package com.bytedance.android.livesdk.player;

import O.O;
import X.C0ZNB;
import X.C0ZP4;
import X.C0ZR7;
import X.C0ZX6;
import X.C0ZXS;
import X.C0ZYJ;
import X.C0ZYL;
import X.C0ZYT;
import X.C0ZYY;
import X.C0ZZ2;
import X.C0ZZ9;
import X.C0ZZB;
import X.C0ZZC;
import X.C0ZZE;
import X.C0ZZF;
import X.C0ZZJ;
import X.C0ZZK;
import X.C0ZZL;
import X.C0ZZM;
import X.C0ZZQ;
import X.C0ZZT;
import X.C0ZZU;
import X.C442780HHt;
import X.C903470ZPq;
import X.C903530ZPw;
import X.C903750ZQs;
import X.C903820ZQz;
import X.C904910ZVe;
import X.C905380ZWz;
import X.C905490ZXk;
import X.C905620ZXx;
import X.C905890ZYy;
import X.C906060ZZp;
import X.C906100ZZt;
import X.C906540Zab;
import X.C906720Zat;
import X.C906880Zb9;
import X.C906910ZbC;
import X.C907160Zbb;
import X.C907620ZcL;
import X.C907650ZcO;
import X.InterfaceC1525505rO;
import X.InterfaceC282940AwD;
import X.InterfaceC442770HHs;
import X.InterfaceC902100ZKj;
import X.InterfaceC903910ZRi;
import X.InterfaceC904500ZTp;
import X.InterfaceC907450Zc4;
import X.InterfaceC908060Zd3;
import android.content.Context;
import android.os.Build;
import com.bytedance.android.live.player.api.ILivePlayerStatus;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.State;
import com.bytedance.android.livesdk.player.dns.DnsOptimizerImpl;
import com.bytedance.android.livesdk.player.monitor.LivePlayerVqosLogger;
import com.bytedance.android.livesdk.player.setting.LivePlayerConfigSettings;
import com.bytedance.android.livesdk.player.setting.SettingKeyUtils;
import com.bytedance.android.livesdk.player.utils.PlayerNetworkUtils;
import com.bytedance.android.livesdk.player.xlive.XLivePlayerView;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.model.PlayerApplogConfig;
import com.bytedance.android.livesdkapi.model.PlayerBlackScreenMonitorConfig;
import com.bytedance.android.livesdkapi.model.PlayerConfig;
import com.bytedance.android.livesdkapi.model.PlayerFeatureConfig;
import com.bytedance.android.livesdkapi.model.PlayerModularizationConfig;
import com.bytedance.android.livesdkapi.model.PlayerMonitorConfig;
import com.bytedance.android.livesdkapi.model.PlayerOptimizeConfig;
import com.bytedance.android.livesdkapi.model.PlayerPrePrepareConfig;
import com.bytedance.android.livesdkapi.model.PlayerShareConfig;
import com.bytedance.android.livesdkapi.model.PlayerSpmLoggerConfig;
import com.bytedance.android.livesdkapi.model.PlayerSurfaceRenderConfig;
import com.bytedance.android.livesdkapi.model.PlayerTrafficMonitorConfig;
import com.bytedance.android.livesdkapi.model.PlayerVrConfig;
import com.bytedance.android.livesdkapi.model.SurfaceViewSmoothConfig;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerReadOnlyContext;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.view.SurfaceRenderView;
import com.bytedance.android.livesdkapi.view.TextureRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LivePlayerService implements ILivePlayerService {
    public static final LivePlayerService INSTANCE;
    public static final ConcurrentHashMap<String, C0ZZE> clientPool;
    public static final DefaultPlayerBaseHostService defaultBaseHostService;
    public static final Lazy dnsOptimize$delegate;
    public static final CopyOnWriteArraySet<ILivePlayerEventObserver> eventObserver;
    public static final PlayerFeatureConfig featureConfig;
    public static boolean firstPlayer;
    public static volatile ILivePlayerHostService hostService;
    public static boolean interceptStream;
    public static C0ZX6 playerFeature;

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public InterfaceC904500ZTp featureManager() {
        return C0ZZF.LIZ;
    }

    public final CopyOnWriteArraySet<ILivePlayerEventObserver> getEventObserver() {
        return eventObserver;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public boolean getInterceptStream() {
        return interceptStream;
    }

    public final C0ZX6 getPlayerFeature() {
        return playerFeature;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public InterfaceC282940AwD getPreloadService() {
        return C905380ZWz.LIZ;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public ILivePlayerHostService hostService() {
        return hostService;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public C0ZZU ttVideoEnginePlayListener() {
        return C0ZZT.LIZ;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public InterfaceC907450Zc4 xlive() {
        return new InterfaceC907450Zc4() { // from class: X.0ZZD
            @Override // X.InterfaceC907450Zc4
            public final XLivePlayerView LIZ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new XLivePlayerView(context);
            }
        };
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public InterfaceC442770HHs dnsOptimizer() {
        return getDnsOptimize();
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public int getCacheClientSize() {
        return clientPool.size();
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public InterfaceC908060Zd3 vqosLogger() {
        Lazy<C906910ZbC> lazy = LivePlayerVqosLogger.LIZJ;
        return C0ZZB.LIZ();
    }

    private final void dynamicUpdateClientInPool() {
        eventObserver.add(new ILivePlayerEventObserver() { // from class: X.0ZZ8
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
            public final void onStreamTrafficOverUsed(ILivePlayerClient iLivePlayerClient) {
                ILivePlayerEventObserver.DefaultImpls.onStreamTrafficOverUsed(this, iLivePlayerClient);
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void LIZIZ(State curState) {
                Intrinsics.checkNotNullParameter(curState, "curState");
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void LIZLLL(LivePlayerClient player) {
                ILivePlayerClient iLivePlayerClient;
                Intrinsics.checkNotNullParameter(player, "player");
                ConcurrentHashMap<String, C0ZZE> concurrentHashMap = LivePlayerService.clientPool;
                C0ZZE c0zze = concurrentHashMap.get(player.identifier());
                if (c0zze != null && (iLivePlayerClient = c0zze.get()) != null && !Intrinsics.areEqual(iLivePlayerClient, player) && !iLivePlayerClient.isPlaying()) {
                    concurrentHashMap.put(player.identifier(), LivePlayerService.INSTANCE.createClientReference(player));
                }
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
    }

    private final DnsOptimizerImpl getDnsOptimize() {
        return (DnsOptimizerImpl) dnsOptimize$delegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public boolean isInit() {
        ILivePlayerHostService iLivePlayerHostService = hostService;
        if (iLivePlayerHostService != null && iLivePlayerHostService.context() != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public boolean playerStabilityOptEnable() {
        return ((Boolean) SettingKeyUtils.LIZLLL.getValue()).booleanValue();
    }

    static {
        LivePlayerService livePlayerService = new LivePlayerService();
        INSTANCE = livePlayerService;
        dnsOptimize$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(19));
        eventObserver = new CopyOnWriteArraySet<>();
        firstPlayer = true;
        clientPool = new ConcurrentHashMap<>();
        defaultBaseHostService = new DefaultPlayerBaseHostService();
        featureConfig = (PlayerFeatureConfig) livePlayerService.getConfig(PlayerFeatureConfig.class);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public List<WeakReference<ILivePlayerClient>> allPlayerClients() {
        ArrayList arrayList = new ArrayList();
        Collection<C0ZZE> collectionValues = clientPool.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ILivePlayerClient iLivePlayerClient = ((C0ZZE) it.next()).get();
            if (iLivePlayerClient != null) {
                arrayList.add(new WeakReference(iLivePlayerClient));
            }
        }
        return arrayList;
    }

    private final void clearMapNullClient() {
        ConcurrentHashMap<String, C0ZZE> concurrentHashMap = clientPool;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, C0ZZE> entry : concurrentHashMap.entrySet()) {
            if (entry.getValue().get() == null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = CollectionsKt___CollectionsKt.toList(linkedHashMap.keySet()).iterator();
        while (it.hasNext()) {
            clientPool.remove(it.next());
        }
    }

    public final List<ILivePlayerClient> getPlayingPlayer$live_player_impl_release() {
        Collection<C0ZZE> collectionValues = clientPool.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ILivePlayerClient iLivePlayerClient = ((C0ZZE) it.next()).get();
            if (iLivePlayerClient != null) {
                arrayList.add(iLivePlayerClient);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((ILivePlayerStatus) next).isPlaying()) {
                arrayList2.add(next);
            }
        }
        return CollectionsKt___CollectionsKt.toList(arrayList2);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public List<LivePlayerReadOnlyContext> stopAllWithShownClientContext() {
        if (!featureConfig.getEnableGlobalControl()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Set<Map.Entry<String, C0ZZE>> setEntrySet = clientPool.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            ILivePlayerClient iLivePlayerClient = ((C0ZZE) ((Map.Entry) it.next()).getValue()).get();
            if (iLivePlayerClient != null && iLivePlayerClient.isPlaying()) {
                iLivePlayerClient.stop();
                if (iLivePlayerClient.isRenderViewRealVisible()) {
                    arrayList.add(new LivePlayerReadOnlyContext(iLivePlayerClient));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("stopAllWithShownClientCode, client.hashcode: ");
                    sb.append(iLivePlayerClient.hashCode());
                    C0ZZ2.LIZJ("LivePlayerService", StringBuilderCache.release(sb));
                }
            }
        }
        return arrayList;
    }

    public final void setPlayerFeature(C0ZX6 c0zx6) {
        playerFeature = c0zx6;
    }

    private final boolean isInnerClient(C0ZP4 c0zp4) {
        return Intrinsics.areEqual(c0zp4, C0ZP4.LIZIZ);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public void registerLivePlayerFeature(C0ZX6 playerFeature2) {
        Intrinsics.checkNotNullParameter(playerFeature2, "playerFeature");
        playerFeature = playerFeature2;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public InterfaceC902100ZKj getPlayerLiveStatusController(AbsLivePlayerView playerView) {
        Intrinsics.checkNotNullParameter(playerView, "playerView");
        return new C0ZNB(playerView);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public void registerPlayerEventObserver(ILivePlayerEventObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        eventObserver.add(observer);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public void removePlayerEventObserver(ILivePlayerEventObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        eventObserver.remove(observer);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public void setInterceptStream(boolean z) {
        if (!featureConfig.getEnableGlobalControl()) {
            return;
        }
        interceptStream = z;
    }

    public final boolean clientIsPreviewUse(ILivePlayerClient iLivePlayerClient) {
        if (iLivePlayerClient == null) {
            return true;
        }
        return !isInnerClient(iLivePlayerClient.context().LIZJ);
    }

    public final C0ZZE createClientReference(final ILivePlayerClient iLivePlayerClient) {
        if (((PlayerModularizationConfig) getConfig(PlayerModularizationConfig.class)).getEnableV2()) {
            return new C0ZZE(iLivePlayerClient) { // from class: X.0ZZA
                public final WeakReference<ILivePlayerClient> LIZ;

                @Override // X.C0ZZE
                public final ILivePlayerClient get() {
                    return this.LIZ.get();
                }

                {
                    Intrinsics.checkNotNullParameter(iLivePlayerClient, "client");
                    this.LIZ = new WeakReference<>(iLivePlayerClient);
                }
            };
        }
        return new C0ZZC(iLivePlayerClient);
    }

    private final String createCacheKeyV1(C903750ZQs c903750ZQs) {
        if (StringsKt__StringsKt.contains$default((CharSequence) c903750ZQs.LIZIZ, (CharSequence) Constants.COLON_SEPARATOR, false, 2, (Object) null)) {
            return c903750ZQs.LIZIZ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c903750ZQs.LIZ.LIZ());
        sb.append(':');
        sb.append(c903750ZQs.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    private final String createCacheKeyV2(C903750ZQs c903750ZQs) {
        if (StringsKt__StringsKt.contains$default((CharSequence) c903750ZQs.LIZIZ, (CharSequence) "@T", false, 2, (Object) null)) {
            return c903750ZQs.LIZIZ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c903750ZQs.LIZIZ);
        sb.append("@T[");
        sb.append(System.currentTimeMillis());
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    private final ILivePlayerClient createClientV1(C903750ZQs c903750ZQs) {
        ILivePlayerClient iLivePlayerClient;
        String strCreateCacheKeyV1 = createCacheKeyV1(c903750ZQs);
        ConcurrentHashMap<String, C0ZZE> concurrentHashMap = clientPool;
        C0ZZE c0zze = concurrentHashMap.get(strCreateCacheKeyV1);
        if (c0zze != null && (iLivePlayerClient = c0zze.get()) != null) {
            return iLivePlayerClient;
        }
        c903750ZQs.getClass();
        Intrinsics.checkNotNullParameter(strCreateCacheKeyV1, "<set-?>");
        c903750ZQs.LIZIZ = strCreateCacheKeyV1;
        ILivePlayerClient iLivePlayerClientInnerCreatePlayerClient = innerCreatePlayerClient(c903750ZQs);
        concurrentHashMap.put(strCreateCacheKeyV1, new C0ZZC(iLivePlayerClientInnerCreatePlayerClient));
        IPlayerLogger iPlayerLoggerLogger = iLivePlayerClientInnerCreatePlayerClient.logger();
        if (iPlayerLoggerLogger != null) {
            iPlayerLoggerLogger.logLifeCycle("add client to client pool", null, true);
        }
        return iLivePlayerClientInnerCreatePlayerClient;
    }

    private final ILivePlayerClient innerCreatePlayerClient(C903750ZQs c903750ZQs) {
        ILivePlayerClient livePlayerClient;
        if (C903820ZQz.LIZ[c903750ZQs.LIZJ.ordinal()] == 1) {
            livePlayerClient = new C0ZYJ(c903750ZQs);
        } else {
            livePlayerClient = new LivePlayerClient(c903750ZQs, new LivePlayerEventController(), new C905890ZYy(), new C905490ZXk());
        }
        if (firstPlayer) {
            livePlayerClient.context().LIZLLL = true;
            firstPlayer = false;
        }
        if (c903750ZQs.LJIILIIL) {
            C0ZZ2.LJI("create a encrypt player to decrypt pull url");
        }
        return livePlayerClient;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public ILivePlayerClient getClientWithIdentifierIgnoreCreateScene(String identifier) {
        String strIdentifier;
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Collection<C0ZZE> collectionValues = clientPool.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (C0ZZE c0zze : collectionValues) {
            ILivePlayerClient iLivePlayerClient = c0zze.get();
            if (iLivePlayerClient != null && (strIdentifier = iLivePlayerClient.identifier()) != null && StringsKt__StringsKt.contains$default((CharSequence) strIdentifier, (CharSequence) identifier, false, 2, (Object) null)) {
                return c0zze.get();
            }
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public boolean isPlaying(C0ZP4 c0zp4) {
        Collection<C0ZZE> collectionValues = clientPool.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ILivePlayerClient iLivePlayerClient = ((C0ZZE) it.next()).get();
            if (iLivePlayerClient != null) {
                if (c0zp4 != null) {
                    if (Intrinsics.areEqual(c0zp4, iLivePlayerClient.context().LIZJ) && iLivePlayerClient.isPlaying()) {
                        return true;
                    }
                } else if (iLivePlayerClient.isPlaying()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public void destroyClient(ILivePlayerClient client) {
        ILivePlayerClient iLivePlayerClient;
        IPlayerLogger iPlayerLoggerLogger;
        Intrinsics.checkNotNullParameter(client, "client");
        if (((PlayerModularizationConfig) getConfig(PlayerModularizationConfig.class)).getEnableV2()) {
            return;
        }
        String strIdentifier = client.identifier();
        ConcurrentHashMap<String, C0ZZE> concurrentHashMap = clientPool;
        C0ZZE c0zze = concurrentHashMap.get(strIdentifier);
        if (c0zze != null) {
            iLivePlayerClient = c0zze.get();
        } else {
            iLivePlayerClient = null;
        }
        if (Intrinsics.areEqual(iLivePlayerClient, client) && concurrentHashMap.remove(strIdentifier) != null && (iPlayerLoggerLogger = client.logger()) != null) {
            iPlayerLoggerLogger.logLifeCycle("remove client from client pool", null, true);
        }
    }

    public final ILivePlayerClient findClientByHashCode$live_player_impl_release(String engineHash) {
        String string;
        Map.Entry entry;
        Intrinsics.checkNotNullParameter(engineHash, "engineHash");
        Set<Map.Entry<String, C0ZZE>> setEntrySet = clientPool.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        Iterator<T> it = setEntrySet.iterator();
        do {
            string = null;
            if (!it.hasNext()) {
                return null;
            }
            entry = (Map.Entry) it.next();
            ILivePlayerClient iLivePlayerClient = ((C0ZZE) entry.getValue()).get();
            if (iLivePlayerClient != null) {
                string = Integer.valueOf(iLivePlayerClient.hashCode()).toString();
            }
        } while (!Intrinsics.areEqual(string, engineHash));
        return ((C0ZZE) entry.getValue()).get();
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public ILivePlayerClient getClientWithIdentifier(String identifier) {
        String strIdentifier;
        C903530ZPw c903530ZPwContext;
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Collection<C0ZZE> collectionValues = clientPool.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (true) {
            C0ZP4 c0zp4 = null;
            if (!it.hasNext()) {
                return null;
            }
            C0ZZE c0zze = (C0ZZE) it.next();
            ILivePlayerClient iLivePlayerClient = c0zze.get();
            if (iLivePlayerClient != null && (strIdentifier = iLivePlayerClient.identifier()) != null && StringsKt__StringsKt.contains$default((CharSequence) strIdentifier, (CharSequence) identifier, false, 2, (Object) null)) {
                LivePlayerService livePlayerService = INSTANCE;
                ILivePlayerClient iLivePlayerClient2 = c0zze.get();
                if (iLivePlayerClient2 != null && (c903530ZPwContext = iLivePlayerClient2.context()) != null) {
                    c0zp4 = c903530ZPwContext.LIZIZ;
                }
                if (!livePlayerService.isInnerClient(c0zp4)) {
                    return c0zze.get();
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public List<ILivePlayerClient> getPreviewClientListWithIdentifier(String identifier) {
        String strIdentifier;
        ILivePlayerClient iLivePlayerClient;
        C903530ZPw c903530ZPwContext;
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        ArrayList arrayList = new ArrayList();
        Collection<C0ZZE> collectionValues = clientPool.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (C0ZZE c0zze : collectionValues) {
            ILivePlayerClient iLivePlayerClient2 = c0zze.get();
            C0ZP4 c0zp4 = null;
            if (iLivePlayerClient2 != null && (strIdentifier = iLivePlayerClient2.identifier()) != null && StringsKt__StringsKt.contains$default((CharSequence) strIdentifier, (CharSequence) identifier, false, 2, (Object) null)) {
                LivePlayerService livePlayerService = INSTANCE;
                ILivePlayerClient iLivePlayerClient3 = c0zze.get();
                if (iLivePlayerClient3 != null && (c903530ZPwContext = iLivePlayerClient3.context()) != null) {
                    c0zp4 = c903530ZPwContext.LIZIZ;
                }
                if (!livePlayerService.isInnerClient(c0zp4) && (iLivePlayerClient = c0zze.get()) != null) {
                    arrayList.add(iLivePlayerClient);
                }
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public ILivePlayerClient createClient(C903750ZQs config) {
        Context context;
        Intrinsics.checkNotNullParameter(config, "config");
        ILivePlayerHostService iLivePlayerHostService = hostService;
        if (iLivePlayerHostService != null) {
            context = iLivePlayerHostService.context();
        } else {
            context = null;
        }
        String str = PlayerNetworkUtils.LIZ;
        synchronized (PlayerNetworkUtils.class) {
            PlayerConfig playerConfig = (PlayerConfig) INSTANCE.getConfig(PlayerConfig.class);
            if (playerConfig != null) {
                if (playerConfig.getEnableNetworkUtilsOpt()) {
                    if (!PlayerNetworkUtils.LIZLLL.booleanValue() && context != null) {
                        PlayerNetworkUtils.LIZ = PlayerNetworkUtils.LIZIZ(context);
                        PlayerNetworkUtils.LIZIZ = PlayerNetworkUtils.LIZLLL();
                        if (Build.VERSION.SDK_INT >= 24) {
                            try {
                                if (!PlayerNetworkUtils.LJI(context)) {
                                    C0ZZ2.LIZJ("PlayerNetworkUtils", "initialize: internalRegisterNetworkCallbackNew() failed! Fallback to broadcast.");
                                    PlayerNetworkUtils.LJFF();
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.pl.ut.pla8", "ini", "java/lang/Exception", ProfileManager.VERSION);
                                C0ZZ2.LIZJ("PlayerNetworkUtils", O.C("initialize: internalRegisterNetworkCallbackNew() failed with exception: ", e.getMessage()));
                                PlayerNetworkUtils.LJFF();
                            }
                        } else {
                            PlayerNetworkUtils.LJFF();
                        }
                        PlayerNetworkUtils.LIZLLL = Boolean.TRUE;
                    }
                }
            }
        }
        if (!((PlayerModularizationConfig) getConfig(PlayerModularizationConfig.class)).getEnableV2()) {
            return createClientV1(config);
        }
        return createClientV2(config);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public void playClientByClientContext(LivePlayerReadOnlyContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (featureConfig.getEnableGlobalControl() && context.getClientCode() != -1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("playClientByClientContext, given clientCode: ");
            sb.append(context.getClientCode());
            C0ZZ2.LIZJ("LivePlayerService", StringBuilderCache.release(sb));
            ILivePlayerClient iLivePlayerClientFindClientByHashCode$live_player_impl_release = findClientByHashCode$live_player_impl_release(String.valueOf(context.getClientCode()));
            if (iLivePlayerClientFindClientByHashCode$live_player_impl_release == null) {
                C0ZZ2.LIZJ("LivePlayerService", "playClientByClientContext, client is not found");
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("playClientByClientContext, state: ");
            sb2.append(iLivePlayerClientFindClientByHashCode$live_player_impl_release.getCurrentState());
            sb2.append(", real visible: ");
            sb2.append(iLivePlayerClientFindClientByHashCode$live_player_impl_release.isRenderViewRealVisible());
            C0ZZ2.LIZJ("LivePlayerService", StringBuilderCache.release(sb2));
            if (!(iLivePlayerClientFindClientByHashCode$live_player_impl_release.getCurrentState() instanceof State.Released) && iLivePlayerClientFindClientByHashCode$live_player_impl_release.isRenderViewRealVisible()) {
                LiveRequest liveRequest = iLivePlayerClientFindClientByHashCode$live_player_impl_release.getLiveRequest();
                if (liveRequest == null) {
                    return;
                }
                iLivePlayerClientFindClientByHashCode$live_player_impl_release.stream(liveRequest, null);
                C0ZZ2.LIZJ("LivePlayerService", "playClientByClientContext, stream success");
                return;
            }
            C0ZZ2.LIZJ("LivePlayerService", "playClientByClientContext, client is invalid");
        }
    }

    private final ILivePlayerClient createClientV2(C903750ZQs c903750ZQs) {
        InterfaceC903910ZRi interfaceC903910ZRiAppLog;
        boolean z;
        String str;
        ILivePlayerClient iLivePlayerClient;
        PlayerShareConfig playerShareConfig = (PlayerShareConfig) getConfig(PlayerShareConfig.class);
        String strCreateCacheKeyV2 = createCacheKeyV2(c903750ZQs);
        boolean z2 = false;
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("share_failed_reason", ""), TuplesKt.to("share_failed_from", ""));
        if (playerShareConfig.getEnable()) {
            List<String> disableShareFromOtherScenes = playerShareConfig.getDisableShareFromOtherScenes();
            if (disableShareFromOtherScenes != null && !disableShareFromOtherScenes.contains(c903750ZQs.LIZ.LIZ())) {
                z = true;
            } else {
                z = false;
            }
            if (c903750ZQs.LJFF && c903750ZQs.LIZIZ.length() > 0 && z) {
                C0ZZE c0zze = clientPool.get(c903750ZQs.LIZIZ);
                if (c0zze != null && (iLivePlayerClient = c0zze.get()) != null) {
                    State currentState = iLivePlayerClient.getCurrentState();
                    IPlayerLogger iPlayerLoggerLogger = iLivePlayerClient.logger();
                    if (iPlayerLoggerLogger != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("share start :");
                        sb.append(iLivePlayerClient.hashCode());
                        sb.append(",state:");
                        sb.append(currentState);
                        iPlayerLoggerLogger.logLifeCycle(StringBuilderCache.release(sb), null, false);
                    }
                    boolean zDecideShareFromStateStrategy = currentState instanceof State.Playing;
                    if (playerShareConfig.getEnableShareOptimizeStrategyScenes().contains(iLivePlayerClient.context().LIZIZ.LIZ())) {
                        zDecideShareFromStateStrategy = decideShareFromStateStrategy(iLivePlayerClient, c903750ZQs);
                    }
                    if (!zDecideShareFromStateStrategy) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("client_state_");
                        sb2.append(currentState.getName());
                        sb2.append("_is_not_supported");
                        mapMutableMapOf.put("share_failed_reason", StringBuilderCache.release(sb2));
                    }
                    if (!iLivePlayerClient.canShare()) {
                        mapMutableMapOf.put("share_failed_reason", "client_forbid_share");
                        IPlayerLogger iPlayerLoggerLogger2 = iLivePlayerClient.logger();
                        if (iPlayerLoggerLogger2 != null) {
                            iPlayerLoggerLogger2.logLifeCycle("share failed! client forbid share!", null, true);
                        }
                        zDecideShareFromStateStrategy = false;
                    }
                    if ((iLivePlayerClient.extraRenderController().isEnable() || iLivePlayerClient.gameExtraRenderController().isEnable() || iLivePlayerClient.multiRenderController().isEnable()) && !((C903470ZPq) getConfig(C903470ZPq.class)).LIZ().contains(iLivePlayerClient.context().LIZIZ.LIZ())) {
                        mapMutableMapOf.put("share_failed_reason", "extra_render_forbid_share");
                    } else if (zDecideShareFromStateStrategy) {
                        iLivePlayerClient.context().LIZIZ(c903750ZQs.LIZ);
                        return iLivePlayerClient;
                    }
                    mapMutableMapOf.put("share_failed_from", iLivePlayerClient.context().LIZJ.LIZ());
                } else {
                    mapMutableMapOf.put("share_failed_reason", "client_not_found_in_pool");
                }
            } else {
                if (!c903750ZQs.LJFF) {
                    str = "config_is_not_allowed";
                } else if (c903750ZQs.LIZIZ.length() == 0) {
                    str = "config_identifier_is_empty";
                } else if (!z) {
                    str = "share_setting_blocks_this_scene";
                } else {
                    str = "unknown";
                }
                mapMutableMapOf.put("share_failed_reason", str);
            }
            List<String> disableShareToOtherScenes = playerShareConfig.getDisableShareToOtherScenes();
            if (disableShareToOtherScenes != null && !disableShareToOtherScenes.contains(c903750ZQs.LIZ.LIZ())) {
                z2 = true;
            }
            if (c903750ZQs.LIZLLL && z2) {
                strCreateCacheKeyV2 = c903750ZQs.LIZIZ;
            }
        } else {
            mapMutableMapOf.put("share_failed_reason", "share_setting_is_closed");
            c903750ZQs.LIZLLL = false;
            c903750ZQs.LJFF = false;
        }
        c903750ZQs.getClass();
        Intrinsics.checkNotNullParameter(strCreateCacheKeyV2, "<set-?>");
        c903750ZQs.LIZIZ = strCreateCacheKeyV2;
        ILivePlayerClient iLivePlayerClientInnerCreatePlayerClient = innerCreatePlayerClient(c903750ZQs);
        clientPool.put(strCreateCacheKeyV2, INSTANCE.createClientReference(iLivePlayerClientInnerCreatePlayerClient));
        IPlayerLogger iPlayerLoggerLogger3 = iLivePlayerClientInnerCreatePlayerClient.logger();
        if (iPlayerLoggerLogger3 != null) {
            iPlayerLoggerLogger3.logLifeCycle("add client to client pool", null, true);
        }
        IPlayerLogger iPlayerLoggerLogger4 = iLivePlayerClientInnerCreatePlayerClient.logger();
        if (iPlayerLoggerLogger4 != null && (interfaceC903910ZRiAppLog = iPlayerLoggerLogger4.appLog()) != null) {
            interfaceC903910ZRiAppLog.LJIIL(mapMutableMapOf);
        }
        return iLivePlayerClientInnerCreatePlayerClient;
    }

    /* JADX WARN: Type inference failed for: r3v100 */
    /* JADX WARN: Type inference failed for: r3v101 */
    /* JADX WARN: Type inference failed for: r3v102 */
    /* JADX WARN: Type inference failed for: r3v103 */
    /* JADX WARN: Type inference failed for: r3v104 */
    /* JADX WARN: Type inference failed for: r3v105 */
    /* JADX WARN: Type inference failed for: r3v106 */
    /* JADX WARN: Type inference failed for: r3v107 */
    /* JADX WARN: Type inference failed for: r3v108 */
    /* JADX WARN: Type inference failed for: r3v109 */
    /* JADX WARN: Type inference failed for: r3v36, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v75 */
    /* JADX WARN: Type inference failed for: r3v76 */
    /* JADX WARN: Type inference failed for: r3v77 */
    /* JADX WARN: Type inference failed for: r3v78 */
    /* JADX WARN: Type inference failed for: r3v79 */
    /* JADX WARN: Type inference failed for: r3v80 */
    /* JADX WARN: Type inference failed for: r3v81 */
    /* JADX WARN: Type inference failed for: r3v82 */
    /* JADX WARN: Type inference failed for: r3v83 */
    /* JADX WARN: Type inference failed for: r3v84 */
    /* JADX WARN: Type inference failed for: r3v85 */
    /* JADX WARN: Type inference failed for: r3v86 */
    /* JADX WARN: Type inference failed for: r3v87 */
    /* JADX WARN: Type inference failed for: r3v88 */
    /* JADX WARN: Type inference failed for: r3v89 */
    /* JADX WARN: Type inference failed for: r3v90 */
    /* JADX WARN: Type inference failed for: r3v91 */
    /* JADX WARN: Type inference failed for: r3v92 */
    /* JADX WARN: Type inference failed for: r3v93 */
    /* JADX WARN: Type inference failed for: r3v94 */
    /* JADX WARN: Type inference failed for: r3v95 */
    /* JADX WARN: Type inference failed for: r3v96 */
    /* JADX WARN: Type inference failed for: r3v97 */
    /* JADX WARN: Type inference failed for: r3v98 */
    /* JADX WARN: Type inference failed for: r3v99 */
    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public <T> T getConfig(Class<T> type) {
        boolean z;
        boolean z2;
        boolean z3;
        ?? r3;
        T t2;
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, PlayerApplogConfig.class)) {
            r3 = (T) LivePlayerConfigSettings.LIVE_PLAYER_APPLOG_CONFIG.getValue();
        } else if (Intrinsics.areEqual(type, PlayerOptimizeConfig.class)) {
            r3 = (T) LivePlayerConfigSettings.LIVE_PLAYER_OPTIMIZE_CONFIG.getValue();
        } else if (Intrinsics.areEqual(type, PlayerVrConfig.class)) {
            r3 = (T) LivePlayerConfigSettings.LIVE_PLAYER_VR_CONFIG.getValue();
        } else if (Intrinsics.areEqual(type, PlayerFeatureConfig.class)) {
            r3 = (T) LivePlayerConfigSettings.LIVE_PLAYER_FEATURE_CONFIG.getValue();
        } else if (Intrinsics.areEqual(type, PlayerMonitorConfig.class)) {
            r3 = (T) LivePlayerConfigSettings.LIVE_PLAYER_MONITOR_LOG.getValue();
        } else if (Intrinsics.areEqual(type, PlayerBlackScreenMonitorConfig.class)) {
            r3 = (T) LivePlayerConfigSettings.LIVE_PLAYER_BLACK_SCREEN_MONITOR_CONFIG.getValue();
        } else if (Intrinsics.areEqual(type, PlayerTrafficMonitorConfig.class)) {
            r3 = (T) LivePlayerConfigSettings.LIVE_PLAYER_TRAFFIC_MONITOR_CONFIG.getValue();
        } else if (Intrinsics.areEqual(type, C0ZZK.class)) {
            r3 = (T) LivePlayerConfigSettings.LIVE_PLAYER_STALL_MONITOR_CONFIG.getValue();
        } else if (Intrinsics.areEqual(type, C906880Zb9.class)) {
            r3 = (T) LivePlayerConfigSettings.LIVE_PLAYER_TRAFFIC_MONITOR_CONFIG_NEW.getValue();
        } else if (Intrinsics.areEqual(type, C0ZXS.class)) {
            r3 = (T) LivePlayerConfigSettings.LIVE_PLAYER_RESOLUTION_OPTIMIZE_CONFIG.getValue();
        } else if (Intrinsics.areEqual(type, C0ZZM.class)) {
            r3 = (T) LivePlayerConfigSettings.LIVE_PLAYER_LOG_CONFIG_NEW.getValue();
        } else if (Intrinsics.areEqual(type, C907160Zbb.class)) {
            r3 = (T) LivePlayerConfigSettings.LIVE_PLAYER_BACKGROUND_CHECK_CONFIG.getValue();
        } else if (Intrinsics.areEqual(type, PlayerConfig.class)) {
            r3 = (T) LivePlayerConfigSettings.PLAYER_CONFIG.getValue();
        } else if (Intrinsics.areEqual(type, PlayerModularizationConfig.class)) {
            r3 = (T) LivePlayerConfigSettings.PLAYER_MODULARIZATION_CONFIG.getValue();
        } else if (Intrinsics.areEqual(type, PlayerShareConfig.class)) {
            r3 = (T) LivePlayerConfigSettings.LIVE_PLAYER_SHARE_CONFIG.getValue();
        } else {
            boolean z4 = false;
            if (Intrinsics.areEqual(type, C0ZZ9.class)) {
                C0ZZ9 c0zz9 = (T) new C0ZZ9(true, true, true, true, true, false, true, true, true, true, 5, 5, false, false, false, 0);
                Integer value = LivePlayerConfigSettings.LIVE_HARDWARD_DECODE_H264_ENABLE.getValue();
                if (value != null && value.intValue() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                c0zz9.LJJIFFI(z);
                Integer value2 = LivePlayerConfigSettings.LIVE_HARDWARD_DECODE_BYTEVC1_ENABLE.getValue();
                if (value2 != null && value2.intValue() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c0zz9.LJIILLIIL(z2);
                Integer value3 = LivePlayerConfigSettings.LIVE_SDK_NTP_ENABLE.getValue();
                if (value3 != null && value3.intValue() == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                c0zz9.LJJIII(z3);
                Integer value4 = LivePlayerConfigSettings.LIVE_SDK_FAST_OPEN_DISABLE.getValue();
                if (value4 != null && value4.intValue() == 0) {
                    z4 = true;
                }
                c0zz9.LJJI(z4);
                Boolean value5 = LivePlayerConfigSettings.PLAYER_ENALBE_BLUR_EFFECT.getValue();
                Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
                c0zz9.LJIJJ(value5.booleanValue());
                Boolean value6 = LivePlayerConfigSettings.ENABLE_LIVE_HTTPK_DEGRADE.getValue();
                Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
                c0zz9.LJIJJLI(value6.booleanValue());
                Boolean value7 = LivePlayerConfigSettings.PLAYER_ENABLE_UPLOAD_TIME_LINE.getValue();
                Intrinsics.checkNotNullExpressionValue(value7, "getValue(...)");
                c0zz9.LJJ(value7.booleanValue());
                Boolean value8 = LivePlayerConfigSettings.LIVE_PREVIEW_RTS_PRELOAD_SETTING.getValue();
                Intrinsics.checkNotNullExpressionValue(value8, "getValue(...)");
                c0zz9.LJJIIJ(value8.booleanValue());
                Boolean value9 = LivePlayerConfigSettings.LIVE_SDK_TFO_PRECONNECT_ENABLE.getValue();
                Intrinsics.checkNotNullExpressionValue(value9, "getValue(...)");
                c0zz9.LJJIIZ(value9.booleanValue());
                Integer value10 = LivePlayerConfigSettings.LIVE_SDK_DNS_RETRY_INTERVAL.getValue();
                Intrinsics.checkNotNullExpressionValue(value10, "getValue(...)");
                c0zz9.LJIJI(value10.intValue());
                Integer value11 = LivePlayerConfigSettings.LIVE_SDK_DNS_RETRY_MAX_TIMES.getValue();
                Intrinsics.checkNotNullExpressionValue(value11, "getValue(...)");
                c0zz9.LJIJ(value11.intValue());
                c0zz9.LJIL();
                Boolean value12 = LivePlayerConfigSettings.LIVE_AUDIO_MIXED_OPT.getValue();
                Intrinsics.checkNotNullExpressionValue(value12, "getValue(...)");
                c0zz9.LJJII(value12.booleanValue());
                Boolean value13 = LivePlayerConfigSettings.LIVE_PLAYER_USE_NEW_PULL_STREAM_SDK.getValue();
                Intrinsics.checkNotNullExpressionValue(value13, "getValue(...)");
                c0zz9.LJJIIZI(value13.booleanValue());
                Integer value14 = LivePlayerConfigSettings.LIVE_PLAYER_CLEAR_OBSERVER_FIX_TYPE.getValue();
                Intrinsics.checkNotNullExpressionValue(value14, "getValue(...)");
                c0zz9.LJIIZILJ(value14.intValue());
                r3 = c0zz9;
            } else if (Intrinsics.areEqual(type, PlayerSpmLoggerConfig.class)) {
                r3 = (T) LivePlayerConfigSettings.PLAYER_SPM_LOGGER.getValue();
            } else if (Intrinsics.areEqual(type, C906060ZZp.class)) {
                Boolean value15 = LivePlayerConfigSettings.LIVE_NET_ADAPTIVE_ENABLE.getValue();
                Intrinsics.checkNotNullExpressionValue(value15, "getValue(...)");
                boolean zBooleanValue = value15.booleanValue();
                Float value16 = LivePlayerConfigSettings.LIVE_NET_ADAPTIVE_HURRY_SPEED.getValue();
                Intrinsics.checkNotNullExpressionValue(value16, "getValue(...)");
                float fFloatValue = value16.floatValue();
                Integer value17 = LivePlayerConfigSettings.LIVE_NET_ADAPTIVE_HURRY_TIME.getValue();
                Intrinsics.checkNotNullExpressionValue(value17, "getValue(...)");
                int iIntValue = value17.intValue();
                Float value18 = LivePlayerConfigSettings.LIVE_NET_ADAPTIVE_SLOW_SPEED.getValue();
                Intrinsics.checkNotNullExpressionValue(value18, "getValue(...)");
                float fFloatValue2 = value18.floatValue();
                Integer value19 = LivePlayerConfigSettings.LIVE_NET_ADAPTIVE_SLOW_TIME.getValue();
                Intrinsics.checkNotNullExpressionValue(value19, "getValue(...)");
                r3 = (T) new C906060ZZp(zBooleanValue, fFloatValue, iIntValue, fFloatValue2, value19.intValue());
            } else if (Intrinsics.areEqual(type, C442780HHt.class)) {
                Integer value20 = LivePlayerConfigSettings.DNS_OPT_METHOD.getValue();
                if (value20 != null && value20.intValue() == 1) {
                    z4 = true;
                }
                r3 = (T) new C442780HHt(z4, 2);
            } else if (Intrinsics.areEqual(type, C0ZZJ.class)) {
                r3 = (T) LivePlayerConfigSettings.LIVE_LOGGER_WRAPPER_OPT.getValue();
            } else if (Intrinsics.areEqual(type, C903470ZPq.class)) {
                r3 = (T) LivePlayerConfigSettings.LIVE_PLAYER_EXTRA_RENDER_CONFIG.getValue();
            } else if (Intrinsics.areEqual(type, C0ZZL.class)) {
                r3 = (T) LivePlayerConfigSettings.LIVE_PLAYER_TRACE_CONFIG.getValue();
            } else if (Intrinsics.areEqual(type, C906720Zat.class)) {
                r3 = (T) LivePlayerConfigSettings.LIVE_PLAYER_RENDER_MONITOR_CONFIG.getValue();
            } else if (Intrinsics.areEqual(type, C0ZZQ.class)) {
                r3 = (T) LivePlayerConfigSettings.LIVE_PLAYER_MIXED_AUDIO_CONFIG.getValue();
            } else if (Intrinsics.areEqual(type, C0ZYY.class)) {
                r3 = (T) LivePlayerConfigSettings.PERFORMANCE_CONFIG.getValue();
            } else if (Intrinsics.areEqual(type, C906100ZZt.class)) {
                r3 = (T) LivePlayerConfigSettings.THREAD_POOL_CONFIG.getValue();
            } else if (Intrinsics.areEqual(type, C905620ZXx.class)) {
                r3 = (T) LivePlayerConfigSettings.SURFACE_CONTROL_HARDWARE_BUFFER_CONFIG.getValue();
            } else if (Intrinsics.areEqual(type, PlayerPrePrepareConfig.class)) {
                r3 = (T) LivePlayerConfigSettings.PLAYER_GLOBAL_SHARE_OPTIMIZE.getValue();
            } else if (Intrinsics.areEqual(type, C0ZYT.class)) {
                r3 = (T) LivePlayerConfigSettings.THREAD_LEAK_OPTIMIZE_CONFIG.getValue();
            } else if (Intrinsics.areEqual(type, C0ZYL.class)) {
                r3 = (T) LivePlayerConfigSettings.AUDIO_ABNORMAL_CHECK_CONFIG.getValue();
            } else if (Intrinsics.areEqual(type, PlayerSurfaceRenderConfig.class)) {
                r3 = (T) new PlayerSurfaceRenderConfig(false, false, false, false, false, false);
            } else if (Intrinsics.areEqual(type, C907650ZcO.class)) {
                r3 = (T) new C907650ZcO(false, 0, "", "");
            } else if (Intrinsics.areEqual(type, C906540Zab.class)) {
                r3 = (T) new C906540Zab();
            } else if (Intrinsics.areEqual(type, C904910ZVe.class)) {
                r3 = (T) new C904910ZVe(false, true);
            } else if (Intrinsics.areEqual(type, SurfaceViewSmoothConfig.class)) {
                r3 = (T) new SurfaceViewSmoothConfig(false);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unSupport Player Config ");
                sb.append(type.getSimpleName());
                throw new RuntimeException(StringBuilderCache.release(sb));
            }
        }
        ILivePlayerHostService iLivePlayerHostService = hostService;
        return (iLivePlayerHostService == null || (t2 = (T) iLivePlayerHostService.onGetConfig((Object) r3)) == null) ? (T) r3 : t2;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public void checkAudioMixedEvent(ILivePlayerClient iLivePlayerClient, int i) {
        LiveMixedAudioChecker.LIZ(iLivePlayerClient, i, 0);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public InterfaceC1525505rO getLiveStatusErrorView(Context context, C0ZP4 c0zp4) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C907620ZcL(context, c0zp4);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public IRenderView createRenderView(Context context, IRenderView.RenderViewType renderViewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(renderViewType, "renderViewType");
        int i = C903820ZQz.LIZIZ[renderViewType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return new TextureRenderView(context);
            }
            return new SurfaceRenderView(context);
        }
        return new C0ZR7(context);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public boolean updatePlayerIdentifier(ILivePlayerClient client, String newIdentifier) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(newIdentifier, "newIdentifier");
        String str = "";
        for (Map.Entry<String, C0ZZE> entry : clientPool.entrySet()) {
            Intrinsics.checkNotNullExpressionValue(entry, "next(...)");
            Map.Entry<String, C0ZZE> entry2 = entry;
            if (Intrinsics.areEqual(entry2.getKey(), newIdentifier)) {
                return false;
            }
            if (Intrinsics.areEqual(entry2.getValue().get(), client)) {
                String key = entry2.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                str = key;
            }
        }
        if (str.length() == 0) {
            return false;
        }
        ConcurrentHashMap<String, C0ZZE> concurrentHashMap = clientPool;
        concurrentHashMap.remove(str);
        client.updateIdentifier(newIdentifier);
        concurrentHashMap.put(newIdentifier, createClientReference(client));
        return false;
    }

    private final boolean decideShareFromStateStrategy(ILivePlayerClient iLivePlayerClient, C903750ZQs c903750ZQs) {
        InterfaceC903910ZRi interfaceC903910ZRiAppLog;
        PlayerShareConfig playerShareConfig = (PlayerShareConfig) getConfig(PlayerShareConfig.class);
        State currentState = iLivePlayerClient.getCurrentState();
        int shareOptimizerStrategy = playerShareConfig.getShareOptimizerStrategy();
        boolean zContains = true;
        if (shareOptimizerStrategy != 1) {
            if (shareOptimizerStrategy != 2) {
                zContains = currentState instanceof State.Playing;
            } else if ((currentState instanceof State.Stopped) || (currentState instanceof State.Released)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(iLivePlayerClient.context().LIZJ.LIZ());
                sb.append("->");
                sb.append(c903750ZQs.LIZ.LIZ());
                zContains = playerShareConfig.getEnableOptimizedShareRoute().contains(StringBuilderCache.release(sb));
            }
        } else if (!(currentState instanceof State.Playing) && (!(currentState instanceof State.Preparing) || !((State.Preparing) currentState).getFirstFrame())) {
            zContains = false;
        }
        IPlayerLogger iPlayerLoggerLogger = iLivePlayerClient.logger();
        if (iPlayerLoggerLogger != null && (interfaceC903910ZRiAppLog = iPlayerLoggerLogger.appLog()) != null) {
            HashMap map = new HashMap();
            map.put("share_enhance", "true");
            map.put("share_enhance_status", currentState.toString());
            interfaceC903910ZRiAppLog.LJI(map);
        }
        return zContains;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009b A[Catch: all -> 0x00b7, TryCatch #0 {, blocks: (B:11:0x0018, B:15:0x0022, B:20:0x002a, B:22:0x004f, B:23:0x0052, B:28:0x0068, B:30:0x006c, B:31:0x006f, B:33:0x0073, B:34:0x007a, B:37:0x0093, B:36:0x0087, B:38:0x0097, B:40:0x009b, B:41:0x009e, B:43:0x00a9, B:44:0x00ae, B:26:0x0063), top: B:50:0x0018, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a9 A[Catch: all -> 0x00b7, TryCatch #0 {, blocks: (B:11:0x0018, B:15:0x0022, B:20:0x002a, B:22:0x004f, B:23:0x0052, B:28:0x0068, B:30:0x006c, B:31:0x006f, B:33:0x0073, B:34:0x007a, B:37:0x0093, B:36:0x0087, B:38:0x0097, B:40:0x009b, B:41:0x009e, B:43:0x00a9, B:44:0x00ae, B:26:0x0063), top: B:50:0x0018, inners: #1 }] */
    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void inject(com.bytedance.android.livesdkapi.host.ILivePlayerHostService r8, boolean r9) {
        /*
            r7 = this;
            java.lang.String r0 = "hostService"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.bytedance.android.livesdkapi.host.ILivePlayerHostService r0 = com.bytedance.android.livesdk.player.LivePlayerService.hostService
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r8)
            if (r0 == 0) goto Le
            return
        Le:
            com.bytedance.android.livesdkapi.host.ILivePlayerHostService r0 = com.bytedance.android.livesdk.player.LivePlayerService.hostService
            if (r0 == 0) goto L15
            if (r9 != 0) goto L15
            return
        L15:
            java.lang.Class<com.bytedance.android.livesdk.player.LivePlayerService> r6 = com.bytedance.android.livesdk.player.LivePlayerService.class
            monitor-enter(r6)
            com.bytedance.android.livesdkapi.host.ILivePlayerHostService r0 = com.bytedance.android.livesdk.player.LivePlayerService.hostService     // Catch: java.lang.Throwable -> Lb7
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r8)     // Catch: java.lang.Throwable -> Lb7
            if (r0 == 0) goto L22
            monitor-exit(r6)
            return
        L22:
            com.bytedance.android.livesdkapi.host.ILivePlayerHostService r0 = com.bytedance.android.livesdk.player.LivePlayerService.hostService     // Catch: java.lang.Throwable -> Lb7
            if (r0 == 0) goto L2a
            if (r9 != 0) goto L2a
            monitor-exit(r6)
            return
        L2a:
            com.bytedance.android.livesdk.player.LivePlayerService.hostService = r8     // Catch: java.lang.Throwable -> Lb7
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r0 = "inject  ILivePlayerHostHostService@"
            r1.append(r0)     // Catch: java.lang.Throwable -> Lb7
            r1.append(r8)     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lb7
            X.C0ZZ2.LIZIZ(r0)     // Catch: java.lang.Throwable -> Lb7
            com.bytedance.android.livesdk.player.LivePlayerService r2 = com.bytedance.android.livesdk.player.LivePlayerService.INSTANCE     // Catch: java.lang.Throwable -> Lb7
            java.lang.Class<com.bytedance.android.livesdkapi.model.PlayerMonitorConfig> r0 = com.bytedance.android.livesdkapi.model.PlayerMonitorConfig.class
            java.lang.Object r0 = r2.getConfig(r0)     // Catch: java.lang.Throwable -> Lb7
            com.bytedance.android.livesdkapi.model.PlayerMonitorConfig r0 = (com.bytedance.android.livesdkapi.model.PlayerMonitorConfig) r0     // Catch: java.lang.Throwable -> Lb7
            boolean r0 = r0.getEnableNpthLoggerV2()     // Catch: java.lang.Throwable -> Lb7
            if (r0 == 0) goto L63
            com.bytedance.android.livesdk.player.LivePlayerNpthCrashTagReporterV2.LIZJ(r2)     // Catch: java.lang.Throwable -> Lb7
        L52:
            java.lang.Class<com.bytedance.android.livesdkapi.model.PlayerShareConfig> r0 = com.bytedance.android.livesdkapi.model.PlayerShareConfig.class
            java.lang.Object r1 = r2.getConfig(r0)     // Catch: java.lang.Throwable -> Lb7
            r0 = r1
            com.bytedance.android.livesdkapi.model.PlayerShareConfig r0 = (com.bytedance.android.livesdkapi.model.PlayerShareConfig) r0     // Catch: java.lang.Throwable -> Lb7
            boolean r0 = r0.getClientDynamicUpdateInPool()     // Catch: java.lang.Throwable -> Lb7
            r5 = 0
            if (r0 != 0) goto L68
            goto L67
        L63:
            com.bytedance.android.livesdk.player.LivePlayerNpthCrashTagReporter.LIZ(r2)     // Catch: java.lang.Throwable -> Lb7
            goto L52
        L67:
            r1 = r5
        L68:
            com.bytedance.android.livesdkapi.model.PlayerShareConfig r1 = (com.bytedance.android.livesdkapi.model.PlayerShareConfig) r1     // Catch: java.lang.Throwable -> Lb7
            if (r1 == 0) goto L6f
            r2.dynamicUpdateClientInPool()     // Catch: java.lang.Throwable -> Lb7
        L6f:
            X.0ZZG r0 = com.bytedance.android.live.player.api.LivePlayer.LIZJ     // Catch: java.lang.Throwable -> Lb7
            if (r0 != 0) goto L97
            com.bytedance.android.live.player.api.LivePlayer r1 = com.bytedance.android.live.player.api.LivePlayer.LIZ     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r0 = "com.bytedance.android.livesdk.player.business.LivePlayerBusiness"
            r1.getClass()     // Catch: java.lang.Throwable -> Lb7
            java.lang.Class r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> Lb7
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> Lb7
            java.lang.Object r0 = com.bytedance.android.live.player.api.LivePlayer.LIZ(r0)     // Catch: java.lang.Exception -> L86 java.lang.Throwable -> Lb7
            goto L93
        L86:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.l.pl.api.liv633"
            java.lang.String r2 = "safneempins1"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lb7
            r0 = r5
        L93:
            X.0ZZG r0 = (X.C0ZZG) r0     // Catch: java.lang.Throwable -> Lb7
            com.bytedance.android.live.player.api.LivePlayer.LIZJ = r0     // Catch: java.lang.Throwable -> Lb7
        L97:
            X.0ZZG r0 = com.bytedance.android.live.player.api.LivePlayer.LIZJ     // Catch: java.lang.Throwable -> Lb7
            if (r0 == 0) goto L9e
            r0.onHostInit()     // Catch: java.lang.Throwable -> Lb7
        L9e:
            com.bytedance.android.livesdk.player.monitor.MixedAudioBroadcastManager.LIZIZ()     // Catch: java.lang.Throwable -> Lb7
            com.bytedance.android.livesdkapi.model.PlayerFeatureConfig r0 = X.C905380ZWz.LIZJ     // Catch: java.lang.Throwable -> Lb7
            boolean r0 = r0.getEnablePreConnect()     // Catch: java.lang.Throwable -> Lb7
            if (r0 == 0) goto Lae
            X.0ZX1 r5 = new X.0ZX1     // Catch: java.lang.Throwable -> Lb7
            r5.<init>()     // Catch: java.lang.Throwable -> Lb7
        Lae:
            X.C905380ZWz.LIZIZ = r5     // Catch: java.lang.Throwable -> Lb7
            boolean r0 = com.bytedance.android.livesdk.player.monitor.LiveMixedAudioCheckerV2.LIZ     // Catch: java.lang.Throwable -> Lb7
            com.bytedance.android.livesdk.player.monitor.LiveMixedAudioCheckerV2.LIZIZ()     // Catch: java.lang.Throwable -> Lb7
            monitor-exit(r6)
            return
        Lb7:
            r0 = move-exception
            monitor-exit(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.LivePlayerService.inject(com.bytedance.android.livesdkapi.host.ILivePlayerHostService, boolean):void");
    }
}
