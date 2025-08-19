package com.ss.android.ugc.aweme.commerce.sdk.intercepter;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class ECTransferInterceptorEvent {
    public boolean LIZIZ;
    public Long LJIIJ;
    public JSONObject LJIILIIL;
    public String LJIILJJIL;
    public int LIZ = -1;
    public String LIZJ = "UN_DEFINE";
    public Long LIZLLL = -1L;
    public String LJ = "";
    public long LJFF = -1;
    public long LJI = -1;
    public long LJII = -1;
    public long LJIIIIZZ = -1;
    public boolean LJIIIZ = true;
    public long LJIIJJI = -1;
    public long LJIIL = -1;

    public final void LIZ() {
        Object objOpt;
        Object objOpt2;
        long jLongValue;
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("EVENT_ORIGIN_FEATURE", "TEMAI");
        jSONObject.putOpt("times", Integer.valueOf(this.LIZ));
        jSONObject.putOpt("redirect_error", Boolean.valueOf(this.LIZIZ));
        jSONObject.putOpt("redirect_error_msg", this.LIZJ);
        jSONObject.putOpt("net_code", this.LIZLLL);
        jSONObject.putOpt("net_logid", this.LJ);
        jSONObject.putOpt("worker_load_time", Long.valueOf(this.LJIIIIZZ - this.LJII));
        jSONObject.putOpt("gecko_load_time", Long.valueOf(this.LJI - this.LJFF));
        jSONObject.putOpt("gecko_has_local", Integer.valueOf(this.LJIIIZ ? 1 : 0));
        jSONObject.putOpt("js_exec_time", Long.valueOf(this.LJIIL - this.LJIIJJI));
        jSONObject.putOpt("query_params", this.LJIILIIL);
        JSONObject jSONObject2 = this.LJIILIIL;
        String str = "";
        if (jSONObject2 == null || (objOpt = jSONObject2.opt("enter_from")) == null) {
            objOpt = "";
        }
        jSONObject.putOpt("enter_from", objOpt);
        JSONObject jSONObject3 = this.LJIILIIL;
        if (jSONObject3 == null || (objOpt2 = jSONObject3.opt("page_key")) == null) {
            objOpt2 = "";
        }
        jSONObject.putOpt("page_key", objOpt2);
        String str2 = this.LJIILJJIL;
        if (str2 != null) {
            str = str2;
        }
        jSONObject.putOpt("schema", str);
        Long l = this.LJIIJ;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        jSONObject.putOpt("net_time", Long.valueOf(jLongValue));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ec_transfer_redirect_monitor", jSONObject, "com.ss.android.ugc.aweme.commerce.sdk.intercepter.ECTransferInterceptorEvent", "com.ss.android.ugc.aweme.commerce.sdk.intercepter.ECTransferInterceptorEvent", "report", "()V", "0");
    }
}
