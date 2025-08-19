package com.bytedance.bdp.app.miniapp.business.net.impl;

import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.errorcode.NetErrorUtil;
import com.bytedance.bdp.appbase.service.protocol.request.IWebSocketInterceptor;
import com.bytedance.bdp.appbase.service.protocol.request.NetRequestService;
import com.bytedance.bdp.appbase.service.protocol.request.entity.SocketRequest;
import com.tt.miniapp.websocket.common.WSRequest;
import com.tt.miniapp.websocket.mgr.SocketManager;
import java.nio.ByteBuffer;
import okio.ByteString;

/* loaded from: classes43.dex */
public class NetRequestServiceImpl extends NetRequestService {
    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public NetRequestServiceImpl(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.request.NetRequestService
    public SocketRequest.RequestResult addSocketRequest(SocketRequest.RequestTask requestTask, SocketRequest.Callback callback, IWebSocketInterceptor[] iWebSocketInterceptorArr) {
        int iCreateTask = ((SocketManager) getAppContext().getService(SocketManager.class)).createTask(WSRequest.parse(requestTask), callback, ((AbsPkgSource) getAppContext().getService(AbsPkgSource.class)).getAppConfigCache(), iWebSocketInterceptorArr);
        return new SocketRequest.RequestResult(iCreateTask, ((SocketManager) getAppContext().getService(SocketManager.class)).getSocketType(iCreateTask));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.request.NetRequestService
    public void closeSocket(int i, SocketRequest.OperateTask.Close close, SocketRequest.OperateTask.Callback callback) {
        int iIntValue;
        Integer num = close.code;
        if (num != null && !NetErrorUtil.validateWebSocketCloseCode(num.intValue())) {
            close.code = 1000;
        }
        SocketManager socketManager = (SocketManager) getAppContext().getService(SocketManager.class);
        Integer num2 = close.code;
        if (num2 == null) {
            iIntValue = 0;
        } else {
            iIntValue = num2.intValue();
        }
        socketManager.closeSocket(i, iIntValue, close.reason, callback);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.request.NetRequestService
    public void sendSocketData(int i, SocketRequest.OperateTask.Send send, SocketRequest.OperateTask.Callback callback) {
        String str = send.data;
        byte[] bArr = send.byteData;
        if (!TextUtils.isEmpty(str)) {
            ((SocketManager) getAppContext().getService(SocketManager.class)).sendText(i, str, callback);
        } else if (bArr != null) {
            ((SocketManager) getAppContext().getService(SocketManager.class)).sendArrayBuffer(i, ByteString.of(ByteBuffer.wrap(bArr)), callback);
        } else {
            callback.onOperateFail(SocketRequest.OperateTask.OperationFailType.ParamInvalid);
        }
    }
}
