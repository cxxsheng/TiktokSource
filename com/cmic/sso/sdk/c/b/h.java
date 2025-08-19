package com.cmic.sso.sdk.c.b;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class h extends a {
    public String y = "";
    public String z = "";

    @Override // com.cmic.sso.sdk.c.b.g
    public JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(MicroConstants.Key.VERSION, this.a);
            jSONObject.put("sdkver", this.b);
            jSONObject.put("appid", this.c);
            jSONObject.put("imsi", this.d);
            jSONObject.put("operatortype", this.e);
            jSONObject.put("networktype", this.f);
            jSONObject.put("mobilebrand", this.g);
            jSONObject.put("mobilemodel", this.h);
            jSONObject.put("mobilesystem", this.i);
            jSONObject.put("clienttype", this.j);
            jSONObject.put("interfacever", this.k);
            jSONObject.put("expandparams", this.l);
            jSONObject.put("msgid", this.f8152m);
            jSONObject.put("timestamp", this.n);
            jSONObject.put("subimsi", this.o);
            jSONObject.put("sign", this.p);
            jSONObject.put("apppackage", this.q);
            jSONObject.put("appsign", this.r);
            jSONObject.put("ipv4_list", this.s);
            jSONObject.put("ipv6_list", this.f8153t);
            jSONObject.put("sdkType", this.u);
            jSONObject.put("tempPDR", this.v);
            jSONObject.put("scrip", this.y);
            jSONObject.put("userCapaid", this.z);
            jSONObject.put("funcType", this.w);
            jSONObject.put("socketip", this.x);
            return jSONObject;
        } catch (JSONException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a);
        sb.append("&");
        sb.append(this.b);
        sb.append("&");
        sb.append(this.c);
        sb.append("&");
        sb.append(this.d);
        sb.append("&");
        sb.append(this.e);
        sb.append("&");
        sb.append(this.f);
        sb.append("&");
        sb.append(this.g);
        sb.append("&");
        sb.append(this.h);
        sb.append("&");
        sb.append(this.i);
        sb.append("&");
        sb.append(this.j);
        sb.append("&");
        sb.append(this.k);
        sb.append("&");
        sb.append(this.l);
        sb.append("&");
        sb.append(this.f8152m);
        sb.append("&");
        sb.append(this.n);
        sb.append("&");
        sb.append(this.o);
        sb.append("&");
        sb.append(this.p);
        sb.append("&");
        sb.append(this.q);
        sb.append("&");
        sb.append(this.r);
        sb.append("&&");
        sb.append(this.s);
        sb.append("&");
        sb.append(this.f8153t);
        sb.append("&");
        sb.append(this.u);
        sb.append("&");
        sb.append(this.v);
        sb.append("&");
        sb.append(this.y);
        sb.append("&");
        sb.append(this.z);
        sb.append("&");
        sb.append(this.w);
        sb.append("&");
        sb.append(this.x);
        return StringBuilderCache.release(sb);
    }

    @Override // com.cmic.sso.sdk.c.b.a
    public void a(String str) {
        this.v = t(str);
    }

    public void w(String str) {
        this.y = t(str);
    }

    public void x(String str) {
        this.z = t(str);
    }

    @Override // com.cmic.sso.sdk.c.b.g
    public String a_(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.b);
        sb.append(this.c);
        sb.append(this.d);
        sb.append(this.e);
        sb.append(this.f);
        sb.append(this.g);
        sb.append(this.h);
        sb.append(this.i);
        sb.append(this.j);
        sb.append(this.f8152m);
        sb.append(this.n);
        sb.append(str);
        sb.append(this.o);
        sb.append(this.q);
        sb.append(this.r);
        sb.append(this.s);
        sb.append(this.f8153t);
        sb.append(this.u);
        sb.append(this.v);
        sb.append(this.y);
        sb.append(this.z);
        sb.append(this.w);
        sb.append(this.x);
        return StringBuilderCache.release(sb);
    }
}
