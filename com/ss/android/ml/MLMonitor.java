package com.ss.android.ml;

import X.C200050138z;
import X.C200073139w;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class MLMonitor {
    public final String LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public float[] LJIJI;
    public HashMap<String, Object> LJIJJLI;
    public boolean LIZ = Utils.LIZ;
    public final C200050138z LJFF = new C200050138z();
    public final C200050138z LJI = new C200050138z();
    public final C200050138z LJII = new C200050138z();
    public boolean LJIIIIZZ = false;
    public boolean LJIIIZ = false;
    public boolean LJIIJ = false;
    public final C200050138z LJIIJJI = new C200050138z();
    public final C200050138z LJIIL = new C200050138z();
    public final C200050138z LJIILIIL = new C200050138z();
    public final C200050138z LJIILJJIL = new C200050138z();
    public boolean LJIILL = false;
    public String LJIILLIIL = null;
    public Float LJIIZILJ = null;
    public boolean LJIJ = false;
    public boolean LJIJJ = false;

    public final void LIZ() {
        this.LJIIJJI.LIZ();
        this.LJIIL.LIZ();
        this.LJIILIIL.LIZ();
        this.LJIILJJIL.LIZ();
        this.LJIILL = false;
        this.LJIILLIIL = null;
        this.LJIIZILJ = null;
    }

    public String getFinalModelName() {
        if (this.LIZLLL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZJ);
            sb.append("_opt2");
            return StringBuilderCache.release(sb);
        }
        return this.LIZJ;
    }

    public final String toString() throws JSONException {
        int i;
        int i2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Scene.SCENE_SERVICE, this.LIZIZ);
            jSONObject.put("model_name", getFinalModelName());
            jSONObject.put("sdk_duration", this.LJFF.LIZIZ());
            jSONObject.put("download_cost", this.LJI.LIZIZ());
            jSONObject.put("model_cost", this.LJII.LIZIZ());
            int i3 = 1;
            if (this.LJIIIIZZ) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("sdk_success", i);
            if (this.LJIIIZ) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            jSONObject.put("download_suc", i2);
            if (!this.LJIIJ) {
                i3 = 0;
            }
            jSONObject.put("model_load_suc", i3);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ml.MLMonitor", "getSdkInitMonitorData", "org/json/JSONException", ProfileManager.VERSION);
            C200073139w.LIZ("ml#evaluator", "getSdkInitMonitorData error!", e);
        }
        this.LJFF.LIZ();
        this.LJI.LIZ();
        this.LJII.LIZ();
        this.LJIIIIZZ = false;
        this.LJIIIZ = false;
        this.LJIIJ = false;
        try {
            jSONObject.put(Scene.SCENE_SERVICE, this.LIZIZ);
            jSONObject.put("model_name", getFinalModelName());
            jSONObject.put("sdk_duration", this.LJIIJJI.LIZIZ());
            jSONObject.put("pre_cost", this.LJIIL.LIZIZ());
            jSONObject.put("infer_cost", this.LJIILIIL.LIZIZ());
            jSONObject.put("post_cost", this.LJIILJJIL.LIZIZ());
            jSONObject.put("sdk_success", this.LJIILL ? 1 : 0);
            String str = this.LJIILLIIL;
            if (str != null) {
                jSONObject.put("s_result", str);
            }
            if (this.LJIIZILJ != null) {
                jSONObject.put("f_result", r0.floatValue());
            }
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.ml.MLMonitor", "getSdkRunMonitorData", "org/json/JSONException", ProfileManager.VERSION);
            C200073139w.LIZ("ml#evaluator", "getSdkRunMonitorData error!", e2);
        }
        LIZ();
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public final void LIZIZ(boolean z) {
        if (this.LIZ && !this.LJ) {
            this.LJFF.LIZIZ = System.currentTimeMillis();
            this.LJIIIIZZ = z;
            this.LJ = true;
        }
    }

    public final void LIZJ(boolean z) {
        if (this.LIZ && !this.LJ) {
            this.LJII.LIZIZ = System.currentTimeMillis();
            this.LJIIJ = z;
        }
    }

    public MLMonitor(String str) {
        this.LIZIZ = str;
    }
}
