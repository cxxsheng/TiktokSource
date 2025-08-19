package com.tt.miniapp.websocket.task;

import android.content.Context;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;

/* loaded from: classes43.dex */
public class SocketTaskFactory {
    public static Boolean sTTNetEnable;

    public static void initSettings(Context context) {
        boolean z;
        if (SettingsDAO.getInt(context, 0, Settings.BDP_SOCKET_CTRL, Settings.BdpSocketControl.ENABLE_TTNET) != 0) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        sTTNetEnable = boolValueOf;
        BdpLogger.i("_Socket_Factory", "sTTNetEnable: ", boolValueOf);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.tt.miniapp.websocket.common.IWebSocketTask createWsTask(com.bytedance.bdp.appbase.context.BdpAppContext r7, com.tt.miniapp.websocket.common.WSRequest r8, com.bytedance.bdp.app.miniapp.pkg.config.AppConfig r9, com.bytedance.bdp.appbase.service.protocol.request.IWebSocketInterceptor... r10) {
        /*
            r6 = 0
            if (r7 == 0) goto L5a
            if (r8 == 0) goto L5a
            java.lang.String r1 = r8.socketType
            java.lang.String r0 = "ttnet"
            boolean r0 = r0.equalsIgnoreCase(r1)
            r5 = 0
            r4 = 1
            java.lang.String r3 = "_Socket_Factory"
            if (r0 == 0) goto L37
            java.lang.Boolean r0 = com.tt.miniapp.websocket.task.SocketTaskFactory.sTTNetEnable
            if (r0 != 0) goto L1e
            android.app.Application r0 = r7.getApplicationContext()
            initSettings(r0)
        L1e:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            java.lang.Boolean r0 = com.tt.miniapp.websocket.task.SocketTaskFactory.sTTNetEnable
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L37
            com.tt.miniapp.websocket.task.ttnet.TTNetWebSocketTask r2 = com.tt.miniapp.websocket.task.ttnet.TTNetWebSocketTask.tryNewInst(r7, r8)
            java.lang.Object[] r1 = new java.lang.Object[r4]
            java.lang.String r0 = "Use TTNet socket task."
            r1[r5] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r3, r1)
            if (r2 != 0) goto L51
        L37:
            if (r9 == 0) goto L43
            com.bytedance.bdp.app.miniapp.pkg.config.NetworkTimeout r0 = r9.getNetworkTimeout()
            long r0 = r0.LIZLLL
            java.lang.Long r6 = java.lang.Long.valueOf(r0)
        L43:
            com.tt.miniapp.websocket.task.tradition.TraditionWebSocketTask r2 = new com.tt.miniapp.websocket.task.tradition.TraditionWebSocketTask
            r2.<init>(r7, r8, r6)
            java.lang.Object[] r1 = new java.lang.Object[r4]
            java.lang.String r0 = "Use OKHttp socket task."
            r1[r5] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r3, r1)
        L51:
            if (r10 == 0) goto L59
            int r0 = r10.length
            if (r0 <= 0) goto L59
            r2.addInterceptors(r10)
        L59:
            return r2
        L5a:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.websocket.task.SocketTaskFactory.createWsTask(com.bytedance.bdp.appbase.context.BdpAppContext, com.tt.miniapp.websocket.common.WSRequest, com.bytedance.bdp.app.miniapp.pkg.config.AppConfig, com.bytedance.bdp.appbase.service.protocol.request.IWebSocketInterceptor[]):com.tt.miniapp.websocket.common.IWebSocketTask");
    }
}
