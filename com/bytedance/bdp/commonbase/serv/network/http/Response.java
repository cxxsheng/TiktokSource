package com.bytedance.bdp.commonbase.serv.network.http;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class Response {
    public InputStream body;
    public String cachedString;
    public int code;
    public HashMap<String, String> headers;
    public String msg;
    public Throwable throwable;

    public final InputStream getBody() {
        return this.body;
    }

    public final int getCode() {
        return this.code;
    }

    public final HashMap<String, String> getHeaders() {
        return this.headers;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final Throwable getThrowable() {
        return this.throwable;
    }

    public final boolean getSuccessful() {
        int i = this.code;
        if (200 > i || i >= 300) {
            return false;
        }
        return true;
    }

    public final JSONObject toJSON() {
        try {
            String strString = string();
            if (strString != null) {
                return new JSONObject(strString);
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.commonbase.serv.n.ht.Response", "tjson", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final String string() throws IOException {
        String str = this.cachedString;
        if (str != null) {
            return str;
        }
        InputStream inputStream = this.body;
        if (inputStream != null) {
            int iAvailable = inputStream.available();
            byte[] bArr = new byte[iAvailable + 1];
            inputStream.read(bArr, 0, iAvailable);
            this.cachedString = new String(bArr, Charsets.UTF_8);
        }
        return this.cachedString;
    }

    public final Response body(InputStream inputStream) {
        this.body = inputStream;
        return this;
    }

    public final void setBody(InputStream inputStream) {
        this.body = inputStream;
    }

    public final void setCode(int i) {
        this.code = i;
    }

    public final void setMsg(String str) {
        this.msg = str;
    }

    public final void setThrowable(Throwable th) {
        this.throwable = th;
    }

    public final void setHeaders(HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.headers = map;
    }

    public final Response msg(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.msg = msg;
        return this;
    }

    public final Response throwable(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.throwable = throwable;
        return this;
    }

    public Response(int i) {
        this.code = i;
        this.msg = "";
        this.headers = new HashMap<>();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Response(int i, String bdpMessage, InputStream inputStream, Map<String, String> map, Throwable th) {
        this(i);
        Intrinsics.checkNotNullParameter(bdpMessage, "bdpMessage");
        this.msg = bdpMessage;
        this.throwable = th;
        this.body = inputStream;
        if (map != null) {
            this.headers.clear();
            this.headers.putAll(map);
        }
    }
}
