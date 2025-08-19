package com.ss.android.ugc.aweme.modules.relatedList.preload;

import X.C0YR2;
import X.C1214120hah;
import X.C20224013xz;
import X.C20224113y0;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.network.RecommendRelatedDataSource;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class RVListPreloadManager {
    public static final RecommendRelatedDataSource LIZ = new RecommendRelatedDataSource(20);
    public static final C20224013xz LIZIZ = new C20224013xz();
    public static final C1214120hah LIZJ = new C1214120hah();
    public static final C20224113y0 LIZLLL = new C20224113y0();

    static {
        new Object() { // from class: X.13y1
            {
                new HashMap();
                new HashMap();
            }
        };
    }

    public static void LIZ(Aweme feedAweme, Aweme relatedAweme, Map extra, String scene, int i) {
        Intrinsics.checkNotNullParameter(feedAweme, "feedAweme");
        Intrinsics.checkNotNullParameter(relatedAweme, "relatedAweme");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(scene, "scene");
        String aid = relatedAweme.getAid();
        if (aid != null && !LIZIZ.LIZ(aid)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("related_aweme_id", aid);
            linkedHashMap.put("preload_from", String.valueOf(i));
            linkedHashMap.put(Scene.SCENE_SERVICE, scene);
            JSONObject jSONObject = new JSONObject();
            C0YR2.LIZ(linkedHashMap, jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            C0YR2.LIZ(linkedHashMap, jSONObject2);
            ApmAgent.monitorEvent("related_video_preload", jSONObject, jSONObject2, null);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("related_video_preload", jSONObject, "com.ss.android.ugc.aweme.performance.ET", "com.ss.android.ugc.aweme.performance.ET", "mobPreload", "(Ljava/lang/String;ILjava/lang/String;)V", "0");
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new RVListPreloadManager$preload$1(relatedAweme, feedAweme, extra, scene, aid, null), 2, null);
        }
    }
}
