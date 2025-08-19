package com.ss.android.ugc.aweme.lancet;

import android.app.Application;
import android.util.Log;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.ToolUtils;
import me.ele.lancet.base.Origin;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class KevaImplLancet {
    public static Keva getRepoImpl(String str, String str2, int i, boolean z) {
        if ("ttlive_sdk_shared_pref_cache_v2".equals(str)) {
            try {
                Application application = ApplicationHolder.getApplication();
                if (application != null && !ToolUtils.isMainProcess(application)) {
                    Throwable th = new Throwable();
                    ALog.e("KevaImplLancet", "open ttlive_sdk_shared_pref_cache_v2 in sub process", th);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("mode", i);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("stack", Log.getStackTraceString(th));
                    ApmAgent.monitorEvent("live_sp_used_in_subprocess", jSONObject, new JSONObject(), jSONObject2);
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.la.kev19", "grep5imp", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return (Keva) Origin.call();
    }
}
