package com.bytedance.android.livesdk.player;

import X.C0ZNX;
import X.C0ZZ9;
import X.C442780HHt;
import X.C903550ZPy;
import X.C905480ZXj;
import X.C905610ZXw;
import X.InterfaceC904460ZTl;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.util.SparseIntArray;
import com.GlobalProxyLancet;
import com.bytedance.android.live.player.api.IPlayerFeature;
import com.bytedance.android.live.player.utils.PlayerRequestHelper;
import com.bytedance.android.livesdk.player.LivePlayerBuilder;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.model.LiveStreamData;
import com.bytedance.android.livesdk.player.monitor.LivePlayerExceptionLogger;
import com.bytedance.android.livesdk.player.setting.LivePlayerConfigSettings;
import com.bytedance.android.livesdk.player.utils.PlayerNetworkUtils;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.model.PlayerApplogConfig;
import com.bytedance.android.livesdkapi.model.PlayerConfig;
import com.bytedance.android.livesdkapi.model.PlayerFeatureConfig;
import com.bytedance.android.livesdkapi.model.PlayerNameValuePair;
import com.bytedance.android.livesdkapi.model.PlayerOptimizeConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.videoarch.liveplayer.ILiveListener;
import com.ss.videoarch.liveplayer.ILiveSettingBundle;
import com.ss.videoarch.liveplayer.INetworkClient;
import com.ss.videoarch.liveplayer.VeLivePlayerDef$VeLivePlayerEffectType;
import com.ss.videoarch.liveplayer.VideoLiveManager;
import com.ss.videoarch.liveplayer.b;
import com.ss.videoarch.liveplayer.c;
import com.ss.videoarch.liveplayer.d;
import com.ss.videoarch.liveplayer.u;
import com.ss.videoarch.liveplayer.x;
import com.tt.miniapphost.AppbrandHostConstants;
import defpackage.p5;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LivePlayerBuilder {
    public static final Lazy<Boolean> LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(518));
    public static final ConcurrentHashMap<String, Object> LJIIL = new ConcurrentHashMap<>();
    public Context LIZ;
    public final C905480ZXj LIZIZ;
    public final ILivePlayerClient LIZJ;
    public final float LIZLLL;
    public ILiveListener LJ;
    public c LJFF;
    public x LJI;
    public final int LJII;
    public final boolean LJIIIIZZ;
    public final LivePlayerBuilder$eventNotifier$1 LJIIIZ;
    public final Lazy LJIIJ;

    public final Integer LIZIZ() {
        LiveStreamData liveStreamData = this.LIZIZ.y;
        if (liveStreamData != null && liveStreamData.LIZJ()) {
            return 1;
        }
        LiveRequest liveRequest = this.LIZIZ.i;
        if (liveRequest != null) {
            int i = liveRequest.LJIILJJIL;
            if (i == 2) {
                return 0;
            }
            if (i == 1) {
                return 1;
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [int] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.ss.videoarch.liveplayer.VideoLiveManager, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, kotlin.Unit] */
    public final VideoLiveManager LIZ() throws JSONException {
        Context applicationContext;
        ?? Build;
        ?? IsFreeFlow;
        boolean z;
        C0ZNX colorWeakModelEffectInfo;
        List<Bitmap> list;
        Context applicationContext2;
        C905610ZXw costTracer = this.LIZIZ.g.getCostTracer();
        if (costTracer != null) {
            costTracer.LIZLLL("create_live_player");
        }
        int i = 0;
        if (((Boolean) this.LJIIJ.getValue()).booleanValue()) {
            Context context = this.LIZIZ.a;
            if (context != null) {
                applicationContext2 = context.getApplicationContext();
            } else {
                applicationContext2 = null;
            }
            VideoLiveManager videoLiveManager = new VideoLiveManager(applicationContext2);
            videoLiveManager.setNetworkClient(new INetworkClient() { // from class: X.0GyO
                @Override // com.ss.videoarch.liveplayer.INetworkClient
                public final INetworkClient.Result doPost(String str, String str2) {
                    return null;
                }

                public static String LIZ(List list2) {
                    if (list2 == null) {
                        return null;
                    }
                    StringBuilder sb = new StringBuilder();
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        PlayerNameValuePair playerNameValuePair = (PlayerNameValuePair) it.next();
                        sb.append(playerNameValuePair.getName());
                        sb.append(": ");
                        sb.append(playerNameValuePair.getValue());
                        sb.append("\n");
                    }
                    return sb.toString();
                }

                @Override // com.ss.videoarch.liveplayer.INetworkClient
                public final INetworkClient.Result doRequest(String str, String str2) {
                    String str3;
                    String strLIZ;
                    byte[] bArr;
                    HashMap map = new HashMap();
                    map.put("host", str2);
                    JSONObject jSONObject = null;
                    try {
                        try {
                            C437180GyP c437180GyPLIZ = PlayerRequestHelper.LIZ(str, map).LIZ();
                            if (c437180GyPLIZ != null && (bArr = c437180GyPLIZ.LIZIZ) != null) {
                                str3 = new String(bArr);
                                try {
                                    strLIZ = LIZ(c437180GyPLIZ.LIZ);
                                } catch (JSONException e) {
                                    e = e;
                                    strLIZ = null;
                                }
                                try {
                                    jSONObject = new JSONObject(str3);
                                } catch (JSONException e2) {
                                    e = e2;
                                    CatcherTrace.reportThrowable(e, "c.b.a.li.pl.ttl2", "dore", "org/json/JSONException", ProfileManager.VERSION);
                                    INetworkClient.Result.Builder builderNewBuilder = INetworkClient.Result.newBuilder();
                                    builderNewBuilder.setBody(str3);
                                    builderNewBuilder.setHeader(strLIZ);
                                    builderNewBuilder.setException(e);
                                    return builderNewBuilder.build();
                                }
                            } else {
                                str3 = null;
                            }
                            INetworkClient.Result.Builder builderNewBuilder2 = INetworkClient.Result.newBuilder();
                            builderNewBuilder2.setResponse(jSONObject);
                            builderNewBuilder2.setBody(str3);
                            return builderNewBuilder2.build();
                        } catch (JSONException e3) {
                            e = e3;
                            str3 = null;
                            strLIZ = null;
                        }
                    } catch (IOException e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.a.li.pl.ttl2", "dore", "java/io/IOException", ProfileManager.VERSION);
                        INetworkClient.Result.Builder builderNewBuilder3 = INetworkClient.Result.newBuilder();
                        builderNewBuilder3.setException(e4);
                        return builderNewBuilder3.build();
                    } catch (Exception e5) {
                        CatcherTrace.reportThrowable(e5, "c.b.a.li.pl.ttl2", "dore", "java/lang/Exception", ProfileManager.VERSION);
                        INetworkClient.Result.Builder builderNewBuilder4 = INetworkClient.Result.newBuilder();
                        builderNewBuilder4.setException(e5);
                        return builderNewBuilder4.build();
                    }
                }
            });
            videoLiveManager.setLiveEnsuer(new d() { // from class: X.0Zd6
                @Override // com.ss.videoarch.liveplayer.d
                public final void LIZ() {
                    Ensure.ensureNotReachHereWithLogType("LOG_TYPE_PUBLISH_FUSED_TEST", new RuntimeException("PUBLISH_FUSED_TEST_EXCEPTION"), "PUBLISH_FUSED_TEST_EXCEPTION");
                }
            });
            videoLiveManager.setObserver(this.LJI);
            u uVar = new u();
            uVar.LJ = this.LJII;
            uVar.LIZIZ = 50;
            uVar.LIZ = true;
            uVar.LIZJ = true;
            uVar.LIZLLL = "douyin_game_live";
            videoLiveManager.setConfig(uVar);
            videoLiveManager.setSettingsBundle(new ILiveSettingBundle() { // from class: X.0ZZW
                @Override // com.ss.videoarch.liveplayer.ILiveSettingBundle
                public final <T> T getSettingsValueForKey(String key, T defaultValue) {
                    T t2;
                    T settingsValueForKey;
                    T t3;
                    C0ZXR c0zxr;
                    Context context2;
                    Intrinsics.checkNotNullParameter(key, "key");
                    Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
                    if (Intrinsics.areEqual(key, "time_diff_server_and_client")) {
                        C630990OiE.LIZ.getClass();
                        return (T) Long.valueOf(C630990OiE.LIZIZ);
                    }
                    if (Intrinsics.areEqual(key, "network_type") && (context2 = this.LIZ.LIZ) != null) {
                        T t4 = (T) PlayerNetworkUtils.LIZIZ(context2);
                        if (t4 != null) {
                            return t4;
                        }
                        return defaultValue;
                    }
                    LiveStreamData liveStreamData = this.LIZ.LIZIZ.y;
                    if (liveStreamData != null && (c0zxr = liveStreamData.LIZLLL) != null && c0zxr.LIZ() == 1 && Intrinsics.areEqual(key, "live_texturerender_use_egl3")) {
                        return (T) 1;
                    }
                    if (LivePlayerBuilder.LJIIJJI.getValue().booleanValue() && Intrinsics.areEqual(key, "live_sdk_texture_render_enable") && (t3 = (T) this.LIZ.LIZIZ()) != null) {
                        return t3;
                    }
                    if (this.LIZ.LJIIIIZZ) {
                        ConcurrentHashMap<String, Object> concurrentHashMap = LivePlayerBuilder.LJIIL;
                        if (concurrentHashMap.containsKey(key)) {
                            settingsValueForKey = (T) concurrentHashMap.get(key);
                            if (settingsValueForKey != null) {
                                return (T) settingsValueForKey;
                            }
                        } else {
                            ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
                            if (iLivePlayerHostServiceHostService != null) {
                                settingsValueForKey = iLivePlayerHostServiceHostService.getSettingsValueForKey(key, defaultValue);
                                if (settingsValueForKey == null) {
                                    settingsValueForKey = defaultValue;
                                }
                                concurrentHashMap.put(key, settingsValueForKey);
                                return (T) settingsValueForKey;
                            }
                        }
                    } else {
                        ILivePlayerHostService iLivePlayerHostServiceHostService2 = LivePlayerService.INSTANCE.hostService();
                        if (iLivePlayerHostServiceHostService2 != null && (t2 = (T) iLivePlayerHostServiceHostService2.getSettingsValueForKey(key, defaultValue)) != null) {
                            return t2;
                        }
                    }
                    return defaultValue;
                }
            });
            LivePlayerAdapter livePlayerAdapter = LivePlayerAdapter.LIZ;
            final LivePlayerClient client = this.LIZIZ.g;
            Intrinsics.checkNotNullParameter(client, "client");
            videoLiveManager.setIAppInfoFetcher(new b() { // from class: X.0ZbW
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r6v2, types: [java.util.Map] */
                /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object, java.util.Map] */
                /* JADX WARN: Type inference failed for: r6v4, types: [java.util.HashMap, java.util.LinkedHashMap] */
                @Override // com.ss.videoarch.liveplayer.b
                public final HashMap<String, Object> getAppInfo() throws JSONException {
                    boolean playerLogPackageInfoOpt;
                    LivePlayerExceptionLogger livePlayerExceptionLogger;
                    C905790ZYo c905790ZYo;
                    C0ZX6 playerFeature;
                    Object feature;
                    Object feature2;
                    Map map;
                    ?? EmptyMap;
                    boolean playerLogPackageInfoOpt2;
                    C905790ZYo c905790ZYo2;
                    JSONObject jSONObject = new JSONObject();
                    LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
                    if (((PlayerFeatureConfig) livePlayerService.getConfig(PlayerFeatureConfig.class)).getEnablePlayerUsedMetrics()) {
                        C905720ZYh livePlayerLogger$live_player_impl_release = client.getLivePlayerLogger$live_player_impl_release();
                        if (livePlayerLogger$live_player_impl_release != null && (c905790ZYo2 = livePlayerLogger$live_player_impl_release.LJFF) != null) {
                            c905790ZYo2.LJIILJJIL(jSONObject);
                        }
                        C905720ZYh livePlayerLogger$live_player_impl_release2 = client.getLivePlayerLogger$live_player_impl_release();
                        if (livePlayerLogger$live_player_impl_release2 != null && livePlayerLogger$live_player_impl_release2.LIZIZ != null) {
                            C0ZZB.LIZ().getClass();
                            ILivePlayerHostService iLivePlayerHostServiceHostService = livePlayerService.hostService();
                            if (iLivePlayerHostServiceHostService != null) {
                                try {
                                    jSONObject.put("did", iLivePlayerHostServiceHostService.appLogServerDeviceID());
                                    jSONObject.put("uid", iLivePlayerHostServiceHostService.currentUserId());
                                    jSONObject.put("device_name", Build.MODEL);
                                    Context context2 = iLivePlayerHostServiceHostService.context();
                                    if (context2 != null) {
                                        PlayerApplogConfig playerApplogConfig = (PlayerApplogConfig) livePlayerService.getConfig(PlayerApplogConfig.class);
                                        if (playerApplogConfig != null) {
                                            playerLogPackageInfoOpt2 = playerApplogConfig.getPlayerLogPackageInfoOpt();
                                        } else {
                                            playerLogPackageInfoOpt2 = false;
                                        }
                                        if (playerLogPackageInfoOpt2) {
                                            jSONObject.put("app_version_four", iLivePlayerHostServiceHostService.updateVersionCode());
                                        } else if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context2.getPackageManager(), context2.getPackageName(), 128).metaData != null) {
                                            jSONObject.put("app_version_four", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context2.getPackageManager(), context2.getPackageName(), 128).metaData.getInt("UPDATE_VERSION_CODE"));
                                        }
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.li.pl.liv486", "packUsedLogParam", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("vqos log error : ");
                                    sb.append(e.toString());
                                    C0ZZ2.LIZLLL(StringBuilderCache.release(sb));
                                }
                            }
                        }
                    } else {
                        C905720ZYh livePlayerLogger$live_player_impl_release3 = client.getLivePlayerLogger$live_player_impl_release();
                        if (livePlayerLogger$live_player_impl_release3 != null && (c905790ZYo = livePlayerLogger$live_player_impl_release3.LJFF) != null) {
                            c905790ZYo.LJIILIIL(jSONObject);
                        }
                        C905720ZYh livePlayerLogger$live_player_impl_release4 = client.getLivePlayerLogger$live_player_impl_release();
                        if (livePlayerLogger$live_player_impl_release4 != null && (livePlayerExceptionLogger = livePlayerLogger$live_player_impl_release4.LIZLLL) != null) {
                            livePlayerExceptionLogger.LIZIZ(jSONObject);
                        }
                        C905720ZYh livePlayerLogger$live_player_impl_release5 = client.getLivePlayerLogger$live_player_impl_release();
                        if (livePlayerLogger$live_player_impl_release5 != null && livePlayerLogger$live_player_impl_release5.LIZIZ != null) {
                            C906910ZbC c906910ZbCLIZ = C0ZZB.LIZ();
                            c906910ZbCLIZ.getClass();
                            ILivePlayerHostService iLivePlayerHostServiceHostService2 = livePlayerService.hostService();
                            if (iLivePlayerHostServiceHostService2 != null) {
                                try {
                                    Context context3 = iLivePlayerHostServiceHostService2.context();
                                    PlayerApplogConfig playerApplogConfig2 = (PlayerApplogConfig) livePlayerService.getConfig(PlayerApplogConfig.class);
                                    if (playerApplogConfig2 != null) {
                                        playerLogPackageInfoOpt = playerApplogConfig2.getPlayerLogPackageInfoOpt();
                                    } else {
                                        playerLogPackageInfoOpt = false;
                                    }
                                    jSONObject.put("channel", iLivePlayerHostServiceHostService2.channel());
                                    jSONObject.put("device_name", Build.MODEL);
                                    jSONObject.put("did", iLivePlayerHostServiceHostService2.appLogServerDeviceID());
                                    jSONObject.put("uid", iLivePlayerHostServiceHostService2.currentUserId());
                                    jSONObject.put("net_type", PlayerNetworkUtils.LIZIZ(context3));
                                    jSONObject.put("net_des", PlayerNetworkUtils.LIZ());
                                    if (playerLogPackageInfoOpt) {
                                        jSONObject.put("app_version_four", iLivePlayerHostServiceHostService2.updateVersionCode());
                                    } else if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context3.getPackageManager(), context3.getPackageName(), 128).metaData != null) {
                                        jSONObject.put("app_version_four", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context3.getPackageManager(), context3.getPackageName(), 128).metaData.getInt("UPDATE_VERSION_CODE"));
                                    }
                                    jSONObject.put("screen_height", c906910ZbCLIZ.LIZJ);
                                    jSONObject.put("screen_width", c906910ZbCLIZ.LIZLLL);
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.a.li.pl.liv486", "pac1lpar", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("vqos log error : ");
                                    sb2.append(e2.toString());
                                    C0ZZ2.LIZLLL(StringBuilderCache.release(sb2));
                                }
                            }
                        }
                    }
                    Iterator<String> itKeys = jSONObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    HashMap map2 = new HashMap();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        String string = JSONObjectProtectorUtils.getString(jSONObject, next);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        map2.put(next, string);
                    }
                    LivePlayerService livePlayerService2 = LivePlayerService.INSTANCE;
                    if (((PlayerFeatureConfig) livePlayerService2.getConfig(PlayerFeatureConfig.class)).getEnablePlayerPerformanceData()) {
                        C0ZX6 playerFeature2 = livePlayerService2.getPlayerFeature();
                        if (playerFeature2 != null && (feature2 = playerFeature2.getFeature("livesdk_performance_monitor_base_new", new HashMap())) != null) {
                            Set of = SetsKt__SetsKt.setOf((Object[]) new String[]{"resolution_ui_name", "cpu_rate", "gpu_usage", "mem_pss_total", "battery_state_android", "battery_level", "temperature_android", "stall_ui_count", "stall_ui_duration", "stall_ui_minor_rate", "stall_ui_slight_rate", "stall_ui_moderate_rate", "stall_ui_serious_rate", "stall_ui_rate", "stall_ui_rate_new", "mem_device_total", "mem_device_available", "mem_device_threshold"});
                            if (feature2 instanceof Map) {
                                map = (Map) feature2;
                            } else {
                                map = null;
                            }
                            if (map != null) {
                                EmptyMap = new LinkedHashMap();
                                for (Map.Entry entry : map.entrySet()) {
                                    if (CollectionsKt___CollectionsKt.contains(of, entry.getKey())) {
                                        EmptyMap.put(entry.getKey(), entry.getValue());
                                    }
                                }
                            } else {
                                EmptyMap = MapsKt__MapsKt.emptyMap();
                            }
                            if (!EmptyMap.isEmpty()) {
                                map2.put("live_base_new", EmptyMap);
                            }
                        }
                    } else if (((PlayerFeatureConfig) livePlayerService2.getConfig(PlayerFeatureConfig.class)).getEnablePlayerBasenew() && (playerFeature = livePlayerService2.getPlayerFeature()) != null && (feature = playerFeature.getFeature("livesdk_performance_monitor_base_new", new HashMap())) != null) {
                        map2.put("live_base_new", feature);
                        return map2;
                    }
                    return map2;
                }

                @Override // com.ss.videoarch.liveplayer.b
                public final HashMap<String, Object> LIZ(VeLivePlayerDef$VeLivePlayerEffectType veLivePlayerDef$VeLivePlayerEffectType, String str) {
                    String effectModelFilePath;
                    HashMap<String, Object> map = new HashMap<>();
                    int i2 = 0;
                    if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                        ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
                        if (iLivePlayerHostServiceHostService != null) {
                            effectModelFilePath = iLivePlayerHostServiceHostService.getEffectModelFilePath(str);
                            if (effectModelFilePath != null) {
                                i2 = 1;
                            }
                        } else {
                            effectModelFilePath = null;
                        }
                        map.put("status", Integer.valueOf(i2));
                        if (effectModelFilePath != null) {
                            map.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, effectModelFilePath);
                        }
                    }
                    return map;
                }
            });
            videoLiveManager.setHWBRenderListener(this.LJFF);
            Build = videoLiveManager;
        } else {
            Context context2 = this.LIZIZ.a;
            if (context2 != null) {
                applicationContext = context2.getApplicationContext();
            } else {
                applicationContext = null;
            }
            VideoLiveManager.Builder builderNewBuilder = VideoLiveManager.newBuilder(applicationContext);
            builderNewBuilder.setRetryTimeout(this.LJII);
            builderNewBuilder.setNetworkClient(new INetworkClient() { // from class: X.0GyO
                @Override // com.ss.videoarch.liveplayer.INetworkClient
                public final INetworkClient.Result doPost(String str, String str2) {
                    return null;
                }

                public static String LIZ(List list2) {
                    if (list2 == null) {
                        return null;
                    }
                    StringBuilder sb = new StringBuilder();
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        PlayerNameValuePair playerNameValuePair = (PlayerNameValuePair) it.next();
                        sb.append(playerNameValuePair.getName());
                        sb.append(": ");
                        sb.append(playerNameValuePair.getValue());
                        sb.append("\n");
                    }
                    return sb.toString();
                }

                @Override // com.ss.videoarch.liveplayer.INetworkClient
                public final INetworkClient.Result doRequest(String str, String str2) {
                    String str3;
                    String strLIZ;
                    byte[] bArr;
                    HashMap map = new HashMap();
                    map.put("host", str2);
                    JSONObject jSONObject = null;
                    try {
                        try {
                            C437180GyP c437180GyPLIZ = PlayerRequestHelper.LIZ(str, map).LIZ();
                            if (c437180GyPLIZ != null && (bArr = c437180GyPLIZ.LIZIZ) != null) {
                                str3 = new String(bArr);
                                try {
                                    strLIZ = LIZ(c437180GyPLIZ.LIZ);
                                } catch (JSONException e) {
                                    e = e;
                                    strLIZ = null;
                                }
                                try {
                                    jSONObject = new JSONObject(str3);
                                } catch (JSONException e2) {
                                    e = e2;
                                    CatcherTrace.reportThrowable(e, "c.b.a.li.pl.ttl2", "dore", "org/json/JSONException", ProfileManager.VERSION);
                                    INetworkClient.Result.Builder builderNewBuilder2 = INetworkClient.Result.newBuilder();
                                    builderNewBuilder2.setBody(str3);
                                    builderNewBuilder2.setHeader(strLIZ);
                                    builderNewBuilder2.setException(e);
                                    return builderNewBuilder2.build();
                                }
                            } else {
                                str3 = null;
                            }
                            INetworkClient.Result.Builder builderNewBuilder22 = INetworkClient.Result.newBuilder();
                            builderNewBuilder22.setResponse(jSONObject);
                            builderNewBuilder22.setBody(str3);
                            return builderNewBuilder22.build();
                        } catch (JSONException e3) {
                            e = e3;
                            str3 = null;
                            strLIZ = null;
                        }
                    } catch (IOException e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.a.li.pl.ttl2", "dore", "java/io/IOException", ProfileManager.VERSION);
                        INetworkClient.Result.Builder builderNewBuilder3 = INetworkClient.Result.newBuilder();
                        builderNewBuilder3.setException(e4);
                        return builderNewBuilder3.build();
                    } catch (Exception e5) {
                        CatcherTrace.reportThrowable(e5, "c.b.a.li.pl.ttl2", "dore", "java/lang/Exception", ProfileManager.VERSION);
                        INetworkClient.Result.Builder builderNewBuilder4 = INetworkClient.Result.newBuilder();
                        builderNewBuilder4.setException(e5);
                        return builderNewBuilder4.build();
                    }
                }
            });
            builderNewBuilder.setForceHttpDns(false);
            builderNewBuilder.setForceTTNetHttpDns(false);
            builderNewBuilder.setPlayerType(1);
            builderNewBuilder.setListener(this.LJ);
            final C905480ZXj c905480ZXj = this.LIZIZ;
            builderNewBuilder.setLoudnessObserver(new ILiveListener.a(c905480ZXj) { // from class: X.0ZYF
                public final C905480ZXj LIZ;

                {
                    Intrinsics.checkNotNullParameter(c905480ZXj, "playerContext");
                    this.LIZ = c905480ZXj;
                }

                @Override // com.ss.videoarch.liveplayer.ILiveListener.a
                public final void LIZ(float f, float f2, float f3, boolean z2) {
                    p5 p5Var = this.LIZ.G;
                    p5Var.LIZ = Float.valueOf(f);
                    p5Var.LIZIZ = Float.valueOf(f2);
                    p5Var.LIZJ = Float.valueOf(f3);
                    p5Var.LIZLLL = Boolean.valueOf(z2);
                }
            });
            builderNewBuilder.setIHardwareRenderListener(this.LJFF);
            builderNewBuilder.setSettingsBundle(new ILiveSettingBundle() { // from class: X.0ZZX
                @Override // com.ss.videoarch.liveplayer.ILiveSettingBundle
                public final <T> T getSettingsValueForKey(String key, T defaultValue) {
                    T t2;
                    T settingsValueForKey;
                    T t3;
                    C0ZXR c0zxr;
                    Context context3;
                    Intrinsics.checkNotNullParameter(key, "key");
                    Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
                    if (Intrinsics.areEqual(key, "time_diff_server_and_client")) {
                        C630990OiE.LIZ.getClass();
                        return (T) Long.valueOf(C630990OiE.LIZIZ);
                    }
                    if (Intrinsics.areEqual(key, "network_type") && (context3 = this.LIZ.LIZ) != null) {
                        T t4 = (T) PlayerNetworkUtils.LIZIZ(context3);
                        if (t4 != null) {
                            return t4;
                        }
                        return defaultValue;
                    }
                    LiveStreamData liveStreamData = this.LIZ.LIZIZ.y;
                    if (liveStreamData != null && (c0zxr = liveStreamData.LIZLLL) != null && c0zxr.LIZ() == 1 && Intrinsics.areEqual(key, "live_texturerender_use_egl3")) {
                        return (T) 1;
                    }
                    if (LivePlayerBuilder.LJIIJJI.getValue().booleanValue() && Intrinsics.areEqual(key, "live_sdk_texture_render_enable") && (t3 = (T) this.LIZ.LIZIZ()) != null) {
                        return t3;
                    }
                    if (this.LIZ.LJIIIIZZ) {
                        ConcurrentHashMap<String, Object> concurrentHashMap = LivePlayerBuilder.LJIIL;
                        if (concurrentHashMap.containsKey(key)) {
                            settingsValueForKey = (T) concurrentHashMap.get(key);
                            if (settingsValueForKey != null) {
                                return (T) settingsValueForKey;
                            }
                        } else {
                            ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
                            if (iLivePlayerHostServiceHostService != null) {
                                settingsValueForKey = iLivePlayerHostServiceHostService.getSettingsValueForKey(key, defaultValue);
                                if (settingsValueForKey == null) {
                                    settingsValueForKey = defaultValue;
                                }
                                concurrentHashMap.put(key, settingsValueForKey);
                                return (T) settingsValueForKey;
                            }
                        }
                    } else {
                        ILivePlayerHostService iLivePlayerHostServiceHostService2 = LivePlayerService.INSTANCE.hostService();
                        if (iLivePlayerHostServiceHostService2 != null && (t2 = (T) iLivePlayerHostServiceHostService2.getSettingsValueForKey(key, defaultValue)) != null) {
                            return t2;
                        }
                    }
                    return defaultValue;
                }
            });
            builderNewBuilder.setEnsurerListener(new d() { // from class: X.0Zd6
                @Override // com.ss.videoarch.liveplayer.d
                public final void LIZ() {
                    Ensure.ensureNotReachHereWithLogType("LOG_TYPE_PUBLISH_FUSED_TEST", new RuntimeException("PUBLISH_FUSED_TEST_EXCEPTION"), "PUBLISH_FUSED_TEST_EXCEPTION");
                }
            });
            LivePlayerAdapter livePlayerAdapter2 = LivePlayerAdapter.LIZ;
            final LivePlayerClient client2 = this.LIZIZ.g;
            Intrinsics.checkNotNullParameter(client2, "client");
            builderNewBuilder.setAppInfoFecther(new b() { // from class: X.0ZbV
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r6v2, types: [java.util.Map] */
                /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object, java.util.Map] */
                /* JADX WARN: Type inference failed for: r6v4, types: [java.util.HashMap, java.util.LinkedHashMap] */
                @Override // com.ss.videoarch.liveplayer.b
                public final HashMap<String, Object> getAppInfo() throws JSONException {
                    boolean playerLogPackageInfoOpt;
                    LivePlayerExceptionLogger livePlayerExceptionLogger;
                    C905790ZYo c905790ZYo;
                    C0ZX6 playerFeature;
                    Object feature;
                    Object feature2;
                    Map map;
                    ?? EmptyMap;
                    boolean playerLogPackageInfoOpt2;
                    C905790ZYo c905790ZYo2;
                    JSONObject jSONObject = new JSONObject();
                    LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
                    if (((PlayerFeatureConfig) livePlayerService.getConfig(PlayerFeatureConfig.class)).getEnablePlayerUsedMetrics()) {
                        C905720ZYh livePlayerLogger$live_player_impl_release = client2.getLivePlayerLogger$live_player_impl_release();
                        if (livePlayerLogger$live_player_impl_release != null && (c905790ZYo2 = livePlayerLogger$live_player_impl_release.LJFF) != null) {
                            c905790ZYo2.LJIILJJIL(jSONObject);
                        }
                        C905720ZYh livePlayerLogger$live_player_impl_release2 = client2.getLivePlayerLogger$live_player_impl_release();
                        if (livePlayerLogger$live_player_impl_release2 != null && livePlayerLogger$live_player_impl_release2.LIZIZ != null) {
                            C0ZZB.LIZ().getClass();
                            ILivePlayerHostService iLivePlayerHostServiceHostService = livePlayerService.hostService();
                            if (iLivePlayerHostServiceHostService != null) {
                                try {
                                    jSONObject.put("did", iLivePlayerHostServiceHostService.appLogServerDeviceID());
                                    jSONObject.put("uid", iLivePlayerHostServiceHostService.currentUserId());
                                    jSONObject.put("device_name", Build.MODEL);
                                    Context context3 = iLivePlayerHostServiceHostService.context();
                                    if (context3 != null) {
                                        PlayerApplogConfig playerApplogConfig = (PlayerApplogConfig) livePlayerService.getConfig(PlayerApplogConfig.class);
                                        if (playerApplogConfig != null) {
                                            playerLogPackageInfoOpt2 = playerApplogConfig.getPlayerLogPackageInfoOpt();
                                        } else {
                                            playerLogPackageInfoOpt2 = false;
                                        }
                                        if (playerLogPackageInfoOpt2) {
                                            jSONObject.put("app_version_four", iLivePlayerHostServiceHostService.updateVersionCode());
                                        } else if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context3.getPackageManager(), context3.getPackageName(), 128).metaData != null) {
                                            jSONObject.put("app_version_four", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context3.getPackageManager(), context3.getPackageName(), 128).metaData.getInt("UPDATE_VERSION_CODE"));
                                        }
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.li.pl.liv486", "packUsedLogParam", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("vqos log error : ");
                                    sb.append(e.toString());
                                    C0ZZ2.LIZLLL(StringBuilderCache.release(sb));
                                }
                            }
                        }
                    } else {
                        C905720ZYh livePlayerLogger$live_player_impl_release3 = client2.getLivePlayerLogger$live_player_impl_release();
                        if (livePlayerLogger$live_player_impl_release3 != null && (c905790ZYo = livePlayerLogger$live_player_impl_release3.LJFF) != null) {
                            c905790ZYo.LJIILIIL(jSONObject);
                        }
                        C905720ZYh livePlayerLogger$live_player_impl_release4 = client2.getLivePlayerLogger$live_player_impl_release();
                        if (livePlayerLogger$live_player_impl_release4 != null && (livePlayerExceptionLogger = livePlayerLogger$live_player_impl_release4.LIZLLL) != null) {
                            livePlayerExceptionLogger.LIZIZ(jSONObject);
                        }
                        C905720ZYh livePlayerLogger$live_player_impl_release5 = client2.getLivePlayerLogger$live_player_impl_release();
                        if (livePlayerLogger$live_player_impl_release5 != null && livePlayerLogger$live_player_impl_release5.LIZIZ != null) {
                            C906910ZbC c906910ZbCLIZ = C0ZZB.LIZ();
                            c906910ZbCLIZ.getClass();
                            ILivePlayerHostService iLivePlayerHostServiceHostService2 = livePlayerService.hostService();
                            if (iLivePlayerHostServiceHostService2 != null) {
                                try {
                                    Context context4 = iLivePlayerHostServiceHostService2.context();
                                    PlayerApplogConfig playerApplogConfig2 = (PlayerApplogConfig) livePlayerService.getConfig(PlayerApplogConfig.class);
                                    if (playerApplogConfig2 != null) {
                                        playerLogPackageInfoOpt = playerApplogConfig2.getPlayerLogPackageInfoOpt();
                                    } else {
                                        playerLogPackageInfoOpt = false;
                                    }
                                    jSONObject.put("channel", iLivePlayerHostServiceHostService2.channel());
                                    jSONObject.put("device_name", Build.MODEL);
                                    jSONObject.put("did", iLivePlayerHostServiceHostService2.appLogServerDeviceID());
                                    jSONObject.put("uid", iLivePlayerHostServiceHostService2.currentUserId());
                                    jSONObject.put("net_type", PlayerNetworkUtils.LIZIZ(context4));
                                    jSONObject.put("net_des", PlayerNetworkUtils.LIZ());
                                    if (playerLogPackageInfoOpt) {
                                        jSONObject.put("app_version_four", iLivePlayerHostServiceHostService2.updateVersionCode());
                                    } else if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context4.getPackageManager(), context4.getPackageName(), 128).metaData != null) {
                                        jSONObject.put("app_version_four", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context4.getPackageManager(), context4.getPackageName(), 128).metaData.getInt("UPDATE_VERSION_CODE"));
                                    }
                                    jSONObject.put("screen_height", c906910ZbCLIZ.LIZJ);
                                    jSONObject.put("screen_width", c906910ZbCLIZ.LIZLLL);
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.a.li.pl.liv486", "pac1lpar", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("vqos log error : ");
                                    sb2.append(e2.toString());
                                    C0ZZ2.LIZLLL(StringBuilderCache.release(sb2));
                                }
                            }
                        }
                    }
                    Iterator<String> itKeys = jSONObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    HashMap map2 = new HashMap();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        String string = JSONObjectProtectorUtils.getString(jSONObject, next);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        map2.put(next, string);
                    }
                    LivePlayerService livePlayerService2 = LivePlayerService.INSTANCE;
                    if (((PlayerFeatureConfig) livePlayerService2.getConfig(PlayerFeatureConfig.class)).getEnablePlayerPerformanceData()) {
                        C0ZX6 playerFeature2 = livePlayerService2.getPlayerFeature();
                        if (playerFeature2 != null && (feature2 = playerFeature2.getFeature("livesdk_performance_monitor_base_new", new HashMap())) != null) {
                            Set of = SetsKt__SetsKt.setOf((Object[]) new String[]{"cpu_rate", "gpu_usage", "mem_pss_total", "battery_state_android", "battery_level", "temperature_android"});
                            if (feature2 instanceof Map) {
                                map = (Map) feature2;
                            } else {
                                map = null;
                            }
                            if (map != null) {
                                EmptyMap = new LinkedHashMap();
                                for (Map.Entry entry : map.entrySet()) {
                                    if (CollectionsKt___CollectionsKt.contains(of, entry.getKey())) {
                                        EmptyMap.put(entry.getKey(), entry.getValue());
                                    }
                                }
                            } else {
                                EmptyMap = MapsKt__MapsKt.emptyMap();
                            }
                            if (!EmptyMap.isEmpty()) {
                                map2.put("live_base_new", EmptyMap);
                            }
                        }
                    } else if (((PlayerFeatureConfig) livePlayerService2.getConfig(PlayerFeatureConfig.class)).getEnablePlayerBasenew() && (playerFeature = livePlayerService2.getPlayerFeature()) != null && (feature = playerFeature.getFeature("livesdk_performance_monitor_base_new", new HashMap())) != null) {
                        map2.put("live_base_new", feature);
                        return map2;
                    }
                    return map2;
                }

                @Override // com.ss.videoarch.liveplayer.b
                public final HashMap<String, Object> LIZ(VeLivePlayerDef$VeLivePlayerEffectType effectType, String modelName) {
                    Intrinsics.checkNotNullParameter(effectType, "effectType");
                    Intrinsics.checkNotNullParameter(modelName, "modelName");
                    return new HashMap<>();
                }
            });
            Build = builderNewBuilder.build();
        }
        LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
        if (((C0ZZ9) livePlayerService.getConfig(C0ZZ9.class)).LJII()) {
            Build.enableUploadSessionSeries();
        }
        ILivePlayerHostService iLivePlayerHostServiceHostService = livePlayerService.hostService();
        if (iLivePlayerHostServiceHostService != null) {
            IsFreeFlow = iLivePlayerHostServiceHostService.isFreeFlow();
        } else {
            IsFreeFlow = 0;
        }
        C442780HHt c442780HHt = (C442780HHt) livePlayerService.getConfig(C442780HHt.class);
        if (c442780HHt.LIZ) {
            if (IsFreeFlow != 0 && !c442780HHt.LIZIZ) {
                Context context3 = this.LIZIZ.a;
                String str = PlayerNetworkUtils.LIZ;
                try {
                    NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context3.getSystemService("connectivity"));
                    if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                        if (1 == networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType()) {
                            Build.setDns(LivePlayerService.INSTANCE.dnsOptimizer().LIZ());
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.pl.ut.pla8", "iswif", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else {
                Build.setDns(LivePlayerService.INSTANCE.dnsOptimizer().LIZ());
            }
        }
        LivePlayerService livePlayerService2 = LivePlayerService.INSTANCE;
        if (((C0ZZ9) livePlayerService2.getConfig(C0ZZ9.class)).LJFF()) {
            Build.setIntOption(39, 1);
        }
        if (((C0ZZ9) livePlayerService2.getConfig(C0ZZ9.class)).LJ()) {
            Bundle bundle = new Bundle();
            bundle.putInt("action", 21);
            bundle.putInt("effect_type", 10);
            bundle.putInt("use_effect", 0);
            bundle.putFloat("strength", this.LIZLLL);
            Build.setTextureRenderEffect(bundle);
        }
        if (((PlayerConfig) livePlayerService2.getConfig(PlayerConfig.class)).getExtraSurface()) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("action", 21);
            bundle2.putInt("use_effect", 1);
            bundle2.putInt("effect_type", 11);
            bundle2.putFloat("x", 0.0f);
            bundle2.putFloat("y", 0.0f);
            bundle2.putFloat("width", 1.0f);
            bundle2.putFloat("height", 1.0f);
            Build.setTextureRenderEffect(bundle2);
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        ?? r4 = Unit.INSTANCE;
        callResult.value = r4;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = r4;
            z = false;
        } else {
            z = true;
        }
        callScope.getCallResult();
        if (z) {
            if (((PlayerOptimizeConfig) livePlayerService2.getConfig(PlayerOptimizeConfig.class)).getDisableVoiceBalanceOpt()) {
                Build.setIntOption(111, 0);
                LivePlayerClient livePlayerClient = this.LIZIZ.g;
                IPlayerFeature.LIZ.getClass();
                livePlayerClient.registerPlayerFeature(IPlayerFeature.Companion.LIZIZ("disable_voice_balance"));
            } else {
                Build.setIntOption(111, 1);
            }
        }
        int i2 = this.LIZIZ.u;
        if (i2 != -1) {
            if (i2 != 1) {
                if (i2 != 2) {
                    LivePlayerAdapter livePlayerAdapter3 = LivePlayerAdapter.LIZ;
                    if (Build != 0) {
                        Build.setIntOption(132, 0);
                    }
                } else {
                    LivePlayerAdapter livePlayerAdapter4 = LivePlayerAdapter.LIZ;
                    if (Build != 0) {
                        Build.setIntOption(132, 0);
                    }
                }
            } else {
                LivePlayerAdapter livePlayerAdapter5 = LivePlayerAdapter.LIZ;
                if (Build != 0) {
                    Build.setIntOption(132, 1);
                }
            }
        }
        if (LivePlayerConfigSettings.LIVE_ENABLE_PLAYER_DROP_FRAME.getValue().intValue() > 0) {
            LivePlayerAdapter livePlayerAdapter6 = LivePlayerAdapter.LIZ;
            if (Build != 0) {
                Build.setIntOption(138, 1);
            }
            C905480ZXj c905480ZXj2 = this.LIZIZ;
            int i3 = c905480ZXj2.v;
            int i4 = c905480ZXj2.w;
            if (i3 == -1) {
                if (Build != 0) {
                    Build.setIntOption(139, i3);
                }
            } else if (i3 >= 0 && Build != 0) {
                Build.setIntOption(139, i3);
            }
            if (i4 >= 0 && Build != 0) {
                Build.setIntOption(140, i4);
            }
        }
        Build.setIntOption(85, IsFreeFlow);
        ILivePlayerHostService iLivePlayerHostServiceHostService2 = livePlayerService2.hostService();
        if (iLivePlayerHostServiceHostService2 != null && (colorWeakModelEffectInfo = iLivePlayerHostServiceHostService2.getColorWeakModelEffectInfo()) != null && colorWeakModelEffectInfo.LIZJ && (list = colorWeakModelEffectInfo.LIZIZ) != null && !list.isEmpty()) {
            Build.setIntOption(94, 1);
            Bundle bundle3 = new Bundle();
            bundle3.putInt("action", 21);
            bundle3.putInt("effect_type", 2);
            bundle3.putInt("use_effect", 1);
            HashMap map = new HashMap();
            List<Bitmap> list2 = colorWeakModelEffectInfo.LIZIZ;
            if (list2 != null) {
                int i5 = 0;
                for (Object obj : list2) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    map.put(Integer.valueOf(i5), obj);
                    i5 = i6;
                }
            }
            HashMap map2 = new HashMap();
            List<Float> list3 = colorWeakModelEffectInfo.LIZ;
            if (list3 != null) {
                for (Object obj2 : list3) {
                    int i7 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    map2.put(Integer.valueOf(i), Float.valueOf(((Number) obj2).floatValue()));
                    i = i7;
                }
            }
            bundle3.putSerializable("lut_bitmap_multi", map);
            bundle3.putSerializable("strength_multi", map2);
            Build.setTextureRenderEffect(bundle3);
            C905480ZXj c905480ZXj3 = this.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enable colorWeakModel -> bitmap size : ");
            sb.append(map.size());
            sb.append(" , strengthMap : ");
            sb.append(map2);
            c905480ZXj3.LIZIZ(StringBuilderCache.release(sb), true);
            LivePlayerClient livePlayerClient2 = this.LIZIZ.g;
            IPlayerFeature.LIZ.getClass();
            livePlayerClient2.registerPlayerFeature(IPlayerFeature.Companion.LIZ("color_weak_mode"));
        }
        C905610ZXw costTracer2 = this.LIZIZ.g.getCostTracer();
        if (costTracer2 != null) {
            costTracer2.LIZIZ("create_live_player");
        }
        Intrinsics.checkNotNull(Build);
        return Build;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [com.bytedance.android.livesdk.player.LivePlayerBuilder$eventNotifier$1] */
    public LivePlayerBuilder(Context context, C905480ZXj playerContext, ILivePlayerClient client) {
        boolean zBooleanValue;
        ILivePlayerHostService iLivePlayerHostServiceHostService;
        Boolean bool;
        Intrinsics.checkNotNullParameter(playerContext, "playerContext");
        Intrinsics.checkNotNullParameter(client, "client");
        this.LIZ = context;
        this.LIZIZ = playerContext;
        this.LIZJ = client;
        this.LIZLLL = 20.0f;
        new SparseIntArray();
        this.LJII = 300000;
        LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
        if (livePlayerService != null && (iLivePlayerHostServiceHostService = livePlayerService.hostService()) != null && (bool = (Boolean) iLivePlayerHostServiceHostService.getSettingsValueForKey("live_player_setting_cache_opt", Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.LJIIIIZZ = zBooleanValue;
        this.LJIIIZ = new InterfaceC904460ZTl() { // from class: com.bytedance.android.livesdk.player.LivePlayerBuilder$eventNotifier$1
            @Override // X.InterfaceC904460ZTl
            public final void LIZ() {
                C903550ZPy.LJ(0L, false, false, new ALambdaS853S0100000_22(this.LIZ, 400), 7);
            }
        };
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(519));
    }
}
