package com.bytedance.gamecp.cloudgame_impl;

import X.C09RY;
import X.C09SB;
import X.C09SD;
import X.C09U5;
import X.C0X58;
import X.C124M;
import X.C124W;
import X.C125E;
import X.C1478570oTE;
import X.C1791230wbW;
import X.C19603311g4;
import X.C19604111gC;
import X.C19612611hZ;
import X.C19613911hm;
import X.C19721011z3;
import X.C19724611zd;
import X.C197271120c;
import X.C197347123a;
import X.C197348123b;
import X.C197349123c;
import X.C197352123f;
import X.C197358123l;
import X.C197366123t;
import X.C197387124o;
import X.C197424125z;
import X.C19758012Bz;
import X.C1EWE;
import X.C1IFS;
import X.C2413709Rc;
import X.C2415409Rt;
import X.C2420809Tv;
import X.C2538709qQ;
import X.C2545309rU;
import X.C2547009rl;
import X.C461940HxF;
import X.C826900WPd;
import X.InterfaceC1094740eU9;
import X.InterfaceC197359123m;
import X.InterfaceC197361123o;
import X.InterfaceC197443126s;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService;
import com.bytedance.android.gamecp.base.core.service.depend.IGameCloudGameStatusListener;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.common.utils.Sp;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.cloudgame.IFeatureService;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.android.gamecp.host_api.cloudgame.RtcConfigure;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.util.UrlBuilder;
import com.bytedance.gamecp.cloudgame_impl.dialog.CloudGameForbiddenDialog;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGamePayHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.DownloadProvider;
import com.bytedance.gamecp.cloudgame_impl.helper.performance.FeatureHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.performance.precise.PreciseExposureHelper;
import com.bytedance.gamecp.cloudgame_impl.instance.CGInstanceManagerV2;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGCoreProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGDirectPlayCardProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGLauncherProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeContainerProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.launch.CGQueueProvider;
import com.bytedance.gamecp.cloudgame_impl.utils.PreCheckUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS128S1100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GameCpCloudGameService implements IGameCpCloudGameService {
    public final String TAG = "GameCpCloudGameService";
    public long lastTriggerLoadingTime;
    public CloudGamePayHelper payHelper;

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService
    public void closeLiveCloudGame(String gameId, String from, int i) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(from, "from");
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService
    public void userExecInstall() {
        DownloadProvider.r = true;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService
    public boolean userHasExecInstall() {
        return DownloadProvider.r;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService
    public String getCloudGameSchemaHost() {
        return C19724611zd.LIZ();
    }

    public void closeAllGame() {
        InterfaceC197359123m.LIZ.getClass();
        CGInstanceManagerV2.LIZIZ.LIZ();
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService
    public Observable<C197271120c> registerCloudGameLaunchResult() {
        Observable<C197271120c> observableLIZJ = C1478570oTE.LIZ().LIZJ(C197271120c.class);
        Intrinsics.checkNotNullExpressionValue(observableLIZJ, "register(...)");
        return observableLIZJ;
    }

    public boolean isPluginReady() {
        IXPlayApiForLive iXPlayApiForLiveLJJIII = HostProxy.getHostService().getCloudGameService().LJJIII();
        if (iXPlayApiForLiveLJJIII == null || !iXPlayApiForLiveLJJIII.checkPluginReady()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService
    public boolean hasGameQueuing() {
        Collection<C197352123f> collectionValues = CGInstanceManagerV2.LIZJ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            CGQueueProvider cGQueueProvider = (CGQueueProvider) ((C197352123f) it.next()).LIZ.LIZ.LIZIZ(Reflection.getOrCreateKotlinClass(CGQueueProvider.class));
            if (cGQueueProvider != null && cGQueueProvider.LJJJJZI() != null) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService
    public boolean hasGameRunning() {
        InterfaceC197359123m.LIZ.getClass();
        Collection<C197352123f> collectionValues = CGInstanceManagerV2.LIZJ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            CGCoreProvider cGCoreProvider = (CGCoreProvider) ((C197352123f) it.next()).LIZ.LIZ.LIZIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class));
            if (cGCoreProvider != null && cGCoreProvider.LJJLI()) {
                return true;
            }
        }
        return false;
    }

    public GameCpCloudGameService() {
        C2545309rU.LJ.LIZIZ();
        if (Intrinsics.areEqual("modelx", "modelx")) {
            C09U5.LJ.LIZIZ();
            C2413709Rc.LJ.LIZIZ();
            C09RY.LJ.LIZIZ();
            C2420809Tv.LJ.LIZIZ();
            C09SB.LJ.LIZIZ();
            C2547009rl.LJ.LIZIZ();
            C2415409Rt.LJ.LIZIZ();
            C1IFS.LJ.LIZIZ();
            C2538709qQ.LJ.LIZIZ();
            C09SD.LJ.LIZIZ();
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService
    public boolean isShow() {
        boolean z;
        InterfaceC197359123m.LIZ.getClass();
        Collection<C197352123f> collectionValues = CGInstanceManagerV2.LIZJ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (true) {
            z = false;
            if (!it.hasNext()) {
                break;
            }
            CGRuntimeContainerProvider cGRuntimeContainerProvider = (CGRuntimeContainerProvider) ((C197352123f) it.next()).LIZ.LIZ.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContainerProvider.class));
            if (cGRuntimeContainerProvider != null && cGRuntimeContainerProvider.b) {
                z = true;
                break;
            }
        }
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isShow ");
        sb.append(z);
        C1EWE.LIZIZ(4, str, StringBuilderCache.release(sb));
        return z;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService
    public void preloadCloudGamePlugin() {
        if (!new SettingKey<Boolean>() { // from class: X.0FqH
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastTriggerLoadingTime < 1000) {
            C197347123a.LIZJ("preloadCloudGamePlugin, Trigger Plugin load too often");
            return;
        }
        this.lastTriggerLoadingTime = jCurrentTimeMillis;
        IXPlayApiForLive iXPlayApiForLiveLJJIII = HostProxy.getHostService().getCloudGameService().LJJIII();
        if (iXPlayApiForLiveLJJIII != null && !iXPlayApiForLiveLJJIII.isPluginInstalled()) {
            C197347123a.LIZJ("preloadCloudGamePlugin, cloud plugin not install, install it");
            iXPlayApiForLiveLJJIII.installPlugin(true, new IXPlayApiForLive.IPluginInstallListener() { // from class: X.123g
                @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IPluginInstallListener
                public final void onSuccess(String str, boolean z) {
                    C197347123a.LIZJ("preloadCloudGamePlugin, cloud plugin install success");
                }

                @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IPluginInstallListener
                public final void onFailed(String str, boolean z, int i) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("preloadCloudGamePlugin, cloud plugin install fail, errorCode = ");
                    sb.append(i);
                    C197347123a.LIZJ(StringBuilderCache.release(sb));
                }
            });
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService
    public boolean hasLogin() throws IllegalAccessException, InstantiationException {
        Object objNewInstance;
        SharedPreferences sharedPreferencesLIZIZ = Sp.LIZIZ();
        Object obj = null;
        if (Boolean.class == String.class) {
            String strLIZLLL = C1791230wbW.LIZLLL(sharedPreferencesLIZIZ, "key_cloud_game_has_login");
            if (strLIZLLL instanceof Boolean) {
                obj = strLIZLLL;
            }
            objNewInstance = (Boolean) obj;
        } else if (Boolean.class == Boolean.class) {
            objNewInstance = Boolean.valueOf(C1791230wbW.LJFF(sharedPreferencesLIZIZ, "key_cloud_game_has_login", false));
        } else if (Boolean.class == Float.class) {
            Float fValueOf = Float.valueOf(C1791230wbW.LIZ(sharedPreferencesLIZIZ, "key_cloud_game_has_login"));
            if (fValueOf instanceof Boolean) {
                obj = fValueOf;
            }
            objNewInstance = (Boolean) obj;
        } else if (Boolean.class == Long.class) {
            Long lValueOf = Long.valueOf(C1791230wbW.LIZJ(sharedPreferencesLIZIZ, "key_cloud_game_has_login"));
            if (lValueOf instanceof Boolean) {
                obj = lValueOf;
            }
            objNewInstance = (Boolean) obj;
        } else if (Boolean.class == Integer.class) {
            Integer numValueOf = Integer.valueOf(C1791230wbW.LIZIZ(sharedPreferencesLIZIZ, "key_cloud_game_has_login"));
            if (numValueOf instanceof Boolean) {
                obj = numValueOf;
            }
            objNewInstance = (Boolean) obj;
        } else if (Set.class.isAssignableFrom(Boolean.class)) {
            Set<String> setLJ = C1791230wbW.LJ(sharedPreferencesLIZIZ, "key_cloud_game_has_login", new HashSet());
            if (setLJ instanceof Boolean) {
                obj = setLJ;
            }
            objNewInstance = (Boolean) obj;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("return type no support ");
            sb.append(Reflection.getOrCreateKotlinClass(Boolean.class));
            C1EWE.LIZIZ(6, "Sp", StringBuilderCache.release(sb));
            objNewInstance = Boolean.class.newInstance();
        }
        Boolean bool = (Boolean) objNewInstance;
        String str = this.TAG;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("hasLogin ");
        sb2.append(bool);
        C1EWE.LIZIZ(4, str, StringBuilderCache.release(sb2));
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public InterfaceC197361123o buildCloudGameStartParam(String str) {
        return C197366123t.LIZ(null, str);
    }

    public String getRtcLibraConfig(String str) {
        Lazy<C125E> lazy = PreciseExposureHelper.c;
        return C197387124o.LIZ(str);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService
    public void clearRuntime(String gameId) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        CGInstanceManagerV2.LJFF(gameId);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService
    public void cloudGamePay(String outOrderId) {
        Intrinsics.checkNotNullParameter(outOrderId, "outOrderId");
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cloudGamePay outOrderId: ");
        sb.append(outOrderId);
        C197347123a.LIZLLL(str, StringBuilderCache.release(sb));
        CloudGamePayHelper cloudGamePayHelper = this.payHelper;
        if (cloudGamePayHelper != null) {
            cloudGamePayHelper.LJ(outOrderId);
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService
    public Map<String, String> getCloudGameTrackParams(String str) {
        boolean z;
        C197358123l c197358123lLIZJ;
        C19758012Bz c19758012Bz;
        C124W c124w;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        InterfaceC197359123m.LIZ.getClass();
        if (str == null || (c197358123lLIZJ = CGInstanceManagerV2.LIZJ(str)) == null || (c19758012Bz = c197358123lLIZJ.LIZ) == null || (c124w = (C124W) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(C124W.class))) == null) {
            return null;
        }
        return c124w.LJJJJZI();
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService
    public InterfaceC1094740eU9 getDirectPlayCardInfo(String gameId) {
        C19758012Bz c19758012Bz;
        CGDirectPlayCardProvider cGDirectPlayCardProvider;
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        C197358123l c197358123lLIZJ = CGInstanceManagerV2.LIZJ(gameId);
        if (c197358123lLIZJ != null && (c19758012Bz = c197358123lLIZJ.LIZ) != null && (cGDirectPlayCardProvider = (CGDirectPlayCardProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGDirectPlayCardProvider.class))) != null) {
            return cGDirectPlayCardProvider.c;
        }
        return null;
    }

    public RtcConfigure getRtcConfig(String str, Map<String, String> param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (str == null) {
            return null;
        }
        IFeatureService iFeatureService = FeatureHelper.h;
        return (RtcConfigure) C197424125z.LIZJ(str, "xplay_game_render_config", RtcConfigure.class, param);
    }

    private final boolean preCheck(Context context, CloudGameStartParam cloudGameStartParam) {
        if (context == null) {
            C197347123a.LIZ(this.TAG, "openCloudGame failed, context is null");
            return false;
        }
        Lazy lazy = PreCheckUtils.LIZ;
        if (HostProxy.getHostService().getCloudGameService().isTeenMode()) {
            ToastUtil.LIZIZ("当前处于青少年模式下，无法启动云游戏", 0);
            C197347123a.LIZLLL(this.TAG, "preCheck 处于青少年模式");
            return false;
        }
        if (!PreCheckUtils.LIZ(cloudGameStartParam)) {
            C197347123a.LIZLLL(this.TAG, "preCheck 命中防抖动检测");
            return false;
        }
        if (HostProxy.getHostService().getUserService().user().isLogin()) {
            return true;
        }
        HostProxy.getHostService().getUserService().user().LIZIZ(context, new C19604111gC(new C19612611hZ())).observeOn(AndroidSchedulers.mainThread()).subscribe(C19613911hm.LIZIZ, C19613911hm.LIZ);
        C197347123a.LIZ(this.TAG, "openCloudGame not login");
        return false;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService
    public <T> T getParam(String str, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            T t2 = (T) new JSONObject(String.valueOf(Uri.parse(str).getQueryParameter("cloud_game_info"))).get(key);
            if (t2 == null) {
                return null;
            }
            return t2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.g.cl.GameCpCloudGameService", "gpar", "java/lang/Exception", ProfileManager.VERSION);
            C197347123a.LIZ(this.TAG, "schema getParam failed. key: " + key + ", cause: " + e);
            return null;
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService
    @Deprecated(message = "废弃，不要调用", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public <T> T getTrackParams(long j, String gameId, String key) {
        T t2;
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(key, "key");
        C124W c124wLIZ = C197349123c.LIZ(gameId);
        if (c124wLIZ == null || (t2 = (T) ((ConcurrentHashMap) c124wLIZ.LJJJJZI()).get(key)) == null) {
            return null;
        }
        return t2;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService
    public void initMonitor(long j, String gameId, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(map, "map");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            C124M c124mLIZJ = C197348123b.LIZJ(gameId);
            if (c124mLIZJ != null) {
                c124mLIZJ.LJJJJJL(value, key);
            }
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService
    public void onWxMiniProgramResp(int i, String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onWxMiniProgramResp ");
        sb.append(i);
        sb.append(' ');
        sb.append(str);
        sb.append(' ');
        sb.append(str2);
        C1EWE.LIZIZ(4, "GameCpCloudGameService", StringBuilderCache.release(sb));
        C1478570oTE.LIZ().LIZIZ(new C461940HxF(0, str2));
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService
    public <T> String appendOrReplaceData(String str, String key, T t2) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            UrlBuilder urlBuilder = new UrlBuilder(C19724611zd.LIZ());
            String strValueOf = String.valueOf(Uri.parse(str).getQueryParameter("cloud_game_info"));
            String queryParameter = Uri.parse(str).getQueryParameter("extra_to_game");
            JSONObject jSONObject = new JSONObject(strValueOf);
            if (jSONObject.has(key)) {
                String str2 = this.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("The value of ");
                sb.append(key);
                sb.append(" will be rewritten from ");
                sb.append(jSONObject.opt(key));
                sb.append(" to ");
                sb.append(t2);
                sb.append(' ');
                C197347123a.LIZLLL(str2, StringBuilderCache.release(sb));
            }
            jSONObject.put(key, t2);
            urlBuilder.addParam("cloud_game_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            if (queryParameter != null) {
                urlBuilder.addParam("extra_to_game", queryParameter);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("new schema: ");
            sb2.append(urlBuilder);
            C197347123a.LIZJ(StringBuilderCache.release(sb2));
            return urlBuilder.toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.g.cl.GameCpCloudGameService", "appendOrReplaceData", "java/lang/Exception", ProfileManager.VERSION);
            String str3 = this.TAG;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("schema addExtraData failed. key: ");
            sb3.append(key);
            sb3.append(", value: ");
            sb3.append(t2);
            sb3.append(", cause: ");
            sb3.append(e);
            C197347123a.LIZ(str3, StringBuilderCache.release(sb3));
            return str;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0086 A[Catch: all -> 0x01f2, TryCatch #0 {all -> 0x01f2, blocks: (B:7:0x0018, B:9:0x002d, B:11:0x0033, B:14:0x0042, B:12:0x003e, B:18:0x004d, B:20:0x005a, B:22:0x0060, B:23:0x006c, B:25:0x0072, B:27:0x007f, B:31:0x0088, B:33:0x0095, B:35:0x009b, B:36:0x00a7, B:38:0x00ad, B:40:0x00ba, B:44:0x00c3, B:46:0x00cd, B:111:0x01d6, B:49:0x00d3, B:51:0x00d7, B:53:0x00df, B:63:0x00fc, B:65:0x0104, B:68:0x010d, B:80:0x013d, B:82:0x0145, B:83:0x0149, B:85:0x0157, B:86:0x015b, B:89:0x0172, B:91:0x017c, B:93:0x0184, B:99:0x019f, B:101:0x01a7, B:102:0x01ac, B:103:0x01ad, B:105:0x01b5, B:107:0x01c2, B:109:0x01ca, B:69:0x0110, B:71:0x011d, B:73:0x0123, B:76:0x0132, B:74:0x012e, B:79:0x013b, B:60:0x00f0, B:62:0x00f8, B:43:0x00c1, B:30:0x0086, B:17:0x004b), top: B:116:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c1 A[Catch: all -> 0x01f2, TryCatch #0 {all -> 0x01f2, blocks: (B:7:0x0018, B:9:0x002d, B:11:0x0033, B:14:0x0042, B:12:0x003e, B:18:0x004d, B:20:0x005a, B:22:0x0060, B:23:0x006c, B:25:0x0072, B:27:0x007f, B:31:0x0088, B:33:0x0095, B:35:0x009b, B:36:0x00a7, B:38:0x00ad, B:40:0x00ba, B:44:0x00c3, B:46:0x00cd, B:111:0x01d6, B:49:0x00d3, B:51:0x00d7, B:53:0x00df, B:63:0x00fc, B:65:0x0104, B:68:0x010d, B:80:0x013d, B:82:0x0145, B:83:0x0149, B:85:0x0157, B:86:0x015b, B:89:0x0172, B:91:0x017c, B:93:0x0184, B:99:0x019f, B:101:0x01a7, B:102:0x01ac, B:103:0x01ad, B:105:0x01b5, B:107:0x01c2, B:109:0x01ca, B:69:0x0110, B:71:0x011d, B:73:0x0123, B:76:0x0132, B:74:0x012e, B:79:0x013b, B:60:0x00f0, B:62:0x00f8, B:43:0x00c1, B:30:0x0086, B:17:0x004b), top: B:116:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0104 A[Catch: all -> 0x01f2, TryCatch #0 {all -> 0x01f2, blocks: (B:7:0x0018, B:9:0x002d, B:11:0x0033, B:14:0x0042, B:12:0x003e, B:18:0x004d, B:20:0x005a, B:22:0x0060, B:23:0x006c, B:25:0x0072, B:27:0x007f, B:31:0x0088, B:33:0x0095, B:35:0x009b, B:36:0x00a7, B:38:0x00ad, B:40:0x00ba, B:44:0x00c3, B:46:0x00cd, B:111:0x01d6, B:49:0x00d3, B:51:0x00d7, B:53:0x00df, B:63:0x00fc, B:65:0x0104, B:68:0x010d, B:80:0x013d, B:82:0x0145, B:83:0x0149, B:85:0x0157, B:86:0x015b, B:89:0x0172, B:91:0x017c, B:93:0x0184, B:99:0x019f, B:101:0x01a7, B:102:0x01ac, B:103:0x01ad, B:105:0x01b5, B:107:0x01c2, B:109:0x01ca, B:69:0x0110, B:71:0x011d, B:73:0x0123, B:76:0x0132, B:74:0x012e, B:79:0x013b, B:60:0x00f0, B:62:0x00f8, B:43:0x00c1, B:30:0x0086, B:17:0x004b), top: B:116:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x010d A[Catch: all -> 0x01f2, TryCatch #0 {all -> 0x01f2, blocks: (B:7:0x0018, B:9:0x002d, B:11:0x0033, B:14:0x0042, B:12:0x003e, B:18:0x004d, B:20:0x005a, B:22:0x0060, B:23:0x006c, B:25:0x0072, B:27:0x007f, B:31:0x0088, B:33:0x0095, B:35:0x009b, B:36:0x00a7, B:38:0x00ad, B:40:0x00ba, B:44:0x00c3, B:46:0x00cd, B:111:0x01d6, B:49:0x00d3, B:51:0x00d7, B:53:0x00df, B:63:0x00fc, B:65:0x0104, B:68:0x010d, B:80:0x013d, B:82:0x0145, B:83:0x0149, B:85:0x0157, B:86:0x015b, B:89:0x0172, B:91:0x017c, B:93:0x0184, B:99:0x019f, B:101:0x01a7, B:102:0x01ac, B:103:0x01ad, B:105:0x01b5, B:107:0x01c2, B:109:0x01ca, B:69:0x0110, B:71:0x011d, B:73:0x0123, B:76:0x0132, B:74:0x012e, B:79:0x013b, B:60:0x00f0, B:62:0x00f8, B:43:0x00c1, B:30:0x0086, B:17:0x004b), top: B:116:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0110 A[Catch: all -> 0x01f2, TryCatch #0 {all -> 0x01f2, blocks: (B:7:0x0018, B:9:0x002d, B:11:0x0033, B:14:0x0042, B:12:0x003e, B:18:0x004d, B:20:0x005a, B:22:0x0060, B:23:0x006c, B:25:0x0072, B:27:0x007f, B:31:0x0088, B:33:0x0095, B:35:0x009b, B:36:0x00a7, B:38:0x00ad, B:40:0x00ba, B:44:0x00c3, B:46:0x00cd, B:111:0x01d6, B:49:0x00d3, B:51:0x00d7, B:53:0x00df, B:63:0x00fc, B:65:0x0104, B:68:0x010d, B:80:0x013d, B:82:0x0145, B:83:0x0149, B:85:0x0157, B:86:0x015b, B:89:0x0172, B:91:0x017c, B:93:0x0184, B:99:0x019f, B:101:0x01a7, B:102:0x01ac, B:103:0x01ad, B:105:0x01b5, B:107:0x01c2, B:109:0x01ca, B:69:0x0110, B:71:0x011d, B:73:0x0123, B:76:0x0132, B:74:0x012e, B:79:0x013b, B:60:0x00f0, B:62:0x00f8, B:43:0x00c1, B:30:0x0086, B:17:0x004b), top: B:116:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0145 A[Catch: all -> 0x01f2, TryCatch #0 {all -> 0x01f2, blocks: (B:7:0x0018, B:9:0x002d, B:11:0x0033, B:14:0x0042, B:12:0x003e, B:18:0x004d, B:20:0x005a, B:22:0x0060, B:23:0x006c, B:25:0x0072, B:27:0x007f, B:31:0x0088, B:33:0x0095, B:35:0x009b, B:36:0x00a7, B:38:0x00ad, B:40:0x00ba, B:44:0x00c3, B:46:0x00cd, B:111:0x01d6, B:49:0x00d3, B:51:0x00d7, B:53:0x00df, B:63:0x00fc, B:65:0x0104, B:68:0x010d, B:80:0x013d, B:82:0x0145, B:83:0x0149, B:85:0x0157, B:86:0x015b, B:89:0x0172, B:91:0x017c, B:93:0x0184, B:99:0x019f, B:101:0x01a7, B:102:0x01ac, B:103:0x01ad, B:105:0x01b5, B:107:0x01c2, B:109:0x01ca, B:69:0x0110, B:71:0x011d, B:73:0x0123, B:76:0x0132, B:74:0x012e, B:79:0x013b, B:60:0x00f0, B:62:0x00f8, B:43:0x00c1, B:30:0x0086, B:17:0x004b), top: B:116:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0157 A[Catch: all -> 0x01f2, TryCatch #0 {all -> 0x01f2, blocks: (B:7:0x0018, B:9:0x002d, B:11:0x0033, B:14:0x0042, B:12:0x003e, B:18:0x004d, B:20:0x005a, B:22:0x0060, B:23:0x006c, B:25:0x0072, B:27:0x007f, B:31:0x0088, B:33:0x0095, B:35:0x009b, B:36:0x00a7, B:38:0x00ad, B:40:0x00ba, B:44:0x00c3, B:46:0x00cd, B:111:0x01d6, B:49:0x00d3, B:51:0x00d7, B:53:0x00df, B:63:0x00fc, B:65:0x0104, B:68:0x010d, B:80:0x013d, B:82:0x0145, B:83:0x0149, B:85:0x0157, B:86:0x015b, B:89:0x0172, B:91:0x017c, B:93:0x0184, B:99:0x019f, B:101:0x01a7, B:102:0x01ac, B:103:0x01ad, B:105:0x01b5, B:107:0x01c2, B:109:0x01ca, B:69:0x0110, B:71:0x011d, B:73:0x0123, B:76:0x0132, B:74:0x012e, B:79:0x013b, B:60:0x00f0, B:62:0x00f8, B:43:0x00c1, B:30:0x0086, B:17:0x004b), top: B:116:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0172 A[Catch: all -> 0x01f2, TryCatch #0 {all -> 0x01f2, blocks: (B:7:0x0018, B:9:0x002d, B:11:0x0033, B:14:0x0042, B:12:0x003e, B:18:0x004d, B:20:0x005a, B:22:0x0060, B:23:0x006c, B:25:0x0072, B:27:0x007f, B:31:0x0088, B:33:0x0095, B:35:0x009b, B:36:0x00a7, B:38:0x00ad, B:40:0x00ba, B:44:0x00c3, B:46:0x00cd, B:111:0x01d6, B:49:0x00d3, B:51:0x00d7, B:53:0x00df, B:63:0x00fc, B:65:0x0104, B:68:0x010d, B:80:0x013d, B:82:0x0145, B:83:0x0149, B:85:0x0157, B:86:0x015b, B:89:0x0172, B:91:0x017c, B:93:0x0184, B:99:0x019f, B:101:0x01a7, B:102:0x01ac, B:103:0x01ad, B:105:0x01b5, B:107:0x01c2, B:109:0x01ca, B:69:0x0110, B:71:0x011d, B:73:0x0123, B:76:0x0132, B:74:0x012e, B:79:0x013b, B:60:0x00f0, B:62:0x00f8, B:43:0x00c1, B:30:0x0086, B:17:0x004b), top: B:116:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0184 A[Catch: all -> 0x01f2, TryCatch #0 {all -> 0x01f2, blocks: (B:7:0x0018, B:9:0x002d, B:11:0x0033, B:14:0x0042, B:12:0x003e, B:18:0x004d, B:20:0x005a, B:22:0x0060, B:23:0x006c, B:25:0x0072, B:27:0x007f, B:31:0x0088, B:33:0x0095, B:35:0x009b, B:36:0x00a7, B:38:0x00ad, B:40:0x00ba, B:44:0x00c3, B:46:0x00cd, B:111:0x01d6, B:49:0x00d3, B:51:0x00d7, B:53:0x00df, B:63:0x00fc, B:65:0x0104, B:68:0x010d, B:80:0x013d, B:82:0x0145, B:83:0x0149, B:85:0x0157, B:86:0x015b, B:89:0x0172, B:91:0x017c, B:93:0x0184, B:99:0x019f, B:101:0x01a7, B:102:0x01ac, B:103:0x01ad, B:105:0x01b5, B:107:0x01c2, B:109:0x01ca, B:69:0x0110, B:71:0x011d, B:73:0x0123, B:76:0x0132, B:74:0x012e, B:79:0x013b, B:60:0x00f0, B:62:0x00f8, B:43:0x00c1, B:30:0x0086, B:17:0x004b), top: B:116:0x0018 }] */
    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void openCloudGameLynxPage(android.content.Context r29, java.lang.String r30, android.os.Bundle r31) {
        /*
            Method dump skipped, instructions count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gamecp.cloudgame_impl.GameCpCloudGameService.openCloudGameLynxPage(android.content.Context, java.lang.String, android.os.Bundle):void");
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService
    public <T> void setTrackValue(long j, String gameId, String key, T t2) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(key, "key");
        C197349123c.LIZ(gameId);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService
    public void monitorEvent(long j, String gameId, String key, Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(extra, "extra");
        C124M c124mLIZJ = C197348123b.LIZJ(gameId);
        if (c124mLIZJ != null) {
            c124mLIZJ.LJIIZILJ(gameId, key, extra);
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService
    public void trackEvent(long j, String gameId, String key, Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(extra, "extra");
        C124W c124wLIZ = C197349123c.LIZ(gameId);
        if (c124wLIZ != null) {
            c124wLIZ.LJL(key, extra);
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService
    public void showForbiddenDialog(Context context, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!(context instanceof FragmentActivity)) {
            String str2 = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showForbiddenDialog -> context invalid. ");
            sb.append(context);
            C197347123a.LJ(str2, StringBuilderCache.release(sb));
            return;
        }
        CloudGameForbiddenDialog.Builder builder = new CloudGameForbiddenDialog.Builder();
        builder.LIZ = charSequence;
        builder.LIZIZ = charSequence2;
        builder.LIZJ = charSequence3;
        builder.LJFF = new ALambdaS128S1100000_2(context, str, 7);
        builder.LIZLLL = C826900WPd.LJIIJ(R.string.__res_0x7f1134bd);
        AFLambdaS356S0000000_4 event = AFLambdaS356S0000000_4.get$arr$(133);
        Intrinsics.checkNotNullParameter(event, "event");
        builder.LJ = event;
        CloudGameForbiddenDialog cloudGameForbiddenDialog = new CloudGameForbiddenDialog();
        cloudGameForbiddenDialog.setBuilder$gamecp_cloudgame_impl_release(builder);
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        C0X58.LIZ(supportFragmentManager, cloudGameForbiddenDialog);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService
    public void openCloudGame(final Context context, String str, Bundle bundle, final IGameCloudGameStatusListener iGameCloudGameStatusListener, final IXPlayApiForLive iXPlayApiForLive, InterfaceC197443126s interfaceC197443126s) throws JSONException {
        if (str != null && str.length() != 0 && context != null) {
            final CloudGameStartParam cloudGameStartParamLIZ = C197366123t.LIZ(bundle, str);
            if (cloudGameStartParamLIZ == null || !preCheck(context, cloudGameStartParamLIZ)) {
                return;
            }
            final String str2 = cloudGameStartParamLIZ.LIZLLL;
            if (!Intrinsics.areEqual(cloudGameStartParamLIZ.LJJ, "discover_card") && !Intrinsics.areEqual(cloudGameStartParamLIZ.LJJ, "subscribe_card")) {
                CGQueueProvider.Companion.LIZ(context, str2, new Function0<Unit>() { // from class: com.bytedance.gamecp.cloudgame_impl.GameCpCloudGameService.openCloudGame.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                        ((CGLauncherProvider) CGInstanceManagerV2.LIZLLL(str2, "").LIZ.LIZ(Reflection.getOrCreateKotlinClass(CGLauncherProvider.class))).LJJJLIIL(context, cloudGameStartParamLIZ, iGameCloudGameStatusListener, iXPlayApiForLive);
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            String str3 = cloudGameStartParamLIZ.LJJJZ;
            if (str3 == null) {
                str3 = "";
            }
            ((CGDirectPlayCardProvider) CGInstanceManagerV2.LIZLLL(str2, str3).LIZ.LIZ(Reflection.getOrCreateKotlinClass(CGDirectPlayCardProvider.class))).LJJJLIIL(context, cloudGameStartParamLIZ, iGameCloudGameStatusListener, iXPlayApiForLive, interfaceC197443126s);
            return;
        }
        String str4 = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openCloudGame failed, schema: ");
        sb.append(str);
        C197347123a.LIZ(str4, StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService
    @Deprecated(message = "二方场景切换抖音容器后废弃")
    public void initGameEnv(Context ctx, String gameId, String gameName, CompositeDisposable compositeDisposable, Function3<? super String, ? super Integer, ? super String, Unit> function3, Function2<? super String, ? super Function2<? super Boolean, ? super String, Unit>, Unit> function2) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(compositeDisposable, "compositeDisposable");
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initGameEnv gameId: ");
        sb.append(gameId);
        sb.append(", gameName: ");
        sb.append(gameName);
        C197347123a.LIZLLL(str, StringBuilderCache.release(sb));
        initMonitor(0L, gameId, MapsKt__MapsKt.mapOf(TuplesKt.to("user_id", C19603311g4.LIZJ()), TuplesKt.to("room_id", ""), TuplesKt.to("game_id", gameId), TuplesKt.to("game_name", gameName), TuplesKt.to("live_type", ""), TuplesKt.to(Constants.APP_ID, ""), TuplesKt.to("app_name", ""), TuplesKt.to("orientation", ""), TuplesKt.to(Scene.SCENE_SERVICE, ""), TuplesKt.to("launch_from", "business")));
        CloudGameStartParam cloudGameStartParam = new CloudGameStartParam();
        cloudGameStartParam.LIZLLL = gameId;
        cloudGameStartParam.LIZIZ = gameName;
        cloudGameStartParam.LJIJ = 4;
        cloudGameStartParam.LJIILLIIL = "search";
        cloudGameStartParam.LJIIZILJ = 2;
        cloudGameStartParam.LJIJJ = "official";
        cloudGameStartParam.LJJIFFI = "gameplus";
        C124W c124wLIZ = C197349123c.LIZ(gameId);
        if (c124wLIZ != null) {
            c124wLIZ.LJJJLZIJ(cloudGameStartParam, false);
        }
        CloudGamePayHelper cloudGamePayHelper = new CloudGamePayHelper(ctx, gameId, gameName, C197348123b.LIZJ(gameId), C197349123c.LIZ(gameId), compositeDisposable, function3, function2);
        this.payHelper = cloudGamePayHelper;
        cloudGamePayHelper.LIZJ();
        C124W c124wLIZ2 = C197349123c.LIZ(gameId);
        if (c124wLIZ2 != null) {
            c124wLIZ2.f.LJFF();
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService
    public Map<String, Object> createStartParams(String gameName, String gameIcon, String gameId, String channelId, List<? extends Pair<String, ? extends Object>> list, Map<String, String> map, int i, boolean z) {
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(gameIcon, "gameIcon");
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("game_name", gameName), TuplesKt.to("game_icon", gameIcon), TuplesKt.to("game_id", gameId), TuplesKt.to("channel_id", channelId), TuplesKt.to("extra_to_game", list), TuplesKt.to("extra_to_sever", map), TuplesKt.to("game_orientation", Integer.valueOf(i)), TuplesKt.to("restart_game_when_game_running", Boolean.valueOf(z)));
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService
    public void openAuthExchange(long j, String str, String clientKey, String agreementText, String agreementUrl, String promoteGameId, String gameName, String str2, final Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(agreementText, "agreementText");
        Intrinsics.checkNotNullParameter(agreementUrl, "agreementUrl");
        Intrinsics.checkNotNullParameter(promoteGameId, "promoteGameId");
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        new C19721011z3(j, str).LIZ(clientKey, agreementText, agreementUrl, promoteGameId, gameName, str2, new Function1<Boolean, Unit>() { // from class: com.bytedance.gamecp.cloudgame_impl.GameCpCloudGameService.openAuthExchange.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                boolean zBooleanValue = bool.booleanValue();
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Boolean.valueOf(zBooleanValue));
                }
                return Unit.INSTANCE;
            }
        });
    }
}
