package com.ss.android.ugc.aweme.wire;

import X.C2125208Ed;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public class WireUseageMonitor {
    public static final Set<C2125208Ed> DEDUPLICATE_SET = new HashSet();

    public static String getStackTrace() {
        return Log.getStackTraceString(new Throwable());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void upload(final String str, final String str2) throws JSONException {
        Object obj = new Object(str, str2) { // from class: X.08Ed
            public final String LIZ;
            public final String LIZIZ;

            public final int hashCode() {
                int iHashCode;
                String str3 = this.LIZ;
                int iHashCode2 = 0;
                if (str3 == null) {
                    iHashCode = 0;
                } else {
                    iHashCode = str3.hashCode();
                }
                String str4 = this.LIZIZ;
                if (str4 != null) {
                    iHashCode2 = str4.hashCode();
                }
                return iHashCode + iHashCode2;
            }

            public final boolean equals(Object obj2) {
                if (obj2 == null) {
                    return false;
                }
                C2125208Ed c2125208Ed = (C2125208Ed) obj2;
                String str3 = this.LIZ;
                if (str3 == null) {
                    if (c2125208Ed.LIZ != null) {
                        return false;
                    }
                } else if (!str3.equals(c2125208Ed.LIZ)) {
                    return false;
                }
                String str4 = this.LIZIZ;
                String str5 = c2125208Ed.LIZIZ;
                if (str4 == null) {
                    if (str5 != null) {
                        return false;
                    }
                } else if (!str4.equals(str5)) {
                    return false;
                }
                return true;
            }

            {
                this.LIZ = str;
                this.LIZIZ = str2;
            }
        };
        Set<C2125208Ed> set = DEDUPLICATE_SET;
        if (set.contains(obj)) {
            return;
        }
        set.add(obj);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, str);
            jSONObject.put("method_name", str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wir3.wir4", "up", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        TerminalMonitor.monitorStatusRate("wire_usage_monitor", 1, jSONObject);
    }
}
