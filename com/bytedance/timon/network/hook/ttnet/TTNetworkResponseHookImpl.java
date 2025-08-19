package com.bytedance.timon.network.hook.ttnet;

import X.AbstractC1242980iLF;
import X.C461670Hwo;
import X.InterfaceC1255900ig5;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.timon.network.hook.api.AbsNetworkHookApi;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes3.dex */
public final class TTNetworkResponseHookImpl extends AbstractC1242980iLF {
    public String host;
    public final InterfaceC1255900ig5 iNetHookPipelineInvoker;
    public HashMap<String, ArrayList<String>> originResponseHeaders;
    public String path;
    public String replacedBody;
    public final Response response;
    public String schema;

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public String name() {
        return "ttnet_response";
    }

    public final InterfaceC1255900ig5 getINetHookPipelineInvoker() {
        return this.iNetHookPipelineInvoker;
    }

    public final Response getResponse() {
        return this.response;
    }

    @Override // X.InterfaceC1242990iLG
    public int getStatusCode() {
        return this.response.getStatus();
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public String getUrl() {
        return this.response.getUrl();
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public boolean isModify() {
        if (this.replacedBody != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public String getHost() {
        String str = this.host;
        if (str == null) {
            parseUrl();
            return this.host;
        }
        return str;
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public String getPath() {
        String str = this.path;
        if (str == null) {
            parseUrl();
            return this.path;
        }
        return str;
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public String getSchema() {
        String str = this.schema;
        if (str == null) {
            parseUrl();
            return this.schema;
        }
        return str;
    }

    @Override // X.InterfaceC1242990iLG
    public String getStatusMessage() {
        String reason = this.response.getReason();
        if (reason == null) {
            return "";
        }
        return reason;
    }

    @Override // X.AbstractC1242980iLF
    public String responseContentType() {
        TypedInput body = this.response.getBody();
        if (body != null) {
            return body.mimeType();
        }
        return null;
    }

    @Override // X.InterfaceC1242990iLG
    public String getTTNetLog() {
        Object extraInfo = this.response.getExtraInfo();
        if (!(extraInfo instanceof BaseHttpRequestInfo)) {
            extraInfo = null;
        }
        BaseHttpRequestInfo baseHttpRequestInfo = (BaseHttpRequestInfo) extraInfo;
        if (baseHttpRequestInfo == null) {
            return null;
        }
        return baseHttpRequestInfo.requestLog;
    }

    private final void parseUrl() {
        Uri uri = Uri.parse(getUrl());
        Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
        this.path = uri.getPath();
        this.schema = uri.getScheme();
        this.host = uri.getHost();
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public String getBody() {
        TypedInput body;
        String string = null;
        try {
            body = this.response.getBody();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.tim.n.hoo.ttn.TTNetworkResponseHookImpl", "gbo", "java/lang/Exception", ProfileManager.VERSION);
            this.iNetHookPipelineInvoker.LIZLLL("TTNetworkResponseHookImpl_getBody", e);
        }
        if (body == null) {
            return null;
        }
        if (C461670Hwo.LIZ(responseContentType())) {
            if (!(body instanceof TypedByteArray)) {
                return null;
            }
            InputStreamReader inputStreamReader = new InputStreamReader(body.in());
            StringBuilder sb = new StringBuilder();
            Iterator<T> it = TextStreamsKt.readLines(inputStreamReader).iterator();
            while (it.hasNext()) {
                sb.append((String) it.next());
            }
            string = sb.toString();
            return string;
        }
        return string;
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public Map<String, List<String>> getHeaders() {
        HashMap<String, ArrayList<String>> map = this.originResponseHeaders;
        if (map == null) {
            map = new HashMap<>();
            List<Header> headers = this.response.getHeaders();
            if (headers != null) {
                for (Header header : headers) {
                    Intrinsics.checkExpressionValueIsNotNull(header, "header");
                    String name = header.getName();
                    Intrinsics.checkExpressionValueIsNotNull(name, "header.name");
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
                    String lowerCase = name.toLowerCase(locale);
                    Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                    ArrayList<String> arrayList = map.get(lowerCase);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    arrayList.add(header.getValue());
                    map.put(lowerCase, arrayList);
                }
            }
            this.originResponseHeaders = map;
        }
        return map;
    }

    public final void modifyResponse() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        String str;
        if (isModify() && (str = this.replacedBody) != null && (this.response.getBody() instanceof TypedByteArray)) {
            Field bytesFiled = this.response.getBody().getClass().getDeclaredField("bytes");
            Intrinsics.checkExpressionValueIsNotNull(bytesFiled, "bytesFiled");
            bytesFiled.setAccessible(true);
            TypedInput body = this.response.getBody();
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
            bytesFiled.set(body, bytes);
        }
    }

    @Override // X.InterfaceC1243000iLH
    public void replaceResponseBody(String str) {
        this.replacedBody = str;
    }

    public TTNetworkResponseHookImpl(Response response, InterfaceC1255900ig5 interfaceC1255900ig5, AbsNetworkHookApi.Stage stage) {
        super(stage);
        this.response = response;
        this.iNetHookPipelineInvoker = interfaceC1255900ig5;
    }
}
