package com.tt.miniapp.debug.devtool.handler;

import android.app.Activity;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.tt.miniapp.debug.devtool.BdpDebugHttpReader;
import com.tt.miniapp.debug.devtool.BdpDebugHttpRequest;
import com.tt.miniapp.debug.devtool.BdpDebugHttpWriter;
import com.tt.miniapp.debug.devtool.BdpDebugRequestHandler;
import com.tt.miniapp.debug.devtool.BdpDevToolHelper;
import com.tt.miniapp.debug.devtool.TechType;
import com.tt.miniapp.process.manager.base.LaunchBindInfo;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class UiAutoTestHttpHandler extends BdpDebugRequestHandler {
    public final String APP_MESSAGE;
    public final String APP_PAGE_PATH;
    public final String TAG;
    public final Map<String, TechType> techTypes;

    /* JADX WARN: Multi-variable type inference failed */
    public UiAutoTestHttpHandler(Map<String, ? extends TechType> techTypes) {
        Intrinsics.checkNotNullParameter(techTypes, "techTypes");
        this.techTypes = techTypes;
        this.TAG = "UiAutoTestHttpHandler";
        this.APP_PAGE_PATH = "/auto/apps";
        this.APP_MESSAGE = "/auto/message";
    }

    @Override // com.tt.miniapp.debug.devtool.BdpDebugRequestHandler
    public boolean accept(BdpDebugHttpRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        String path = request.getUri().getPath();
        if (path == null) {
            return false;
        }
        if (!StringsKt__StringsJVMKt.startsWith$default(path, this.APP_PAGE_PATH, false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(path, this.APP_MESSAGE, false, 2, null)) {
            return false;
        }
        return true;
    }

    private final void handleApps(BdpDebugHttpWriter bdpDebugHttpWriter) throws JSONException {
        List<LaunchBindInfo> usingLaunchBindInfoList;
        String name;
        TechType techType = this.techTypes.get("miniapp");
        JSONArray jSONArray = new JSONArray();
        if (techType != null && (usingLaunchBindInfoList = techType.getUsingLaunchBindInfoList()) != null) {
            for (LaunchBindInfo launchBindInfo : usingLaunchBindInfoList) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", launchBindInfo.uniqueId);
                jSONObject.put("unique_id", launchBindInfo.uniqueId);
                jSONObject.put("appid", launchBindInfo.appId);
                jSONObject.put("schema", launchBindInfo.launchInfo.getBindSchema());
                Class<? extends Activity> cls = launchBindInfo.bindActivityClass;
                if (cls != null) {
                    name = cls.getName();
                } else {
                    name = null;
                }
                jSONObject.put("activity", name);
                jSONArray.put(jSONObject);
            }
        }
        BdpDevToolHelper.INSTANCE.response(bdpDebugHttpWriter, jSONArray);
    }

    private final void handleMessage(BdpDebugHttpWriter bdpDebugHttpWriter, JSONObject jSONObject) {
        String strOptString = jSONObject.optString("target");
        String strOptString2 = jSONObject.optString("unique_id");
        String strOptString3 = jSONObject.optString("data");
        if (strOptString != null && strOptString.length() != 0 && strOptString3 != null && strOptString3.length() != 0 && strOptString2 != null && strOptString2.length() != 0) {
            TechType techType = this.techTypes.get("miniapp");
            if (techType == null) {
                return;
            }
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d(this.TAG, "handleMessage", jSONObject);
            }
            if (Intrinsics.areEqual(strOptString, "webview")) {
                techType.sendToV8DebuggerMessage(strOptString2, strOptString3);
                BdpDevToolHelper.INSTANCE.responseSuccess(bdpDebugHttpWriter);
                return;
            } else if (Intrinsics.areEqual(strOptString, "v8")) {
                techType.sendToWebviewDebuggerMessage(strOptString2, strOptString3);
                BdpDevToolHelper.INSTANCE.responseSuccess(bdpDebugHttpWriter);
                return;
            } else {
                BdpDevToolHelper.INSTANCE.responseError(bdpDebugHttpWriter, "target not found");
                return;
            }
        }
        BdpDevToolHelper.INSTANCE.responseError(bdpDebugHttpWriter, "target || data || unique_id is null");
    }

    @Override // com.tt.miniapp.debug.devtool.BdpDebugRequestHandler
    public boolean handle(BdpDebugHttpRequest request, BdpDebugHttpReader reader, BdpDebugHttpWriter writer) throws JSONException, IOException {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(writer, "writer");
        String path = request.getUri().getPath();
        if (path != null && path.length() != 0) {
            if (StringsKt__StringsJVMKt.startsWith$default(path, this.APP_PAGE_PATH, false, 2, null)) {
                handleApps(writer);
            } else if (StringsKt__StringsJVMKt.startsWith$default(path, this.APP_MESSAGE, false, 2, null)) {
                JSONObject jsonBody = reader.readJsonBody(request.getContentLength());
                if (jsonBody == null) {
                    BdpDevToolHelper.INSTANCE.responseError(writer, "request body is not a json");
                } else {
                    handleMessage(writer, jsonBody);
                }
            }
        } else {
            BdpDevToolHelper.INSTANCE.responseError(writer, "path not found");
        }
        return request.isKeepAlive();
    }
}
