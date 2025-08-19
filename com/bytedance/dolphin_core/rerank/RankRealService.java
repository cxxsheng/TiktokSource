package com.bytedance.dolphin_core.rerank;

import X.C13EO;
import X.C13F2;
import X.C13FQ;
import X.C13G5;
import X.C13G6;
import X.C13G7;
import X.C13GA;
import X.C13GB;
import X.C13GD;
import X.C13GE;
import X.C13GI;
import X.C13GK;
import X.C13GQ;
import X.C13GR;
import X.C13GU;
import X.C20022813Fv;
import Y.ACallableS32S0400000_40;
import android.os.Handler;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.dolphin_api.rerank.cache.LRUCandidateModelManager;
import com.bytedance.dolphin_api.rerank.model.BaseRankModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class RankRealService implements C13GD {
    public final Handler mainLooper;
    public final HashMap<String, RankScene<Object>> sceneMap = new HashMap<>();

    public RankRealService() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RankRealService_<init>_mainLooper");
        this.mainLooper = transmitHandler;
    }

    public void cancelAllRankTask() {
        Iterator<Map.Entry<String, RankScene<Object>>> it = this.sceneMap.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().LIZ();
        }
    }

    private final <ORIGIN_MODEL> C13F2<BaseRankModel<ORIGIN_MODEL>> getCandidateManager(C20022813Fv<ORIGIN_MODEL> c20022813Fv) {
        if (!c20022813Fv.LJFF) {
            return null;
        }
        return new LRUCandidateModelManager();
    }

    @Override // X.C13GD
    public boolean cancelAllRankTaskWithScene(String sceneName) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        RankScene<Object> rankScene = this.sceneMap.get(sceneName);
        if (rankScene != null) {
            rankScene.LIZ();
            return true;
        }
        return false;
    }

    @Override // X.C13GD
    public <ORIGIN_MODEL> C13F2<BaseRankModel<ORIGIN_MODEL>> getCandidateManagerByScene(String sceneName) {
        C13F2<BaseRankModel<ORIGIN_MODEL>> c13f2;
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        RankScene<Object> rankScene = this.sceneMap.get(sceneName);
        if (rankScene != null) {
            c13f2 = (C13F2<BaseRankModel<ORIGIN_MODEL>>) rankScene.LJ;
        } else {
            c13f2 = null;
        }
        if (c13f2 instanceof C13F2) {
            return c13f2;
        }
        return null;
    }

    @Override // X.C13GD
    public <ORIGIN_MODEL> void startAsyncTask(C13GA<ORIGIN_MODEL> originChain) {
        Intrinsics.checkNotNullParameter(originChain, "originChain");
        C13GA<ORIGIN_MODEL> c13gaCreateAsyncChain = createAsyncChain(originChain);
        if (c13gaCreateAsyncChain != null) {
            c13gaCreateAsyncChain.LIZIZ(new C13GI<ORIGIN_MODEL>() { // from class: X.13GL
                @Override // X.C13GI
                public final void LIZ(C13GA<ORIGIN_MODEL> result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                }

                @Override // X.C13GI
                public final void LIZIZ(Throwable e, C13GA<ORIGIN_MODEL> chain, C13GU c13gu) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    Intrinsics.checkNotNullParameter(chain, "chain");
                }
            });
        }
    }

    private final <ORIGIN_MODEL> C13GA<ORIGIN_MODEL> createAsyncChain(C13GA<ORIGIN_MODEL> originChain) {
        C13GA<ORIGIN_MODEL> c13gaLIZ;
        C13G5<ORIGIN_MODEL> c13g5;
        Intrinsics.checkNotNullParameter(originChain, "originChain");
        C20022813Fv<ORIGIN_MODEL> c20022813Fv = originChain.LJFF;
        C13G6<ORIGIN_MODEL> c13g6 = c20022813Fv.LJI;
        if (c13g6 != null) {
            C13G5<ORIGIN_MODEL> c13g52 = originChain.LJ;
            C13G5 c13g53 = new C13G5(c20022813Fv.LJIIIZ, c20022813Fv);
            JsonObject jsonObject = c13g52.LIZLLL;
            Intrinsics.checkNotNullParameter(jsonObject, "<set-?>");
            c13g53.LIZLLL = jsonObject;
            C13GB c13gb = new C13GB(c13g53);
            List<C13G7<ORIGIN_MODEL>> handlerList = c13g6.LIZIZ;
            Intrinsics.checkNotNullParameter(handlerList, "handlerList");
            ((ArrayList) c13gb.LIZ).addAll(handlerList);
            c13gb.LIZIZ = originChain.LIZ;
            String sceneName = originChain.LIZIZ;
            Intrinsics.checkNotNullParameter(sceneName, "sceneName");
            c13gb.LIZJ = sceneName;
            c13gaLIZ = c13gb.LIZ();
        } else {
            c13gaLIZ = null;
        }
        int i = originChain.LJ.LIZJ.LIZJ;
        if (c13gaLIZ != null && (c13g5 = c13gaLIZ.LJ) != null) {
            C13GR c13gr = new C13GR(i, null, null, 0, null, null, 62);
            c13gr.LIZ = originChain.LJ.LIZJ.LIZ;
            c13g5.LIZJ = c13gr;
        }
        return c13gaLIZ;
    }

    private final <ORIGIN_MODEL> JSONObject getReportParams(C13GA<ORIGIN_MODEL> c13ga) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        c13ga.LJ.getClass();
        jSONObject.put("item_count", 0);
        c13ga.LJ.getClass();
        jSONObject.put("cur_item_list", "");
        jSONObject.put("cur_index", c13ga.LJ.LJIIIIZZ);
        jSONObject.put("duration", String.valueOf(System.currentTimeMillis() - c13ga.LJ.LJII));
        jSONObject.put(Scene.SCENE_SERVICE, c13ga.LIZIZ);
        jSONObject.put("trigger_source", c13ga.LJ.LIZJ.LIZJ);
        jSONObject.put(Constants.APP_ID, c13ga.LJ.LJIIL.LJII);
        return jSONObject;
    }

    public boolean cancelRankTaskWithSceneAndToken(String sceneName, String token) {
        C13GA<Object> c13ga;
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(token, "token");
        RankScene<Object> rankScene = this.sceneMap.get(sceneName);
        if (rankScene != null && (c13ga = rankScene.LIZLLL.get(token)) != null) {
            c13ga.LJ.LJFF = true;
            return true;
        }
        return false;
    }

    @Override // X.C13GD
    public <ORIGIN_MODEL> void registerScene(String sceneName, C20022813Fv<ORIGIN_MODEL> config) {
        C13EO c13eo;
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(config, "config");
        this.sceneMap.put(sceneName, new RankScene<>(sceneName, config, new ConcurrentHashMap(), getCandidateManager(config)));
        C13FQ c13fq = config.LIZ;
        if (c13fq.LIZIZ && (c13eo = config.LJ) != null) {
            c13eo.LIZLLL(config.LJII, config.LJIIIIZZ, c13fq.LIZ);
        }
    }

    public final <ORIGIN_MODEL> void reportFailEvent(C13GA<ORIGIN_MODEL> c13ga, C13GU c13gu) {
        C13GK<ORIGIN_MODEL> c13gk = c13ga.LJFF.LIZLLL;
        if (c13gk != null) {
            String str = c13ga.LJ.LJIIL.LJIILJJIL;
            JSONObject reportParams = getReportParams(c13ga);
            if (c13gu != null) {
                reportParams.put("status", c13gu.LIZ);
                reportParams.put("message", c13gu.LIZIZ);
                String str2 = c13gu.LIZJ;
                if (str2 != null) {
                    reportParams.put("err_msg", str2);
                }
            }
            c13gk.onEventV3(str, reportParams);
        }
    }

    @Override // X.C13GD
    public <ORIGIN_MODEL> void reportRankResult(C20022813Fv<ORIGIN_MODEL> sceneConfig, Map<String, String> result) throws JSONException {
        Object value;
        Intrinsics.checkNotNullParameter(sceneConfig, "sceneConfig");
        Intrinsics.checkNotNullParameter(result, "result");
        C13GK<ORIGIN_MODEL> c13gk = sceneConfig.LIZLLL;
        if (c13gk != null) {
            String str = sceneConfig.LJIILJJIL;
            JSONObject jSONObject = new JSONObject();
            Iterator<T> it = result.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str2 = (String) entry.getKey();
                if (str2 != null && (value = entry.getValue()) != null) {
                    jSONObject.put(str2, value);
                }
            }
            c13gk.onEventV3(str, jSONObject);
        }
    }

    @Override // X.C13GD
    public <ORIGIN_MODEL> String startRankTask(String sceneName, C13GR rankSessionConfig, List<? extends BaseRankModel<ORIGIN_MODEL>> dataSource, C13GQ<ORIGIN_MODEL> callback) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(rankSessionConfig, "rankSessionConfig");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        Intrinsics.checkNotNullParameter(callback, "callback");
        RankScene<Object> rankScene = this.sceneMap.get(sceneName);
        if (!(rankScene instanceof RankScene)) {
            rankScene = null;
        }
        RankScene<Object> rankScene2 = rankScene;
        if (rankScene2 == null) {
            callback.onFailed(new Exception("scene not found."));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start Error:");
            sb.append(System.currentTimeMillis());
            return StringBuilderCache.release(sb);
        }
        C13GA<Object> c13gaLIZIZ = C13GE.LIZIZ(rankScene2);
        String token = c13gaLIZIZ.LJI;
        Intrinsics.checkNotNullParameter(token, "token");
        rankScene2.LIZLLL.put(token, c13gaLIZIZ);
        C13G5<Object> c13g5 = c13gaLIZIZ.LJ;
        c13g5.getClass();
        c13g5.LIZJ = rankSessionConfig;
        C13G5<Object> c13g52 = c13gaLIZIZ.LJ;
        List<BaseRankModel<?>> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) dataSource);
        c13g52.getClass();
        Intrinsics.checkNotNullParameter(mutableList, "<set-?>");
        c13g52.LIZ = mutableList;
        Task.callInBackground(new ACallableS32S0400000_40(this, c13gaLIZIZ, rankScene2, callback, 1));
        return c13gaLIZIZ.LJI;
    }

    public <ORIGIN_MODEL> String startRankTask(String sceneName, C13GR rankSessionConfig, String indexIdentifier, C13GQ<ORIGIN_MODEL> callback) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(rankSessionConfig, "rankSessionConfig");
        Intrinsics.checkNotNullParameter(indexIdentifier, "indexIdentifier");
        Intrinsics.checkNotNullParameter(callback, "callback");
        RankScene<Object> rankScene = this.sceneMap.get(sceneName);
        if (!(rankScene instanceof RankScene)) {
            rankScene = null;
        }
        RankScene<Object> rankScene2 = rankScene;
        if (rankScene2 == null) {
            callback.onFailed(new Exception("scene not found."));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start Error:");
            sb.append(System.currentTimeMillis());
            return StringBuilderCache.release(sb);
        }
        C13GA<Object> c13gaLIZIZ = C13GE.LIZIZ(rankScene2);
        String token = c13gaLIZIZ.LJI;
        Intrinsics.checkNotNullParameter(token, "token");
        rankScene2.LIZLLL.put(token, c13gaLIZIZ);
        C13G5<Object> c13g5 = c13gaLIZIZ.LJ;
        c13g5.getClass();
        c13g5.LIZJ = rankSessionConfig;
        c13gaLIZIZ.LJ.LJIIIIZZ = indexIdentifier;
        Task.callInBackground(new ACallableS32S0400000_40(this, c13gaLIZIZ, rankScene2, callback, 0));
        return c13gaLIZIZ.LJI;
    }
}
