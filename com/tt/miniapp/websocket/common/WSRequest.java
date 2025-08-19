package com.tt.miniapp.websocket.common;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.request.entity.SocketRequest;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class WSRequest {
    public JSONObject extra = new JSONObject();
    public JSONObject header;
    public String socketType;
    public String url;

    public static WSRequest parse(SocketRequest.RequestTask requestTask) {
        String str;
        if (requestTask == null) {
            DebugUtil.logOrThrow("tma_WSRequest", "SocketRequest.RequestTask is null");
            return new WSRequest();
        }
        WSRequest wSRequest = new WSRequest();
        wSRequest.url = requestTask.url;
        wSRequest.header = requestTask.header;
        if (TextUtils.isEmpty(requestTask.socketType)) {
            str = "tradition";
        } else {
            str = requestTask.socketType;
        }
        wSRequest.socketType = str;
        JsonUtils.safePutObj(wSRequest.extra, "protocols", requestTask.protocols);
        JsonUtils.safePutObj(wSRequest.extra, "timestamp", Long.valueOf(System.currentTimeMillis()));
        return wSRequest;
    }
}
