package com.bytedance.reparo.core.common.event;

import X.C0H8E;
import X.C1G88;
import X.C1G8A;
import android.os.SystemClock;
import com.bytedance.reparo.core.exception.PatchException;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class Event {
    public static volatile String LJIILJJIL;
    public static volatile Boolean LJIILL;
    public int LIZIZ;
    public long LJ;
    public boolean LJFF;
    public int LJII;
    public PatchException LJIIIIZZ;
    public HashMap<String, Object> LJIIJ;
    public HashMap<String, Object> LJIIJJI;
    public HashMap<String, Object> LJIIL;
    public C1G8A LJIILIIL;
    public String LIZ = "";
    public String LIZJ = "";
    public long LIZLLL = -1;
    public boolean LJI = true;
    public String LJIIIZ = "";

    public final HashMap<String, Object> LJFF() {
        if (this.LJIIJJI == null) {
            this.LJIIJJI = new HashMap<>();
        }
        return this.LJIIJJI;
    }

    public Event() {
        this.LJ = -1L;
        this.LJ = SystemClock.elapsedRealtime();
    }

    public final long LJI() {
        if (!this.LJFF || this.LIZLLL == -1) {
            return -1L;
        }
        if (this.LJ == -1) {
            this.LJ = SystemClock.elapsedRealtime();
        }
        return this.LJ - this.LIZLLL;
    }

    public final String LJII() {
        int i = this.LIZIZ;
        if (i == 2) {
            return C0H8E.LIZ(this.LJIIIIZZ);
        }
        if (i != 1) {
            return "";
        }
        return C1G88.LIZ("");
    }

    public final void LJIIIZ() {
        if (this.LJIILIIL == null) {
            return;
        }
        if (this.LJFF && this.LIZLLL != -1 && this.LJ == -1) {
            this.LJ = SystemClock.elapsedRealtime();
        }
        this.LJIILIIL.LIZ(this);
    }

    public final JSONObject LIZIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("is_success", Boolean.valueOf(this.LJI));
        jSONObject.putOpt("is_main_process", C1G88.LIZ(LJIILL));
        HashMap<String, Object> map = this.LJIIJJI;
        if (map != null && map.size() != 0) {
            for (Map.Entry<String, Object> entry : this.LJIIJJI.entrySet()) {
                jSONObject.putOpt(entry.getKey(), entry.getValue());
            }
        }
        return jSONObject;
    }

    public final JSONObject LIZLLL() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (this.LJFF) {
            long j = this.LIZLLL;
            if (j != -1) {
                jSONObject.putOpt("duration", Long.valueOf(this.LJ - j));
            }
        }
        HashMap<String, Object> map = this.LJIIJ;
        if (map != null && map.size() != 0) {
            for (Map.Entry<String, Object> entry : this.LJIIJ.entrySet()) {
                jSONObject.putOpt(entry.getKey(), entry.getValue());
            }
        }
        return jSONObject;
    }

    public final JSONObject LIZJ() throws JSONException {
        Object objValueOf;
        Object objValueOf2;
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("process_name", C1G88.LIZ(LJIILJJIL));
        jSONObject.putOpt("tag", C1G88.LIZ(this.LIZ));
        jSONObject.putOpt("step", C1G88.LIZ(this.LIZJ));
        jSONObject.putOpt("step_desc", C1G88.LIZ(""));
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
            jSONObject.putOpt("error_msg", C0H8E.LIZ(this.LJIIIIZZ));
        } else if (i == 1) {
            jSONObject.putOpt("error_msg", C1G88.LIZ(""));
        } else if (i == 0) {
            jSONObject.putOpt("msg", C1G88.LIZ(this.LJIIIZ));
        }
        HashMap<String, Object> map = this.LJIIL;
        if (map != null && map.size() != 0) {
            for (Map.Entry<String, Object> entry : this.LJIIL.entrySet()) {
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
        LIZ(sb, "msg", this.LJIIIZ, false);
        LIZ(sb, "error_msg", "", false);
        LIZ(sb, "metrics_map", this.LJIIJ, false);
        LIZ(sb, "category_map", this.LJIIJJI, false);
        LIZ(sb, "extra_map", this.LJIIL, false);
        LIZ(sb, BgAudioManagerClient.API_CALLBACK_EXCEPTION, this.LJIIIIZZ, true);
        sb.append("}");
        return sb.toString();
    }

    public final void LJ(PatchException patchException) {
        this.LJIIIIZZ = patchException;
        this.LJII = patchException.getErrorCode();
    }

    public final void LJIIIIZZ(Object obj, String str) {
        LJFF().put(str, obj);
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
