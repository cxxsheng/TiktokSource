package com.bytedance.apm6.consumer.slardar.send;

import O.O;
import X.C1284320jPv;
import X.C1284350jPy;
import android.app.Application;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.apm6.consumer.slardar.Constants;
import com.bytedance.apm6.foundation.context.ApmContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class DropDataMonitor {
    public volatile boolean init;
    public JSONArray items = new JSONArray();
    public long serverDropTime;
    public String serverLogId;
    public SharedPreferences sharedPreferences;

    public static final class InnerHolder {
        public static final DropDataMonitor instance = new DropDataMonitor();
    }

    /* loaded from: classes13.dex */
    public enum Reason {
        SERVER_DROP("server drop message"),
        FULL_DISK("disk is full");

        public String reason;

        @Override // java.lang.Enum
        public String toString() {
            return this.reason;
        }

        Reason(String str) {
            this.reason = str;
        }
    }

    public static DropDataMonitor getInstance() {
        return InnerHolder.instance;
    }

    private synchronized void ensureInit() {
        if (this.init) {
            return;
        }
        this.init = true;
        Application application = C1284350jPy.LIZIZ;
        new StringBuilder();
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(application, O.C(ApmContext.getCurrentProcessName(), "_drop_message"), 0);
        this.sharedPreferences = sharedPreferences;
        String string = sharedPreferences.getString("drop_data_items", "");
        if (!TextUtils.isEmpty(string)) {
            try {
                this.items = new JSONArray(string);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm6.con37.slardar.sen4.DropDataMonitor", "ensin", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public JSONArray getItems() {
        ensureInit();
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        for (int i = 0; i < this.items.length(); i++) {
            try {
                if (i < 10) {
                    jSONArray.put(this.items.get(i));
                } else {
                    jSONArray2.put(this.items.get(i));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm6.con37.slardar.sen4.DropDataMonitor", "getItems", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        this.items = jSONArray2;
        this.sharedPreferences.edit().putString("drop_data_items", this.items.toString()).commit();
        return jSONArray;
    }

    public void setServerLogId(String str) {
        this.serverLogId = str;
    }

    public void setServerTimeStamp(long j) {
        this.serverDropTime = j;
    }

    public void monitorDropLog(long j, long j2, long j3, Reason reason) throws JSONException {
        ensureInit();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("log_type", "server_drop_data");
            jSONObject.put("timestamp", j3);
            jSONObject.put("drop_data_count", j);
            jSONObject.put("drop_data_bytes", j2);
            if (reason == Reason.SERVER_DROP) {
                jSONObject.put("x-tt-logid", this.serverLogId);
                jSONObject.put("drop_timestamp", this.serverDropTime);
            }
            if (reason != null) {
                jSONObject.put("drop_reason", reason);
            }
            this.items.put(jSONObject);
            if (C1284350jPy.LIZ()) {
                C1284320jPv.LIZ(Constants.TAG, O.C("monitorDropLog:", this.items.toString()));
            }
            this.sharedPreferences.edit().putString("drop_data_items", this.items.toString()).commit();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm6.con37.slardar.sen4.DropDataMonitor", "monitorDropLog", "java/lang/Exception", ProfileManager.VERSION);
            C1284320jPv.LIZJ(Constants.TAG, "monitorDropLog:", e);
        }
    }
}
