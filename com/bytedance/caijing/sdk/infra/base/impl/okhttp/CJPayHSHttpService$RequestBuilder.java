package com.bytedance.caijing.sdk.infra.base.impl.okhttp;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class CJPayHSHttpService$RequestBuilder {
    public String LIZ;
    public CJPayHSINetCallback LIZIZ;
    public Map<String, String> LIZJ;
    public JSONObject LIZLLL;
    public Map<String, String> LJ;

    public final CJPayHSHttpRequest LIZ() {
        JSONObject jSONObject = this.LIZLLL;
        if (jSONObject != null) {
            String str = this.LIZ;
            CJPayHSINetCallback cJPayHSINetCallback = this.LIZIZ;
            Map<String, String> map = this.LJ;
            CJPayHSHttpRequest cJPayHSHttpRequest = new CJPayHSHttpRequest();
            cJPayHSHttpRequest.LIZIZ = str;
            cJPayHSHttpRequest.LJFF = jSONObject;
            cJPayHSHttpRequest.LIZJ = cJPayHSINetCallback;
            cJPayHSHttpRequest.LIZLLL = map;
            return cJPayHSHttpRequest;
        }
        String str2 = this.LIZ;
        Map<String, String> map2 = this.LIZJ;
        CJPayHSINetCallback cJPayHSINetCallback2 = this.LIZIZ;
        Map<String, String> map3 = this.LJ;
        CJPayHSHttpRequest cJPayHSHttpRequest2 = new CJPayHSHttpRequest();
        cJPayHSHttpRequest2.LIZIZ = str2;
        cJPayHSHttpRequest2.LIZ = map2;
        cJPayHSHttpRequest2.LIZJ = cJPayHSINetCallback2;
        cJPayHSHttpRequest2.LIZLLL = map3;
        return cJPayHSHttpRequest2;
    }
}
