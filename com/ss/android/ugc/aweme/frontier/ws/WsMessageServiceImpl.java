package com.ss.android.ugc.aweme.frontier.ws;

import X.C158D;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.frontier.ws.task.WebSocketTask;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.notice.api.bean.MessageType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class WsMessageServiceImpl implements WsMessageService {
    public static volatile WsMessageServiceImpl singletonServiceImplInstanceOfSPI;

    public static WsMessageServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (WsMessageServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new WsMessageServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsMessageService
    public void closeMessageWS() {
        WSMessageManager.getInstance().closeMessageWS();
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsMessageService
    public LegoTask getWebSocketTask() {
        return new WebSocketTask();
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsMessageService
    public long firstConnectTime() {
        return WSMessageManager.getInstance().getFirstConnectedTime();
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsMessageService
    public String getRealWsUrl() {
        return WSMessageManager.getInstance().getRealWsUrl();
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsMessageService
    public boolean isConnected() {
        return WSMessageManager.getInstance().isConnected();
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsMessageService
    public void connectMessageWS(String str) {
        WSMessageManager.getInstance().connectMessageWS(str);
    }

    public static WsMessageService createWsMessageServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(WsMessageService.class, z);
        if (serviceFromMap != null) {
            return (WsMessageService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsMessageService
    public void registerMessageListener(MessageType type, C158D listener) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(listener, "listener");
        WSMessageManager.getInstance().registerMessageListener(type, listener);
    }
}
