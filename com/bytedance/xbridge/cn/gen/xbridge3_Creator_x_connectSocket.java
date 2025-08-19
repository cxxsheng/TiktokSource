package com.bytedance.xbridge.cn.gen;

import X.AbstractC1506760pCh;
import android.app.Activity;
import android.util.Base64;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.websocket.IMessageReceiveListener;
import com.bytedance.frameworks.baselib.network.http.cronet.websocket.IWsClient;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.IDLJSONUtils;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.service.JSEventDelegate;
import com.bytedance.sdk.xbridge.cn.websocket.utils.SocketManager;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class xbridge3_Creator_x_connectSocket {
    public static IDLXBridgeMethod create() {
        return new AbstractC1506760pCh() { // from class: X.0pCl
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v11, types: [X.1C6h] */
            /* JADX WARN: Type inference failed for: r0v16, types: [X.0pD2] */
            /* JADX WARN: Type inference failed for: r7v0, types: [X.0pD0] */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                JSONObject jSONObject;
                JSONArray jSONArray;
                InterfaceC1506790pCk params = (InterfaceC1506790pCk) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Context not provided in host", null, 4, null);
                    return;
                }
                final String containerID = bridgeContext.getContainerID();
                if (containerID != null && containerID.length() != 0) {
                    final JSEventDelegate jsEventDelegate = bridgeContext.getJsEventDelegate();
                    String url = params.getUrl();
                    Map<String, Object> header = params.getHeader();
                    if (header != null) {
                        jSONObject = IDLJSONUtils.toJSONObject(header);
                    } else {
                        jSONObject = null;
                    }
                    List<String> protocols = params.getProtocols();
                    if (protocols != null) {
                        jSONArray = IDLJSONUtils.toJSONArray(protocols);
                    } else {
                        jSONArray = null;
                    }
                    C970770bGC c970770bGC = new C970770bGC(jSONObject, url, jSONArray);
                    final ?? r7 = new InterfaceC1506990pD4() { // from class: X.0pD0
                        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                        @Override // X.InterfaceC1506990pD4
                        public final void LIZ(C1506960pD1 requestState) {
                            Intrinsics.checkNotNullParameter(requestState, "requestState");
                            String str = requestState.LIZ;
                            switch (str.hashCode()) {
                                case -1987107780:
                                    if (str.equals("onMessaged")) {
                                        HashMap map = new HashMap();
                                        map.put("socketTaskID", requestState.LIZIZ);
                                        String str2 = requestState.LIZLLL;
                                        if (str2 != null) {
                                            map.put("data", str2);
                                        }
                                        String str3 = requestState.LJ;
                                        if (str3 != null) {
                                            map.put("dataType", str3);
                                        }
                                        jsEventDelegate.sendJSEvent("x.socketDataReceived", map);
                                        break;
                                    }
                                    break;
                                case -1357520532:
                                    if (str.equals("closed")) {
                                        HashMap map2 = new HashMap();
                                        map2.put("status", "closed");
                                        map2.put("socketTaskID", requestState.LIZIZ);
                                        jsEventDelegate.sendJSEvent("x.socketStatusChanged", map2);
                                        break;
                                    }
                                    break;
                                case -1281977283:
                                    if (str.equals("failed")) {
                                        HashMap map3 = new HashMap();
                                        map3.put("status", "failed");
                                        map3.put("message", requestState.LIZJ);
                                        map3.put("socketTaskID", requestState.LIZIZ);
                                        jsEventDelegate.sendJSEvent("x.socketStatusChanged", map3);
                                        break;
                                    }
                                    break;
                                case -579210487:
                                    if (str.equals("connected")) {
                                        HashMap map4 = new HashMap();
                                        map4.put("status", "connected");
                                        map4.put("socketTaskID", requestState.LIZIZ);
                                        jsEventDelegate.sendJSEvent("x.socketStatusChanged", map4);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    Intrinsics.checkNotNullParameter(containerID, "containerID");
                    final SocketManager value = SocketManager.LIZIZ.getValue();
                    value.getClass();
                    final C1507580pE1 c1507580pE1 = new C1507580pE1(ownerActivity, c970770bGC);
                    try {
                        IWsClient iWsClientLIZ = C1512830pMU.LIZ(new IMessageReceiveListener() { // from class: X.1C6h
                            public String LIZ;
                            public String LIZIZ;

                            @Override // com.bytedance.frameworks.baselib.network.http.cronet.websocket.IMessageReceiveListener
                            public final void onFeedBackLog(String str) throws JSONException {
                                JSONObject jSONObject2;
                                String str2;
                                JSONObject jSONObject3;
                                if (c1507580pE1 == null) {
                                    return;
                                }
                                try {
                                    jSONObject2 = new JSONObject(str);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.web3.ut.ttn3", "saftjobj", "java/lang/Exception", ProfileManager.VERSION);
                                    jSONObject2 = new JSONObject();
                                }
                                int iOptInt = jSONObject2.optInt("ws_state", -1);
                                if (iOptInt == -1) {
                                    return;
                                }
                                if (iOptInt == 0) {
                                    if (jSONObject2.optBoolean("using_quic")) {
                                        str2 = "quic";
                                    } else {
                                        str2 = "tcp";
                                    }
                                    try {
                                        jSONObject3 = new JSONObject(this.LIZIZ);
                                    } catch (Exception e2) {
                                        CatcherTrace.reportThrowable(e2, "c.b.sd.xb.cn.web3.ut.ttn3", "saftjobj", "java/lang/Exception", ProfileManager.VERSION);
                                        jSONObject3 = new JSONObject();
                                    }
                                    try {
                                        jSONObject3.put("__MP_RESP_HEADER", jSONObject2.optString("response_header"));
                                    } catch (Exception e3) {
                                        CatcherTrace.reportThrowable(e3, "c.b.sd.xb.cn.web3.ut.ttn3", "safpustr2", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    try {
                                        jSONObject3.put("__MP_TRANSPORT_PROTOCOL", str2);
                                    } catch (Exception e4) {
                                        CatcherTrace.reportThrowable(e4, "c.b.sd.xb.cn.web3.ut.ttn3", "safpustr2", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    try {
                                        jSONObject3.put("__MP_LOG", jSONObject2);
                                    } catch (JSONException e5) {
                                        CatcherTrace.reportThrowable(e5, "c.b.sd.xb.cn.web3.ut.ttn3", "safpuobj", "org/json/JSONException", ProfileManager.VERSION);
                                    }
                                    c1507580pE1.onConnStateChange(4, this.LIZ, String.valueOf(jSONObject3));
                                    return;
                                }
                                if (iOptInt == 1 || iOptInt == 3) {
                                    c1507580pE1.onConnStateChange(3, this.LIZ, jSONObject2.optString("ws_error"));
                                }
                            }

                            @Override // com.bytedance.frameworks.baselib.network.http.cronet.websocket.IMessageReceiveListener
                            public final void onMessage(byte[] bArr, int i) {
                                InterfaceC2229151C6k interfaceC2229151C6k = c1507580pE1;
                                if (interfaceC2229151C6k == null) {
                                    return;
                                }
                                int i2 = 1;
                                if (i != 1) {
                                    i2 = 2;
                                    if (i != 2) {
                                        i2 = 0;
                                    }
                                }
                                interfaceC2229151C6k.onMessage(bArr, i2);
                            }

                            @Override // com.bytedance.frameworks.baselib.network.http.cronet.websocket.IMessageReceiveListener
                            public final void onConnection(int i, String str, JSONObject jSONObject2) {
                                String strValueOf;
                                if (c1507580pE1 == null) {
                                    return;
                                }
                                if (jSONObject2 != null) {
                                    strValueOf = String.valueOf(jSONObject2);
                                } else {
                                    strValueOf = "{}";
                                }
                                if (i != 4 && i != 3 && i != 2) {
                                    c1507580pE1.onConnStateChange(i, str, strValueOf);
                                } else {
                                    this.LIZ = str;
                                    this.LIZIZ = strValueOf;
                                }
                            }
                        });
                        if (iWsClientLIZ != null) {
                            c1507580pE1.LJFF = new C1506810pCm(iWsClientLIZ);
                            if (Unit.INSTANCE != null) {
                                final String string = UUID.randomUUID().toString();
                                Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
                                c1507580pE1.LIZJ(new InterfaceC1507600pE3(value, containerID, string, r7) { // from class: X.0pD2
                                    public final String LIZ;
                                    public final String LIZIZ;
                                    public final InterfaceC1506990pD4 LIZJ;
                                    public final /* synthetic */ SocketManager LIZLLL;

                                    @Override // X.InterfaceC1507600pE3
                                    public final void onConnected() {
                                        this.LIZJ.LIZ(new C1506980pD3("connected", this.LIZIZ).LIZ());
                                    }

                                    @Override // X.InterfaceC1507600pE3
                                    public final void onMessage(String text) {
                                        Intrinsics.checkNotNullParameter(text, "text");
                                        C1506980pD3 c1506980pD3 = new C1506980pD3("onMessaged", this.LIZIZ);
                                        InterfaceC1506990pD4 interfaceC1506990pD4 = this.LIZJ;
                                        c1506980pD3.LIZLLL = text;
                                        c1506980pD3.LJ = "string";
                                        interfaceC1506990pD4.LIZ(c1506980pD3.LIZ());
                                    }

                                    @Override // X.InterfaceC1507600pE3
                                    public final void onClosed(boolean z) {
                                        C1506980pD3 c1506980pD3 = new C1506980pD3("closed", this.LIZIZ);
                                        if (z) {
                                            this.LIZJ.LIZ(c1506980pD3.LIZ());
                                        }
                                        SocketManager socketManager = this.LIZLLL;
                                        String str = this.LIZ;
                                        String str2 = this.LIZIZ;
                                        socketManager.getClass();
                                        SocketManager.LIZIZ(str, str2);
                                    }

                                    @Override // X.InterfaceC1507600pE3
                                    public final void onFailed(String reason) {
                                        Intrinsics.checkNotNullParameter(reason, "reason");
                                        C1506980pD3 c1506980pD3 = new C1506980pD3("failed", this.LIZIZ);
                                        InterfaceC1506990pD4 interfaceC1506990pD4 = this.LIZJ;
                                        c1506980pD3.LIZJ = reason;
                                        interfaceC1506990pD4.LIZ(c1506980pD3.LIZ());
                                        SocketManager socketManager = this.LIZLLL;
                                        String str = this.LIZ;
                                        String str2 = this.LIZIZ;
                                        socketManager.getClass();
                                        SocketManager.LIZIZ(str, str2);
                                    }

                                    @Override // X.InterfaceC1507600pE3
                                    public final void onMessage(byte[] bytes) {
                                        Intrinsics.checkNotNullParameter(bytes, "bytes");
                                        C1506980pD3 c1506980pD3 = new C1506980pD3("onMessaged", this.LIZIZ);
                                        String strEncodeToString = Base64.encodeToString(bytes, 0);
                                        InterfaceC1506990pD4 interfaceC1506990pD4 = this.LIZJ;
                                        c1506980pD3.LIZLLL = strEncodeToString;
                                        c1506980pD3.LJ = "base64";
                                        interfaceC1506990pD4.LIZ(c1506980pD3.LIZ());
                                    }

                                    {
                                        Intrinsics.checkNotNullParameter(containerID, "containerID");
                                        Intrinsics.checkNotNullParameter(string, "socketTaskID");
                                        Intrinsics.checkNotNullParameter(r7, "callback");
                                        this.LIZ = containerID;
                                        this.LIZIZ = string;
                                        this.LIZJ = r7;
                                    }
                                });
                                HashMap<String, HashMap<String, ? super InterfaceC518480KEx>> map = SocketManager.LIZ;
                                synchronized (map) {
                                    if (map.containsKey(containerID)) {
                                        HashMap<String, ? super InterfaceC518480KEx> map2 = map.get(containerID);
                                        if (map2 != null) {
                                            map2.put(string, c1507580pE1);
                                        }
                                    } else {
                                        HashMap<String, ? super InterfaceC518480KEx> map3 = new HashMap<>();
                                        map3.put(string, c1507580pE1);
                                        map.put(containerID, map3);
                                    }
                                }
                                c1507580pE1.LIZLLL();
                                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1506770pCi.class));
                                ((InterfaceC1506770pCi) xBaseModelCreateXModel).setSocketTaskID(string);
                                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                                if (Unit.INSTANCE != null) {
                                    return;
                                }
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.web3.ut.ttn3", "cwscli", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "can not get the socketTaskID", null, 4, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "ContainerID not provided in host", null, 4, null);
            }
        };
    }
}
