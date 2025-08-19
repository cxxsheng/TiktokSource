package com.ss.android.ugc.aweme.ml.video.performance.image;

import X.C0URP;
import X.C2398109Lc;
import androidx.lifecycle.ViewModel;
import com.bytedance.apm.ApmAgent;
import com.bytedance.scene.Scene;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class LVImageLoaderMonitorVM extends ViewModel {
    public static final /* synthetic */ int b = 0;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1304));

    public final ConcurrentHashMap<String, C0URP> Yk1() {
        return (ConcurrentHashMap) this.a.getValue();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Yk1().clear();
    }

    public final void Zk1(String str, Throwable th, C2398109Lc params) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        if (str == null) {
            return;
        }
        C0URP c0urp = Yk1().get(str);
        if (c0urp != null) {
            Map<String, Object> mapLIZ = params.LIZ();
            mapLIZ.put("uri", str);
            if (th != null) {
                mapLIZ.put("error", th.toString());
            }
            al1(params.LIZ.getScene(), System.currentTimeMillis() - c0urp.LIZ, -1, 0, params, mapLIZ);
        }
        Yk1().remove(str);
    }

    public static void al1(String scene, long j, int i, int i2, C2398109Lc params, Map map) throws JSONException {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(params, "params");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, scene);
        jSONObject.put("image_origin", i2);
        jSONObject.put("is_success", i);
        jSONObject.put("is_long_video", params.LIZLLL);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("load_cost", j);
        JSONObject jSONObject3 = new JSONObject();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                jSONObject3.put((String) entry.getKey(), entry.getValue());
            }
        }
        ApmAgent.monitorEvent("lvideo_image_monitor", jSONObject, jSONObject2, jSONObject3);
    }
}
