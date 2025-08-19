package com.bytedance.locallife.host.poi.plugin.poi.preload;

import X.C02A8;
import X.C1015280cPz;
import X.C1903000zVn;
import X.C1903670zWs;
import X.C1903680zWt;
import X.C1903730zWy;
import X.C1GFA;
import X.C207646167d;
import X.C982180bYb;
import X.InterfaceC1903690zWu;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.locallife.cube.api.model.GeckoInfo;
import com.bytedance.locallife.poi.preload.PoiCardPreloadManager;
import com.bytedance.locallife.service.IPoiPreloadManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.poi.bean.PreloadConfig;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.settings.PoiAnchorPreloadAb;
import com.ss.android.ugc.aweme.prefetch.newsdk.PrefetchManager;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class PoiPreloadManager implements IPoiPreloadManager {
    public static volatile PoiPreloadManager LIZJ;
    public final LinkedHashMap<C1903670zWs, Pair<String, String>> LIZ = new LinkedHashMap<>();
    public final ExecutorCoroutineDispatcher LIZIZ;

    public static PoiPreloadManager LJIIL() {
        if (LIZJ == null) {
            synchronized (PoiPreloadManager.class) {
                if (LIZJ == null) {
                    LIZJ = new PoiPreloadManager();
                }
            }
        }
        return LIZJ;
    }

    public PoiPreloadManager() {
        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
        Intrinsics.checkNotNullExpressionValue(iOExecutor, "getIOExecutor(...)");
        this.LIZIZ = ExecutorsKt.from(iOExecutor);
    }

    public static IPoiPreloadManager LJIIJJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPoiPreloadManager.class, false);
        if (serviceFromMap != null) {
            return (IPoiPreloadManager) serviceFromMap;
        }
        return LJIIL();
    }

    @Override // com.bytedance.locallife.service.IPoiPreloadManager
    public final void LJ(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        LJIIJ(LJIILJJIL(uuid));
    }

    @Override // com.bytedance.locallife.service.IPoiPreloadManager
    public final void LJI(PoiBundle poiBundle) {
        LJIIJ(LIZLLL(LJIIIIZZ(poiBundle)));
    }

    @Override // com.bytedance.locallife.service.IPoiPreloadManager
    public final String LJIIIIZZ(PoiBundle poiBundle) {
        String strLIZ;
        if (poiBundle == null || (strLIZ = C1903000zVn.LIZ(poiBundle)) == null) {
            return "";
        }
        return strLIZ;
    }

    public static Map LJIILIIL(JsonObject jsonObject) {
        Gson gson = new Gson();
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("raw_data", GsonProtectorUtils.toJson(gson, GsonProtectorUtils.fromJson(gson, jsonObject, new TypeToken<Map<String, Object>>() { // from class: X.01lq
        }.getType()))));
    }

    @Override // com.bytedance.locallife.service.IPoiPreloadManager
    public final boolean LIZ(PoiBundle poiBundle) {
        C1903670zWs c1903670zWsLIZLLL;
        int i = C1903680zWt.LIZ;
        String strLJIIIIZZ = LJIIJJI().LJIIIIZZ(poiBundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("点击进入时的PoiBundleKey:");
        sb.append(strLJIIIIZZ);
        Log.i("smart_preload", StringBuilderCache.release(sb));
        if (strLJIIIIZZ.length() == 0 || (c1903670zWsLIZLLL = LJIIJJI().LIZLLL(strLJIIIIZZ)) == null || c1903670zWsLIZLLL.LIZ <= 0) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.locallife.service.IPoiPreloadManager
    public final C1903670zWs LIZLLL(String poiBundleKey) {
        C1903670zWs c1903670zWs;
        Intrinsics.checkNotNullParameter(poiBundleKey, "poiBundleKey");
        synchronized (this.LIZ) {
            LinkedHashMap<C1903670zWs, Pair<String, String>> linkedHashMap = this.LIZ;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry<C1903670zWs, Pair<String, String>> entry : linkedHashMap.entrySet()) {
                if (Intrinsics.areEqual(entry.getValue().getSecond(), poiBundleKey)) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            c1903670zWs = null;
            entry = null;
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            }
            if (entry2 != null) {
                c1903670zWs = (C1903670zWs) entry2.getKey();
            }
        }
        return c1903670zWs;
    }

    public final void LJIIJ(C1903670zWs c1903670zWs) {
        PoiCardPreloadManager poiCardPreloadManager;
        if (c1903670zWs != null) {
            c1903670zWs.LJIIJJI = true;
            synchronized (c1903670zWs.LJFF) {
                Iterator it = ((ArrayList) c1903670zWs.LJFF).iterator();
                while (it.hasNext()) {
                    Job job = (Job) it.next();
                    if (job != null && job.isActive()) {
                        job.cancel((CancellationException) null);
                    }
                }
                ((ArrayList) c1903670zWs.LJFF).clear();
            }
            Object obj = c1903670zWs.LJI;
            if ((obj instanceof PoiCardPreloadManager) && (poiCardPreloadManager = (PoiCardPreloadManager) obj) != null) {
                poiCardPreloadManager.LJI();
            }
            c1903670zWs.LJI = null;
            String str = c1903670zWs.LJII;
            if (str != null) {
                PrefetchManager.LIZ.remove(str);
            }
            c1903670zWs.LJII = null;
            synchronized (this.LIZ) {
                this.LIZ.remove(c1903670zWs);
            }
        }
    }

    public final C1903670zWs LJIILJJIL(String uuid) {
        C1903670zWs c1903670zWs;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        synchronized (this.LIZ) {
            LinkedHashMap<C1903670zWs, Pair<String, String>> linkedHashMap = this.LIZ;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry<C1903670zWs, Pair<String, String>> entry : linkedHashMap.entrySet()) {
                if (Intrinsics.areEqual(entry.getValue().getFirst(), uuid)) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            c1903670zWs = null;
            entry = null;
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            }
            if (entry2 != null) {
                c1903670zWs = (C1903670zWs) entry2.getKey();
            }
        }
        return c1903670zWs;
    }

    @Override // com.bytedance.locallife.service.IPoiPreloadManager
    public final JSONObject LIZJ(PoiBundle poiBundle) {
        Object objCreateFailure;
        long jElapsedRealtime;
        int i;
        String strLJIIIIZZ = LJIIIIZZ(poiBundle);
        JSONObject jSONObject = new JSONObject();
        try {
            C1903670zWs c1903670zWsLIZLLL = LIZLLL(strLJIIIIZZ);
            if (c1903670zWsLIZLLL != null) {
                String str = c1903670zWsLIZLLL.LJ;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                jSONObject.put("smart_prediction_model_type", str);
                if (c1903670zWsLIZLLL.LIZJ == Long.MAX_VALUE) {
                    jElapsedRealtime = Long.MAX_VALUE;
                } else {
                    jElapsedRealtime = SystemClock.elapsedRealtime() - c1903670zWsLIZLLL.LIZJ;
                }
                if (jElapsedRealtime != Long.MAX_VALUE && jElapsedRealtime < c1903670zWsLIZLLL.LJIIIIZZ) {
                    i = ObjectExtKt.toInt(c1903670zWsLIZLLL.LIZLLL);
                } else {
                    i = 0;
                }
                jSONObject.put("smart_prediction_api_request_result", i);
                if (jElapsedRealtime != Long.MAX_VALUE) {
                    jSONObject.put("smart_prediction_api_request_use_time", jElapsedRealtime);
                }
                jSONObject.put("smart_prediction_pre_render_count", c1903670zWsLIZLLL.LIZ);
                jSONObject.put("smart_prediction_preload_switch", c1903670zWsLIZLLL.LIZIZ.ordinal());
                String str3 = c1903670zWsLIZLLL.LJIIIZ;
                if (str3 == null) {
                    str3 = "";
                }
                jSONObject.put("smart_prediction_preload_from_scene", str3);
                String str4 = c1903670zWsLIZLLL.LJIIJ;
                if (str4 != null) {
                    str2 = str4;
                }
                objCreateFailure = jSONObject.put("smart_prediction_preload_from_subscene", str2);
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.hos.p.plu.p.pre1.poi74", "gminf1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
        return jSONObject;
    }

    public static void LJIIIZ(C1903670zWs c1903670zWs, Job job) {
        synchronized (c1903670zWs.LJFF) {
            if (c1903670zWs.LJIIJJI) {
                if (job != null && job.isActive()) {
                    job.cancel((CancellationException) null);
                }
                return;
            }
            ((ArrayList) c1903670zWs.LJFF).add(job);
        }
    }

    public static boolean LJIILL(String str, String str2) {
        C1GFA.LIZ.getClass();
        GeckoInfo.Companion companion = GeckoInfo.Companion;
        GeckoInfo geckoInfo = companion.parse(str);
        GeckoInfo geckoInfo2 = companion.parse(str2);
        if (geckoInfo != null && geckoInfo2 != null && Intrinsics.areEqual(geckoInfo.getChannel(), geckoInfo2.getChannel()) && Intrinsics.areEqual(geckoInfo.getBundle(), geckoInfo2.getBundle())) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.locallife.service.IPoiPreloadManager
    public final String LIZIZ(Activity activity, PoiBundle poiBundle, String predictionMode) {
        PreloadConfig.Switch r0;
        String str;
        Intrinsics.checkNotNullParameter(predictionMode, "predictionMode");
        C982180bYb c982180bYb = new C982180bYb();
        C1903730zWy c1903730zWy = PoiAnchorPreloadAb.LIZ;
        PreloadConfig.Switch[] switchArrValues = PreloadConfig.Switch.values();
        int iLJIIIZ = PoiAnchorPreloadAb.LIZLLL().LJIIIZ();
        if (iLJIIIZ >= 0 && iLJIIIZ < switchArrValues.length) {
            r0 = switchArrValues[iLJIIIZ];
        } else {
            r0 = PreloadConfig.Switch.OFF;
        }
        c982180bYb.LIZJ(r0);
        c982180bYb.LIZLLL = PoiAnchorPreloadAb.LIZLLL().LIZIZ();
        String str2 = null;
        if (poiBundle != null) {
            str = poiBundle.from;
            str2 = poiBundle.enterMethod;
        } else {
            str = null;
        }
        c982180bYb.LIZIZ(str, str2);
        PreloadConfig config = c982180bYb.LIZ();
        int i = C1903680zWt.LIZ;
        Intrinsics.checkNotNullParameter(config, "config");
        return LJIIJJI().LJII(activity, config, poiBundle, predictionMode, true, null);
    }

    public static void LJIILLIIL(PoiCardPreloadManager poiCardPreloadManager, Activity activity, String str, int i, int i2) {
        int i3 = i - i2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("预创建Cube容器数量：");
        sb.append(i3);
        Log.i("smart_preload", StringBuilderCache.release(sb));
        if (i3 <= 0) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new PoiPreloadManager$preCreateCard$1(poiCardPreloadManager, activity, str, i3, null), 2, null);
    }

    @Override // com.bytedance.locallife.service.IPoiPreloadManager
    public final String LJII(Activity activity, PreloadConfig config, PoiBundle poiBundle, String predictionMode, boolean z, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(predictionMode, "predictionMode");
        boolean z2 = true;
        C1015280cPz.LIZJ("poi_mode_prediction_hit_result", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, config.LIZ), TuplesKt.to("method", config.LIZIZ), TuplesKt.to("mode", predictionMode)));
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strLJIIIIZZ = LJIIIIZZ(poiBundle);
        if (strLJIIIIZZ.length() != 0) {
            z2 = false;
        }
        if (z2) {
            return string;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("预加载的PoiBundleKey:");
        sb.append(strLJIIIIZZ);
        Log.i("smart_preload", StringBuilderCache.release(sb));
        LJI(poiBundle);
        C1903670zWs c1903670zWs = new C1903670zWs();
        c1903670zWs.LJ = predictionMode;
        PreloadConfig.Switch r1 = config.LIZJ;
        Intrinsics.checkNotNullParameter(r1, "<set-?>");
        c1903670zWs.LIZIZ = r1;
        c1903670zWs.LIZ = 0;
        c1903670zWs.LJIIIIZZ = config.LIZLLL;
        c1903670zWs.LJIIIZ = config.LIZ;
        c1903670zWs.LJIIJ = config.LIZIZ;
        synchronized (this.LIZ) {
            this.LIZ.put(c1903670zWs, TuplesKt.to(string, strLJIIIIZZ));
        }
        LJIIIZ(c1903670zWs, BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, this.LIZIZ, null, new PoiPreloadManager$doSmartPreload$job$1(config, poiBundle, c1903670zWs, this, map, activity, z, null), 2, null));
        return string;
    }

    @Override // com.bytedance.locallife.service.IPoiPreloadManager
    public final String LJFF(Activity activity, PreloadConfig config, String poiSchema, String predictionMode, boolean z, Map<String, ? extends Object> map, Map<String, String> map2) {
        String str;
        Map map3;
        Map map4;
        Object obj;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(poiSchema, "poiSchema");
        Intrinsics.checkNotNullParameter(predictionMode, "predictionMode");
        InterfaceC1903690zWu.LIZ.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Uri uri = Uri.parse(poiSchema);
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        Iterator<T> it = queryParameterNames.iterator();
        while (true) {
            str = "";
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            String queryParameter = uri.getQueryParameter(str2);
            if (queryParameter != null) {
                str = queryParameter;
            }
            linkedHashMap.put(str2, str);
        }
        Intent intent = new Intent();
        for (String str3 : linkedHashMap.keySet()) {
            intent.putExtra(str3, (String) linkedHashMap.get(str3));
        }
        PoiBundle poiBundleLIZ = C207646167d.LIZ(intent);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        if (map != null && (obj = map.get("life_btm_virtual_token")) != null) {
            linkedHashMap3.put("life_btm_virtual_token", obj);
        }
        String stringExtra = intent.getStringExtra("request_params");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = intent.getStringExtra("ditom_extra_biz_params");
        if (stringExtra2 != null) {
            str = stringExtra2;
        }
        try {
            Object objLIZ = C02A8.LIZ(stringExtra, Map.class);
            Unit unit = null;
            if (objLIZ instanceof Map) {
                map3 = (Map) objLIZ;
            } else {
                map3 = null;
            }
            if (map3 != null) {
                linkedHashMap2.putAll(map3);
            }
            Object objLIZ2 = C02A8.LIZ(str, Map.class);
            if (objLIZ2 instanceof Map) {
                map4 = (Map) objLIZ2;
            } else {
                map4 = null;
            }
            if (map4 != null) {
                linkedHashMap2.putAll(map4);
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.hos.p.plu.p.pre1.poi74", "dosmapre", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        poiBundleLIZ.moreRequestParamsMap = linkedHashMap2;
        poiBundleLIZ.requestHeaderParamsMap = linkedHashMap3;
        return LJII(activity, config, poiBundleLIZ, predictionMode, z, map2);
    }
}
