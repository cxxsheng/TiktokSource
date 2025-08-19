package com.bytedance.pitaya.api.bean;

import com.GlobalProxyLancet;
import com.bytedance.pitaya.jniwrapper.ReflectionCall;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class PTYRequestConfig implements ReflectionCall {
    public final boolean download;
    public final String filterStr;

    public final boolean getDownload() {
        return this.download;
    }

    public PTYRequestConfig() {
        this(false, null);
    }

    public PTYRequestConfig(boolean z, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        this.download = z;
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        this.filterStr = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}
