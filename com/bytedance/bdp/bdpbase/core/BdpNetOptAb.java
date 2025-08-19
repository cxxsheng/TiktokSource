package com.bytedance.bdp.bdpbase.core;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BdpNetOptAb {
    public static final BdpNetOptAb INSTANCE = new BdpNetOptAb();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(223));

    public static JSONObject LIZ() {
        return (JSONObject) LIZ.getValue();
    }

    public final boolean bugfixHeaderErr() {
        return LIZ().optBoolean("fix_header_err");
    }

    public final boolean disableCpForceTTNet() {
        if (LIZ().optInt("cp_req_type") == 1) {
            return true;
        }
        return false;
    }

    public final JSONObject getDelayTaskTimeoutJo() {
        return LIZ().optJSONObject("delay_task_timeout");
    }

    public final int getPreConnImgHostCount() {
        return LIZ().optInt("pre_conn_wv_count");
    }

    public final long getPreDnsDelayMs() {
        long jOptLong = LIZ().optLong("pre_dns");
        Math.max(jOptLong, 0L);
        return jOptLong;
    }

    public final boolean isPathPreHosts() {
        if (LIZ().optInt("path_pre_hosts") == 1) {
            return true;
        }
        return false;
    }

    public final boolean isPreConnImgHostByTTWebView() {
        if (LIZ().optInt("pre_conn_wv") == 1) {
            return true;
        }
        return false;
    }

    public final boolean disablePreDns() {
        if (LIZ().optInt("pre_dns") == -1) {
            return true;
        }
        return false;
    }

    public final boolean isPreConnImgHostByOkhttp() {
        if (LIZ().optInt("pre_conn_wv") == 2) {
            return true;
        }
        return false;
    }
}
