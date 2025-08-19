package com.bytedance.xbridge.cn.gen;

import X.C0KF3;
import android.util.Base64;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.websocket.utils.SocketManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge3_Creator_x_sendSocketData {
    public static IDLXBridgeMethod create() {
        return new C0KF3() { // from class: X.0KF0
            /* JADX WARN: Type inference failed for: r3v2, types: [X.0KF2] */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(final IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                byte[] bArrDecode;
                boolean z;
                InterfaceC518480KEx interfaceC518480KEx;
                InterfaceC518480KEx interfaceC518480KEx2;
                final C0KF1 params = (C0KF1) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (bridgeContext.getOwnerActivity() == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Context not provided in host", null, 4, null);
                    return;
                }
                String containerID = bridgeContext.getContainerID();
                if (containerID != null && containerID.length() != 0) {
                    String dataType = params.getDataType();
                    String txt = null;
                    if (Intrinsics.areEqual(dataType, "string")) {
                        Object data = params.getData();
                        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type kotlin.String");
                        bArrDecode = null;
                        txt = (String) data;
                    } else if (Intrinsics.areEqual(dataType, "base64")) {
                        Object data2 = params.getData();
                        Intrinsics.checkNotNull(data2, "null cannot be cast to non-null type kotlin.String");
                        bArrDecode = Base64.decode((String) data2, 0);
                    } else {
                        bArrDecode = null;
                    }
                    String socketTaskID = params.getSocketTaskID();
                    ?? r3 = new Object() { // from class: X.0KF2
                        public final void LIZ(String reason) {
                            Intrinsics.checkNotNullParameter(reason, "reason");
                            HashMap map = new HashMap();
                            C0KF1 c0kf1 = params;
                            map.put("status", "failed");
                            map.put("message", reason);
                            String socketTaskID2 = c0kf1.getSocketTaskID();
                            if (socketTaskID2 != null) {
                                map.put("socketTaskID", socketTaskID2);
                            }
                            bridgeContext.sendEvent("x.socketStatusChanged", map);
                        }
                    };
                    Intrinsics.checkNotNullParameter(containerID, "containerID");
                    Intrinsics.checkNotNullParameter(socketTaskID, "socketTaskID");
                    if (txt != null && txt.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    String strSendMessage = "The socketTaskID doesn't exist";
                    if (!z) {
                        SocketManager.LIZIZ.getValue().getClass();
                        Intrinsics.checkNotNullParameter(txt, "txt");
                        List listLIZ = SocketManager.LIZ(containerID, socketTaskID);
                        if (listLIZ != null && (interfaceC518480KEx2 = (InterfaceC518480KEx) ((ArrayList) listLIZ).get(0)) != null && (strSendMessage = interfaceC518480KEx2.sendMessage(txt)) == null) {
                            return;
                        }
                        r3.LIZ(strSendMessage);
                        return;
                    }
                    if (bArrDecode != null && bArrDecode.length != 0) {
                        SocketManager.LIZIZ.getValue().getClass();
                        List listLIZ2 = SocketManager.LIZ(containerID, socketTaskID);
                        if (listLIZ2 != null && (interfaceC518480KEx = (InterfaceC518480KEx) ((ArrayList) listLIZ2).get(0)) != null && (strSendMessage = interfaceC518480KEx.sendMessage(bArrDecode)) == null) {
                            return;
                        }
                        r3.LIZ(strSendMessage);
                        return;
                    }
                    r3.LIZ("unknown error");
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "ContainerID not provided in host", null, 4, null);
            }
        };
    }
}
