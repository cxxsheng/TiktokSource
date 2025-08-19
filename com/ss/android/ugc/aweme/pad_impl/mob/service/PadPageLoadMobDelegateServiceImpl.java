package com.ss.android.ugc.aweme.pad_impl.mob.service;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.pad_api.experiment.PadPageLoadMobDelegateSamplingExperiment;
import com.ss.android.ugc.aweme.pad_api.mob.IPadPageLoadMobDelegateService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class PadPageLoadMobDelegateServiceImpl implements IPadPageLoadMobDelegateService {
    public static volatile PadPageLoadMobDelegateServiceImpl LIZ;

    public static PadPageLoadMobDelegateServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (PadPageLoadMobDelegateServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PadPageLoadMobDelegateServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.mob.IPadPageLoadMobDelegateService
    public final void LIZIZ(String scene) throws JSONException {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!PadPageLoadMobDelegateSamplingExperiment.LIZ(scene)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", scene);
        jSONObject.put("action", "open");
        jSONObject.put("error_code", -10000);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dev_pad_channel_refresh", jSONObject, "com.ss.android.ugc.aweme.pad_impl.mob.service.PadPageLoadMobDelegateServiceImpl", "com.ss.android.ugc.aweme.pad_impl.mob.service.PadPageLoadMobDelegateServiceImpl", "onDataLoadFailed", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.pad_api.mob.IPadPageLoadMobDelegateService
    public final void LIZ(long j, JSONObject json) throws JSONException {
        long jOptLong;
        long jOptLong2;
        int i;
        Intrinsics.checkNotNullParameter(json, "json");
        String strOptString = json.optString(Scene.SCENE_SERVICE);
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        if (!PadPageLoadMobDelegateSamplingExperiment.LIZ(strOptString)) {
            return;
        }
        int iOptInt = json.optInt("mode");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("tab_name", json.optString(Scene.SCENE_SERVICE));
        jSONObject.put("enter_from", json.optString(Scene.SCENE_SERVICE));
        jSONObject.put("action", "open");
        long jOptLong3 = 0;
        if ((65536 & iOptInt) != 0) {
            jOptLong = json.optLong("data_load_cost");
        } else if ((iOptInt & 256) != 0) {
            jOptLong = json.optLong("cache_data_load_cost");
        } else {
            jOptLong = 0;
        }
        jSONObject.put("query_duration", jOptLong);
        if ((268435456 & iOptInt) != 0) {
            jOptLong2 = json.optLong("first_render_cost");
        } else if ((16777216 & iOptInt) != 0) {
            jOptLong2 = json.optLong("image_load_cost");
        } else {
            jOptLong2 = 0;
        }
        jSONObject.put("show_duration", jOptLong2);
        jSONObject.put("total_duration", System.currentTimeMillis() - j);
        if ((1048576 & iOptInt) != 0) {
            jOptLong3 = json.optLong("data_show_cost");
        }
        jSONObject.put("build_duration", jOptLong3);
        if (json.optInt("data_count") <= 0) {
            i = -10000;
        } else {
            i = 0;
        }
        jSONObject.put("error_code", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dev_pad_channel_refresh", jSONObject, "com.ss.android.ugc.aweme.pad_impl.mob.service.PadPageLoadMobDelegateServiceImpl", "com.ss.android.ugc.aweme.pad_impl.mob.service.PadPageLoadMobDelegateServiceImpl", "report", "(JLorg/json/JSONObject;)V", "0");
    }
}
