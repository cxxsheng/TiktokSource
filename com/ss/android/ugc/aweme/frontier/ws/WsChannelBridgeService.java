package com.ss.android.ugc.aweme.frontier.ws;

import X.C1823230xR8;
import X.C1DF5;
import android.app.Application;
import com.bytedance.common.wschannel.MemTrimListener;
import com.bytedance.common.wschannel.app.OnServiceConnectListener;
import com.bytedance.common.wschannel.event.ConnectionState;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsStateListener;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import java.util.List;

/* loaded from: classes44.dex */
public interface WsChannelBridgeService {
    void close();

    void finishDelay();

    void forceCloseInLocalTest();

    String getDataReceiverInfo();

    String getLastConnectedUrl();

    ConnectionState getLastConnectionState();

    List<String> getWsUrlList();

    void init(Application application);

    void initAndConnect(Application application, String str);

    boolean isConnected();

    boolean isWsChannelConnected();

    boolean isWsConnected();

    boolean isWsServiceConnected(int i);

    void onSendWs(C1823230xR8 c1823230xR8);

    void open(List<String> list, String str);

    void openInLocalTest(String str);

    void registerConnectStateListener(WsStateListener wsStateListener);

    void registerDataReceiveListenerForTargetData(PsmIdentifier psmIdentifier, WsDataReceiveListener wsDataReceiveListener);

    void registerServiceStateListener(OnServiceConnectListener onServiceConnectListener);

    void sendMsg(C1DF5 c1df5);

    void sendMsg(WsChannelMsg wsChannelMsg);

    void sendMsgAsync(C1DF5 c1df5);

    void setMemTrimListener(MemTrimListener memTrimListener);

    void trimMemory(int i);

    void unRegisterConnectStateListener(WsStateListener wsStateListener);

    void unRegisterServiceStateListener(OnServiceConnectListener onServiceConnectListener);

    void unregisterDataReceiveListener(PsmIdentifier psmIdentifier, WsDataReceiveListener wsDataReceiveListener);
}
