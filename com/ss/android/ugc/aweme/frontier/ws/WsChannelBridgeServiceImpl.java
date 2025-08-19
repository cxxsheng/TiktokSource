package com.ss.android.ugc.aweme.frontier.ws;

import X.C1823230xR8;
import X.C1DF5;
import android.app.Application;
import com.bytedance.common.wschannel.MemTrimListener;
import com.bytedance.common.wschannel.WsChannelSdk;
import com.bytedance.common.wschannel.app.OnServiceConnectListener;
import com.bytedance.common.wschannel.event.ConnectionState;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.frontier.ws.WsChannelBridge;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsStateListener;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class WsChannelBridgeServiceImpl implements WsChannelBridgeService {
    public static volatile WsChannelBridgeServiceImpl singletonServiceImplInstanceOfSPI;

    public static WsChannelBridgeServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (WsChannelBridgeServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new WsChannelBridgeServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService
    public void forceCloseInLocalTest() {
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService
    public List<String> getWsUrlList() {
        return WsUrlHelper.getWsUrlList();
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService
    public void close() {
        WsChannelBridge.Companion.get().close();
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService
    public void finishDelay() {
        WsChannelBridge.Companion.get().finishDelay();
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService
    public String getDataReceiverInfo() {
        return WsChannelBridge.Companion.get().getDataReceiverInfo();
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService
    public String getLastConnectedUrl() {
        return WsChannelBridge.Companion.get().getLastConnectedUrl();
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService
    public ConnectionState getLastConnectionState() {
        return WsChannelBridge.Companion.get().getLastConnectionState();
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService
    public boolean isConnected() {
        return WsChannelBridge.Companion.get().isConnected();
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService
    public boolean isWsChannelConnected() {
        return WsChannelBridge.Companion.get().isWsChannelConnected();
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService
    public boolean isWsConnected() {
        return WsChannelBridge.Companion.get().isWsConnected();
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService
    public void setMemTrimListener(MemTrimListener memTrimListener) {
        WsChannelSdk.setMemTrimListener(memTrimListener);
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService
    public void trimMemory(int i) {
        WsChannelSdk.onTrimMemory(i);
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService
    public void openInLocalTest(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
    }

    public static WsChannelBridgeService createWsChannelBridgeServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(WsChannelBridgeService.class, z);
        if (serviceFromMap != null) {
            return (WsChannelBridgeService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService
    public void init(Application context) {
        Intrinsics.checkNotNullParameter(context, "context");
        WsChannelBridge.Companion.get().init(context);
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService
    public boolean isWsServiceConnected(int i) {
        return WsChannelBridge.Companion.get().isWsServiceConnected(i);
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService
    public void onSendWs(C1823230xR8 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        WsChannelBridge.Companion.get().onSendWs(event);
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService
    public void registerConnectStateListener(WsStateListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        WsChannelBridge.Companion.get().registerConnectStateListenerList(listener);
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService
    public void registerServiceStateListener(OnServiceConnectListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        WsChannelBridge.Companion.get().registerServiceStateListenerList(listener);
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService
    public void sendMsg(C1DF5 c1df5) {
        WsChannelBridge.Companion.get().sendMsg(c1df5);
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService
    public void sendMsgAsync(C1DF5 c1df5) {
        WsChannelBridge.Companion.get().sendMsgAsync(c1df5);
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService
    public void unRegisterConnectStateListener(WsStateListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        WsChannelBridge.Companion.get().unregisterConnectStateListenerList(listener);
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService
    public void unRegisterServiceStateListener(OnServiceConnectListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        WsChannelBridge.Companion.get().unregisterServiceStateListenerList(listener);
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService
    public void sendMsg(WsChannelMsg wsChannelMsg) {
        WsChannelBridge.Companion.get().sendMsg(wsChannelMsg);
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService
    public void open(List<String> wsUrlList, String source) {
        Intrinsics.checkNotNullParameter(wsUrlList, "wsUrlList");
        Intrinsics.checkNotNullParameter(source, "source");
        WsChannelBridge.Companion.get().open(wsUrlList, source);
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService
    public void registerDataReceiveListenerForTargetData(PsmIdentifier psm, WsDataReceiveListener listener) {
        Intrinsics.checkNotNullParameter(psm, "psm");
        Intrinsics.checkNotNullParameter(listener, "listener");
        WsChannelBridge.Companion.get().registerDataReceiveListenerForTargetData(psm, listener);
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService
    public void unregisterDataReceiveListener(PsmIdentifier psm, WsDataReceiveListener listener) {
        Intrinsics.checkNotNullParameter(psm, "psm");
        Intrinsics.checkNotNullParameter(listener, "listener");
        WsChannelBridge.Companion.get().unregisterDataReceiveListener(psm, listener);
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService
    public void initAndConnect(Application context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        WsChannelBridge.Companion companion = WsChannelBridge.Companion;
        if (!companion.get().isInit()) {
            companion.get().init(context);
        }
        if (!WSMessageManager.getInstance().isConnected()) {
            WSMessageManager.getInstance().connectMessageWS(str);
        }
    }
}
