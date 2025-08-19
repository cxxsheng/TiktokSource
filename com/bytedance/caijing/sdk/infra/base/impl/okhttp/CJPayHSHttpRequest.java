package com.bytedance.caijing.sdk.infra.base.impl.okhttp;

import com.GlobalProxyLancet;
import com.bytedance.caijing.sdk.infra.base.impl.okhttp.CJPayHSHttpProvider;
import java.util.Map;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class CJPayHSHttpRequest implements CJPayHSINetRequest {
    public Map<String, String> LIZ;
    public String LIZIZ;
    public CJPayHSINetCallback LIZJ;
    public Map<String, String> LIZLLL;
    public Map<String, String> LJ;
    public JSONObject LJFF;

    public final Request LIZIZ() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        MediaType mediaType = MediaType.parse("application/json; charset=utf-8");
        JSONObject jSONObject = this.LJFF;
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        RequestBody requestBodyCreate = RequestBody.create(mediaType, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        Request.Builder builder = new Request.Builder();
        builder.url(this.LIZIZ);
        builder.post(requestBodyCreate);
        builder.tag(this);
        Map<String, String> map = this.LIZLLL;
        if (map != null && map.size() > 0) {
            for (Map.Entry<String, String> entry : this.LIZLLL.entrySet()) {
                builder.addHeader(entry.getKey(), entry.getValue());
            }
        }
        return builder.build();
    }

    public final Request LIZJ() {
        FormBody.Builder builder = new FormBody.Builder();
        Map<String, String> map = this.LIZ;
        if (map != null) {
            for (String str : map.keySet()) {
                builder.add(str, this.LIZ.get(str));
            }
        }
        FormBody formBodyBuild = builder.build();
        Request.Builder builder2 = new Request.Builder();
        builder2.url(this.LIZIZ);
        builder2.post(formBodyBuild);
        builder2.tag(this);
        Map<String, String> map2 = this.LIZLLL;
        if (map2 != null && map2.size() > 0) {
            for (Map.Entry<String, String> entry : this.LIZLLL.entrySet()) {
                builder2.addHeader(entry.getKey(), entry.getValue());
            }
        }
        return builder2.build();
    }

    public final Request LIZLLL() {
        HttpUrl.Builder builderNewBuilder = HttpUrl.parse(this.LIZIZ).newBuilder();
        Map<String, String> map = this.LJ;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                builderNewBuilder.addQueryParameter(entry.getKey(), entry.getValue());
            }
        }
        Request.Builder builder = new Request.Builder();
        builder.url(builderNewBuilder.build());
        Map<String, String> map2 = this.LIZLLL;
        if (map2 != null && map2.size() > 0) {
            for (Map.Entry<String, String> entry2 : this.LIZLLL.entrySet()) {
                builder.addHeader(entry2.getKey(), entry2.getValue());
            }
        }
        return builder.build();
    }

    public final void LIZ(boolean z) {
        Request requestLIZJ;
        CJPayHSHttpProvider cJPayHSHttpProvider = CJPayHSHttpProvider.SingleTonHolder.LIZ;
        cJPayHSHttpProvider.getClass();
        Callback callback = this.LIZJ;
        if (callback == null) {
            callback = cJPayHSHttpProvider.LIZIZ;
        }
        if (z) {
            requestLIZJ = LIZIZ();
        } else {
            requestLIZJ = LIZJ();
        }
        cJPayHSHttpProvider.LIZ.newCall(requestLIZJ).enqueue(callback);
    }
}
