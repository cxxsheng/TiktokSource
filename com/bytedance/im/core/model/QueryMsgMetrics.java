package com.bytedance.im.core.model;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class QueryMsgMetrics {
    public String LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public boolean LJIIIZ;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.LIZ;
            if (str != null) {
                jSONObject.put("task_name", str);
            }
            long j = this.LIZIZ;
            if (j > 0) {
                long j2 = this.LIZLLL;
                if (j2 > 0 && j2 > j) {
                    jSONObject.put("sdk_query_msg_check_sub_thread_time", j2 - j);
                }
            }
            long j3 = this.LJ;
            if (j3 > 0) {
                long j4 = this.LIZLLL;
                if (j4 > 0 && j3 > j4) {
                    jSONObject.put("sdk_query_msg_duration", j3 - j4);
                }
            }
            long j5 = this.LJI;
            if (j5 > 0) {
                long j6 = this.LJ;
                if (j6 > 0 && j5 > j6) {
                    jSONObject.put("sdk_query_msg_repair_duration", j5 - j6);
                }
            }
            long j7 = this.LJII;
            if (j7 > 0) {
                long j8 = this.LJI;
                if (j8 > 0 && j7 > j8) {
                    jSONObject.put("sdk_load_db_msg_intercept", j7 - j8);
                }
            }
            long j9 = this.LJIIIIZZ;
            if (j9 > 0) {
                long j10 = this.LJII;
                if (j10 > 0 && j9 > j10) {
                    jSONObject.put("sdk_init_callback_sub_thread", j9 - j10);
                }
            }
            long j11 = this.LJFF;
            if (j11 > 0) {
                long j12 = this.LJIIIIZZ;
                if (j12 > 0 && j11 > j12) {
                    jSONObject.put("sdk_query_msg_check_main_thread_duration", j11 - j12);
                }
            }
            long j13 = this.LIZJ;
            if (j13 > 0) {
                long j14 = this.LIZIZ;
                if (j13 > j14) {
                    jSONObject.put("sdk_query_msg_commit_task_duration", j13 - j14);
                }
            }
            jSONObject.put("sdk_query_msg_enter_from_inject", this.LJIIIZ);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.mo.que11", "dum", "org/json/JSONException", ProfileManager.VERSION);
            return jSONObject;
        }
    }
}
