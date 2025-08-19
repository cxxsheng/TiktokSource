package com.minigame.merge.miniapp.net.impl;

import X.C1C6P;
import Y.ARunnableS96S0300000_47;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.errorcode.NetErrorUtil;
import com.bytedance.bdp.appbase.service.protocol.request.IWebSocketInterceptor;
import com.bytedance.bdp.appbase.service.protocol.request.NetRequestService;
import com.bytedance.bdp.appbase.service.protocol.request.entity.SocketRequest;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.tt.miniapp.websocket.common.WSRequest;
import com.tt.miniapp.websocket.mgr.SocketManager;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes43.dex */
public class NetRequestServiceImpl extends NetRequestService {
    public final ConcurrentHashMap<Integer, C1C6P> a;
    public final SocketManager b;
    public final AppConfig c;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        Iterator<C1C6P> it = this.a.values().iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
        this.a.clear();
    }

    public NetRequestServiceImpl(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.a = new ConcurrentHashMap<>();
        this.b = (SocketManager) bdpAppContext.getService(SocketManager.class);
        this.c = ((PkgSources) bdpAppContext.getService(PkgSources.class)).getAppConfigCache();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.request.NetRequestService
    public SocketRequest.RequestResult addSocketRequest(SocketRequest.RequestTask requestTask, SocketRequest.Callback callback, IWebSocketInterceptor[] iWebSocketInterceptorArr) {
        int iCreateTask = this.b.createTask(WSRequest.parse(requestTask), callback, this.c, iWebSocketInterceptorArr);
        String socketType = this.b.getSocketType(iCreateTask);
        this.a.put(Integer.valueOf(iCreateTask), new C1C6P(iCreateTask, this.b));
        return new SocketRequest.RequestResult(iCreateTask, socketType);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.request.NetRequestService
    public void closeSocket(int i, SocketRequest.OperateTask.Close close, SocketRequest.OperateTask.Callback callback) {
        int iIntValue;
        C1C6P c1c6pRemove = this.a.remove(Integer.valueOf(i));
        if (c1c6pRemove != null) {
            c1c6pRemove.LIZ();
        }
        Integer num = close.code;
        if (num != null && !NetErrorUtil.validateWebSocketCloseCode(num.intValue())) {
            close.code = 1000;
        }
        SocketManager socketManager = this.b;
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
        if (TextUtils.isEmpty(send.data) && send.byteData == null) {
            callback.onOperateFail(SocketRequest.OperateTask.OperationFailType.ParamInvalid);
            return;
        }
        C1C6P c1c6p = this.a.get(Integer.valueOf(i));
        if (c1c6p != null) {
            if (c1c6p.LIZLLL.get()) {
                callback.onOperateFail(SocketRequest.OperateTask.OperationFailType.Closed);
                return;
            }
            try {
                c1c6p.LIZJ.execute(new ARunnableS96S0300000_47(c1c6p, callback, send, 5));
                return;
            } catch (RejectedExecutionException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.ne.im.NetRequestServiceImpl$SocketSender", "enqueueSendTask", "java/util/concurrent/RejectedExecutionException", ProfileManager.VERSION);
                callback.onOperateFail(SocketRequest.OperateTask.OperationFailType.Closed);
                return;
            }
        }
        callback.onOperateFail(SocketRequest.OperateTask.OperationFailType.Closed);
    }
}
