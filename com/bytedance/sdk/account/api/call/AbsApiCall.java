package com.bytedance.sdk.account.api.call;

import X.C0VRO;
import X.C0VRQ;
import X.C804750Vao;
import X.InterfaceC801990VRi;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.impl.AbsControllerApiCall;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public abstract class AbsApiCall<T extends BaseApiResponse> extends AbsControllerApiCall {
    public boolean b;

    public abstract void onResponse(T t2);

    public Map<String, String> onSendBDAccountEvent(T t2) {
        return null;
    }

    public JSONObject onSendEvent(String str) {
        return null;
    }

    public boolean isCancel() {
        return this.b;
    }

    public void cancel() {
        this.b = true;
        cancelApi();
    }

    public final void dispatchOnResponse(T t2) {
        if (!isCancel()) {
            InterfaceC801990VRi interfaceC801990VRi = this.a;
            if (interfaceC801990VRi != null && (interfaceC801990VRi instanceof C0VRO)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                C0VRQ c0vrq = ((C0VRO) interfaceC801990VRi).LJFF;
                if (c0vrq != null && c0vrq.LIZ) {
                    c0vrq.LJI = jCurrentTimeMillis;
                    try {
                        String lowerCase = Uri.parse(c0vrq.LIZIZ.LIZ).getPath().toLowerCase();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, lowerCase);
                        jSONObject.put("logid", c0vrq.LIZJ.LJFF);
                        jSONObject.put("error_code", c0vrq.LIZJ.LIZIZ);
                        jSONObject.put("error_desc", c0vrq.LIZJ.LIZJ);
                        jSONObject.put("trigger_error_handler", c0vrq.LJII);
                        jSONObject.put("trigger_bdturing", false);
                        jSONObject.put("trigger_retry", c0vrq.LJIIIIZZ);
                        jSONObject.put("duration_total", c0vrq.LJI - c0vrq.LIZLLL);
                        jSONObject.put("duration_callin_beforesend", c0vrq.LJ - c0vrq.LIZLLL);
                        jSONObject.put("duration_send_request", c0vrq.LJFF - c0vrq.LJ);
                        jSONObject.put("duration_aftersend_callout", c0vrq.LJI - c0vrq.LJFF);
                        C804750Vao.LIZ("passport_net_request_monitor", jSONObject);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.sd.ac.im.AccountApiMonitor", "sene", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
            onResponse(t2);
        }
    }
}
