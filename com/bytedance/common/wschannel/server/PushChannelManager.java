package com.bytedance.common.wschannel.server;

import android.content.Context;
import android.os.Message;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* loaded from: classes3.dex */
public class PushChannelManager {
    public static volatile ChannelManager sInstance;

    public static ChannelManager inst(Context context) {
        if (sInstance == null) {
            synchronized (ChannelManager.class) {
                if (sInstance == null) {
                    sInstance = createChannelManager(context);
                }
            }
        }
        return sInstance;
    }

    public static ChannelManager createChannelManager(Context context) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("wschannel");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        ChannelKeeper channelKeeper = new ChannelKeeper();
        WsChannelMsgHandler wsChannelMsgHandler = new WsChannelMsgHandler(context, channelKeeper);
        WeakHandler weakHandler = new WeakHandler(pthreadHandlerThreadV2.getLooper(), new WeakHandler.IHandler() { // from class: com.bytedance.common.wschannel.server.PushChannelManager.1
            @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
            public void handleMsg(Message message) {
            }
        });
        QmiHandler.setName2(weakHandler, "PushChannelManager_createChannelManager");
        ChannelManager channelManager = new ChannelManager(context, pthreadHandlerThreadV2.getLooper(), new WsChannelSaver(context), channelKeeper, wsChannelMsgHandler, new WsChannelEnableObserver(context, weakHandler));
        wsChannelMsgHandler.setChannelManager(channelManager);
        return channelManager;
    }
}
