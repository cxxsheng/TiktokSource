package com.ss.android.ugc.aweme.horizon.model;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Pair;
import kotlin.TuplesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class HorizonImageLoadParams {
    public String LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public long LJFF;
    public String LJII;
    public int LJIIIZ;
    public String LJIIJ;
    public int LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public int LJIILJJIL;
    public String LJIILL;
    public int LJIILLIIL;
    public String LJIIZILJ;
    public float LJIJ;
    public long LJIJI;
    public float LJIJJ;
    public long LJIJJLI;
    public int LJIL;
    public int LJJ;
    public Integer LJJI;
    public boolean LJJIFFI;
    public boolean LJJII;
    public int LJJIII;
    public int LJJIIJ;
    public String LJJIIZ;
    public String LJJIIZI;
    public int LJJIJ;
    public long LJI = -1;
    public int LJIIIIZZ = 1;
    public Pair<Integer, Integer> LJJIIJZLJL = TuplesKt.to(0, 0);

    public final boolean isCache() {
        return false;
    }

    public final String getAid() {
        return this.LJIIL;
    }

    public final long getDuration() {
        return this.LJFF;
    }

    public final String getErrorMsg() {
        return this.LJII;
    }

    public final void LIZ(JSONObject jSONObject) throws JSONException {
        try {
            String str = this.LJIIL;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            jSONObject.put("group_id", str);
            jSONObject.put("clip_type", this.LJIILJJIL);
            String str3 = this.LJIILL;
            if (str3 == null) {
                str3 = "";
            }
            jSONObject.put("clip_format", str3);
            jSONObject.put("video_quality", this.LJIILLIIL);
            jSONObject.put("play_ladder_gear", this.LJIIZILJ);
            jSONObject.put("super_resolution_type", String.valueOf(0.0f));
            jSONObject.put("is_super_resolution", 0);
            jSONObject.put("clip_bitrate", (int) this.LJIJ);
            jSONObject.put("clip_size", this.LJIJI);
            jSONObject.put("video_fps", (int) this.LJIJJ);
            jSONObject.put("clip_codec", this.LJJI);
            jSONObject.put("clip_duration", (int) this.LJIJJLI);
            jSONObject.put("internet_speed", this.LJIL);
            String str4 = this.LIZ;
            if (str4 == null) {
                str4 = "";
            }
            jSONObject.put("enter_from", str4);
            jSONObject.put(Scene.SCENE_SERVICE, this.LIZIZ);
            jSONObject.put("duration", (int) this.LJFF);
            jSONObject.put("status", this.LIZJ);
            jSONObject.put("error_code", this.LIZLLL);
            jSONObject.put("error_msg", this.LJII);
            jSONObject.put("index", this.LJ);
            jSONObject.put("total_count", this.LJIIJJI);
            jSONObject.put("clip_cnt", this.LJIIJJI);
            jSONObject.put("has_cache", 0);
            String str5 = this.LJIIL;
            if (str5 == null) {
                str5 = "";
            }
            jSONObject.put("aweme_id", str5);
            String str6 = this.LJIILIIL;
            if (str6 != null) {
                str2 = str6;
            }
            jSONObject.put("resolution", str2);
            jSONObject.put("is_first_load", this.LJIIIIZZ);
            jSONObject.put("image_origin", this.LJIIIZ);
            jSONObject.put("image_type", this.LJJ);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hor.mo.hor3", "bucomp", "org/json/JSONException", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
    }

    public final JSONObject LIZIZ(JSONObject jSONObject) throws JSONException {
        int i;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("pic_ratio", this.LJJIIZI);
            jSONObject.put("resolution", this.LJIILIIL);
            jSONObject.put("image_origin", this.LJIIIZ);
            jSONObject.put("image_type", this.LJJ);
            jSONObject.put("clip_bitrate", (int) this.LJIJ);
            jSONObject.put("clip_duration", (int) this.LJIJJLI);
            String str = this.LJIILL;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            jSONObject.put("clip_format", str);
            jSONObject.put("clip_type", this.LJIILJJIL);
            jSONObject.put("clip_size", this.LJIJI);
            jSONObject.put("video_fps", (int) this.LJIJJ);
            jSONObject.put("video_quality", this.LJIILLIIL);
            jSONObject.put("clip_codec", this.LJJI);
            jSONObject.put("video_resolution_width", this.LJJIIJZLJL.getFirst().intValue());
            jSONObject.put("video_resolution_height", this.LJJIIJZLJL.getSecond().intValue());
            int i2 = 1;
            if (this.LJJIFFI) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("used_sr", i);
            if (!this.LJJII) {
                i2 = 0;
            }
            jSONObject.put("used_sharp", i2);
            jSONObject.put("resolution_height", this.LJJIIJ);
            jSONObject.put("resolution_width", this.LJJIII);
            jSONObject.put("video_play_url", this.LJJIIZ);
            jSONObject.put("error_msg", this.LJII);
            jSONObject.put("format", this.LJIILL);
            jSONObject.put("error_code", this.LIZLLL);
            String str3 = this.LJIIJ;
            if (str3 != null) {
                str2 = str3;
            }
            jSONObject.put("url", str2);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hor.mo.hor3", "buildShowEndParams", "org/json/JSONException", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            return jSONObject;
        }
    }
}
