package com.bytedance.hotfix.common.event;

import X.C1785220wRp;
import X.C1G89;
import X.C2330971G6a;
import android.content.Context;
import com.bytedance.hotfix.common.utils.ProcessUtils;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class Event {
    public static volatile String LJIILIIL;
    public static volatile Boolean LJIILJJIL;
    public static volatile Context LJIILL;
    public int LIZIZ;
    public long LJ;
    public boolean LJFF;
    public Throwable LJII;
    public HashMap<String, Object> LJIIIZ;
    public HashMap<String, Object> LJIIJ;
    public HashMap<String, Object> LJIIJJI;
    public C1G89 LJIIL;
    public String LIZ = "";
    public String LIZJ = "";
    public long LIZLLL = -1;
    public boolean LJI = true;
    public String LJIIIIZZ = "";

    public final HashMap<String, Object> LJ() {
        if (this.LJIIJ == null) {
            this.LJIIJ = new HashMap<>();
        }
        return this.LJIIJ;
    }

    public final void LJIIIIZZ() {
        C1G89 c1g89 = this.LJIIL;
        if (c1g89 == null) {
            return;
        }
        c1g89.LIZ(this);
    }

    public Event() {
        this.LJ = -1L;
        this.LJ = System.currentTimeMillis();
    }

    public final long LJFF() {
        if (!this.LJFF || this.LIZLLL == -1) {
            return -1L;
        }
        if (this.LJ == -1) {
            this.LJ = System.currentTimeMillis();
        }
        return this.LJ - this.LIZLLL;
    }

    public final String LJI() {
        int i = this.LIZIZ;
        if (i == 2) {
            return C1785220wRp.LIZ(this.LJII);
        }
        if (i != 1) {
            return "";
        }
        return C2330971G6a.LIZ("");
    }

    public final JSONObject LIZIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("is_success", Boolean.valueOf(this.LJI));
        if (LJIILJJIL == null) {
            synchronized (this) {
                if (LJIILJJIL == null) {
                    LJIILJJIL = Boolean.valueOf(ProcessUtils.isMainProcess(LJIILL));
                }
            }
        }
        jSONObject.putOpt("is_main_process", C2330971G6a.LIZ(LJIILJJIL));
        HashMap<String, Object> map = this.LJIIJ;
        if (map != null && map.size() != 0) {
            for (Map.Entry<String, Object> entry : this.LJIIJ.entrySet()) {
                jSONObject.putOpt(entry.getKey(), entry.getValue());
            }
        }
        return jSONObject;
    }

    public final JSONObject LIZLLL() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (this.LJFF && this.LIZLLL != -1) {
            if (this.LJ == -1) {
                this.LJ = System.currentTimeMillis();
            }
            jSONObject.putOpt("duration", Long.valueOf(this.LJ - this.LIZLLL));
        }
        HashMap<String, Object> map = this.LJIIIZ;
        if (map != null && map.size() != 0) {
            for (Map.Entry<String, Object> entry : this.LJIIIZ.entrySet()) {
                jSONObject.putOpt(entry.getKey(), entry.getValue());
            }
        }
        return jSONObject;
    }

    public final JSONObject LIZJ() throws JSONException {
        Object objValueOf;
        Object objValueOf2;
        JSONObject jSONObject = new JSONObject();
        if (LJIILIIL == null) {
            synchronized (this) {
                if (LJIILIIL == null) {
                    LJIILIIL = ProcessUtils.getCurrentProcessName(LJIILL);
                }
            }
        }
        jSONObject.putOpt("process_name", C2330971G6a.LIZ(LJIILIIL));
        jSONObject.putOpt("tag", C2330971G6a.LIZ(this.LIZ));
        jSONObject.putOpt("step", C2330971G6a.LIZ(this.LIZJ));
        jSONObject.putOpt("step_desc", C2330971G6a.LIZ(""));
        long j = this.LIZLLL;
        if (j == -1) {
            objValueOf = "";
        } else {
            objValueOf = Long.valueOf(j);
        }
        jSONObject.putOpt("start_time", objValueOf);
        long j2 = this.LJ;
        if (j2 == -1) {
            objValueOf2 = "";
        } else {
            objValueOf2 = Long.valueOf(j2);
        }
        jSONObject.putOpt("end_time", objValueOf2);
        int i = this.LIZIZ;
        if (i == 2) {
            jSONObject.putOpt("error_msg", C1785220wRp.LIZ(this.LJII));
        } else if (i == 1) {
            jSONObject.putOpt("error_msg", C2330971G6a.LIZ(""));
        } else if (i == 0) {
            jSONObject.putOpt("msg", C2330971G6a.LIZ(this.LJIIIIZZ));
        }
        HashMap<String, Object> map = this.LJIIJJI;
        if (map != null && map.size() != 0) {
            for (Map.Entry<String, Object> entry : this.LJIIJJI.entrySet()) {
                jSONObject.putOpt(entry.getKey(), entry.getValue());
            }
        }
        return jSONObject;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("{    \n");
        LIZ(sb, "tag", this.LIZ, false);
        int i = this.LIZIZ;
        if (i == 0) {
            str = "msg";
        } else if (i == 1) {
            str = "error_msg";
        } else if (i != 2) {
            str = "";
        } else {
            str = "error_exception";
        }
        LIZ(sb, "event_type", str, false);
        LIZ(sb, "step", this.LIZJ, false);
        LIZ(sb, "step_desc", "", false);
        LIZ(sb, "start_time", Long.valueOf(this.LIZLLL), false);
        LIZ(sb, "end_time", Long.valueOf(this.LJ), false);
        LIZ(sb, "collectDuration", Boolean.valueOf(this.LJFF), false);
        LIZ(sb, "is_success", Boolean.valueOf(this.LJI), false);
        LIZ(sb, "msg", this.LJIIIIZZ, false);
        LIZ(sb, "error_msg", "", false);
        LIZ(sb, "metrics_map", this.LJIIIZ, false);
        LIZ(sb, "category_map", this.LJIIJ, false);
        LIZ(sb, "extra_map", this.LJIIJJI, false);
        LIZ(sb, BgAudioManagerClient.API_CALLBACK_EXCEPTION, this.LJII, true);
        sb.append("}");
        return sb.toString();
    }

    public final void LJII(Object obj, String str) {
        LJ().put(str, obj);
    }

    public static void LIZ(StringBuilder sb, String str, Object obj, boolean z) {
        sb.append("\"");
        sb.append(str);
        sb.append("\"");
        sb.append(Constants.COLON_SEPARATOR);
        sb.append("\"");
        sb.append(obj);
        sb.append("\"");
        if (z) {
            sb.append("\n");
        } else {
            sb.append(",\n");
        }
    }
}
