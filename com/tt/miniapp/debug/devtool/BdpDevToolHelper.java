package com.tt.miniapp.debug.devtool;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class BdpDevToolHelper {
    public static final BdpDevToolHelper INSTANCE = new BdpDevToolHelper();
    public static final String TAG = "BdpDevToolHelper";

    public final void responseSuccess(BdpDebugHttpWriter writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        response(writer, "{\"result\":\"success\"}");
    }

    public final void responseError(BdpDebugHttpWriter writer, String error) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(error, "error");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", "fail");
        jSONObject.put("error", error);
        response(writer, jSONObject);
    }

    public final void response(BdpDebugHttpWriter writer, Object data) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(data, "data");
        String string = data.toString();
        BdpLogger.i(TAG, "response", string);
        writer.write(new BdpDebugHttpResponse(BdpDebugHttpRequest.Companion.getHTTP_OK(), "OK", MapsKt__MapsKt.emptyMap(), string, "application/json; charset=utf-8"));
    }
}
