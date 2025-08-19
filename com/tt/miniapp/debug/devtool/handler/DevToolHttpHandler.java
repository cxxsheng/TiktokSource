package com.tt.miniapp.debug.devtool.handler;

import android.app.Activity;
import android.os.Bundle;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.debug.devtool.BdpDebugHttpReader;
import com.tt.miniapp.debug.devtool.BdpDebugHttpRequest;
import com.tt.miniapp.debug.devtool.BdpDebugHttpResponse;
import com.tt.miniapp.debug.devtool.BdpDebugHttpWriter;
import com.tt.miniapp.debug.devtool.BdpDebugRequestHandler;
import com.tt.miniapp.debug.devtool.BdpDevToolHelper;
import com.tt.miniapp.debug.devtool.TechType;
import com.tt.miniapp.process.manager.base.LaunchBindInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class DevToolHttpHandler extends BdpDebugRequestHandler {
    public static final Companion Companion = new Companion();
    public final Map<String, TechType> techTypes;

    public static final class Companion {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DevToolHttpHandler(Map<String, ? extends TechType> techTypes) {
        Intrinsics.checkNotNullParameter(techTypes, "techTypes");
        this.techTypes = techTypes;
    }

    @Override // com.tt.miniapp.debug.devtool.BdpDebugRequestHandler
    public boolean accept(BdpDebugHttpRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        String path = request.getUri().getPath();
        if (path == null) {
            return false;
        }
        if (!StringsKt__StringsJVMKt.startsWith$default(path, "/json/activate", false, 2, null) && !Intrinsics.areEqual(path, "/json/version") && !Intrinsics.areEqual(path, "/json") && !Intrinsics.areEqual(path, "/json/list")) {
            return false;
        }
        return true;
    }

    @Override // com.tt.miniapp.debug.devtool.BdpDebugRequestHandler
    public boolean handle(BdpDebugHttpRequest request, BdpDebugHttpReader reader, BdpDebugHttpWriter writer) throws JSONException, IOException {
        String schema;
        String name;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(writer, "writer");
        String path = request.getUri().getPath();
        if (path != null && path.length() != 0) {
            if (Intrinsics.areEqual(path, "/json/version")) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("Browser", "Chrome/83.0.4103.106");
                jSONObject.put("WebKit-Version", "537.36 (@188492)");
                jSONObject.put("User-Agent", "MiniAppDebugger");
                jSONObject.put("Protocol-Version", "1.3");
                jSONObject.put("Android-Package", "com.bytedance.aweme.open.commonbasic");
                BdpDevToolHelper.INSTANCE.response(writer, jSONObject);
            } else if (!Intrinsics.areEqual(path, "/json") && !Intrinsics.areEqual(path, "/json/list")) {
                if (StringsKt__StringsJVMKt.startsWith$default(path, "/json/activate", false, 2, null)) {
                    BdpDebugHttpResponse bdpDebugHttpResponse = new BdpDebugHttpResponse(BdpDebugHttpRequest.Companion.getHTTP_OK(), "OK", new HashMap(), "Target activation ignored\n", "text/plain");
                    BdpLogger.i("DevToolHttpHandler", bdpDebugHttpResponse);
                    writer.write(bdpDebugHttpResponse);
                } else {
                    int http_not_implemented = BdpDebugHttpRequest.Companion.getHTTP_NOT_IMPLEMENTED();
                    HashMap map = new HashMap();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("No support for ");
                    sb.append(path);
                    BdpDebugHttpResponse bdpDebugHttpResponse2 = new BdpDebugHttpResponse(http_not_implemented, "Not implement", map, StringBuilderCache.release(sb), "text/plain");
                    BdpLogger.i("DevToolHttpHandler", bdpDebugHttpResponse2);
                    writer.write(bdpDebugHttpResponse2);
                }
            } else {
                JSONArray jSONArray = new JSONArray();
                for (Map.Entry<String, TechType> entry : this.techTypes.entrySet()) {
                    List<LaunchBindInfo> usingLaunchBindInfoList = entry.getValue().getUsingLaunchBindInfoList();
                    String strFirstHeader = request.firstHeader("host");
                    for (LaunchBindInfo launchBindInfo : usingLaunchBindInfoList) {
                        String str = launchBindInfo.uniqueId;
                        if (str != null) {
                            Bundle debugInfo = entry.getValue().getDebugInfo(str);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(strFirstHeader);
                            sb2.append("/devtools/");
                            sb2.append(entry.getKey());
                            sb2.append('/');
                            sb2.append(str);
                            String strRelease = StringBuilderCache.release(sb2);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("type", "app");
                            if (debugInfo != null) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append(debugInfo.getString(MiPushMessage.KEY_TITLE));
                                sb3.append(": ");
                                sb3.append(launchBindInfo.appId);
                                sb3.append('(');
                                sb3.append(launchBindInfo.launchInfo.getProcessMonitor().processIdentity);
                                sb3.append(')');
                                jSONObject2.put(MiPushMessage.KEY_TITLE, StringBuilderCache.release(sb3));
                                jSONObject2.put("faviconUrl", debugInfo.getString("icon"));
                            } else {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append(launchBindInfo.appId);
                                sb4.append('(');
                                sb4.append(launchBindInfo.launchInfo.getProcessMonitor().processIdentity);
                                jSONObject2.put(MiPushMessage.KEY_TITLE, StringBuilderCache.release(sb4));
                            }
                            jSONObject2.put("id", str);
                            jSONObject2.put(MiPushMessage.KEY_DESC, "");
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("ws://");
                            sb5.append(strRelease);
                            jSONObject2.put("webSocketDebuggerUrl", StringBuilderCache.release(sb5));
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("chrome-devtools://devtools/bundled/js_app.html?experiments=true&v8only=true&ws=");
                            sb6.append(strRelease);
                            jSONObject2.put("devtoolsFrontendUrl", StringBuilderCache.release(sb6));
                            jSONObject2.put("unique_id", str);
                            jSONObject2.put("appid", launchBindInfo.appId);
                            SchemaInfo bindSchema = launchBindInfo.launchInfo.getBindSchema();
                            if (bindSchema != null) {
                                schema = bindSchema.toSchema();
                            } else {
                                schema = null;
                            }
                            jSONObject2.put("schema", schema);
                            Class<? extends Activity> cls = launchBindInfo.bindActivityClass;
                            if (cls != null) {
                                name = cls.getName();
                            } else {
                                name = null;
                            }
                            jSONObject2.put("activity", name);
                            jSONArray.put(jSONObject2);
                        }
                    }
                }
                BdpDevToolHelper.INSTANCE.response(writer, jSONArray);
            }
        } else {
            BdpDevToolHelper.INSTANCE.responseError(writer, "path not found");
        }
        return request.isKeepAlive();
    }
}
