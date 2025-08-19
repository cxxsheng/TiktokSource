package com.bytedance.common.wschannel.client;

import android.content.Intent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.wschannel.event.ConnectEvent;
import com.bytedance.common.wschannel.event.ConnectionState;
import com.bytedance.common.wschannel.model.ClientServiceTrace;
import com.bytedance.common.wschannel.model.ServiceConnectEvent;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ClientMsgParser extends BaseIntentParse {
    public final Map<String, IntentParse> parseMap;

    public interface ParserListener {
        void onReceive(WsChannelMsg wsChannelMsg);

        void onReceiveConnectEvent(ConnectEvent connectEvent, JSONObject jSONObject);

        void onReceiveServiceEvent(ServiceConnectEvent serviceConnectEvent);

        void onSendResult(String str, boolean z);

        void replySendMsgResult(WsChannelMsg wsChannelMsg, boolean z);

        void syncState(int i, ConnectionState connectionState, boolean z);
    }

    public ClientMsgParser(ParserListener parserListener) {
        super(parserListener);
        HashMap map = new HashMap();
        map.put("com.bytedance.article.wschannel.receive.connection", new ReceiveConnectionActionParse(parserListener));
        map.put("com.bytedance.article.wschannel.syncconnectstate", new SyncConnectStateParse(parserListener));
        map.put("com.bytedance.article.wschannel.receive.progress", new ReceiveProgressParse(parserListener));
        map.put("com.bytedance.article.wschannel.receive.payload", new ReceivePayloadParse(parserListener));
        map.put("com.bytedance.article.wschannel.send.payload", new SendPayloadParse(parserListener));
        map.put("com.bytedance.article.wschannel.receive.service", new ReceiveServiceActionParse(parserListener));
        this.parseMap = Collections.unmodifiableMap(map);
    }

    @Override // com.bytedance.common.wschannel.client.IntentParse
    public void parse(Intent intent, ClientServiceTrace clientServiceTrace) {
        try {
            IntentParse intentParse = this.parseMap.get(intent.getAction());
            if (intentParse != null) {
                intentParse.parse(intent, clientServiceTrace);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.cli.ClientMsgParser", "pa", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (Logger.debug()) {
            intent.getIntExtra("msg_count", -1);
        }
    }
}
