package com.bytedance.vmsdk.net;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class Request {
    public InputStream body;
    public Map<String, String> headers;
    public String method;
    public String url;

    public InputStream getBody() {
        return this.body;
    }

    public Map<String, String> getHeaders() {
        return this.headers;
    }

    public String getMethod() {
        return this.method;
    }

    public String getUrl() {
        return this.url;
    }

    public String getBodyString() throws IOException {
        int i;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        do {
            try {
                i = this.body.read(bArr, 0, 4096);
                if (i > 0) {
                    byteArrayOutputStream.write(bArr, 0, i);
                }
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.vms.ne.Request", "getBodyString", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        } while (i > 0);
        return byteArrayOutputStream.toString();
    }

    public Request(String str, JSONObject jSONObject, byte[] bArr) {
        String string;
        ByteArrayInputStream byteArrayInputStream;
        try {
            this.url = str;
            if (jSONObject.has("method")) {
                string = JSONObjectProtectorUtils.getString(jSONObject, "method");
            } else {
                string = "GET";
            }
            this.method = string;
            if (bArr != null && bArr.length != 0) {
                this.body = new ByteArrayInputStream(bArr);
            } else {
                if (jSONObject.has("body")) {
                    byteArrayInputStream = new ByteArrayInputStream(JSONObjectProtectorUtils.getString(jSONObject, "body").getBytes());
                } else {
                    byteArrayInputStream = null;
                }
                this.body = byteArrayInputStream;
            }
            JSONObject jSONObject2 = (JSONObject) jSONObject.opt("headers");
            this.headers = new HashMap();
            if (jSONObject2 != null) {
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    this.headers.put(next, JSONObjectProtectorUtils.getString(jSONObject2, next));
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.vms.ne.Request", "<i", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
