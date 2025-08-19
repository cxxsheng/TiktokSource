package com.tt.miniapp.websocket.common;

import com.bytedance.bdp.appbase.service.protocol.request.IWebSocketInterceptor;
import com.bytedance.bdp.appbase.service.protocol.request.entity.SocketRequest;
import okio.ByteString;

/* loaded from: classes43.dex */
public interface IWebSocketTask {
    void addInterceptors(IWebSocketInterceptor... iWebSocketInterceptorArr);

    WSRequest getRequest();

    String getSocketType();

    String getTransportProtocol();

    boolean isWsConnected();

    void sendMessage(String str, SocketRequest.OperateTask.Callback callback);

    void sendMessage(ByteString byteString, SocketRequest.OperateTask.Callback callback);

    void setStatusListener(WsStatusListener wsStatusListener);

    void startConnect();

    void stopConnect(int i, String str, SocketRequest.OperateTask.Callback callback);
}
