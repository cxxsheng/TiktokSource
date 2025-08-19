package com.bytedance.patch.monitor;

import X.C19772412Hn;
import X.InterfaceC19773112Hu;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.Constants;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class Event {
    public int LIZIZ;
    public long LJ;
    public boolean LJFF;
    public Throwable LJII;
    public HashMap<String, Object> LJIIIIZZ;
    public HashMap<String, Object> LJIIIZ;
    public InterfaceC19773112Hu LJIIJ;
    public String LIZ = "";
    public String LIZJ = "";
    public long LIZLLL = -1;
    public boolean LJI = true;

    public Event() {
        this.LJ = -1L;
        this.LJ = SystemClock.elapsedRealtime();
    }

    public final JSONObject LIZIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("is_success", Boolean.valueOf(this.LJI));
        HashMap<String, Object> map = this.LJIIIZ;
        if (map != null && map.size() != 0) {
            for (Map.Entry<String, Object> entry : this.LJIIIZ.entrySet()) {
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
        HashMap<String, Object> map = this.LJIIIIZZ;
        if (map != null && map.size() != 0) {
            for (Map.Entry<String, Object> entry : this.LJIIIIZZ.entrySet()) {
                jSONObject.putOpt(entry.getKey(), entry.getValue());
            }
        }
        return jSONObject;
    }

    public final void LJI() {
        int i;
        InterfaceC19773112Hu interfaceC19773112Hu = this.LJIIJ;
        if (interfaceC19773112Hu == null) {
            return;
        }
        interfaceC19773112Hu.getClass();
        C19772412Hn c19772412HnLIZ = C19772412Hn.LIZ();
        c19772412HnLIZ.getClass();
        try {
            String str = this.LIZJ;
            JSONObject jSONObjectLIZLLL = LIZLLL();
            JSONObject jSONObjectLIZIZ = LIZIZ();
            JSONObject jSONObjectLIZJ = LIZJ();
            if (c19772412HnLIZ.LIZ == null) {
                c19772412HnLIZ.LIZ = SDKMonitorUtils.getInstance("3913");
            }
            SDKMonitor sDKMonitor = c19772412HnLIZ.LIZ;
            if (this.LJI) {
                i = 1;
            } else {
                i = 0;
            }
            sDKMonitor.monitorStatusAndEvent(str, i, jSONObjectLIZIZ, jSONObjectLIZLLL, jSONObjectLIZJ);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.patch.mon.MonitorService", "re", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public final JSONObject LIZJ() throws JSONException {
        Object objValueOf;
        Object objValueOf2;
        JSONObject jSONObject = new JSONObject();
        String str = this.LIZ;
        String string = "";
        if (str == null) {
            str = "";
        } else {
            str.toString();
        }
        jSONObject.putOpt("tag", str);
        String str2 = this.LIZJ;
        if (str2 == null) {
            str2 = "";
        } else {
            str2.toString();
        }
        jSONObject.putOpt("step", str2);
        "".toString();
        jSONObject.putOpt("step_desc", "");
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
            Throwable th = this.LJII;
            if (th != null) {
                StringWriter stringWriter = new StringWriter();
                th.printStackTrace(new PrintWriter(stringWriter));
                string = stringWriter.toString();
            }
            jSONObject.putOpt("error_msg", string);
        } else {
            if (i == 1) {
                "".toString();
                jSONObject.putOpt("error_msg", "");
                return jSONObject;
            }
            if (i == 0) {
                "".toString();
                jSONObject.putOpt("msg", "");
                return jSONObject;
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
        LIZ(sb, "msg", "", false);
        LIZ(sb, "error_msg", "", false);
        LIZ(sb, "metrics_map", this.LJIIIIZZ, false);
        LIZ(sb, "category_map", this.LJIIIZ, false);
        LIZ(sb, "extra_map", null, false);
        LIZ(sb, BgAudioManagerClient.API_CALLBACK_EXCEPTION, this.LJII, true);
        sb.append("}");
        return sb.toString();
    }

    public final void LJ(Object obj, String str) {
        if (this.LJIIIZ == null) {
            this.LJIIIZ = new HashMap<>();
        }
        this.LJIIIZ.put(str, obj);
    }

    public final void LJFF(Object obj, String str) {
        if (this.LJIIIIZZ == null) {
            this.LJIIIIZZ = new HashMap<>();
        }
        this.LJIIIIZZ.put(str, obj);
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
