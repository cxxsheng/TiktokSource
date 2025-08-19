package com.bytedance.vmsdk.inspector_new;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.inspector_new.server.SocketLike;
import com.bytedance.vmsdk.inspector_new.server.http.ExactPathMatcher;
import com.bytedance.vmsdk.inspector_new.server.http.HandlerRegistry;
import com.bytedance.vmsdk.inspector_new.server.http.HttpHandler;
import com.bytedance.vmsdk.inspector_new.server.http.LightHttpBody;
import com.bytedance.vmsdk.inspector_new.server.http.LightHttpRequest;
import com.bytedance.vmsdk.inspector_new.server.http.LightHttpResponse;
import com.bytedance.vmsdk.utils.ThreadUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class ChromeDiscoveryHandler implements HttpHandler {
    public final List<InspectorClientNew> mInspectorClients = new ArrayList();
    public LightHttpBody mVersionResponse;

    public void removeInspectorClient(InspectorClientNew inspectorClientNew) {
        synchronized (this.mInspectorClients) {
            this.mInspectorClients.remove(inspectorClientNew);
        }
    }

    public void addInspectorClient(InspectorClientNew inspectorClientNew) {
        synchronized (this.mInspectorClients) {
            if (!this.mInspectorClients.contains(inspectorClientNew)) {
                this.mInspectorClients.add(inspectorClientNew);
            }
        }
    }

    public void register(HandlerRegistry handlerRegistry) {
        handlerRegistry.register(new ExactPathMatcher("/json"), this);
        handlerRegistry.register(new ExactPathMatcher("/json/version"), this);
        handlerRegistry.register(new ExactPathMatcher("/json/list"), this);
    }

    private void handleVersion(LightHttpResponse lightHttpResponse) throws JSONException {
        if (this.mVersionResponse == null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Browser", "VMSDK-Debugger");
            jSONObject.put("Protocol-Version", "1.3");
            jSONObject.put("Android-Package", ThreadUtils.getProcessName());
            jSONObject.put("V8-Version", "7.2.1");
            this.mVersionResponse = LightHttpBody.create(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "application/json");
        }
        setSuccessfulResponse(lightHttpResponse, this.mVersionResponse);
    }

    private void handlePageList(LightHttpResponse lightHttpResponse) {
        JSONArray jSONArray = new JSONArray();
        synchronized (this.mInspectorClients) {
            for (int i = 0; i < this.mInspectorClients.size(); i++) {
                InspectorClientNew inspectorClientNew = this.mInspectorClients.get(i);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", "page");
                jSONObject.put(MiPushMessage.KEY_TITLE, inspectorClientNew.getDisplayName());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                sb.append(i);
                jSONObject.put("id", StringBuilderCache.release(sb));
                jSONObject.put(MiPushMessage.KEY_DESC, "");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ws://");
                sb2.append(inspectorClientNew.getInspectorPath());
                jSONObject.put("webSocketDebuggerUrl", StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("/devtools/inspector.html?ws=");
                sb3.append(inspectorClientNew.getInspectorPath());
                jSONObject.put("devtoolsFrontendUrl", StringBuilderCache.release(sb3));
                jSONArray.put(jSONObject);
            }
        }
        setSuccessfulResponse(lightHttpResponse, LightHttpBody.create(jSONArray.toString(), "application/json"));
    }

    public static void setSuccessfulResponse(LightHttpResponse lightHttpResponse, LightHttpBody lightHttpBody) {
        lightHttpResponse.code = CameraPositionSearchWaitTime.DEFAULT;
        lightHttpResponse.reasonPhrase = "OK";
        lightHttpResponse.body = lightHttpBody;
    }

    @Override // com.bytedance.vmsdk.inspector_new.server.http.HttpHandler
    public boolean handleRequest(SocketLike socketLike, LightHttpRequest lightHttpRequest, LightHttpResponse lightHttpResponse) {
        String path = lightHttpRequest.uri.getPath();
        try {
            if ("/json/version".equals(path)) {
                handleVersion(lightHttpResponse);
            } else if ("/json".equals(path) || "/json/list".equals(path)) {
                handlePageList(lightHttpResponse);
            } else {
                lightHttpResponse.code = 501;
                lightHttpResponse.reasonPhrase = "Not implemented";
                lightHttpResponse.body = LightHttpBody.create(O.C("No support for ", path, "\n"), "text/plain");
            }
            return true;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.vms.ins15.ChromeDiscoveryHandler", "hre", "org/json/JSONException", ProfileManager.VERSION);
            lightHttpResponse.code = LivePhotoEditExperiments.DEFAULT;
            lightHttpResponse.reasonPhrase = "Internal server error";
            new StringBuilder();
            lightHttpResponse.body = LightHttpBody.create(O.C(e.toString(), "\n"), "text/plain");
            return true;
        }
    }
}
