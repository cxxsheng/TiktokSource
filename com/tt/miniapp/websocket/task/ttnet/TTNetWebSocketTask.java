package com.tt.miniapp.websocket.task.ttnet;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.network.BdpAppNetService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.errorcode.NetErrorUtil;
import com.bytedance.bdp.appbase.service.protocol.request.entity.SocketRequest;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.bdp.serviceapi.defaults.network.BdpWsClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.websocket.common.WSRequest;
import com.tt.miniapp.websocket.task.base.BaseWebSocketTask;
import com.tt.miniapphost.util.JsonBuilder;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import okio.ByteString;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class TTNetWebSocketTask extends BaseWebSocketTask implements BdpWsClient.OnStateChangeListener {
    public volatile int mCloseCode;
    public volatile String mCloseReason;
    public BdpWsClient mTmaWsClient;

    @Override // com.tt.miniapp.websocket.common.IWebSocketTask
    public String getSocketType() {
        return "ttnet";
    }

    @Override // com.tt.miniapp.websocket.common.IWebSocketTask
    public boolean isWsConnected() {
        if (this.mTmaWsClient.isConnected() && getCurrentStatus() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.tt.miniapp.websocket.task.base.BaseWebSocketTask
    public void startConnectReal() {
        HashMap<String, String> map = new HashMap<>();
        setupHeader(map);
        this.mTmaWsClient.openConnection(new HashMap(), map, Collections.singletonList(this.mWSRequest.url), false, false);
    }

    private JSONObject buildHeaders(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("__MP_RESP_HEADER");
        BdpLogger.i("_Socket_Task.ttnet", "headerString: ", strOptString);
        if (TextUtils.isEmpty(strOptString)) {
            return new JSONObject();
        }
        return new JsonBuilder(strOptString).build();
    }

    private void setupHeader(HashMap<String, String> map) {
        Iterator<String> itKeys;
        JSONObject jSONObject = this.mWSRequest.header;
        if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!TextUtils.isEmpty(next)) {
                    map.put(next, String.valueOf(this.mWSRequest.header.opt(next)));
                }
            }
        }
    }

    public TTNetWebSocketTask(BdpAppContext bdpAppContext, WSRequest wSRequest) {
        super(bdpAppContext, wSRequest);
        this.TAG = "_Socket_Task.ttnet";
        this.mCloseCode = 1000;
        this.mCloseReason = "normal close";
    }

    public static TTNetWebSocketTask tryNewInst(BdpAppContext bdpAppContext, WSRequest wSRequest) {
        TTNetWebSocketTask tTNetWebSocketTask = new TTNetWebSocketTask(bdpAppContext, wSRequest);
        BdpWsClient bdpWsClientCreateWsClient = ((BdpAppNetService) BdpManager.getInst().getService(BdpAppNetService.class)).createWsClient(tTNetWebSocketTask);
        if (bdpWsClientCreateWsClient == null) {
            return null;
        }
        tTNetWebSocketTask.mTmaWsClient = bdpWsClientCreateWsClient;
        return tTNetWebSocketTask;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpWsClient.OnStateChangeListener
    public void onMessage(byte[] bArr, int i) {
        String str;
        if (1 == i) {
            if (bArr == null) {
                str = CharacterUtils.empty();
            } else {
                str = new String(bArr, StandardCharsets.UTF_8);
            }
            onReceivedMessage(str);
            return;
        }
        if (bArr == null) {
            bArr = new byte[0];
        }
        onReceivedMessage(bArr);
    }

    @Override // com.tt.miniapp.websocket.task.base.BaseWebSocketTask, com.tt.miniapp.websocket.common.IWebSocketTask
    public void sendMessage(ByteString byteString, SocketRequest.OperateTask.Callback callback) {
        super.sendMessage(byteString, callback);
        if (this.mTmaWsClient.sendMessage(byteString.toByteArray(), 2)) {
            callback.onOperateSuccess();
        } else {
            callback.onOperateFail(SocketRequest.OperateTask.OperationFailType.InternalError, "operation fail");
        }
    }

    @Override // com.tt.miniapp.websocket.task.base.BaseWebSocketTask, com.tt.miniapp.websocket.common.IWebSocketTask
    public void sendMessage(String str, SocketRequest.OperateTask.Callback callback) {
        super.sendMessage(str, callback);
        if (this.mTmaWsClient.sendMessage(str.getBytes(StandardCharsets.UTF_8), 1)) {
            callback.onOperateSuccess();
        } else {
            callback.onOperateFail(SocketRequest.OperateTask.OperationFailType.InternalError, "operation fail");
        }
    }

    @Override // com.tt.miniapp.websocket.task.base.BaseWebSocketTask
    public void stopConnectReal(int i, String str, SocketRequest.OperateTask.Callback callback) {
        this.mCloseCode = i;
        this.mCloseReason = str;
        try {
            this.mTmaWsClient.stopConnection();
            if (callback != null) {
                callback.onOperateSuccess();
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpWsClient.OnStateChangeListener
    public void onConnStateChange(int i, String str, String str2) throws JSONException {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("_Socket_Task.ttnet", Integer.valueOf(i), str, str2);
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            onDisconnecting(this.mCloseCode, this.mCloseReason);
                            return;
                        }
                        return;
                    } else {
                        JSONObject jSONObjectBuild = new JsonBuilder(str2).build();
                        onConnected(buildHeaders(jSONObjectBuild), jSONObjectBuild.optString("__MP_TRANSPORT_PROTOCOL", "unknown"));
                        return;
                    }
                }
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    this.mCloseCode = jSONObject.optInt("code", -1);
                    if (this.mCloseCode == 1006) {
                        this.mCloseReason = jSONObject.optString("message");
                        onDisconnected(-1, this.mCloseReason);
                        return;
                    } else if (!NetErrorUtil.validateWebSocketCloseCode(this.mCloseCode)) {
                        this.mCloseReason = "Received a broken close frame containing a reserved status code.";
                        onDisconnected(-1, this.mCloseReason);
                        return;
                    } else {
                        this.mCloseReason = jSONObject.optString("message");
                        onDisconnected(this.mCloseCode, this.mCloseReason);
                        return;
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.web3.ta.ttn.ttn4", "onConnStateChange", "org/json/JSONException", ProfileManager.VERSION);
                    BdpLogger.e("_Socket_Task.ttnet", "Received a non json string.");
                    onDisconnected(this.mCloseCode, this.mCloseReason);
                    return;
                }
            }
            try {
                onFailed(new Exception(new JSONObject(str2).optString("message")));
                return;
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.web3.ta.ttn.ttn4", "onConnStateChange", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e("_Socket_Task.ttnet", "Received a non json string.");
                onFailed(new Exception("Unknown error."));
                return;
            }
        }
        onConnecting();
    }
}
